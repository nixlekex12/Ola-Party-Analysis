package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public final class zzga {
    public static String zza(Context r2) {
        return r2.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    L5:
        return r2.getPackageName();
    }

    @Nullable
    public static final String zzb(String r1, Resources r2, String r3) {
        int r4 = r2.getIdentifier(r1, "string", r3);
        if (r4 == 0) goto L10;
        return r2.getString(r4);
    L11:
        return null;
    L10:
        return null;
    }
}
