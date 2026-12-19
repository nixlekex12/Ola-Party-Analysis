package com.google.android.gms.internal.ads;

import android.view.InputEvent;
import androidx.annotation.VisibleForTesting;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsi {

    @Nullable
    private InputEvent zza;

    @VisibleForTesting
    public zzdsi() {
    }

    @Nullable
    public final InputEvent zza() {
        return this.zza;
    }

    public final void zzb(InputEvent r1) {
        this.zza = r1;
    }
}
