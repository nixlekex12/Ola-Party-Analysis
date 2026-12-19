package com.yy.im.module.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.yy.appbase.data.relation.Relation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SimpleMessageFollowView extends FollowView {
    public SimpleMessageFollowView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Ec(@NotNull Relation r3) {
        Intrinsics.checkNotNullParameter(r3, "followStatus");
        super.Ec(r3);
        getFollowTv().setMinWidth(com.yy.appbase.f.e);
        getFollowTv().setGravity(17);
        getFollowImg().setVisibility(8);
        YYTextView r4 = getFollowTv();
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        if (r0 == null) goto L7;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        int r2 = com.yy.appbase.f.B;
        r1.setMarginEnd(r2);
        r1.setMarginStart(r2);
        r4.setLayoutParams(r1);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
