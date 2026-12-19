package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class LoginTypeConfigData extends a {

    @SerializedName("channel_list")
    public List<LoginTypeChannelData> channelList;

    @SerializedName("clear_exception_des")
    public String clearExceptionDes;

    @Nullable
    @SerializedName("exception_tips")
    public HashMap<String, String> exceptionTips;

    @SerializedName("exception_type")
    public List<String> exceptionTypeList;

    @SerializedName("facebook_bind_opt")
    public int facebookBindOpt;

    @SerializedName("facebookLite_error_tip_switch")
    public int facebookLiteErrorTipSwitch;

    @SerializedName("facebookLite_error_tips")
    public String facebookLiteErrorTips;
    private List<Integer> loginExceptionList;
    private LoginTypeData loginMainType;
    private List<LoginTypeData> loginTypeDataList;

    @SerializedName("logout_exception_des")
    public String logoutExceptionDes;

    @SerializedName("main_type")
    public String mainType;

    @SerializedName("password_rule")
    public String passwordRule;

    @SerializedName("password_rule_desc")
    public String passwrodRuleDesc;

    @SerializedName("phone_pwd_entrance")
    public int phonePwdEntranceSwitch;

    @SerializedName("type")
    public List<String> typeList;

    @DontProguardClass
    public static class LoginTypeChannelData {

        @Nullable
        @SerializedName("channel_id")
        public String channelId;

        @Nullable
        @SerializedName("main_type")
        public String mainType;

        @Nullable
        @SerializedName("type")
        public List<String> typeList;

        public LoginTypeChannelData() {
        }
    }

    public LoginTypeConfigData() {
        this.phonePwdEntranceSwitch = 1;
        this.facebookLiteErrorTips = "";
        this.loginTypeDataList = new ArrayList(0);
        this.loginExceptionList = new ArrayList(0);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.LOGIN_TYPE_CONFIG;
    }

    public List<Integer> getLoginExceptionList() {
        return this.loginExceptionList;
    }

    public LoginTypeData getLoginMainType() {
        return this.loginMainType;
    }

    public List<LoginTypeData> getLoginTypeDataList() {
        return this.loginTypeDataList;
    }

    public boolean hasException(int r2) {
        return this.loginExceptionList.contains(Integer.valueOf(r2));
    }

    public boolean isPhonePwdEntranceOpen() {
        if (this.phonePwdEntranceSwitch == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r6) {
        com.yy.base.logger.m.l("LoginTypeConfigData", "parseConfig: " + r6, new Object[0]);
        if (TextUtils.isEmpty(r6) == true) goto L42;
        LoginTypeConfigData r7 = (LoginTypeConfigData) com.yy.base.utils.json.a.j(r6, LoginTypeConfigData.class);     // Catch: Exception -> L27
        if (r7 == null) goto L43;
        List<String> r0 = r7.typeList;     // Catch: Exception -> L27
        this.loginTypeDataList.clear();     // Catch: Exception -> L27
        if (com.yy.base.utils.r.f(r0) == true) goto L14;
        Iterator<String> r1 = r0.iterator();     // Catch: Exception -> L27
    L10:
        if (r1.hasNext() == false) goto L14;
        LoginTypeData r2 = LoginTypeData.of(r1.next());     // Catch: Exception -> L27
        if (r2.checkValid() == false) goto L10;
        this.loginTypeDataList.add(r2);     // Catch: Exception -> L27
    L14:
        this.mainType = r7.mainType;     // Catch: Exception -> L27
        this.typeList = r7.typeList;     // Catch: Exception -> L27
        this.exceptionTypeList = r7.exceptionTypeList;     // Catch: Exception -> L27
        this.channelList = r7.channelList;     // Catch: Exception -> L27
        this.facebookLiteErrorTips = r7.facebookLiteErrorTips;     // Catch: Exception -> L27
        this.facebookLiteErrorTipSwitch = r7.facebookLiteErrorTipSwitch;     // Catch: Exception -> L27
        this.facebookBindOpt = r7.facebookBindOpt;     // Catch: Exception -> L27
        LoginTypeData r3 = LoginTypeData.of(r7.mainType);     // Catch: Exception -> L27
        this.loginMainType = r3;     // Catch: Exception -> L27
        if (r3.checkValid() == true) goto L17;
        this.loginMainType = null;     // Catch: Exception -> L27
    L17:
        this.loginExceptionList.clear();     // Catch: Exception -> L27
        List<String> r4 = r7.exceptionTypeList;     // Catch: Exception -> L27
        if (com.yy.base.utils.r.f(r4) == true) goto L25;
        Iterator<String> r5 = r4.iterator();     // Catch: Exception -> L27
    L21:
        if (r5.hasNext() == false) goto L25;
        LoginTypeData r8 = LoginTypeData.of(r5.next());     // Catch: Exception -> L27
        if (r8.checkValid() == false) goto L21;
        this.loginExceptionList.add(Integer.valueOf(r8.getType()));     // Catch: Exception -> L27
    L25:
        this.logoutExceptionDes = r7.logoutExceptionDes;     // Catch: Exception -> L27
        this.clearExceptionDes = r7.clearExceptionDes;     // Catch: Exception -> L27
        String r9 = r7.passwordRule;     // Catch: Exception -> L27
        this.passwrodRuleDesc = r7.passwrodRuleDesc;     // Catch: Exception -> L27
        this.passwordRule = com.yy.base.utils.b.h(r9);     // Catch: Exception -> L27
        this.phonePwdEntranceSwitch = r7.phonePwdEntranceSwitch;     // Catch: Exception -> L27
        this.exceptionTips = r7.exceptionTips;     // Catch: Exception -> L27
        return;
    L43:
        return;
    L27:
        e = move-exception;
        com.yy.base.logger.m.c("LoginTypeConfigData", "parseConfig error", e, new Object[0]);
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }

    public String toString() {
        return "LoginTypeConfigData{passwordRule='" + this.passwordRule + "', passwrodRuleDesc='" + this.passwrodRuleDesc + "', mainType='" + this.mainType + "', typeList=" + this.typeList + ", exceptionTypeList=" + this.exceptionTypeList + ", logoutExceptionDes='" + this.logoutExceptionDes + "', clearExceptionDes='" + this.clearExceptionDes + "', phonePwdEntranceSwitch=" + this.phonePwdEntranceSwitch + ", channelList=" + this.channelList + ", loginTypeDataList=" + this.loginTypeDataList + ", loginMainType=" + this.loginMainType + ", loginExceptionList=" + this.loginExceptionList + '}';
    }
}
