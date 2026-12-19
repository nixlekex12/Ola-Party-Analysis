package com.yy.hiyo.emotion.base.container.widget;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.emotion.base.container.EmotionBean;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class EmotionBottomRecy extends YYLinearLayout {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.emotion.base.container.page.b a;
    private l b;

    @NotNull
    private final ArrayList<EmotionBean> c;

    @NotNull
    private final YYRecyclerView d;

    @NotNull
    private final CopyOnWriteArrayList<String> f;

    @NotNull
    private List<b> g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @NotNull
    private final List<n<Integer, com.yy.hiyo.emotion.base.container.page.c, FrameLayout, Unit>> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void r9(@NotNull com.yy.hiyo.emotion.base.container.page.c r1);
    }

    public static final class c extends l.e {
        final /* synthetic */ EmotionBottomRecy a;

        c(EmotionBottomRecy r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean canDropOver(@NotNull RecyclerView r3, @NotNull RecyclerView.a0 r4, @NotNull RecyclerView.a0 r5) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            Intrinsics.checkNotNullParameter(r4, "current");
            Intrinsics.checkNotNullParameter(r5, "target");
            if (r4.getAdapterPosition() >= 1) goto L6;
            return false;
        L6:
            return super.canDropOver(r3, r4, r5);
        }

        @Override // androidx.recyclerview.widget.l.e
        public void clearView(@NotNull RecyclerView r3, @NotNull RecyclerView.a0 r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            Intrinsics.checkNotNullParameter(r4, "viewHolder");
            super.clearView(r3, r4);
            m.l("EmotionBottomRecy", "clearView " + r4.getAdapterPosition(), new Object[0]);
            EmotionBottomRecy.A(this.a, r4.getAdapterPosition());
        }

        @Override // androidx.recyclerview.widget.l.e
        public int getMovementFlags(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            Intrinsics.checkNotNullParameter(r3, "viewHolder");
            return l.e.makeMovementFlags(12, 0);
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean isLongPressDragEnabled() {
            return true;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean onMove(@NotNull RecyclerView r5, @NotNull RecyclerView.a0 r6, @NotNull RecyclerView.a0 r7) {
            Intrinsics.checkNotNullParameter(r5, "recyclerView");
            Intrinsics.checkNotNullParameter(r6, "viewHolder");
            Intrinsics.checkNotNullParameter(r7, "target");
            int r8 = r6.getAdapterPosition();
            int r9 = r7.getAdapterPosition();
            List<?> r10 = EmotionBottomRecy.z(this.a).s();
            Intrinsics.checkNotNullExpressionValue(r10, "adapter.items");
            if (r9 >= 1) goto L6;
            return false;
        L6:
            if (r8 >= r9) goto L10;
            int r1 = r8;
        L8:
            if (r1 >= r9) goto L16;
            int r2 = r1 + 1;
            Collections.swap(r10, r1, r2);
            r1 = r2;
        L16:
            EmotionBottomRecy.z(this.a).notifyItemMoved(r8, r9);
            return true;
        L10:
            int r3 = r9 + 1;
            if (r3 > r8) goto L16;
            int r4 = r8;
        L13:
            Collections.swap(r10, r4, r4 - 1);
            if (r4 == r3) goto L16;
            r4 = r4 - 1;
            goto L13
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSwiped(@NotNull RecyclerView.a0 r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "viewHolder");
        }
    }

    static {
        j = new a(null);
    }

    public EmotionBottomRecy(@NotNull Context r7, @NotNull com.yy.hiyo.emotion.base.container.page.b r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "listener");
        super(r7);
        this.a = r8;
        ArrayList<EmotionBean> r10 = new ArrayList();
        this.c = r10;
        this.f = new CopyOnWriteArrayList();
        this.g = new ArrayList();
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.h = r0;
        this.i = new ArrayList();
        setOrientation(1);
        View r1 = new YYView(r7);
        r1.setBackgroundColor(i.e("#EEEEEE"));
        addView(r1, new LinearLayout.LayoutParams(-1, com.yy.hiyo.emotion.base.utils.b.a.a()));
        YYRecyclerView r2 = new YYRecyclerView(r7, "input_dialog_bottom");
        this.d = r2;
        r2.setBackgroundColor(i.e("#f3f3f3"));
        LinearLayoutManager r11 = new LinearLayoutManager(getContext());
        r11.setOrientation(0);
        r2.setLayoutManager(r11);
        f.a r3 = f.g;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "getContext()");
        r0.w(EmotionBean.class, r3.a(r4, this.g));
        r0.y(r10);
        r2.setAdapter(r0);
        addView(r2, new LinearLayout.LayoutParams(-1, w0.d(46.0f)));
        if (r9 == false) goto L6;
        D();
        E();
        return;
    }

    public static final /* synthetic */ void A(EmotionBottomRecy r0, int r1) {
        r0.M(r1);
    }

    private final void D() {
        l r0 = new l(new c(this));
        this.b = r0;
        r0.d(this.d);
    }

    private final void E() {
        u.q(new com.yy.hiyo.emotion.base.container.widget.c(this));
    }

    private static final void F(final EmotionBottomRecy r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        List r0 = com.yy.base.utils.json.a.i(com.yy.base.utils.filestorage.b.l().t(true, "key_emoji_sort"), String.class);     // Catch: Exception -> L5
        r3.f.clear();     // Catch: Exception -> L5
        r3.f.addAll(r0);     // Catch: Exception -> L5
        k.w(r3, new EmotionBottomRecy$loadFromLocal$1$1(r3));     // Catch: Exception -> L5
        m.l("EmotionBottomRecy", "loadFromLocal: list " + r0.size(), new Object[0]);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private static final void K(EmotionBottomRecy r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.scrollToPosition(r2);
    }

    private final void M(int r8) {
        this.f.clear();
        List<?> r0 = this.h.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r1 = r0.iterator();
        String r2 = "";
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L14;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L9;
        r.v();
    L9:
        if ((r4 instanceof EmotionBean) == false) goto L13;
        EmotionBean r6 = (EmotionBean) r4;
        this.f.add(r6.getPageEntity().a());
        if (r3 != r8) goto L13;
        r2 = r6.getPageEntity().a();
    L13:
        r3 = r5;
        goto L4
    L14:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "drag_emoticon_tab").p("tab_id", r2));
        this.a.b6();
        u.q(new d(this));
    }

    private static final void N(EmotionBottomRecy r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r4 = com.yy.base.utils.json.a.o(r3.f);
        com.yy.base.utils.filestorage.b.l().D(true, r4, "key_emoji_sort");
    }

    public static /* synthetic */ void r(EmotionBottomRecy r0) {
        F(r0);
    }

    public static /* synthetic */ void s(EmotionBottomRecy r0) {
        N(r0);
    }

    public static /* synthetic */ void u(EmotionBottomRecy r0, int r1) {
        K(r0, r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f z(EmotionBottomRecy r0) {
        return r0.h;
    }

    public final void B(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.add(r2);
    }

    public final void C(@NotNull List<com.yy.hiyo.emotion.base.container.page.c> r7) {
        Intrinsics.checkNotNullParameter(r7, "pageEntity");
        Iterator<T> r0 = r7.iterator();
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        com.yy.hiyo.emotion.base.container.page.c r5 = (com.yy.hiyo.emotion.base.container.page.c) r3;
        if (r2 < this.c.size()) goto L11;
    L12:
        r1 = true;
    L13:
        r2 = r4;
        goto L4
    L11:
        if (Intrinsics.c(this.c.get(r2).getPageEntity(), r5) == true) goto L13;
    L14:
        if (r1 == false) goto L25;
        this.c.clear();
        Iterator<T> r8 = r7.iterator();
    L17:
        if (r8.hasNext() == false) goto L19;
        com.yy.hiyo.emotion.base.container.page.c r6 = (com.yy.hiyo.emotion.base.container.page.c) r8.next();
        this.c.add(new EmotionBean(r6));
        goto L17
    L19:
        this.h.notifyDataSetChanged();
        return;
    }

    public final void H(@NotNull com.yy.hiyo.emotion.base.container.page.c r4) {
        Intrinsics.checkNotNullParameter(r4, "pageEntity");
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((EmotionBean) r1).getPageEntity(), r4) == false) goto L4;
    L9:
        EmotionBean r2 = (EmotionBean) r1;
        if (r2 == null) goto L16;
        int r5 = this.c.indexOf(r2);
        this.c.remove(r2);
        this.h.notifyItemRemoved(r5);
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void J(final int r3) {
        if (r3 <= this.c.size()) goto L6;
        m.d("EmotionBottomRecy", "scrollToPosition", new Object[0]);
        return;
    L6:
        this.d.post(new com.yy.hiyo.emotion.base.container.widget.b(this, r3));
    }

    public final void L(@NotNull com.yy.hiyo.emotion.base.container.page.c r4) {
        Intrinsics.checkNotNullParameter(r4, "pageEntity");
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((EmotionBean) r1).getPageEntity(), r4) == false) goto L4;
    L9:
        EmotionBean r2 = (EmotionBean) r1;
        if (r2 == null) goto L12;
        int r3 = this.c.indexOf(r2);
    L13:
        Iterator<T> r5 = this.c.iterator();
    L15:
        if (r5.hasNext() == false) goto L17;
        ((EmotionBean) r5.next()).setSelectedPageEntity(r4);
        goto L15
    L17:
        J(r3);
        return;
    L12:
        r3 = 0;
        goto L13
    L8:
        r1 = null;
        goto L9
    }

    public final void O(boolean r2, int r3) {
        if (this.c.size() <= r3) goto L6;
        this.c.get(r3).setRedDot(r2);
        return;
    }

    @NotNull
    public final YYRecyclerView getBottomBarRecy() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.b getListener() {
        return this.a;
    }

    @NotNull
    public final CopyOnWriteArrayList<String> getLocalList() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
