package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PostDetailTopAnimationView extends YYLinearLayout {
    private float a;

    @Nullable
    private BasePostInfo b;

    @Nullable
    private BasePostInfo c;

    @Nullable
    private BasePostInfo d;

    public PostDetailTopAnimationView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        setOrientation(1);
    }

    public PostDetailTopAnimationView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        setOrientation(1);
    }

    private final void r(int r2, BasePostInfo r3) {
        View r4 = getChildAt(r2);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView");
        TopView r5 = (TopView) r4;
        if (r3 != null) goto L5;
        k.J(r5);
        return;
    L5:
        k.Y(r5);
        r5.setData(r3);
        if (o.i(r3) != null) goto L8;
        boolean r6 = true;
    L9:
        r5.setTopColorStyle(r6);
        return;
    L8:
        r6 = false;
        goto L9
    }

    private final int s(BasePostInfo r1) {
        if (r1 == null) goto L4;
        VideoSectionInfo r2 = o.i(r1);
    L5:
        if (r2 == null) goto L8;
        return 0;
    L8:
        return -1;
    L4:
        r2 = null;
        goto L5
    }

    private final void z(View r3, int r4) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) r0;
        r1.topMargin = r4;
        r3.setLayoutParams(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setPostDetailFrom(int r5) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        View r2 = getChildAt(r1);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView");
        ((TopView) r2).setMPostDetailFrom(r5);
        r1 = r1 + 1;
        goto L3
    }

    public final void setProgress(float r4) {
        this.a = r4;
        View r1 = getChildAt(0);
        int r2 = r1.getMeasuredHeight();
        if (r2 <= 0) goto L5;
        r2 = r1.getLayoutParams().height;
    L5:
        View r0 = getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(r0, "getChildAt(0)");
        z(r0, -((int) (r2 * (1 + r4))));
    }

    public final void setViewListener(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.view.a r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        View r2 = getChildAt(r1);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView");
        ((TopView) r2).setViewEventListener(r5);
        r1 = r1 + 1;
        goto L3
    }

    public final void u(@Nullable BasePostInfo r5, @Nullable BasePostInfo r6, @Nullable BasePostInfo r7) {
        if (getChildCount() == 3) goto L5;
        return;
    L5:
        this.b = r5;
        this.c = r6;
        this.d = r7;
        float r0 = this.a;
        if (r0 >= (-0.9f)) goto L9;
        View r1 = getChildAt(2);
        removeView(r1);
        addView(r1, 0);
    L11:
        r(0, r5);
        r(1, r6);
        r(2, r7);
        setProgress(0.0f);
        View r8 = getChildAt(1);
        Intrinsics.checkNotNullExpressionValue(r8, "getChildAt(1)");
        z(r8, 0);
        View r9 = getChildAt(2);
        Intrinsics.checkNotNullExpressionValue(r9, "getChildAt(2)");
        z(r9, 0);
        setBackgroundColor(s(this.c));
        return;
    L9:
        if (r0 <= 0.9f) goto L11;
        View r2 = getChildAt(0);
        removeView(r2);
        addView(r2);
        goto L11
    }
}
