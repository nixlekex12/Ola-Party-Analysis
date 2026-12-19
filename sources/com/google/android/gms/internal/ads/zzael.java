package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzael {
    private final zzfu zza;

    public zzael() {
        this.zza = new zzfu(10);
    }

    @Nullable
    public final zzcd zza(zzadv r8, @Nullable zzaho r9) throws IOException {
        zzcd r1 = null;
        int r2 = 0;
    L15:
        zzadi r4 = (zzadi) r8;     // Catch: EOFException -> L14
        r4.zzm(this.zza.zzM(), 0, 10, false);     // Catch: EOFException -> L14
        this.zza.zzK(0);
        if (this.zza.zzo() != 4801587) goto L12;
        this.zza.zzL(3);
        int r3 = this.zza.zzl();
        int r5 = r3 + 10;
        if (r1 != null) goto L10;
        byte[] r6 = new byte[r5];
        System.arraycopy(this.zza.zzM(), 0, r6, 0, 10);
        ((zzadi) r8).zzm(r6, 10, r3, false);
        r1 = zzahq.zza(r6, r5, r9, new zzagr());
    L11:
        r2 = r2 + r5;
        goto L15
    L10:
        ((zzadi) r8).zzl(r3, false);
    L12:
        r8.zzj();
        ((zzadi) r8).zzl(r2, false);
        return r1;
    }
}
