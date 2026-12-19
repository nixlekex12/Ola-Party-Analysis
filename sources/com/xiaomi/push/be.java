package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class be implements bc.a {
    JobScheduler a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f187a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f188a;

    be(Context r2) {
        this.f187a = r2;
        this.a = (JobScheduler) r2.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.bc.a
    public void a() {
        this.f188a = false;
        this.a.cancel(1);
    }

    void a(long r5) {
        JobInfo.Builder r0 = new JobInfo.Builder(1, new ComponentName(this.f187a.getPackageName(), XMJobService.class.getName()));
        r0.setMinimumLatency(r5);
        r0.setOverrideDeadline(r5);
        r0.setRequiredNetworkType(1);
        r0.setPersisted(false);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + r0.build().getId() + " in " + r5);
        this.a.schedule(r0.build());
    }

    @Override // com.xiaomi.push.bc.a
    public void a(boolean r5) {
        if (r5 == false) goto L4;
    L6:
        long r0 = by.b();
        if (r5 == false) goto L9;
        a();
        r0 = r0 - (SystemClock.elapsedRealtime() % r0);
    L9:
        this.f188a = true;
        a(r0);
        return;
    L4:
        if (this.f188a == true) goto L6;
    }

    @Override // com.xiaomi.push.bc.a
    /* JADX INFO: renamed from: a */
    public boolean mo370a() {
        return this.f188a;
    }
}
