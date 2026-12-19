package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeui implements zzexw {
    private final Context zza;
    private final zzgge zzb;

    zzeui(Context r1, zzgge r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 18;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeuf(this);
        return this.zzb.zzb(r0);
    }

    final /* synthetic */ zzeuh zzc() throws Exception {
        com.google.android.gms.ads.internal.zzu.zzp();
        String r3 = "";
        int r4 = 0;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgl)).booleanValue() == true) goto L5;
        String r1 = "";
    L7:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgn)).booleanValue() == false) goto L10;
        r3 = this.zza.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "");
    L10:
        com.google.android.gms.ads.internal.zzu.zzp();
        Context r2 = this.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgm)).booleanValue() == true) goto L13;
        Bundle r5 = null;
    L24:
        return new zzeuh(r1, r3, r5, null);
    L13:
        SharedPreferences r6 = PreferenceManager.getDefaultSharedPreferences(r2);
        r5 = new Bundle();
        if (r6.contains("IABConsent_CMPPresent") == false) goto L16;
        r5.putBoolean("IABConsent_CMPPresent", r6.getBoolean("IABConsent_CMPPresent", false));
    L16:
        String[] r7 = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
    L18:
        if (r4 >= 4) goto L24;
        String r8 = r7[r4];
        if (r6.contains(r8) == false) goto L22;
        r5.putString(r8, r6.getString(r8, null));
    L22:
        r4 = r4 + 1;
        goto L18
    L5:
        r1 = this.zza.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
        goto L7
    }
}
