package com.yy.appbase.animation;

import android.animation.PropertyValuesHolder;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.appbase.animation.a {
    private float q;
    private int r;
    private boolean s;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ c c;

        a(c r1, View r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.w(this.c, this.a, this.b);
        }
    }

    public c(RecyclerView.Adapter r1) {
        super(r1);
        this.s = true;
    }

    static /* synthetic */ void w(c r0, View r1, int r2) {
        r0.z(r1, r2);
    }

    private void z(View r3, int r4) {
        r3.setPivotX(r3.getMeasuredWidth() / 2);
        if (r4 != 2) goto L5;
        int r5 = this.r;
    L6:
        r3.setPivotY(r5);
        return;
    L5:
        r5 = -this.r;
        goto L6
    }

    public void A(float r1) {
        this.q = r1;
    }

    @Override // com.yy.appbase.animation.a
    @Nullable
    protected PropertyValuesHolder[] r(View r6, int r7) {
        if (com.yy.appbase.ui.utils.a.b() == true) goto L5;
        return null;
    L5:
        if (this.s == true) goto L8;
        return null;
    L8:
        if (r6.getMeasuredWidth() > 0) goto L10;
        r6.post(new a(this, r6, r7));
    L12:
        return new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{this.q, 1.0f}), PropertyValuesHolder.ofFloat("scaleY", new float[]{this.q, 1.0f})};
    L10:
        z(r6, r7);
        goto L12
    }

    public void x(boolean r1) {
        this.s = r1;
    }

    public void y(int r1) {
        this.r = r1;
    }
}
