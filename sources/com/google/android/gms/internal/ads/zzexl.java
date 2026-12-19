package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexl implements zzexw {
    private final zzgge zza;
    private final Context zzb;
    private final VersionInfoParcel zzc;

    @Nullable
    private final String zzd;

    zzexl(zzgge r1, Context r2, VersionInfoParcel r3, @Nullable String r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 35;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzexk(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzexm zzc() throws Exception {
        boolean r1 = Wrappers.packageManager(this.zzb).isCallerInstantApp();
        com.google.android.gms.ads.internal.zzu.zzp();
        boolean r2 = com.google.android.gms.ads.internal.util.zzt.zzE(this.zzb);
        String r3 = this.zzc.afmaVersion;
        com.google.android.gms.ads.internal.zzu.zzp();
        boolean r4 = com.google.android.gms.ads.internal.util.zzt.zzF();
        com.google.android.gms.ads.internal.zzu.zzp();
        ApplicationInfo r0 = this.zzb.getApplicationInfo();
        if (r0 != null) goto L5;
        int r5 = 0;
    L6:
        Context r6 = this.zzb;
        String r8 = this.zzd;
        return new zzexm(r1, r2, r3, r4, r5, DynamiteModule.getRemoteVersion(r6, ModuleDescriptor.MODULE_ID), DynamiteModule.getLocalVersion(r6, ModuleDescriptor.MODULE_ID), r8);
    L5:
        r5 = r0.targetSdkVersion;
        goto L6
    }
}
