package androidx.room.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class f {
    public static final String[] a = null;

    static {
        a = new String[0];
    }

    public static void a(StringBuilder r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L8;
        r2.append("?");
        if (r0 >= (r3 - 1)) goto L7;
        r2.append(",");
    L7:
        r0 = r0 + 1;
        goto L3
    }

    public static StringBuilder b() {
        return new StringBuilder();
    }
}
