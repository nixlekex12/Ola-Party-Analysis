package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzig implements Parcelable {
    public static final Parcelable.Creator<zzig> CREATOR = null;
    private final zzhh zza;
    private final AutocompleteActivityMode zzb;
    private final AutocompleteSessionToken zzc;
    private boolean zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private long zzq;
    private final zzcn zzr;

    static {
        CREATOR = new zzie();
    }

    /* synthetic */ zzig(Parcel r1, zzif r2) {
        this.zza = (zzhh) r1.readParcelable(zzhh.class.getClassLoader());
        this.zzb = (AutocompleteActivityMode) r1.readParcelable(AutocompleteActivityMode.class.getClassLoader());
        this.zzc = (AutocompleteSessionToken) r1.readParcelable(AutocompleteSessionToken.class.getClassLoader());
        this.zzj = zzC(r1);
        this.zzd = zzC(r1);
        this.zze = zzC(r1);
        this.zzi = r1.readInt();
        this.zzf = r1.readInt();
        this.zzg = r1.readInt();
        this.zzk = zzC(r1);
        this.zzh = r1.readInt();
        this.zzl = zzjd.zzb(r1.readString());
        this.zzm = r1.readInt();
        this.zzn = r1.readInt();
        this.zzo = zzC(r1);
        this.zzp = r1.readInt();
        this.zzq = r1.readLong();
        this.zzr = new zzcq();
    }

    public zzig(zzhh r1, AutocompleteActivityMode r2, @Nullable String r3, zzcn r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = AutocompleteSessionToken.newInstance();
        this.zzl = zzjd.zzb(r3);
        this.zzi = -1;
        this.zzq = -1;
        this.zzr = r4;
    }

    private final boolean zzB() {
        if (this.zzq == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzC(Parcel r0) {
        if (r0.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(this.zza, r4);
        r3.writeParcelable(this.zzb, r4);
        r3.writeParcelable(this.zzc, r4);
        r3.writeInt(this.zzj ? 1 : 0);
        r3.writeInt(this.zzd ? 1 : 0);
        r3.writeInt(this.zze ? 1 : 0);
        r3.writeInt(this.zzi);
        r3.writeInt(this.zzf);
        r3.writeInt(this.zzg);
        r3.writeInt(this.zzk ? 1 : 0);
        r3.writeInt(this.zzh);
        r3.writeString(this.zzl);
        r3.writeInt(this.zzm);
        r3.writeInt(this.zzn);
        r3.writeInt(this.zzo ? 1 : 0);
        r3.writeInt(this.zzp);
        r3.writeLong(this.zzq);
    }

    public final boolean zzA() {
        return this.zzo;
    }

    public final int zza() {
        return this.zzg;
    }

    public final int zzb() {
        return this.zzf;
    }

    public final int zzc() {
        return this.zzn;
    }

    public final int zzd() {
        return this.zzi;
    }

    public final int zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzp;
    }

    public final int zzg() {
        return this.zzm;
    }

    public final AutocompleteSessionToken zzh() {
        return this.zzc;
    }

    public final zzhh zzi() {
        return this.zza;
    }

    public final AutocompleteActivityMode zzj() {
        return this.zzb;
    }

    public final String zzk() {
        return this.zzl;
    }

    public final void zzl() {
        if (zzB() == true) goto L6;
        this.zzq = this.zzr.zza();
        return;
    }

    public final void zzm() {
        if (zzB() == false) goto L6;
        this.zzp += (int) (this.zzr.zza() - this.zzq);
        this.zzq = -1;
        return;
    }

    public final void zzn() {
        this.zzd = true;
    }

    public final void zzo() {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzk == true) goto L9;
        this.zze = true;
        return;
    }

    public final void zzp() {
        this.zzf++;
    }

    public final void zzq() {
        this.zzk = true;
    }

    public final void zzr() {
        this.zzg++;
    }

    public final void zzs() {
        this.zzh++;
    }

    public final void zzt(String r2) {
        this.zzm++;
        this.zzl = r2;
    }

    public final void zzu(int r2) {
        this.zzj = true;
        this.zzi = r2;
    }

    public final void zzv() {
        this.zzo = true;
    }

    public final void zzw() {
        this.zzn++;
    }

    public final boolean zzx() {
        return this.zzd;
    }

    public final boolean zzy() {
        return this.zze;
    }

    public final boolean zzz() {
        return this.zzj;
    }
}
