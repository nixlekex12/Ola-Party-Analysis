package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.yy.appbase.data.relation.Relation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RadioFollowView extends FollowView {
    public RadioFollowView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attributeSet");
        super(r3, r4);
        YYImageView r5 = getFollowImg();
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L11;
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r6;
        r7.setMarginStart(com.yy.appbase.f.E);
        r5.setLayoutParams(r7);
        YYTextView r8 = getFollowTv();
        ViewGroup.LayoutParams r9 = r8.getLayoutParams();
        if (r9 == null) goto L9;
        ViewGroup.MarginLayoutParams r10 = (ViewGroup.MarginLayoutParams) r9;
        r10.setMarginEnd(com.yy.appbase.f.a);
        r8.setLayoutParams(r10);
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Ec(@NotNull Relation r2) {
        Intrinsics.checkNotNullParameter(r2, "followStatus");
        super.Ec(r2);
        if (r2 != Relation.FOLLOW) goto L5;
    L8:
        YYImageView r3 = getFollowImg();
        int r0 = 8;
    L9:
        r3.setVisibility(r0);
        return;
    L5:
        if (r2 == Relation.FRIEND) goto L8;
        r3 = getFollowImg();
        r0 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
