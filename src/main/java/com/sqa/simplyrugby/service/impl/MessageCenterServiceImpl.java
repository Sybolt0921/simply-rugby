package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.MessageCenter;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.MessageCenterMapper;
import com.sqa.simplyrugby.service.MessageCenterService;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.vo.MessageReplyRequest;
import com.sqa.simplyrugby.vo.MessageSendRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class MessageCenterServiceImpl extends ServiceImpl<MessageCenterMapper, MessageCenter> implements MessageCenterService {

    @Autowired
    private UserService userService;

    @Override
    public Integer sendByEmail(MessageSendRequest request) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || request == null ||
                !StringUtils.hasText(request.getToEmail()) ||
                !StringUtils.hasText(request.getContent())) {
            return 1;
        }

        User fromUser = userService.getById(currentUserId);
        if (fromUser == null) {
            return 1;
        }

        User toUser = userService.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, request.getToEmail().trim())
                .last("limit 1"));
        if (toUser == null) {
            return 2;
        }

        MessageCenter msg = new MessageCenter();
        msg.setFromUserId(fromUser.getId());
        msg.setFromEmail(fromUser.getEmail());
        msg.setFromName(resolveName(fromUser));

        msg.setToUserId(toUser.getId());
        msg.setToEmail(toUser.getEmail());
        msg.setToName(resolveName(toUser));

        msg.setSubject(StringUtils.hasText(request.getSubject()) ? request.getSubject().trim() : "(No Subject)");
        msg.setContent(request.getContent().trim());
        msg.setParentId(null);
        msg.setIsRead(0);
        msg.setDeletedBySender(0);
        msg.setDeletedByReceiver(0);

        return this.save(msg) ? 0 : 3;
    }

    @Override
    public List<MessageCenter> getMyInbox() {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null) {
            return List.of();
        }

        return this.list(new LambdaQueryWrapper<MessageCenter>()
                .eq(MessageCenter::getToUserId, currentUserId)
                .eq(MessageCenter::getDeletedByReceiver, 0)
                .orderByDesc(MessageCenter::getCreatedAt));
    }

    @Override
    public Integer markRead(Long id) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || id == null) {
            return 1;
        }

        MessageCenter msg = this.getById(id);
        if (msg == null) {
            return 2;
        }
        if (!currentUserId.equals(msg.getToUserId())) {
            return 3;
        }

        msg.setIsRead(1);
        return this.updateById(msg) ? 0 : 4;
    }

    @Override
    public Integer deleteMine(Long id) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || id == null) {
            return 1;
        }

        MessageCenter msg = this.getById(id);
        if (msg == null) {
            return 2;
        }

        boolean changed = false;

        if (currentUserId.equals(msg.getFromUserId())) {
            msg.setDeletedBySender(1);
            changed = true;
        }
        if (currentUserId.equals(msg.getToUserId())) {
            msg.setDeletedByReceiver(1);
            changed = true;
        }

        if (!changed) {
            return 3;
        }

        return this.updateById(msg) ? 0 : 4;
    }

    @Override
    public Integer reply(MessageReplyRequest request) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || request == null ||
                !StringUtils.hasText(request.getMessageId()) ||
                !StringUtils.hasText(request.getContent())) {
            return 1;
        }

        Long messageId;
        try {
            messageId = Long.parseLong(request.getMessageId().trim());
        } catch (Exception e) {
            return 1;
        }

        User currentUser = userService.getById(currentUserId);
        if (currentUser == null) {
            return 1;
        }

        MessageCenter parent = this.getById(messageId);
        if (parent == null) {
            return 2;
        }

        Long targetUserId;
        String targetEmail;
        String targetName;

        if (currentUserId.equals(parent.getToUserId())) {
            targetUserId = parent.getFromUserId();
            targetEmail = parent.getFromEmail();
            targetName = parent.getFromName();
        } else if (currentUserId.equals(parent.getFromUserId())) {
            targetUserId = parent.getToUserId();
            targetEmail = parent.getToEmail();
            targetName = parent.getToName();
        } else {
            return 3;
        }

        MessageCenter reply = new MessageCenter();
        reply.setFromUserId(currentUser.getId());
        reply.setFromEmail(currentUser.getEmail());
        reply.setFromName(resolveName(currentUser));

        reply.setToUserId(targetUserId);
        reply.setToEmail(targetEmail);
        reply.setToName(targetName);

        String subject = parent.getSubject();
        if (!StringUtils.hasText(subject)) {
            subject = "(No Subject)";
        }
        if (!subject.startsWith("RE:")) {
            subject = "RE: " + subject;
        }

        reply.setSubject(subject);
        reply.setContent(request.getContent().trim());
        reply.setParentId(parent.getId());
        reply.setIsRead(0);
        reply.setDeletedBySender(0);
        reply.setDeletedByReceiver(0);

        return this.save(reply) ? 0 : 4;
    }

    private String resolveName(User user) {
        if (StringUtils.hasText(user.getRealName())) {
            return user.getRealName().trim();
        }
        if (StringUtils.hasText(user.getNickName())) {
            return user.getNickName().trim();
        }
        return user.getEmail();
    }
}