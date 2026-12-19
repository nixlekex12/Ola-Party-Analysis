package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.applovin.impl.ca;

/* JADX INFO: loaded from: classes.dex */
public class k extends View {
    private final ca a;
    private boolean b;

    interface a {
        void a();

        void onFailure();
    }

    public k(ca r1, Context r2) {
        super(r2);
        this.a = r1;
        setClickable(false);
        setFocusable(false);
    }

    public void a(a r2) {
        if (this.b == false) goto L7;
        if (r2 == null) goto L16;
        r2.a();
        return;
    L16:
        return;
    L7:
        Drawable r0 = this.a.a();
        if (r0 != null) goto L12;
        if (r2 == null) goto L17;
        r2.onFailure();
        return;
    L17:
        return;
    L12:
        setBackground(r0);
        this.b = true;
        if (r2 == null) goto L18;
        r2.a();
        return;
    }

    public boolean a() {
        return this.b;
    }

    public void b() {
        a(null);
    }

    public String getIdentifier() {
        return this.a.b();
    }
}
