package com.yy.hiyo.bbs.bussiness.notice;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.bussiness.notice.widget.j;
import com.yy.hiyo.bbs.bussiness.notice.widget.k;
import com.yy.hiyo.bbs.bussiness.notice.widget.m;
import com.yy.hiyo.bbs.bussiness.notice.widget.v;
import com.yy.hiyo.bbs.databinding.k3;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsNoticeListWindow extends DefaultWindow {

    @NotNull
    public static final a k = null;

    @Nullable
    private Context a;

    @Nullable
    private h b;
    private final int c;

    @NotNull
    private final k3 d;
    private View f;
    private me.drakeet.multitype.f g;

    @NotNull
    private List<Object> h;

    @NotNull
    private com.yy.hiyo.bbs.bussiness.notice.listener.b i;

    @NotNull
    private com.yy.hiyo.bbs.bussiness.notice.listener.a j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<k, m> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bbs_notice_my_liked_entry);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…bs_notice_my_liked_entry)");
            return new m(r5);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.notice.a, j> {
        final /* synthetic */ BbsNoticeListWindow b;

        c(BbsNoticeListWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((j) r1, (com.yy.hiyo.bbs.bussiness.notice.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.notice.a r2) {
            q((j) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull j r2, @NotNull com.yy.hiyo.bbs.bussiness.notice.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.T(BbsNoticeListWindow.wc(this.b));
        }

        @NotNull
        protected j r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bbs_notice_list_at_all_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…_notice_list_at_all_item)");
            return new j(r5);
        }
    }

    public static final class d extends BaseItemBinder<BbsNoticeDBBean, v> {
        final /* synthetic */ BbsNoticeListWindow b;

        d(BbsNoticeListWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((v) r1, (BbsNoticeDBBean) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, BbsNoticeDBBean r2) {
            q((v) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull v r2, @NotNull BbsNoticeDBBean r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.R(BbsNoticeListWindow.xc(this.b));
        }

        @NotNull
        protected v r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bbs_notice_list_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…out_bbs_notice_list_item)");
            return new v(r5);
        }
    }

    public static final class e implements com.yy.hiyo.bbs.bussiness.notice.listener.a {
        final /* synthetic */ BbsNoticeListWindow a;

        e(BbsNoticeListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.a
        public void R1(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.R1(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.a
        public void S1(@NotNull com.yy.hiyo.bbs.bussiness.notice.a r4) {
            Intrinsics.checkNotNullParameter(r4, "atAllNoticeListBean");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_at_all_click"));
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.OPEN_WINDOW_BBS_AT_ALL_NOTICE_LIST;
            r0.obj = r4.a();
            com.yy.framework.core.v.r().v(r0);
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.a
        public void x0(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.x0(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.a
        public void z0(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.z0(r2);
            return;
        }
    }

    public static final class f implements com.yy.hiyo.bbs.bussiness.notice.listener.b {
        final /* synthetic */ BbsNoticeListWindow a;

        f(BbsNoticeListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
        public void R1(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.R1(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
        public void x0(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.x0(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
        public void z0(@NotNull BbsNoticeDBBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
            h r0 = this.a.getMCallback();
            if (r0 == null) goto L6;
            r0.z0(r2);
            return;
        }
    }

    static {
        k = new a(null);
    }

    public BbsNoticeListWindow(@Nullable Context r2, @Nullable h r3, @Nullable String r4, int r5) {
        super(r2, r3, r4);
        this.a = r2;
        this.b = r3;
        this.c = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k3 r8 = k3.c(r7);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(WindowBbs…ticeListBinding::inflate)");
        this.d = r8;
        this.h = new ArrayList();
        Ac();
        this.i = new f(this);
        this.j = new e(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = k3.c(r9);
        goto L7
    }

    public /* synthetic */ BbsNoticeListWindow(Context r1, h r2, String r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = "BbsNoticeList";
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = 1;
    L8:
        this(r1, r2, r3, r4);
    }

    private final void Ac() {
        YYLinearLayout r0 = this.d.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.f = r0;
        Bc();
        this.d.b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.d.b.setHasFixedSize(true);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.g = r1;
        r1.y(this.h);
        me.drakeet.multitype.f r2 = this.g;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(k.class, new b());
        me.drakeet.multitype.f r4 = this.g;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
        r4 = null;
    L8:
        r4.w(com.yy.hiyo.bbs.bussiness.notice.a.class, new c(this));
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
        r5 = null;
    L11:
        r5.w(BbsNoticeDBBean.class, new d(this));
        YYRecyclerView r6 = this.d.b;
        me.drakeet.multitype.f r7 = this.g;
        if (r7 != null) goto L14;
        Intrinsics.x("mAdapter");
        r7 = null;
    L14:
        r6.setAdapter(r7);
        ViewGroup r8 = getBaseLayer();
        View r9 = this.f;
        if (r9 != null) goto L17;
        Intrinsics.x("mRootView");
    L18:
        r8.addView(r3);
        return;
    L17:
        r3 = r9;
        goto L18
    }

    private final void Bc() {
        int r0 = this.c;
        if (r0 != 1) goto L7;
        SimpleTitleBar r1 = this.d.c;
        String r2 = x0.k(R.string.title_bbs_active_notice);
    L5:
        r1.setLeftTitle(r2);
    L9:
        this.d.c.C3(R.drawable.icon_nav_back, new g(this));
        return;
    L7:
        if (r0 != 2) goto L9;
        r1 = this.d.c;
        r2 = '@' + x0.k(R.string.title_mention_fans_tips);
        goto L5
    }

    private static final void Cc(BbsNoticeListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        h r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    public static /* synthetic */ void uc(BbsNoticeListWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.notice.listener.a wc(BbsNoticeListWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.notice.listener.b xc(BbsNoticeListWindow r0) {
        return r0.i;
    }

    @Nullable
    public final h getMCallback() {
        return this.b;
    }

    @Nullable
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.d.c;
    }

    public final int getType() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (this.c != 1) goto L6;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_liked_post_enter_show"));
        return;
    }

    public final void setData(@NotNull List<com.yy.appbase.data.d> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        this.h.clear();
        if (this.c != 1) goto L5;
        this.h.add(new k());
    L5:
        this.h.addAll(r3);
        me.drakeet.multitype.f r4 = this.g;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
        r4 = null;
    L8:
        r4.notifyDataSetChanged();
    }

    public final void setMCallback(@Nullable h r1) {
        this.b = r1;
    }

    public final void setMContext(@Nullable Context r1) {
        this.a = r1;
    }
}
