package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzhc extends IOException {
    public final int zza;

    public zzhc(int r1) {
        this.zza = r1;
    }

    public zzhc(@Nullable String r1, int r2) {
        super(r1);
        this.zza = r2;
    }

    public zzhc(@Nullable String r1, @Nullable Throwable r2, int r3) {
        super(r1, r2);
        this.zza = r3;
    }

    public zzhc(@Nullable Throwable r1, int r2) {
        super(r1);
        this.zza = r2;
    }
}
