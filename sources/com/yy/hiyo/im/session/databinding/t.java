package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t extends ViewDataBinding {

    @NonNull
    public final YYTextView A;

    @Bindable
    protected com.yy.hiyo.im.session.model.l B;

    protected t(Object r1, View r2, int r3, YYTextView r4) {
        super(r1, r2, r3);
        this.A = r4;
    }
}
