package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Nullable;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevb implements zzexw {
    private final zzgge zza;

    @Nullable
    private final ViewGroup zzb;
    private final Context zzc;
    private final Set zzd;

    public zzevb(zzgge r1, @Nullable ViewGroup r2, Context r3, Set r4) {
        this.zza = r1;
        this.zzd = r4;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 22;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeva(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzevc zzc() throws Exception {
        zzbeg r0 = zzbep.zzgb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L11:
        zzbeg r1 = zzbep.zzgc;
        Boolean r2 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L29;
        if (this.zzd.contains("native") == false) goto L29;
        Context r3 = this.zzc;
        if ((r3 instanceof Activity) == false) goto L29;
        Activity r4 = (Activity) r3;
        Window r5 = r4.getWindow();
        if (r5 != null) goto L20;
    L31:
        boolean r6 = false;
        if ((r4.getPackageManager().getActivityInfo(r4.getComponentName(), 0).flags & 512) == 0) goto L25;
        r6 = true;
    L25:
        r2 = Boolean.valueOf(r6);     // Catch: PackageManager.NameNotFoundException -> L30
    L27:
        return new zzevc(r2);
    L20:
        if ((r5.getAttributes().flags & 16777216) == 0) goto L31;
        r2 = Boolean.TRUE;
    L29:
        return new zzevc(null);
    L5:
        if (this.zzb == null) goto L11;
        if (this.zzd.contains("banner") == false) goto L11;
        return new zzevc(Boolean.valueOf(this.zzb.isHardwareAccelerated()));
    }
}
