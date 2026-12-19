package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjh extends zzcj {

    @Deprecated
    public static final zzn zzd = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;
    private static final String zzo = null;
    private static final String zzp = null;
    private static final String zzq = null;
    public final int zze;

    @Nullable
    public final String zzf;
    public final int zzg;

    @Nullable
    public final zzan zzh;
    public final int zzi;

    @Nullable
    public final zzvo zzj;
    final boolean zzk;

    static {
        zzd = new zzjg();
        zzl = Integer.toString(1001, 36);
        zzm = Integer.toString(1002, 36);
        zzn = Integer.toString(1003, 36);
        zzo = Integer.toString(1004, 36);
        zzp = Integer.toString(1005, 36);
        zzq = Integer.toString(1006, 36);
    }

    private zzjh(int r11, Throwable r12, int r13) {
        this(r11, r12, null, r13, null, -1, null, 4, false);
    }

    private zzjh(int r14, @Nullable Throwable r15, @Nullable String r16, int r17, @Nullable String r18, int r19, @Nullable zzan r20, int r21, boolean r22) {
        if (r14 != 0) goto L5;
        String r0 = "Source error";
    L26:
        if (TextUtils.isEmpty(null) == true) goto L28;
        r0 = r0.concat(": null");
    L28:
        this(r0, r15, r17, r14, r18, r19, r20, r21, null, SystemClock.elapsedRealtime(), r22);
        return;
    L5:
        if (r14 == 1) goto L7;
        r0 = "Unexpected runtime error";
        goto L26
    L7:
        String r1 = String.valueOf(r20);
        int r2 = zzgd.zza;
        if (r21 == 0) goto L22;
        if (r21 != 1) goto L11;
        String r3 = "NO_UNSUPPORTED_TYPE";
    L23:
        r0 = r18 + " error, index=" + r19 + ", format=" + r1 + ", format_supported=" + r3;
        goto L26
    L11:
        if (r21 != 2) goto L13;
        r3 = "NO_UNSUPPORTED_DRM";
        goto L23
    L13:
        if (r21 != 3) goto L15;
        r3 = "NO_EXCEEDS_CAPABILITIES";
        goto L23
    L15:
        if (r21 != 4) goto L18;
        r3 = "YES";
        goto L23
    L18:
        throw new IllegalStateException();
    L22:
        r3 = "NO";
        goto L23
    }

    private zzjh(String r9, @Nullable Throwable r10, int r11, int r12, @Nullable String r13, int r14, @Nullable zzan r15, int r16, @Nullable zzvo r17, long r18, boolean r20) {
        super(r9, r10, r11, r18);
        boolean r0 = false;
        int r2 = r12;
        if (r20 == false) goto L7;
        if (r2 != 1) goto L6;
        r2 = 1;
        goto L7
    L6:
        boolean r3 = false;
    L8:
        zzeq.zzd(r3);
        if (r10 == null) goto L12;
        r0 = true;
    L12:
        zzeq.zzd(r0);
        this.zze = r2;
        this.zzf = r13;
        this.zzg = r14;
        this.zzh = r15;
        this.zzi = r16;
        this.zzj = r17;
        this.zzk = r20;
        return;
    L7:
        r3 = true;
        goto L8
    }

    public static zzjh zzb(Throwable r11, String r12, int r13, @Nullable zzan r14, int r15, boolean r16, int r17) {
        if (r14 != null) goto L5;
        int r8 = 4;
    L7:
        return new zzjh(1, r11, null, r17, r12, r13, r14, r8, r16);
    L5:
        r8 = r15;
        goto L7
    }

    public static zzjh zzc(IOException r2, int r3) {
        return new zzjh(0, r2, r3);
    }

    public static zzjh zzd(RuntimeException r2, int r3) {
        return new zzjh(2, r2, r3);
    }

    @CheckResult
    final zzjh zza(@Nullable zzvo r15) {
        String r1 = getMessage();
        int r0 = zzgd.zza;
        long r10 = this.zzc;
        boolean r12 = this.zzk;
        return new zzjh(r1, getCause(), this.zzb, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, r15, r10, r12);
    }
}
