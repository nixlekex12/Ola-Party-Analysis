package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfig {
    private final Pattern zza;

    @VisibleForTesting
    public zzfig() {
        zzbeg r0 = zzbep.zzhc;     // Catch: PatternSyntaxException -> L5
        Pattern r1 = Pattern.compile((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0));     // Catch: PatternSyntaxException -> L5
    L6:
        this.zza = r1;
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final String zza(@Nullable String r2) {
        Pattern r0 = this.zza;
        if (r0 == null) goto L10;
        if (r2 == null) goto L13;
        Matcher r3 = r0.matcher(r2);
        if (r3.find() == true) goto L9;
        return null;
    L9:
        return r3.group();
    L13:
        return null;
    L10:
        return null;
    }
}
