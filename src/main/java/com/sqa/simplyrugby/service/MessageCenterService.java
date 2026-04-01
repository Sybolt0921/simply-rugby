package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.MessageCenter;
import com.sqa.simplyrugby.vo.MessageReplyRequest;
import com.sqa.simplyrugby.vo.MessageSendRequest;

import java.util.List;

public interface MessageCenterService extends IService<MessageCenter> {

    Integer sendByEmail(MessageSendRequest request);

    List<MessageCenter> getMyInbox();

    Integer markRead(Long id);

    Integer deleteMine(Long id);

    Integer reply(MessageReplyRequest request);
}