package com.yy.pushsvc.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class ForegroundLiveService extends Service {
    private static volatile int iconId;

    public static class InnerService extends Service {
        public InnerService() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent r1) {
            return null;
        }

        @Override // android.app.Service
        @TargetApi(16)
        public int onStartCommand(Intent r3, int r4, int r5) {
            PushLog.inst().log("InnerService.onStartCommand");
        L7:
            e = move-exception;
            e.printStackTrace();
        L10:
            return super.onStartCommand(r3, r4, r5);
        L4:
            if (ForegroundLiveService.access$000() == 0) goto L10;
            Notification.Builder r0 = new Notification.Builder(this);     // Catch: Exception -> L7
            r0.setSmallIcon(ForegroundLiveService.access$000());     // Catch: Exception -> L7
            startForeground(1, r0.build());     // Catch: Exception -> L7
            stopForeground(true);     // Catch: Exception -> L7
            stopSelf();     // Catch: Exception -> L7
            goto L10
        }
    }

    static {
    }

    public ForegroundLiveService() {
    }

    static /* synthetic */ int access$000() {
        return iconId;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r4, int r5, int r6) {
        if (Build.VERSION.SDK_INT >= 24) goto L11;
        int r0 = getPackageManager().getPackageInfo(getPackageName(), 0).applicationInfo.icon;     // Catch: Exception -> L8
        if (r0 == 0) goto L11;
        iconId = r0;     // Catch: Exception -> L8
        Notification.Builder r1 = new Notification.Builder(this);     // Catch: Exception -> L8
        r1.setSmallIcon(iconId);     // Catch: Exception -> L8
        startForeground(1, r1.build());     // Catch: Exception -> L8
        startService(new Intent(this, InnerService.class));     // Catch: Exception -> L8
        PushLog.inst().log("ForegroundLiveService.onStartCommand start InnerService");     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
    L11:
        return super.onStartCommand(r4, r5, r6);
    }
}
