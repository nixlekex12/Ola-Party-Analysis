package com.bytedance.adsdk.ugeno.component.text;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class RichTextView extends TextView {
    public RichTextView(Context r1) {
        super(r1);
    }

    public void setRichText(String r3) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        Spanned r4 = a.a(r3, 0);
    L6:
        setText(r4);
        return;
    L5:
        r4 = Html.fromHtml(r3);
        goto L6
    }
}
