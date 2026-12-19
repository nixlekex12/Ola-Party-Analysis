package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zze implements DynamiteModule.VersionPolicy.IVersions {
    zze() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
    public final int zza(Context r1, String r2) {
        return DynamiteModule.getLocalVersion(r1, r2);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
    public final int zzb(Context r1, String r2, boolean r3) throws DynamiteModule.LoadingException {
        return DynamiteModule.zza(r1, r2, r3);
    }
}
