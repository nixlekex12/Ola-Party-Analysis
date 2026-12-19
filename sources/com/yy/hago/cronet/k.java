package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class k {
    private static final Pattern e = null;
    private static final Pattern f = null;
    private final String a;
    private final String b;
    private final String c;

    @Nullable
    private final String d;

    static {
        e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private k(String r1, String r2, String r3, @Nullable String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static k a(String r11) {
        Matcher r0 = e.matcher(r11);
        if (r0.lookingAt() == false) goto L37;
        String r3 = r0.group(1);
        Locale r4 = Locale.US;
        String r5 = r3.toLowerCase(r4);
        String r6 = r0.group(2).toLowerCase(r4);
        String r7 = null;
        Matcher r8 = f.matcher(r11);
        int r1 = r0.end();
    L6:
        if (r1 >= r11.length()) goto L35;
        r8.region(r1, r11.length());
        if (r8.lookingAt() == false) goto L33;
        String r2 = r8.group(1);
        if (r2 == null) goto L31;
        if (r2.equalsIgnoreCase("charset") == false) goto L31;
        String r9 = r8.group(2);
        if (r9 != null) goto L17;
        r9 = r8.group(3);
    L24:
        if (r7 != null) goto L26;
    L30:
        r7 = r9;
        goto L31
    L26:
        if (r9.equalsIgnoreCase(r7) == true) goto L30;
        throw new IllegalArgumentException("Multiple charsets defined: \"" + r7 + "\" and: \"" + r9 + "\" for: \"" + r11 + '\"');
    L17:
        if (r9.startsWith("'") == false) goto L24;
        if (r9.endsWith("'") == false) goto L24;
        if (r9.length() <= 2) goto L24;
        r9 = r9.substring(1, r9.length() - 1);
    L31:
        r1 = r8.end();
        goto L6
    L33:
        throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + r11.substring(r1) + "\" for: \"" + r11 + '\"');
    L35:
        return new k(r11, r5, r6, r7);
    L37:
        throw new IllegalArgumentException("No subtype found for: \"" + r11 + '\"');
    }

    @Nullable
    public static k b(String r0) {
        return a(r0);
    L4:
        return null;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof k) == true) goto L5;
    L7:
        return false;
    L5:
        if (((k) r2).a.equals(this.a) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
