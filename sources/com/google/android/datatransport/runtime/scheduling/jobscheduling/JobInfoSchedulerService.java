package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public class JobInfoSchedulerService extends JobService {
    public JobInfoSchedulerService() {
    }

    public static /* synthetic */ void a(JobInfoSchedulerService r0, JobParameters r1) {
        r0.lambda$onStartJob$0(r1);
    }

    private /* synthetic */ void lambda$onStartJob$0(JobParameters r2) {
        jobFinished(r2, false);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters r6) {
        String r0 = r6.getExtras().getString("backendName");
        String r1 = r6.getExtras().getString("extras");
        int r2 = r6.getExtras().getInt(RemoteMessageConst.Notification.PRIORITY);
        int r3 = r6.getExtras().getInt("attemptNumber");
        TransportRuntime.initialize(getApplicationContext());
        TransportContext.Builder r4 = TransportContext.builder().setBackendName(r0).setPriority(PriorityMapping.valueOf(r2));
        if (r1 == null) goto L5;
        r4.setExtras(Base64.decode(r1, 0));
    L5:
        TransportRuntime.getInstance().getUploader().upload(r4.build(), r3, new b(this, r6));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters r1) {
        return true;
    }
}
