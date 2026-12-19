package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhx extends zzhv {
    public final int zzd;

    @Nullable
    public final String zze;
    public final Map zzf;
    public final byte[] zzg;

    public zzhx(int r9, @Nullable String r10, @Nullable IOException r11, Map r12, zzhh r13, byte[] r14) {
        super("Response code: " + r9, r11, r13, AdError.INTERNAL_ERROR_2004, 1);
        this.zzd = r9;
        this.zze = r10;
        this.zzf = r12;
        this.zzg = r14;
    }
}
