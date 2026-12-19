package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzw {
    private final zzx zza;
    private final zzck zzb;
    private int zzc;
    private ConsentInformation.PrivacyOptionsRequirementStatus zzd;

    zzw(zzx r2, zzck r3) {
        this.zzd = ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;
        this.zza = r2;
        this.zzb = r3;
    }

    final zzz zza() throws zzg {
        zzck r0 = this.zzb;
        int r1 = r0.zzf;
        int r2 = r1 - 1;
        if (r1 != 0) goto L5;
        throw null;
    L5:
        switch(r2) {
            case 1: goto L14;
            case 2: goto L14;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L9;
            default: goto L7;
        };
    L12:
        this.zzc = 1;
    L15:
        int r3 = r0.zzg;
        int r5 = r3 - 1;
        if (r3 == 0) goto L44;
        if (r5 == 1) goto L22;
        if (r5 != 2) goto L21;
        ConsentInformation.PrivacyOptionsRequirementStatus r4 = ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED;
    L23:
        this.zzd = r4;
        String r6 = r0.zza;
        if (r6 != null) goto L26;
        zzbp r7 = null;
    L27:
        zzx.zzc(this.zza).zzi(new HashSet(r0.zzd));
        Iterator r8 = this.zzb.zze.iterator();
    L29:
        if (r8.hasNext() == false) goto L43;
        zzcj r9 = (zzcj) r8.next();
        int r10 = r9.zzb;
        int r11 = r10 - 1;
        if (r10 == 0) goto L41;
        if (r11 == 0) goto L38;
        if (r11 == 1) goto L37;
        if (r11 != 2) goto L38;
        String r12 = "clear";
    L39:
        if (r12 == null) goto L29;
        zzx r13 = this.zza;
        zzx.zza(r13).zzb(r12, r9.zza, new zzd[]{zzx.zzb(r13)});
        goto L29
    L37:
        r12 = "write";
    L38:
        r12 = null;
        goto L39
    L41:
        throw null;
    L43:
        return new zzz(this.zzc, this.zzd, r7, null);
    L26:
        r7 = new zzbp(r0.zzb, r6);
        goto L27
    L21:
        throw new zzg(1, "Invalid response from server.");
    L22:
        r4 = ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
        goto L23
    L44:
        throw null;
    L13:
        this.zzc = 2;
        goto L15
    L14:
        this.zzc = 3;
        goto L15
    L7:
        throw new zzg(1, "Invalid response from server.");
    L9:
        throw new zzg(3, "Publisher misconfiguration: ".concat(String.valueOf(r0.zzc)));
    L11:
        throw new zzg(1, "Invalid response from server: ".concat(String.valueOf(r0.zzc)));
    }
}
