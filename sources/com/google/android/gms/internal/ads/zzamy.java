package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzamy {

    @Nullable
    private String zza;
    private int zzb;
    private boolean zzc;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private float zzk;

    @Nullable
    private String zzl;
    private int zzm;
    private int zzn;

    @Nullable
    private Layout.Alignment zzo;

    @Nullable
    private Layout.Alignment zzp;
    private int zzq;

    @Nullable
    private zzamr zzr;
    private float zzs;

    public zzamy() {
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = -1;
        this.zzi = -1;
        this.zzj = -1;
        this.zzm = -1;
        this.zzn = -1;
        this.zzq = -1;
        this.zzs = Float.MAX_VALUE;
    }

    public final zzamy zzA(boolean r1) {
        this.zzq = r1 ? 1 : 0;
        return this;
    }

    public final zzamy zzB(@Nullable zzamr r1) {
        this.zzr = r1;
        return this;
    }

    public final zzamy zzC(boolean r1) {
        this.zzg = r1 ? 1 : 0;
        return this;
    }

    @Nullable
    public final String zzD() {
        return this.zza;
    }

    @Nullable
    public final String zzE() {
        return this.zzl;
    }

    public final boolean zzF() {
        if (this.zzq != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzG() {
        return this.zze;
    }

    public final boolean zzH() {
        return this.zzc;
    }

    public final boolean zzI() {
        if (this.zzf != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzJ() {
        if (this.zzg != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final float zza() {
        return this.zzk;
    }

    public final float zzb() {
        return this.zzs;
    }

    public final int zzc() {
        if (this.zze == false) goto L7;
        return this.zzd;
    L7:
        throw new IllegalStateException("Background color has not been defined.");
    }

    public final int zzd() {
        if (this.zzc == false) goto L7;
        return this.zzb;
    L7:
        throw new IllegalStateException("Font color has not been defined.");
    }

    public final int zze() {
        return this.zzj;
    }

    public final int zzf() {
        return this.zzn;
    }

    public final int zzg() {
        return this.zzm;
    }

    public final int zzh() {
        int r0 = this.zzh;
        if (r0 == (-1)) goto L5;
    L8:
        int r1 = 0;
        if (r0 != 1) goto L11;
        int r2 = 1;
    L13:
        if (this.zzi != 1) goto L16;
        r1 = 2;
    L16:
        return r2 | r1;
    L11:
        r2 = 0;
        goto L13
    L5:
        if (this.zzi != (-1)) goto L8;
        return -1;
    }

    @Nullable
    public final Layout.Alignment zzi() {
        return this.zzp;
    }

    @Nullable
    public final Layout.Alignment zzj() {
        return this.zzo;
    }

    @Nullable
    public final zzamr zzk() {
        return this.zzr;
    }

    public final zzamy zzl(@Nullable zzamy r4) {
        if (r4 != null) goto L4;
    L60:
        return this;
    L4:
        if (this.zzc == true) goto L9;
        if (r4.zzc == false) goto L9;
        zzo(r4.zzb);
    L9:
        if (this.zzh != (-1)) goto L12;
        this.zzh = r4.zzh;
    L12:
        if (this.zzi != (-1)) goto L15;
        this.zzi = r4.zzi;
    L15:
        if (this.zza != null) goto L20;
        String r0 = r4.zza;
        if (r0 == null) goto L20;
        this.zza = r0;
    L20:
        if (this.zzf != (-1)) goto L23;
        this.zzf = r4.zzf;
    L23:
        if (this.zzg != (-1)) goto L26;
        this.zzg = r4.zzg;
    L26:
        if (this.zzn != (-1)) goto L29;
        this.zzn = r4.zzn;
    L29:
        if (this.zzo != null) goto L34;
        Layout.Alignment r1 = r4.zzo;
        if (r1 == null) goto L34;
        this.zzo = r1;
    L34:
        if (this.zzp != null) goto L39;
        Layout.Alignment r2 = r4.zzp;
        if (r2 == null) goto L39;
        this.zzp = r2;
    L39:
        if (this.zzq != (-1)) goto L42;
        this.zzq = r4.zzq;
    L42:
        if (this.zzj != (-1)) goto L45;
        this.zzj = r4.zzj;
        this.zzk = r4.zzk;
    L45:
        if (this.zzr != null) goto L48;
        this.zzr = r4.zzr;
    L48:
        if (this.zzs != Float.MAX_VALUE) goto L51;
        this.zzs = r4.zzs;
    L51:
        if (this.zze == true) goto L56;
        if (r4.zze == false) goto L56;
        zzm(r4.zzd);
    L56:
        if (this.zzm != (-1)) goto L60;
        int r5 = r4.zzm;
        if (r5 == (-1)) goto L60;
        this.zzm = r5;
        goto L60
    }

    public final zzamy zzm(int r1) {
        this.zzd = r1;
        this.zze = true;
        return this;
    }

    public final zzamy zzn(boolean r1) {
        this.zzh = r1 ? 1 : 0;
        return this;
    }

    public final zzamy zzo(int r1) {
        this.zzb = r1;
        this.zzc = true;
        return this;
    }

    public final zzamy zzp(@Nullable String r1) {
        this.zza = r1;
        return this;
    }

    public final zzamy zzq(float r1) {
        this.zzk = r1;
        return this;
    }

    public final zzamy zzr(int r1) {
        this.zzj = r1;
        return this;
    }

    public final zzamy zzs(@Nullable String r1) {
        this.zzl = r1;
        return this;
    }

    public final zzamy zzt(boolean r1) {
        this.zzi = r1 ? 1 : 0;
        return this;
    }

    public final zzamy zzu(boolean r1) {
        this.zzf = r1 ? 1 : 0;
        return this;
    }

    public final zzamy zzv(@Nullable Layout.Alignment r1) {
        this.zzp = r1;
        return this;
    }

    public final zzamy zzw(int r1) {
        this.zzn = r1;
        return this;
    }

    public final zzamy zzx(int r1) {
        this.zzm = r1;
        return this;
    }

    public final zzamy zzy(float r1) {
        this.zzs = r1;
        return this;
    }

    public final zzamy zzz(@Nullable Layout.Alignment r1) {
        this.zzo = r1;
        return this;
    }
}
