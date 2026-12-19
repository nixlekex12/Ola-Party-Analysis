package com.yy.hiyo.screencapturelive.livehandler;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MovieScreenLiveGuardService extends Service {

    @NotNull
    public static final a c = null;

    @Nullable
    private static Intent d;
    private static long f;
    private static boolean g;

    @Nullable
    private static com.yy.hiyo.screencapturelive.views.b h;

    @Nullable
    private static ServiceConnection i;

    @NotNull
    private final b a;

    @NotNull
    private final com.yy.hiyo.screencapturelive.views.a b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.b();
        }

        private final void b() {
            com.yy.base.logger.m.l("ChannelKeepAliveService", "removeFloatWin", new Object[0]);
            if (MovieScreenLiveGuardService.e() == null) goto L6;
            Object r0 = com.yy.base.g.b.getSystemService("window");
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) r0).removeView(MovieScreenLiveGuardService.e());
            MovieScreenLiveGuardService.i(null);
            return;
        }

        public final void c(@Nullable String r7, @NotNull ServiceConnection r8) {
            Intrinsics.checkNotNullParameter(r8, "connection");
            if (MovieScreenLiveGuardService.c() != null) goto L9;
            com.yy.base.logger.m.l("ChannelKeepAliveService", "startForegroundService", new Object[0]);
            com.yy.base.logger.m.l("ChannelKeepAliveService", "start foreground Service channelName: %s", new Object[]{r7});
            MovieScreenLiveGuardService.g(new Intent(com.yy.base.g.b, MovieScreenLiveGuardService.class));     // Catch: Exception -> L7
            Intent r3 = MovieScreenLiveGuardService.c();     // Catch: Exception -> L7
            Intrinsics.e(r3);     // Catch: Exception -> L7
            r3.putExtra("channel_name", r7);     // Catch: Exception -> L7
            Context r9 = com.yy.base.g.b;     // Catch: Exception -> L7
            Intent r4 = MovieScreenLiveGuardService.c();     // Catch: Exception -> L7
            Intrinsics.e(r4);     // Catch: Exception -> L7
            r9.bindService(r4, r8, 1);     // Catch: Exception -> L7
            MovieScreenLiveGuardService.f(r8);     // Catch: Exception -> L7
        L7:
            e = move-exception;
            com.yy.base.logger.m.l("ChannelKeepAliveService", "startForegroundService e=%s", new Object[]{e.toString()});
        L9:
            MovieScreenLiveGuardService.h(false);
        }

        public final void d() {
            if (MovieScreenLiveGuardService.c() != null) goto L5;
        L11:
            b();
            return;
        L5:
            if (MovieScreenLiveGuardService.b() == null) goto L11;
            MovieScreenLiveGuardService.h(true);
            long r3 = -1;
            if (MovieScreenLiveGuardService.d() == (-1)) goto L10;
            r3 = ((long) AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL) - (System.currentTimeMillis() - MovieScreenLiveGuardService.d());
        L10:
            com.yy.base.logger.m.l("ChannelKeepAliveService", "stop foreground Service interval: %d, sStartForegroundTime: %d", new Object[]{Long.valueOf(r3), Long.valueOf(MovieScreenLiveGuardService.d())});
            Context r0 = com.yy.base.g.b;
            ServiceConnection r1 = MovieScreenLiveGuardService.b();
            Intrinsics.e(r1);
            r0.unbindService(r1);
            MovieScreenLiveGuardService.f(null);
            MovieScreenLiveGuardService.g(null);
            goto L11
        }
    }

    public final class b extends Binder {

        @Nullable
        private com.yy.hiyo.screencapturelive.views.a a;
        final /* synthetic */ MovieScreenLiveGuardService b;

        public b(MovieScreenLiveGuardService r1) {
            this.b = r1;
        }

        @Nullable
        public final com.yy.hiyo.screencapturelive.views.a a() {
            return this.a;
        }

        public final void b(@NotNull com.yy.hiyo.screencapturelive.views.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.a = r2;
        }

        public final void c(boolean r2) {
            com.yy.hiyo.screencapturelive.views.b r0 = MovieScreenLiveGuardService.e();
            if (r0 == null) goto L6;
            r0.gc(r2);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.screencapturelive.views.a {
        final /* synthetic */ MovieScreenLiveGuardService a;

        c(MovieScreenLiveGuardService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screencapturelive.views.a
        public void onClick() {
            com.yy.hiyo.screencapturelive.views.a r0 = MovieScreenLiveGuardService.a(this.a).a();
            if (r0 == null) goto L6;
            r0.onClick();
            return;
        }
    }

    static {
        c = new a(null);
        f = -1;
    }

    public MovieScreenLiveGuardService() {
        this.a = new b(this);
        this.b = new c(this);
    }

    public static final /* synthetic */ b a(MovieScreenLiveGuardService r0) {
        return r0.a;
    }

    public static final /* synthetic */ ServiceConnection b() {
        return i;
    }

    public static final /* synthetic */ Intent c() {
        return d;
    }

    public static final /* synthetic */ long d() {
        return f;
    }

    public static final /* synthetic */ com.yy.hiyo.screencapturelive.views.b e() {
        return h;
    }

    public static final /* synthetic */ void f(ServiceConnection r0) {
        i = r0;
    }

    public static final /* synthetic */ void g(Intent r0) {
        d = r0;
    }

    public static final /* synthetic */ void h(boolean r0) {
        g = r0;
    }

    public static final /* synthetic */ void i(com.yy.hiyo.screencapturelive.views.b r0) {
        h = r0;
    }

    private final Notification k(String r5) {
        Context r0 = com.yy.base.g.b;
        Object r1 = com.yy.base.g.b.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager r2 = (NotificationManager) r1;
        NotificationCompat.d r3 = new NotificationCompat.d(r0, "default");
        r3.r(r5);
        r3.q(x0.k(R.string.channel_tips_foreground_service));
        int r6 = Build.VERSION.SDK_INT;
        if (r6 <= 27) goto L5;
        int r4 = R.drawable.push_logo_white;
    L6:
        r3.I(r4);
        Notification r7 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r7, "builder.build()");
        if (r6 < 26) goto L9;
        androidx.browser.trusted.c.a(r2, new NotificationChannel("default", "default", 4));
    L9:
        r7.when = System.currentTimeMillis();
        r7.flags |= 16;
        return r7;
    L5:
        r4 = R.drawable.push_logo;
        goto L6
    }

    private final void l(Intent r5) {
        com.yy.base.logger.m.l("ChannelKeepAliveService", "startFgService", new Object[0]);
        String r6 = r5.getStringExtra("channel_name");
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.channel_title_foreground_service);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.chann…title_foreground_service)");
        String r7 = String.format(r2, Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        startForeground(123457, k(r7));
    }

    private final void m() {
        com.yy.base.logger.m.l("ChannelKeepAliveService", "startFloatWin", new Object[0]);
        Object r1 = getSystemService("window");
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager r2 = (WindowManager) r1;
        if (h != null) goto L5;
        Context r4 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r4, "sApplicationContext");
        h = new com.yy.hiyo.screencapturelive.views.b(r4, this.b);
    L5:
        com.yy.hiyo.screencapturelive.views.b r3 = h;
        Intrinsics.e(r3);
        r3.setVisibility(0);
        WindowManager.LayoutParams r5 = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT < 26) goto L8;
        int r6 = 2038;
    L9:
        r5.type = r6;
        r5.format = 1;
        r5.flags = 40;
        r5.gravity = 51;
        r5.width = -2;
        r5.height = -2;
        r2.addView(h, r5);     // Catch: WindowManager.BadTokenException -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChannelKeepAliveService", "添加悬浮窗异常", new Object[0]);
        return;
    L8:
        r6 = AdError.CACHE_ERROR_CODE;
        goto L9
    }

    public final void j() {
        Intent r0 = d;
        Object[] r1 = new Object[2];
        if (r0 != null) goto L5;
        boolean r4 = true;
    L6:
        r1[0] = Boolean.valueOf(r4);
        if (r0 != null) goto L9;
        String r3 = "";
    L10:
        r1[1] = r3;
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onBind intent is null: %s  channelNameL %s", r1);
        if (r0 == null) goto L14;
        l(r0);
        m();
        return;
    L14:
        return;
    L9:
        r3 = r0.getStringExtra("channel_name");
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@NotNull Intent r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        j();
        return this.a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onDestroy", new Object[0]);
        stopForeground(true);
        a.a(c);
    }

    @Override // android.app.Service
    public void onTaskRemoved(@NotNull Intent r3) {
        Intrinsics.checkNotNullParameter(r3, "rootIntent");
        super.onTaskRemoved(r3);
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onTaskRemoved", new Object[0]);
        stopForeground(true);
        a.a(c);
    }
}
