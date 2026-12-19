package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcag implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final Context zza;
    private final SharedPreferences zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;
    private String zzd;
    private int zze;

    zzcag(Context r2, com.google.android.gms.ads.internal.util.zzg r3) {
        this.zzd = "-1";
        this.zze = -1;
        this.zzb = PreferenceManager.getDefaultSharedPreferences(r2);
        this.zzc = r3;
        this.zza = r2;
    }

    private final void zzb() {
        this.zzc.zzI(true);
        com.google.android.gms.ads.internal.util.zzad.zzc(this.zza);
    }

    private final void zzc(String r5, int r6) {
        zzbeg r0 = zzbep.zzax;
        boolean r2 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L13;
        if (r6 != 0) goto L6;
    L16:
        r2 = true;
    L17:
        this.zzc.zzI(r2);
        zzbeg r7 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L24;
        if (r2 == false) goto L25;
        Context r8 = this.zza;
        if (r8 == null) goto L26;
        r8.deleteDatabase("OfflineUpload.db");
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L6:
        if (r5.isEmpty() == true) goto L16;
        if (r5.charAt(0) == '1') goto L17;
        if (r5.equals("-1") == true) goto L17;
    L13:
        if (r5.isEmpty() == true) goto L16;
        if (r5.charAt(0) == '1') goto L17;
        goto L16
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences r9, String r10) {
        zzbeg r1 = zzbep.zzaz;     // Catch: Throwable -> L49
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L7;
        String r2 = r9.getString("IABTCF_PurposeConsents", "-1");     // Catch: Throwable -> L49
        int r11 = r9.getInt("gad_has_consent_for_cookies", -1);     // Catch: Throwable -> L49
        String r12 = String.valueOf(r10);     // Catch: Throwable -> L49
        int r5 = r12.hashCode();     // Catch: Throwable -> L49
        if (r5 == (-2004976699)) goto L30;
        if (r5 == (-527267622)) goto L27;
    L32:
        byte r13 = -1;
    L33:
        if (r13 == 0) goto L44;
        if (r13 != 1) goto L59;
        zzbeg r14 = zzbep.zzax;     // Catch: Throwable -> L49
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r14)).booleanValue() == false) goto L54;
        if (r11 != (-1)) goto L40;
        return;
    L40:
        if (this.zze == r11) goto L56;
        this.zze = r11;     // Catch: Throwable -> L49
        zzc(r2, r11);     // Catch: Throwable -> L49
        return;
    L56:
        return;
    L54:
        return;
    L59:
        return;
    L44:
        if (r2.equals("-1") == false) goto L46;
        return;
    L46:
        if (this.zzd.equals(r2) == true) goto L58;
        this.zzd = r2;     // Catch: Throwable -> L49
        zzc(r2, r11);     // Catch: Throwable -> L49
        return;
    L58:
        return;
    L27:
        if (r12.equals("gad_has_consent_for_cookies") == false) goto L32;
        r13 = 1;
        goto L33
    L30:
        if (r12.equals("IABTCF_PurposeConsents") == false) goto L32;
        r13 = 0;
        goto L33
    L7:
        if (Objects.equals(r10, "gad_has_consent_for_cookies") == false) goto L14;
        int r15 = r9.getInt("gad_has_consent_for_cookies", -1);     // Catch: Throwable -> L49
        if (r15 == this.zzc.zzb()) goto L11;
        zzb();     // Catch: Throwable -> L49
    L11:
        this.zzc.zzF(r15);     // Catch: Throwable -> L49
        return;
    L14:
        if (Objects.equals(r10, "IABTCF_TCString") == false) goto L53;
        String r16 = r9.getString(r10, "-1");     // Catch: Throwable -> L49
        if (Objects.equals(r16, this.zzc.zzp()) == true) goto L18;
        zzb();     // Catch: Throwable -> L49
    L18:
        this.zzc.zzO(r16);     // Catch: Throwable -> L49
        return;
    L53:
        return;
    L49:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "AdMobPlusIdlessListener.onSharedPreferenceChanged");
        com.google.android.gms.ads.internal.util.zze.zzb("onSharedPreferenceChanged, errorMessage = ", th);
    }

    final void zza() {
        this.zzb.registerOnSharedPreferenceChangeListener(this);
        onSharedPreferenceChanged(this.zzb, "gad_has_consent_for_cookies");
        zzbeg r0 = zzbep.zzaz;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        SharedPreferences r1 = this.zzb;
        String r2 = "IABTCF_TCString";
    L5:
        onSharedPreferenceChanged(r1, r2);
        return;
    L7:
        r1 = this.zzb;
        r2 = "IABTCF_PurposeConsents";
        goto L5
    }
}
