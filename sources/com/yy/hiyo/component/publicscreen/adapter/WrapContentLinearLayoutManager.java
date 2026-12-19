package com.yy.hiyo.component.publicscreen.adapter;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class WrapContentLinearLayoutManager extends LinearLayoutManager {
    private WeakReference<b> a;

    private class a extends p {
        final /* synthetic */ WrapContentLinearLayoutManager a;

        a(WrapContentLinearLayoutManager r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        public int calculateDtToFit(int r1, int r2, int r3, int r4, int r5) {
            return (r3 + ((r4 - r3) / 2)) - (r1 + ((r2 - r1) / 2));
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics r1) {
            return 0.2f;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.w
        @Nullable
        public PointF computeScrollVectorForPosition(int r2) {
            return this.a.computeScrollVectorForPosition(r2);
        }

        @Override // androidx.recyclerview.widget.p
        protected int getVerticalSnapPreference() {
            return -1;
        }
    }

    public interface b {
        void a();

        void b();
    }

    public WrapContentLinearLayoutManager(Context r1, int r2, boolean r3) {
        super(r1, r2, r3);
        this.a = new WeakReference(null);
    }

    public WrapContentLinearLayoutManager(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        this.a = new WeakReference(null);
    }

    public void a(b r2) {
        this.a = new WeakReference(r2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r4, RecyclerView.x r5) {
        super.onLayoutChildren(r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (g.e() == true) goto L13;
        e.printStackTrace();
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "public_screen_crash");
        r0.f("ifield", findFirstVisibleItemPosition());
        r0.f("ifieldtwo", findLastVisibleItemPosition());
        r0.f("ifieldthree", getChildCount());
        r0.h("sfield", e.getMessage());
        i.M(r0);
        m.l("WrapContentLinearLayout", "WrapContentLinearLayoutManager crash state:%s, e:%s,", new Object[]{e, r5});
        WeakReference<b> r6 = this.a;
        if (r6 != null) goto L10;
        return;
    L10:
        if (r6.get() == null) goto L17;
        this.a.get().b();
        return;
    L17:
        return;
    L13:
        throw e;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x r1) {
        super.onLayoutCompleted(r1);
        b r2 = this.a.get();
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        a r4 = new a(this, r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }
}
