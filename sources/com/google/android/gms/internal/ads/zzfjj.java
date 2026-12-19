package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "PoolConfigurationCreator")
public final class zzfjj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfjj> CREATOR = null;

    @Nullable
    public final Context zza;
    public final zzfjg zzb;

    @SafeParcelable.Field(id = 2)
    public final int zzc;

    @SafeParcelable.Field(id = 3)
    public final int zzd;

    @SafeParcelable.Field(id = 4)
    public final int zze;

    @SafeParcelable.Field(id = 5)
    public final String zzf;
    public final int zzg;
    private final zzfjg[] zzh;

    @SafeParcelable.Field(getter = "getFormatInt", id = 1)
    private final int zzi;

    @SafeParcelable.Field(getter = "getPoolDiscardStrategyInt", id = 6)
    private final int zzj;

    @SafeParcelable.Field(getter = "getPrecacheStartTriggerInt", id = 7)
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    static {
        CREATOR = new zzfjk();
    }

    @SafeParcelable.Constructor
    public zzfjj(@SafeParcelable.Param(id = 1) int r5, @SafeParcelable.Param(id = 2) int r6, @SafeParcelable.Param(id = 3) int r7, @SafeParcelable.Param(id = 4) int r8, @SafeParcelable.Param(id = 5) String r9, @SafeParcelable.Param(id = 6) int r10, @SafeParcelable.Param(id = 7) int r11) {
        zzfjg[] r0 = zzfjg.values();
        this.zzh = r0;
        int[] r1 = zzfjh.zza();
        this.zzl = r1;
        int[] r2 = zzfji.zza();
        this.zzm = r2;
        this.zza = null;
        this.zzi = r5;
        this.zzb = r0[r5];
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzj = r10;
        this.zzg = r1[r10];
        this.zzk = r11;
        int r12 = r2[r11];
    }

    private zzfjj(@Nullable Context r2, zzfjg r3, int r4, int r5, int r6, String r7, String r8, String r9) {
        this.zzh = zzfjg.values();
        this.zzl = zzfjh.zza();
        this.zzm = zzfji.zza();
        this.zza = r2;
        this.zzi = r3.ordinal();
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        int r10 = 2;
        if ("oldest".equals(r8) == false) goto L6;
        r10 = 1;
    L11:
        this.zzg = r10;
        this.zzj = r10 - 1;
        "onAdClosed".equals(r9);
        this.zzk = 0;
        return;
    L6:
        if ("lru".equals(r8) == true) goto L11;
        if ("lfu".equals(r8) == false) goto L11;
        r10 = 3;
        goto L11
    }

    @Nullable
    public static zzfjj zza(zzfjg r10, Context r11) {
        if (r10 != zzfjg.zza) goto L7;
        zzbeg r1 = zzbep.zzgC;
        int r4 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue();
        zzbeg r2 = zzbep.zzgI;
        int r5 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue();
        zzbeg r3 = zzbep.zzgK;
        int r6 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue();
        zzbeg r7 = zzbep.zzgM;
        String r8 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7);
        zzbeg r9 = zzbep.zzgE;
        String r12 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9);
        zzbeg r13 = zzbep.zzgG;
        return new zzfjj(r11, r10, r4, r5, r6, r8, r12, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13));
    L7:
        if (r10 != zzfjg.zzb) goto L11;
        zzbeg r14 = zzbep.zzgD;
        int r15 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r14)).intValue();
        zzbeg r16 = zzbep.zzgJ;
        int r17 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).intValue();
        zzbeg r18 = zzbep.zzgL;
        int r19 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r18)).intValue();
        zzbeg r20 = zzbep.zzgN;
        String r21 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r20);
        zzbeg r22 = zzbep.zzgF;
        String r23 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r22);
        zzbeg r24 = zzbep.zzgH;
        return new zzfjj(r11, r10, r15, r17, r19, r21, r23, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r24));
    L11:
        if (r10 != zzfjg.zzc) goto L14;
        zzbeg r25 = zzbep.zzgQ;
        int r26 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r25)).intValue();
        zzbeg r27 = zzbep.zzgS;
        int r28 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r27)).intValue();
        zzbeg r29 = zzbep.zzgT;
        int r30 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r29)).intValue();
        zzbeg r31 = zzbep.zzgO;
        String r32 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r31);
        zzbeg r33 = zzbep.zzgP;
        String r34 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r33);
        zzbeg r35 = zzbep.zzgR;
        return new zzfjj(r11, r10, r26, r28, r30, r32, r34, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r35));
    L14:
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zzi;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeInt(r4, 2, this.zzc);
        SafeParcelWriter.writeInt(r4, 3, this.zzd);
        SafeParcelWriter.writeInt(r4, 4, this.zze);
        SafeParcelWriter.writeString(r4, 5, this.zzf, false);
        SafeParcelWriter.writeInt(r4, 6, this.zzj);
        SafeParcelWriter.writeInt(r4, 7, this.zzk);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
