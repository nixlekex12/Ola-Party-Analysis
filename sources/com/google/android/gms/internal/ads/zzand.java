package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzand {
    private String zza;
    private String zzb;
    private Set zzc;
    private String zzd;

    @Nullable
    private String zze;

    @ColorInt
    private int zzf;
    private boolean zzg;
    private int zzh;
    private boolean zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private float zzn;
    private int zzo;
    private boolean zzp;

    public zzand() {
        this.zza = "";
        this.zzb = "";
        this.zzc = Collections.emptySet();
        this.zzd = "";
        this.zze = null;
        this.zzg = false;
        this.zzi = false;
        this.zzj = -1;
        this.zzk = -1;
        this.zzl = -1;
        this.zzm = -1;
        this.zzo = -1;
        this.zzp = false;
    }

    private static int zzA(int r1, String r2, @Nullable String r3, int r4) {
        if (r2.isEmpty() == false) goto L5;
    L12:
        return r1;
    L5:
        if (r1 == (-1)) goto L12;
        if (r2.equals(r3) == true) goto L10;
        return -1;
    L10:
        return r1 + r4;
    }

    public final float zza() {
        return this.zzn;
    }

    public final int zzb() {
        if (this.zzi == false) goto L7;
        return this.zzh;
    L7:
        throw new IllegalStateException("Background color not defined.");
    }

    public final int zzc() {
        if (this.zzg == false) goto L7;
        return this.zzf;
    L7:
        throw new IllegalStateException("Font color not defined");
    }

    public final int zzd() {
        return this.zzm;
    }

    public final int zze() {
        return this.zzo;
    }

    public final int zzf(@Nullable String r4, @Nullable String r5, Set r6, @Nullable String r7) {
        if (this.zza.isEmpty() == true) goto L5;
    L15:
        int r8 = zzA(zzA(zzA(0, this.zza, r4, 1073741824), this.zzb, r5, 2), this.zzd, r7, 4);
        if (r8 != (-1)) goto L18;
    L22:
        return 0;
    L18:
        if (r6.containsAll(this.zzc) == false) goto L22;
        return r8 + (this.zzc.size() * 4);
    L5:
        if (this.zzb.isEmpty() == false) goto L15;
        if (this.zzc.isEmpty() == false) goto L15;
        if (this.zzd.isEmpty() == false) goto L15;
        if (TextUtils.isEmpty(r5) == false) goto L14;
        return 1;
    L14:
        return 0;
    }

    public final int zzg() {
        int r0 = this.zzk;
        if (r0 == (-1)) goto L5;
    L8:
        int r1 = 0;
        if (r0 != 1) goto L11;
        int r2 = 1;
    L13:
        if (this.zzl != 1) goto L16;
        r1 = 2;
    L16:
        return r2 | r1;
    L11:
        r2 = 0;
        goto L13
    L5:
        if (this.zzl != (-1)) goto L8;
        return -1;
    }

    public final zzand zzh(int r1) {
        this.zzh = r1;
        this.zzi = true;
        return this;
    }

    public final zzand zzi(boolean r1) {
        this.zzk = 1;
        return this;
    }

    public final zzand zzj(boolean r1) {
        this.zzp = r1;
        return this;
    }

    public final zzand zzk(int r1) {
        this.zzf = r1;
        this.zzg = true;
        return this;
    }

    public final zzand zzl(@Nullable String r1) {
        this.zze = zzfxm.zza(r1);
        return this;
    }

    public final zzand zzm(float r1) {
        this.zzn = r1;
        return this;
    }

    public final zzand zzn(int r1) {
        this.zzm = r1;
        return this;
    }

    public final zzand zzo(boolean r1) {
        this.zzl = 1;
        return this;
    }

    public final zzand zzp(int r1) {
        this.zzo = r1;
        return this;
    }

    public final zzand zzq(boolean r1) {
        this.zzj = 1;
        return this;
    }

    @Nullable
    public final String zzr() {
        return this.zze;
    }

    public final void zzs(String[] r2) {
        this.zzc = new HashSet(Arrays.asList(r2));
    }

    public final void zzt(String r1) {
        this.zza = r1;
    }

    public final void zzu(String r1) {
        this.zzb = r1;
    }

    public final void zzv(String r1) {
        this.zzd = r1;
    }

    public final boolean zzw() {
        return this.zzp;
    }

    public final boolean zzx() {
        return this.zzi;
    }

    public final boolean zzy() {
        return this.zzg;
    }

    public final boolean zzz() {
        if (this.zzj != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
