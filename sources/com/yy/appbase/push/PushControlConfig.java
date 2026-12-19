package com.yy.appbase.push;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class PushControlConfig {

    @SerializedName("push_bind_account_interval")
    public long bindAccountInterval;

    @SerializedName("push_bind_account_opt")
    public boolean bindAccountOpt;

    @SerializedName("push_fetch_use_http")
    public boolean fetchOutlineHttp;

    @SerializedName("push_fetch_msg")
    public boolean fetchOutlineMsg;

    @SerializedName("group_manufacturer_blacklist")
    public List<String> manufacturerGroupBlackList;

    @SerializedName("group_model_blacklist")
    public List<String> modelGroupBlackList;

    @SerializedName("notifyClearConfigList")
    public List<NotifyClearConfig> notifyClearConfigList;

    @SerializedName("push_oppo_passthrough_enable")
    public boolean oppoPushPassthroughEnable;

    @SerializedName("push_fetch_service_use_bind")
    public boolean pushFetchServiceUseBind;

    @SerializedName("push_login_report_opt")
    public boolean pushLoginReportOpt;

    @SerializedName("push_sdk_domain")
    public String pushSdkDomain;

    @SerializedName("push_sdk_domain_test")
    public String pushSdkDomainTest;

    @SerializedName("push_sdk_new_stat_sample")
    public int pushSdkNewStatSample;

    @SerializedName("push_statistic_enable")
    public boolean pushStatisticEnable;

    @SerializedName("push_token_upload_interval")
    public long pushTokenUploadInterval;

    @SerializedName("push_token_upload_opt")
    public boolean pushTokenUploadOpt;

    @SerializedName("push_use_grace")
    public boolean pushUseGrace;

    @DontProguardClass
    public static class ClearChannelConfig {

        @SerializedName(RemoteMessageConst.Notification.CHANNEL_ID)
        public Integer channelId;

        @SerializedName("needOpenApp")
        public boolean needOpenApp;

        public ClearChannelConfig() {
        }

        public String toString() {
            return "ClearChannelConfig{channelId=" + this.channelId + ", needOpenApp=" + this.needOpenApp + '}';
        }
    }

    @DontProguardClass
    public static class NotifyClearConfig {

        @SerializedName("canClearChannel")
        public List<ClearChannelConfig> canClearChannel;

        @SerializedName("canClearPushSource")
        public List<Integer> canClearPushSource;

        @SerializedName("notCanClearPushSource")
        public List<Integer> notCanClearPushSource;

        @SerializedName("testPlan")
        public String testPlan;

        public NotifyClearConfig() {
        }

        public String toString() {
            return "NotifyClearConfig{testPlan='" + this.testPlan + "', canClearChannel=" + this.canClearChannel + ", canClearPushSource=" + this.canClearPushSource + ", notCanClearPushSource=" + this.notCanClearPushSource + '}';
        }
    }

    public PushControlConfig() {
        this.pushTokenUploadOpt = true;
        this.pushTokenUploadInterval = 86400;
        this.pushSdkDomain = "olaparty.com";
        this.pushSdkDomainTest = "olaparty.com";
        this.pushUseGrace = true;
        this.fetchOutlineMsg = true;
        this.fetchOutlineHttp = true;
        this.bindAccountOpt = true;
        this.bindAccountInterval = 86400;
        this.pushLoginReportOpt = true;
        this.pushFetchServiceUseBind = true;
        this.pushSdkNewStatSample = 100;
        this.oppoPushPassthroughEnable = true;
    }

    public String toString() {
        return "PushControlConfig{notifyClearConfigList=" + this.notifyClearConfigList + ", manufacturerGroupBlackList=" + this.manufacturerGroupBlackList + ", modelGroupBlackList=" + this.modelGroupBlackList + ", pushTokenUploadOpt=" + this.pushTokenUploadOpt + ", pushTokenUploadInterval=" + this.pushTokenUploadInterval + ", pushSdkDomain='" + this.pushSdkDomain + "', pushSdkDomainTest='" + this.pushSdkDomainTest + "', pushStatisticEnable=" + this.pushStatisticEnable + ", pushUseGrace=" + this.pushUseGrace + ", fetchOutlineMsg=" + this.fetchOutlineMsg + ", fetchOutlineHttp=" + this.fetchOutlineHttp + ", bindAccountOpt=" + this.bindAccountOpt + ", bindAccountInterval=" + this.bindAccountInterval + ", pushLoginReportOpt=" + this.pushLoginReportOpt + ", pushFetchServiceUseBind=" + this.pushFetchServiceUseBind + ", pushSdkNewStatSample=" + this.pushSdkNewStatSample + ", oppoPushPassthroughEnable=" + this.oppoPushPassthroughEnable + '}';
    }
}
