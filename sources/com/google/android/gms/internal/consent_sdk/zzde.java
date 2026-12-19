package com.google.android.gms.internal.consent_sdk;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzde extends zzda implements Set {

    @CheckForNull
    private transient zzdd zza;

    zzde() {
    }

    static int zzf(int r6) {
        int r7 = Math.max(r6, 2);
        if (r7 >= 751619276) goto L10;
        int r0 = Integer.highestOneBit(r7 - 1);
    L5:
        r0 = r0 + r0;
        if ((((double) r0) * 0.7d) < r7) goto L5;
        return r0;
    L10:
        if (r7 >= 1073741824) goto L13;
        return 1073741824;
    L13:
        throw new IllegalArgumentException("collection too large");
    }

    public static zzde zzi() {
        return zzdh.zza;
    }

    public static zzde zzj(Object r0, Object r1, Object r2, Object r3) {
        return zzl(4, new Object[]{"IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String"});
    }

    private static zzde zzl(int r13, Object... r14) {
        if (r13 == 0) goto L35;
        if (r13 == 1) goto L32;
        int r2 = zzf(r13);
        Object[] r6 = new Object[r2];
        int r7 = r2 - 1;
        int r3 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r3 >= r13) goto L19;
        Object r4 = r14[r3];
        if (r4 == null) goto L18;
        int r9 = r4.hashCode();
        int r10 = zzcz.zza(r9);
    L10:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L12;
        if (r12.equals(r4) == true) goto L16;
        r10 = r10 + 1;
    L16:
        r3 = r3 + 1;
        goto L6
    L12:
        r14[r8] = r4;
        r6[r11] = r4;
        r5 = r5 + r9;
        r8 = r8 + 1;
        goto L16
    L18:
        throw new NullPointerException("at index " + r3);
    L19:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L24;
        Object r15 = r14[0];
        Objects.requireNonNull(r15);
        return new zzdi(r15);
    L24:
        if (zzf(r8) < (r2 / 2)) goto L31;
        if (r8 >= 3) goto L29;
        r14 = Arrays.copyOf(r14, r8);
    L29:
        return new zzdh(r14, r5, r6, r7, r8);
    L31:
        return zzl(r8, r14);
    L32:
        Object r16 = r14[0];
        Objects.requireNonNull(r16);
        return new zzdi(r16);
    L35:
        return zzdh.zza;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzde) == true) goto L8;
    L15:
        if (r5 != this) goto L18;
        return true;
    L18:
        if ((r5 instanceof Set) == false) goto L26;
        Set r6 = (Set) r5;
        if (size() != r6.size()) goto L26;
        if (containsAll(r6) == false) goto L26;
        return true;
    L26:
        return false;
    L8:
        if (zzk() == false) goto L15;
        if (((zzde) r5).zzk() == false) goto L15;
        if (hashCode() == r5.hashCode()) goto L15;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator r0 = iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L10;
        Object r3 = r0.next();
        if (r3 == null) goto L8;
        int r4 = r3.hashCode();
    L9:
        r2 = r2 + r4;
        goto L4
    L8:
        r4 = 0;
        goto L9
    L10:
        return r2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzda, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzda
    public abstract zzdj zzd();

    public final zzdd zzg() {
        zzdd r0 = this.zza;
        if (r0 != null) goto L6;
        zzdd r1 = zzh();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }

    zzdd zzh() {
        Object[] r0 = toArray();
        int r1 = zzdd.zzd;
        return zzdd.zzg(r0, r0.length);
    }

    boolean zzk() {
        return false;
    }
}
