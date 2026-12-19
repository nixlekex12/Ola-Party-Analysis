package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfc extends zzasn {
    static final zzcfc zzb = null;

    static {
        zzb = new zzcfc();
    }

    zzcfc() {
    }

    @Override // com.google.android.gms.internal.ads.zzasn
    public final zzasr zza(String r1, byte[] r2, String r3) {
        if ("moov".equals(r1) == false) goto L7;
        return new zzast();
    L7:
        if ("mvhd".equals(r1) == false) goto L11;
        return new zzasu();
    L11:
        return new zzasv(r1);
    }
}
