package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbev {
    public zzbev() {
    }

    public static final void zza(zzbeu r3, @Nullable zzbes r4) {
        if (r4.zza() == null) goto L11;
        if (TextUtils.isEmpty(r4.zzb()) == true) goto L9;
        r3.zzd(r4.zza(), r4.zzb(), r4.zzc(), r4.zzd());
        return;
    L9:
        throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
    L11:
        throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
    }
}
