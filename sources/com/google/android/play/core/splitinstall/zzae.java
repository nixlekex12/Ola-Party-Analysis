package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae implements zzcb {
    private final zzcb zza;

    public zzae(zzcb r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    @Nullable
    public final /* bridge */ /* synthetic */ Object zza() {
        File r0 = (File) this.zza.zza();
        if (r0 != null) goto L7;
        return null;
    L7:
        return com.google.android.play.core.splitinstall.testing.zzaa.zza(r0);
    }
}
