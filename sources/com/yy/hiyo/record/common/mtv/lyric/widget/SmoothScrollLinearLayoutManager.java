package com.yy.hiyo.record.common.mtv.lyric.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;

/* JADX INFO: loaded from: classes9.dex */
public class SmoothScrollLinearLayoutManager extends LinearLayoutManager {

    class a extends p {
        final /* synthetic */ SmoothScrollLinearLayoutManager a;

        a(SmoothScrollLinearLayoutManager r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics r2) {
            return 150.0f / r2.densityDpi;
        }
    }

    public SmoothScrollLinearLayoutManager(Context r1) {
        super(r1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        a r4 = new a(this, r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }
}
