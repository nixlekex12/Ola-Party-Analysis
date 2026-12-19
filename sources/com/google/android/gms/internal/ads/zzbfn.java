package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbfn extends androidx.browser.customtabs.c {
    private final AtomicBoolean zza;
    private final List zzb;
    private final zzbfq zzc;

    @Nullable
    private final androidx.browser.customtabs.c zzd;

    zzbfn(@NonNull zzbfq r3, @Nullable androidx.browser.customtabs.c r4) {
        this.zza = new AtomicBoolean(false);
        this.zzd = r4;
        this.zzc = r3;
        zzbeg r5 = zzbep.zzjP;
        this.zzb = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).split(","));
    }

    @Override // androidx.browser.customtabs.c
    public final void extraCallback(String r2, @Nullable Bundle r3) {
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.extraCallback(r2, r3);
        return;
    }

    @Override // androidx.browser.customtabs.c
    @Nullable
    public final Bundle extraCallbackWithResult(String r2, @Nullable Bundle r3) {
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.extraCallbackWithResult(r2, r3);
    }

    @Override // androidx.browser.customtabs.c
    public final void onActivityResized(int r2, int r3, Bundle r4) {
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.onActivityResized(r2, r3, r4);
        return;
    }

    @Override // androidx.browser.customtabs.c
    public final void onMessageChannelReady(@Nullable Bundle r3) {
        this.zza.set(false);
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.onMessageChannelReady(r3);
        return;
    }

    @Override // androidx.browser.customtabs.c
    public final void onNavigationEvent(int r3, @Nullable Bundle r4) {
        this.zza.set(false);
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 == null) goto L5;
        r0.onNavigationEvent(r3, r4);
    L5:
        this.zzc.zzi(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
        if (this.zzc == null) goto L13;
        List r5 = this.zzb;
        if (r5 != null) goto L10;
        return;
    L10:
        if (r5.contains(String.valueOf(r3)) == false) goto L15;
        this.zzc.zzf();
        return;
    L15:
        return;
    }

    @Override // androidx.browser.customtabs.c
    public final void onPostMessage(String r4, @Nullable Bundle r5) {
        JSONObject r0 = new JSONObject(r4);     // Catch: JSONException -> L6
        if (r0.optInt("gpa", -1) != 0) goto L8;
        this.zza.set(true);     // Catch: JSONException -> L6
        this.zzc.zzh(r0.getString("paw_id"));     // Catch: JSONException -> L6
    L8:
        androidx.browser.customtabs.c r1 = this.zzd;
        if (r1 == null) goto L14;
        r1.onPostMessage(r4, r5);
        return;
    L14:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Message is not in JSON format: ", e);
        goto L8
    }

    @Override // androidx.browser.customtabs.c
    public final void onRelationshipValidationResult(int r2, Uri r3, boolean r4, @Nullable Bundle r5) {
        androidx.browser.customtabs.c r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.onRelationshipValidationResult(r2, r3, r4, r5);
        return;
    }

    public final Boolean zza() {
        return Boolean.valueOf(this.zza.get());
    }
}
