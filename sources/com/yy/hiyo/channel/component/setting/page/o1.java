package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.component.setting.window.MyChannelListWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends com.yy.architecture.a {

    @NotNull
    private Context a;
    private RecyclerView b;
    private me.drakeet.multitype.f c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.callback.j d;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.l f;

    @Nullable
    private com.yy.hiyo.mvp.base.h g;

    @Nullable
    private Boolean h;

    @NotNull
    private ArrayList<String> i;

    @Nullable
    private TagBean j;

    public static final class a extends BaseItemBinder<String, com.yy.hiyo.channel.module.recommend.base.vh.a> {
        a() {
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

    @SourceDebugExtension
    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.base.z, com.yy.hiyo.channel.component.setting.adapter.viewholder.e> {
        final /* synthetic */ o1 b;

        b(o1 r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.component.setting.adapter.viewholder.e) r1, (com.yy.hiyo.channel.base.z) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.base.z r2) {
            q((com.yy.hiyo.channel.component.setting.adapter.viewholder.e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.component.setting.adapter.viewholder.e r2, @NotNull com.yy.hiyo.channel.base.z r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.v(o1.jc(this.b));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.setting.adapter.viewholder.e r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.channel.databinding.p r8 = com.yy.hiyo.channel.databinding.p.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
            return new com.yy.hiyo.channel.component.setting.adapter.viewholder.e(r8, o1.hc(this.b), o1.lc(this.b));
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = com.yy.hiyo.channel.databinding.p.c(r9, r6, false);
            goto L7
        }
    }

    public o1(@NotNull Context r2, @NotNull ArrayList<String> r3, @Nullable TagBean r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channelIdList");
        super(r2);
        this.a = r2;
        this.h = Boolean.FALSE;
        new ArrayList();
        this.j = r4;
        this.i = r3;
        initView();
    }

    public static /* synthetic */ void gc(o1 r0) {
        pc(r0);
    }

    public static final /* synthetic */ ArrayList hc(o1 r0) {
        return r0.i;
    }

    private final void initView() {
        setBackgroundColor(Color.parseColor("#eeeeee"));
        YYRecyclerView r0 = new YYRecyclerView(this.a, "ChannelSelectListPage");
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
        r6.w(String.class, new a());
        me.drakeet.multitype.f r7 = this.c;
        if (r7 != null) goto L17;
        Intrinsics.x("mAdapter");
        r7 = null;
    L17:
        r7.w(com.yy.hiyo.channel.base.z.class, new b(this));
        RecyclerView r8 = this.b;
        if (r8 != null) goto L20;
        Intrinsics.x("mChannelListView");
        r8 = null;
    L20:
        me.drakeet.multitype.f r9 = this.c;
        if (r9 != null) goto L23;
        Intrinsics.x("mAdapter");
    L24:
        r8.setAdapter(r2);
        setNoDataCallback(new n1(this));
        return;
    L23:
        r2 = r9;
        goto L24
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.callback.j jc(o1 r0) {
        return r0.d;
    }

    public static final /* synthetic */ TagBean lc(o1 r0) {
        return r0.j;
    }

    private static final void pc(o1 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.setting.manager.l r2 = r1.f;
        if (r2 == null) goto L6;
        r2.k();
        return;
    }

    @Nullable
    public final ArrayList<String> getChannelIdList() {
        com.yy.hiyo.channel.component.setting.manager.l r0 = this.f;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.j();
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void mc(@NotNull com.yy.hiyo.mvp.base.h r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        com.yy.hiyo.channel.component.setting.manager.l r0 = new com.yy.hiyo.channel.component.setting.manager.l(this, this.i, this.j);
        this.f = r0;
        Intrinsics.e(r0);
        r0.k();
        this.g = r4;
        this.h = Boolean.TRUE;
    }

    public final void qc(@NotNull List<com.yy.hiyo.channel.base.z> r2, @NotNull List<com.yy.hiyo.channel.base.z> r3, @NotNull List<com.yy.hiyo.channel.base.z> r4, @NotNull List<com.yy.hiyo.channel.base.z> r5, @NotNull List<com.yy.hiyo.channel.base.z> r6) {
        Intrinsics.checkNotNullParameter(r2, "myChannelList");
        Intrinsics.checkNotNullParameter(r3, "myRoomList");
        Intrinsics.checkNotNullParameter(r4, "adminChannelList");
        Intrinsics.checkNotNullParameter(r5, "manageRoomList");
        Intrinsics.checkNotNullParameter(r6, "joinedChannelList");
        ArrayList r7 = new ArrayList();
        if (com.yy.base.utils.r.f(r4) == true) goto L5;
    L6:
        String r8 = com.yy.base.utils.x0.k(R.string.title_my_manager_channel_group_2);
        Intrinsics.checkNotNullExpressionValue(r8, "adminTitle");
        r7.add(r8);
        r7.addAll(r2);
        r7.addAll(r4);
    L8:
        if (com.yy.base.utils.r.f(r6) == true) goto L10;
        String r9 = com.yy.base.utils.x0.k(R.string.title_my_join_channel_group);
        Intrinsics.checkNotNullExpressionValue(r9, "joinTitle");
        r7.add(r9);
        r7.addAll(r6);
    L10:
        Boolean r10 = this.h;
        Intrinsics.e(r10);
        if (r10.booleanValue() == false) goto L18;
        Iterator r11 = r7.iterator();
    L14:
        if (r11.hasNext() == false) goto L18;
        Object r12 = r11.next();
        if ((r12 instanceof com.yy.hiyo.channel.base.z) == false) goto L14;
        ((com.yy.hiyo.channel.base.z) r12).o(Boolean.TRUE);
    L18:
        me.drakeet.multitype.f r13 = this.c;
        me.drakeet.multitype.f r14 = null;
        if (r13 != null) goto L21;
        Intrinsics.x("mAdapter");
        r13 = null;
    L21:
        r13.y(r7);
        me.drakeet.multitype.f r15 = this.c;
        if (r15 != null) goto L24;
        Intrinsics.x("mAdapter");
    L25:
        r14.notifyDataSetChanged();
        return;
    L24:
        r14 = r15;
        goto L25
    L5:
        if (com.yy.base.utils.r.f(r2) == true) goto L8;
        goto L6
    }

    public final void setChannelItemClickListener(@NotNull com.yy.hiyo.channel.component.setting.callback.j r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void setUiCallback(@Nullable MyChannelListWindow.a r2) {
        com.yy.hiyo.channel.component.setting.manager.l r0 = this.f;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    public final void uc() {
        showNoData();
    }
}
