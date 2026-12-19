package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.a0;
import com.yy.weight.image.RoundedImageView;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends m<com.yy.hiyo.newchannellist.v5.listui.holder.b> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.f c;

    @NotNull
    private final g d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Page a;
        final /* synthetic */ e b;

        public a(Page r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("ActivityListItemHolder", "autoRequest more data " + this.a, new Object[0]);
            e.K(this.b, this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.holder.b a;
        final /* synthetic */ ListTab b;

        public b(com.yy.hiyo.newchannellist.v5.listui.holder.b r1, ListTab r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.w("ActivityListItemHolder", "refreshAllByItemRemove: " + this.a, new Object[0]);
            this.b.getTotalList().remove(this.a);
            ListTab r0 = this.b;
            r0.setRequestResult(new com.yy.architecture.c.C0796c(new a0(r0.getTotalList(), this.b.getHasMore(), false)));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ Page b;

        public c(e r1, Page r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Pair<Page, List<com.yy.hiyo.newchannellist.v5.listui.holder.a>> r0 = e.H(this.a).b(this.b);
            Page r1 = r0.component1();
            List<com.yy.hiyo.newchannellist.v5.listui.holder.a> r2 = r0.component2();
            com.yy.base.logger.m.l("ActivityListItemHolder", "requestListSync response, from " + com.yy.hiyo.newchannellist.v5.listui.holder.f.c(this.b) + ", to " + com.yy.hiyo.newchannellist.v5.listui.holder.f.c(r1), new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC2185e(this.b, this.a, r2, r1), 0);
        }
    }

    static final class d implements View.OnClickListener {
        final /* synthetic */ e a;
        final /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.holder.a b;

        d(e r1, com.yy.hiyo.newchannellist.v5.listui.holder.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View r9) {
            e.H(this.a).a(this.b);
            com.yy.hiyo.newchannellist.v5.listui.holder.b r5 = this.a.getData();
            com.yy.hiyo.newchannellist.hiido.a r0 = com.yy.hiyo.newchannellist.hiido.a.a;
            long r1 = r5.y();
            int r3 = this.a.getBindingAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(r5, "itemData");
            r0.m(r1, r3, "", r5, r5.f(), j0.e(kotlin.o.a("click_area", "1")));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.v5.listui.holder.e$e, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2185e implements Runnable {
        final /* synthetic */ Page a;
        final /* synthetic */ e b;
        final /* synthetic */ List c;
        final /* synthetic */ Page d;

        public RunnableC2185e(Page r1, e r2, List r3, Page r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Long r0 = this.a.offset;
            if (r0 != null) goto L6;
        L8:
            Iterator r1 = this.c.iterator();
        L10:
            if (r1.hasNext() == false) goto L13;
            com.yy.hiyo.newchannellist.v5.listui.holder.a r2 = (com.yy.hiyo.newchannellist.v5.listui.holder.a) r1.next();
            Context r4 = this.b.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.context");
            ActivityItemInnerView r3 = new ActivityItemInnerView(r4, null, 2, null);
            com.yy.weight.extensions.k.P(r3);
            r3.b(r2);
            r3.setOnClickListener(new d(this.b, r2));
            e.G(this.b).c.addView(r3);
            goto L10
        L13:
            if (e.G(this.b).c.getChildCount() != 0) goto L18;
            e.G(this.b).c.stopFlipping();
            e.I(this.b, "no data");
            if (this.b.getData() == null) goto L17;
            e r5 = this.b;
            com.yy.hiyo.newchannellist.v5.listui.holder.b r6 = r5.getData();
            Intrinsics.checkNotNullExpressionValue(r6, "this.data");
            e.J(r5, r6);
        L17:
            com.yy.hiyo.newchannellist.v5.listui.holder.f.b(true);
        L20:
            if (e.G(this.b).c.getChildCount() < 2) goto L25;
            if (e.G(this.b).c.isFlipping() == true) goto L25;
            com.yy.base.taskexecutor.u.X(new f(this.b), 10000);
        L27:
            e r7 = this.b;
            e.F(r7, ((long) e.G(r7).c.getChildCount()) * 10000, this.d);
            return;
        L25:
            if (e.G(this.b).c.getChildCount() >= 2) goto L27;
            e.G(this.b).c.stopFlipping();
            goto L27
        L18:
            com.yy.hiyo.newchannellist.v5.listui.holder.f.b(false);
            e.L(this.b);
            goto L20
        L6:
            if (r0.longValue() != 0) goto L8;
            e.G(this.b).c.removeAllViews();
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ e a;

        public f(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.G(this.a).c.setDisplayedChild(1);
            e.G(this.a).c.startFlipping();
        }
    }

    public e(@NotNull ViewGroup r7, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r8, @NotNull com.yy.hiyo.newchannellist.databinding.f r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "binding");
        YYConstraintLayout r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        super(r10, r8);
        this.c = r9;
        this.d = new g();
        r9.c.setAnimateFirstView(true);
        TextView r0 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.jumpBtn");
        com.yy.weight.extensions.k.A(r0, 0.0f, 0.0f, 0.0f, 7, null);
        TextView r1 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.jumpBtn");
        com.yy.weight.extensions.k.O(r1, 0.0f, 1, null);
        r9.c.setFlipInterval(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        if (com.yy.hiyo.newchannellist.v5.listui.holder.f.a() == false) goto L6;
        N("init");
        return;
    }

    public /* synthetic */ e(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.f r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.f.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void D(e r0, View r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void E(e r0, com.yy.hiyo.newchannellist.v5.listui.holder.b r1, View r2) {
        S(r0, r1, r2);
    }

    public static final /* synthetic */ void F(e r0, long r1, Page r3) {
        r0.M(r1, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.databinding.f G(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ g H(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ void I(e r0, String r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ void J(e r0, com.yy.hiyo.newchannellist.v5.listui.holder.b r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void K(e r0, Page r1) {
        r0.P(r1);
    }

    public static final /* synthetic */ void L(e r0) {
        r0.T();
    }

    private final void M(long r10, Page r12) {
        StringBuilder r0 = new StringBuilder();
        r0.append("autoRequest hasMore: ");
        Long r1 = r12.offset;
        Intrinsics.checkNotNullExpressionValue(r1, "page.offset");
        long r3 = r1.longValue();
        Long r2 = r12.total;
        Intrinsics.checkNotNullExpressionValue(r2, "page.total");
        if (r3 >= r2.longValue()) goto L5;
        boolean r4 = true;
    L6:
        r0.append(r4);
        r0.append(", delay ");
        r0.append(r10);
        com.yy.base.logger.m.l("ActivityListItemHolder", r0.toString(), new Object[0]);
        Long r5 = r12.offset;
        Intrinsics.checkNotNullExpressionValue(r5, "page.offset");
        long r6 = r5.longValue();
        Long r7 = r12.total;
        Intrinsics.checkNotNullExpressionValue(r7, "page.total");
        if (r6 >= r7.longValue()) goto L10;
        com.yy.weight.extensions.a.C2724a r8 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new a(r12, this), r10, r8.a());
        return;
    L10:
        return;
    L5:
        r4 = false;
        goto L6
    }

    private final void N(String r4) {
        com.yy.base.logger.m.l("ActivityListItemHolder", "hideHolder from " + r4, new Object[0]);
        View r5 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        com.yy.weight.extensions.k.E(r5);
        this.itemView.getLayoutParams().width = 0;
        this.itemView.getLayoutParams().height = 0;
        View r6 = this.itemView;
        r6.setLayoutParams(r6.getLayoutParams());
    }

    private final void O(com.yy.hiyo.newchannellist.v5.listui.holder.b r9) {
        Iterator<T> r0 = ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).M().getTabs().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((ListTab) r1).getTabId() != r9.y()) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
    L12:
        ListTab r2 = (ListTab) r1;
        if (r2 != null) goto L16;
        com.yy.base.logger.m.d("ActivityListItemHolder", "refreshAllByItemRemove, can't find tab: " + r9.y(), new Object[0]);
        return;
    L16:
        com.yy.base.taskexecutor.u.X(new b(r9, r2), 0);
        return;
    L8:
        r3 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final void P(Page r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new c(this, r5), 0, r0.a());
    }

    private static final void R(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.itemView.performClick();
    }

    private static final void S(e r2, com.yy.hiyo.newchannellist.v5.listui.holder.b r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        r2.w().f2(r3, r2.getBindingAdapterPosition(), j0.e(kotlin.o.a("click_area", "2")));
    }

    private final void T() {
        com.yy.base.logger.m.l("ActivityListItemHolder", "showHolder", new Object[0]);
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        com.yy.weight.extensions.k.Y(r0);
        this.itemView.getLayoutParams().width = -1;
        this.itemView.getLayoutParams().height = -2;
        View r1 = this.itemView;
        r1.setLayoutParams(r1.getLayoutParams());
    }

    public void Q(@NotNull final com.yy.hiyo.newchannellist.v5.listui.holder.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        com.yy.base.logger.m.l("ActivityListItemHolder", "setData: position " + getBindingAdapterPosition() + ", " + r5, new Object[0]);
        this.c.f.setText(r5.J());
        this.c.d.setText(r5.I());
        RoundedImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.coverView");
        com.yy.weight.extensions.k.q(r0, r5.H(), 168, 250);
        this.c.d.setOnClickListener(new com.yy.hiyo.newchannellist.v5.listui.holder.c(this));
        this.itemView.setOnClickListener(new com.yy.hiyo.newchannellist.v5.listui.holder.d(this, r5));
        Page r6 = new Page.Builder().limit(10L).offset(0L).snap(0L).build();
        Intrinsics.checkNotNullExpressionValue(r6, "Builder().limit(ACTIVITY…\n                .build()");
        P(r6);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        Q((com.yy.hiyo.newchannellist.v5.listui.holder.b) r1);
    }
}
