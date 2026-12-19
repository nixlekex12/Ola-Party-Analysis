package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.widget.i0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(24)
public final class zzbt {

    @Nullable
    private static final Method zza = null;

    @Nullable
    private static final Method zzb = null;

    static {
        Method r6 = null;
        if (Build.VERSION.SDK_INT >= 24) goto L20;
    L10:
        Method r0 = null;
    L11:
        zza = r0;
        if (Build.VERSION.SDK_INT >= 24) goto L22;
    L18:
        zzb = r6;
        return;
    L22:
        r6 = UserHandle.class.getDeclaredMethod("myUserId", new Class[0]);     // Catch: NoSuchMethodException -> L15
    L16:
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L18;
        Log.e("JobSchedulerCompat", "No myUserId method available");
        goto L18
    L20:
        r0 = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", new Class[]{JobInfo.class, String.class, Integer.TYPE, String.class});     // Catch: NoSuchMethodException -> L7
    L8:
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L10;
        Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
        goto L10
    }

    public static int zza(Context r5, JobInfo r6, String r7, String r8) {
        JobScheduler r9 = (JobScheduler) r5.getSystemService("jobscheduler");
        r9.getClass();
        if (zza == null) goto L34;
        if (i0.a(r5, "android.permission.UPDATE_DEVICE_STATS") != 0) goto L34;
        Method r10 = zzb;
        if (r10 != null) goto L35;
    L19:
        int r11 = 0;
    L20:
        Method r0 = zza;
        if (r0 == null) goto L32;
        Integer r12 = (Integer) r0.invoke(r9, new Object[]{r6, "com.google.android.gms", Integer.valueOf(r11), "UploadAlarm"});     // Catch: Throwable -> L27 IllegalAccessException -> L29
        if (r12 == null) goto L39;
        return r12.intValue();
    L39:
        return 0;
    L27:
        e = move-exception;
        Log.e("UploadAlarm", "error calling scheduleAsPackage", e);
    L32:
        return r9.schedule(r6);
    L35:
        Integer r13 = (Integer) r10.invoke(UserHandle.class, new Object[0]);     // Catch: InvocationTargetException -> L13 Throwable -> L15
        if (r13 == null) goto L19;
        r11 = r13.intValue();     // Catch: InvocationTargetException -> L13 Throwable -> L15
    L15:
        e = move-exception;
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L19;
        Log.e("JobSchedulerCompat", "myUserId invocation illegal", e);
    L34:
        return r9.schedule(r6);
    }
}
