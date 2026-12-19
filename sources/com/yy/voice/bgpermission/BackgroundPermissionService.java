package com.yy.voice.bgpermission;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.content.h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.u0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class BackgroundPermissionService extends Service {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;
    private static final int d = 0;

    @NotNull
    private static final String f = null;

    @NotNull
    private static final String g = null;

    @NotNull
    private static final String h = null;
    private static int i;

    @Nullable
    private static Intent j;
    private static long k;
    private static boolean l;

    @NotNull
    private static final Runnable m = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(int r5, @NotNull String r6, @Nullable String r7, boolean r8, boolean r9) {
            Intrinsics.checkNotNullParameter(r6, "title");
            if (BackgroundPermissionService.f() == null) goto L5;
            if (r9 == true) goto L5;
        L13:
            BackgroundPermissionService.l(false);
            u.Z(BackgroundPermissionService.h());
            return;
        L5:
            BackgroundPermissionService.j(r5);
            m.l(BackgroundPermissionService.i(), "startForegroundService foreStart: " + r9 + ", businessId: " + r5 + ", audioRecord: " + r8, new Object[0]);
            BackgroundPermissionService.k(new Intent(g.b, BackgroundPermissionService.class));     // Catch: Exception -> L11
            Intent r10 = BackgroundPermissionService.f();     // Catch: Exception -> L11
            Intrinsics.e(r10);     // Catch: Exception -> L11
            r10.putExtra(BackgroundPermissionService.e(), r6);     // Catch: Exception -> L11
            Intent r11 = BackgroundPermissionService.f();     // Catch: Exception -> L11
            Intrinsics.e(r11);     // Catch: Exception -> L11
            r11.putExtra(BackgroundPermissionService.d(), r7);     // Catch: Exception -> L11
            Intent r12 = BackgroundPermissionService.f();     // Catch: Exception -> L11
            Intrinsics.e(r12);     // Catch: Exception -> L11
            r12.putExtra(BackgroundPermissionService.c(), r8);     // Catch: Exception -> L11
            if (Build.VERSION.SDK_INT < 26) goto L9;
            h.a(g.b, BackgroundPermissionService.f());     // Catch: Exception -> L11
            BackgroundPermissionService.m(System.currentTimeMillis());     // Catch: Exception -> L11
        L15:
            goto L13
        L9:
            g.b.startService(BackgroundPermissionService.f());     // Catch: Exception -> L11
            BackgroundPermissionService.m(-1);     // Catch: Exception -> L11
        L11:
            e = move-exception;
            m.c(BackgroundPermissionService.i(), "startForegroundService", e, new Object[0]);
            goto L13
        }

        public final void b(int r7) {
            if (BackgroundPermissionService.f() != null) goto L5;
            return;
        L5:
            if (BackgroundPermissionService.b() != r7) goto L17;
            BackgroundPermissionService.l(true);
            long r2 = -1;
            if (BackgroundPermissionService.g() == (-1)) goto L10;
            r2 = ((long) AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL) - (System.currentTimeMillis() - BackgroundPermissionService.g());
        L10:
            m.l(BackgroundPermissionService.i(), "stop foreground Service interval: %d, sStartForegroundTime: %d", new Object[]{Long.valueOf(r2), Long.valueOf(BackgroundPermissionService.g())});
            if (r2 <= 0) goto L13;
            u.X(BackgroundPermissionService.h(), r2 + ((long) 500));
        L14:
            BackgroundPermissionService.j(Integer.MIN_VALUE);
            return;
        L13:
            BackgroundPermissionService.h().run();
            goto L14
        }
    }

    static {
        a = new a(null);
        b = "BackgroundPermissionService";
        c = "default";
        d = 1234567;
        f = "key_title";
        g = "key_tips";
        h = "key_audioRecord";
        i = Integer.MIN_VALUE;
        k = -1;
        m = new d();
    }

    public BackgroundPermissionService() {
    }

    public static /* synthetic */ void a() {
        q();
    }

    public static final /* synthetic */ int b() {
        return i;
    }

    public static final /* synthetic */ String c() {
        return h;
    }

    public static final /* synthetic */ String d() {
        return g;
    }

    public static final /* synthetic */ String e() {
        return f;
    }

    public static final /* synthetic */ Intent f() {
        return j;
    }

    public static final /* synthetic */ long g() {
        return k;
    }

    public static final /* synthetic */ Runnable h() {
        return m;
    }

    public static final /* synthetic */ String i() {
        return b;
    }

    public static final /* synthetic */ void j(int r0) {
        i = r0;
    }

    public static final /* synthetic */ void k(Intent r0) {
        j = r0;
    }

    public static final /* synthetic */ void l(boolean r0) {
        l = r0;
    }

    public static final /* synthetic */ void m(long r0) {
        k = r0;
    }

    private final void n(int r5, Notification r6, boolean r7) {
        m.l(b, "doStartForeground audioRecord: %b", new Object[]{Boolean.valueOf(r7)});
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        startForeground(r5, r6);
        return;
    L5:
        if (r7 == false) goto L7;
        int r8 = 130;
    L14:
        Intrinsics.e(r6);     // Catch: Exception -> L10
        startForeground(r5, r6, r8);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.c(b, "doStartForeground", e, new Object[0]);
        Intrinsics.e(r6);
        startForeground(r5, r6, 2);
        return;
    L7:
        r8 = 2;
        goto L14
    }

    private final PendingIntent o() {
        Intent r0 = new Intent();
        r0.setClassName(g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        r0.putExtra("notification_intent_back_to_channel", true);
        return PendingIntent.getActivity(g.b, 0, r0, u0.a.a(268435456));
    }

    private final Notification p(String r5, String r6) {
        Context r0 = g.b;
        Object r1 = g.b.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager r2 = (NotificationManager) r1;
        String r3 = c;
        NotificationCompat.d r4 = new NotificationCompat.d(r0, r3);
        r4.r(r5);
        r4.q(r6);
        int r7 = Build.VERSION.SDK_INT;
        if (r7 <= 27) goto L5;
        int r8 = R.drawable.push_logo_white;
    L6:
        r4.I(r8);
        Notification r9 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r9, "builder.build()");
        if (r7 < 26) goto L9;
        androidx.browser.trusted.c.a(r2, new NotificationChannel(r3, r3, 4));
    L9:
        r9.when = System.currentTimeMillis();
        r9.flags |= 16;
        r9.contentIntent = o();
        return r9;
    L5:
        r8 = R.drawable.push_logo;
        goto L6
    }

    private static final void q() {
        if (j == null) goto L6;
        g.b.stopService(j);
        j = null;
        k = -1;
        l = false;
        return;
    }

    private final void r(Intent r5) {
        m.l(b, "startFgService", new Object[0]);
        boolean r0 = r5.getBooleanExtra(h, false);
        String r1 = r5.getStringExtra(f);
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r6 = r5.getStringExtra(g);
        if (p1.E(r6) == false) goto L8;
        r6 = x0.k(R.string.notify_click_return);
    L8:
        Notification r7 = p(r1, r6);
        n(d, r7, r0);
        Runnable r8 = m;
        u.Z(r8);
        if (l == false) goto L12;
        r8.run();
        return;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m.l(b, "onDestroy", new Object[0]);
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent r1, int r2, int r3) {
        if (r1 == null) goto L6;
        r(r1);
        return 0;
    L6:
        return 0;
    }

    @Override // android.app.Service
    public void onTaskRemoved(@Nullable Intent r3) {
        super.onTaskRemoved(r3);
        m.l(b, "onTaskRemoved", new Object[0]);
        stopForeground(true);
    }
}
