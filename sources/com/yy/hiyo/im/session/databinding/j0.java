package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j0 extends ViewDataBinding {

    @NonNull
    public final YYLinearLayout A;

    @NonNull
    public final YYFrameLayout B;

    @NonNull
    public final YYView C;

    @Bindable
    protected boolean D;

    protected j0(Object r1, View r2, int r3, YYLinearLayout r4, YYFrameLayout r5, YYView r6) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
    }

    public abstract void M(boolean r1);
}
