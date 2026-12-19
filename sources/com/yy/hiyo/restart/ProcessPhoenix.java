package com.yy.hiyo.restart;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import androidx.annotation.Nullable;
import androidx.work.impl.utils.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class ProcessPhoenix extends Service {
    public ProcessPhoenix() {
    }

    private static Intent a(Context r3) {
        String r0 = r3.getPackageName();
        Intent r4 = r3.getPackageManager().getLaunchIntentForPackage(r0);
        if (r4 == null) goto L7;
        r4.addFlags(268468224);
        return r4;
    L7:
        throw new IllegalStateException("Unable to determine default activity for " + r0 + ". Does an activity specify the DEFAULT category in its intent filter?");
    }

    static boolean b(Context r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        int r0 = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> r5 = ((ActivityManager) r4.getSystemService("activity")).getRunningAppProcesses();
        if (r5 == null) goto L17;
        Iterator<ActivityManager.RunningAppProcessInfo> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L25;
        ActivityManager.RunningAppProcessInfo r2 = r6.next();
        if (r2.pid != r0) goto L10;
        if (r2.processName.endsWith(":phoenix") == false) goto L10;
        return true;
    L25:
        return false;
    L17:
        return false;
    L5:
        return h.a().endsWith(":phoenix");
    }

    static void c(Context r3) {
        d(r3, new Intent[]{a(r3)});
    }

    static void d(Context r2, Intent... r3) {
        Intent r0 = new Intent(r2, ProcessPhoenix.class);
        r0.addFlags(268435456);
        r0.putParcelableArrayListExtra("phoenix_restart_intents", new ArrayList(Arrays.asList(r3)));
        r2.startService(r0);
        if ((r2 instanceof Activity) == false) goto L5;
        ((Activity) r2).finish();
    L5:
        Runtime.getRuntime().exit(0);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r3, int r4, int r5) {
        ArrayList r0 = r3.getParcelableArrayListExtra("phoenix_restart_intents");
        startActivities((Intent[]) r0.toArray(new Intent[r0.size()]));
        stopSelf();
        Runtime.getRuntime().exit(0);
        return super.onStartCommand(r3, r4, r5);
    }
}
