package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdwj extends zzbmq {
    private final zzdwm zza;
    private final zzdwh zzb;
    private final Map zzc;

    zzdwj(zzdwm r2, zzdwh r3) {
        this.zzc = new HashMap();
        this.zza = r2;
        this.zzb = r3;
    }

    private static com.google.android.gms.ads.internal.client.zzl zzc(Map r33) {
        com.google.android.gms.ads.internal.client.zzm r0 = new com.google.android.gms.ads.internal.client.zzm();
        String r1 = (String) r33.get("ad_request");
        if (r1 == null) goto L5;
        JsonReader r2 = new JsonReader(new StringReader(Uri.decode(r1)));
        r2.beginObject();     // Catch: IOException -> L63
    L9:
        if (r2.hasNext() == false) goto L61;
        String r3 = r2.nextName();     // Catch: IOException -> L63
        switch(r3.hashCode()) {
            case -1289032093: goto L33;
            case -839117230: goto L30;
            case -733436947: goto L27;
            case -99890337: goto L24;
            case 523149226: goto L21;
            case 597632527: goto L18;
            case 1411582723: goto L15;
            default: goto L35;
        };
    L35:
        byte r4 = -1;
    L36:
        switch(r4) {
            case 0: goto L56;
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L47;
            case 4: goto L43;
            case 5: goto L39;
            case 6: goto L38;
            default: goto L37;
        };
    L38:
        r0.zzc(r2.nextInt());     // Catch: IOException -> L63
        goto L9
    L39:
        String r5 = r2.nextString();     // Catch: IOException -> L63
        if (RequestConfiguration.zza.contains(r5) == false) goto L9;
        r0.zzf(r5);     // Catch: IOException -> L63
        goto L9
    L43:
        if (r2.nextBoolean() == true) goto L44;
        r0.zzi(0);     // Catch: IOException -> L63
        goto L9
    L44:
        r0.zzi(1);     // Catch: IOException -> L63
        goto L9
    L47:
        if (r2.nextBoolean() == true) goto L48;
        r0.zzh(0);     // Catch: IOException -> L63
        goto L9
    L48:
        r0.zzh(1);     // Catch: IOException -> L63
        goto L9
    L50:
        r0.zzd(r2.nextBoolean());     // Catch: IOException -> L63
        goto L9
    L51:
        r2.beginArray();     // Catch: IOException -> L63
        ArrayList r6 = new ArrayList();     // Catch: IOException -> L63
    L53:
        if (r2.hasNext() == false) goto L55;
        r6.add(r2.nextString());     // Catch: IOException -> L63
        goto L53
    L55:
        r2.endArray();     // Catch: IOException -> L63
        r0.zze(r6);     // Catch: IOException -> L63
        goto L9
    L56:
        r2.beginObject();     // Catch: IOException -> L63
        Bundle r7 = new Bundle();     // Catch: IOException -> L63
    L58:
        if (r2.hasNext() == false) goto L60;
        r7.putString(r2.nextName(), r2.nextString());     // Catch: IOException -> L63
        goto L58
    L60:
        r2.endObject();     // Catch: IOException -> L63
        r0.zzb(r7);     // Catch: IOException -> L63
        goto L9
    L37:
        r2.skipValue();     // Catch: IOException -> L63
        goto L9
    L15:
        if (r3.equals("tagForChildDirectedTreatment") == false) goto L35;
        r4 = 3;
        goto L36
    L18:
        if (r3.equals("maxAdContentRating") == false) goto L35;
        r4 = 5;
        goto L36
    L21:
        if (r3.equals("keywords") == false) goto L35;
        r4 = 1;
        goto L36
    L24:
        if (r3.equals("httpTimeoutMillis") == false) goto L35;
        r4 = 6;
        goto L36
    L27:
        if (r3.equals("tagForUnderAgeOfConsent") == false) goto L35;
        r4 = 4;
        goto L36
    L30:
        if (r3.equals("isTestDevice") == false) goto L35;
        r4 = 2;
        goto L36
    L33:
        if (r3.equals("extras") == false) goto L35;
        r4 = 0;
        goto L36
    L61:
        r2.endObject();     // Catch: IOException -> L63
    L64:
        com.google.android.gms.ads.internal.client.zzl r8 = r0.zza();
        Bundle r9 = r8.zzm.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (r9 != null) goto L67;
        r9 = r8.zzc;
        r8.zzm.putBundle("com.google.ads.mediation.admob.AdMobAdapter", r9);
    L67:
        int r10 = r8.zza;
        long r11 = r8.zzb;
        return new com.google.android.gms.ads.internal.client.zzl(r10, r11, r9, r8.zzd, r8.zze, r8.zzf, r8.zzg, r8.zzh, r8.zzi, r8.zzj, r8.zzk, r8.zzl, r8.zzm, r8.zzn, r8.zzo, r8.zzp, r8.zzq, r8.zzr, r8.zzs, r8.zzt, r8.zzu, r8.zzv, r8.zzw, r8.zzx, r8.zzy, r8.zzz);
    L63:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Ad Request json was malformed, parsing ended early.");
        goto L64
    L5:
        return r0.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbmr
    public final void zze() {
        this.zzc.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzbmr
    public final void zzf(String r12) throws RemoteException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjU)).booleanValue() == true) goto L5;
        return;
    L5:
        com.google.android.gms.ads.internal.util.zze.zza("Received H5 gmsg: ".concat(String.valueOf(r12)));
        Uri r13 = Uri.parse(r12);
        com.google.android.gms.ads.internal.zzu.zzp();
        Map r14 = com.google.android.gms.ads.internal.util.zzt.zzP(r13);
        String r0 = (String) r14.get("action");
        if (TextUtils.isEmpty(r0) == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zze("H5 gmsg did not contain an action");
        return;
    L9:
        int r1 = r0.hashCode();
        byte r3 = 0;
        if (r1 == 579053441) goto L18;
        if (r1 == 871091088) goto L15;
    L20:
        byte r2 = -1;
    L21:
        if (r2 == 0) goto L120;
        if (r2 == 1) goto L114;
        String r4 = (String) r14.get("obj_id");
        Objects.requireNonNull(r4);     // Catch: Throwable -> L112
        long r5 = Long.parseLong(r4);     // Catch: Throwable -> L112
        switch(r0.hashCode()) {
            case -1790951212: goto L47;
            case -1266374734: goto L44;
            case -257098725: goto L41;
            case 393881811: goto L38;
            case 585513149: goto L35;
            case 1671767583: goto L32;
            case 2109237041: goto L29;
            default: goto L49;
        };
    L49:
        r3 = -1;
    L51:
        switch(r3) {
            case 0: goto L99;
            case 1: goto L92;
            case 2: goto L86;
            case 3: goto L73;
            case 4: goto L66;
            case 5: goto L60;
            case 6: goto L54;
            default: goto L52;
        };
    L52:
        com.google.android.gms.ads.internal.util.client.zzm.zze("H5 gmsg contained invalid action: ".concat(r0));
        return;
    L54:
        Map r15 = this.zzc;
        Long r6 = Long.valueOf(r5);
        zzdwc r16 = (zzdwc) r15.get(r6);
        if (r16 != null) goto L58;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not dispose H5 ad, object ID does not exist");
        return;
    L58:
        r16.zza();
        this.zzc.remove(r6);
        com.google.android.gms.ads.internal.util.zze.zza("Disposed H5 ad #" + r5);
        return;
    L60:
        zzdwc r17 = (zzdwc) this.zzc.get(Long.valueOf(r5));
        if (r17 != null) goto L64;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not show H5 ad, object ID does not exist");
        this.zzb.zzq(r5);
        return;
    L64:
        r17.zzc();
        return;
    L66:
        zzdwc r7 = (zzdwc) this.zzc.get(Long.valueOf(r5));
        if (r7 != null) goto L70;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not load H5 ad, object ID does not exist");
        this.zzb.zzq(r5);
        return;
    L70:
        r7.zzb(zzc(r14));
        return;
    L86:
        zzdwc r18 = (zzdwc) this.zzc.get(Long.valueOf(r5));
        if (r18 != null) goto L90;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not show H5 ad, object ID does not exist");
        this.zzb.zzf(r5);
        return;
    L90:
        r18.zzc();
        return;
    L92:
        zzdwc r8 = (zzdwc) this.zzc.get(Long.valueOf(r5));
        if (r8 != null) goto L96;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not load H5 ad, object ID does not exist");
        this.zzb.zzf(r5);
        return;
    L96:
        r8.zzb(zzc(r14));
        return;
    L73:
        if (this.zzc.size() < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjV)).intValue()) goto L76;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create H5 ad, too many existing objects");
        this.zzb.zzi(r5);
        return;
    L76:
        Map r9 = this.zzc;
        Long r10 = Long.valueOf(r5);
        if (r9.containsKey(r10) == false) goto L80;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not create H5 ad, object ID already exists");
        this.zzb.zzi(r5);
        return;
    L80:
        String r19 = (String) r14.get("ad_unit");
        if (TextUtils.isEmpty(r19) == false) goto L84;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create H5 ad, missing ad unit id");
        this.zzb.zzi(r5);
        return;
    L84:
        zzdwd r11 = this.zza.zzb();
        r11.zzb(r5);
        r11.zza(r19);
        this.zzc.put(r10, r11.zzc().zzb());
        this.zzb.zzh(r5);
        com.google.android.gms.ads.internal.util.zze.zza("Created H5 rewarded #" + r5 + " with ad unit " + r19);
        return;
    L99:
        if (this.zzc.size() < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjV)).intValue()) goto L102;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create H5 ad, too many existing objects");
        this.zzb.zzi(r5);
        return;
    L102:
        Map r20 = this.zzc;
        Long r21 = Long.valueOf(r5);
        if (r20.containsKey(r21) == false) goto L106;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not create H5 ad, object ID already exists");
        this.zzb.zzi(r5);
        return;
    L106:
        String r110 = (String) r14.get("ad_unit");
        if (TextUtils.isEmpty(r110) == false) goto L110;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create H5 ad, missing ad unit id");
        this.zzb.zzi(r5);
        return;
    L110:
        zzdwd r22 = this.zza.zzb();
        r22.zzb(r5);
        r22.zza(r110);
        this.zzc.put(r21, r22.zzc().zza());
        this.zzb.zzh(r5);
        com.google.android.gms.ads.internal.util.zze.zza("Created H5 interstitial #" + r5 + " with ad unit " + r110);
        return;
    L29:
        if (r0.equals("create_rewarded_ad") == false) goto L49;
        r3 = 3;
        goto L51
    L32:
        if (r0.equals("dispose") == false) goto L49;
        r3 = 6;
        goto L51
    L35:
        if (r0.equals("load_interstitial_ad") == false) goto L49;
        r3 = 1;
        goto L51
    L38:
        if (r0.equals("create_interstitial_ad") == false) goto L49;
    L41:
        if (r0.equals("load_rewarded_ad") == false) goto L49;
        r3 = 4;
        goto L51
    L44:
        if (r0.equals("show_rewarded_ad") == false) goto L49;
        r3 = 5;
        goto L51
    L47:
        if (r0.equals("show_interstitial_ad") == false) goto L49;
        r3 = 2;
    L112:
        com.google.android.gms.ads.internal.util.client.zzm.zze("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(r4)));
        return;
    L114:
        Iterator r111 = this.zzc.values().iterator();
    L116:
        if (r111.hasNext() == false) goto L118;
        ((zzdwc) r111.next()).zza();
        goto L116
    L118:
        this.zzc.clear();
        return;
    L120:
        this.zzc.clear();
        this.zzb.zza();
        return;
    L15:
        if (r0.equals("initialize") == false) goto L20;
        r2 = 0;
        goto L21
    L18:
        if (r0.equals("dispose_all") == false) goto L20;
        r2 = 1;
        goto L21
    }
}
