package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzch extends IOException {
    public final boolean zza;
    public final int zzb;

    protected zzch(@Nullable String r1, @Nullable Throwable r2, boolean r3, int r4) {
        super(r1, r2);
        this.zza = r3;
        this.zzb = r4;
    }

    public static zzch zza(@Nullable String r2, @Nullable Throwable r3) {
        return new zzch(r2, r3, true, 1);
    }

    public static zzch zzb(@Nullable String r3, @Nullable Throwable r4) {
        return new zzch(r3, r4, true, 0);
    }

    public static zzch zzc(@Nullable String r4) {
        return new zzch(r4, null, false, 1);
    }

    @Override // java.lang.Throwable
    @Nullable
    public final String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.zza + ", dataType=" + this.zzb + "}";
    }
}
