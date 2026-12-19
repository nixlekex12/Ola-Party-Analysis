package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.query.UpdateClickUrlCallback;
import com.google.android.gms.ads.query.UpdateImpressionUrlsCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbwd {

    @Nonnull
    private final View zza;

    @Nullable
    private final Map zzb;

    @Nullable
    private final zzcbg zzc;

    public zzbwd(zzbwc r4) {
        View r0 = zzbwc.zza(r4);
        this.zza = r0;
        Map r1 = zzbwc.zzd(r4);
        this.zzb = r1;
        zzcbg r5 = zzbvx.zza(zzbwc.zza(r4).getContext());
        this.zzc = r5;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r1.isEmpty() == true) goto L14;
        r5.zzg(new zzbwe(ObjectWrapper.wrap(r0).asBinder(), ObjectWrapper.wrap(r1).asBinder()));     // Catch: RemoteException -> L9
        return;
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to call remote method.");
        return;
    }

    public final void zza(List r4) {
        if (r4 != null) goto L4;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No click urls were passed to recordClick");
        return;
    L4:
        if (r4.isEmpty() == true) goto L14;
        if (this.zzc != null) goto L16;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to get internal reporting info generator in recordClick.");
    L16:
        this.zzc.zzh(r4, ObjectWrapper.wrap(this.zza), new zzbwb(this, r4));     // Catch: RemoteException -> L11
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("RemoteException recording click: ".concat(e.toString()));
    }

    public final void zzb(List r4) {
        if (r4 != null) goto L4;
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No impression urls were passed to recordImpression");
        return;
    L4:
        if (r4.isEmpty() == true) goto L15;
        zzcbg r0 = this.zzc;
        if (r0 != null) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to get internal reporting info generator from recordImpression.");
        return;
    L17:
        r0.zzi(r4, ObjectWrapper.wrap(this.zza), new zzbwa(this, r4));     // Catch: RemoteException -> L10
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("RemoteException recording impression urls: ".concat(e.toString()));
    }

    public final void zzc(MotionEvent r2) {
        zzcbg r0 = this.zzc;
        if (r0 != null) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Failed to get internal reporting info generator.");
        return;
    L10:
        r0.zzk(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L6
        return;
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to call remote method.");
    }

    public final void zzd(Uri r5, UpdateClickUrlCallback r6) {
        if (this.zzc != null) goto L10;
        r6.onFailure("Failed to get internal reporting info generator.");
    L10:
        this.zzc.zzl(new ArrayList(Arrays.asList(new Uri[]{r5})), ObjectWrapper.wrap(this.zza), new zzbvz(this, r6));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        r6.onFailure("Internal error: ".concat(e.toString()));
    }

    public final void zze(List r4, UpdateImpressionUrlsCallback r5) {
        if (this.zzc != null) goto L10;
        r5.onFailure("Failed to get internal reporting info generator.");
    L10:
        this.zzc.zzm(r4, ObjectWrapper.wrap(this.zza), new zzbvy(this, r5));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        r5.onFailure("Internal error: ".concat(e.toString()));
    }
}
