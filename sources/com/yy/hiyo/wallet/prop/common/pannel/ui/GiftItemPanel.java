package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.appbase.util.u;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.hiyo.wallet.databinding.g0;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelHelper;
import com.yy.hiyo.wallet.prop.common.pannel.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class GiftItemPanel extends YYConstraintLayout implements w {

    @NotNull
    public static final a t = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b d;

    @NotNull
    private final com.yy.hiyo.wallet.prop.common.pannel.c f;

    @NotNull
    private final String g;

    @NotNull
    private final RecyclerView.r h;
    private boolean i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;

    @NotNull
    private final String n;

    @NotNull
    private List<o> o;

    @NotNull
    private final kotlin.j p;

    @Nullable
    private com.yy.appbase.ui.adapter.c q;

    @NotNull
    private final kotlin.j r;
    private g0 s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ GiftItemPanel a;

        b(GiftItemPanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
            if (r1 != 0) goto L5;
            GiftItemPanel.s3(this.a);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
            this.a.getMoveSpotLayout().S(r1, r2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            GiftItemPanel.t3(this.a, r2);
            com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.a.getPresenter();
            if (r3 == null) goto L8;
            GiftPanelData r4 = r3.getData();
            if (r4 == null) goto L9;
            r4.secondPosUpdate();
            return;
        L9:
            return;
        }
    }

    static {
        t = new a(null);
    }

    public GiftItemPanel(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r3, @NotNull com.yy.hiyo.wallet.prop.common.pannel.c r4, @NotNull String r5, @NotNull RecyclerView.r r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "recyclerViewPool");
        super(r2);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.n = r5;
        this.o = new ArrayList();
        this.p = kotlin.k.b(new GiftItemPanel$binder$2(this));
        this.r = kotlin.k.b(new GiftItemPanel$mGiftPanelHelper$2(this));
        y3();
        w3();
        com.yy.base.event.kvo.helper.a r7 = getBinder();
        if (r3 == null) goto L5;
        GiftPanelData r8 = r3.getData();
    L6:
        r7.d(r8);
        return;
    L5:
        r8 = null;
        goto L6
    }

    private final void B3(List<? extends List<? extends com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r14) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateGiftItems size: ");
        if (r14 == null) goto L5;
        Integer r2 = Integer.valueOf(r14.size());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("GiftItemPanel", r0.toString(), new Object[0]);
        this.k = true;
        getPackageEmptyView().setVisibility(4);
        if (r14 == null) goto L9;
    L11:
        this.l = false;
        com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.d;
        if (r3 == null) goto L16;
        GiftPanelData r4 = r3.getData();
        if (r4 == null) goto L16;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r5 = r4.getH5SelectedGift();
    L17:
        if (r5 == null) goto L47;
        if (r14 == null) goto L47;
        Iterator<T> r6 = r14.iterator();
        int r7 = 0;
    L21:
        if (r6.hasNext() == false) goto L47;
        Object r8 = r6.next();
        int r9 = r7 + 1;
        if (r7 >= 0) goto L25;
        r.v();
    L25:
        List r10 = (List) r8;
        com.yy.base.logger.m.l("GiftItemPanel", "updateGiftItems forEachIndexed " + r7, new Object[0]);
        if (r10 == null) goto L46;
        Iterator r11 = r10.iterator();
    L29:
        if (r11.hasNext() == false) goto L42;
        Object r12 = r11.next();
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r13 = (com.yy.hiyo.wallet.prop.common.pannel.bean.c) r12;
        if (r13 == null) goto L33;
        String r15 = r13.p();
    L35:
        if (Intrinsics.c(r15, r5.p()) == true) goto L37;
    L39:
        boolean r16 = false;
    L40:
        if (r16 == false) goto L29;
    L44:
        if (((com.yy.hiyo.wallet.prop.common.pannel.bean.c) r12) == null) goto L46;
        this.j = r7;
        goto L46
    L37:
        if (r13.o() != r5.o()) goto L39;
        r16 = true;
        goto L40
    L33:
        r15 = null;
        goto L35
    L42:
        r12 = null;
    L46:
        r7 = r9;
    L47:
        if (r14 != null) goto L49;
    L51:
        boolean r1 = false;
    L52:
        if (r1 == true) goto L70;
        this.o.clear();
        if (r14 == null) goto L65;
        Iterator<T> r17 = r14.iterator();
    L57:
        if (r17.hasNext() == false) goto L65;
        List r18 = (List) r17.next();
        List<o> r19 = this.o;
        GiftPanelHelper r20 = getMGiftPanelHelper();
        Context r21 = getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "context");
        String r22 = this.n;
        com.yy.hiyo.wallet.prop.common.pannel.c r23 = this.f;
        RecyclerView.r r24 = this.h;
        com.yy.hiyo.wallet.prop.common.pannel.b r25 = this.d;
        if (r25 == null) goto L63;
        GiftPanelData r26 = r25.getData();
        if (r26 == null) goto L63;
        int r27 = r26.getMCurrencyType();
    L64:
        r19.add(r20.c(r21, r22, r23, r24, r27));
    L63:
        r27 = 0;
    L65:
        com.yy.appbase.ui.adapter.c r110 = this.q;
        if (r110 != null) goto L68;
        com.yy.appbase.ui.adapter.c r111 = new com.yy.appbase.ui.adapter.c();
        this.q = r111;
        Intrinsics.e(r111);
        r111.d(this.o);
        getGiftViewPage().setAdapter(this.q);
        goto L70
    L68:
        Intrinsics.e(r110);
        r110.d(this.o);
        com.yy.appbase.ui.adapter.c r112 = this.q;
        Intrinsics.e(r112);
        r112.notifyDataSetChanged();
    L70:
        if (this.q != null) goto L72;
    L78:
        this.l = true;
        setCurrentTab(this.j);
        return;
    L72:
        if (this.j != 0) goto L78;
        if (e0.i() == false) goto L78;
        com.yy.appbase.ui.adapter.c r113 = this.q;
        Intrinsics.e(r113);
        if (r113.getCount() <= 0) goto L78;
        com.yy.appbase.ui.adapter.c r114 = this.q;
        Intrinsics.e(r114);
        this.j = r114.getCount() - 1;
        goto L78
    L49:
        if (this.o.size() != r14.size()) goto L51;
        r1 = true;
    L16:
        r5 = null;
        goto L17
    L9:
        if (Intrinsics.c("packet", this.n) == false) goto L11;
        getPackageEmptyView().setVisibility(0);
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.p.getValue();
    }

    private final GiftPanelHelper getMGiftPanelHelper() {
        return (GiftPanelHelper) this.r.getValue();
    }

    public static final /* synthetic */ String r3(GiftItemPanel r0) {
        return r0.n;
    }

    public static final /* synthetic */ void s3(GiftItemPanel r0) {
        r0.z3();
    }

    private final void setCurrentTab(int r4) {
        com.yy.base.logger.m.l("GiftItemPanel", "setCurrentTab  tabType : " + this.n + "，pos ： " + r4, new Object[0]);
        if (u.j(this) == false) goto L5;
        return;
    L5:
        getGiftViewPage().setCurrentItem(r4);
        getMoveSpotLayout().T(this.o.size(), getGiftViewPage().getCurrentItem());
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.d;
        if (r5 == null) goto L10;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L10;
        r6.secondPosUpdate();
    L10:
        z3();
    }

    public static final /* synthetic */ void t3(GiftItemPanel r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void u3(GiftItemPanel r0, List r1) {
        r0.B3(r1);
    }

    private final void v3() {
        if (this.i == true) goto L6;
        this.i = true;
        t1();
        return;
    }

    private final void w3() {
        getGiftViewPage().addOnPageChangeListener(new b(this));
        com.yy.base.logger.m.l("GiftItemPanel", "init " + this.n, new Object[0]);
    }

    private final void z3() {
        SparseArray<GiftItemPage> r0 = getMGiftPanelHelper().f().get(this.g);
        if (r0 == null) goto L29;
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.d;
        if (r2 == null) goto L9;
        GiftPanelData r3 = r2.getData();
        if (r3 == null) goto L9;
        List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r4 = r3.getGiftList(this.g);
    L10:
        int r5 = r0.size();
        int r6 = 0;
    L11:
        if (r6 >= r5) goto L29;
        int r7 = r0.keyAt(r6);
        GiftItemPage r8 = r0.valueAt(r6);
        if ((r8.getAdapter() instanceof com.yy.hiyo.wallet.prop.common.pannel.adapter.b) == false) goto L28;
        if (r7 == getCurrentTabPos()) goto L17;
    L27:
        RecyclerView.Adapter r9 = r8.getAdapter();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemAdapter");
        ((com.yy.hiyo.wallet.prop.common.pannel.adapter.b) r9).O(this.k);
        goto L28
    L17:
        if (this.m == false) goto L27;
        if (r4 == null) goto L20;
        int r10 = r4.size();
    L21:
        if (r7 >= r10) goto L28;
        RecyclerView.Adapter r11 = r8.getAdapter();
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemAdapter");
        com.yy.hiyo.wallet.prop.common.pannel.adapter.b r12 = (com.yy.hiyo.wallet.prop.common.pannel.adapter.b) r11;
        if (r4 == null) goto L25;
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r13 = r4.get(r7);
    L26:
        r12.P(r13, this.k);
        goto L28
    L25:
        r13 = null;
        goto L26
    L20:
        r10 = -1;
    L28:
        r6 = r6 + 1;
    L9:
        r4 = null;
    L29:
        this.k = false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.w
    public int getCurrentTabPos() {
        return getGiftViewPage().getCurrentItem();
    }

    @NotNull
    public String getCurrentTabType() {
        int r0 = getGiftViewPage().getCurrentItem();
        if (com.yy.base.utils.r.f(this.o) == false) goto L5;
        return "";
    L5:
        if (r0 < this.o.size()) goto L7;
        return "";
    L7:
        return this.o.get(r0).a();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.w
    @Nullable
    public View getFirstPropView() {
        com.yy.appbase.ui.adapter.c r0 = this.q;
        if (r0 == null) goto L5;
        int r1 = r0.getCount();
    L7:
        if (r1 <= getCurrentTabPos()) goto L17;
        View r2 = getGiftViewPage().getChildAt(getCurrentTabPos());
        if ((r2 instanceof YYRecyclerView) == false) goto L11;
        YYRecyclerView r3 = (YYRecyclerView) r2;
    L12:
        if (r3 == null) goto L18;
        RecyclerView.a0 r4 = r3.findViewHolderForAdapterPosition(0);
        if (r4 != null) goto L16;
        return null;
    L16:
        return r4.itemView;
    L18:
        return null;
    L11:
        r3 = null;
        goto L12
    L17:
        return null;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public GiftViewPage getGiftViewPage() {
        g0 r0 = this.s;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        GiftViewPage r1 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.vpfGiftPagers");
        return r1;
    }

    public final boolean getInitFinish() {
        return this.l;
    }

    @NotNull
    public MoveSpotLayout getMoveSpotLayout() {
        g0 r0 = this.s;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        MoveSpotLayout r1 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.vpmslMoveSpot");
        return r1;
    }

    @NotNull
    public YYTextView getPackageEmptyView() {
        g0 r0 = this.s;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYTextView r1 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvPackageEmpty");
        return r1;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b getPresenter() {
        return this.d;
    }

    @NotNull
    public final RecyclerView.r getRecyclerViewPool() {
        return this.h;
    }

    @NotNull
    public final String getType() {
        return this.g;
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.common.pannel.c getView() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m = false;
        z3();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.w
    public void onPageShow() {
        v3();
        this.m = true;
        z3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        v3();
    }

    public final void setInitFinish(boolean r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.w
    public void t1() {
        com.yy.weight.extensions.k.w(this, new GiftItemPanel$loadData$1(this));
    }

    @KvoMethodAnnotation(name = "kvo_current_tab_pos", sourceClass = GiftPanelData.class)
    public final void updateTabPos(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.d;
        if (r3 == null) goto L12;
        GiftPanelData r4 = r3.getData();
        if (r4 != null) goto L7;
        return;
    L7:
        if (Intrinsics.c(r4.getCurrentTabType(), this.g) == false) goto L9;
        v3();
        boolean r5 = true;
    L10:
        this.m = r5;
        z3();
        return;
    L9:
        r5 = false;
        goto L10
    }

    public void y3() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        g0 r0 = g0.b(r2, this);     // Catch: Exception -> L5
    L7:
        this.s = r0;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = g0.b(r3, this);
        goto L7
    }
}
