package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgw {
    public final List zza;
    public final String zzb;
    public final int zzc;
    public final String zzd;
    public final int zze;
    public final long zzf;
    public final boolean zzg;
    public final String zzh;

    @Nullable
    public final zzfgv zzi;
    public final Bundle zzj;
    public final String zzk;
    public final String zzl;
    public final String zzm;
    public final JSONObject zzn;
    public final JSONObject zzo;
    public final String zzp;
    public final int zzq;

    zzfgw(JsonReader r24) throws IllegalStateException, IOException, JSONException, NumberFormatException {
        List r1 = Collections.emptyList();
        Bundle r2 = new Bundle();
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();
        r24.beginObject();
        int r8 = 0;
        String r5 = "";
        String r6 = r5;
        String r11 = r6;
        String r12 = r11;
        String r13 = r12;
        String r14 = r13;
        String r15 = r14;
        zzfgv r16 = null;
        int r9 = 0;
        boolean r10 = false;
        long r17 = 0;
        int r19 = 1;
    L4:
        if (r24.hasNext() == false) goto L84;
        String r7 = r24.nextName();
        String r21 = r6;
        if ("nofill_urls".equals(r7) == true) goto L7;
        if ("refresh_interval".equals(r7) == true) goto L11;
        if ("gws_query_id".equals(r7) == true) goto L14;
        if ("analytics_query_ad_event_id".equals(r7) == true) goto L17;
        if ("is_idless".equals(r7) == true) goto L20;
        if ("response_code".equals(r7) == true) goto L23;
        if ("latency".equals(r7) == true) goto L26;
        JSONObject r22 = r4;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzir)).booleanValue() == false) goto L35;
        if ("public_error".equals(r7) == false) goto L35;
        if (r24.peek() != JsonToken.BEGIN_OBJECT) goto L35;
        r16 = new zzfgv(r24);
    L37:
        r6 = r21;
    L38:
        r4 = r22;
    L35:
        if ("bidding_data".equals(r7) == true) goto L36;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkt)).booleanValue() == false) goto L45;
        if (Objects.equals(r7, "topics_should_record_observation") == false) goto L45;
        r24.nextBoolean();
    L45:
        if ("adapter_response_replacement_key".equals(r7) == true) goto L46;
        if ("response_info_extras".equals(r7) == true) goto L50;
        if ("adRequestPostBody".equals(r7) == true) goto L59;
        if ("adRequestUrl".equals(r7) == true) goto L64;
        zzbeg r18 = zzbep.zzjo;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r18)).booleanValue() == false) goto L72;
        if (Objects.equals(r7, "adResponseBody") == false) goto L72;
        r5 = r24.nextString();
    L72:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r18)).booleanValue() == false) goto L77;
        if (Objects.equals(r7, "adResponseHeaders") == false) goto L77;
        r3 = com.google.android.gms.ads.internal.util.zzbw.zzi(r24);
    L77:
        if (Objects.equals(r7, "max_parallel_renderers") == true) goto L78;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjv)).booleanValue() == false) goto L55;
        if (Objects.equals(r7, "inspector_ad_transaction_extras") == false) goto L55;
        r4 = com.google.android.gms.ads.internal.util.zzbw.zzi(r24);
    L8:
        r6 = r21;
    L55:
        r24.skipValue();
        goto L37
    L78:
        r19 = Math.max(1, r24.nextInt());
        goto L37
    L64:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjn)).booleanValue() == false) goto L55;
        r14 = r24.nextString();
        goto L37
    L59:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjn)).booleanValue() == false) goto L55;
        r15 = r24.nextString();
        goto L37
    L50:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgZ)).booleanValue() == false) goto L55;
        Bundle r20 = com.google.android.gms.ads.internal.util.zzbw.zza(com.google.android.gms.ads.internal.util.zzbw.zzi(r24));     // Catch: Throwable -> L54 IllegalStateException -> L89
        if (r20 == null) goto L37;
        r2 = r20;
        goto L37
    L46:
        r6 = r24.nextString();
        goto L38
    L36:
        r13 = r24.nextString();
        goto L37
    L26:
        r17 = r24.nextLong();
        goto L8
    L23:
        r9 = r24.nextInt();
        goto L8
    L20:
        r10 = r24.nextBoolean();
        goto L8
    L17:
        r12 = r24.nextString();
        goto L8
    L14:
        r11 = r24.nextString();
        goto L8
    L11:
        r8 = r24.nextInt();
        goto L8
    L7:
        r1 = com.google.android.gms.ads.internal.util.zzbw.zzd(r24);
        goto L8
    L84:
        r24.endObject();
        this.zza = r1;
        this.zzc = r8;
        this.zzb = r11;
        this.zzd = r12;
        this.zze = r9;
        this.zzf = r17;
        this.zzi = r16;
        this.zzg = r10;
        this.zzh = r13;
        this.zzj = r2;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r5;
        this.zzn = r3;
        this.zzo = r4;
        this.zzp = r6;
        zzbfv r23 = zzbgo.zza;
        if (((Long) r23.zze()).longValue() <= 0) goto L87;
        r19 = ((Long) r23.zze()).intValue();
    L87:
        this.zzq = r19;
    }
}
