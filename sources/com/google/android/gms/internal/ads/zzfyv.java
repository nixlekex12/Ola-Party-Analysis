package com.google.android.gms.internal.ads;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfyv {
    @CheckForNull
    public static String zza(@CheckForNull String r1) {
        if (zzfyf.zza(r1) == false) goto L6;
        return null;
    L6:
        return r1;
    }

    public static String zzb(@CheckForNull String r11, @CheckForNull Object... r12) {
        int r0 = 0;
        int r1 = 0;
    L3:
        int r2 = r12.length;
        if (r1 >= r2) goto L13;
        Object r3 = r12[r1];
        if (r3 != null) goto L29;
        String r4 = "null";
    L12:
        r12[r1] = r4;
        r1 = r1 + 1;
        goto L3
    L29:
        r4 = r3.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r5 = r3.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(r3));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r5), e);
        r4 = "<" + r5 + " threw " + e.getClass().getName() + ">";
        goto L12
    L13:
        StringBuilder r6 = new StringBuilder(r11.length() + (r2 * 16));
        int r7 = 0;
    L14:
        int r8 = r12.length;
        if (r0 >= r8) goto L20;
        int r9 = r11.indexOf("%s", r7);
        if (r9 == (-1)) goto L20;
        r6.append(r11, r7, r9);
        r6.append(r12[r0]);
        r7 = r9 + 2;
        r0 = r0 + 1;
    L20:
        r6.append(r11, r7, r11.length());
        if (r0 >= r8) goto L28;
        r6.append(" [");
        int r13 = r0 + 1;
        r6.append(r12[r0]);
    L24:
        if (r13 >= r12.length) goto L26;
        r6.append(", ");
        r6.append(r12[r13]);
        r13 = r13 + 1;
        goto L24
    L26:
        r6.append(']');
    L28:
        return r6.toString();
    }

    public static String zzc(@CheckForNull String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    public static boolean zzd(@CheckForNull String r0) {
        return zzfyf.zza(r0);
    }
}
