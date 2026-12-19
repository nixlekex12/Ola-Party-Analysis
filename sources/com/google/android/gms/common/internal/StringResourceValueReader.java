package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class StringResourceValueReader {
    private final Resources zza;
    private final String zzb;

    public StringResourceValueReader(@NonNull Context r2) {
        Preconditions.checkNotNull(r2);
        Resources r3 = r2.getResources();
        this.zza = r3;
        this.zzb = r3.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @Nullable
    @KeepForSdk
    public String getString(@NonNull String r4) {
        String r0 = this.zzb;
        int r5 = this.zza.getIdentifier(r4, "string", r0);
        if (r5 != 0) goto L7;
        return null;
    L7:
        return this.zza.getString(r5);
    }
}
