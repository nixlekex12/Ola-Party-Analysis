package com.yy.appbase.inputfilter;

import android.text.InputFilter;
import android.text.Spanned;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class a implements InputFilter {
    public a() {
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence r1, int r2, int r3, Spanned r4, int r5, int r6) {
        if (r3 <= r2) goto L11;
        int r7 = b.a(r4);
        if (r7 < 500) goto L8;
        m.o();
        return "";
    L8:
        if ((r7 + b.a(r1)) <= 500) goto L13;
        m.o();
        return b.b(r4, r1);
    L13:
        return null;
    L11:
        return null;
    }
}
