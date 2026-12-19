package com.yy.hiyo.channel.module.recommend.discoverychannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.bean.b1;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.hiyo.channel.module.recommend.discoverychannel.vh.RecommendType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DiscoveryChannelWindow extends DefaultWindow {

    @NotNull
    public static final a k = null;

    @NotNull
    private final f a;

    @Nullable
    private SimpleTitleBar b;

    @Nullable
    private YYRecyclerView c;

    @Nullable
    private me.drakeet.multitype.f d;

    @Nullable
    private YYRecyclerView f;

    @Nullable
    private me.drakeet.multitype.f g;

    @Nullable
    private RecycleImageView h;

    @NotNull
    private final n i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public DiscoveryChannelWindow(@NotNull Context r3, @NotNull f r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "DiscoveryWindow");
        this.a = r4;
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IDiscoverChannelService::class.java)");
        this.i = (n) r5;
        this.j = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r3).inflate(R.layout.layout_discovery_channel_window, getBaseLayer(), true);
        initView();
        xc();
        Cc();
        Ec();
        Fc();
        getRecommendHeadList();
        getRecommendChannelList();
        getLabelList();
    }

    private static final void Ac(DiscoveryChannelWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void Bc(View r1) {
        v.r().a(com.yy.hiyo.channel.b.i);
    }

    private final void Cc() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.d = r0;
        r0.y(this.i.a().getRecommendHeadList());
        me.drakeet.multitype.f r1 = this.d;
        if (r1 == null) goto L5;
        r1.w(b1.class, com.yy.hiyo.channel.module.recommend.discoverychannel.vh.b.g.a());
    L5:
        GridLayoutManager r2 = new GridLayoutManager(getContext(), 5);
        r2.setOrientation(1);
        YYRecyclerView r3 = this.c;
        if (r3 == null) goto L9;
        r3.setLayoutManager(r2);
    L9:
        YYRecyclerView r4 = this.c;
        if (r4 == null) goto L14;
        r4.setAdapter(this.d);
        return;
    }

    private final void Ec() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.y(this.i.a().getRecommendChannelList());
        me.drakeet.multitype.f r1 = this.g;
        if (r1 == null) goto L5;
        r1.w(com.yy.appbase.recommend.bean.c.class, com.yy.hiyo.channel.module.recommend.discoverychannel.vh.e.o.a(RecommendType.Find));
    L5:
        LinearLayoutManager r2 = new LinearLayoutManager(getContext());
        r2.setOrientation(1);
        YYRecyclerView r3 = this.f;
        if (r3 == null) goto L9;
        r3.setLayoutManager(r2);
    L9:
        YYRecyclerView r4 = this.f;
        if (r4 == null) goto L14;
        r4.setAdapter(this.g);
        return;
    }

    private final void Fc() {
        this.j.d(this.i.a());
    }

    private final void getLabelList() {
        this.i.v7();
    }

    private final void getRecommendChannelList() {
        this.i.z2();
    }

    private final void getRecommendHeadList() {
        this.i.AB(true);
    }

    private final void initView() {
        this.b = (SimpleTitleBar) findViewById(R.id.title_bar);
        this.c = (YYRecyclerView) findViewById(R.id.headList);
        this.f = (YYRecyclerView) findViewById(R.id.rv_list);
        this.h = (RecycleImageView) findViewById(R.id.searchChannel);
    }

    public static /* synthetic */ void uc(DiscoveryChannelWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(View r0) {
        Bc(r0);
    }

    private final void xc() {
        SimpleTitleBar r0 = this.b;
        if (r0 == null) goto L5;
        r0.setNavOnClickListener(new com.yy.hiyo.channel.module.recommend.discoverychannel.a(this));
    L5:
        RecycleImageView r1 = this.h;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new b());
        return;
    }

    @NotNull
    public final f getController() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "kvo_recommend_channel_list", sourceClass = DiscoveryChannelData.class)
    public final void notifyRecommendChannelList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        me.drakeet.multitype.f r3 = this.g;
        if (r3 == null) goto L9;
        r3.notifyDataSetChanged();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_recommend_head_list", sourceClass = DiscoveryChannelData.class)
    public final void notifyRecommendHeadChannelList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        me.drakeet.multitype.f r3 = this.d;
        if (r3 == null) goto L9;
        r3.notifyDataSetChanged();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.j.a();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.a().getRecommendChannelList().clear();
    }
}
