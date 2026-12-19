package com.yy.hiyo.report.base;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ReportParamBean {

    @SerializedName("ext_id")
    public String extId;

    @SerializedName("friend_bcst_id")
    public String friendBcstId;

    @SerializedName("game_id")
    public String gameId;
    public String ip;
    public String mac;
    public String memo;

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

    @SerializedName("report_voices")
    public String reportVoices;

    @SerializedName("reported_avatar_url")
    public String reportedAvatarUrl;

    @SerializedName("reported_uid")
    public long reportedUid;

    @SerializedName("reported_user_name")
    public String reportedUserName;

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
    public int type;

    public ReportParamBean() {
        this.reportTime = System.currentTimeMillis() / 1000;
    }

    public void makeSign() {
        this.sign = n0.g(CommonHttpHeader.getAuthToken() + this.type + this.reportedUid + this.reportTime + r.c(this.reportPictures) + r.c(this.reportTexts) + r.c(this.reportAudios));
    }
}
