package com.yy.hiyo.login;

import android.content.Intent;
import androidx.annotation.NonNull;
import biz.UserInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.p1;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.socialplatformbase.data.LoginErrorResult;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends com.yy.framework.core.l {
    protected e a;
    protected int b;
    private int c;
    private JLoginTypeInfo d;
    protected com.yy.socialplatformbase.data.c f;
    protected LoginErrorResult g;

    public b(com.yy.framework.core.m r1, e r2, JLoginTypeInfo r3, int r4) {
        super(r1);
        this.a = r2;
        this.d = r3;
        this.b = r4;
    }

    public abstract void AO(AccountInfo r1, g r2);

    public void BO() {
        this.c++;
    }

    public void CO(Intent r1) {
    }

    public abstract void DO();

    public void EO() {
    }

    protected UserInfo.Builder FO(com.yy.socialplatformbase.d r12) {
        UserInfo.Builder r0 = new UserInfo.Builder();
        int r2 = 3;
        if (p1.G(r12.d()) == false) goto L13;
        String[] r1 = r12.d().split("/");
        if (r1.length != 3) goto L8;
        String r7 = r1[0];
        String r8 = r1[1];
        String r3 = r1[2];
    L17:
        if (p1.E(r3) == false) goto L19;
    L20:
        r3 = String.valueOf(com.yy.appbase.data.c.c());
    L22:
        if (p1.E(r7) == false) goto L24;
    L25:
        r7 = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
    L27:
        if (p1.E(r8) == false) goto L29;
    L30:
        r8 = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
    L32:
        if (p1.m(r12.f(), "male") == false) goto L35;
        r2 = 1;
    L38:
        r0.sex = r2;
        r0.nick = com.yy.hiyo.login.utils.b.a(r12.b());
        r0.birthday(r3 + "-" + r7 + "-" + r8);
        if (r12.a() == null) goto L41;
        r0.avatar = r12.a();
    L42:
        return r0;
    L41:
        r0.avatar = "";
        goto L42
    L35:
        if (p1.m(r12.f(), "female") == false) goto L37;
        r2 = 0;
        goto L38
    L37:
        r0.flag_bit(Long.valueOf(r0.flag_bit | 2));
        goto L38
    L29:
        if (r8.length() <= 2) goto L32;
    L24:
        if (r7.length() <= 2) goto L27;
    L19:
        if (r3.length() >= 4) goto L22;
    L8:
        if (r1.length != 2) goto L11;
        r7 = r1[0];
        r8 = r1[1];
        r3 = "";
        goto L17
    L11:
        if (r1.length != 1) goto L14;
        r3 = r1[0];
        r7 = "";
    L15:
        r8 = r7;
    L14:
        r3 = "";
        r7 = r3;
        goto L15
    L13:
        r0.flag_bit(1L);
        goto L14
    }

    public b GO(int r1) {
        this.b = r1;
        return this;
    }

    public String tO() {
        return "";
    }

    public e uO() {
        return this.a;
    }

    public LoginErrorResult vO() {
        return this.g;
    }

    public int wO() {
        return this.c;
    }

    public com.yy.socialplatformbase.data.c xO() {
        return this.f;
    }

    @NonNull
    public JLoginTypeInfo yO() {
        return this.d;
    }

    public int zO() {
        return this.b;
    }
}
