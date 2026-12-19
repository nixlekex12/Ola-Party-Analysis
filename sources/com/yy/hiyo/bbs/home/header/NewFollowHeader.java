package com.yy.hiyo.bbs.home.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class NewFollowHeader extends YYLinearLayout {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public NewFollowHeader(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4);
        setOrientation(1);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        addView(new FollowActiveHeader(r5));
    }

    public NewFollowHeader(@NotNull Context r3, @NotNull AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4, r5);
        setOrientation(1);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        addView(new FollowActiveHeader(r6));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r() {
        View r0 = getChildAt(0);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.home.header.FollowActiveHeader");
        ((FollowActiveHeader) r0).D();
    }
}
