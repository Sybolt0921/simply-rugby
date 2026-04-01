package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.sqa.simplyrugby.entity.CoachMatchSelection;
import com.sqa.simplyrugby.entity.CoachMatchTask;
import com.sqa.simplyrugby.mapper.CoachMatchSelectionMapper;
import com.sqa.simplyrugby.mapper.CoachMatchTaskMapper;
import com.sqa.simplyrugby.service.CoachMatchTaskService;
import com.sqa.simplyrugby.vo.CoachMatchSelectionItemVO;
import com.sqa.simplyrugby.vo.CoachMatchSelectionSaveRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class CoachMatchTaskServiceImpl implements CoachMatchTaskService {

    @Autowired
    private CoachMatchTaskMapper coachMatchTaskMapper;

    @Autowired
    private CoachMatchSelectionMapper coachMatchSelectionMapper;

    private static final List<String> REQUIRED_POSITIONS = Arrays.asList(
            "Full back", "Wing", "Centre", "Fly half", "Scrum half",
            "Hooker", "Prop", "2nd row", "Back row"
    );

    @Override
    public List<CoachMatchTask> getPendingTasks(String squadType) {
        LambdaQueryWrapper<CoachMatchTask> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(squadType)) {
            wrapper.eq(CoachMatchTask::getSquadType, squadType.trim());
        }
        wrapper.orderByDesc(CoachMatchTask::getUpdatedAt);
        return coachMatchTaskMapper.selectList(wrapper);
    }

    @Override
    public Integer submitSelection(CoachMatchSelectionSaveRequest request) {
        if (request == null || request.getTaskId() == null || request.getFixtureId() == null
                || !StringUtils.hasText(request.getSquadType())
                || request.getSelectionList() == null || request.getSelectionList().isEmpty()) {
            return 1;
        }

        CoachMatchTask task = coachMatchTaskMapper.selectById(request.getTaskId());
        if (task == null) {
            return 2;
        }

        Map<String, Integer> positionCount = new HashMap<>();
        for (String pos : REQUIRED_POSITIONS) {
            positionCount.put(pos, 0);
        }

        for (CoachMatchSelectionItemVO item : request.getSelectionList()) {
            if (item.getPlayerUserId() == null || !StringUtils.hasText(item.getSelectedPosition())) {
                return 3;
            }
            String pos = item.getSelectedPosition().trim();
            if (!positionCount.containsKey(pos)) {
                return 4;
            }
            positionCount.put(pos, positionCount.get(pos) + 1);
        }

        for (String pos : REQUIRED_POSITIONS) {
            if (positionCount.get(pos) == 0) {
                return 5;
            }
        }

        coachMatchSelectionMapper.delete(new LambdaQueryWrapper<CoachMatchSelection>()
                .eq(CoachMatchSelection::getTaskId, request.getTaskId()));

        for (CoachMatchSelectionItemVO item : request.getSelectionList()) {
            CoachMatchSelection selection = new CoachMatchSelection();
            selection.setId(IdWorker.getId());
            selection.setTaskId(request.getTaskId());
            selection.setFixtureId(request.getFixtureId());
            selection.setSquadType(request.getSquadType().trim());
            selection.setPlayerUserId(item.getPlayerUserId());
            selection.setPlayerName(item.getPlayerName());
            selection.setPlayerEmail(item.getPlayerEmail());
            selection.setSelectedPosition(item.getSelectedPosition().trim());
            selection.setSelectionStatus(
                    StringUtils.hasText(item.getSelectionStatus()) ? item.getSelectionStatus().trim() : "STARTER"
            );
            coachMatchSelectionMapper.insert(selection);
        }

        task.setCoachSubmitStatus("SUBMITTED");
        coachMatchTaskMapper.updateById(task);
        return 0;
    }

    @Override
    public Map<String, Object> getSelectionDetail(Long taskId) {
        if (taskId == null) {
            return null;
        }

        CoachMatchTask task = coachMatchTaskMapper.selectById(taskId);
        if (task == null) {
            return null;
        }

        List<CoachMatchSelection> selectionList = coachMatchSelectionMapper.selectList(
                new LambdaQueryWrapper<CoachMatchSelection>()
                        .eq(CoachMatchSelection::getTaskId, taskId)
                        .orderByAsc(CoachMatchSelection::getSelectedPosition)
                        .orderByAsc(CoachMatchSelection::getPlayerName)
        );

        Map<String, Object> map = new HashMap<>();
        map.put("task", task);
        map.put("selectionList", selectionList);
        return map;
    }
}