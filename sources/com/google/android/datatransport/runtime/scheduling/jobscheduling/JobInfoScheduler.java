package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public class JobInfoScheduler implements WorkScheduler {
    private final SchedulerConfig config;
    private final Context context;
    private final EventStore eventStore;

    public JobInfoScheduler(Context r1, EventStore r2, SchedulerConfig r3) {
        this.context = r1;
        this.eventStore = r2;
        this.config = r3;
    }

    private boolean isJobServiceOn(JobScheduler r5, int r6, int r7) {
        Iterator<JobInfo> r8 = r5.getAllPendingJobs().iterator();
    L4:
        if (r8.hasNext() == false) goto L14;
        JobInfo r0 = r8.next();
        int r2 = r0.getExtras().getInt("attemptNumber");
        if (r0.getId() != r6) goto L4;
        if (r2 < r7) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    @VisibleForTesting
    int getJobId(TransportContext r5) {
        Adler32 r0 = new Adler32();
        r0.update(this.context.getPackageName().getBytes(Charset.forName("UTF-8")));
        r0.update(r5.getBackendName().getBytes(Charset.forName("UTF-8")));
        r0.update(ByteBuffer.allocate(4).putInt(PriorityMapping.toInt(r5.getPriority())).array());
        if (r5.getExtras() == null) goto L6;
        r0.update(r5.getExtras());
    L6:
        return (int) r0.getValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void schedule(TransportContext r2, int r3) {
        schedule(r2, r3, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void schedule(TransportContext r13, int r14, boolean r15) {
        ComponentName r0 = new ComponentName(this.context, JobInfoSchedulerService.class);
        JobScheduler r1 = (JobScheduler) this.context.getSystemService("jobscheduler");
        int r2 = getJobId(r13);
        if (r15 == false) goto L5;
    L8:
        long r10 = this.eventStore.getNextCallTime(r13);
        JobInfo.Builder r16 = this.config.configureJob(new JobInfo.Builder(r2, r0), r13.getPriority(), r10, r14);
        PersistableBundle r3 = new PersistableBundle();
        r3.putInt("attemptNumber", r14);
        r3.putString("backendName", r13.getBackendName());
        r3.putInt(RemoteMessageConst.Notification.PRIORITY, PriorityMapping.toInt(r13.getPriority()));
        if (r13.getExtras() == null) goto L11;
        r3.putString("extras", Base64.encodeToString(r13.getExtras(), 0));
    L11:
        r16.setExtras(r3);
        Logging.d("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{r13, Integer.valueOf(r2), Long.valueOf(this.config.getScheduleDelay(r13.getPriority(), r10, r14)), Long.valueOf(r10), Integer.valueOf(r14)});
        r1.schedule(r16.build());
        return;
    L5:
        if (isJobServiceOn(r1, r2, r14) == false) goto L8;
        Logging.d("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", r13);
    }
}
