package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.MessageCenter;
import com.sqa.simplyrugby.service.MessageCenterService;
import com.sqa.simplyrugby.vo.MessageReplyRequest;
import com.sqa.simplyrugby.vo.MessageSendRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageCenterController {

    @Autowired
    private MessageCenterService messageCenterService;

    @PostMapping("/sendByEmail")
    public Result<?> sendByEmail(@RequestBody MessageSendRequest request) {
        Integer status = messageCenterService.sendByEmail(request);
        if (status == 0) return Result.success();
        return fail(status == 2 ? "Recipient email not found." : "Send message failed.");
    }

    @GetMapping("/myInbox")
    public Result<List<MessageCenter>> myInbox() {
        return Result.success(messageCenterService.getMyInbox());
    }

    @PostMapping("/read")
    public Result<?> read(@RequestParam("id") Long id) {
        Integer status = messageCenterService.markRead(id);
        if (status == 0) return Result.success();
        return fail("Read message failed.");
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam("id") Long id) {
        Integer status = messageCenterService.deleteMine(id);
        if (status == 0) return Result.success();
        return fail("Delete message failed.");
    }

    @PostMapping("/reply")
    public Result<?> reply(@RequestBody MessageReplyRequest request) {
        Integer status = messageCenterService.reply(request);
        if (status == 0) return Result.success();
        return fail("Reply message failed.");
    }

    private Result<?> fail(String msg) {
        Result<Object> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }
}