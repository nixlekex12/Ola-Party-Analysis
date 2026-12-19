package com.yy.hiyo.channel.module.recommend.discoverychannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.bean.z;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.hiyo.channel.module.recommend.discoverychannel.vh.g;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MoreDiscoveryChannelWindow extends DefaultWindow {

    @NotNull
    public static final a j = null;

    @NotNull
    private final Context a;

    @NotNull
    private final d b;

    @Nullable
    private SimpleTitleBar c;

    @Nullable
    private YYRecyclerView d;

    @Nullable
    private me.drakeet.multitype.f f;

    @Nullable
    private YYFrameLayout g;

    @NotNull
    private final n h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public MoreDiscoveryChannelWindow(@NotNull Context r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "MoreDiscoveryWindow");
        this.a = r3;
        this.b = r4;
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IDiscoverChannelService::class.java)");
        this.h = (n) r5;
        this.i = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r3).inflate(R.layout.layout_more_discovery_channel_window, getBaseLayer(), true);
        initView();
        xc();
        Bc();
        Cc();
        getDiscoveryChannelList();
    }

    private static final void Ac(MoreDiscoveryChannelWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onBack();
    }

    private final void Bc() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.f = r0;
        r0.y(this.h.a().getDiscoveryChannelList());
        me.drakeet.multitype.f r1 = this.f;
        if (r1 == null) goto L5;
        r1.w(BaseClassifyChannelTab.class, g.h.a());
    L5:
        LinearLayoutManager r2 = new LinearLayoutManager(getContext());
        r2.setOrientation(1);
        YYRecyclerView r3 = this.d;
        if (r3 == null) goto L9;
        r3.setLayoutManager(r2);
    L9:
        YYRecyclerView r4 = this.d;
        if (r4 == null) goto L13;
        r4.setAdapter(this.f);
    L13:
        me.drakeet.multitype.f r5 = this.f;
        if (r5 == null) goto L17;
        r5.notifyDataSetChanged();
        return;
    }

    private final void Cc() {
        this.i.d(this.h.a());
    }

    private final void Ec(BaseClassifyChannelTab r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        z r6 = r5.getPageView(this.a);
        View r0 = r6.getView();
        if (r0.getParent() == null) goto L16;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    L16:
        if (r6.getView().getParent() != null) goto L23;
        YYFrameLayout r2 = this.g;
        if (r2 == null) goto L20;
        r2.removeAllViews();
    L20:
        YYFrameLayout r3 = this.g;
        if (r3 == null) goto L23;
        r3.addView(r6.getView(), new FrameLayout.LayoutParams(-1, -1));
    L23:
        r6.onShow();
    }

    private final void getDiscoveryChannelList() {
        this.h.AB(false);
    }

    private final void initView() {
        this.c = (SimpleTitleBar) findViewById(R.id.title_bar);
        this.d = (YYRecyclerView) findViewById(R.id.rv_list);
        this.g = (YYFrameLayout) findViewById(R.id.tab_page_container);
    }

    public static /* synthetic */ void uc(MoreDiscoveryChannelWindow r0, View r1) {
        Ac(r0, r1);
    }

    private final void wc(BaseClassifyChannelTab r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        z r4 = r3.getPageView(this.a);
        YYFrameLayout r0 = this.g;
        if (r0 == null) goto L7;
        r0.removeView(r4.getView());
    L7:
        r4.onHide();
    }

    private final void xc() {
        SimpleTitleBar r0 = this.c;
        if (r0 == null) goto L6;
        r0.setNavOnClickListener(new e(this));
        return;
    }

    @NotNull
    public final d getController() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "kvo_discovery_channel_list", sourceClass = DiscoveryChannelData.class)
    public final void notifyMoreRecommendChannelList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        me.drakeet.multitype.f r3 = this.f;
        if (r3 == null) goto L8;
        r3.notifyDataSetChanged();
    L8:
        Ec(this.h.a().getCurSelectedTab());
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        m.l("MoreDiscoveryChannelWindow", "onAttach", new Object[0]);
        Ec(this.h.a().getCurSelectedTab());
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        m.l("MoreDiscoveryChannelWindow", "onDetached", new Object[0]);
        Iterator<BaseClassifyChannelTab> r0 = this.h.a().getDiscoveryChannelList().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().destroyView();
        goto L4
    L6:
        this.h.o5(null);
        this.i.a();
    }

    @KvoMethodAnnotation(name = "kvo_cur_selected_tab", sourceClass = DiscoveryChannelData.class)
    public final void updateSelectChannelItem(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        BaseClassifyChannelTab r0 = (BaseClassifyChannelTab) r3.o();
        BaseClassifyChannelTab r4 = (BaseClassifyChannelTab) r3.p();
        me.drakeet.multitype.f r1 = this.f;
        if (r1 == null) goto L8;
        r1.notifyDataSetChanged();
    L8:
        wc(r4);
        Ec(r0);
    }
}
