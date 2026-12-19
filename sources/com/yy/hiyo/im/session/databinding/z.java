package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z extends ViewDataBinding {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYView C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final FollowView E;

    @NonNull
    public final CircleImageView F;

    @NonNull
    public final YYImageView G;

    @NonNull
    public final YYImageView H;

    @NonNull
    public final YYConstraintLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYTextView f982J;

    @NonNull
    public final YYSvgaImageView K;

    @NonNull
    public final YYImageView L;

    @NonNull
    public final FriendSymbolView M;

    @NonNull
    public final HagoOfficialLabel N;

    @NonNull
    public final YYTextView O;

    @NonNull
    public final YYTextView P;

    @Bindable
    protected com.yy.hiyo.im.session.model.j0 Q;

    protected z(Object r3, View r4, int r5, YYTextView r6, YYTextView r7, YYView r8, YYTextView r9, FollowView r10, CircleImageView r11, YYImageView r12, YYImageView r13, YYConstraintLayout r14, YYTextView r15, YYSvgaImageView r16, YYImageView r17, FriendSymbolView r18, HagoOfficialLabel r19, YYTextView r20, YYTextView r21) {
        super(r3, r4, r5);
        this.A = r6;
        this.B = r7;
        this.C = r8;
        this.D = r9;
        this.E = r10;
        this.F = r11;
        this.G = r12;
        this.H = r13;
        this.I = r14;
        this.f982J = r15;
        this.K = r16;
        this.L = r17;
        this.M = r18;
        this.N = r19;
        this.O = r20;
        this.P = r21;
    }
}
