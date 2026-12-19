package com.yy.hiyo.login.account;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class AccountInfo {
    public String anti;

    @SerializedName("auth_app")
    public boolean authApp;
    public String credit;
    public boolean hasPhonePwd;
    public volatile String iconUrl;
    public volatile long lifecycle;
    public volatile long localTimestamp;
    public volatile int loginType;
    public volatile String realCountry;
    public volatile String registerCountry;
    public volatile int resultType;
    public volatile String sessionKey;
    public volatile int sex;
    public volatile String token;
    public volatile String userName;
    public volatile long uuid;
    public volatile long vid;

    public AccountInfo() {
        this.sessionKey = "";
        this.token = "";
        this.uuid = -1;
        this.loginType = -1;
        this.localTimestamp = -1;
        this.lifecycle = -1;
        this.resultType = -1;
        this.registerCountry = "";
        this.realCountry = "";
        this.authApp = true;
    }

    public static AccountInfo obtain(AccountInfo r7) {
        AccountInfo r6 = new AccountInfo();
        r6.updateToken("obtain", r7.uuid, r7.token, r7.sessionKey);
        r6.lifecycle = r7.lifecycle;
        r6.localTimestamp = r7.localTimestamp;
        r6.resultType = r7.resultType;
        r6.registerCountry = r7.registerCountry;
        r6.realCountry = r7.realCountry;
        r6.loginType = r7.loginType;
        r6.iconUrl = r7.iconUrl;
        r6.userName = r7.userName;
        r6.sex = r7.sex;
        r6.vid = r7.vid;
        r6.anti = r7.anti;
        r6.credit = r7.credit;
        r6.authApp = r7.authApp;
        r6.hasPhonePwd = r7.hasPhonePwd;
        return r6;
    }

    public static AccountInfo obtain(n r7) {
        AccountInfo r6 = new AccountInfo();
        r6.updateToken("obtain", r7.b, r7.d, r7.e);
        r6.lifecycle = r7.c;
        r6.localTimestamp = r7.a;
        r6.resultType = r7.g;
        r6.registerCountry = r7.l;
        r6.realCountry = r7.m;
        r6.anti = r7.n;
        r6.credit = r7.o;
        r6.authApp = r7.p;
        r6.hasPhonePwd = r7.q;
        return r6;
    }

    public boolean isNewRegister() {
        if (this.resultType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isValid() {
        if (this.uuid > 0) goto L5;
    L9:
        return false;
    L5:
        if (p1.G(this.token) == false) goto L9;
        if (p1.G(this.sessionKey) == false) goto L9;
        return true;
    }

    public boolean showPwdManage() {
        if (this.loginType == 2) goto L5;
        return false;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r0 instanceof LoginTypeConfigData) == false) goto L8;
        boolean r1 = ((LoginTypeConfigData) r0).isPhonePwdEntranceOpen();
    L9:
        if (r1 == false) goto L11;
    L19:
        if (r1 == true) goto L21;
        return false;
    L21:
        if (isValid() == false) goto L25;
        return true;
    L25:
        return false;
    L11:
        if (this.hasPhonePwd == false) goto L13;
    L18:
        r1 = true;
        goto L19
    L13:
        if (m.q().t() == true) goto L18;
        if (com.yy.appbase.abtest.newab.d.h0.matchB() == true) goto L18;
        r1 = false;
        goto L19
    L8:
        r1 = true;
        goto L9
    }

    public synchronized void updateToken(String r1, long r2, String r4, String r5) {
        monitor-enter(this);
        this.uuid = r2;     // Catch: Throwable -> L6
        this.token = r4;     // Catch: Throwable -> L6
        this.sessionKey = r5;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
