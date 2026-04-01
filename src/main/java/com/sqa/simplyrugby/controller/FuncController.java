package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.Func;
import com.sqa.simplyrugby.service.FuncService;
import com.sqa.simplyrugby.vo.MenuVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/func")
public class FuncController {

    @Autowired
    private FuncService funcService;

    @PostMapping("/add")
    @ResponseBody
    public Result<Func> addFunc(@RequestBody Func func) {
        Integer status = funcService.addFunc(func);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Func> updateFunc(@RequestBody Func func) {
        Integer status = funcService.updateFunc(func);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/delete")
    @ResponseBody
    public Result<Func> deleteFunc(@RequestParam Long id) {
        Integer status = funcService.deleteFunc(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @GetMapping("/getDetail")
    @ResponseBody
    public Result<Func> getFuncById(@RequestParam Long id) {
        Func func = funcService.getById(id);
        return Result.success(func);
    }

    @GetMapping("/getList")
    @ResponseBody
    public Result<List<Func>> getList(@RequestParam(required = false) String keyWords) {
        List<Func> list = funcService.getList(keyWords);
        return Result.success(list);
    }

    @GetMapping("/getTree")
    @ResponseBody
    public Result<List<MenuVO>> getTree() {
        List<MenuVO> tree = funcService.getMenuList();
        return Result.success(tree);
    }

    @GetMapping("/getMenuList")
    @ResponseBody
    public Result<List<MenuVO>> getMenuList() {
        return Result.success(funcService.getMenuList());
    }
}