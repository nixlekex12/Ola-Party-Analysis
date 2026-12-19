package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzh implements DynamiteModule.VersionPolicy {
    zzh() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r0 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r1 = 0;
        int r6 = r5.zzb(r3, r4, false);
        r0.remoteVersion = r6;
        if (r6 == 0) goto L6;
        r1 = 1;
    L6:
        r0.selection = r1;
        return r0;
    }
}
