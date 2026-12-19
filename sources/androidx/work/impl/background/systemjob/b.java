package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobInfo$TriggerContentUri;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ JobInfo.Builder a(JobInfo.Builder r0, JobInfo$TriggerContentUri r1) {
        return r0.addTriggerContentUri(r1);
    }
}
