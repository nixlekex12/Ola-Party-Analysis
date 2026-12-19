package com.yy.hiyo.channel.module.recommend.discoverychannel.tab;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.recommend.bean.c;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.bean.z;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.hiyo.channel.module.recommend.discoverychannel.vh.RecommendType;
import com.yy.hiyo.channel.module.recommend.discoverychannel.vh.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements z {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Context a;

    @NotNull
    private final MoreClassifyChannelTab b;

    @Nullable
    private View c;

    @Nullable
    private YYRecyclerView d;

    @Nullable
    private f e;

    @Nullable
    private SmartRefreshLayout f;

    @NotNull
    private final n g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public b(@NotNull Context r2, @NotNull MoreClassifyChannelTab r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "tab");
        this.a = r2;
        this.b = r3;
        com.hgrouter.service.b r4 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IDiscoverChannelService::class.java)");
        this.g = (n) r4;
        this.h = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void a(b r0, i r1) {
        c(r0, r1);
    }

    private final void b() {
        this.g.Dn(this.b.getTabId(), false);
        View r0 = this.c;
        if (r0 == null) goto L5;
        SmartRefreshLayout r1 = (SmartRefreshLayout) r0.findViewById(R.id.groupChatLayout);
    L6:
        this.f = r1;
        if (r1 == null) goto L9;
        r1.R(new com.yy.hiyo.channel.module.recommend.discoverychannel.tab.a(this));
    L9:
        SmartRefreshLayout r2 = this.f;
        if (r2 == null) goto L14;
        r2.L(false);
        return;
    L14:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void c(b r2, i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.g.Dn(r2.b.getTabId(), true);
    }

    private final void d() {
        View r0 = this.c;
        if (r0 == null) goto L5;
        YYRecyclerView r1 = (YYRecyclerView) r0.findViewById(R.id.rv_list);
    L6:
        this.d = r1;
        this.e = new f();
        if (this.b.getGroup() == null) goto L12;
        f r2 = this.e;
        if (r2 == null) goto L12;
        com.yy.base.event.kvo.list.a<c> r3 = this.b.getGroup();
        Intrinsics.e(r3);
        r2.y(r3);
    L12:
        f r4 = this.e;
        if (r4 == null) goto L15;
        r4.w(c.class, e.o.a(RecommendType.More));
    L15:
        LinearLayoutManager r5 = new LinearLayoutManager(this.a);
        r5.setOrientation(1);
        YYRecyclerView r6 = this.d;
        if (r6 == null) goto L19;
        r6.setLayoutManager(r5);
    L19:
        YYRecyclerView r7 = this.d;
        if (r7 == null) goto L23;
        r7.setAdapter(this.e);
    L23:
        f r8 = this.e;
        if (r8 == null) goto L27;
        r8.notifyDataSetChanged();
        return;
    L27:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.z
    @NotNull
    public View getView() {
        if (this.c != null) goto L5;
        this.c = View.inflate(this.a, R.layout.classify_discovery_channel_list_page, null);
        d();
        b();
        this.h.d(this.g.a());
    L5:
        View r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.z
    public void onHide() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.z
    public void onShow() {
        f r0 = this.e;
        if (r0 == null) goto L6;
        r0.notifyDataSetChanged();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_discovery_channel_has_more", sourceClass = DiscoveryChannelData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        boolean r4 = this.g.ai(this.b.getTabId());
        SmartRefreshLayout r0 = this.f;
        if (r0 == null) goto L5;
        r0.r();
    L5:
        SmartRefreshLayout r1 = this.f;
        if (r1 == null) goto L9;
        r1.K(r4);
    L9:
        f r5 = this.e;
        if (r5 == null) goto L13;
        r5.notifyDataSetChanged();
        return;
    }
}
