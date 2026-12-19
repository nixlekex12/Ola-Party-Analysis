package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f extends ViewDataBinding {

    @NonNull
    public final YYImageView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @Bindable
    protected ChatSessionViewModel E;

    @Bindable
    protected Integer F;

    @Bindable
    protected String G;

    @Bindable
    protected String H;

    protected f(Object r1, View r2, int r3, YYImageView r4, YYTextView r5, YYTextView r6, YYTextView r7) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
    }

    public abstract void M(@Nullable Integer r1);

    public abstract void N(@Nullable String r1);

    public abstract void O(@Nullable String r1);

    public abstract void P(@Nullable ChatSessionViewModel r1);
}
