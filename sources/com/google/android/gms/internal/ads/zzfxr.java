package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfxr implements zzfyh {
    protected zzfxr() {
    }

    public static zzfxr zzc(char r1) {
        return new zzfxo(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzfyh
    @Deprecated
    public final /* synthetic */ boolean zza(Object r1) {
        return zzb(((Character) r1).charValue());
    }

    public abstract boolean zzb(char r1);
}
