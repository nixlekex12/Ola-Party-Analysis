package androidx.core.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b {
    public static void a(Object r2, StringBuilder r3) {
        if (r2 != null) goto L5;
        String r4 = "null";
    L4:
        r3.append(r4);
        return;
    L5:
        String r0 = r2.getClass().getSimpleName();
        if (r0.length() > 0) goto L10;
        r0 = r2.getClass().getName();
        int r1 = r0.lastIndexOf(46);
        if (r1 <= 0) goto L10;
        r0 = r0.substring(r1 + 1);
    L10:
        r3.append(r0);
        r3.append('{');
        r4 = Integer.toHexString(System.identityHashCode(r2));
        goto L4
    }
}
