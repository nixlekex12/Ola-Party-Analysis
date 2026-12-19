package com.google.android.libraries.places.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzna extends zznb {
    final zzmx zzb;

    @CheckForNull
    final Character zzc;

    zzna(zzmx r4, @CheckForNull Character r5) {
        this.zzb = r4;
        if (r5 == null) goto L8;
        r5.charValue();
        if (r4.zzb('=') == false) goto L8;
        boolean r6 = false;
    L9:
        if (r6 == false) goto L13;
        this.zzc = r5;
        return;
    L13:
        throw new IllegalArgumentException(zzjd.zza("Padding character %s was already in alphabet", new Object[]{r5}));
    L8:
        r6 = true;
        goto L9
    }

    zzna(String r2, String r3, @CheckForNull Character r4) {
        this(new zzmx(r2, r3.toCharArray()), r4);
    }

    public final boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof zzna) == false) goto L13;
        zzna r5 = (zzna) r4;
        if (this.zzb.equals(r5.zzb) == false) goto L13;
        Character r0 = this.zzc;
        Character r6 = r5.zzc;
        if (r0 == r6) goto L11;
        if (r0 == null) goto L13;
        if (r0.equals(r6) == false) goto L13;
        return true;
    L11:
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zzb.hashCode();
        Character r1 = this.zzc;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 ^ r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder("BaseEncoding.");
        r0.append(this.zzb);
        if ((8 % this.zzb.zzb) == 0) goto L10;
        if (this.zzc != null) goto L7;
        String r1 = ".omitPadding()";
    L8:
        r0.append(r1);
        goto L10
    L7:
        r0.append(".withPadChar('");
        r0.append(this.zzc);
        r1 = "')";
    L10:
        return r0.toString();
    }

    @Override // com.google.android.libraries.places.internal.zznb
    void zza(Appendable r3, byte[] r4, int r5, int r6) throws IOException {
        int r0 = 0;
        zziy.zzi(0, r6, r4.length);
    L3:
        if (r0 >= r6) goto L5;
        zzc(r3, r4, r0, Math.min(this.zzb.zzd, r6 - r0));
        r0 = r0 + this.zzb.zzd;
        goto L3
    }

    @Override // com.google.android.libraries.places.internal.zznb
    final int zzb(int r4) {
        zzmx r0 = this.zzb;
        return r0.zzc * zzadj.zza(r4, r0.zzd, RoundingMode.CEILING);
    }

    final void zzc(Appendable r8, byte[] r9, int r10, int r11) throws IOException {
        zziy.zzi(r10, r10 + r11, r9.length);
        int r1 = 0;
        if (r11 > this.zzb.zzd) goto L5;
        boolean r0 = true;
    L6:
        zziy.zzd(r0);
        long r2 = 0;
        int r3 = 0;
    L8:
        if (r3 >= r11) goto L10;
        r2 = (r2 | ((long) (r9[r10 + r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) << 8;
        r3 = r3 + 1;
        goto L8
    L10:
        int r12 = ((r11 + 1) * 8) - this.zzb.zzb;
    L12:
        if (r1 >= (r11 * 8)) goto L15;
        long r5 = r2 >>> (r12 - r1);
        zzmx r13 = this.zzb;
        r8.append(r13.zza(r13.zza & ((int) r5)));
        r1 = r1 + this.zzb.zzb;
        goto L12
    L15:
        if (this.zzc != null) goto L17;
        return;
    L17:
        if (r1 >= (this.zzb.zzd * 8)) goto L23;
        this.zzc.charValue();
        r8.append('=');
        r1 = r1 + this.zzb.zzb;
        goto L17
    L23:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
