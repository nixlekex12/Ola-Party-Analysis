package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a1 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final GameDownloadingView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYLinearLayout E;

    @NonNull
    public final YYTextView F;

    @NonNull
    public final YYView G;

    @NonNull
    public final YYLinearLayout H;

    @NonNull
    public final YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final MutipleAvatarView f969J;

    @NonNull
    public final YYImageView K;

    @NonNull
    public final RecycleImageView L;

    @NonNull
    public final YYTextView M;

    @NonNull
    public final YYTextView N;

    @NonNull
    public final YYTextView O;

    @NonNull
    public final YYTextView P;

    @Bindable
    protected ChatSession Q;

    protected a1(Object r3, View r4, int r5, YYView r6, GameDownloadingView r7, YYTextView r8, YYTextView r9, YYLinearLayout r10, YYTextView r11, YYView r12, YYLinearLayout r13, YYTextView r14, MutipleAvatarView r15, YYImageView r16, RecycleImageView r17, YYTextView r18, YYTextView r19, YYTextView r20, YYTextView r21) {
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
        this.f969J = r15;
        this.K = r16;
        this.L = r17;
        this.M = r18;
        this.N = r19;
        this.O = r20;
        this.P = r21;
    }
}
