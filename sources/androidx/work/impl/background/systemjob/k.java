package androidx.work.impl.background.systemjob;

import android.app.job.JobParameters;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ Uri[] a(JobParameters r0) {
        return r0.getTriggeredContentUris();
    }
}
