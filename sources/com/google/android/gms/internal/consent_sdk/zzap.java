package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.SharedPreferences;
import com.google.android.ump.ConsentInformation;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap {
    static final zzde zza = null;
    private final Application zzb;
    private final SharedPreferences zzc;
    private final Set zzd;

    static {
        zza = zzde.zzj("IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");
    }

    zzap(Application r4) {
        this.zzb = r4;
        SharedPreferences r5 = r4.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.zzc = r5;
        this.zzd = new HashSet(r5.getStringSet("written_values", Collections.emptySet()));
    }

    public final int zza() {
        return this.zzc.getInt("consent_status", 0);
    }

    public final ConsentInformation.PrivacyOptionsRequirementStatus zzb() {
        String r0 = ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN.name();
        return ConsentInformation.PrivacyOptionsRequirementStatus.valueOf(this.zzc.getString("privacy_options_requirement_status", r0));
    }

    public final Map zzc() {
        Set<String> r0 = this.zzc.getStringSet("stored_info", zzde.zzi());
        if (r0.isEmpty() == false) goto L5;
        r0 = zza;
    L5:
        HashMap r1 = new HashMap();
        Iterator<String> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L27;
        Application r3 = this.zzb;
        String r4 = r2.next();
        zzcm r5 = zzco.zza(r3, r4);
        if (r5 == null) goto L7;
        Object r6 = r3.getSharedPreferences(r5.zza, 0).getAll().get(r5.zzb);
        if (r6 == null) goto L7;
        if ((r6 instanceof Boolean) == true) goto L17;
        if ((r6 instanceof Number) == true) goto L22;
        if ((r6 instanceof String) == false) goto L7;
        String r7 = (String) r6;
    L26:
        r1.put(r4, r7);
        goto L7
    L22:
        r7 = r6.toString();
        goto L26
    L17:
        if (true == ((Boolean) r6).booleanValue()) goto L19;
        r7 = "0";
        goto L26
    L19:
        r7 = "1";
        goto L26
    L27:
        return r1;
    }

    public final Set zzd() {
        return this.zzd;
    }

    public final void zze() {
        zzco.zzb(this.zzb, this.zzd);
        this.zzd.clear();
        this.zzc.edit().remove("stored_info").remove("consent_status").remove("consent_type").apply();
    }

    public final void zzf() {
        this.zzc.edit().putStringSet("written_values", this.zzd).apply();
    }

    public final void zzg(int r3) {
        this.zzc.edit().putInt("consent_status", r3).apply();
    }

    public final void zzh(ConsentInformation.PrivacyOptionsRequirementStatus r3) {
        this.zzc.edit().putString("privacy_options_requirement_status", r3.name()).apply();
    }

    public final void zzi(Set r3) {
        this.zzc.edit().putStringSet("stored_info", r3).apply();
    }
}
