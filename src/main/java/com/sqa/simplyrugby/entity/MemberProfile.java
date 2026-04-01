package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("member_profile")
public class MemberProfile {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long userId;
    private String formType;

    private String name;
    private String sruNumber;
    private String dateOfBirth;
    private String telNumber;
    private String mobileNumber;
    private String email;
    private String postcode;

    private String addressLine1;
    private String addressLine2;
    private String addressLine3;

    private String nextOfKin;
    private String nextOfKinTel;

    private String doctorName;
    private String doctorTel;

    private String knownHealthIssues;

    private String guardian1Name;
    private String guardian1Relationship;
    private String guardian1Tel;
    private String guardian1Address1;
    private String guardian1Address2;
    private String guardian1Address3;

    private String guardian2Name;
    private String guardian2Relationship;
    private String guardian2Tel;
    private String guardian2Address1;
    private String guardian2Address2;
    private String guardian2Address3;

    private String positionsJson;
    private String seasonNote;

    private Date createdAt;
    private Date updatedAt;
}