package com.yy.hiyo.bbs.bussiness.tag.search;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.a0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.x0;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.bbs.databinding.o2;
import com.yy.hiyo.bbs.databinding.y;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagSearchWindow extends LifecycleWindow {

    @NotNull
    private final y0 c;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.j d;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.l f;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.k g;

    @NotNull
    private final TagSearchVM h;

    @NotNull
    private final SearchHistoryAdapter i;

    @NotNull
    private final SearchResultAdapter j;

    @SourceDebugExtension
    public final class SearchHistoryAdapter extends RecyclerView.Adapter<b> {

        @NotNull
        private List<String> i;
        final /* synthetic */ TagSearchWindow j;

        public SearchHistoryAdapter(TagSearchWindow r1) {
            this.j = r1;
            this.i = r.m();
        }

        @NotNull
        public final List<String> getData() {
            return this.i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((b) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull b r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.v(this.i.get(r3));
        }

        @NotNull
        public b s(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            Context r0 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            y r7 = y.c(r2, r5, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …ng::inflate\n            )");
            b r8 = new b(r7);
            final TagSearchWindow r9 = this.j;
            r8.u(new TagSearchWindow$SearchHistoryAdapter$onCreateViewHolder$1$1(this, r9));
            return r8;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r0, e);
            LayoutInflater r1 = LayoutInflater.from(r0);
            Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
            r7 = y.c(r1, r5, false);
            goto L7
        }

        public final void setData(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.i = r2;
            notifyDataSetChanged();
        }
    }

    @SourceDebugExtension
    public final class SearchResultAdapter extends RecyclerView.Adapter<d> {

        @NotNull
        private List<TagBean> i;
        final /* synthetic */ TagSearchWindow j;

        public SearchResultAdapter(TagSearchWindow r1) {
            this.j = r1;
            this.i = r.m();
        }

        @NotNull
        public final List<TagBean> getData() {
            return this.i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((d) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull d r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "holder");
            TagBean r8 = this.i.get(r7);
            r6.y(r8.getMText());
            r6.v(r8.getMImage());
            r6.x(r8.getMTotalPost(), r8.getMFansNum());
            if (x0.a.a(r8.getMode(), 2) == false) goto L5;
            boolean r9 = true;
        L6:
            r6.u(r9);
            return;
        L5:
            r9 = false;
            goto L6
        }

        @NotNull
        public d s(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            Context r0 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            o2 r7 = o2.c(r2, r5, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …ng::inflate\n            )");
            d r8 = new d(r7);
            final TagSearchWindow r9 = this.j;
            r8.w(new TagSearchWindow$SearchResultAdapter$onCreateViewHolder$1$1(r9, this));
            return r8;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r0, e);
            LayoutInflater r1 = LayoutInflater.from(r0);
            Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
            r7 = o2.c(r1, r5, false);
            goto L7
        }

        public final void setData(@NotNull List<TagBean> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.i = r2;
            notifyDataSetChanged();
        }
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.search.TagSearchWindow$a$a, reason: collision with other inner class name */
        public static final class C1120a extends a {

            @NotNull
            private final String a;

            @NotNull
            private final List<TagBean> b;

            public C1120a(@NotNull String r2, @NotNull List<TagBean> r3) {
                Intrinsics.checkNotNullParameter(r2, "searchKeyword");
                Intrinsics.checkNotNullParameter(r3, "tags");
                super(null);
                this.a = r2;
                this.b = r3;
            }

            @NotNull
            public final String a() {
                return this.a;
            }

            @NotNull
            public final List<TagBean> b() {
                return this.b;
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
                super(null);
            }
        }

        public static final class c extends a {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        public static final class d extends a {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
                super(null);
            }
        }

        public static final class e extends a {

            @NotNull
            public static final e a = null;

            static {
                a = new e();
            }

            private e() {
                super(null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public TagSearchWindow(@NotNull com.yy.hiyo.mvp.base.h r7, @NotNull e r8, @NotNull y0 r9) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        Intrinsics.checkNotNullParameter(r8, "controller");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        super(r7, r8, "TagSearchWindow");
        this.c = r9;
        ViewGroup r10 = getBaseLayer();
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r4 = LayoutInflater.from(r11);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r10 == null) goto L6;
        boolean r5 = true;
    L7:
        com.yy.hiyo.bbs.databinding.j r12 = com.yy.hiyo.bbs.databinding.j.c(r4, r10, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(baseLayer…agSearchBinding::inflate)");
        this.d = r12;
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r14 = LayoutInflater.from(r13);     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");     // Catch: Exception -> L18
        com.yy.hiyo.bbs.databinding.l r15 = com.yy.hiyo.bbs.databinding.l.c(r14);     // Catch: Exception -> L18
    L20:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(BbsTagSearchNoDataBinding::inflate)");
        this.f = r15;
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L23
        com.yy.hiyo.bbs.databinding.k r18 = com.yy.hiyo.bbs.databinding.k.c(r17);     // Catch: Exception -> L23
    L25:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(BbsTagSea…oryStateBinding::inflate)");
        this.g = r18;
        TagSearchVM r19 = (TagSearchVM) r7.getPresenter(TagSearchVM.class);
        this.h = r19;
        SearchHistoryAdapter r20 = new SearchHistoryAdapter(this);
        this.i = r20;
        SearchResultAdapter r0 = new SearchResultAdapter(this);
        this.j = r0;
        this.d.b.setOnClickListener(new g(this));
        final YYEditText r1 = this.d.d;
        r1.setHint(com.yy.base.utils.x0.k(R.string.tip_bbs_search_tag));
        r1.setOnEditorActionListener(new h(r1, this));
        r1.setOnTouchListener(new i(this));
        this.d.f.setRequestCallback(new j(this));
        this.d.c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.d.c.setAdapter(r0);
        r19.bf().j(this, new k(this));
        YYRecyclerView r2 = r18.c;
        FlexboxLayoutManager r3 = new FlexboxLayoutManager(getContext());
        r3.setFlexDirection(0);
        r3.setFlexWrap(1);
        r2.setLayoutManager(r3);
        r18.c.setAdapter(r20);
        r18.b.setOnClickListener(new l(this));
        r19.cf().j(this, new m(this));
        r19.df().j(this, new n(this));
        return;
    L23:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r21 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r21, "from(context)");
        r18 = com.yy.hiyo.bbs.databinding.k.c(r21);
    L18:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r22 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r22, "from(context)");
        r15 = com.yy.hiyo.bbs.databinding.l.c(r22);
        goto L20
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r23 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        if (r10 == null) goto L13;
        boolean r6 = true;
    L14:
        r12 = com.yy.hiyo.bbs.databinding.j.c(r23, r10, r6);
        goto L15
    L13:
        r6 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(a r0, View r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void Bc(TagSearchWindow r0, a r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Cc(TagSearchWindow r0, Boolean r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ boolean Ec(TagSearchWindow r0, View r1, MotionEvent r2) {
        return cd(r0, r1, r2);
    }

    public static /* synthetic */ void Fc(TagSearchWindow r0, Set r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Ic(TagSearchWindow r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Jc(TagSearchWindow r0, int r1) {
        Oc(r0, r1);
    }

    private static final void Kc(TagSearchWindow r1, Set r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SearchHistoryAdapter r3 = r1.i;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.setData(r.U0(r2));
    }

    private static final void Mc(TagSearchWindow r6, final a r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        a.b r0 = a.b.a;
        if (Intrinsics.c(r7, r0) == false) goto L6;
        r6.d.f.setVisibility(4);
        return;
    L6:
        if (Intrinsics.c(r7, a.e.a) == false) goto L12;
        if (r6.i.getData().isEmpty() == false) goto L10;
        r6.h.df().q(r0);
        return;
    L10:
        r6.d.f.setVisibility(0);
        r6.d.f.showCustomStatusView(r6.g.b());
        return;
    L12:
        if (Intrinsics.c(r7, a.d.a) == false) goto L15;
        r6.d.f.setVisibility(0);
        r6.d.f.showLoading();
        return;
    L15:
        if ((r7 instanceof a.C1120a) == false) goto L24;
        r6.d.f.setVisibility(0);
        a.C1120a r1 = (a.C1120a) r7;
        if (r1.b().isEmpty() == false) goto L22;
        r6.d.f.showCustomStatusView(r6.f.b());
        r6.f.b.setText(r6.getContext().getString(R.string.tip_bbs_no_tag_found, new Object[]{r1.a()}));
        YYButton r2 = r6.f.c;
        r2.setText(r2.getContext().getText(R.string.btn_create_new_tag));
        r2.setOnClickListener(new o(r7));
        if (r6.f.c.getVisibility() != 0) goto L21;
        b1.a.Z0();
    L21:
        b1.a.c1(2, 0);
        return;
    L22:
        r6.j.setData(r1.b());
        r6.d.f.showContent();
        b1.a.c1(1, r1.b().size());
        return;
    L24:
        if (Intrinsics.c(r7, a.c.a) == false) goto L33;
        r6.d.f.setVisibility(0);
        r6.d.f.showError();
        return;
    }

    private static final void Nc(TagSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void Oc(TagSearchWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.h.ef(r1.d.d.getText().toString(), r1.c);
        return;
    }

    private static final void Sc(TagSearchWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = Intrinsics.c(r2, Boolean.TRUE);
        YYButton r4 = r1.f.c;
        if (r3 == false) goto L5;
        int r5 = 0;
    L6:
        r4.setVisibility(r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    private static final void Tc(TagSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.af();
        b1.a.a2();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.j Uc(TagSearchWindow r0) {
        return r0.d;
    }

    public static final /* synthetic */ y0 Vc(TagSearchWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ TagSearchVM Yc(TagSearchWindow r0) {
        return r0.h;
    }

    private static final void ad(a r3, View r4) {
        v.r().e(com.yy.appbase.a.s.g, new com.yy.hiyo.bbs.bussiness.tag.tagcreate.c(com.yy.hiyo.bbs.bussiness.tag.tagcreate.h.c.a, ((a.C1120a) r3).a()));
        b1.a.Y0();
    }

    private static final boolean bd(YYEditText r1, TagSearchWindow r2, TextView r3, int r4, KeyEvent r5) {
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4 == 3) goto L9;
        if (r5 != null) goto L6;
    L8:
        return false;
    L6:
        if (r5.getKeyCode() != 66) goto L8;
    L9:
        a0.b(r1.getContext(), r3);
        r2.h.ef(r3.getText().toString(), r2.c);
        return true;
    }

    private static final boolean cd(TagSearchWindow r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2.getAction() != 1) goto L7;
        r0.h.df().q(a.e.a);
        b1.a.Y1();
        return false;
    L7:
        return false;
    }

    public static /* synthetic */ void wc(TagSearchWindow r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ boolean xc(YYEditText r0, TagSearchWindow r1, TextView r2, int r3, KeyEvent r4) {
        return bd(r0, r1, r2, r3, r4);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        b1.a.b2();
    }
}
