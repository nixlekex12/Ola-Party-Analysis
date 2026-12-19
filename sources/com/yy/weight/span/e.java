package com.yy.weight.span;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static void a(TextView r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.getContext() == null) goto L16;
        CharSequence r0 = r9.getText();
        if ((r0 instanceof Spannable) == false) goto L15;
        int r1 = r0.length();
        Spannable r2 = (Spannable) r9.getText();
        int r4 = 0;
        URLSpan[] r3 = (URLSpan[]) r2.getSpans(0, r1, URLSpan.class);
        SpannableStringBuilder r5 = new SpannableStringBuilder(r0);
        r5.clearSpans();
        int r6 = r3.length;
    L9:
        if (r4 >= r6) goto L11;
        URLSpan r7 = r3[r4];
        r5.setSpan(new g(r7.getURL()), r2.getSpanStart(r7), r2.getSpanEnd(r7), 34);
        r4 = r4 + 1;
        goto L9
    L11:
        r9.setText(r5);
        return;
    L15:
        return;
    }
}
