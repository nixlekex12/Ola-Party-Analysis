package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtn {

    @Nullable
    private ArrayList zza;
    private zzgtk zzb;

    @Nullable
    private Integer zzc;

    public zzgtn() {
        this.zza = new ArrayList();
        this.zzb = zzgtk.zza;
        this.zzc = null;
    }

    public final zzgtn zza(zzghk r9, int r10, String r11, String r12) {
        ArrayList r0 = this.zza;
        if (r0 == null) goto L7;
        r0.add(new zzgtp(r9, r10, r11, r12, null));
        return this;
    L7:
        throw new IllegalStateException("addEntry cannot be called after build()");
    }

    public final zzgtn zzb(zzgtk r2) {
        if (this.zza == null) goto L7;
        this.zzb = r2;
        return this;
    L7:
        throw new IllegalStateException("setAnnotations cannot be called after build()");
    }

    public final zzgtn zzc(int r2) {
        if (this.zza == null) goto L7;
        this.zzc = Integer.valueOf(r2);
        return this;
    L7:
        throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
    }

    public final zzgtr zzd() throws GeneralSecurityException {
        if (this.zza == null) goto L16;
        Integer r0 = this.zzc;
        if (r0 == null) goto L13;
        int r1 = r0.intValue();
        ArrayList r2 = this.zza;
        int r3 = r2.size();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L12;
        int r5 = ((zzgtp) r2.get(r4)).zza();
        r4 = r4 + 1;
        if (r5 != r1) goto L7;
    L12:
        throw new GeneralSecurityException("primary key ID is not present in entries");
    L13:
        zzgtr r6 = new zzgtr(this.zzb, Collections.unmodifiableList(this.zza), this.zzc, null);
        this.zza = null;
        return r6;
    L16:
        throw new IllegalStateException("cannot call build() twice");
    }
}
