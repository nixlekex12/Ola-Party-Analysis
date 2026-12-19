package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzl implements DynamiteModule.VersionPolicy {
    zzl() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context r5, String r6, DynamiteModule.VersionPolicy.IVersions r7) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult r0 = new DynamiteModule.VersionPolicy.SelectionResult();
        int r1 = r7.zza(r5, r6);
        r0.localVersion = r1;
        int r2 = 1;
        int r3 = 0;
        if (r1 == 0) goto L5;
        int r8 = r7.zzb(r5, r6, false);
    L6:
        r0.remoteVersion = r8;
        int r9 = r0.localVersion;
        if (r9 != 0) goto L10;
        if (r8 != 0) goto L11;
        r2 = 0;
    L14:
        r0.selection = r2;
        return r0;
    L11:
        if (r8 >= r3) goto L14;
        r2 = -1;
        goto L14
    L10:
        r3 = r9;
        goto L11
    L5:
        r8 = r7.zzb(r5, r6, true);
        goto L6
    }
}
