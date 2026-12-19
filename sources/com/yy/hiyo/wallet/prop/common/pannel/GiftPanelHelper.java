package com.yy.hiyo.wallet.prop.common.pannel;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPage;
import com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftPanelHelper {

    @NotNull
    public static final a e = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b a;

    @NotNull
    private final Map<String, SparseArray<GiftItemPage>> b;

    @NotNull
    private final Map<String, View> c;

    @NotNull
    private final kotlin.j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.e {
        final /* synthetic */ String a;
        final /* synthetic */ GiftPanelHelper b;
        final /* synthetic */ Context c;
        final /* synthetic */ RecyclerView.r d;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.c e;
        final /* synthetic */ int f;

        b(String r1, GiftPanelHelper r2, Context r3, RecyclerView.r r4, com.yy.hiyo.wallet.prop.common.pannel.c r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r11, int r12) {
            Intrinsics.checkNotNullParameter(r11, "container");
            com.yy.base.logger.m.l("GiftPanelHelper", "buildGiftItem  size = " + this.a + ' ' + r12, new Object[0]);
            com.yy.hiyo.wallet.prop.common.pannel.b r13 = this.b.h();
            List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r1 = null;
            if (r13 == null) goto L7;
            GiftPanelData r14 = r13.getData();
            if (r14 == null) goto L7;
            List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r15 = r14.getGiftList(this.a);
        L8:
            SparseArray<GiftItemPage> r3 = this.b.f().get(this.a);
            if (r3 == null) goto L11;
            GiftItemPage r4 = r3.get(r12);
        L12:
            if (r4 == null) goto L19;
            SparseArray<GiftItemPage> r5 = this.b.f().get(this.a);
            if (r5 == null) goto L19;
            GiftItemPage r6 = r5.get(r12);
            if (r6 == null) goto L19;
            r6.h(r12, this.a);
            return r6;
        L19:
            GiftItemPage r7 = new GiftItemPage(this.c, this.b.h(), null, 4, null);
            r7.addItemDecoration(GiftPanelHelper.a(this.b));
            r7.setRecycledViewPool(this.d);
            r7.h(r12, this.a);
            com.yy.hiyo.wallet.prop.common.pannel.adapter.b r8 = new com.yy.hiyo.wallet.prop.common.pannel.adapter.b(this.c, this.e, this.a, this.f);
            r8.T(this.b.h());
            if (r15 == null) goto L22;
            int r9 = r15.size();
        L23:
            if (r9 <= r12) goto L27;
            if (r15 == null) goto L26;
            r1 = r15.get(r12);
        L26:
            r8.setData(r1);
            com.yy.base.logger.m.l("GiftPanelHelper", "buildGiftItem  setData = " + this.a + " pos " + r12, new Object[0]);
        L27:
            r7.setGiftAdapter(r8);
            r7.f();
            SparseArray<GiftItemPage> r16 = this.b.f().get(this.a);
            if (r16 != null) goto L30;
            r16 = new SparseArray();
        L30:
            r16.put(r12, r7);
            this.b.f().put(this.a, r16);
            return r7;
        L22:
            r9 = -1;
            goto L23
        L11:
            r4 = null;
        L7:
            r15 = null;
            goto L8
        }
    }

    public static final class c implements com.yy.appbase.callback.e {
        final /* synthetic */ GiftPanelHelper a;
        final /* synthetic */ String b;
        final /* synthetic */ Context c;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.c d;
        final /* synthetic */ RecyclerView.r e;

        c(GiftPanelHelper r1, String r2, Context r3, com.yy.hiyo.wallet.prop.common.pannel.c r4, RecyclerView.r r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r19, int r20) {
            Intrinsics.checkNotNullParameter(r19, "container");
            boolean r5 = false;
            if (GiftPanelHelper.b(this.a).containsKey(this.b) == false) goto L6;
            com.yy.base.logger.m.l("GiftPanelHelper", "buildGiftPanel preViewlList size=" + GiftPanelHelper.b(this.a).size() + " type=" + this.b + ", cache", new Object[0]);
            Object r1 = GiftPanelHelper.b(this.a).get(this.b);
            Intrinsics.e(r1);
            return (View) r1;
        L6:
            com.yy.base.logger.m.l("GiftPanelHelper", "buildGiftPanel preViewlList size=" + GiftPanelHelper.b(this.a).size() + " type=" + this.b, new Object[0]);
            com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.a.h();
            if (r2 == null) goto L13;
            GiftPanelData r3 = r2.getData();
            if (r3 == null) goto L13;
            if (r3.getUserNewUI() != true) goto L13;
            r5 = true;
        L13:
            if (r5 == false) goto L15;
            View r4 = new com.yy.hiyo.wallet.prop.common.pannel.ui.l(this.c, this.a.h(), this.d, this.b, this.e);
        L16:
            GiftPanelHelper.b(this.a).put(this.b, r4);
            com.yy.hiyo.wallet.prop.common.pannel.b r6 = this.a.h();
            if (r6 == null) goto L23;
            GiftPanelData r7 = r6.getData();
            if (r7 == null) goto L23;
            Map<String, w> r8 = r7.getGiftItemPanelList();
            if (r8 == null) goto L23;
            w r9 = r8.put(this.b, r4);
        L23:
            return r4;
        L15:
            r4 = new GiftItemPanel(this.c, this.a.h(), this.d, this.b, this.e);
            goto L16
        }
    }

    static {
        e = new a(null);
    }

    public GiftPanelHelper(@Nullable com.yy.hiyo.wallet.prop.common.pannel.b r1) {
        this.a = r1;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = kotlin.k.b(new GiftPanelHelper$mItemSpaceDecoration$2(this));
    }

    public static final /* synthetic */ RecyclerView.l a(GiftPanelHelper r0) {
        return r0.g();
    }

    public static final /* synthetic */ Map b(GiftPanelHelper r0) {
        return r0.c;
    }

    private final RecyclerView.l g() {
        return (RecyclerView.l) this.d.getValue();
    }

    @NotNull
    public final com.yy.appbase.data.o c(@NotNull Context r10, @NotNull String r11, @NotNull com.yy.hiyo.wallet.prop.common.pannel.c r12, @NotNull RecyclerView.r r13, int r14) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "type");
        Intrinsics.checkNotNullParameter(r12, "giftPanelView");
        Intrinsics.checkNotNullParameter(r13, "recyclerViewPool");
        return new com.yy.appbase.data.o.a().d(new b(r11, this, r10, r13, r12, r14)).a();
    }

    @NotNull
    public final com.yy.appbase.data.o d(@NotNull Context r9, @NotNull String r10, @NotNull com.yy.hiyo.wallet.prop.common.pannel.c r11, @NotNull RecyclerView.r r12) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "type");
        Intrinsics.checkNotNullParameter(r11, "view");
        Intrinsics.checkNotNullParameter(r12, "recyclerViewPool");
        com.yy.appbase.data.o.a r0 = new com.yy.appbase.data.o.a();
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.O9(r10);
    L6:
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        return r0.c(r2).b(r10).d(new c(this, r10, r9, r11, r12)).a();
    L5:
        r2 = null;
        goto L6
    }

    public final void e() {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.a;
        if (r0 == null) goto L9;
        GiftPanelData r1 = r0.getData();
        if (r1 == null) goto L9;
        Map<String, w> r2 = r1.getGiftItemPanelList();
        if (r2 == null) goto L9;
        r2.clear();
    L9:
        this.c.clear();
        Map<String, SparseArray<GiftItemPage>> r3 = this.b;
        if (r3 != null) goto L12;
    L15:
        boolean r4 = true;
    L16:
        if (r4 == true) goto L23;
        Iterator<Map.Entry<String, SparseArray<GiftItemPage>>> r5 = this.b.entrySet().iterator();
    L19:
        if (r5.hasNext() == false) goto L23;
        Map.Entry<String, SparseArray<GiftItemPage>> r6 = r5.next();
        int r7 = r6.getValue().size();
        int r8 = 0;
    L21:
        if (r8 >= r7) goto L19;
        r6.getValue().valueAt(r8).e();
        r8 = r8 + 1;
    L23:
        this.b.clear();
        return;
    L12:
        if (r3.isEmpty() == true) goto L15;
        r4 = false;
        goto L16
    }

    @NotNull
    public final Map<String, SparseArray<GiftItemPage>> f() {
        return this.b;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b h() {
        return this.a;
    }

    public final void i(boolean r7) {
        Iterator<T> r0 = this.b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        SparseArray r1 = (SparseArray) r0.next();
        int r2 = 0;
        int r3 = r1.size();
    L6:
        if (r2 >= r3) goto L4;
        GiftItemPage r4 = (GiftItemPage) r1.valueAt(r2);
        if ((r4.getLayoutManager() instanceof GridLayoutManager) == false) goto L10;
        RecyclerView.m r5 = r4.getLayoutManager();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r5).setRecycleChildrenOnDetach(r7);
    L10:
        r2 = r2 + 1;
        goto L6
    }
}
