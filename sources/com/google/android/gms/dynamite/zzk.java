package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzk implements DynamiteModule.VersionPolicy {
    zzk() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r3, String r4, DynamiteModule.VersionPolicy.IVersions r5) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r0 = new DynamiteModule.VersionPolicy.SelectionResult();
        r0.localVersion = r5.zza(r3, r4);
        int r1 = 1;
        int r6 = r5.zzb(r3, r4, true);
        r0.remoteVersion = r6;
        int r7 = r0.localVersion;
        if (r7 != 0) goto L7;
        if (r6 != 0) goto L6;
        r1 = 0;
    L10:
        r0.selection = r1;
        return r0;
    L6:
        r7 = 0;
    L7:
        if (r6 >= r7) goto L10;
        r1 = -1;
        goto L10
    }
}
