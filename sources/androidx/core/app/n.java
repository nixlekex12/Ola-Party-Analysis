package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n {
    public static /* bridge */ /* synthetic */ JobWorkItem a(JobParameters r0) {
        return r0.dequeueWork();
    }
}
