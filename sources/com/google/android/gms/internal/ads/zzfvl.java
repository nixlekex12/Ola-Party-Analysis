package com.google.android.gms.internal.ads;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import javax.annotation.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvl {
    public static final int zza = 0;
    public static final ClipData zzb = null;

    static {
        if (Build.VERSION.SDK_INT <= 22) goto L5;
        int r0 = 67108864;
    L6:
        zza = r0;
        zzb = ClipData.newIntent("", new Intent());
        return;
    L5:
        r0 = 0;
        goto L6
    }

    @Nullable
    public static PendingIntent zza(Context r0, int r1, Intent r2, int r3) {
        return PendingIntent.getActivity(r0, 0, zzc(r2, 201326592, 0), 201326592);
    }

    @Nullable
    public static PendingIntent zzb(Context r0, int r1, Intent r2, int r3, int r4) {
        return PendingIntent.getService(r0, 0, zzc(r2, r3, 0), r3);
    }

    private static Intent zzc(Intent r8, int r9, int r10) {
        boolean r0 = true;
        if ((r9 & 88) != 0) goto L5;
        boolean r11 = true;
    L6:
        zzfyg.zzf(r11, "Cannot set any dangerous parts of intent to be mutable.");
        if ((r9 & 1) != 0) goto L9;
    L12:
        boolean r12 = true;
    L13:
        zzfyg.zzf(r12, "Cannot use Intent.FILL_IN_ACTION unless the action is marked as mutable.");
        if ((r9 & 2) != 0) goto L16;
    L19:
        boolean r13 = true;
    L20:
        zzfyg.zzf(r13, "Cannot use Intent.FILL_IN_DATA unless the data is marked as mutable.");
        if ((r9 & 4) != 0) goto L23;
    L26:
        boolean r14 = true;
    L27:
        zzfyg.zzf(r14, "Cannot use Intent.FILL_IN_CATEGORIES unless the category is marked as mutable.");
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L30;
    L33:
        boolean r15 = true;
    L34:
        zzfyg.zzf(r15, "Cannot use Intent.FILL_IN_CLIP_DATA unless the clip data is marked as mutable.");
        if (r8.getComponent() == null) goto L37;
        boolean r16 = true;
    L38:
        zzfyg.zzf(r16, "Must set component on Intent.");
        if (zzd(0, 1) == false) goto L42;
        zzfyg.zzf(!zzd(r9, 67108864), "Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.");
    L48:
        Intent r17 = new Intent(r8);
        if (Build.VERSION.SDK_INT < 23) goto L53;
        if (zzd(r9, 67108864) == false) goto L53;
    L75:
        return r17;
    L53:
        if (r17.getPackage() != null) goto L56;
        r17.setPackage(r17.getComponent().getPackageName());
    L56:
        if (zzd(0, 3) == true) goto L61;
        if (r17.getAction() != null) goto L61;
        r17.setAction("");
    L61:
        if (zzd(0, 9) == true) goto L66;
        if (r17.getCategories() != null) goto L66;
        r17.addCategory("");
    L66:
        if (zzd(0, 5) == true) goto L71;
        if (r17.getData() != null) goto L71;
        r17.setDataAndType(Uri.EMPTY, "*/*");
    L71:
        if (zzd(0, 17) == true) goto L75;
        if (r17.getClipData() != null) goto L75;
        r17.setClipData(zzb);
        goto L75
    L42:
        if (Build.VERSION.SDK_INT >= 23) goto L44;
    L47:
        zzfyg.zzf(r0, "Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.");
        goto L48
    L44:
        if (zzd(r9, 67108864) == true) goto L47;
        r0 = false;
        goto L47
    L37:
        r16 = false;
        goto L38
    L30:
        if (zzd(0, 17) == true) goto L33;
        r15 = false;
        goto L34
    L23:
        if (zzd(0, 9) == true) goto L26;
        r14 = false;
        goto L27
    L16:
        if (zzd(0, 5) == true) goto L19;
        r13 = false;
        goto L20
    L9:
        if (zzd(0, 3) == true) goto L12;
        r12 = false;
        goto L13
    L5:
        r11 = false;
        goto L6
    }

    private static boolean zzd(int r0, int r1) {
        if ((r0 & r1) != r1) goto L6;
        return true;
    L6:
        return false;
    }
}
