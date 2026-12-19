package com.yy.pushsvc.service;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import com.yy.pushsvc.util.PushThreadPool;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(21)
public class KeepLiveJobService extends JobService {
    public KeepLiveJobService() {
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters r2) {
        PushThreadPool.getPool().execute(new AnonymousClass1(this));
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters r1) {
        return false;
    }
}
