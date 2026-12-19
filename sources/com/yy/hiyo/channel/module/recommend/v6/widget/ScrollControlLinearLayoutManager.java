package com.yy.hiyo.channel.module.recommend.v6.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScrollControlLinearLayoutManager extends LinearLayoutManager {

    @NotNull
    private final Context a;
    private float b;

    public static final class a extends p {
        final /* synthetic */ ScrollControlLinearLayoutManager a;

        a(ScrollControlLinearLayoutManager r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(@NotNull DisplayMetrics r2) {
            Intrinsics.checkNotNullParameter(r2, "displayMetrics");
            return ScrollControlLinearLayoutManager.a(this.a) / r2.density;
        }
    }

    public ScrollControlLinearLayoutManager(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r2;
        this.b = 0.6f;
    }

    public static final /* synthetic */ float a(ScrollControlLinearLayoutManager r0) {
        return r0.b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(@Nullable RecyclerView r1, @Nullable RecyclerView.x r2, int r3) {
        if (r1 == null) goto L4;
        Context r4 = r1.getContext();
    L5:
        a r5 = new a(this, r4);
        r5.setTargetPosition(r3);
        startSmoothScroll(r5);
        return;
    L4:
        r4 = null;
        goto L5
    }
}
