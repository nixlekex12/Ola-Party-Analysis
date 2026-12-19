package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d0 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final YYImageView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYTextView E;

    @Bindable
    protected ChatSessionViewModel F;

    @Bindable
    protected Integer G;

    @Bindable
    protected String H;

    @Bindable
    protected String I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Bindable
    protected Boolean f970J;

    @Bindable
    protected Boolean K;

    protected d0(Object r1, View r2, int r3, YYView r4, YYImageView r5, YYTextView r6, YYTextView r7, YYTextView r8) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
    }

    public abstract void M(@Nullable Integer r1);

    public abstract void N(@Nullable Boolean r1);

    public abstract void O(@Nullable String r1);

    public abstract void P(@Nullable String r1);

    public abstract void Q(@Nullable ChatSessionViewModel r1);
}
