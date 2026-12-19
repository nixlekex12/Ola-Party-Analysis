package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends ViewDataBinding {

    @NonNull
    public final YYImageView A;

    @NonNull
    public final YYImageView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @Bindable
    protected ChatSessionViewModel E;

    protected d(Object r1, View r2, int r3, YYImageView r4, YYImageView r5, YYTextView r6, YYTextView r7) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
    }
}
