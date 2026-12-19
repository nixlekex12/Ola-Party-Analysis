package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzbma {
    @Nullable
    public static final Intent zza(Uri r0, Context r1, zzaxd r2, View r3, zzfhs r4) {
        if (r0 != null) goto L5;
        return null;
    L5:
        Intent r5 = new Intent("android.intent.action.VIEW");
        r5.addFlags(268435456);
        r5.setData(r0);
        r5.setAction("android.intent.action.VIEW");
        return r5;
    }

    public static final Intent zzb(Intent r0, ResolveInfo r1, Context r2, zzaxd r3, View r4, zzfhs r5) {
        Intent r6 = new Intent(r0);
        ActivityInfo r7 = r1.activityInfo;
        r6.setClassName(r7.packageName, r7.name);
        return r6;
    }

    @VisibleForTesting
    public static final ResolveInfo zzc(Intent r6, Context r7, zzaxd r8, View r9, zzfhs r10) {
        return zzd(r6, new ArrayList(), r7, r8, r9, r10);
    }

    @Nullable
    @VisibleForTesting
    public static final ResolveInfo zzd(Intent r1, ArrayList r2, Context r3, zzaxd r4, View r5, zzfhs r6) {
        ResolveInfo r7 = null;
        PackageManager r8 = r3.getPackageManager();     // Catch: Throwable -> L18
        if (r8 != null) goto L6;
        return null;
    L6:
        List<ResolveInfo> r9 = r8.queryIntentActivities(r1, 65536);     // Catch: Throwable -> L18
        ResolveInfo r10 = r8.resolveActivity(r1, 65536);     // Catch: Throwable -> L18
        if (r9 == null) goto L16;
        if (r10 == null) goto L16;
        int r11 = 0;
    L11:
        if (r11 >= r9.size()) goto L16;
        ResolveInfo r12 = r9.get(r11);     // Catch: Throwable -> L18
        if (r10.activityInfo.name.equals(r12.activityInfo.name) == true) goto L14;
        r11 = r11 + 1;     // Catch: Throwable -> L18
        goto L11
    L14:
        r7 = r10;
    L16:
        r2.addAll(r9);     // Catch: Throwable -> L18
    L20:
        return r7;
    L18:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent");
        goto L20
    }
}
