package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp {
    public static final zzp zza = null;

    static {
        zza = new zzp();
    }

    @VisibleForTesting
    protected zzp() {
    }

    public final zzl zza(Context r32, zzdx r33) {
        String r14 = r33.zzk();
        Set r1 = r33.zzp();
        if (r1.isEmpty() == true) goto L5;
        List r7 = Collections.unmodifiableList(new ArrayList(r1));
    L6:
        boolean r8 = r33.zzr(r32);
        Bundle r5 = r33.zzf(AdMobAdapter.class);
        String r11 = r33.zzl();
        SearchAdRequest r2 = r33.zzi();
        if (r2 == null) goto L9;
        zzfh r12 = new zzfh(r2);
    L10:
        Context r3 = r32.getApplicationContext();
        if (r3 == null) goto L13;
        String r4 = r3.getPackageName();
        zzay.zzb();
        String r19 = com.google.android.gms.ads.internal.util.client.zzf.zzr(Thread.currentThread().getStackTrace(), r4);
    L14:
        boolean r20 = r33.zzq();
        RequestConfiguration r27 = zzej.zzf().zzc();
        return new zzl(8, -1, r5, -1, r7, r8, Math.max(r33.zzb(), r27.getTagForChildDirectedTreatment()), false, r11, r12, null, r14, r33.zzg(), r33.zze(), Collections.unmodifiableList(new ArrayList(r33.zzo())), r33.zzm(), r19, r20, null, r27.getTagForUnderAgeOfConsent(), (String) Collections.max(Arrays.asList(new String[]{null, r27.getMaxAdContentRating()}), new zzo()), r33.zzn(), r33.zza(), r33.zzj(), r27.getPublisherPrivacyPersonalizationState().getValue(), r33.zzc());
    L13:
        r19 = null;
        goto L14
    L9:
        r12 = null;
        goto L10
    L5:
        r7 = null;
        goto L6
    }
}
