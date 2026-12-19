package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.g;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends RelativeLayout implements g {
    protected View a;
    protected SpinnerStyle b;

    protected b(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    protected b(@NonNull View r4) {
        super(r4.getContext(), null, 0);
        this.a = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(@NonNull h r3, int r4, int r5) {
        View r0 = this.a;
        if ((r0 instanceof g) == false) goto L5;
        ((g) r0).b(r3, r4, r5);
        return;
    L5:
        if (r0 == 0) goto L11;
        ViewGroup.LayoutParams r6 = r0.getLayoutParams();
        if ((r6 instanceof SmartRefreshLayout.LayoutParams) == false) goto L12;
        r3.c(this, ((SmartRefreshLayout.LayoutParams) r6).a);
        return;
    L12:
        return;
    }

    public void c(float r3, int r4, int r5) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).c(r3, r4, r5);
        return;
    }

    public boolean e() {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == true) goto L5;
    L7:
        return false;
    L5:
        if (((g) r0).e() == false) goto L7;
        return true;
    }

    public void g(@NonNull i r3, int r4, int r5) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).g(r3, r4, r5);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.scwang.smartrefresh.layout.api.g
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        SpinnerStyle r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        View r1 = this.a;
        if ((r1 instanceof g) == true) goto L8;
        if (r1 == 0) goto L22;
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof SmartRefreshLayout.LayoutParams) == false) goto L15;
        SpinnerStyle r3 = ((SmartRefreshLayout.LayoutParams) r2).b;
        this.b = r3;
        if (r3 == null) goto L15;
        return r3;
    L15:
        if (r2 == null) goto L22;
        int r4 = r2.height;
        if (r4 != 0) goto L19;
    L20:
        SpinnerStyle r5 = SpinnerStyle.Scale;
        this.b = r5;
        return r5;
    L19:
        if (r4 == (-1)) goto L20;
    L22:
        SpinnerStyle r6 = SpinnerStyle.Translate;
        this.b = r6;
        return r6;
    L8:
        return ((g) r1).getSpinnerStyle();
    }

    @NonNull
    public View getView() {
        View r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this;
    }

    public int h(@NonNull i r3, boolean r4) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == true) goto L5;
        return 0;
    L5:
        return ((g) r0).h(r3, r4);
    }

    public void i(@NonNull i r3, @NonNull RefreshState r4, @NonNull RefreshState r5) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).i(r3, r4, r5);
        return;
    }

    public void j(@NonNull i r3, int r4, int r5) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).j(r3, r4, r5);
        return;
    }

    public void k(boolean r9, float r10, int r11, int r12, int r13) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).k(r9, r10, r11, r12, r13);
        return;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... r3) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof g) == false) goto L6;
        ((g) r0).setPrimaryColors(r3);
        return;
    }
}
