package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class r {
    @CheckForNull
    public static String a(@CheckForNull String r0) {
        return n.b(r0);
    }

    public static boolean b(@CheckForNull String r0) {
        return n.f(r0);
    }

    public static String c(@CheckForNull String r6, @CheckForNull Object... r7) {
        String r8 = String.valueOf(r6);
        int r0 = 0;
        if (r7 != null) goto L5;
        r7 = new Object[]{"(Object[])null"};
    L9:
        StringBuilder r1 = new StringBuilder(r8.length() + (r7.length * 16));
        int r2 = 0;
    L11:
        if (r0 >= r7.length) goto L16;
        int r3 = r8.indexOf("%s", r2);
        if (r3 == (-1)) goto L16;
        r1.append(r8, r2, r3);
        r1.append(r7[r0]);
        r2 = r3 + 2;
        r0 = r0 + 1;
    L16:
        r1.append(r8, r2, r8.length());
        if (r0 >= r7.length) goto L24;
        r1.append(" [");
        int r9 = r0 + 1;
        r1.append(r7[r0]);
    L20:
        if (r9 >= r7.length) goto L22;
        r1.append(", ");
        r1.append(r7[r9]);
        r9 = r9 + 1;
        goto L20
    L22:
        r1.append(']');
    L24:
        return r1.toString();
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r7.length) goto L9;
        r7[r4] = d(r7[r4]);
        r4 = r4 + 1;
        goto L7
    }

    private static String d(@CheckForNull Object r6) {
        if (r6 != null) goto L14;
        return "null";
    L14:
        return r6.toString();
    L7:
        e = move-exception;
        String r1 = r6.getClass().getName();
        String r7 = Integer.toHexString(System.identityHashCode(r6));
        StringBuilder r3 = new StringBuilder((r1.length() + 1) + String.valueOf(r7).length());
        r3.append(r1);
        r3.append('@');
        r3.append(r7);
        String r8 = r3.toString();
        Logger r2 = Logger.getLogger("com.google.common.base.Strings");
        Level r4 = Level.WARNING;
        String r5 = String.valueOf(r8);
        if (r5.length() == 0) goto L11;
        String r9 = "Exception during lenientFormat for ".concat(r5);
    L12:
        r2.log(r4, r9, e);
        String r0 = e.getClass().getName();
        StringBuilder r10 = new StringBuilder((String.valueOf(r8).length() + 9) + r0.length());
        r10.append("<");
        r10.append(r8);
        r10.append(" threw ");
        r10.append(r0);
        r10.append(">");
        return r10.toString();
    L11:
        r9 = new String("Exception during lenientFormat for ");
        goto L12
    }
}
