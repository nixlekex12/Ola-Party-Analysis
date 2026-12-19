package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class StartSeatSelectView extends YYFrameLayout {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private me.drakeet.multitype.f b;
    private int c;
    private int d;

    @NotNull
    private String f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ StartSeatSelectView a;

        b(StartSeatSelectView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r6) {
            if (StartSeatSelectView.gc(this.a) != 4) goto L9;
            if (r6 == 0) goto L7;
            if (r6 != 1) goto L9;
        L7:
            return 2;
        L9:
            if (StartSeatSelectView.gc(this.a) != 5) goto L15;
            if (r6 == 0) goto L13;
            if (r6 == 1) goto L13;
            return 2;
        L13:
            return 5;
        L15:
            if (StartSeatSelectView.gc(this.a) != 6) goto L18;
            if (r6 != 0) goto L18;
            return 4;
        L18:
            return 1;
        }
    }

    public static final class c extends RecyclerView.l {
        final /* synthetic */ StartSeatSelectView a;

        c(StartSeatSelectView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            int r8 = r6.getChildAdapterPosition(r5);
            int r0 = 5;
            if (StartSeatSelectView.gc(this.a) != 4) goto L5;
        L6:
            if (r8 == 0) goto L8;
            return;
        L8:
            if (StartSeatSelectView.gc(this.a) != 4) goto L10;
            r0 = 2;
        L10:
            RecyclerView.m r9 = r6.getLayoutManager();
            if ((r9 instanceof GridLayoutManager) == false) goto L13;
            GridLayoutManager r10 = (GridLayoutManager) r9;
        L14:
            if (r10 != null) goto L16;
            return;
        L16:
            int r11 = r10.k();
            int r12 = (r6.getMeasuredWidth() - r6.getPaddingStart()) - r6.getPaddingEnd();
            if (StartSeatSelectView.gc(this.a) != 4) goto L19;
            float r13 = 64.0f;
        L20:
            int r14 = w0.d(r13);
            int r15 = r12 / r11;
            int r16 = r15 - r14;
            int r17 = (r15 * r0) - r14;
            if (r16 <= 0) goto L23;
            r17 = r17 - r16;
        L23:
            com.yy.base.logger.m.l("StartSeatSelectView", "space:" + r17 + " spanMargin:" + r16, new Object[0]);
            if (e0.f() == false) goto L26;
            r4.set(r17, 0, 0, 0);
            return;
        L26:
            r4.set(0, 0, r17, 0);
            return;
        L19:
            r13 = 61.0f;
            goto L20
        L13:
            r10 = null;
            goto L14
        L5:
            if (StartSeatSelectView.gc(this.a) == 5) goto L6;
        }
    }

    static {
        g = new a(null);
    }

    public StartSeatSelectView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public StartSeatSelectView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = kotlin.k.b(new StartSeatSelectView$mRecyclerView$2(this));
        this.c = 4;
        this.f = "";
        View.inflate(r2, R.layout.layout_start_change_seat_num, this);
        hc();
    }

    public static final /* synthetic */ int gc(StartSeatSelectView r0) {
        return r0.d;
    }

    private final YYRecyclerView getMRecyclerView() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRecyclerView>(...)");
        return (YYRecyclerView) r0;
    }

    private final void hc() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.b = r0;
        r0.w(com.yy.hiyo.channel.creator.bean.c.class, m.h.a(4));
        me.drakeet.multitype.f r1 = this.b;
        if (r1 == null) goto L5;
        r1.w(com.yy.hiyo.channel.creator.bean.b.class, m.h.a(5));
    L5:
        me.drakeet.multitype.f r2 = this.b;
        if (r2 == null) goto L8;
        r2.w(com.yy.hiyo.channel.creator.bean.a.class, m.h.b());
    L8:
        lc();
    }

    private final void jc() {
        ArrayList r0 = new ArrayList();
        int r5 = 0;
        switch(this.d) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L5;
            default: goto L19;
        };
    L5:
        r0.add(new com.yy.hiyo.channel.creator.bean.a(0));
        int r1 = 1;
    L7:
        if (r1 >= 9) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.c(r1));
        r1 = r1 + 1;
    L21:
        me.drakeet.multitype.f r2 = this.b;
        if (r2 == null) goto L33;
        r2.y(r0);
        return;
    L33:
        return;
    L9:
        if (r5 >= 12) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.b(r5));
        r5 = r5 + 1;
    L11:
        if (r5 >= 10) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.c(r5));
        r5 = r5 + 1;
    L13:
        if (r5 >= 12) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.c(r5));
        r5 = r5 + 1;
    L15:
        if (r5 >= 10) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.b(r5));
        r5 = r5 + 1;
    L17:
        if (r5 >= 8) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.c(r5));
        r5 = r5 + 1;
    L19:
        if (r5 >= 8) goto L21;
        r0.add(new com.yy.hiyo.channel.creator.bean.c(r5));
        r5 = r5 + 1;
        goto L19
    }

    private final void lc() {
        int r0 = this.d;
        int r1 = 5;
        if (r0 != 1) goto L5;
    L12:
        r1 = 4;
    L13:
        this.c = r1;
        GridLayoutManager r2 = new GridLayoutManager(getContext(), this.c);
        r2.t(new b(this));
        r2.setOrientation(1);
        getMRecyclerView().setLayoutManager(r2);
        RecyclerView.m r3 = getMRecyclerView().getLayoutManager();
        Intrinsics.e(r3);
        r3.setItemPrefetchEnabled(false);
        getMRecyclerView().setHasFixedSize(true);
        getMRecyclerView().setItemAnimator(null);
        getMRecyclerView().setNestedScrollingEnabled(false);
        int r4 = w0.d(9.0f);
        getMRecyclerView().setPadding(r4, 0, r4, 0);
        getMRecyclerView().setAdapter(this.b);
        if (getMRecyclerView().getItemDecorationCount() != 0) goto L16;
        getMRecyclerView().addItemDecoration(new c(this));
    L16:
        jc();
        return;
    L5:
        if (r0 == 2) goto L13;
        if (r0 == 3) goto L12;
        if (r0 == 4) goto L12;
        if (r0 != 5) goto L12;
        r1 = 10;
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.f = r2;
    }

    public final void setMode(int r4) {
        com.yy.base.logger.m.l("", "setMode:" + r4, new Object[0]);
        this.d = r4;
        lc();
    }
}
