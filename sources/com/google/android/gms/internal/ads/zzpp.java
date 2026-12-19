package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpp {
    public static final zzpp zza = null;

    @VisibleForTesting
    static final zzgbf zzb = null;

    @SuppressLint({"InlinedApi"})
    private static final zzgbc zzc = null;
    private final SparseArray zzd;
    private final int zze;

    static {
        zza = new zzpp(zzgbc.zzn(zzpn.zza));
        zzc = zzgbc.zzp(2, 5, 6);
        zzgbe r0 = new zzgbe();
        r0.zza(5, 6);
        r0.zza(17, 6);
        r0.zza(7, 6);
        r0.zza(30, 10);
        r0.zza(18, 6);
        r0.zza(6, 8);
        r0.zza(8, 8);
        r0.zza(14, 8);
        zzb = r0.zzc();
    }

    private zzpp(List r6) {
        this.zzd = new SparseArray();
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L6;
        zzpn r2 = (zzpn) r6.get(r1);
        this.zzd.put(r2.zzb, r2);
        r1 = r1 + 1;
        goto L4
    L6:
        int r7 = 0;
    L8:
        if (r0 >= this.zzd.size()) goto L10;
        r7 = Math.max(r7, ((zzpn) this.zzd.valueAt(r0)).zzc);
        r0 = r0 + 1;
        goto L8
    L10:
        this.zze = r7;
    }

    /* synthetic */ zzpp(List r1, zzpo r2) {
        this(r1);
    }

    @Nullable
    static Uri zza() {
        if (zzf() == true) goto L5;
        return null;
    L5:
        return Settings.Global.getUriFor("external_surround_sound_enabled");
    }

    @SuppressLint({"UnprotectedReceiver"})
    static zzpp zzc(Context r2, zzk r3, @Nullable zzpx r4) {
        return zzd(r2, r2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), r3, r4);
    }

    @SuppressLint({"InlinedApi"})
    static zzpp zzd(Context r4, @Nullable Intent r5, zzk r6, @Nullable zzpx r7) {
        Object r0 = r4.getSystemService("audio");
        r0.getClass();
        AudioManager r1 = (AudioManager) r0;
        if (r7 == null) goto L5;
    L8:
        int r2 = zzgd.zza;
        if (r2 < 33) goto L18;
        if (zzgd.zzN(r4) == true) goto L16;
        if (zzgd.zzJ(r4) == false) goto L18;
    L16:
        return zzpm.zza(r1, r6);
    L18:
        if (r2 >= 23) goto L20;
    L24:
        zzgbg r8 = new zzgbg();
        r8.zzf(2);
        if (r2 >= 29) goto L27;
    L33:
        ContentResolver r9 = r4.getContentResolver();
        if (Settings.Global.getInt(r9, "use_external_surround_sound_flag", 0) != 1) goto L36;
        boolean r10 = true;
    L37:
        if (r10 == true) goto L41;
        if (zzf() == true) goto L41;
    L43:
        if (r5 == null) goto L53;
        if (r10 == true) goto L53;
        if (r5.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) goto L53;
        int[] r11 = r5.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (r11 == null) goto L51;
        r8.zzh(zzgea.zzf(r11));
    L51:
        return new zzpp(zze(zzgea.zzg(r8.zzi()), r5.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    L53:
        return new zzpp(zze(zzgea.zzg(r8.zzi()), 10));
    L41:
        if (Settings.Global.getInt(r9, "external_surround_sound_enabled", 0) != 1) goto L43;
        r8.zzh(zzc);
        goto L43
    L36:
        r10 = false;
        goto L37
    L27:
        if (zzgd.zzN(r4) == false) goto L29;
    L31:
        r8.zzh(zzpl.zzb(r6));
        return new zzpp(zze(zzgea.zzg(r8.zzi()), 10));
    L29:
        if (zzgd.zzJ(r4) == true) goto L31;
    L20:
        if (zzpk.zza(r1, r7) == false) goto L24;
        return zza;
    L5:
        if (zzgd.zza < 33) goto L7;
        r7 = zzpm.zzb(r1, r6);
        goto L8
    L7:
        r7 = null;
        goto L8
    }

    private static zzgbc zze(@Nullable int[] r4, int r5) {
        zzgaz r0 = new zzgaz();
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L7;
        r0.zzf(new zzpn(r4[r1], r5));
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.zzi();
    }

    private static boolean zzf() {
        String r0 = zzgd.zzc;
        if ("Amazon".equals(r0) == false) goto L5;
        return true;
    L5:
        if ("Xiaomi".equals(r0) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean equals(@Nullable Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzpp) == true) goto L8;
        return false;
    L8:
        zzpp r10 = (zzpp) r9;
        SparseArray r1 = this.zzd;
        SparseArray r3 = r10.zzd;
        if (zzgd.zza >= 31) goto L11;
        int r4 = r1.size();
        if (r4 != r3.size()) goto L23;
        int r5 = 0;
    L16:
        if (r5 >= r4) goto L21;
        int r6 = r1.keyAt(r5);
        if (Objects.equals(r1.valueAt(r5), r3.get(r6)) == false) goto L23;
        r5 = r5 + 1;
    L21:
        if (this.zze != r10.zze) goto L23;
        return true;
    L23:
        return false;
    L11:
        if (p1.a(r1, r3) == false) goto L23;
        goto L23
    }

    public final int hashCode() {
        int r0 = zzgd.zza;
        SparseArray r1 = this.zzd;
        if (r0 < 31) goto L5;
        int r2 = q1.a(r1);
    L11:
        return this.zze + (r2 * 31);
    L5:
        int r3 = 0;
        int r4 = 17;
    L7:
        if (r3 >= r1.size()) goto L9;
        r4 = (((r4 * 31) + r1.keyAt(r3)) * 31) + Objects.hashCode(r1.valueAt(r3));
        r3 = r3 + 1;
        goto L7
    L9:
        r2 = r4;
        goto L11
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.zze + ", audioProfiles=" + this.zzd.toString() + "]";
    }

    @Nullable
    public final Pair zzb(zzan r9, zzk r10) {
        String r0 = r9.zzn;
        r0.getClass();
        int r1 = zzcg.zza(r0, r9.zzk);
        if (zzb.containsKey(Integer.valueOf(r1)) == false) goto L67;
        int r2 = 6;
        if (r1 == 18) goto L8;
    L11:
        if (r1 != 8) goto L17;
        if (zzgd.zzH(this.zzd, 8) == false) goto L15;
        r1 = 8;
    L15:
        r1 = 7;
    L22:
        if (zzgd.zzH(this.zzd, r1) == false) goto L64;
        zzpn r5 = (zzpn) this.zzd.get(r1);
        r5.getClass();
        int r6 = r9.zzA;
        if (r6 == (-1)) goto L37;
        if (r1 == 18) goto L37;
        if (r9.zzn.equals("audio/vnd.dts.uhd;profile=p2") == false) goto L35;
        if (zzgd.zza >= 33) goto L35;
        if (r6 > 10) goto L68;
    L41:
        int r11 = zzgd.zza;
        if (r11 > 28) goto L52;
        if (r6 != 7) goto L46;
        r2 = 8;
    L54:
        if (r11 <= 26) goto L56;
    L60:
        int r12 = zzgd.zzh(r2);
        if (r12 != 0) goto L63;
        return null;
    L63:
        return Pair.create(Integer.valueOf(r1), Integer.valueOf(r12));
    L56:
        if ("fugu".equals(zzgd.zzb) == false) goto L60;
        if (r2 != 1) goto L60;
        r2 = 2;
        goto L60
    L46:
        if (r6 == 3) goto L54;
        if (r6 == 4) goto L54;
        if (r6 == 5) goto L54;
    L52:
        r2 = r6;
        goto L54
    L68:
        return null;
    L35:
        if (r5.zzb(r6) == true) goto L41;
        return null;
    L37:
        int r13 = r9.zzB;
        if (r13 != (-1)) goto L40;
        r13 = 48000;
    L40:
        r6 = r5.zza(r13, r10);
        goto L41
    L64:
        return null;
    L17:
        if (r1 != 30) goto L22;
        if (zzgd.zzH(this.zzd, 30) == true) goto L22;
    L8:
        if (zzgd.zzH(this.zzd, 18) == true) goto L10;
        r1 = 6;
        goto L22
    L10:
        r1 = 18;
        goto L11
    L67:
        return null;
    }
}
