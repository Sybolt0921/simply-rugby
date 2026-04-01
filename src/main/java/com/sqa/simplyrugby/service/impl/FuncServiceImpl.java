package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.Func;
import com.sqa.simplyrugby.mapper.FuncMapper;
import com.sqa.simplyrugby.service.FuncService;
import com.sqa.simplyrugby.vo.MenuVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class FuncServiceImpl extends ServiceImpl<FuncMapper, Func> implements FuncService {

    @Override
    public Integer addFunc(Func func) {
        if (func == null) {
            return 1;
        }
        return this.save(func) ? 0 : 1;
    }

    @Override
    public Integer updateFunc(Func func) {
        if (func == null || func.getId() == null) {
            return 1;
        }
        return this.updateById(func) ? 0 : 1;
    }

    @Override
    public Integer deleteFunc(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 1;
    }

    @Override
    public List<Func> getList(String keyWords) {
        LambdaQueryWrapper<Func> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyWords)) {
            wrapper.like(Func::getName, keyWords)
                    .or()
                    .like(Func::getCode, keyWords)
                    .or()
                    .like(Func::getApi, keyWords);
        }

        wrapper.orderByDesc(Func::getId);
        return this.list(wrapper);
    }

    @Override
    public List<MenuVO> getMenuList() {
        List<Func> funcs = this.list(new LambdaQueryWrapper<Func>().orderByAsc(Func::getId));
        List<MenuVO> menuList = new ArrayList<>();

        for (Func func : funcs) {
            MenuVO vo = new MenuVO();
            vo.setName(func.getName());
            vo.setCode(func.getCode());
            vo.setApi(func.getApi());
            vo.setMethod(func.getMethod());
            menuList.add(vo);
        }

        return menuList;
    }
}