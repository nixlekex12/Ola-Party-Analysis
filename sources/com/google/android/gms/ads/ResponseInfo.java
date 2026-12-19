package com.google.android.gms.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzu;
import com.google.android.gms.ads.internal.util.client.zzm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ResponseInfo {

    @Nullable
    private final zzdn zza;
    private final List zzb;

    @Nullable
    private AdapterResponseInfo zzc;

    private ResponseInfo(@Nullable zzdn r3) {
        this.zza = r3;
        this.zzb = new ArrayList();
        if (r3 != null) goto L25;
    L15:
        zzdn r4 = this.zza;
        if (r4 == null) goto L35;
        zzu r5 = r4.zzf();     // Catch: RemoteException -> L22
        if (r5 == null) goto L34;
        this.zzc = AdapterResponseInfo.zza(r5);
        return;
    L34:
        return;
    L22:
        e = move-exception;
        zzm.zzh("Could not forward getLoadedAdapterResponse to ResponseInfo.", e);
        return;
    L35:
        return;
    L25:
        List r6 = r3.zzj();     // Catch: RemoteException -> L13
        if (r6 == null) goto L15;
        Iterator r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L15;
        AdapterResponseInfo r0 = AdapterResponseInfo.zza((zzu) r7.next());
        if (r0 == null) goto L9;
        this.zzb.add(r0);
    L13:
        e = move-exception;
        zzm.zzh("Could not forward getAdapterResponseInfo to ResponseInfo.", e);
        goto L15
    }

    @Nullable
    public static ResponseInfo zza(@Nullable zzdn r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return new ResponseInfo(r1);
    }

    @NonNull
    public static ResponseInfo zzb(@Nullable zzdn r1) {
        return new ResponseInfo(r1);
    }

    @NonNull
    public List<AdapterResponseInfo> getAdapterResponses() {
        return this.zzb;
    }

    @Nullable
    public AdapterResponseInfo getLoadedAdapterResponseInfo() {
        return this.zzc;
    }

    @Nullable
    public String getMediationAdapterClassName() {
        zzdn r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return r0.zzg();
    L12:
        return null;
    L6:
        e = move-exception;
        zzm.zzh("Could not forward getMediationAdapterClassName to ResponseInfo.", e);
        return null;
    }

    @NonNull
    public Bundle getResponseExtras() {
        zzdn r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L9;
        return r0.zze();
    L9:
        return new Bundle();
    L6:
        e = move-exception;
        zzm.zzh("Could not forward getResponseExtras to ResponseInfo.", e);
        goto L9
    }

    @Nullable
    public String getResponseId() {
        zzdn r0 = this.zza;     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return r0.zzi();
    L12:
        return null;
    L6:
        e = move-exception;
        zzm.zzh("Could not forward getResponseId to ResponseInfo.", e);
        return null;
    }

    @NonNull
    public String toString() {
        return zzd().toString(2);
    L4:
        return "Error forming toString output.";
    }

    @Nullable
    @VisibleForTesting
    public final zzdn zzc() {
        return this.zza;
    }

    @NonNull
    public final JSONObject zzd() throws JSONException {
        JSONObject r0 = new JSONObject();
        String r1 = getResponseId();
        if (r1 != null) goto L5;
        r0.put("Response ID", "null");
    L6:
        String r2 = getMediationAdapterClassName();
        if (r2 != null) goto L9;
        r0.put("Mediation Adapter Class Name", "null");
    L10:
        JSONArray r3 = new JSONArray();
        Iterator r4 = this.zzb.iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        r3.put(((AdapterResponseInfo) r4.next()).zzb());
        goto L12
    L14:
        r0.put("Adapter Responses", r3);
        AdapterResponseInfo r5 = this.zzc;
        if (r5 == null) goto L17;
        r0.put("Loaded Adapter Response", r5.zzb());
    L17:
        Bundle r6 = getResponseExtras();
        if (r6 == null) goto L20;
        r0.put("Response Extras", zzay.zzb().zzi(r6));
    L20:
        return r0;
    L9:
        r0.put("Mediation Adapter Class Name", r2);
        goto L10
    L5:
        r0.put("Response ID", r1);
        goto L6
    }
}
