package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxd {
    private static final String[] zza = null;
    private final String zzb;
    private final String[] zzc;
    private final zzawz zzd;

    static {
        zza = new String[]{"/aclk", "/pcs/click", "/dbm/clk"};
    }

    @Deprecated
    public zzaxd(zzawz r4) {
        this.zzb = "ad.doubleclick.net";
        this.zzc = new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
        this.zzd = r4;
    }

    private final Uri zzg(Uri r9, String r10) throws zzaxe {
        r9.getClass();
        if (r9.getHost().equals(this.zzb) == false) goto L18;
        if (r9.getPath().contains(";") == false) goto L18;
        if (r9.toString().contains("dc_ms=") == true) goto L16;
        String r5 = r9.toString();     // Catch: UnsupportedOperationException -> L28
        int r6 = r5.indexOf(";adurl");     // Catch: UnsupportedOperationException -> L28
        if (r6 == (-1)) goto L14;
        int r7 = r6 + 1;     // Catch: UnsupportedOperationException -> L28
        StringBuilder r11 = new StringBuilder(r5.substring(0, r7));     // Catch: UnsupportedOperationException -> L28
        r11.append("dc_ms");     // Catch: UnsupportedOperationException -> L28
        r11.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedOperationException -> L28
        r11.append(r10);     // Catch: UnsupportedOperationException -> L28
        r11.append(";");     // Catch: UnsupportedOperationException -> L28
        r11.append(r5.substring(r7));     // Catch: UnsupportedOperationException -> L28
    L12:
        String r12 = r11.toString();     // Catch: UnsupportedOperationException -> L28
    L33:
        return Uri.parse(r12);
    L14:
        String r13 = r9.getEncodedPath();     // Catch: UnsupportedOperationException -> L28
        int r4 = r5.indexOf(r13);     // Catch: UnsupportedOperationException -> L28
        r12 = r5.substring(0, r13.length() + r4) + ";dc_ms" + ContainerUtils.KEY_VALUE_DELIMITER + r10 + ";" + r5.substring(r4 + r13.length());     // Catch: UnsupportedOperationException -> L28
        goto L33
    L16:
        throw new zzaxe("Parameter already exists: dc_ms");     // Catch: UnsupportedOperationException -> L28
    L18:
        if (r9.getQueryParameter("ms") != null) goto L27;
        String r2 = r9.toString();     // Catch: UnsupportedOperationException -> L28
        int r8 = r2.indexOf("&adurl");     // Catch: UnsupportedOperationException -> L28
        if (r8 != (-1)) goto L22;
        r8 = r2.indexOf("?adurl");     // Catch: UnsupportedOperationException -> L28
    L22:
        if (r8 == (-1)) goto L25;
        int r14 = r8 + 1;     // Catch: UnsupportedOperationException -> L28
        r11 = new StringBuilder(r2.substring(0, r14));     // Catch: UnsupportedOperationException -> L28
        r11.append("ms");     // Catch: UnsupportedOperationException -> L28
        r11.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedOperationException -> L28
        r11.append(r10);     // Catch: UnsupportedOperationException -> L28
        r11.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedOperationException -> L28
        r11.append(r2.substring(r14));     // Catch: UnsupportedOperationException -> L28
        goto L12
    L25:
        return r9.buildUpon().appendQueryParameter("ms", r10).build();
    L27:
        throw new zzaxe("Query parameter already exists: ms");     // Catch: UnsupportedOperationException -> L28
    L29:
        throw new zzaxe("Provided Uri is not in a valid state");
    }

    @Deprecated
    public final Uri zza(Uri r3, Context r4, View r5, Activity r6) throws zzaxe {
        return zzg(r3, this.zzd.zzf(r4, r3.getQueryParameter("ai"), r5, r6));
    L5:
        throw new zzaxe("Provided Uri is not in a valid state");
    }

    @Deprecated
    public final Uri zzb(Uri r2, Context r3) throws zzaxe {
        return zzg(r2, this.zzd.zzg(r3));
    }

    @Deprecated
    public final zzawz zzc() {
        return this.zzd;
    }

    @Deprecated
    public final void zzd(MotionEvent r2) {
        this.zzd.zzk(r2);
    }

    public final boolean zze(Uri r6) {
        if (zzf(r6) == false) goto L12;
        String[] r0 = zza;
        int r2 = 0;
    L6:
        if (r2 >= 3) goto L12;
        String r3 = r0[r2];
        if (r6.getPath().endsWith(r3) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public final boolean zzf(Uri r5) {
        r5.getClass();
        String r6 = r5.getHost();     // Catch: NullPointerException -> L12
        String[] r1 = this.zzc;     // Catch: NullPointerException -> L12
        int r2 = 0;
    L5:
        if (r2 >= 3) goto L11;
        if (r6.endsWith(r1[r2]) == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return true;
    L11:
        return false;
    }
}
