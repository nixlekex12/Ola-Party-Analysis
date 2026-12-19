package com.yy.appbase.thirdreport;

import android.app.Activity;
import com.yy.appbase.appsflyer.AppsflyerLinkData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.AfAndFirebaseStatConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @NotNull
    public static final h a = null;

    @Nullable
    private static ScheduledThreadPoolExecutor b;

    @Nullable
    private static e c;

    static {
        a = new h();
    }

    private h() {
    }

    public static /* synthetic */ void a() {
        e();
    }

    public static /* synthetic */ void b(int r0) {
        j(r0);
    }

    private static final void e() {
        d1.x("appsflyer_new_user_start_time", System.currentTimeMillis());
    }

    private static final void j(int r2) {
        if (CommonExtensionsKt.k(l.z()) == false) goto L6;
        a.f(new ThirdTrackEvent().a(ThirdTrackEvent.h + '_' + r2));
        return;
    }

    @Nullable
    public final AppsflyerLinkData c() {
        e r0 = c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    public final void d() {
        if (l.K() == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        u.q(new g());
        return;
    L12:
        return;
    L5:
        if (l.J() == true) goto L8;
        r0 = false;
        goto L9
    }

    public final void f(@Nullable ThirdTrackEvent r2) {
        e r0 = c;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    public final void g(@Nullable ThirdTrackEvent.Platform r2, @Nullable ThirdTrackEvent r3) {
        e r0 = c;
        if (r0 == null) goto L6;
        r0.e(r2, r3);
        return;
    }

    public final void h(@Nullable String r7, double r8, @Nullable String r10, @Nullable String r11) {
        e r0 = c;
        if (r0 == null) goto L6;
        r0.d(r7, r8, r10, r11);
        return;
    }

    public final void i() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AF_FIREBASE_STAT_CONFIG);
        if ((r0 instanceof AfAndFirebaseStatConfig) == false) goto L29;
        String r1 = ThirdTrackEvent.h;
        Intrinsics.checkNotNullExpressionValue(r1, "KEY_VOICE_ROOM_DURATION");
        List<AfAndFirebaseStatConfig.b> r2 = ((AfAndFirebaseStatConfig) r0).a(r1);
        if (r2 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        if (r3 == false) goto L14;
        m.w("ThirdTrackHelper", "reportVoiceRoomDuration ignore, conditions is null", new Object[0]);
        return;
    L14:
        LinkedHashSet r4 = new LinkedHashSet();
        Iterator<AfAndFirebaseStatConfig.b> r5 = r2.iterator();
    L16:
        if (r5.hasNext() == false) goto L20;
        Integer[] r6 = r5.next().b();
        if (r6 == null) goto L16;
        r.B(r4, r6);
        goto L16
    L20:
        Iterator r7 = r4.iterator();
    L22:
        if (r7.hasNext() == false) goto L40;
        final int r8 = ((Number) r7.next()).intValue();
        Runnable r9 = new f(r8);
        if (b != null) goto L26;
        b = new com.yy.base.taskexecutor.single.a("firebase");
    L26:
        ScheduledThreadPoolExecutor r10 = b;
        if (r10 == null) goto L22;
        long r11 = r8;
        r10.scheduleAtFixedRate(r9, r11, r11, TimeUnit.SECONDS);
        goto L22
    L40:
        return;
    L7:
        if (r2.isEmpty() == true) goto L10;
        r3 = false;
        goto L11
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "token");
        e r0 = c;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public final void l(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "aReporter");
        c = r2;
    }

    public final void m(@Nullable Activity r2) {
        e r0 = c;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public final void n() {
        ScheduledThreadPoolExecutor r0 = b;
        if (r0 == null) goto L6;
        r0.shutdown();
        return;
    }
}
