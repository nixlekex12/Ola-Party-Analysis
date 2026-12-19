package com.yy.hiyo.channel.module.recommend.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IFollowFloatView extends YYFrameLayout {

    @Nullable
    private Object a;

    @NotNull
    private FollowFloatTabType b;

    public IFollowFloatView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.b = FollowFloatTabType.PARTY_LIVE;
    }

    public void gc(boolean r1) {
    }

    @NotNull
    public FollowFloatTabType getFollowFloatTabType() {
        return this.b;
    }

    @Nullable
    public final Object getViewTag() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setFollowFloatTabType(@NotNull FollowFloatTabType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void setViewTag(@Nullable Object r1) {
        this.a = r1;
    }
}
