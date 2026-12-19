package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzf implements DynamiteModule.VersionPolicy {
    zzf() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r4, String r5, DynamiteModule.VersionPolicy.IVersions r6) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r0 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r2 = r6.zzb(r4, r5, true);
        r0.remoteVersion = r2;
        if (r2 == 0) goto L5;
        r0.selection = 1;
    L8:
        return r0;
    L5:
        int r7 = r6.zza(r4, r5);
        r0.localVersion = r7;
        if (r7 == 0) goto L8;
        r0.selection = -1;
        goto L8
    }
}
