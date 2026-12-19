package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzys extends zzdl {
    public static final zzys zzF = null;

    @Deprecated
    public static final zzys zzG = null;

    @Deprecated
    public static final zzn zzH = null;
    private static final String zzX = null;
    private static final String zzY = null;
    private static final String zzZ = null;
    private static final String zzaa = null;
    private static final String zzab = null;
    private static final String zzac = null;
    private static final String zzad = null;
    private static final String zzae = null;
    private static final String zzaf = null;
    private static final String zzag = null;
    private static final String zzah = null;
    private static final String zzai = null;
    private static final String zzaj = null;
    private static final String zzak = null;
    private static final String zzal = null;
    private static final String zzam = null;
    private static final String zzan = null;
    private static final String zzao = null;
    private static final String zzap = null;
    public final boolean zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final boolean zzR;
    public final boolean zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final boolean zzV;
    public final boolean zzW;
    private final SparseArray zzaq;
    private final SparseBooleanArray zzar;

    static {
        zzys r1 = new zzys(new zzyq());
        zzF = r1;
        zzG = r1;
        zzX = Integer.toString(1000, 36);
        zzY = Integer.toString(1001, 36);
        zzZ = Integer.toString(1002, 36);
        zzaa = Integer.toString(1003, 36);
        zzab = Integer.toString(1004, 36);
        zzac = Integer.toString(1005, 36);
        zzad = Integer.toString(1006, 36);
        zzae = Integer.toString(1007, 36);
        zzaf = Integer.toString(1008, 36);
        zzag = Integer.toString(1009, 36);
        zzah = Integer.toString(1010, 36);
        zzai = Integer.toString(1011, 36);
        zzaj = Integer.toString(1012, 36);
        zzak = Integer.toString(1013, 36);
        zzal = Integer.toString(1014, 36);
        zzam = Integer.toString(1015, 36);
        zzan = Integer.toString(1016, 36);
        zzao = Integer.toString(1017, 36);
        zzap = Integer.toString(1018, 36);
        zzH = new zzyo();
    }

    private zzys(zzyq r3) {
        super(r3);
        this.zzI = zzyq.zzw(r3);
        this.zzJ = false;
        this.zzK = zzyq.zzs(r3);
        this.zzL = false;
        this.zzM = zzyq.zzu(r3);
        this.zzN = false;
        this.zzO = false;
        this.zzP = false;
        this.zzQ = false;
        this.zzR = zzyq.zzq(r3);
        this.zzS = zzyq.zzt(r3);
        this.zzT = zzyq.zzv(r3);
        this.zzU = false;
        this.zzV = zzyq.zzr(r3);
        this.zzW = false;
        this.zzaq = zzyq.zzn(r3);
        this.zzar = zzyq.zzo(r3);
    }

    /* synthetic */ zzys(zzyq r1, zzyr r2) {
        this(r1);
    }

    static /* bridge */ /* synthetic */ SparseArray zza(zzys r0) {
        return r0.zzaq;
    }

    static /* bridge */ /* synthetic */ SparseBooleanArray zzb(zzys r0) {
        return r0.zzar;
    }

    public static zzys zzd(Context r1) {
        return new zzys(new zzyq(r1));
    }

    @Override // com.google.android.gms.internal.ads.zzdl
    public final boolean equals(@Nullable Object r11) {
        if (this != r11) goto L6;
        return true;
    L6:
        if (r11 != null) goto L8;
    L52:
        return false;
    L8:
        if (zzys.class != r11.getClass()) goto L52;
        zzys r12 = (zzys) r11;
        if (super.equals(r12) == false) goto L52;
        if (this.zzI != r12.zzI) goto L52;
        if (this.zzK != r12.zzK) goto L52;
        if (this.zzM != r12.zzM) goto L52;
        if (this.zzR != r12.zzR) goto L52;
        if (this.zzS != r12.zzS) goto L52;
        if (this.zzT != r12.zzT) goto L52;
        if (this.zzV != r12.zzV) goto L52;
        SparseBooleanArray r2 = this.zzar;
        SparseBooleanArray r3 = r12.zzar;
        int r4 = r2.size();
        if (r3.size() != r4) goto L52;
        int r5 = 0;
    L29:
        if (r5 >= r4) goto L34;
        if (r3.indexOfKey(r2.keyAt(r5)) < 0) goto L52;
        r5 = r5 + 1;
        goto L29
    L34:
        SparseArray r6 = this.zzaq;
        SparseArray r13 = r12.zzaq;
        int r7 = r6.size();
        if (r13.size() != r7) goto L52;
        int r8 = 0;
    L37:
        if (r8 >= r7) goto L51;
        int r9 = r13.indexOfKey(r6.keyAt(r8));
        if (r9 < 0) goto L52;
        Map r10 = (Map) r6.valueAt(r8);
        Map r14 = (Map) r13.valueAt(r9);
        int r15 = r10.size();
        if (r14.size() != r15) goto L52;
        Iterator r16 = r10.entrySet().iterator();
    L44:
        if (r16.hasNext() == false) goto L50;
        Map.Entry r17 = (Map.Entry) r16.next();
        zzxr r18 = (zzxr) r17.getKey();
        if (r14.containsKey(r18) == false) goto L52;
        if (zzgd.zzG(r17.getValue(), r14.get(r18)) == true) goto L44;
    L50:
        r8 = r8 + 1;
        goto L37
    L51:
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdl
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.zzI ? 1 : 0)) * 961) + (this.zzK ? 1 : 0)) * 961) + (this.zzM ? 1 : 0)) * 28629151) + (this.zzR ? 1 : 0)) * 31) + (this.zzS ? 1 : 0)) * 31) + (this.zzT ? 1 : 0)) * 961) + (this.zzV ? 1 : 0)) * 31;
    }

    public final zzyq zzc() {
        return new zzyq(this, null);
    }

    @Nullable
    @Deprecated
    public final zzyu zze(int r2, zzxr r3) {
        Map r4 = (Map) this.zzaq.get(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (zzyu) r4.get(r3);
    }

    public final boolean zzf(int r2) {
        return this.zzar.get(r2);
    }

    @Deprecated
    public final boolean zzg(int r2, zzxr r3) {
        Map r4 = (Map) this.zzaq.get(r2);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.containsKey(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
