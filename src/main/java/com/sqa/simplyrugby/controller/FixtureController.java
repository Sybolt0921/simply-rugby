package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.Fixture;
import com.sqa.simplyrugby.service.FixtureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fixture")
@CrossOrigin
public class FixtureController {

    @Autowired
    private FixtureService fixtureService;

    /**
     * 1. 首页调用：获取最近的一场比赛
     * URL: GET /api/fixture/next
     */
    @GetMapping("/next")
    public Result<Fixture> getNext() {
        Fixture nextFixture = fixtureService.getNextFixture();
        if (nextFixture != null) {
            return Result.success(nextFixture);
        }
        return Result.failed("No upcoming matches found.");
    }

    /**
     * 2. 后台调用：赛程助理/主席新增一场比赛
     * URL: POST /api/fixture/add
     */
    @PostMapping("/add")
    public Result<String> addFixture(@RequestBody Fixture fixture) {
        if (fixture.getHomeTeam() == null || fixture.getHomeTeam().trim().isEmpty()) {
            fixture.setHomeTeam("Simply Rugby");
        }
        if (fixture.getHomeLogo() == null || fixture.getHomeLogo().trim().isEmpty()) {
            fixture.setHomeLogo("image/76.jpg");
        }
        if (fixture.getStatus() == null || fixture.getStatus().trim().isEmpty()) {
            fixture.setStatus("PENDING");
        }

        boolean saved = fixtureService.save(fixture);
        return saved ? Result.success("New fixture added successfully!")
                : Result.failed("Failed to add fixture.");
    }

    /**
     * 3. 数据查询：获取赛程列表
     * URL: GET /api/fixture/list
     */
    @GetMapping("/list")
    public Result<List<Fixture>> listFixtures(
            @RequestParam(required = false) String proposerName,
            @RequestParam(required = false) String status) {

        LambdaQueryWrapper<Fixture> wrapper = new LambdaQueryWrapper<>();

        if (proposerName != null && !proposerName.isEmpty()) {
            wrapper.eq(Fixture::getProposerName, proposerName);
        }
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Fixture::getStatus, status);
        }

        wrapper.orderByDesc(Fixture::getCreatedAt);

        List<Fixture> list = fixtureService.list(wrapper);
        return Result.success(list);
    }

    /**
     * 4. 主席调用：审批赛程
     * URL: POST /api/fixture/updateStatus
     */
    @PostMapping("/updateStatus")
    public Result<String> updateStatus(@RequestParam Long id, @RequestParam String status) {
        Fixture fixture = fixtureService.getById(id);
        if (fixture == null) {
            return Result.failed("Fixture not found");
        }

        fixture.setStatus(status);
        boolean updated = fixtureService.updateById(fixture);

        if (updated) {
            String noticeMsg = "APPROVED".equals(status)
                    ? "【批准通知】您的赛程申请已被主席核准并正式发布！"
                    : "【驳回通知】您的赛程申请由于信息不实或冲突已被驳回，请修改。";

            System.out.println("--------------------------------------------------");
            System.out.println("To: " + fixture.getProposerName() + " (Assistant)");
            System.out.println("Subject: Match Proposal Update");
            System.out.println("Content: " + noticeMsg);
            System.out.println("--------------------------------------------------");

            return Result.success("Status updated and notification sent!");
        }

        return Result.failed("Failed to update status");
    }

    /**
     * 5. 助理调用：撤回（删除）自己的赛程申请
     * URL: DELETE /api/fixture/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteFixture(@PathVariable Long id) {
        boolean removed = fixtureService.removeById(id);
        return removed ? Result.success("Proposal withdrawn successfully!")
                : Result.failed("Failed to withdraw proposal");
    }

    /**
     * 6. 教练/助理调用：提交或更新比赛人员名单
     */
    @PostMapping("/updatePlayers")
    public Result<String> updatePlayers(@RequestParam Long id, @RequestParam String playerList) {
        Fixture fixture = new Fixture();
        fixture.setId(id);
        fixture.setPlayerList(playerList);

        boolean updated = fixtureService.updateById(fixture);
        return updated ? Result.success("Squad list updated and synced!")
                : Result.failed("Failed to update squad");
    }

    /**
     * 7. 主席调用：保存比赛结果并发布带图片的新闻简报
     * URL: POST /api/fixture/saveResult
     */
    @PostMapping("/saveResult")
    public Result<String> saveResult(
            @RequestParam Long id,
            @RequestParam String resultSummary,
            @RequestParam(required = false) String matchImage) {

        Fixture fixture = new Fixture();
        fixture.setId(id);
        fixture.setMatchResult(resultSummary);
        fixture.setMatchImage(matchImage);

        boolean updated = fixtureService.updateById(fixture);
        return updated ? Result.success("Match report and image published!")
                : Result.failed("Failed to publish report");
    }

    /**
     * 8. 获取用户的简易消息列表
     * URL: GET /api/fixture/getMessages
     */
    @GetMapping("/getMessages")
    public Result<List<Fixture>> getMessages(@RequestParam String toUser) {
        LambdaQueryWrapper<Fixture> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Fixture::getProposerName, "SYSTEM_MSG")
                .eq(Fixture::getSquad, toUser)
                .orderByDesc(Fixture::getCreatedAt);
        return Result.success(fixtureService.list(wrapper));
    }

    /**
     * 9. 发送简易消息
     * URL: POST /api/fixture/sendMessage
     */
    @PostMapping("/sendMessage")
    public Result<String> sendMessage(
            @RequestParam String fromUser,
            @RequestParam String toUser,
            @RequestParam String content) {

        Fixture msg = new Fixture();
        msg.setProposerName("SYSTEM_MSG");
        msg.setSquad(toUser);
        msg.setMatchResult(content);
        msg.setAwayTeam("From: " + fromUser);

        boolean saved = fixtureService.save(msg);
        return saved ? Result.success("Message Sent!")
                : Result.failed("Send Failed");
    }
}