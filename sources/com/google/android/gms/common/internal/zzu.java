package com.google.android.gms.common.internal;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class zzu {
    private static final Uri zza = null;
    private static final Uri zzb = null;

    static {
        Uri r0 = Uri.parse("https://plus.google.com/");
        zza = r0;
        zzb = r0.buildUpon().appendPath("circles").appendPath("find").build();
    }
}
