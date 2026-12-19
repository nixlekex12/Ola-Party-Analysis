package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfhs {
    private final zzaxd zza;

    @VisibleForTesting
    public zzfhs(zzaxd r1) {
        this.zza = r1;
    }

    private static final Uri zzb(Uri r8, String r9) throws zzaxe {
        if (r8 == null) goto L27;
        String r5 = r8.getHost();     // Catch: NullPointerException -> L39 UnsupportedOperationException -> L37
        String r6 = r8.getPath();     // Catch: NullPointerException -> L39 UnsupportedOperationException -> L37
        if (r5 == null) goto L27;
        if (r5.equals("ad.doubleclick.net") == false) goto L27;
        if (r6 == null) goto L27;
        if (r6.contains(";") == false) goto L27;
        if (r8.toString().contains("dc_ms=") == true) goto L25;
        String r7 = r8.toString();     // Catch: UnsupportedOperationException -> L37
        int r10 = r7.indexOf(";adurl");     // Catch: UnsupportedOperationException -> L37
        if (r10 == (-1)) goto L19;
        int r11 = r10 + 1;     // Catch: UnsupportedOperationException -> L37
        StringBuilder r12 = new StringBuilder(r7.substring(0, r11));     // Catch: UnsupportedOperationException -> L37
        r12.append("dc_ms");     // Catch: UnsupportedOperationException -> L37
        r12.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedOperationException -> L37
        r12.append(r9);     // Catch: UnsupportedOperationException -> L37
        r12.append(";");     // Catch: UnsupportedOperationException -> L37
        r12.append(r7, r11, r7.length());     // Catch: UnsupportedOperationException -> L37
    L17:
        String r13 = r12.toString();     // Catch: UnsupportedOperationException -> L37
    L42:
        return Uri.parse(r13);
    L19:
        String r14 = r8.getEncodedPath();     // Catch: UnsupportedOperationException -> L37
        if (r14 == null) goto L23;
        int r4 = r7.indexOf(r14);     // Catch: UnsupportedOperationException -> L37
        StringBuilder r15 = new StringBuilder(r7.substring(0, r14.length() + r4));     // Catch: UnsupportedOperationException -> L37
        r15.append(";");     // Catch: UnsupportedOperationException -> L37
        r15.append("dc_ms");     // Catch: UnsupportedOperationException -> L37
        r15.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedOperationException -> L37
        r15.append(r9);     // Catch: UnsupportedOperationException -> L37
        r15.append(";");     // Catch: UnsupportedOperationException -> L37
        r15.append(r7, r4 + r14.length(), r7.length());     // Catch: UnsupportedOperationException -> L37
        r13 = r15.toString();     // Catch: UnsupportedOperationException -> L37
        goto L42
    L23:
        throw new UnsupportedOperationException();     // Catch: UnsupportedOperationException -> L37
    L25:
        throw new zzaxe("Parameter already exists: dc_ms");     // Catch: UnsupportedOperationException -> L37
    L38:
        throw new zzaxe("Provided Uri is not in a valid state");
    L27:
        if (r8.getQueryParameter("ms") != null) goto L36;
        String r1 = r8.toString();     // Catch: UnsupportedOperationException -> L37
        int r16 = r1.indexOf("&adurl");     // Catch: UnsupportedOperationException -> L37
        if (r16 != (-1)) goto L31;
        r16 = r1.indexOf("?adurl");     // Catch: UnsupportedOperationException -> L37
    L31:
        if (r16 == (-1)) goto L34;
        int r17 = r16 + 1;     // Catch: UnsupportedOperationException -> L37
        r12 = new StringBuilder(r1.substring(0, r17));     // Catch: UnsupportedOperationException -> L37
        r12.append("ms");     // Catch: UnsupportedOperationException -> L37
        r12.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedOperationException -> L37
        r12.append(r9);     // Catch: UnsupportedOperationException -> L37
        r12.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedOperationException -> L37
        r12.append(r1, r17, r1.length());     // Catch: UnsupportedOperationException -> L37
        goto L17
    L34:
        return r8.buildUpon().appendQueryParameter("ms", r9).build();
    L36:
        throw new zzaxe("Query parameter already exists: ms");     // Catch: UnsupportedOperationException -> L37
    }

    public final Uri zza(Uri r3, Context r4, View r5, @Nullable Activity r6) throws zzaxe {
        return zzb(r3, this.zza.zzc().zzf(r4, r3.getQueryParameter("ai"), r5, r6));
    L5:
        throw new zzaxe("Provided Uri is not in a valid state");
    }
}
