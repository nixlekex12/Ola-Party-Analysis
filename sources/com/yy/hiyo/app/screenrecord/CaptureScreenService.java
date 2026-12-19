package com.yy.hiyo.app.screenrecord;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.browser.trusted.c;
import androidx.browser.trusted.g;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.u0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.MainActivity;
import com.yy.hiyo.channel.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class CaptureScreenService extends Service {
    private int a;
    private Intent b;
    private MediaProjectionManager c;
    private MediaProjection d;

    public CaptureScreenService() {
    }

    private void a() {
        Notification.Builder r0 = new Notification.Builder(getApplicationContext());
        r0.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, MainActivity.class), u0.a(134217728))).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher_foreground)).setSmallIcon(R.mipmap.ic_launcher_foreground).setContentText("is running......").setWhen(System.currentTimeMillis());
        int r1 = Build.VERSION.SDK_INT;
        if (r1 < 26) goto L5;
        g.a(r0, "notification_id");
    L5:
        if (r1 < 26) goto L7;
        c.a((NotificationManager) getSystemService(RemoteMessageConst.NOTIFICATION), new NotificationChannel("notification_id", "notification_name", 2));
    L7:
        Notification r2 = r0.build();
        r2.defaults = 1;
        startForeground(1100, r2);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
        m.l("CaptureScreenService", "SERVICE ONDESTROY", new Object[0]);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r7, int r8, int r9) {
        a();
        if (r7 != null) goto L5;
        this.a = -1;
        this.b = new Intent();
        m.l("CaptureScreenService", "intent is null", new Object[0]);
    L6:
        MediaProjectionManager r2 = (MediaProjectionManager) getSystemService("media_projection");
        this.c = r2;
        int r3 = this.a;
        Intent r4 = this.b;
        Objects.requireNonNull(r4);
        this.d = r2.getMediaProjection(r3, r4);
        z.i().l(y.b(b.x, this.d));
        m.l("CaptureScreenService", "onStartCommand", new Object[0]);
        return super.onStartCommand(r7, r8, r9);
    L5:
        this.a = r7.getIntExtra("code", -1);
        this.b = (Intent) r7.getParcelableExtra(RemoteMessageConst.DATA);
        goto L6
    }
}
