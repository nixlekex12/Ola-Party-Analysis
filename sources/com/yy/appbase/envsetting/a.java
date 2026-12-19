package com.yy.appbase.envsetting;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile a e;
    private EnvSettingType a;
    private EnvSettingType b;
    private boolean c;
    private String d;

    public a() {
        EnvSettingType r0 = EnvSettingType.Product;
        this.a = r0;
        this.b = r0;
    }

    private EnvSettingType d(String r3, EnvSettingType r4) {
        if (a() == false) goto L11;
        int r5 = d1.l(r3, -1);
        if (r5 > (-1)) goto L7;
    L9:
        m.l("EnvSettings", "getEnvSettingType " + r4 + ", " + r5, new Object[0]);
        return r4;
    L7:
        if (r5 >= EnvSettingType.values().length) goto L9;
        r4 = EnvSettingType.values()[r5];
        goto L9
    L11:
        return EnvSettingType.Product;
    }

    private boolean e(String r2, boolean r3) {
        if (a() == true) goto L5;
        return r3;
    L5:
        return d1.g(r2, r3);
    }

    public static a j() {
        monitor-enter(a.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L15;
        monitor-enter(a.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (e != null) goto L10;
        e = new a();     // Catch: Throwable -> L12
    L10:
        monitor-exit(a.class);     // Catch: Throwable -> L12
    L15:
        monitor-exit(a.class);     // Catch: Throwable -> L18
        return e;
    }

    private void p() {
        UriProvider.E1(this.a);
    }

    public boolean a() {
        if (g.f == false) goto L5;
        return true;
    L5:
        if (com.yy.base.env.m.e == false) goto L7;
        return true;
    L7:
        if (com.yy.base.utils.g.d() == false) goto L9;
        return true;
    L9:
        if (com.yy.base.utils.g.e() == true) goto L17;
        return false;
    L17:
        return true;
    }

    public boolean b() {
        if (a() == true) goto L5;
        return false;
    L5:
        if (this.a != EnvSettingType.Test) goto L7;
        boolean r0 = true;
    L9:
        if (d1.g("ENV_ABTEST_EVEN", r0) == false) goto L11;
    L16:
        return true;
    L11:
        if (this.a != EnvSettingType.Dev) goto L13;
        boolean r1 = true;
    L15:
        if (d1.g("ENV_ABTEST_EVEN", r1) == true) goto L16;
        return false;
    L13:
        r1 = false;
        goto L15
    L7:
        r0 = false;
        goto L9
    }

    public boolean c() {
        if (a() == true) goto L6;
        return true;
    L6:
        return d1.g("envadswitch", true);
    }

    public EnvSettingType f() {
        return this.b;
    }

    public boolean g() {
        if (a() == true) goto L5;
        return false;
    L5:
        if (d1.g("ENV_HIIDO_EVEN", false) == false) goto L7;
    L8:
        return true;
    L7:
        if (this.a != EnvSettingType.Product) goto L8;
        return false;
    }

    public EnvSettingType h() {
        return this.a;
    }

    public void i() {
        if (g.f == false) goto L5;
    L7:
        EnvSettingType r0 = EnvSettingType.Test;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
    L13:
        this.a = d("ENV_URI_SETTING", r0);
        this.b = d("ENV_GAME_DOWNLOAD_SETTING", EnvSettingType.Product);
        this.c = e("ENV_TODAY_NEW_REGISTERED_SETTING", false);
        p();
        return;
    L11:
        if (com.yy.base.env.m.e == true) goto L13;
        com.yy.base.utils.g.d();
        goto L13
    L5:
        if (com.yy.base.utils.g.d() == true) goto L7;
        r0 = EnvSettingType.Product;
        goto L9
    }

    public boolean k() {
        if (this.a != EnvSettingType.Product) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.a != EnvSettingType.Test) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if (g.f == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a != EnvSettingType.Test) goto L7;
        return true;
    }

    public boolean n() {
        return this.c;
    }

    public void o(String r2) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        this.d = r2;
        return;
    }
}
