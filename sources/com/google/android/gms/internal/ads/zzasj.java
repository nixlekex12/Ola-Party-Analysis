package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zzasj extends zzare {
    private final Object zza;

    @Nullable
    @GuardedBy
    private final zzarj zzb;

    public zzasj(int r1, String r2, zzarj r3, @Nullable zzari r4) {
        super(r1, r2, r4);
        this.zza = new Object();
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzare
    protected final zzark zzh(zzara r11) {
        byte[] r1 = r11.zzb;     // Catch: UnsupportedEncodingException -> L18
        Map r2 = r11.zzc;     // Catch: UnsupportedEncodingException -> L18
        String r3 = "ISO-8859-1";
        if (r2 == null) goto L16;
        String r4 = (String) r2.get("Content-Type");     // Catch: UnsupportedEncodingException -> L18
        if (r4 == null) goto L16;
        String[] r5 = r4.split(";", 0);     // Catch: UnsupportedEncodingException -> L18
        int r6 = 1;
    L9:
        if (r6 >= r5.length) goto L16;
        String[] r7 = r5[r6].trim().split(ContainerUtils.KEY_VALUE_DELIMITER, 0);     // Catch: UnsupportedEncodingException -> L18
        if (r7.length != 2) goto L15;
        if (r7[0].equals("charset") == false) goto L15;
        r3 = r7[1];     // Catch: UnsupportedEncodingException -> L18
    L15:
        r6 = r6 + 1;     // Catch: UnsupportedEncodingException -> L18
    L16:
        String r0 = new String(r1, r3);     // Catch: UnsupportedEncodingException -> L18
    L20:
        return zzark.zzb(r0, zzasb.zzb(r11));
    L18:
        r0 = new String(r11.zzb);
        goto L20
    }

    @Override // com.google.android.gms.internal.ads.zzare
    protected /* bridge */ /* synthetic */ void zzo(Object r1) {
        zzz((String) r1);
    }

    protected void zzz(String r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzarj r1 = this.zzb;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r1.zza(r3);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
