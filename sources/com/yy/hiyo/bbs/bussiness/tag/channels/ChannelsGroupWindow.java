package com.yy.hiyo.bbs.bussiness.tag.channels;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.common.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.viewholder.NewChannelItemVH;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelsGroupWindow extends LifecycleWindow implements com.yy.appbase.common.event.b, com.yy.appbase.common.helper.c {

    @NotNull
    public static final b n = null;

    @Nullable
    private TagBean c;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.i> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.channels.b g;
    private boolean h;

    @NotNull
    private final com.yy.appbase.common.helper.f i;

    @Nullable
    private com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i> j;

    @NotNull
    private final kotlin.j k;
    private com.yy.hiyo.bbs.base.callback.g l;

    @NotNull
    private final x1 m;

    public static final class a implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ ChannelsGroupWindow a;
        final /* synthetic */ String b;

        a(ChannelsGroupWindow r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBean");
            ChannelsGroupWindow.Uc(this.a, r2);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            TagBean r0 = TagBean.Companion.a().Y(this.b).h();
            ChannelsGroupWindow.Uc(this.a, r0);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new b(null);
    }

    public ChannelsGroupWindow(@NotNull String r8, @NotNull com.yy.hiyo.mvp.base.h r9, @NotNull m r10) {
        Intrinsics.checkNotNullParameter(r8, "tagId");
        Intrinsics.checkNotNullParameter(r9, "mvpContext");
        Intrinsics.checkNotNullParameter(r10, "uiCallback");
        super(r9, r10, "ChannelsGroupWindow");
        ArrayList r11 = new ArrayList();
        this.d = r11;
        this.f = new me.drakeet.multitype.f(r11);
        this.g = new com.yy.hiyo.bbs.bussiness.tag.channels.b(r8);
        com.yy.hiyo.bbs.base.service.j r4 = null;
        this.i = new com.yy.appbase.common.helper.f(0, 1, null);
        this.k = kotlin.k.b(new ChannelsGroupWindow$thisEventHandlerProvider$2(this));
        ViewGroup r12 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r5 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r12 == null) goto L6;
        boolean r6 = true;
    L7:
        x1 r13 = x1.c(r5, r12, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(\n        …inding::inflate\n        )");
        this.m = r13;
        r13.b.setOnClickListener(new e(this));
        r13.g.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        Yc();
        r13.g.setAdapter(this.f);
        r13.d.T(new f(this));
        r13.d.R(new g(this));
        r13.f.setRequestCallback(new h(this));
        r13.f.setNoDataCallback(new i(this));
        this.g.b().j(r9.G2(), new j(this));
        c0 r14 = ServiceManagerProxy.d();
        if (r14 == null) goto L18;
        r4 = (com.yy.hiyo.bbs.base.service.j) r14.U(com.yy.hiyo.bbs.base.service.j.class);
    L18:
        if (r4 == null) goto L20;
        a r15 = new a(this, r8);
        this.l = r15;
        r4.tD(r8, r15);
    L21:
        com.yy.appbase.common.helper.f r16 = this.i;
        YYRecyclerView r17 = r13.g;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.rvChannelList");
        r16.m(r17);
        this.i.d(this);
        return;
    L20:
        dd(TagBean.Companion.a().Y(r8).h());
        goto L21
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r2 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        if (r12 == null) goto L13;
        boolean r0 = true;
    L14:
        r13 = x1.c(r2, r12, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(ChannelsGroupWindow r0) {
        Sc(r0);
    }

    public static /* synthetic */ void Bc(ChannelsGroupWindow r0, Boolean r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Cc(ChannelsGroupWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Ec(ChannelsGroupWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Fc(ChannelsGroupWindow r0, TagBean r1, View r2) {
        ed(r0, r1, r2);
    }

    public static /* synthetic */ void Ic(ChannelsGroupWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Jc(ChannelsGroupWindow r0, int r1) {
        Oc(r0, r1);
    }

    private static final void Kc(ChannelsGroupWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void Mc(ChannelsGroupWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Nc(ChannelsGroupWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Oc(ChannelsGroupWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.m.f.showLoading();
        r0.i();
    }

    private static final void Sc(ChannelsGroupWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m.f.showLoading();
        r1.i();
    }

    private static final void Tc(ChannelsGroupWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SmartRefreshLayout r3 = r1.m.d;
        if (r2 != null) goto L5;
        boolean r4 = false;
    L6:
        r3.K(r4);
        return;
    L5:
        r4 = r2.booleanValue();
        goto L6
    }

    public static final /* synthetic */ void Uc(ChannelsGroupWindow r0, TagBean r1) {
        r0.dd(r1);
    }

    private final void Vc(String r3) {
        if (kotlin.text.h.C(r3) == false) goto L6;
        com.yy.base.logger.m.d("BbsChannelsGroupWindow", "enterChannel but channelId is blank", new Object[0]);
        return;
    L6:
        EnterParam r4 = EnterParam.of(r3).Z(35).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r4;
        v.r().v(r0);
    }

    private final void Yc() {
        this.f.w(com.yy.appbase.recommend.bean.d.class, NewChannelItemVH.g.a(getThisEventHandlerProvider()));
    }

    private static final void ad(ChannelsGroupWindow r3, com.yy.appbase.common.m r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.m.f.hideAllStatus();
        r3.m.d.r();
        if ((r4 instanceof n) == false) goto L6;
        r3.cd((com.yy.appbase.common.k) ((n) r4).a());
        return;
    L6:
        if ((r4 instanceof com.yy.appbase.common.l) == true) goto L8;
        return;
    L8:
        if (com.yy.base.g.f == false) goto L13;
        Context r5 = r3.getContext();
        StringBuilder r0 = new StringBuilder();
        r0.append("channels load more error, code=");
        com.yy.appbase.common.l r6 = (com.yy.appbase.common.l) r4;
        r0.append(r6.a());
        r0.append(", msg=");
        r0.append(r6.b());
        ToastUtils.q(r5, r0.toString(), 1);
        return;
    }

    private static final void bd(ChannelsGroupWindow r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if ((r5 instanceof n) == false) goto L9;
        boolean r0 = r4.h;
        com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i> r6 = (com.yy.appbase.common.k) ((n) r5).a();
        if (r0 == false) goto L7;
        r4.cd(r6);
        r4.m.f.hideAllStatus();
        r4.m.d.w();
        return;
    L7:
        r4.j = r6;
        return;
    L9:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        Context r1 = r4.getContext();
        StringBuilder r2 = new StringBuilder();
        r2.append("channels refresh error, code=");
        com.yy.appbase.common.l r7 = (com.yy.appbase.common.l) r5;
        r2.append(r7.a());
        r2.append(", msg=");
        r2.append(r7.b());
        ToastUtils.q(r1, r2.toString(), 1);
    L13:
        r4.m.f.hideAllStatus();
        r4.m.d.w();
        r4.m.f.showError();
    }

    @SuppressLint({"SetTextI18n"})
    private final void dd(final TagBean r4) {
        this.m.i.setText('#' + r4.getMText());
        this.m.c.setData(r4);
        this.m.c.setOnClickListener(new l(this, r4));
        this.c = r4;
    }

    private static final void ed(ChannelsGroupWindow r2, TagBean r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$tag");
        Context r0 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.i r5 = new com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.i(r0, r3.getMId());
        r2.getPanelLayer().xc(r5, true);
        b1.a.h();
    }

    private final ChannelsGroupWindow$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (ChannelsGroupWindow$thisEventHandlerProvider$2.a) this.k.getValue();
    }

    public static /* synthetic */ void wc(ChannelsGroupWindow r0, com.yy.appbase.common.m r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelsGroupWindow r0, com.yy.appbase.common.m r1) {
        bd(r0, r1);
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r6, @NotNull com.yy.appbase.common.helper.i r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        boolean r0 = false;
        if (r6 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.bbs.bussiness.tag.bean.i r1 = this.d.get(r6);
        b1 r2 = b1.a;
        TagBean r3 = this.c;
        String r4 = "";
        if (r3 == null) goto L13;
        String r5 = r3.getMTopicId();
        if (r5 == null) goto L13;
    L14:
        TagBean r8 = this.c;
        if (r8 == null) goto L20;
        String r9 = r8.getMId();
        if (r9 == null) goto L20;
        r4 = r9;
    L20:
        r2.K1(r5, r4, String.valueOf(r6 + 1), r1.getId());
        return;
    L13:
        r5 = "";
        goto L14
    L5:
        if (r6 > r.o(this.d)) goto L7;
        r0 = true;
        goto L7
    }

    public final void cd(@NotNull com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i> r4) {
        Intrinsics.checkNotNullParameter(r4, "pageData");
        if ((r4 instanceof com.yy.appbase.common.j) == false) goto L8;
        this.i.r();
        this.d.clear();
        this.d.addAll(r4.a());
        this.f.notifyDataSetChanged();
        if (r4.a().isEmpty() == false) goto L11;
        this.m.f.showNoData();
        return;
    L11:
        return;
    L8:
        if ((r4 instanceof com.yy.appbase.common.a) == false) goto L13;
        int r0 = this.d.size();
        this.d.addAll(r4.a());
        this.f.notifyItemRangeInserted(r0, r4.a().size());
        return;
    }

    public final void h() {
        this.g.e().j(getMvpContext().G2(), new k(this));
    }

    public final void i() {
        this.g.f().j(getMvpContext().G2(), new d(this));
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
        if ((r1 instanceof com.yy.appbase.recommend.common.c) == false) goto L6;
        Vc(((com.yy.appbase.recommend.common.c) r1).a().getId());
        return;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.m.f.showLoading();
        i();
        b1.a.J1();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.i.j();
        getMvpContext().onDestroy();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.h = true;
        com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i> r0 = this.j;
        if (r0 == null) goto L5;
        this.m.f.hideAllStatus();
        cd(r0);
    L5:
        this.j = null;
    }
}
