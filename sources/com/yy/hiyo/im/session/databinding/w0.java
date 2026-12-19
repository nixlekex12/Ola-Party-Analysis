package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class w0 extends ViewDataBinding {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final GameDownloadingView C;

    @NonNull
    public final HagoOfficialLabel D;

    @NonNull
    public final MutipleAvatarView E;

    @NonNull
    public final YYTextView F;

    @NonNull
    public final YYImageView G;

    @NonNull
    public final RecycleImageView H;

    @NonNull
    public final YYConstraintLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final FriendSymbolView f981J;

    @NonNull
    public final YYTextView K;

    @NonNull
    public final YYTextView L;

    @NonNull
    public final YYTextView M;

    @NonNull
    public final YYTextView N;

    @NonNull
    public final YYTextView O;

    @NonNull
    public final YYTextView P;

    @NonNull
    public final YYTextView Q;

    @Bindable
    protected ChatSession R;

    protected w0(Object r3, View r4, int r5, YYTextView r6, YYTextView r7, GameDownloadingView r8, HagoOfficialLabel r9, MutipleAvatarView r10, YYTextView r11, YYImageView r12, RecycleImageView r13, YYConstraintLayout r14, FriendSymbolView r15, YYTextView r16, YYTextView r17, YYTextView r18, YYTextView r19, YYTextView r20, YYTextView r21, YYTextView r22) {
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
        this.f981J = r15;
        this.K = r16;
        this.L = r17;
        this.M = r18;
        this.N = r19;
        this.O = r20;
        this.P = r21;
        this.Q = r22;
    }
}
