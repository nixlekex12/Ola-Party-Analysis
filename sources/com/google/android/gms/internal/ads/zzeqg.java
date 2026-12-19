package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqg implements zzexv {
    public final Context zza;
    public final com.google.android.gms.ads.internal.client.zzq zzb;
    public final List zzc;

    public zzeqg(Context r1, com.google.android.gms.ads.internal.client.zzq r2, List r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r6) {
        Bundle r7 = (Bundle) r6;
        if (((Boolean) zzbgn.zza.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        Bundle r1 = new Bundle();
        com.google.android.gms.ads.internal.zzu.zzp();
        String r3 = null;
        ActivityManager r2 = (ActivityManager) this.zza.getSystemService("activity");     // Catch: Exception -> L19
        if (r2 == null) goto L20;
        List<ActivityManager.RunningTaskInfo> r4 = r2.getRunningTasks(1);     // Catch: Exception -> L19
        if (r4 == null) goto L20;
        if (r4.isEmpty() == true) goto L20;
        ActivityManager.RunningTaskInfo r5 = r4.get(0);     // Catch: Exception -> L19
        if (r5 == null) goto L20;
        ComponentName r8 = r5.topActivity;     // Catch: Exception -> L19
        if (r8 == null) goto L20;
        r3 = r8.getClassName();     // Catch: Exception -> L19
    L20:
        r1.putString("activity", r3);
        Bundle r0 = new Bundle();
        r0.putInt("width", this.zzb.zze);
        r0.putInt("height", this.zzb.zzb);
        r1.putBundle("size", r0);
        if (this.zzc.isEmpty() == true) goto L23;
        List r9 = this.zzc;
        r1.putParcelableArray("parents", (Parcelable[]) r9.toArray(new Parcelable[r9.size()]));
    L23:
        r7.putBundle("view_hierarchy", r1);
    }
}
