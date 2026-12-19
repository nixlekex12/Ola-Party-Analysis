package com.yy.hiyo.channel.module.main.enter;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.y5;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.u0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;

/* JADX INFO: loaded from: classes7.dex */
public class ChannelKeepAliveService extends Service {
    private static Intent b = null;
    private static long c = -1;
    private static boolean d = false;
    private static String f = "";
    private static Runnable g;
    private FloatWinPresenter a;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ChannelKeepAliveService.a() == null) goto L6;
            com.yy.base.g.b.stopService(ChannelKeepAliveService.a());
            ChannelKeepAliveService.b(null);
            ChannelKeepAliveService.c(-1);
            ChannelKeepAliveService.d(false);
            return;
        }
    }

    static {
        g = new a();
    }

    public ChannelKeepAliveService() {
        this.a = new FloatWinPresenter();
    }

    static /* synthetic */ Intent a() {
        return b;
    }

    static /* synthetic */ Intent b(Intent r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ long c(long r0) {
        c = r0;
        return r0;
    }

    static /* synthetic */ boolean d(boolean r0) {
        d = r0;
        return r0;
    }

    private boolean e(Uri r8) {
        String r0 = r8.getAuthority();
        String r1 = r8.getPath();
        com.yy.base.logger.m.l("ChannelKeepAliveService", "dealServiceUri authority:" + r0 + " path:" + r1, new Object[0]);
        if ("channel".equals(r0) == true) goto L5;
    L8:
        return false;
    L5:
        if ("/mlbb/gameBackChannel".equals(r1) == false) goto L8;
        com.yy.base.logger.m.l("ChannelKeepAliveService", "mlbb game send msg", new Object[0]);
        String r2 = r8.getQueryParameter("room_id");
        String r3 = r8.getQueryParameter("user_id");
        String r4 = r8.getQueryParameter("avatar_url");
        String r9 = r8.getQueryParameter("deeplink");
        com.yy.base.logger.m.l("ChannelKeepAliveService", "roomId:" + r2 + "user_id:" + r3 + "avatarUrl:" + r4 + "deeplink:" + r9, new Object[0]);
        v.r().e(com.yy.appbase.a.d.F0, new TeamUpInfoBean(r2, r3, r4, r9));
        return true;
    }

    private PendingIntent g() {
        Intent r0 = new Intent();
        r0.setClassName(com.yy.base.g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        r0.putExtra("notification_intent_back_to_channel", true);
        return PendingIntent.getActivity(com.yy.base.g.b, 0, r0, u0.a(268435456));
    }

    private Notification h(String r5, String r6) {
        Context r0 = com.yy.base.g.b;
        NotificationManager r1 = (NotificationManager) com.yy.base.g.b.getSystemService(RemoteMessageConst.NOTIFICATION);
        NotificationCompat.d r2 = new NotificationCompat.d(r0, "default");
        r2.r(r5);
        r2.q(r6);
        int r7 = Build.VERSION.SDK_INT;
        if (r7 <= 27) goto L5;
        int r8 = R.drawable.push_logo_white;
    L6:
        r2.I(r8);
        Notification r9 = r2.b();
        if (r7 < 26) goto L9;
        androidx.browser.trusted.c.a(r1, new NotificationChannel("default", "default", 4));
    L9:
        r9.when = System.currentTimeMillis();
        r9.flags |= 16;
        r9.contentIntent = g();
        return r9;
    L5:
        r8 = R.drawable.push_logo;
        goto L6
    }

    private void i(Intent r9) {
        com.yy.base.logger.m.l("ChannelKeepAliveService", "startFgService", new Object[0]);
        String r1 = r9.getStringExtra("channel_name");
        String r3 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        int r4 = r9.getIntExtra("plugin_mode", 0);
        boolean r10 = r9.getBooleanExtra("audio_record", false);
        if (r4 != 19) goto L13;
        y5.a r5 = y5.b;
        String r6 = r5.a("channel_3d_title_foreground_service");
        String r7 = r5.a("channel_3d_tips_foreground_service");
        if (p1.G(r6) == false) goto L15;
        r3 = String.format(r6, new Object[]{r1});     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelKeepAliveService", e);
    L15:
        if (p1.E(r3) == false) goto L18;
        r3 = String.format(x0.k(R.string.channel_title_foreground_service), new Object[]{r1});
    L18:
        if (p1.E(r7) == false) goto L20;
        r7 = x0.k(R.string.channel_tips_foreground_service);
    L20:
        f(123456, h(r3, r7), r10);
        u.Z(g);
        if (d == false) goto L26;
        g.run();
        return;
    L26:
        return;
    L13:
        r7 = "";
        goto L15
    }

    public static void j(String r5, String r6, boolean r7, int r8, boolean r9, boolean r10) {
        if (b == null) goto L5;
        if (r10 == true) goto L5;
    L13:
        d = false;
        f = r5;
        u.Z(g);
        return;
    L5:
        com.yy.base.logger.m.l("ChannelKeepAliveService", "startForegroundService foreStart: %b, channelName: %s isTeamUpGame: %s", new Object[]{Boolean.valueOf(r10), r6, Boolean.valueOf(r7)});
        Intent r0 = new Intent(com.yy.base.g.b, ChannelKeepAliveService.class);     // Catch: Exception -> L11
        b = r0;     // Catch: Exception -> L11
        r0.putExtra("channel_name", r6);     // Catch: Exception -> L11
        b.putExtra("pre_made_game", r7);     // Catch: Exception -> L11
        b.putExtra("plugin_mode", r8);     // Catch: Exception -> L11
        b.putExtra("audio_record", r9);     // Catch: Exception -> L11
        if (Build.VERSION.SDK_INT < 26) goto L9;
        androidx.core.content.h.a(com.yy.base.g.b, b);     // Catch: Exception -> L11
        c = System.currentTimeMillis();     // Catch: Exception -> L11
    L15:
        goto L13
    L9:
        com.yy.base.g.b.startService(b);     // Catch: Exception -> L11
        c = -1;     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.l("ChannelKeepAliveService", "startForegroundService e=%s", new Object[]{e.toString()});
        goto L13
    }

    public static void k(String r6) {
        if (b != null) goto L5;
        return;
    L5:
        if (p1.k(r6, f) == false) goto L7;
    L8:
        d = true;
        long r2 = -1;
        if (c == (-1)) goto L12;
        r2 = 5000 - (System.currentTimeMillis() - c);
    L12:
        com.yy.base.logger.m.l("ChannelKeepAliveService", "stop foreground Service interval: %d, sStartForegroundTime: %d", new Object[]{Long.valueOf(r2), Long.valueOf(c)});
        if (r2 <= 0) goto L15;
        u.X(g, r2 + 500);
    L16:
        f = "";
        return;
    L15:
        g.run();
        goto L16
    L7:
        if (p1.E(f) == true) goto L8;
    }

    protected void f(int r6, Notification r7, boolean r8) {
        com.yy.base.logger.m.l("ChannelKeepAliveService", "doStartForeground audioRecord: %b", new Object[]{Boolean.valueOf(r8)});
    L16:
        th = move-exception;
        com.yy.base.logger.m.c("ChannelKeepAliveService", "start fg service error", th, new Object[0]);
        return;
    L5:
        if (Build.VERSION.SDK_INT >= 30) goto L7;
        startForeground(r6, r7);     // Catch: Throwable -> L16
    L19:
        return;
    L7:
        if (r8 == false) goto L9;
        int r9 = 130;
    L22:
        startForeground(r6, r7, r9);     // Catch: Exception -> L12 Throwable -> L16
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelKeepAliveService", "doStartForeground", e, new Object[0]);     // Catch: Throwable -> L16
        startForeground(r6, r7, 2);     // Catch: Throwable -> L16
        goto L19
    L9:
        r9 = 2;
        goto L22
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onDestroy", new Object[0]);
        stopForeground(true);
        this.a.I();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r5, int r6, int r7) {
        Object[] r8 = new Object[3];
        boolean r9 = true;
        if (r5 != null) goto L5;
        boolean r1 = true;
    L6:
        r8[0] = Boolean.valueOf(r1);
        if (r5 != null) goto L9;
        String r2 = "";
    L10:
        r8[1] = r2;
        if (r5 != null) goto L13;
    L15:
        r9 = false;
    L16:
        r8[2] = Boolean.valueOf(r9);
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onStartCommand intent is null: %s  channelNameL %s  isTeamUpGame: %b", r8);
        if (r5 == null) goto L23;
        Uri r10 = r5.getData();
        if (r10 == null) goto L23;
        if (e(r10) == false) goto L23;
        return 0;
    L23:
        if (r5 == null) goto L25;
        i(r5);
    L25:
        if (r5 != null) goto L27;
    L29:
        return 0;
    L27:
        if (r5.getBooleanExtra("pre_made_game", false) == false) goto L29;
        this.a.S();
        goto L29
    L13:
        if (r5.getBooleanExtra("pre_made_game", false) == false) goto L15;
    L9:
        r2 = r5.getStringExtra("channel_name");
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent r3) {
        super.onTaskRemoved(r3);
        com.yy.base.logger.m.l("ChannelKeepAliveService", "onTaskRemoved", new Object[0]);
        stopForeground(true);
    }
}
