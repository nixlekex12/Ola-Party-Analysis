package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes3.dex */
final class zzfdu implements zzgfp {
    zzfdu(zzfdw r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
        com.google.android.gms.ads.internal.util.zze.zza("Notification of cache hit failed.");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* synthetic */ void zzb(@NullableDecl Object r1) {
        Void r2 = (Void) r1;
        com.google.android.gms.ads.internal.util.zze.zza("Notification of cache hit successful.");
    }
}
