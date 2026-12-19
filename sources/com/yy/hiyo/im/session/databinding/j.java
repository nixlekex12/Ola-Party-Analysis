package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j extends ViewDataBinding {

    @NonNull
    public final YYFrameLayout A;

    @NonNull
    public final RoundImageView B;

    @NonNull
    public final YYLinearLayout C;

    @NonNull
    public final YYConstraintLayout D;

    @NonNull
    public final YYTextView E;

    @NonNull
    public final YYTextView F;

    @NonNull
    public final YYTextView G;

    @NonNull
    public final YYTextView H;

    @NonNull
    public final YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYTextView f976J;

    @NonNull
    public final YYTextView K;

    @NonNull
    public final YYTextView L;

    @Bindable
    protected ChannelEntranceSession M;

    protected j(Object r1, View r2, int r3, YYFrameLayout r4, RoundImageView r5, YYLinearLayout r6, YYConstraintLayout r7, YYTextView r8, YYTextView r9, YYTextView r10, YYTextView r11, YYTextView r12, YYTextView r13, YYTextView r14, YYTextView r15) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
        this.F = r9;
        this.G = r10;
        this.H = r11;
        this.I = r12;
        this.f976J = r13;
        this.K = r14;
        this.L = r15;
    }
}
