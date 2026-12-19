package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ReportParamBean {

    @SerializedName("family_party_act_id")
    public String familyPartyActId;
    public String ip;

    @SerializedName("is_pk")
    public boolean isPK;
    public String mac;

    @SerializedName("notify_uid")
    public long notifyUid;

    @SerializedName("report_audio")
    public List<String> reportAudios;

    @SerializedName("report_pictures")
    public List<String> reportPictures;

    @SerializedName("report_texts")
    public List<String> reportTexts;

    @SerializedName("report_time")
    public long reportTime;

    @SerializedName("report_user_name")
    public String reportUserName;

    @SerializedName("report_video")
    public List<String> reportVideos;

    @SerializedName("reported_avatar_url")
    public String reportedAvatarUrl;

    @SerializedName("reported_uid")
    public long reportedUid;

    @SerializedName("reported_user_name")
    public String reportedUserName;

    @SerializedName("robot_uid")
    public String robotUid;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("room_name")
    public String roomName;

    @SerializedName("room_owner_uid")
    public long roomOwnerUid;

    @SerializedName("room_uids")
    public long[] roomUids;

    @SerializedName("sign")
    public String sign;

    @SerializedName("source")
    public int source;
    public int type;

    public ReportParamBean() {
        this.reportTime = System.currentTimeMillis() / 1000;
    }

    public void makeSign() {
        this.sign = com.yy.base.utils.n0.g(CommonHttpHeader.getAuthToken() + this.type + this.reportedUid + this.reportTime + com.yy.base.utils.r.c(this.reportPictures) + com.yy.base.utils.r.c(this.reportTexts) + com.yy.base.utils.r.c(this.reportAudios) + com.yy.base.utils.r.c(this.reportVideos));
    }
}
