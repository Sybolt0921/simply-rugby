package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.Func;
import com.sqa.simplyrugby.vo.MenuVO;

import java.util.List;

public interface FuncService extends IService<Func> {

    Integer addFunc(Func func);

    Integer updateFunc(Func func);

    Integer deleteFunc(Long id);

    List<Func> getList(String keyWords);

    List<MenuVO> getMenuList();
}