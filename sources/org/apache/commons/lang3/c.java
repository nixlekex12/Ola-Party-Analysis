package org.apache.commons.lang3;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static final Pattern a = null;

    static {
        a = Pattern.compile("(?: |\\u00A0|\\s|[\\s&&[^ ]])\\s*");
    }

    public static boolean a(CharSequence r6, CharSequence r7) {
        if (r6 != r7) goto L5;
        return true;
    L5:
        if (r6 == null) goto L16;
        if (r7 != null) goto L9;
        return false;
    L9:
        if ((r6 instanceof String) == false) goto L15;
        if ((r7 instanceof String) == false) goto L15;
        return r6.equals(r7);
    L15:
        return b.a(r6, false, 0, r7, 0, Math.max(r6.length(), r7.length()));
    L16:
        return false;
    }

    public static boolean b(CharSequence r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }
}
