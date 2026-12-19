package com.yy.weight.span;

import android.text.style.ClickableSpan;
import android.view.View;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class g extends ClickableSpan {
    private static WeakReference<a> b;
    private String a;

    public interface a {
        void a(String r1, View r2);
    }

    public g(String r1) {
        this.a = r1;
    }

    public static void a(a r1) {
        b = new WeakReference(r1);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View r3) {
        if (b != null) goto L5;
        return;
    L5:
        if (p1.E(this.a) == true) goto L11;
        a r0 = b.get();
        if (r0 == null) goto L12;
        r0.a(this.a, r3);
        return;
    L12:
        return;
    }
}
