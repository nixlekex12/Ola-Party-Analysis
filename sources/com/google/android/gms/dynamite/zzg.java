package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzg implements DynamiteModule.VersionPolicy {
    zzg() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r0 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r1 = r5.zza(r3, r4);
        r0.localVersion = r1;
        if (r1 == 0) goto L5;
        r0.selection = -1;
    L8:
        return r0;
    L5:
        int r6 = r5.zzb(r3, r4, true);
        r0.remoteVersion = r6;
        if (r6 == 0) goto L8;
        r0.selection = 1;
        goto L8
    }
}
