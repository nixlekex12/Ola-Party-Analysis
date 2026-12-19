package com.yy.im.module.room.data;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.util.f;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.inner.d;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    public static final d f = null;
    private static final int g = 0;
    private static final String h = null;
    private static final String i = null;
    private static final String j = null;

    static {
        a = com.yy.im.b.h;
        b = com.yy.im.b.g;
        c = com.yy.im.b.i;
        d = com.yy.im.b.c;
        e = com.yy.im.b.b;
        f = com.yy.im.b.d;
        g = w0.d(30.0f);
        h = "/" + x0.k(R.string.short_title_cry) + "/";
        i = "/" + x0.k(R.string.short_title_smile) + "/";
        j = "/" + x0.k(R.string.short_title_love) + "/";
    }

    public static String a(a r2) {
        if (r2.a() != 100) goto L7;
        return j;
    L7:
        if (r2.a() != 101) goto L11;
        return h;
    L11:
        if (r2.a() == 102) goto L13;
        return "";
    L13:
        return i;
    }

    public static d b(a r2) {
        if (r2.a() != 100) goto L7;
        return d;
    L7:
        if (r2.a() != 101) goto L11;
        return e;
    L11:
        if (r2.a() == 102) goto L13;
        return null;
    L13:
        return f;
    }

    public static a c(d r1) {
        if (a != r1) goto L7;
        return new a(100);
    L7:
        if (b != r1) goto L11;
        return new a(101);
    L11:
        if (c == r1) goto L13;
        return null;
    L13:
        return new a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
    }

    public static d[] d() {
        return new d[]{a, c, b};
    }

    public static SpannableString e(int r4) {
        SpannableString r0 = new SpannableString(" ");
        Drawable r5 = x0.e(f.a.get(r4).intValue());
        if (r5 == null) goto L5;
        int r1 = g;
        r5.setBounds(0, 0, r1, r1);
        r0.setSpan(new ImageSpan(r5), 0, 1, 17);
    L5:
        return r0;
    }

    public static SpannableString f(int r4) {
        SpannableString r0 = new SpannableString(" ");
        if (r4 != 100) goto L7;
        int r5 = R.drawable.im_interactive_emoji_image_span_heart;
    L5:
        Drawable r6 = x0.e(r5);
    L13:
        if (r6 == null) goto L15;
        int r1 = g;
        r6.setBounds(0, 0, r1, r1);
        r0.setSpan(new ImageSpan(r6), 0, 1, 17);
    L15:
        return r0;
    L7:
        if (r4 != 101) goto L10;
        r5 = R.drawable.im_interactive_emoji_image_span_cry;
        goto L5
    L10:
        if (r4 != 102) goto L12;
        r5 = R.drawable.im_interactive_emoji_image_span_smile;
        goto L5
    L12:
        r6 = null;
        goto L13
    }
}
