package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzo extends Enum implements zzg {
    public static final zzo zza = null;
    private static final AtomicReference zzb = null;
    private static final /* synthetic */ zzo[] zzc = null;

    static {
        zzo r0 = new zzo("INSTANCE", 0);
        zza = r0;
        zzc = new zzo[]{r0};
        zzb = new AtomicReference(null);
    }

    private zzo(String r1, int r2) {
        super("INSTANCE", 0);
    }

    public static zzo[] values() {
        return (zzo[]) zzc.clone();
    }

    @Override // com.google.android.play.core.splitinstall.zzg
    @Nullable
    public final zzh zza() {
        return (zzh) zzb.get();
    }

    public final void zzb(zzh r2) {
        zzb.set(r2);
    }
}
