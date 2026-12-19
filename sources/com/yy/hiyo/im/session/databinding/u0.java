package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u0 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final GameDownloadingView B;

    @NonNull
    public final MutipleAvatarView C;

    @NonNull
    public final RecycleImageView D;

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
    public final YYTextView f980J;

    @Bindable
    protected ObservableBoolean K;

    @Bindable
    protected ChatSession L;

    protected u0(Object r1, View r2, int r3, YYView r4, GameDownloadingView r5, MutipleAvatarView r6, RecycleImageView r7, YYTextView r8, YYTextView r9, YYTextView r10, YYTextView r11, YYTextView r12, YYTextView r13) {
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
        this.f980J = r13;
    }
}
