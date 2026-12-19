package com.yy.hiyo.channel.plugins.radio.video.top.bar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CharmRecyclerView extends YYRecyclerView {
    private int f;

    private final class a extends LinearLayoutManager {
        final /* synthetic */ CharmRecyclerView a;

        public a(@Nullable CharmRecyclerView r1, Context r2, int r3, boolean r4) {
            this.a = r1;
            super(r2, r3, r4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public void setMeasuredDimension(@Nullable Rect r2, int r3, int r4) {
            if (CharmRecyclerView.b(this.a) <= 0) goto L5;
            r3 = View.MeasureSpec.makeMeasureSpec(CharmRecyclerView.b(this.a), Integer.MIN_VALUE);
        L5:
            super.setMeasuredDimension(r2, r3, r4);
        }
    }

    public CharmRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        c(r2, r3, 0);
    }

    public CharmRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        c(r2, r3, r4);
    }

    public static final /* synthetic */ int b(CharmRecyclerView r0) {
        return r0.f;
    }

    private final void c(Context r4, AttributeSet r5, int r6) {
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.max_width}, r6, 0);
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttr…lerView, defStyleAttr, 0)");
        this.f = r7.getDimensionPixelSize(0, 0);
        setLayoutManager(new a(this, r4, 0, false));
        setItemAnimator(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r1) {
        return super.onInterceptTouchEvent(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r1) {
        return super.onTouchEvent(r1);
    }
}
