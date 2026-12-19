package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public AlarmManagerSchedulerBroadcastReceiver() {
    }

    public static /* synthetic */ void a() {
        lambda$onReceive$0();
    }

    private static /* synthetic */ void lambda$onReceive$0() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r5, Intent r6) {
        String r0 = r6.getData().getQueryParameter("backendName");
        String r1 = r6.getData().getQueryParameter("extras");
        int r2 = Integer.valueOf(r6.getData().getQueryParameter(RemoteMessageConst.Notification.PRIORITY)).intValue();
        int r7 = r6.getExtras().getInt("attemptNumber");
        TransportRuntime.initialize(r5);
        TransportContext.Builder r8 = TransportContext.builder().setBackendName(r0).setPriority(PriorityMapping.valueOf(r2));
        if (r1 == null) goto L5;
        r8.setExtras(Base64.decode(r1, 0));
    L5:
        TransportRuntime.getInstance().getUploader().upload(r8.build(), r7, new a());
    }
}
