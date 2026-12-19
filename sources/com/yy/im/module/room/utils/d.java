package com.yy.im.module.room.utils;

import android.text.TextUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    public static int a(String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L5;
        return 0;
    L5:
        int r0 = r9.length();
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r2 >= r0) goto L25;
        if (p1.D(r9.charAt(r2)) == false) goto L12;
        r3 = r3 + 1;
    L21:
        if (r4 <= 0) goto L24;
        if (r3 > 0) goto L25;
    L24:
        r2 = r2 + 1;
        goto L7
    L12:
        if (r9.charAt(r2) != '/') goto L20;
        int r6 = r9.indexOf(47, r2 + 1);
        if (r6 == (-1)) goto L20;
        if ((r6 - r2) > 20) goto L20;
        if (com.yy.hiyo.emotion.base.emoji.d.a.a(r9.substring(r2, r6 + 1)) == false) goto L20;
        r3 = r3 + 1;
        r2 = r6;
    L20:
        r4 = r4 + 1;
    L25:
        if (r4 <= 0) goto L29;
        if (r3 <= 0) goto L29;
        return 3;
    L29:
        if (r4 <= 0) goto L33;
        if (r3 != 0) goto L33;
        return 2;
    L33:
        if (r4 != 0) goto L36;
        if (r3 <= 0) goto L36;
        return 1;
    L36:
        return 0;
    }
}
