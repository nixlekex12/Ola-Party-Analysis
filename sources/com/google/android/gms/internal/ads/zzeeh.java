package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeeh implements zzfkw {
    private static final Pattern zza = null;
    private final String zzb;
    private final zzfmc zzc;
    private final zzfmn zzd;

    static {
        zza = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    }

    public zzeeh(String r1, zzfmn r2, zzfmc r3) {
        this.zzb = r1;
        this.zzd = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzfkw
    public final /* bridge */ /* synthetic */ Object zza(Object r12) throws Exception {
        zzeeg r13 = (zzeeg) r12;
        int r5 = zzeeg.zzb(r13).optInt("http_timeout_millis", 60000);
        zzbxx r0 = zzeeg.zza(r13);
        String r2 = "";
        if (r0.zza() != (-2)) goto L41;
        HashMap r6 = new HashMap();
        if (zzeeg.zza(r13).zzj() == false) goto L31;
        if (TextUtils.isEmpty(this.zzb) == true) goto L31;
        zzbeg r1 = zzbep.zzaP;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L29;
        String r3 = this.zzb;
        if (TextUtils.isEmpty(r3) == false) goto L13;
        String r4 = "";
    L27:
        if (TextUtils.isEmpty(r4) == true) goto L31;
        r6.put("Cookie", r4);
        goto L31
    L13:
        Matcher r7 = zza.matcher(r3);
        r4 = "";
    L15:
        if (r7.find() == false) goto L27;
        String r8 = r7.group(1);
        if (r8 == null) goto L15;
        Locale r9 = Locale.ROOT;
        if (r8.toLowerCase(r9).startsWith("id=") == true) goto L23;
        if (r8.toLowerCase(r9).startsWith("ide=") == false) goto L15;
    L23:
        if (TextUtils.isEmpty(r4) == true) goto L25;
        r4 = r4.concat("; ");
    L25:
        r4 = r4.concat(r8);
        goto L15
    L29:
        r6.put("Cookie", this.zzb);
    L31:
        if (zzeeg.zza(r13).zzk() == false) goto L34;
        zzeei.zza(r6, zzeeg.zzb(r13));
    L34:
        if (zzeeg.zza(r13) != null) goto L36;
    L38:
        zzfmn r10 = this.zzd;
        zzfmc r11 = this.zzc;
        r11.zzh(true);
        r10.zza(r11);
        return new zzeec(zzeeg.zza(r13).zzg(), r5, r6, r2.getBytes(zzfxs.zzc), "", zzeeg.zza(r13).zzk());
    L36:
        if (TextUtils.isEmpty(zzeeg.zza(r13).zzf()) == true) goto L38;
        r2 = zzeeg.zza(r13).zzf();
        goto L38
    L41:
        if (r0.zza() == 1) goto L43;
        zzdzd r14 = new zzdzd(1);
    L47:
        zzfmn r15 = this.zzd;
        zzfmc r16 = this.zzc;
        r16.zzi(r14);
        r16.zzh(false);
        r15.zza(r16);
        throw r14;
    L43:
        if (r0.zzh() == null) goto L45;
        r2 = TextUtils.join(", ", r0.zzh());
        com.google.android.gms.ads.internal.util.client.zzm.zzg(r2);
    L45:
        r14 = new zzdzd(2, "Error building request URL: ".concat(String.valueOf(r2)));
        goto L47
    }
}
