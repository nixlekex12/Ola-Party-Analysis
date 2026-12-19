package com.yy.base.utils.usagestat;

import android.annotation.SuppressLint;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Build;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new a();
        b = "UsageStatHelper";
    }

    private a() {
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 22) goto L18;
    L17:
        return false;
    L18:
        Object r0 = g.b.getSystemService("usagestats");     // Catch: Exception -> L16
        List<UsageStats> r3 = null;
        if ((r0 instanceof UsageStatsManager) == false) goto L7;
        UsageStatsManager r4 = (UsageStatsManager) r0;     // Catch: Exception -> L16
    L8:
        long r8 = System.currentTimeMillis();     // Catch: Exception -> L16
        if (r4 == null) goto L11;
        r3 = r4.queryUsageStats(0, r8 - ((long) 60000), r8);     // Catch: Exception -> L16
    L11:
        if (r3 != null) goto L13;
        r3 = r.m();     // Catch: Exception -> L16
    L13:
        return !r3.isEmpty();
    L7:
        r4 = null;
    L16:
        m.l(b, "checkAppUsePermission fail!", new Object[0]);
        goto L17
    }

    @SuppressLint({"NewApi", "ObsoleteSdkInt"})
    @Nullable
    public final String b() {
        Object r0 = g.b.getSystemService("usagestats");
        if ((r0 instanceof UsageStatsManager) == false) goto L5;
        UsageStatsManager r3 = (UsageStatsManager) r0;
    L6:
        if (r3 == null) goto L34;
        Calendar r1 = Calendar.getInstance();
        long r7 = r1.getTimeInMillis();
        r1.add(2, -1);
        List<UsageStats> r2 = r3.queryUsageStats(4, r1.getTimeInMillis(), r7);
        if (r2 != null) goto L10;
        return null;
    L10:
        if (r2.isEmpty() == true) goto L37;
        Iterator<UsageStats> r4 = r2.iterator();
        UsageStats r5 = null;
    L14:
        if (r4.hasNext() == false) goto L23;
        UsageStats r6 = r4.next();
        if (r6.getPackageName() == null) goto L14;
        long r8 = r6.getLastTimeUsed();
        if (r5 == null) goto L22;
        if (r5.getLastTimeUsed() >= r8) goto L14;
    L22:
        r5 = r6;
        goto L14
    L23:
        if (r5 != null) goto L25;
        return null;
    L25:
        return r5.getPackageName();
    L37:
        return null;
    L34:
        return null;
    L5:
        r3 = null;
        goto L6
    }

    public final void c() {
        Intent r0 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        r0.addFlags(268435456);
        g.b.startActivity(r0);     // Catch: ActivityNotFoundException -> L5
        return;
    L5:
        m.l(b, "Start usage access settings activity fail!", new Object[0]);
    }
}
