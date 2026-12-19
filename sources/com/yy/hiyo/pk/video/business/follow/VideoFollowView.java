package com.yy.hiyo.pk.video.business.follow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class VideoFollowView extends YYRelativeLayout implements d {

    @Nullable
    private b a;

    @Nullable
    private c b;
    private boolean c;
    private boolean d;

    @NotNull
    private final com.yy.hiyo.pk.databinding.h f;

    public VideoFollowView(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.h r7 = com.yy.hiyo.pk.databinding.h.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…PkFollowBinding::inflate)");
        this.f = r7;
        W();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.pk.databinding.h.c(r8, this, true);
        goto L7
    }

    public VideoFollowView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.h r7 = com.yy.hiyo.pk.databinding.h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…PkFollowBinding::inflate)");
        this.f = r7;
        W();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.pk.databinding.h.c(r8, this, true);
        goto L7
    }

    public VideoFollowView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.h r8 = com.yy.hiyo.pk.databinding.h.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…PkFollowBinding::inflate)");
        this.f = r8;
        W();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.pk.databinding.h.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(VideoFollowView r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void T(VideoFollowView r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void U(VideoFollowView r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void V(VideoFollowView r0, View r1) {
        Y(r0, r1);
    }

    private final void W() {
        this.f.c.b().setVisibility(8);
        this.f.c.b.setOnClickListener(new e(this));
        this.f.c.f.setOnClickListener(new f(this));
        this.f.b.b.setOnClickListener(new g(this));
        this.f.b.f.setOnClickListener(new h(this));
    }

    private static final void X(VideoFollowView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onOwnerAvatarClick();
        return;
    }

    private static final void Y(VideoFollowView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onOwnerFollowClick();
        return;
    }

    private static final void Z(VideoFollowView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onOpponentAvatarClick();
        return;
    }

    private static final void b0(VideoFollowView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onOpponentFollowClick();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void D9(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.f.c.h.setText(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    @NotNull
    public int[] M5(boolean r4) {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this.f.c.d, r4, r0);
        return r0;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void Nb(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.f.b.h.setText(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public boolean R6() {
        return this.c;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public boolean W2() {
        return this.d;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void X5(@NotNull RelationInfo r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "status");
        if (r3.isFollow() == true) goto L6;
        if (r4 == true) goto L6;
        this.c = false;
        this.f.c.g.setVisibility(getVisibility());
        this.f.c.h.setVisibility(8);
        this.f.c.g.setTextColor(x0.b(R.color.white));
        YYView r5 = this.f.c.c;
        int r6 = R.drawable.shape_bg_ffb717_13dp;
    L7:
        r5.setBackgroundResource(r6);
        return;
    L6:
        this.c = true;
        this.f.c.g.setVisibility(8);
        this.f.c.h.setVisibility(0);
        this.f.c.h.setTextColor(x0.b(R.color.black));
        r5 = this.f.c.c;
        r6 = R.drawable.bg_white_80_round_13;
        goto L7
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void s4(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        com.yy.base.imageloader.g.R(this.f.c.d, r4 + x1.t(75, true), com.yy.appbase.ui.utils.b.a(r5));
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void setOwnerOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        if (r2 == null) goto L5;
        this.f.c.d.addOnLayoutChangeListener(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((b) r1);
    }

    public void setPresenter(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void setViewCallback(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void z1(@NotNull RelationInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        if (r3.isFollow() == true) goto L5;
        this.d = false;
        this.f.b.g.setVisibility(0);
        this.f.b.h.setVisibility(8);
        this.f.b.g.setTextColor(x0.b(R.color.white));
        YYView r4 = this.f.b.c;
        int r0 = R.drawable.shape_bg_ffb717_13dp;
    L6:
        r4.setBackgroundResource(r0);
        return;
    L5:
        this.d = true;
        this.f.b.g.setVisibility(8);
        this.f.b.h.setVisibility(0);
        this.f.b.h.setTextColor(x0.b(R.color.black));
        r4 = this.f.b.c;
        r0 = R.drawable.bg_white_80_round_13;
        goto L6
    }

    @Override // com.yy.hiyo.pk.video.business.follow.d
    public void z9(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        com.yy.base.imageloader.g.R(this.f.b.d, r4 + x1.t(75, true), com.yy.appbase.ui.utils.b.a(r5));
    }
}
