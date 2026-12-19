package com.google.android.gms.internal.location;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbs {
    public static String zza(@CheckForNull String r11, @CheckForNull Object... r12) {
        int r0 = 0;
        int r1 = 0;
    L3:
        int r2 = r12.length;
        if (r1 >= r2) goto L17;
        Object r3 = r12[r1];
        if (r3 != null) goto L33;
        String r4 = "null";
    L16:
        r12[r1] = r4;
        r1 = r1 + 1;
        goto L3
    L33:
        r4 = r3.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r5 = r3.getClass().getName();
        String r6 = Integer.toHexString(System.identityHashCode(r3));
        int r7 = r5.length();
        int r8 = r7 + 1;
        StringBuilder r9 = new StringBuilder(r8 + String.valueOf(r6).length());
        r9.append(r5);
        r9.append('@');
        r9.append(r6);
        String r10 = r9.toString();
        Logger r13 = Logger.getLogger("com.google.common.base.Strings");
        Level r14 = Level.WARNING;
        if (r10.length() == 0) goto L14;
        String r15 = "Exception during lenientFormat for ".concat(r10);
    L15:
        r13.logp(r14, "com.google.common.base.Strings", "lenientToString", r15, e);
        String r16 = e.getClass().getName();
        int r17 = r16.length();
        StringBuilder r18 = new StringBuilder((r10.length() + 9) + r17);
        r18.append("<");
        r18.append(r10);
        r18.append(" threw ");
        r18.append(r16);
        r18.append(">");
        r4 = r18.toString();
        goto L16
    L14:
        r15 = new String("Exception during lenientFormat for ");
        goto L15
    L17:
        StringBuilder r19 = new StringBuilder(r11.length() + (r2 * 16));
        int r20 = 0;
    L18:
        int r21 = r12.length;
        if (r0 >= r21) goto L24;
        int r22 = r11.indexOf("%s", r20);
        if (r22 == (-1)) goto L24;
        r19.append(r11, r20, r22);
        int r23 = r0 + 1;
        r19.append(r12[r0]);
        r20 = r22 + 2;
        r0 = r23;
    L24:
        r19.append(r11, r20, r11.length());
        if (r0 >= r21) goto L32;
        r19.append(" [");
        int r110 = r0 + 1;
        r19.append(r12[r0]);
    L28:
        if (r110 >= r12.length) goto L30;
        r19.append(", ");
        int r24 = r110 + 1;
        r19.append(r12[r110]);
        r110 = r24;
        goto L28
    L30:
        r19.append(']');
    L32:
        return r19.toString();
    }
}
