package com.yy.hiyo.mixmodule.discover.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.appbase.ui.widget.h;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class c extends YYFrameLayout {
    private h a;
    private RecyclerView.n b;

    class a implements RecyclerView.n {
        final /* synthetic */ Runnable a;
        final /* synthetic */ c b;

        a(c r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(View r1) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void c(View r3) {
            u.Z(this.a);
            u.X(this.a, 500);
        }
    }

    public c(Context r1) {
        super(r1);
    }

    public static /* synthetic */ void gc(c r0, RecyclerView r1) {
        r0.lc(r1);
    }

    public static /* synthetic */ void hc(c r0, RecyclerView r1) {
        r0.mc(r1);
    }

    private boolean jc(com.yy.hiyo.mixmodule.discover.ui.viewholder.b r1) {
        return r1 instanceof com.yy.hiyo.mixmodule.discover.ui.viewholder.e;
    }

    private /* synthetic */ void lc(RecyclerView r2) {
        r2.removeOnChildAttachStateChangeListener(this.b);
    }

    private /* synthetic */ void mc(final RecyclerView r2) {
        if (uc(r2) == false) goto L6;
        r2.post(new b(this, r2));
        return;
    }

    private void qc(com.yy.hiyo.mixmodule.discover.bean.a r5) {
        if ((r5 instanceof com.yy.hiyo.mixmodule.discover.bean.e) == false) goto L5;
        long r0 = ((com.yy.hiyo.mixmodule.discover.bean.e) r5).h();
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "guide_show").p("ai_uid", "" + r0));
        return;
    L5:
        r0 = 0;
        goto L6
    }

    private boolean uc(RecyclerView r9) {
        RecyclerView.m r0 = r9.getLayoutManager();
        int r2 = -1;
        if ((r0 instanceof LinearLayoutManager) == false) goto L6;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        r2 = r1.findFirstCompletelyVisibleItemPosition();
        int r3 = r1.findLastCompletelyVisibleItemPosition();
    L17:
        if (r2 < 0) goto L27;
        if (r3 < r2) goto L27;
    L19:
        if (r2 > r3) goto L27;
        RecyclerView.a0 r4 = r9.findViewHolderForLayoutPosition(r2);
        if ((r4 instanceof com.yy.hiyo.mixmodule.discover.ui.viewholder.b) == false) goto L26;
        if (jc((com.yy.hiyo.mixmodule.discover.ui.viewholder.b) r4) == false) goto L26;
        removeView(this.a);
        addView(this.a);
        this.a.i0(r4.itemView);
        qc(((com.yy.hiyo.mixmodule.discover.ui.viewholder.b) r4).t());
        return true;
    L26:
        r2 = r2 + 1;
    L27:
        return false;
    L6:
        if ((r0 instanceof StaggeredGridLayoutManager) == false) goto L16;
        StaggeredGridLayoutManager r5 = (StaggeredGridLayoutManager) r0;
        int[] r6 = r5.m(null);
        int[] r7 = r5.s(null);
        int r8 = r6[0];
        int r10 = r7.length;
        int r11 = 0;
    L8:
        if (r11 >= r10) goto L15;
        Integer r12 = Integer.valueOf(r7[r11]);
        if (r12 == null) goto L14;
        if (r12.intValue() < 0) goto L14;
        r2 = r12.intValue();
    L14:
        r11 = r11 + 1;
        goto L8
    L15:
        r3 = r2;
        r2 = r8;
        goto L17
    L16:
        r3 = -1;
        goto L17
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    void pc(final RecyclerView r3, h.f r4) {
        this.a = h.g0(getContext()).B(-w0.d(8.0f)).t(r4).s();
        Runnable r5 = new com.yy.hiyo.mixmodule.discover.ui.a(this, r3);
        this.b = new a(this, r5);
        u.X(r5, 500);
        r3.addOnChildAttachStateChangeListener(this.b);
    }
}
