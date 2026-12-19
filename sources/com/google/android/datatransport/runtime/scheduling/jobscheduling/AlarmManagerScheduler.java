package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmManagerScheduler implements WorkScheduler {
    private AlarmManager alarmManager;
    private final Clock clock;
    private final SchedulerConfig config;
    private final Context context;
    private final EventStore eventStore;

    @VisibleForTesting
    AlarmManagerScheduler(Context r1, EventStore r2, AlarmManager r3, Clock r4, SchedulerConfig r5) {
        this.context = r1;
        this.eventStore = r2;
        this.alarmManager = r3;
        this.clock = r4;
        this.config = r5;
    }

    public AlarmManagerScheduler(Context r8, EventStore r9, Clock r10, SchedulerConfig r11) {
        this(r8, r9, (AlarmManager) r8.getSystemService("alarm"), r10, r11);
    }

    @VisibleForTesting
    boolean isJobServiceOn(Intent r4) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        int r0 = 603979776;
    L7:
        if (PendingIntent.getBroadcast(this.context, 0, r4, r0) == null) goto L10;
        return true;
    L10:
        return false;
    L5:
        r0 = 536870912;
        goto L7
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void schedule(TransportContext r2, int r3) {
        schedule(r2, r3, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void schedule(TransportContext r9, int r10, boolean r11) {
        Uri.Builder r0 = new Uri.Builder();
        r0.appendQueryParameter("backendName", r9.getBackendName());
        r0.appendQueryParameter(RemoteMessageConst.Notification.PRIORITY, String.valueOf(PriorityMapping.toInt(r9.getPriority())));
        if (r9.getExtras() == null) goto L5;
        r0.appendQueryParameter("extras", Base64.encodeToString(r9.getExtras(), 0));
    L5:
        Intent r1 = new Intent(this.context, AlarmManagerSchedulerBroadcastReceiver.class);
        r1.setData(r0.build());
        r1.putExtra("attemptNumber", r10);
        if (r11 == false) goto L8;
    L11:
        long r3 = this.eventStore.getNextCallTime(r9);
        long r5 = this.config.getScheduleDelay(r9.getPriority(), r3, r10);
        Logging.d("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{r9, Long.valueOf(r5), Long.valueOf(r3), Integer.valueOf(r10)});
        Context r12 = this.context;
        if (Build.VERSION.SDK_INT < 23) goto L14;
        int r13 = 67108864;
    L15:
        this.alarmManager.set(3, this.clock.getTime() + r5, PendingIntent.getBroadcast(r12, 0, r1, r13));
        return;
    L14:
        r13 = 0;
        goto L15
    L8:
        if (isJobServiceOn(r1) == false) goto L11;
        Logging.d("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", r9);
    }
}
