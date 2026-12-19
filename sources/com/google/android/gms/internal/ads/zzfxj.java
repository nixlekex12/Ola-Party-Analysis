package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfxj {
    private static final zzfwv zza = null;

    static {
        zza = new zzfwv("PhoneskyVerificationUtils");
    }

    public static boolean zza(Context r8) {
        if (r8.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled == true) goto L36;
        zza.zzd("Play Store package is disabled.", new Object[0]);
    L33:
        return false;
    L36:
        Signature[] r9 = r8.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L31
        if (r9 == null) goto L30;
        int r0 = r9.length;
        if (r0 == 0) goto L30;
        ArrayList r1 = new ArrayList();
        int r3 = 0;
    L13:
        if (r3 >= r0) goto L24;
        String r5 = zzfxi.zza(r9[r3].toByteArray());
        r1.add(r5);
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r5) == true) goto L23;
        if (Build.TAGS.contains("dev-keys") == true) goto L21;
        if (Build.TAGS.contains("test-keys") == true) goto L21;
    L22:
        r3 = r3 + 1;
    L21:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r5) == false) goto L22;
    L23:
        return true;
    L24:
        zzfwv r10 = zza;
        Object[] r2 = new Object[1];
        StringBuilder r4 = new StringBuilder();
        Iterator r6 = r1.iterator();
        if (r6.hasNext() == false) goto L29;
    L26:
        r4.append((CharSequence) r6.next());
        if (r6.hasNext() == false) goto L29;
        r4.append(", ");
    L29:
        r2[0] = r4.toString();
        r10.zzd(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", r2), new Object[0]);
    L30:
        zza.zzd("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
    L31:
        zza.zzd("Play Store package is not found.", new Object[0]);
    L32:
        zza.zzd("Play Store package is not found.", new Object[0]);
        goto L33
    }
}
