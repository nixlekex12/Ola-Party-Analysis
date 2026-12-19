package com.yy.appbase.inputfilter;

import com.yy.base.utils.r;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static int a(CharSequence r3) {
        if (r.e(r3) == false) goto L6;
        return 0;
    L6:
        int r0 = r3.length();
        Matcher r4 = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[🠀-\u1fbff]|[℀-㋿]|[0-\u007f][⃐-\u20ff]|[\u0080-ÿ]").matcher(r3);
    L8:
        if (r4.find() == false) goto L12;
        int r1 = r.s(r4.group());
        if (r1 <= 1) goto L8;
        r0 = r0 - (r1 - 1);
        goto L8
    L12:
        return r0;
    }

    public static CharSequence b(CharSequence r2, CharSequence r3) {
        int r4 = a(r2);
        if (r4 < 500) goto L7;
        return "";
    L7:
        if ((a(r3) + r4) > 500) goto L10;
        return r3;
    L10:
        return r3.subSequence(0, 500 - r4);
    }
}
