package com.yy.hiyo.channel.module.recommend.v4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RecommendChannelPage extends YYLinearLayout implements androidx.lifecycle.m, com.yy.appbase.common.helper.c {

    @NotNull
    public static final b j = null;
    private static final int k = 0;
    private static final int l = 0;
    private static final int m = 0;

    @NotNull
    private final me.drakeet.multitype.f a;

    @NotNull
    private final List<Object> b;

    @NotNull
    private final YYRecyclerView c;
    private boolean d;

    @Nullable
    private String f;

    @NotNull
    private final c g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    @NotNull
    private final kotlin.j i;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if ((r4.getChildViewHolder(r3) instanceof DiscoveryRecommendGroupVH) == false) goto L5;
            r2.set(RecommendChannelPage.u(), RecommendChannelPage.s(), RecommendChannelPage.u(), 0);
            return;
        L5:
            r2.set(0, RecommendChannelPage.z(), 0, RecommendChannelPage.z());
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.appbase.common.event.c {
        final /* synthetic */ RecommendChannelPage a;

        public static final class a implements com.yy.appbase.common.event.b {
            final /* synthetic */ RecommendChannelPage a;

            a(RecommendChannelPage r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r6, @Nullable Map<String, ? extends Object> r7) {
                Intrinsics.checkNotNullParameter(r6, "event");
                if ((r6 instanceof com.yy.appbase.recommend.common.e) == false) goto L9;
                Message r8 = Message.obtain();
                r8.what = com.yy.appbase.a.d.f;
                com.yy.appbase.recommend.common.e r9 = (com.yy.appbase.recommend.common.e) r6;
                RecommendChannelPage.A(this.a, r9.a().getId());
                EnterParam r0 = EnterParam.obtain(r9.a().getId(), 0);
                r0.joinChannel = r9.b();
                r0.joinMemberFrom = "79";
                r0.entryInfo = new EntryInfo(FirstEntType.IM, "4", "5");
                r8.obj = r0;
                com.yy.framework.core.v.r().v(r8);
                if (r9.b() == false) goto L7;
                RoomTrack.INSTANCE.reportDiscoverRecommendGroupJoin(r9.a().getId());
                return;
            L7:
                RoomTrack.INSTANCE.reportDiscoverRecommendGroupClick(r9.a().getId());
                return;
            L9:
                if ((r6 instanceof com.yy.hiyo.channel.module.recommend.v2.common.v) == false) goto L14;
                Message r10 = Message.obtain();
                r10.what = com.yy.hiyo.channel.b.g;
                r10.obj = new DiscoveryChannelParams(DiscoveryChannelParams.From.IM_TAB);
                com.yy.framework.core.v.r().v(r10);
                RoomTrack.INSTANCE.reportDiscoverRecommendMoreGroupClick();
                return;
            }
        }

        c(RecommendChannelPage r1) {
            this.a = r1;
        }

        @NotNull
        public a a() {
            return new a(this.a);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    static {
        j = new b(null);
        k = w0.d(10.0f);
        l = w0.d(15.0f);
        m = w0.d(20.0f);
    }

    public RecommendChannelPage(@NotNull PageMvpContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this(r3, null, 0);
    }

    public RecommendChannelPage(@NotNull PageMvpContext r6, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        super(r6.getContext(), r7, r8);
        me.drakeet.multitype.f r9 = new me.drakeet.multitype.f();
        this.a = r9;
        this.b = new ArrayList();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        YYRecyclerView r11 = new YYRecyclerView(r10, "RecommendChannelPage");
        this.c = r11;
        c r12 = new c(this);
        this.g = r12;
        com.yy.appbase.common.helper.f r0 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.h = r0;
        this.i = kotlin.k.b(RecommendChannelPage$channelService$2.INSTANCE);
        r9.w(com.yy.appbase.recommend.bean.c.class, DiscoveryRecommendGroupVH.g.a(r12));
        r9.w(com.yy.hiyo.channel.module.recommend.base.widget.b.class, h0.h.a(r12));
        addView(r11, -1, -1);
        r11.setAdapter(r9);
        r11.setLayoutManager(new LinearLayoutManager(getContext()));
        r11.addItemDecoration(new a());
        r0.d(this);
        r0.m(r11);
    }

    public static final /* synthetic */ void A(RecommendChannelPage r0, String r1) {
        r0.f = r1;
    }

    private final void B() {
        if (d1.g("key_boolean_showed_discover_channel_guide", false) == false) goto L5;
        return;
    L5:
        if (this.a.getItemCount() > 0) goto L7;
        return;
    L7:
        if (this.d == false) goto L14;
        RecyclerView.m r0 = this.c.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final View r1 = ((LinearLayoutManager) r0).findViewByPosition(0);
        com.yy.hiyo.highlight.a.C1941a r2 = com.yy.hiyo.highlight.a.b;
        Context r3 = getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a r4 = r2.a((Activity) r3, true);
        if (r1 == null) goto L15;
        r4.d(new RecommendChannelPage$checkShowGuide$1(r1));
        r4.b(true).f(RecommendChannelPage$checkShowGuide$2.INSTANCE).g(RecommendChannelPage$checkShowGuide$3.INSTANCE).h();
        return;
    L15:
        return;
    }

    private static final void D(RecommendChannelPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.B();
        r1.E();
    }

    private final void E() {
        String r0 = this.f;
        if (r0 == null) goto L16;
        int r2 = 0;
        Iterator<T> r1 = this.b.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        if ((r3 instanceof com.yy.appbase.recommend.bean.c) == false) goto L15;
        com.yy.appbase.recommend.bean.c r5 = (com.yy.appbase.recommend.bean.c) r3;
        if (Intrinsics.c(r5.getId(), r0) == false) goto L15;
        r5.setJoined(getChannelService().tm(r0).t3().x4(com.yy.appbase.account.b.n()));
        this.a.notifyItemChanged(r2, DiscoveryRecommendGroupVH.b.a.a);
    L15:
        r2 = r4;
    L16:
        this.f = null;
    }

    private final com.yy.hiyo.channel.base.l getChannelService() {
        Object r0 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (com.yy.hiyo.channel.base.l) r0;
    }

    public static /* synthetic */ void r(RecommendChannelPage r0) {
        D(r0);
    }

    public static final /* synthetic */ int s() {
        return k;
    }

    public static final /* synthetic */ int u() {
        return l;
    }

    public static final /* synthetic */ int z() {
        return m;
    }

    public final void C(@Nullable com.yy.hiyo.channel.module.recommend.base.widget.a r3) {
        this.b.clear();
        if (r3 == null) goto L7;
        List<com.yy.appbase.recommend.bean.c> r0 = r3.a();
        if (r0 == null) goto L7;
        this.b.addAll(r0);
    L7:
        if (r3 == null) goto L11;
        com.yy.hiyo.channel.module.recommend.base.widget.b r4 = r3.b();
        if (r4 == null) goto L11;
        this.b.add(r4);
    L11:
        this.a.y(this.b);
        this.a.notifyDataSetChanged();
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r2, @NotNull com.yy.appbase.common.helper.i r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Object r4 = this.b.get(r2);
        if ((r4 instanceof com.yy.appbase.recommend.bean.c) == false) goto L6;
        RoomTrack.INSTANCE.reportDiscoverRecommendGroupShow(((com.yy.appbase.recommend.bean.c) r4).getId());
        return;
    L6:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.widget.b) == false) goto L10;
        RoomTrack.INSTANCE.reportDiscoverRecommendMoreGroupShow();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.j();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHide() {
        this.d = false;
        this.h.u();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onShow() {
        this.d = true;
        com.yy.base.taskexecutor.u.W(new m0(this));
        this.h.t();
    }
}
