package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdx {
    private final Context zza;

    public zzbdx(Context r2) {
        Preconditions.checkNotNull(r2, "Context can not be null");
        this.zza = r2;
    }

    public final boolean zza(Intent r3) {
        Preconditions.checkNotNull(r3, "Intent can not be null");
        if (this.zza.getPackageManager().queryIntentActivities(r3, 0).isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzb() {
        return zza(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
    }

    public final boolean zzc() {
        Callable r0 = new zzbdw();
        if (((Boolean) com.google.android.gms.ads.internal.util.zzch.zza(this.zza, r0)).booleanValue() == true) goto L5;
        return false;
    L5:
        if (Wrappers.packageManager(this.zza).checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L10;
        return true;
    L10:
        return false;
    }
}
