package com.yy.hiyo.im.session.mychannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.w;
import com.yy.hiyo.channel.base.p;
import com.yy.hiyo.channel.base.viewholder.k;
import com.yy.hiyo.channel.base.z;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MyChannelListPage extends CommonStatusLayout {

    @NotNull
    private Context a;
    private RecyclerView b;
    private me.drakeet.multitype.f c;

    @NotNull
    private List<Object> d;

    @Nullable
    private h f;

    @NotNull
    private d g;

    public static final class a extends BaseItemBinder<String, com.yy.hiyo.im.session.mychannel.view.c> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.im.session.mychannel.view.c) r1, (String) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, String r2) {
            q((com.yy.hiyo.im.session.mychannel.view.c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.im.session.mychannel.view.c r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.im.session.mychannel.view.c r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.channel_list_title_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….channel_list_title_item)");
            return new com.yy.hiyo.im.session.mychannel.view.c(r5);
        }
    }

    public static final class b implements p {
        final /* synthetic */ MyChannelListPage a;

        b(MyChannelListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.p
        public void a(@NotNull MyJoinChannelItem r4) {
            Intrinsics.checkNotNullParameter(r4, "channelInfo");
            h r0 = MyChannelListPage.gc(this.a);
            if (r0 == null) goto L6;
            r0.a(r4);
        L6:
            if ((r4 instanceof z) == false) goto L11;
            z r5 = (z) r4;
            if (Intrinsics.c(r5.e().source, "hago.game") == false) goto L12;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_address_book_click").p("gameid", r5.e().indieGameId));
            return;
        L12:
            return;
        }
    }

    public static final class c extends BaseItemBinder<i, com.yy.hiyo.im.session.mychannel.view.b> {
        c() {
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
        protected com.yy.hiyo.im.session.mychannel.view.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_channel_footer);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ut.layout_channel_footer)");
            return new com.yy.hiyo.im.session.mychannel.view.b(r5);
        }
    }

    public MyChannelListPage(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r2;
        this.d = new ArrayList();
        initView();
        this.g = new d(this);
    }

    public static final /* synthetic */ h gc(MyChannelListPage r0) {
        return r0.f;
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
        r6.y(this.d);
        me.drakeet.multitype.f r7 = this.c;
        if (r7 != null) goto L17;
        Intrinsics.x("mAdapter");
        r7 = null;
    L17:
        r7.w(String.class, new a());
        final LinkedHashSet r8 = new LinkedHashSet();
        me.drakeet.multitype.f r9 = this.c;
        if (r9 != null) goto L20;
        Intrinsics.x("mAdapter");
        r9 = null;
    L20:
        r9.w(z.class, com.yy.hiyo.channel.base.viewholder.b.h.a(new b(this), new AnonymousClass3(r8)));
        me.drakeet.multitype.f r10 = this.c;
        if (r10 != null) goto L23;
        Intrinsics.x("mAdapter");
        r10 = null;
    L23:
        r10.w(com.yy.hiyo.channel.base.g.class, com.yy.hiyo.channel.base.viewholder.i.g.a(3));
        me.drakeet.multitype.f r11 = this.c;
        if (r11 != null) goto L26;
        Intrinsics.x("mAdapter");
        r11 = null;
    L26:
        r11.w(i.class, new c());
        me.drakeet.multitype.f r12 = this.c;
        if (r12 != null) goto L29;
        Intrinsics.x("mAdapter");
        r12 = null;
    L29:
        r12.w(w.class, k.d.a());
        me.drakeet.multitype.f r13 = this.c;
        if (r13 != null) goto L32;
        Intrinsics.x("mAdapter");
        r13 = null;
    L32:
        r13.w(g.class, com.yy.hiyo.im.session.mychannel.view.a.b.a());
        RecyclerView r14 = this.b;
        if (r14 != null) goto L35;
        Intrinsics.x("mChannelListView");
        r14 = null;
    L35:
        me.drakeet.multitype.f r15 = this.c;
        if (r15 != null) goto L38;
        Intrinsics.x("mAdapter");
    L39:
        r14.setAdapter(r2);
        return;
    L38:
        r2 = r15;
        goto L39
    }

    @NotNull
    public final View getView() {
        d.l(this.g, false, 1, null);
        return this;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(@NotNull List<z> r3, @NotNull List<z> r4, @NotNull List<z> r5, @NotNull List<z> r6, @NotNull List<z> r7) {
        Intrinsics.checkNotNullParameter(r3, "myChannelList");
        Intrinsics.checkNotNullParameter(r4, "myRoomList");
        Intrinsics.checkNotNullParameter(r5, "adminChannelList");
        Intrinsics.checkNotNullParameter(r6, "manageRoomList");
        Intrinsics.checkNotNullParameter(r7, "joinedChannelList");
        this.d.clear();
        List<Object> r8 = this.d;
        String r0 = x0.k(R.string.tip_channel_create_channel_group);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tip_c…nel_create_channel_group)");
        r8.add(new com.yy.hiyo.channel.base.g(r0));
        this.d.add(new w());
        if (r.f(r5) == true) goto L5;
    L6:
        this.d.add(new g());
        String r9 = x0.k(R.string.title_my_manager_channel_group_2);
        List<Object> r10 = this.d;
        Intrinsics.checkNotNullExpressionValue(r9, "adminTitle");
        r10.add(r9);
        this.d.addAll(r3);
        this.d.addAll(r5);
    L8:
        if (r.f(r7) == true) goto L10;
        this.d.add(new g());
        String r11 = x0.k(R.string.title_my_join_channel_group);
        List<Object> r12 = this.d;
        Intrinsics.checkNotNullExpressionValue(r11, "joinTitle");
        r12.add(r11);
        this.d.addAll(r7);
    L10:
        this.d.add(new i((r3.size() + r5.size()) + r7.size()));
        me.drakeet.multitype.f r13 = this.c;
        if (r13 != null) goto L13;
        Intrinsics.x("mAdapter");
        r13 = null;
    L13:
        r13.notifyDataSetChanged();
        return;
    L5:
        if (r.f(r3) == true) goto L8;
        goto L6
    }

    public final void setChannelItemClickListener(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
    }
}
