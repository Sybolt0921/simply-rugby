//package com.sqa.simplyrugby.controller;
//
//import com.sqa.simplyrugby.common.Result;
//import com.sqa.simplyrugby.vo.NewsVO;
//import com.sqa.simplyrugby.vo.PublicPlayerVO;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class PublicContentController {
//
//    @GetMapping("/news/list")
//    public Result<List<NewsVO>> getNewsList() {
//        List<NewsVO> newsList = new ArrayList<>();
//
//        NewsVO n1 = new NewsVO();
//        n1.setId(1L);
//        n1.setTitle("Chairman Approves New Training Grounds");
//        n1.setDate("2026-03-22");
//        n1.setSummary("Major investment into Pitch 1 drainage and lighting completed.");
//        n1.setImageUrl("https://images.unsplash.com/photo-1511886929837-354d827aae26?q=80&w=400&auto=format&fit=crop");
//
//        NewsVO n2 = new NewsVO();
//        n2.setId(2L);
//        n2.setTitle("Senior XV vs Lions: Match Result");
//        n2.setDate("2026-03-20");
//        n2.setSummary("Simply Rugby secured a 24-10 win in a thrilling away match.");
//        n2.setImageUrl("https://images.unsplash.com/photo-1544919982-b61976f0ba4a?q=80&w=400&auto=format&fit=crop");
//
//        newsList.add(n1);
//        newsList.add(n2);
//
//        return Result.success(newsList);
//    }
//
//    @GetMapping("/public-player/list")
//    public Result<List<PublicPlayerVO>> getPublicPlayerList() {
//        List<PublicPlayerVO> playerList = new ArrayList<>();
//
//        PublicPlayerVO p1 = new PublicPlayerVO();
//        p1.setName("Tom Senior");
//        p1.setPosition("Fly-half");
//        p1.setAvatar("https://images.unsplash.com/photo-1542652694-40abf526446e?q=80&w=300&auto=format&fit=crop");
//        p1.setStats(Arrays.asList(85, 70, 90, 80, 75));
//
//        PublicPlayerVO p2 = new PublicPlayerVO();
//        p2.setName("Jack Strong");
//        p2.setPosition("Prop");
//        p2.setAvatar("https://images.unsplash.com/photo-1508098682722-e99c43a406b2?q=80&w=300&auto=format&fit=crop");
//        p2.setStats(Arrays.asList(40, 95, 30, 60, 98));
//
//        PublicPlayerVO p3 = new PublicPlayerVO();
//        p3.setName("Leo Junior");
//        p3.setPosition("Wing");
//        p3.setAvatar("https://images.unsplash.com/photo-1519315901367-f34ff9154487?q=80&w=300&auto=format&fit=crop");
//        p3.setStats(Arrays.asList(70, 50, 65, 95, 60));
//
//        playerList.add(p1);
//        playerList.add(p2);
//        playerList.add(p3);
//
//        return Result.success(playerList);
//    }
//}