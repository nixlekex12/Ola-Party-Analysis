package com.yy.hiyo.bbs.bussiness.post.postitem;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ReportParamBean {
    public String ip;
    public String mac;

    @SerializedName("post_id")
    public String postId;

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

    @SerializedName("sign")
    public String sign;

    @SerializedName("tag_id")
    public String tagId;
    public int type;

    public ReportParamBean() {
        this.reportTime = System.currentTimeMillis() / 1000;
    }

    public void makeSign() {
        this.sign = n0.g(CommonHttpHeader.getAuthToken() + this.type + this.reportedUid + this.reportTime + r.c(this.reportPictures) + r.c(this.reportTexts) + r.c(this.reportVideos));
    }
}
