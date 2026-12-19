package com.yy.yylite.hiido;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.activity.ActivityLifecycleImpl;
import com.yy.base.g;
import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.h;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;

/* JADX INFO: loaded from: classes10.dex */
public final enum HiidoStatisticHelper extends Enum<HiidoStatisticHelper> {
    private static final /* synthetic */ HiidoStatisticHelper[] $VALUES = null;
    public static final HiidoStatisticHelper INSTANCE = null;
    private volatile boolean hadInit;
    private b mInitParam;

    static {
        HiidoStatisticHelper r0 = new HiidoStatisticHelper("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new HiidoStatisticHelper[]{r0};
    }

    private HiidoStatisticHelper(String r1, int r2) {
        super(r1, r2);
    }

    private void initHiidoSdkInner(@Nullable String r8, @Nullable com.yy.hiidostatis.api.dns.a r9) {
        if (this.hadInit == false) goto L5;
        return;
    L5:
        monitor-enter(this);
    L47:
        th = move-exception;
        throw th;
    L7:
        if (this.hadInit == false) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L47
        return;
    L11:
        if (this.mInitParam != null) goto L51;
        com.yy.base.a.c("HiidoStatisticHelper", "init hiido sdk with param is null, please call initHiidoSdk(@NonNull HiidoInitParam param) before", new Object[0]);     // Catch: Throwable -> L47
        monitor-exit(this);     // Catch: Throwable -> L47
        return;
    L51:
        h r0 = new h();     // Catch: Throwable -> L43
        r0.e(this.mInitParam.r());     // Catch: Throwable -> L43
        r0.f(this.mInitParam.s());     // Catch: Throwable -> L43
        r0.g(HiidoStatisInit.INSTANCE.getHiidoConfig().c());     // Catch: Throwable -> L43
        r0.h(VersionUtils.e());     // Catch: Throwable -> L43
        if (r9 == null) goto L18;
        HiidoSDK.o().n().h(r9);     // Catch: Throwable -> L43
    L18:
        HiidoSDK.o().n().g(false);     // Catch: Throwable -> L43
        HiidoSDK.o().n().i(this.mInitParam.C());     // Catch: Throwable -> L43
        if (this.mInitParam.C() == true) goto L21;
        HiidoSDK.o().D(null);     // Catch: Throwable -> L43
    L21:
        HiidoSDK.o().b(this.mInitParam.v(), r0, this.mInitParam.y());     // Catch: Throwable -> L43
        if (this.mInitParam.q() == null) goto L25;
        HiidoSDK.o().a(this.mInitParam.q());     // Catch: Throwable -> L43
    L25:
        if (p1.G(r8) == false) goto L27;
        HiidoSDK.o().B(new String[]{r8});     // Catch: Throwable -> L43
    L27:
        this.hadInit = true;     // Catch: Throwable -> L43
        String r10 = this.mInitParam.w();     // Catch: Throwable -> L43
        if (p1.E(r10) == true) goto L31;
        HiidoSDK.o().w(r10);     // Catch: Throwable -> L43
    L31:
        if (this.mInitParam.A() <= 0) goto L33;
        long r11 = this.mInitParam.A();     // Catch: Throwable -> L43
    L35:
        if (g.h == false) goto L38;
        HiidoSDK.o().r(r11, ActivityLifecycleImpl.i().k());     // Catch: Throwable -> L43
    L38:
        if (r11 <= 0) goto L40;
        HiidoSDK.o().v(r11);     // Catch: Throwable -> L43
        com.yy.base.a.l("HiidoStatisticHelper", "initHiidoSdk reportLogin uid: %s", new Object[]{Long.valueOf(r11)});     // Catch: Throwable -> L43
    L41:
        this.mInitParam = null;     // Catch: Throwable -> L43
    L45:
        monitor-exit(this);     // Catch: Throwable -> L47
        return;
    L40:
        com.yy.base.a.l("HiidoStatisticHelper", "initHiidoSdk reportLogin uid:" + r11, new Object[0]);     // Catch: Throwable -> L43
        goto L41
    L33:
        r11 = 0;
    L43:
        th = move-exception;
        com.yy.base.a.d("HiidoStatisticHelper", th);     // Catch: Throwable -> L47
        goto L45
    }

    private void updateOptions(b r6) {
        HiidoSDK.a r0 = HiidoSDK.o().n();
        if (TextUtils.isEmpty(r6.z()) == true) goto L5;
        r0.a = 0;
        r0.d = r6.z();
    L5:
        r0.e = r6.B();
        r0.j(r6.D());
        r0.l = false;
        r0.h = true;
        r0.f = r6.C();
        r0.k(r6.E());
        r0.l(new a(ThreadHookHelper.b()));
        HiidoSDK.o().E(r0);
        HiidoSDK.C(r6.x(), r6.t());
        com.yy.base.a.l("HiidoStatisticHelper", "updateOptions: requestTrustAllCerts = %s, host = %s, backupHost = %s", new Object[]{Boolean.valueOf(r0.f()), r6.x(), r6.t()});
    }

    public static HiidoStatisticHelper valueOf(String r1) {
        return (HiidoStatisticHelper) Enum.valueOf(HiidoStatisticHelper.class, r1);
    }

    public static HiidoStatisticHelper[] values() {
        return (HiidoStatisticHelper[]) $VALUES.clone();
    }

    public void initHiidoOptions(@NonNull b r1) {
        monitor-enter(this);
        this.mInitParam = r1;     // Catch: Throwable -> L6
        updateOptions(r1);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void initHiidoSdk(@Nullable String r1, @Nullable com.yy.hiidostatis.api.dns.a r2) {
        initHiidoSdkInner(r1, r2);
    }

    public boolean isHadInit() {
        return this.hadInit;
    }

    public void updatePushToken(String r2) {
        monitor-enter(this);
        b r0 = this.mInitParam;     // Catch: Throwable -> L13
        if (r0 == null) goto L7;
        r0.F(r2);     // Catch: Throwable -> L13
    L7:
        if (this.hadInit == true) goto L9;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L9:
        if (p1.E(r2) == true) goto L11;
        HiidoSDK.o().w(r2);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public void updateUid(long r6) {
        monitor-enter(this);
        b r0 = this.mInitParam;     // Catch: Throwable -> L13
        if (r0 == null) goto L7;
        r0.G(r6);     // Catch: Throwable -> L13
    L7:
        if (this.hadInit == true) goto L9;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L9:
        if (r6 <= 0) goto L11;
        com.yy.base.a.l("HiidoStatisticHelper", "reportLogin uid: %s", new Object[]{Long.valueOf(r6)});     // Catch: Throwable -> L13
        HiidoSDK.o().v(r6);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
