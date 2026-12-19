package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtr {
    private final zzgtk zza;
    private final List zzb;

    @Nullable
    private final Integer zzc;

    /* synthetic */ zzgtr(zzgtk r1, List r2, Integer r3, zzgtq r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgtr) == true) goto L5;
        return false;
    L5:
        zzgtr r5 = (zzgtr) r4;
        if (this.zza.equals(r5.zza) == true) goto L8;
    L13:
        return false;
    L8:
        if (this.zzb.equals(r5.zzb) == false) goto L13;
        if (Objects.equals(this.zzc, r5.zzc) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", new Object[]{this.zza, this.zzb, this.zzc});
    }
}
