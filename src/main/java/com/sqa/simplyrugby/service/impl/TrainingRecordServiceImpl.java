package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.TrainingAttendance;
import com.sqa.simplyrugby.entity.TrainingRecord;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.TrainingAttendanceMapper;
import com.sqa.simplyrugby.mapper.TrainingRecordMapper;
import com.sqa.simplyrugby.service.TrainingRecordService;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.vo.TrainingAttendanceItemVO;
import com.sqa.simplyrugby.vo.TrainingRecordSaveRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TrainingRecordServiceImpl implements TrainingRecordService {

    @Autowired
    private TrainingRecordMapper trainingRecordMapper;

    @Autowired
    private TrainingAttendanceMapper trainingAttendanceMapper;

    @Autowired
    private UserService userService;

    @Override
    public Integer saveTrainingRecord(TrainingRecordSaveRequest request) {
        Long coachUserId = BaseContext.getUserIdThreadLocal();
        if (coachUserId == null || request == null) {
            return 1;
        }

        if (!StringUtils.hasText(request.getSquadType())
                || !StringUtils.hasText(request.getTrainingDate())
                || !StringUtils.hasText(request.getTrainingTime())
                || !StringUtils.hasText(request.getLocation())
                || !StringUtils.hasText(request.getSkillsActivities())) {
            return 2;
        }

        User coach = userService.getById(coachUserId);
        if (coach == null) {
            return 1;
        }

        List<TrainingAttendanceItemVO> attendanceList = request.getAttendanceList();
        if (attendanceList == null || attendanceList.isEmpty()) {
            return 3;
        }

        for (TrainingAttendanceItemVO item : attendanceList) {
            if (item.getIsPresent() == null) {
                item.setIsPresent(1);
            }
            if (item.getIsPresent() == 0 && !StringUtils.hasText(item.getAbsenceReason())) {
                return 4;
            }
        }

        try {
            TrainingRecord record = new TrainingRecord();
            Long trainingId = IdWorker.getId();

            record.setId(trainingId);
            record.setCoachUserId(coachUserId);
            record.setCoachName(resolveUserName(coach));
            record.setSquadType(request.getSquadType().trim());
            record.setTrainingDate(parseDate(request.getTrainingDate().trim()));
            record.setTrainingTime(request.getTrainingTime().trim());
            record.setLocation(request.getLocation().trim());
            record.setSkillsActivities(request.getSkillsActivities().trim());
            record.setAccidentsInjuries(trimToNull(request.getAccidentsInjuries()));

            String presentNames = attendanceList.stream()
                    .filter(x -> x.getIsPresent() != null && x.getIsPresent() == 1)
                    .map(TrainingAttendanceItemVO::getPlayerName)
                    .filter(StringUtils::hasText)
                    .collect(Collectors.joining(", "));
            record.setPlayersPresentText(presentNames);

            trainingRecordMapper.insert(record);

            for (TrainingAttendanceItemVO item : attendanceList) {
                TrainingAttendance attendance = new TrainingAttendance();
                attendance.setId(IdWorker.getId());
                attendance.setTrainingId(trainingId);
                attendance.setPlayerUserId(item.getPlayerUserId());
                attendance.setPlayerName(item.getPlayerName());
                attendance.setIsPresent(item.getIsPresent() == null ? 1 : item.getIsPresent());
                attendance.setAbsenceReason(trimToNull(item.getAbsenceReason()));
                trainingAttendanceMapper.insert(attendance);
            }

            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 5;
        }
    }

    @Override
    public List<TrainingRecord> getMyTrainingRecords(String squadType) {
        Long coachUserId = BaseContext.getUserIdThreadLocal();
        if (coachUserId == null) {
            return Collections.emptyList();
        }

        LambdaQueryWrapper<TrainingRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TrainingRecord::getCoachUserId, coachUserId);

        if (StringUtils.hasText(squadType)) {
            wrapper.eq(TrainingRecord::getSquadType, squadType.trim());
        }

        wrapper.orderByDesc(TrainingRecord::getTrainingDate)
                .orderByDesc(TrainingRecord::getCreatedAt);

        return trainingRecordMapper.selectList(wrapper);
    }

    @Override
    public Map<String, Object> getTrainingDetail(Long id) {
        Long coachUserId = BaseContext.getUserIdThreadLocal();
        if (coachUserId == null || id == null) {
            return null;
        }

        TrainingRecord record = trainingRecordMapper.selectById(id);
        if (record == null) {
            return null;
        }

        if (!coachUserId.equals(record.getCoachUserId())) {
            return null;
        }

        List<TrainingAttendance> attendanceList = trainingAttendanceMapper.selectList(
                new LambdaQueryWrapper<TrainingAttendance>()
                        .eq(TrainingAttendance::getTrainingId, id)
                        .orderByAsc(TrainingAttendance::getPlayerName)
        );

        Map<String, Object> data = new HashMap<>();
        data.put("record", record);
        data.put("attendanceList", attendanceList);
        return data;
    }

    @Override
    public Integer deleteTrainingRecord(Long id) {
        Long coachUserId = BaseContext.getUserIdThreadLocal();
        if (coachUserId == null || id == null) {
            return 1;
        }

        TrainingRecord record = trainingRecordMapper.selectById(id);
        if (record == null) {
            return 2;
        }

        if (!coachUserId.equals(record.getCoachUserId())) {
            return 3;
        }

        try {
            trainingAttendanceMapper.delete(
                    new LambdaQueryWrapper<TrainingAttendance>()
                            .eq(TrainingAttendance::getTrainingId, id)
            );

            trainingRecordMapper.deleteById(id);
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 4;
        }
    }

    private String resolveUserName(User user) {
        if (user == null) {
            return "";
        }
        if (StringUtils.hasText(user.getRealName())) {
            return user.getRealName().trim();
        }
        if (StringUtils.hasText(user.getNickName())) {
            return user.getNickName().trim();
        }
        return user.getEmail();
    }

    private Date parseDate(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str);
        } catch (Exception e) {
            throw new RuntimeException("Training date parse failed");
        }
    }

    private String trimToNull(String str) {
        if (!StringUtils.hasText(str)) {
            return null;
        }
        return str.trim();
    }
}