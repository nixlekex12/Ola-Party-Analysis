package com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.g;
import com.yy.hiyo.channel.base.p;
import com.yy.hiyo.channel.base.z;
import com.yy.hiyo.mvp.base.h;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MyChannelListPage extends com.yy.architecture.a implements com.yy.hiyo.channel.module.recommend.v2.base.a {

    @NotNull
    private Context a;
    private RecyclerView b;
    private me.drakeet.multitype.f c;

    @Nullable
    private p d;

    @Nullable
    private d f;

    @Nullable
    private com.yy.appbase.recommend.bean.p g;

    @Nullable
    private h h;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.b i;

    public static final class a implements com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.b.a {
        a() {
        }

        @Override // com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.b.a
        public void a() {
            v.r().a(com.yy.appbase.a.t.b);
            v.r().b(com.yy.hiyo.channel.module.recommend.common.b.h, 1);
        }
    }

    public static final class b extends BaseItemBinder<String, com.yy.hiyo.channel.module.recommend.base.vh.a> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.module.recommend.base.vh.a) r1, (String) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, String r2) {
            q((com.yy.hiyo.channel.module.recommend.base.vh.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.module.recommend.base.vh.a r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.channel.module.recommend.base.vh.a r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.channel_list_title_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….channel_list_title_item)");
            return new com.yy.hiyo.channel.module.recommend.base.vh.a(r5);
        }
    }

    public static final class c implements p {
        final /* synthetic */ MyChannelListPage a;

        c(MyChannelListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.p
        public void a(@NotNull MyJoinChannelItem r4) {
            Intrinsics.checkNotNullParameter(r4, "channelInfo");
            p r0 = MyChannelListPage.gc(this.a);
            if (r0 == null) goto L6;
            r0.a(r4);
        L6:
            if ((r4 instanceof z) == false) goto L11;
            z r5 = (z) r4;
            if (Intrinsics.c(r5.e().source, "hago.game") == false) goto L12;
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_channel_click").p("gameid", r5.e().indieGameId));
            return;
        L12:
            return;
        }
    }

    public MyChannelListPage(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r2;
        com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.b r0 = new com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.b(r2);
        this.i = r0;
        initView();
        r0.setViewClickListener(new a());
    }

    public static final /* synthetic */ p gc(MyChannelListPage r0) {
        return r0.d;
    }

    private final boolean hc(List<z> r4) {
        if (r.f(r4) == true) goto L11;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L16;
        if (((z) r5.next()).isVideoAnchor(com.yy.appbase.account.b.n()) == false) goto L6;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    private final void initView() {
        YYRecyclerView r0 = new YYRecyclerView(this.a, "MyChannelListPage");
        this.b = r0;
        r0.setBackgroundColor(com.yy.base.utils.i.e("#f3f3f3"));
        RecyclerView r1 = this.b;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mChannelListView");
        r1 = null;
    L5:
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RecyclerView r3 = this.b;
        if (r3 != null) goto L8;
        Intrinsics.x("mChannelListView");
        r3 = null;
    L8:
        addView(r3);
        RecyclerView r4 = this.b;
        if (r4 != null) goto L11;
        Intrinsics.x("mChannelListView");
        r4 = null;
    L11:
        r4.setLayoutManager(new LinearLayoutManager(this.a));
        RecyclerView r5 = this.b;
        if (r5 != null) goto L14;
        Intrinsics.x("mChannelListView");
        r5 = null;
    L14:
        r5.setHasFixedSize(true);
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        this.c = r6;
        r6.w(String.class, new b());
        final LinkedHashSet r7 = new LinkedHashSet();
        me.drakeet.multitype.f r8 = this.c;
        if (r8 != null) goto L17;
        Intrinsics.x("mAdapter");
        r8 = null;
    L17:
        r8.w(z.class, com.yy.hiyo.channel.base.viewholder.b.h.a(new c(this), new AnonymousClass3(r7)));
        me.drakeet.multitype.f r9 = this.c;
        if (r9 != null) goto L20;
        Intrinsics.x("mAdapter");
        r9 = null;
    L20:
        r9.w(g.class, com.yy.hiyo.channel.base.viewholder.i.g.a(4));
        RecyclerView r10 = this.b;
        if (r10 != null) goto L23;
        Intrinsics.x("mChannelListView");
        r10 = null;
    L23:
        me.drakeet.multitype.f r11 = this.c;
        if (r11 != null) goto L26;
        Intrinsics.x("mAdapter");
    L27:
        r10.setAdapter(r2);
        return;
    L26:
        r2 = r11;
        goto L27
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void Ba(@NotNull com.yy.appbase.recommend.bean.p r5, @NotNull h r6) {
        Intrinsics.checkNotNullParameter(r5, "tab");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        d r0 = new d(this);
        this.f = r0;
        Intrinsics.e(r0);
        d.o(r0, false, 1, null);
        this.g = r5;
        this.h = r6;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void a9(boolean r1, @Nullable com.yy.appbase.common.c r2) {
        com.yy.hiyo.channel.module.recommend.v2.base.a.C1447a.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void clear() {
        d r0 = this.f;
        if (r0 == null) goto L5;
        r0.q();
    L5:
        this.f = null;
        this.g = null;
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void destroy() {
        com.yy.hiyo.channel.module.recommend.v2.base.a.C1447a.a(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.c getFirstChannel() {
        return null;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.p getTab() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void hide() {
    }

    public final void jc(@NotNull List<z> r5, @NotNull List<z> r6, @NotNull List<z> r7, @NotNull List<z> r8, @NotNull List<z> r9) {
        Intrinsics.checkNotNullParameter(r5, "myChannelList");
        Intrinsics.checkNotNullParameter(r6, "myRoomList");
        Intrinsics.checkNotNullParameter(r7, "adminChannelList");
        Intrinsics.checkNotNullParameter(r8, "manageRoomList");
        Intrinsics.checkNotNullParameter(r9, "joinedChannelList");
        ArrayList r0 = new ArrayList();
        if (r.f(r5) == false) goto L6;
        String r2 = x0.k(R.string.tip_channel_create_channel_group);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tip_c…nel_create_channel_group)");
        r0.add(new g(r2));
    L6:
        if (r.f(r7) == true) goto L8;
    L9:
        String r1 = x0.k(R.string.title_my_manager_channel_group_2);
        Intrinsics.checkNotNullExpressionValue(r1, "adminTitle");
        r0.add(r1);
        r0.addAll(r5);
        r0.addAll(r7);
    L11:
        if (r.f(r8) == false) goto L15;
        if (r.f(r6) == false) goto L15;
    L23:
        if (r.f(r9) == true) goto L25;
        String r10 = x0.k(R.string.title_my_join_channel_group);
        Intrinsics.checkNotNullExpressionValue(r10, "joinTitle");
        r0.add(r10);
        r0.addAll(r9);
    L25:
        me.drakeet.multitype.f r11 = this.c;
        me.drakeet.multitype.f r12 = null;
        if (r11 != null) goto L28;
        Intrinsics.x("mAdapter");
        r11 = null;
    L28:
        r11.y(r0);
        me.drakeet.multitype.f r13 = this.c;
        if (r13 != null) goto L31;
        Intrinsics.x("mAdapter");
    L32:
        r12.notifyDataSetChanged();
        return;
    L31:
        r12 = r13;
    L15:
        if (hc(r8) == false) goto L17;
    L20:
        int r14 = R.string.title_my_mange_and_live;
    L21:
        String r15 = x0.k(r14);
        Intrinsics.checkNotNullExpressionValue(r15, "manageRoomTitle");
        r0.add(r15);
        r0.addAll(r6);
        r0.addAll(r8);
        goto L23
    L17:
        if (hc(r6) == true) goto L20;
        r14 = R.string.title_my_manage_room;
        goto L21
    L8:
        if (r.f(r5) == true) goto L11;
        goto L9
    }

    public final void lc() {
        showCustomStatusView(this.i);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void loadMore() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void scrollTopRefresh(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r5, boolean r6) {
        RecyclerView r7 = this.b;
        RecyclerView r1 = null;
        if (r7 != null) goto L5;
        Intrinsics.x("mChannelListView");
        r7 = null;
    L5:
        boolean r8 = r7.canScrollVertically(-1);
        if (r5 == null) goto L8;
        r5.invoke(Boolean.valueOf(r8), Boolean.TRUE, Boolean.valueOf(r8));
    L8:
        me.drakeet.multitype.f r9 = this.c;
        if (r9 != null) goto L12;
        Intrinsics.x("mAdapter");
        r9 = null;
    L12:
        if (r9.getItemCount() <= 0) goto L19;
        RecyclerView r10 = this.b;
        if (r10 != null) goto L16;
        Intrinsics.x("mChannelListView");
    L17:
        r1.scrollToPosition(0);
        return;
    L16:
        r1 = r10;
        goto L17
    }

    public final void setChannelItemClickListener(@NotNull p r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void show() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void shown() {
        com.yy.hiyo.channel.module.recommend.v2.base.a.C1447a.c(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void wa(boolean r1) {
    }
}
