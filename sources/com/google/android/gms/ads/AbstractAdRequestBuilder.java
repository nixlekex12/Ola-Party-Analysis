package com.google.android.gms.ads;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.internal.client.zzdw;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.mediation.customevent.CustomEvent;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAdRequestBuilder<T extends AbstractAdRequestBuilder<T>> {
    protected final zzdw zza;

    protected AbstractAdRequestBuilder() {
        zzdw r0 = new zzdw();
        this.zza = r0;
        r0.zzt("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    @NonNull
    @Deprecated
    public T addCustomEventExtrasBundle(@NonNull Class<? extends CustomEvent> r2, @NonNull Bundle r3) {
        this.zza.zzo(r2, r3);
        return (T) self();
    }

    @NonNull
    public T addKeyword(@NonNull String r2) {
        this.zza.zzq(r2);
        return (T) self();
    }

    @NonNull
    public T addNetworkExtrasBundle(@NonNull Class<? extends MediationExtrasReceiver> r2, @NonNull Bundle r3) {
        this.zza.zzr(r2, r3);
        if (r2.equals(AdMobAdapter.class) == false) goto L8;
        if (r3.getBoolean("_emulatorLiveAds") == false) goto L8;
        this.zza.zzu("B3EEABB8EE11C2BE770B684D95219ECB");
    L8:
        return (T) self();
    }

    @NonNull
    protected abstract T self();

    @NonNull
    public T setAdString(@NonNull String r2) {
        this.zza.zzv(r2);
        return (T) self();
    }

    @NonNull
    public T setContentUrl(@NonNull String r7) {
        Preconditions.checkNotNull(r7, "Content URL must be non-null.");
        Preconditions.checkNotEmpty(r7, "Content URL must be non-empty.");
        int r0 = r7.length();
        boolean r4 = false;
        Object[] r1 = {512, Integer.valueOf(r7.length())};
        if (r0 > 512) goto L5;
        r4 = true;
    L5:
        Preconditions.checkArgument(r4, "Content URL must not exceed %d in length.  Provided length was %d.", r1);
        this.zza.zzw(r7);
        return (T) self();
    }

    @NonNull
    public T setHttpTimeoutMillis(int r2) {
        this.zza.zzx(r2);
        return (T) self();
    }

    @NonNull
    public T setNeighboringContentUrls(@NonNull List<String> r2) {
        if (r2 != null) goto L6;
        zzm.zzj("neighboring content URLs list should not be null");
    L5:
        return (T) self();
    L6:
        this.zza.zzz(r2);
        goto L5
    }

    @NonNull
    public T setRequestAgent(@NonNull String r2) {
        this.zza.zzB(r2);
        return (T) self();
    }

    @NonNull
    @Deprecated
    public final AbstractAdRequestBuilder zza(@NonNull String r2) {
        this.zza.zzt(r2);
        return self();
    }

    @NonNull
    @Deprecated
    public final AbstractAdRequestBuilder zzb(boolean r2) {
        this.zza.zzy(r2);
        return self();
    }

    @NonNull
    @Deprecated
    public final AbstractAdRequestBuilder zzc(boolean r2) {
        this.zza.zzC(r2);
        return self();
    }
}
