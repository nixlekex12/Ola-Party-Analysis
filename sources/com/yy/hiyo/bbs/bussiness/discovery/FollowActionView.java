package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowActionView extends YYLinearLayout {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private Function0<Unit> c;

    @Nullable
    private Function0<Unit> d;

    public FollowActionView(@NotNull Context r13) {
        Intrinsics.checkNotNullParameter(r13, "context");
        super(r13);
        LazyThreadSafetyMode r14 = LazyThreadSafetyMode.NONE;
        this.a = kotlin.k.a(r14, new FollowActionView$followView$2(this));
        this.b = kotlin.k.a(r14, new FollowActionView$moreView$2(this));
        r();
        com.yy.weight.extensions.k.k(getFollowView(), 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(getMoreView(), 0, new AnonymousClass2(this), 1, null);
    }

    private final YYTextView getFollowView() {
        return (YYTextView) this.a.getValue();
    }

    private final RecycleImageView getMoreView() {
        return (RecycleImageView) this.b.getValue();
    }

    private final void r() {
        View.inflate(getContext(), R.layout.view_bbs_follow_action, this);
    }

    @Nullable
    public final Function0<Unit> getOnFollowClick() {
        return this.c;
    }

    @Nullable
    public final Function0<Unit> getOnMoreClick() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s(boolean r3) {
        if (r3 == false) goto L5;
        YYTextView r4 = getFollowView();
        Intrinsics.checkNotNullExpressionValue(r4, "followView");
        com.yy.weight.extensions.k.E(r4);
        RecycleImageView r5 = getMoreView();
        Intrinsics.checkNotNullExpressionValue(r5, "moreView");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYTextView r6 = getFollowView();
        Intrinsics.checkNotNullExpressionValue(r6, "followView");
        com.yy.weight.extensions.k.Y(r6);
        RecycleImageView r7 = getMoreView();
        Intrinsics.checkNotNullExpressionValue(r7, "moreView");
        com.yy.weight.extensions.k.E(r7);
    }

    public final void setOnFollowClick(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }

    public final void setOnMoreClick(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }
}
