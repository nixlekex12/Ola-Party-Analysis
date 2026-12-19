package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "AdRequestInfoParcelCreator")
public final class zzbws extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbws> CREATOR = null;

    @SafeParcelable.Field(id = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final long zzA;

    @SafeParcelable.Field(id = 33)
    public final String zzB;

    @SafeParcelable.Field(id = 34)
    public final float zzC;

    @SafeParcelable.Field(id = 35)
    public final int zzD;

    @SafeParcelable.Field(id = 36)
    public final int zzE;

    @SafeParcelable.Field(id = 37)
    public final boolean zzF;

    @SafeParcelable.Field(id = 39)
    public final String zzG;

    @SafeParcelable.Field(id = BuildConfig.VERSION_CODE)
    public final boolean zzH;

    @SafeParcelable.Field(id = 41)
    public final String zzI;

    @SafeParcelable.Field(id = 42)
    public final boolean zzJ;

    @SafeParcelable.Field(id = 43)
    public final int zzK;

    @SafeParcelable.Field(id = 44)
    public final Bundle zzL;

    @SafeParcelable.Field(id = 45)
    public final String zzM;

    @Nullable
    @SafeParcelable.Field(id = 46)
    public final com.google.android.gms.ads.internal.client.zzdu zzN;

    @SafeParcelable.Field(id = 47)
    public final boolean zzO;

    @SafeParcelable.Field(id = 48)
    public final Bundle zzP;

    @Nullable
    @SafeParcelable.Field(id = 49)
    public final String zzQ;

    @Nullable
    @SafeParcelable.Field(id = 50)
    public final String zzR;

    @Nullable
    @SafeParcelable.Field(id = 51)
    public final String zzS;

    @SafeParcelable.Field(id = 52)
    public final boolean zzT;

    @SafeParcelable.Field(id = 53)
    public final List zzU;

    @SafeParcelable.Field(id = 54)
    public final String zzV;

    @SafeParcelable.Field(id = 55)
    public final List zzW;

    @SafeParcelable.Field(id = 56)
    public final int zzX;

    @SafeParcelable.Field(id = 57)
    public final boolean zzY;

    @SafeParcelable.Field(id = 58)
    public final boolean zzZ;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 59)
    public final boolean zzaa;

    @SafeParcelable.Field(id = 60)
    public final ArrayList zzab;

    @SafeParcelable.Field(id = 61)
    public final String zzac;

    @SafeParcelable.Field(id = 63)
    public final zzbnz zzad;

    @Nullable
    @SafeParcelable.Field(id = 64)
    public final String zzae;

    @SafeParcelable.Field(id = 65)
    public final Bundle zzaf;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final Bundle zzb;

    @SafeParcelable.Field(id = 3)
    public final com.google.android.gms.ads.internal.client.zzl zzc;

    @SafeParcelable.Field(id = 4)
    public final com.google.android.gms.ads.internal.client.zzq zzd;

    @SafeParcelable.Field(id = 5)
    public final String zze;

    @SafeParcelable.Field(id = 6)
    public final ApplicationInfo zzf;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public final PackageInfo zzg;

    @SafeParcelable.Field(id = 8)
    public final String zzh;

    @SafeParcelable.Field(id = 9)
    public final String zzi;

    @SafeParcelable.Field(id = 10)
    public final String zzj;

    @SafeParcelable.Field(id = 11)
    public final VersionInfoParcel zzk;

    @SafeParcelable.Field(id = 12)
    public final Bundle zzl;

    @SafeParcelable.Field(id = 13)
    public final int zzm;

    @SafeParcelable.Field(id = 14)
    public final List zzn;

    @SafeParcelable.Field(id = 15)
    public final Bundle zzo;

    @SafeParcelable.Field(id = 16)
    public final boolean zzp;

    @SafeParcelable.Field(id = 18)
    public final int zzq;

    @SafeParcelable.Field(id = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final int zzr;

    @SafeParcelable.Field(id = 20)
    public final float zzs;

    @SafeParcelable.Field(id = 21)
    public final String zzt;

    @SafeParcelable.Field(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final long zzu;

    @SafeParcelable.Field(id = AvailableCode.ERROR_NO_ACTIVITY)
    public final String zzv;

    @Nullable
    @SafeParcelable.Field(id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final List zzw;

    @SafeParcelable.Field(id = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final String zzx;

    @SafeParcelable.Field(id = AvailableCode.HMS_IS_SPOOF)
    public final zzbhk zzy;

    @SafeParcelable.Field(id = 30)
    public final List zzz;

    static {
        CREATOR = new zzbwt();
    }

    @SafeParcelable.Constructor
    zzbws(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) Bundle r5, @SafeParcelable.Param(id = 3) com.google.android.gms.ads.internal.client.zzl r6, @SafeParcelable.Param(id = 4) com.google.android.gms.ads.internal.client.zzq r7, @SafeParcelable.Param(id = 5) String r8, @SafeParcelable.Param(id = 6) ApplicationInfo r9, @SafeParcelable.Param(id = 7) PackageInfo r10, @SafeParcelable.Param(id = 8) String r11, @SafeParcelable.Param(id = 9) String r12, @SafeParcelable.Param(id = 10) String r13, @SafeParcelable.Param(id = 11) VersionInfoParcel r14, @SafeParcelable.Param(id = 12) Bundle r15, @SafeParcelable.Param(id = 13) int r16, @SafeParcelable.Param(id = 14) List r17, @SafeParcelable.Param(id = 15) Bundle r18, @SafeParcelable.Param(id = 16) boolean r19, @SafeParcelable.Param(id = 18) int r20, @SafeParcelable.Param(id = ConnectionResult.SERVICE_MISSING_PERMISSION) int r21, @SafeParcelable.Param(id = 20) float r22, @SafeParcelable.Param(id = 21) String r23, @SafeParcelable.Param(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT) long r24, @SafeParcelable.Param(id = AvailableCode.ERROR_NO_ACTIVITY) String r26, @SafeParcelable.Param(id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP) List r27, @SafeParcelable.Param(id = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED) String r28, @SafeParcelable.Param(id = AvailableCode.HMS_IS_SPOOF) zzbhk r29, @SafeParcelable.Param(id = 30) List r30, @SafeParcelable.Param(id = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE) long r31, @SafeParcelable.Param(id = 33) String r33, @SafeParcelable.Param(id = 34) float r34, @SafeParcelable.Param(id = BuildConfig.VERSION_CODE) boolean r35, @SafeParcelable.Param(id = 35) int r36, @SafeParcelable.Param(id = 36) int r37, @SafeParcelable.Param(id = 37) boolean r38, @SafeParcelable.Param(id = 39) String r39, @SafeParcelable.Param(id = 41) String r40, @SafeParcelable.Param(id = 42) boolean r41, @SafeParcelable.Param(id = 43) int r42, @SafeParcelable.Param(id = 44) Bundle r43, @SafeParcelable.Param(id = 45) String r44, @SafeParcelable.Param(id = 46) com.google.android.gms.ads.internal.client.zzdu r45, @SafeParcelable.Param(id = 47) boolean r46, @SafeParcelable.Param(id = 48) Bundle r47, @Nullable @SafeParcelable.Param(id = 49) String r48, @Nullable @SafeParcelable.Param(id = 50) String r49, @Nullable @SafeParcelable.Param(id = 51) String r50, @SafeParcelable.Param(id = 52) boolean r51, @SafeParcelable.Param(id = 53) List r52, @SafeParcelable.Param(id = 54) String r53, @SafeParcelable.Param(id = 55) List r54, @SafeParcelable.Param(id = 56) int r55, @SafeParcelable.Param(id = 57) boolean r56, @SafeParcelable.Param(id = 58) boolean r57, @SafeParcelable.Param(id = 59) boolean r58, @SafeParcelable.Param(id = 60) ArrayList r59, @SafeParcelable.Param(id = 61) String r60, @SafeParcelable.Param(id = 63) zzbnz r61, @Nullable @SafeParcelable.Param(id = 64) String r62, @SafeParcelable.Param(id = 65) Bundle r63) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r12;
        this.zzj = r13;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r16;
        this.zzn = r17;
        if (r30 != null) goto L5;
        List r1 = Collections.emptyList();
    L6:
        this.zzz = r1;
        this.zzo = r18;
        this.zzp = r19;
        this.zzq = r20;
        this.zzr = r21;
        this.zzs = r22;
        this.zzt = r23;
        this.zzu = r24;
        this.zzv = r26;
        if (r27 != null) goto L9;
        List r2 = Collections.emptyList();
    L10:
        this.zzw = r2;
        this.zzx = r28;
        this.zzy = r29;
        this.zzA = r31;
        this.zzB = r33;
        this.zzC = r34;
        this.zzH = r35;
        this.zzD = r36;
        this.zzE = r37;
        this.zzF = r38;
        this.zzG = r39;
        this.zzI = r40;
        this.zzJ = r41;
        this.zzK = r42;
        this.zzL = r43;
        this.zzM = r44;
        this.zzN = r45;
        this.zzO = r46;
        this.zzP = r47;
        this.zzQ = r48;
        this.zzR = r49;
        this.zzS = r50;
        this.zzT = r51;
        this.zzU = r52;
        this.zzV = r53;
        this.zzW = r54;
        this.zzX = r55;
        this.zzY = r56;
        this.zzZ = r57;
        this.zzaa = r58;
        this.zzab = r59;
        this.zzac = r60;
        this.zzad = r61;
        this.zzae = r62;
        this.zzaf = r63;
        return;
    L9:
        r2 = Collections.unmodifiableList(r27);
        goto L10
    L5:
        r1 = Collections.unmodifiableList(r30);
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeInt(r7, 1, r0);
        SafeParcelWriter.writeBundle(r7, 2, this.zzb, false);
        SafeParcelWriter.writeParcelable(r7, 3, this.zzc, r8, false);
        SafeParcelWriter.writeParcelable(r7, 4, this.zzd, r8, false);
        SafeParcelWriter.writeString(r7, 5, this.zze, false);
        SafeParcelWriter.writeParcelable(r7, 6, this.zzf, r8, false);
        SafeParcelWriter.writeParcelable(r7, 7, this.zzg, r8, false);
        SafeParcelWriter.writeString(r7, 8, this.zzh, false);
        SafeParcelWriter.writeString(r7, 9, this.zzi, false);
        SafeParcelWriter.writeString(r7, 10, this.zzj, false);
        SafeParcelWriter.writeParcelable(r7, 11, this.zzk, r8, false);
        SafeParcelWriter.writeBundle(r7, 12, this.zzl, false);
        SafeParcelWriter.writeInt(r7, 13, this.zzm);
        SafeParcelWriter.writeStringList(r7, 14, this.zzn, false);
        SafeParcelWriter.writeBundle(r7, 15, this.zzo, false);
        SafeParcelWriter.writeBoolean(r7, 16, this.zzp);
        SafeParcelWriter.writeInt(r7, 18, this.zzq);
        SafeParcelWriter.writeInt(r7, 19, this.zzr);
        SafeParcelWriter.writeFloat(r7, 20, this.zzs);
        SafeParcelWriter.writeString(r7, 21, this.zzt, false);
        SafeParcelWriter.writeLong(r7, 25, this.zzu);
        SafeParcelWriter.writeString(r7, 26, this.zzv, false);
        SafeParcelWriter.writeStringList(r7, 27, this.zzw, false);
        SafeParcelWriter.writeString(r7, 28, this.zzx, false);
        SafeParcelWriter.writeParcelable(r7, 29, this.zzy, r8, false);
        SafeParcelWriter.writeStringList(r7, 30, this.zzz, false);
        SafeParcelWriter.writeLong(r7, 31, this.zzA);
        SafeParcelWriter.writeString(r7, 33, this.zzB, false);
        SafeParcelWriter.writeFloat(r7, 34, this.zzC);
        SafeParcelWriter.writeInt(r7, 35, this.zzD);
        SafeParcelWriter.writeInt(r7, 36, this.zzE);
        SafeParcelWriter.writeBoolean(r7, 37, this.zzF);
        SafeParcelWriter.writeString(r7, 39, this.zzG, false);
        SafeParcelWriter.writeBoolean(r7, 40, this.zzH);
        SafeParcelWriter.writeString(r7, 41, this.zzI, false);
        SafeParcelWriter.writeBoolean(r7, 42, this.zzJ);
        SafeParcelWriter.writeInt(r7, 43, this.zzK);
        SafeParcelWriter.writeBundle(r7, 44, this.zzL, false);
        SafeParcelWriter.writeString(r7, 45, this.zzM, false);
        SafeParcelWriter.writeParcelable(r7, 46, this.zzN, r8, false);
        SafeParcelWriter.writeBoolean(r7, 47, this.zzO);
        SafeParcelWriter.writeBundle(r7, 48, this.zzP, false);
        SafeParcelWriter.writeString(r7, 49, this.zzQ, false);
        SafeParcelWriter.writeString(r7, 50, this.zzR, false);
        SafeParcelWriter.writeString(r7, 51, this.zzS, false);
        SafeParcelWriter.writeBoolean(r7, 52, this.zzT);
        SafeParcelWriter.writeIntegerList(r7, 53, this.zzU, false);
        SafeParcelWriter.writeString(r7, 54, this.zzV, false);
        SafeParcelWriter.writeStringList(r7, 55, this.zzW, false);
        SafeParcelWriter.writeInt(r7, 56, this.zzX);
        SafeParcelWriter.writeBoolean(r7, 57, this.zzY);
        SafeParcelWriter.writeBoolean(r7, 58, this.zzZ);
        SafeParcelWriter.writeBoolean(r7, 59, this.zzaa);
        SafeParcelWriter.writeStringList(r7, 60, this.zzab, false);
        SafeParcelWriter.writeString(r7, 61, this.zzac, false);
        SafeParcelWriter.writeParcelable(r7, 63, this.zzad, r8, false);
        SafeParcelWriter.writeString(r7, 64, this.zzae, false);
        SafeParcelWriter.writeBundle(r7, 65, this.zzaf, false);
        SafeParcelWriter.finishObjectHeader(r7, r1);
    }
}
