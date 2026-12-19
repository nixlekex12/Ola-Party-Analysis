package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import androidx.annotation.StringRes;
import androidx.appcompat.app.d;
import androidx.browser.customtabs.g;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhm {
    public static Status zza(Intent r1) {
        zziy.zzc(r1, "Intent must not be null.");     // Catch: Throwable -> L4 Error -> L6
        Status r2 = (Status) r1.getParcelableExtra("places/status");     // Catch: Throwable -> L4 Error -> L6
        zziy.zzc(r2, "Intent expected to contain a Status, but doesn't.");     // Catch: Throwable -> L4 Error -> L6
        return r2;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public static Place zzb(Intent r1) {
        zziy.zzc(r1, "Intent must not be null.");     // Catch: Throwable -> L4 Error -> L6
        Place r2 = (Place) r1.getParcelableExtra("places/selected_place");     // Catch: Throwable -> L4 Error -> L6
        zziy.zzc(r2, "Intent expected to contain a Place, but doesn't.");     // Catch: Throwable -> L4 Error -> L6
        return r2;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public static String zzc(Context r3, @StringRes int r4) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        Locale r0 = r3.getResources().getConfiguration().locale;
    L7:
        if (Places.isInitialized() == false) goto L9;
        Locale r1 = Places.zzc().zzb();
    L11:
        if (r1.equals(r0) == true) goto L13;
        Configuration r2 = new Configuration(r3.getResources().getConfiguration());
        r2.setLocale(r1);
        r3 = r3.createConfigurationContext(r2);
    L13:
        return r3.getResources().getString(r4);
    L9:
        r1 = r0;
        goto L11
    L5:
        r0 = g.a(d.a(r3.getResources().getConfiguration()), 0);
        goto L7
    }
}
