package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbfv;
import com.google.android.gms.internal.ads.zzbgp;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbe extends QueryInfoGenerationCallback {
    final /* synthetic */ String zza;
    final /* synthetic */ TaggingLibraryJsInterface zzb;

    zzbe(TaggingLibraryJsInterface r1, String r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onFailure(String r6) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(r6)));
        Locale r0 = Locale.getDefault();
        Object[] r1 = new Object[3];
        r1[0] = this.zza;
        r1[1] = r6;
        zzbfv r7 = zzbgp.zza;
        if (((Boolean) r7.zze()).booleanValue() == false) goto L5;
        zzbeg r2 = zzbep.zzjR;
        long r3 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).longValue();
    L6:
        r1[2] = Long.valueOf(r3);
        final String r4 = String.format(r0, "window.postMessage({'paw_id': '%1$s', 'error': '%2$s', 'sdk_ttl_ms': %3$d}, '*');", r1);
        if (((Boolean) r7.zze()).booleanValue() == true) goto L15;
        TaggingLibraryJsInterface.zza(this.zzb).evaluateJavascript(r4, null);
        return;
    L15:
        TaggingLibraryJsInterface.zzb(this.zzb).execute(new zzbc(this, r4));     // Catch: RuntimeException -> L10
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "TaggingLibraryJsInterface.getQueryInfo.onFailure");
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onSuccess(QueryInfo r9) {
        String r0 = r9.getQuery();
        long r1 = 0;
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L9
        r5.put("paw_id", this.zza);     // Catch: JSONException -> L9
        r5.put("signal", r0);     // Catch: JSONException -> L9
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L6;
        long r6 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjR)).longValue();     // Catch: JSONException -> L9
    L7:
        r5.put("sdk_ttl_ms", r6);     // Catch: JSONException -> L9
        final String r10 = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", new Object[]{r5});     // Catch: JSONException -> L9
    L14:
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == true) goto L22;
        TaggingLibraryJsInterface.zza(this.zzb).evaluateJavascript(r10, null);
        return;
    L22:
        TaggingLibraryJsInterface.zzb(this.zzb).execute(new zzbd(this, r10));     // Catch: RuntimeException -> L17
        return;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "TaggingLibraryJsInterface.getQueryInfo.onSuccess");
        return;
    L6:
        r6 = 0;
    L9:
        String r2 = this.zza;
        Locale r7 = Locale.getDefault();
        Object[] r8 = new Object[3];
        r8[0] = r2;
        r8[1] = r9.getQuery();
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L12;
        r1 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjR)).longValue();
    L12:
        r8[2] = Long.valueOf(r1);
        r10 = String.format(r7, "window.postMessage({'paw_id': '%1$s', 'signal': '%2$s', 'sdk_ttl_ms': %3$d}, '*');", r8);
        goto L14
    }
}
