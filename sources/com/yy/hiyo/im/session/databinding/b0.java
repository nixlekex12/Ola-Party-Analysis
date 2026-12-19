package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 extends ViewDataBinding {

    @NonNull
    public final YYImageView A;

    @NonNull
    public final YYImageView B;

    @NonNull
    public final YYRelativeLayout C;

    @NonNull
    public final YYTextView D;

    @Bindable
    protected com.yy.hiyo.im.session.ui.adapter.d E;

    protected b0(Object r1, View r2, int r3, YYImageView r4, YYImageView r5, YYRelativeLayout r6, YYTextView r7) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
    }
}
