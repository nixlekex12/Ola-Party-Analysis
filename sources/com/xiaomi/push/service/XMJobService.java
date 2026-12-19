package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class XMJobService extends Service {
    static Service a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IBinder f627a;

    @TargetApi(21)
    static class a extends JobService {
        Binder a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Handler f628a;

        /* JADX INFO: renamed from: com.xiaomi.push.service.XMJobService$a$a, reason: collision with other inner class name */
        private static class HandlerC0703a extends Handler {
            JobService a;

            HandlerC0703a(JobService r2) {
                super(r2.getMainLooper());
                this.a = r2;
            }

            @Override // android.os.Handler
            public void handleMessage(Message r4) {
                if (r4.what != 1) goto L10;
                JobParameters r5 = (JobParameters) r4.obj;
                com.xiaomi.channel.commonutils.logger.b.m189a("Job finished " + r5.getJobId());
                this.a.jobFinished(r5, false);
                if (r5.getJobId() != 1) goto L9;
                com.xiaomi.push.bc.a(false);
                return;
            L9:
                return;
            }
        }

        a(Service r5) {
            this.a = (Binder) com.xiaomi.push.z.a(this, "onBind", new Object[]{new Intent()});
            com.xiaomi.push.z.a(this, "attachBaseContext", new Object[]{r5});
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters r3) {
            com.xiaomi.channel.commonutils.logger.b.m189a("Job started " + r3.getJobId());
            Intent r0 = new Intent(this, XMPushService.class);
            r0.setAction("com.xiaomi.push.timer");
            r0.setPackage(getPackageName());
            startService(r0);
            if (this.f628a != null) goto L5;
            this.f628a = new HandlerC0703a(this);
        L5:
            Handler r1 = this.f628a;
            r1.sendMessage(Message.obtain(r1, 1, r3));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters r3) {
            com.xiaomi.channel.commonutils.logger.b.m189a("Job stop " + r3.getJobId());
            return false;
        }
    }

    static {
    }

    public XMJobService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        IBinder r2 = this.f627a;
        if (r2 == null) goto L6;
        return r2;
    L6:
        return new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f627a = new a(this).a;
        a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a = null;
    }
}
