package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.net.NetworkRequest;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ JobInfo.Builder a(JobInfo.Builder r0, NetworkRequest r1) {
        return r0.setRequiredNetwork(r1);
    }
}
