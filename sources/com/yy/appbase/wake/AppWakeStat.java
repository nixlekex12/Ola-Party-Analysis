package com.yy.appbase.wake;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class AppWakeStat implements DefaultWindow.a, Application.ActivityLifecycleCallbacks {

    @NotNull
    public static final AppWakeStat a = null;
    private static boolean b;

    @Nullable
    private static JSONObject c;

    @Nullable
    private static JSONObject d;

    @Nullable
    private static Runnable f;

    @Nullable
    private static String g;
    private static long h;

    @Nullable
    private static String i;

    static {
        AppWakeStat r0 = new AppWakeStat();
        a = r0;
        Context r1 = g.b;
        if ((r1 instanceof Application) == false) goto L5;
        ((Application) r1).registerActivityLifecycleCallbacks(r0);
    L6:
        DefaultWindow.addGlobalMonitor(r0);
        u.q(new a());
        return;
    L5:
        m.d("AppWakeStat", "application context is not application", new Object[0]);
        goto L6
    }

    private AppWakeStat() {
    }

    static /* synthetic */ void A(AppWakeStat r6, String r7, boolean r8, long r9, String r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = 0;
    L5:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        r11 = "";
    L8:
        r6.z(r7, r8, r3, r11);
    }

    private static final void B(JSONObject r3) {
        d = r3;
        String r0 = i;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L12;
        m.l("AppWakeStat", "init, report last app end event", new Object[0]);
        a.G(r3);
        d = null;
        return;
    L12:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void G(JSONObject r8) {
        if (r8 == null) goto L13;
        m.l("AppWakeStat", "report app launch stat: " + r8, new Object[0]);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035569").p("function_id", "app_launch");
        Iterator<String> r1 = r8.keys();
        long r2 = r8.optLong("app_etime") - r8.optLong("app_stime");
        if (r2 > 0) goto L7;
        r2 = 0;
    L7:
        if (r1.hasNext() == false) goto L9;
        String r4 = r1.next();
        r0.p(r4, r8.optString(r4, ""));
        goto L7
    L9:
        r0.p("app_stay", String.valueOf(r2));
        i.O(r0);
        return;
    }

    private final void I(String r9) {
        A(this, r9, true, 0, null, 12, null);
    }

    private final void J(Intent r2) {
        I("push");
        t(r2, AppWakeStat$reportForegroundForPush$1.INSTANCE);
    }

    private final void K(long r4) {
        JSONObject r0 = c;
        if (r0 == null) goto L22;
        String r1 = g;
        if (r1 != null) goto L8;
        if (r0 == null) goto L10;
        r1 = "launcher";
    L9:
        r0.put("launch_type", r1);
    L10:
        JSONObject r2 = c;
        if (r2 == null) goto L13;
        r2.put("push_id", String.valueOf(h));
    L13:
        JSONObject r3 = c;
        if (r3 == null) goto L16;
        r3.put("app_etime", String.valueOf(r4));
    L16:
        JSONObject r5 = c;
        if (r5 == null) goto L19;
        String r6 = r5.toString();
    L20:
        d1.y("key_last_app_launch_stat", r6);
        return;
    L19:
        r6 = null;
        goto L20
    L8:
        if (r0 == null) goto L10;
    }

    public static /* synthetic */ void a() {
        w();
    }

    public static /* synthetic */ void g() {
        m();
    }

    public static /* synthetic */ void j(JSONObject r0) {
        B(r0);
    }

    public static /* synthetic */ void k(String r0, Function1 r1) {
        u(r0, r1);
    }

    private static final void m() {
        String r1 = d1.o("key_last_app_launch_stat");     // Catch: Exception -> L11
        boolean r3 = false;
        m.l("AppWakeStat", "init get last stat json: " + r1, new Object[0]);     // Catch: Exception -> L11
        if (r1 != null) goto L6;
    L7:
        r3 = true;
    L8:
        if (r3 == true) goto L16;
        final JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: Exception -> L11
        u.W(new b(r2));     // Catch: Exception -> L11
        return;
    L16:
        return;
    L6:
        if (r1.length() != 0) goto L8;
    L11:
        e = move-exception;
        m.e("AppWakeStat", e);
    }

    public static final /* synthetic */ long o() {
        return h;
    }

    public static final /* synthetic */ void r(long r0) {
        h = r0;
    }

    private final void t(Intent r2, final Function1<? super Long, Unit> r3) {
        final String r4 = r2.getStringExtra("payload");
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        k.w(this, new AppWakeStat$getPushId$1(r3));
        return;
    L11:
        u.q(new d(r4, r3));
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    private static final void u(String r3, final Function1 r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        final long r0 = com.yy.base.utils.json.a.f(r3).optLong("push_id", 0);     // Catch: Exception -> L5
        k.w(a, new AppWakeStat$getPushId$2$1(r4, r0));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.c("AppWakeStat", "getPushId error", e, new Object[0]);
        k.w(a, new AppWakeStat$getPushId$2$2(r4));
    }

    private final void v() {
        K(SystemClock.uptimeMillis());
        if (f != null) goto L6;
        f = new c();
        long r0 = d1.n("key_push_awake_remain_duration", CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        u.X(f, r0);
        m.l("AppWakeStat", "wait stat exist task, duration: " + r0, new Object[0]);
        return;
    }

    private static final void w() {
        m.l("AppWakeStat", "stat exit task finish, report app end event", new Object[0]);
        f = null;
        a.G(c);
        c = null;
        d1.y("key_last_app_launch_stat", "");
        g = null;
        h = 0;
    }

    private final void x() {
        JSONObject r0 = d;
        if (r0 == null) goto L6;
        m.l("AppWakeStat", "app show, report last app end event", new Object[0]);
        a.G(r0);
        d = null;
    L6:
        if (c != null) goto L10;
        long r4 = SystemClock.uptimeMillis();
        m.l("AppWakeStat", "app show, record app start time: " + r4, new Object[0]);
        JSONObject r1 = com.yy.base.utils.json.a.e();
        c = r1;
        if (r1 == null) goto L10;
        r1.put("app_stime", String.valueOf(r4));
    L10:
        Runnable r2 = f;
        if (r2 == null) goto L14;
        u.Y(r2);
        f = null;
        return;
    }

    private final void y(Intent r9) {
        m.l("AppWakeStat", "handleIntent action: " + r9.getAction(), new Object[0]);
        String r0 = r9.getAction();
        if (r0 != null) goto L5;
    L45:
        String r1 = r9.getAction();
        if (r1 != null) goto L51;
        String r10 = r9.getDataString();
        if (r10 != null) goto L50;
        r10 = "no data";
    L50:
        String r5 = r10;
    L52:
        A(this, "other", false, 0, r5, 4, null);
        return;
    L51:
        r5 = r1;
        goto L52
    L5:
        switch(r0.hashCode()) {
            case -1173447682: goto L39;
            case -1173264947: goto L27;
            case -1173171990: goto L12;
            case 1756199062: goto L8;
            default: goto L45;
        };
    L8:
        if (r0.equals("yylitepushinfo") == false) goto L45;
    L10:
        J(r9);
        return;
    L12:
        if (r0.equals("android.intent.action.VIEW") == false) goto L45;
        String r2 = r9.getScheme();
        if (com.yy.base.env.a.b(r2) == false) goto L18;
        String r11 = "deeplink";
    L44:
        I(r11);
        return;
    L18:
        if (p1.n(r2, "http") == false) goto L20;
    L25:
        r11 = "url_browser";
        goto L44
    L20:
        if (p1.n(r2, "https") == true) goto L25;
        if (r9.getBooleanExtra("push_intent_flag", false) == true) goto L10;
        return;
    L27:
        if (r0.equals("android.intent.action.SEND") == false) goto L45;
        String r12 = r9.getType();
        if (r12 != null) goto L32;
        return;
    L32:
        if (h.P(r12, "text/", false, 2, null) == false) goto L36;
        AppWakeStat r13 = a;
        String r3 = "url_share";
    L34:
        r13.I(r3);
        return;
    L36:
        if (h.P(r12, "image/", false, 2, null) == false) goto L58;
        r13 = a;
        r3 = "image_share";
        goto L34
    L58:
        return;
    L39:
        if (r0.equals("android.intent.action.MAIN") == false) goto L45;
        r11 = r9.getStringExtra("intent_from");
        if (r11 != null) goto L44;
        r11 = "launcher";
        goto L44
    }

    private final void z(String r4, boolean r5, long r6, String r8) {
        m.l("AppWakeStat", "report launchType: " + r4 + ", lastLaunchType: " + g, new Object[0]);
        if (g != null) goto L5;
        g = r4;
    L5:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20035569").p("function_id", "app_waked").p("channel", r4);
        if (r5 == false) goto L8;
        String r9 = "1";
    L9:
        i.O(r7.p("foreground", r9).p("interval", String.valueOf(r6)).p("action", r8));
        return;
    L8:
        r9 = "0";
        goto L9
    }

    public final void C(@Nullable Intent r2) {
        if (r2 == null) goto L5;
        a.y(r2);
        return;
    }

    public final void D(@Nullable Intent r3) {
        if (b == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (Intrinsics.c(r3.getAction(), "android.intent.action.MAIN") == true) goto L11;
        y(r3);
        return;
    }

    public final void E() {
        b = true;
    }

    public final void F() {
        b = false;
    }

    public final void H(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "channel");
        A(this, r13, false, SystemClock.uptimeMillis() - g.k, null, 8, null);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void b(AbstractWindow r1) {
        q.c(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void c(AbstractWindow r1) {
        q.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
        q.g(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void e(@Nullable DefaultWindow r3) {
        if (r3 == null) goto L5;
        K(SystemClock.uptimeMillis());
        return;
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void f(DefaultWindow r1) {
        q.f(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void h(AbstractWindow r1) {
        q.e(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void i(AbstractWindow r1) {
        q.h(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void l(DefaultWindow r1) {
        q.k(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void n(DefaultWindow r1) {
        q.d(this, r1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        m.l("AppWakeStat", "onActivityDestroyed: " + r3.getClass().getSimpleName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        m.l("AppWakeStat", "onActivityPaused: " + r3.getClass().getSimpleName(), new Object[0]);
        v();
        i = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        m.l("AppWakeStat", "onActivityResumed: " + r4.getClass().getSimpleName(), new Object[0]);
        i = r4.getClass().getSimpleName();
        x();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        m.l("AppWakeStat", "onActivityStarted: " + r3.getClass().getSimpleName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        m.l("AppWakeStat", "onActivityStopped: " + r3.getClass().getSimpleName(), new Object[0]);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void p(DefaultWindow r1) {
        q.b(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void q(AbstractWindow r1) {
        q.j(this, r1);
    }

    public final boolean s() {
        return b;
    }
}
