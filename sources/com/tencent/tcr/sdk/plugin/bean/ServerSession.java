package com.tencent.tcr.sdk.plugin.bean;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.data.ScreenConfig;
import com.tencent.tcr.sdk.plugin.utils.b;
import com.tencent.tcr.sdk.plugin.utils.f;

/* JADX INFO: loaded from: classes4.dex */
public class ServerSession {

    @SerializedName(HiAnalyticsConstant.BI_KEY_APP_ID)
    public long appId;

    @SerializedName("code")
    public int code;

    @SerializedName("retcode")
    public int codeOnlyForReconnection;

    @SerializedName("game_id")
    public String gameID;

    @SerializedName("host_user_id")
    public String hostUserID;

    @SerializedName("input_seat")
    public int inputSeat;

    @SerializedName("instance_type")
    public String instanceType;

    @SerializedName(CrashHianalyticsData.MESSAGE)
    public String message;

    @SerializedName("metric_key")
    public String metricKey;

    @SerializedName("plan")
    public String plan;

    @SerializedName("plan_meta")
    public PlanMeta planMeta;

    @SerializedName("plat")
    public String platform;

    @SerializedName("region")
    public String region;

    @SerializedName("request_id")
    public String requestID;

    @SerializedName("role")
    public String role;

    @SerializedName("screen_config")
    public ScreenConfig screenConfig;

    @SerializedName("sdk_config")
    public SdkConfig sdkConfig;

    @SerializedName("sdp")
    public String sdp;

    @SerializedName("server_ip")
    public String serverIp;

    @SerializedName("server_port")
    public String serverPort;

    @SerializedName("server_version")
    public String serverVersion;

    @SerializedName("source_server_ip")
    public String sourceIp;

    @SerializedName("type")
    public String type;

    @SerializedName("user_distance_km")
    public String userDistance;

    @SerializedName("user_id")
    public String userID;

    @SerializedName("user_ip")
    public String userIp;

    @SerializedName("video")
    public VideoResolution videoResolution;

    public ServerSession() {
        this.serverPort = "7392";
        this.code = -1;
    }

    private boolean isValid() {
        if (this.code == 0) goto L5;
    L9:
        return false;
    L5:
        if (this.codeOnlyForReconnection != 0) goto L9;
        if (TextUtils.isEmpty(this.sdp) == true) goto L9;
        return true;
    }

    public static ServerSession parse(String r4) {
        ServerSession r5 = (ServerSession) b.a(r4, ServerSession.class, true);
        if (r5 != null) goto L7;
        d.l("ServerSession", "parse() fromJson fail.");
        return null;
    L7:
        if (r5.isValid() == true) goto L10;
        d.b("ServerSession", "parse() session !valid. session=" + r5);
        return null;
    L10:
        return r5;
    }

    public static ServerSession parseBase64ServerSession(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L9:
        d.a("ServerSession", "serverSession not base64 encoded:" + r3);
        return null;
    L5:
        if (r3.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)?$") == false) goto L9;
        String r0 = new String(Base64.decode(r3, 2), f.a);
        d.a("ServerSession", "serverSession:" + r0);
        return parse(r0);
    }

    public String getOcIp() {
        return this.serverIp;
    }

    public String getServerIp() {
        if (TextUtils.isEmpty(this.sourceIp) == true) goto L9;
        if (TextUtils.equals(this.sourceIp, this.serverIp) == true) goto L9;
        return this.sourceIp;
    L9:
        return this.serverIp;
    }

    public boolean isTcrJ() {
        return TextUtils.equals(this.plan, "MobilePlanJetson");
    }

    @NonNull
    public String toString() {
        return "ServerSession{type='" + this.type + "', sdp='" + this.sdp + "', platform='" + this.platform + "', serverIp='" + this.serverIp + "', serverPort='" + this.serverPort + "', userIp='" + this.userIp + "', userDistance='" + this.userDistance + "', sourceIp='" + this.sourceIp + "', hostUserID='" + this.hostUserID + "', appId=" + this.appId + ", serverVersion='" + this.serverVersion + "', gameID='" + this.gameID + "', region='" + this.region + "', code=" + this.code + ", codeOnlyForReconnection=" + this.codeOnlyForReconnection + ", message='" + this.message + "', requestID='" + this.requestID + "', userID='" + this.userID + "', inputSeat=" + this.inputSeat + ", role='" + this.role + "', instanceType='" + this.instanceType + "', metricKey='" + this.metricKey + "', screenConfig=" + this.screenConfig + ", videoResolution=" + this.videoResolution + ", sdkConfig=" + this.sdkConfig + '}';
    }
}
