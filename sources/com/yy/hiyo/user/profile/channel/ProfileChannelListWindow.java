package com.yy.hiyo.user.profile.channel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.p;
import com.yy.hiyo.channel.base.z;
import com.yy.hiyo.user.databinding.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfileChannelListWindow extends DefaultWindow {

    @Nullable
    private Context a;
    private final long b;

    @Nullable
    private com.yy.hiyo.user.profile.channel.b c;
    private View d;
    private me.drakeet.multitype.f f;

    @NotNull
    private List<Object> g;
    private boolean h;

    @NotNull
    private final t i;

    @NotNull
    private com.yy.hiyo.user.profile.channel.a j;

    public static final class a extends BaseItemBinder<com.yy.hiyo.user.profile.bean.a, com.yy.hiyo.user.profile.widget.a> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.user.profile.widget.a) r1, (com.yy.hiyo.user.profile.bean.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.user.profile.bean.a r2) {
            q((com.yy.hiyo.user.profile.widget.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.user.profile.widget.a r2, @NotNull com.yy.hiyo.user.profile.bean.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.user.profile.widget.a r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.profile_channel_list_count_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…_channel_list_count_item)");
            return new com.yy.hiyo.user.profile.widget.a(r5);
        }
    }

    public static final class b extends BaseItemBinder<String, com.yy.hiyo.user.profile.widget.b> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.user.profile.widget.b) r1, (String) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, String r2) {
            q((com.yy.hiyo.user.profile.widget.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.user.profile.widget.b r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.user.profile.widget.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_profile_channel_list_title_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…_channel_list_title_item)");
            return new com.yy.hiyo.user.profile.widget.b(r5);
        }
    }

    public static final class c implements p {
        final /* synthetic */ ProfileChannelListWindow a;

        c(ProfileChannelListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.p
        public void a(@NotNull MyJoinChannelItem r2) {
            Intrinsics.checkNotNullParameter(r2, "channelInfo");
            ProfileChannelListWindow.wc(this.a).a(r2);
        }
    }

    public static final class d implements com.yy.hiyo.user.profile.channel.a {
        final /* synthetic */ ProfileChannelListWindow a;

        d(ProfileChannelListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.channel.a
        public void a(@NotNull MyJoinChannelItem r5) {
            Intrinsics.checkNotNullParameter(r5, "channelInfo");
            ProfileChannelListWindow r0 = this.a;
            m.l("ProfileChannelListWindow", "onChannelItemClick: %s %s", new Object[]{r5.cid, r5.name});
            if (ProfileChannelListWindow.xc(r0) == false) goto L5;
            int r1 = 54;
        L6:
            EnterParam r6 = EnterParam.of(r5.cid).Z(r1).h0("67").V();
            c0 r2 = ServiceManagerProxy.d();
            if (r2 == null) goto L12;
            com.yy.hiyo.channel.base.t r3 = (com.yy.hiyo.channel.base.t) r2.U(com.yy.hiyo.channel.base.t.class);
            if (r3 == null) goto L13;
            r3.zd(r6);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            r1 = 55;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ProfileChannelListWindow a;
        final /* synthetic */ List b;

        public e(ProfileChannelListWindow r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ProfileChannelListWindow.Bc(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ ProfileChannelListWindow a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ List d;
        final /* synthetic */ List f;
        final /* synthetic */ List g;
        final /* synthetic */ List h;

        public f(ProfileChannelListWindow r1, List r2, List r3, List r4, List r5, List r6, List r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ProfileChannelListWindow.Ac(this.a, this.b.size(), this.c, this.d, this.f, this.g, this.h);
        }
    }

    public ProfileChannelListWindow(@Nullable Context r3, long r4, @Nullable com.yy.hiyo.user.profile.channel.b r6, @Nullable String r7) {
        super(r3, r6, r7);
        this.a = r3;
        this.b = r4;
        this.c = r6;
        this.g = new ArrayList();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        boolean r8 = false;
        LayoutInflater r9 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        t r10 = t.c(r9, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(null, Win…nnelListBinding::inflate)");
        this.i = r10;
        if (this.b != com.yy.appbase.account.b.n()) goto L10;
        r8 = true;
    L10:
        this.h = r8;
        Cc();
        this.j = new d(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r11 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = t.c(r11, null, false);
        goto L7
    }

    public /* synthetic */ ProfileChannelListWindow(Context r7, long r8, com.yy.hiyo.user.profile.channel.b r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        r11 = "ProfileChannellist";
    L5:
        this(r7, r8, r10, r11);
    }

    public static final /* synthetic */ void Ac(ProfileChannelListWindow r0, int r1, List r2, List r3, List r4, List r5, List r6) {
        r0.Ic(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void Bc(ProfileChannelListWindow r0, List r1) {
        r0.Jc(r1);
    }

    private final void Cc() {
        YYLinearLayout r0 = this.i.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.d = r0;
        Ec();
        this.i.b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.i.b.setHasFixedSize(true);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.f = r1;
        r1.y(this.g);
        me.drakeet.multitype.f r2 = this.f;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(com.yy.hiyo.user.profile.bean.a.class, new a());
        me.drakeet.multitype.f r4 = this.f;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
        r4 = null;
    L8:
        r4.w(String.class, new b());
        me.drakeet.multitype.f r5 = this.f;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
        r5 = null;
    L11:
        r5.w(z.class, com.yy.hiyo.channel.base.viewholder.b.a.b(com.yy.hiyo.channel.base.viewholder.b.h, new c(this), null, 2, null));
        YYRecyclerView r6 = this.i.b;
        me.drakeet.multitype.f r7 = this.f;
        if (r7 != null) goto L14;
        Intrinsics.x("mAdapter");
        r7 = null;
    L14:
        r6.setAdapter(r7);
        ViewGroup r8 = getBaseLayer();
        View r9 = this.d;
        if (r9 != null) goto L17;
        Intrinsics.x("mRootView");
    L18:
        r8.addView(r3);
        return;
    L17:
        r3 = r9;
        goto L18
    }

    private final void Ec() {
        this.i.c.C3(R.drawable.icon_nav_back, new com.yy.hiyo.user.profile.channel.f(this));
        com.yy.appbase.kvomodule.d r0 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r0);
        UserInfoKS r1 = ((com.yy.appbase.kvomodule.module.c) r0).p(this.b, null);
        if (com.yy.appbase.account.b.n() != this.b) goto L6;
        SimpleTitleBar r2 = this.i.c;
        int r3 = R.string.title_my_join_channel_group;
    L5:
        r2.setLeftTitle(x0.k(r3));
        return;
    L6:
        r3 = R.string.title_joined_channel;
        if (r1 != null) goto L9;
    L15:
        r2 = this.i.c;
        goto L5
    L9:
        if (p1.E(r1.nick) == true) goto L15;
        int r4 = r1.nick.length();
        String r5 = r1.nick;
        if (r4 <= 10) goto L13;
        Intrinsics.checkNotNullExpressionValue(r5, "userInfo.nick");
        r5 = r5.substring(0, 10);
        String r6 = "this as java.lang.String…ing(startIndex, endIndex)";
    L14:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        this.i.c.setLeftTitle(r5 + ' ' + x0.k(R.string.title_joined_channel));
        return;
    L13:
        r6 = "{\n                    us…fo.nick\n                }";
        goto L14
    }

    private static final void Fc(ProfileChannelListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.user.profile.channel.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private final void Ic(int r6, List<z> r7, List<z> r8, List<z> r9, List<z> r10, List<z> r11) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.user.profile.bean.a(r6));
        if (r.f(r9) == false) goto L7;
        if (r.f(r7) == false) goto L7;
    L12:
        if (r.f(r10) == false) goto L16;
        if (r.f(r8) == false) goto L16;
    L21:
        if (r.f(r11) == false) goto L23;
    L27:
        me.drakeet.multitype.f r12 = this.f;
        me.drakeet.multitype.f r13 = null;
        if (r12 != null) goto L30;
        Intrinsics.x("mAdapter");
        r12 = null;
    L30:
        r12.y(r0);
        me.drakeet.multitype.f r14 = this.f;
        if (r14 != null) goto L33;
        Intrinsics.x("mAdapter");
    L34:
        r13.notifyDataSetChanged();
        return;
    L33:
        r13 = r14;
        goto L34
    L23:
        if (this.b != com.yy.appbase.account.b.n()) goto L25;
        int r15 = R.string.title_my_join_channel_group;
    L26:
        String r16 = x0.k(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "joinTitle");
        r0.add(r16);
        r0.addAll(r11);
        goto L27
    L25:
        r15 = R.string.title_joined_channel;
    L16:
        if (this.b != com.yy.appbase.account.b.n()) goto L18;
        int r17 = R.string.title_my_manage_room;
    L19:
        String r18 = x0.k(r17);
        Intrinsics.checkNotNullExpressionValue(r18, "manageRoomTitle");
        r0.add(r18);
        r0.addAll(r8);
        r0.addAll(r10);
        goto L21
    L18:
        r17 = R.string.title_manage_room;
    L7:
        if (this.b != com.yy.appbase.account.b.n()) goto L9;
        int r19 = R.string.title_my_manager_channel_group_2;
    L10:
        String r20 = x0.k(r19);
        Intrinsics.checkNotNullExpressionValue(r20, "adminTitle");
        r0.add(r20);
        r0.addAll(r7);
        r0.addAll(r9);
        goto L12
    L9:
        r19 = R.string.title_admin_channels;
        goto L10
    }

    private final void Jc(List<z> r12) {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        ArrayList r7 = new ArrayList();
        Iterator<z> r0 = r12.iterator();
    L4:
        if (r0.hasNext() == false) goto L37;
        z r1 = r0.next();
        ChannelUser r2 = r1.myRoleData;
        if (r2 == null) goto L35;
        int r8 = r2.roleType;
        String r10 = null;
        if (r8 == 15) goto L10;
        if (r8 != 10) goto L35;
        if (r1.e().mPluginData == null) goto L34;
        ChannelPluginData r9 = r1.e().mPluginData;
        if (r9 == null) goto L29;
        r10 = r9.getPluginId();
    L29:
        if (Intrinsics.c(r10, "base") == true) goto L34;
        if (r1.e().isGroupParty() == true) goto L4;
        r6.add(r1);
    L34:
        r5.add(r1);
        goto L4
    L10:
        if (r1.e().mPluginData == null) goto L20;
        ChannelPluginData r11 = r1.e().mPluginData;
        if (r11 == null) goto L15;
        r10 = r11.getPluginId();
    L15:
        if (Intrinsics.c(r10, "base") == true) goto L20;
        if (r1.e().isGroupParty() == true) goto L4;
        r4.add(r1);
    L20:
        r3.add(r1);
    L35:
        r7.add(r1);
        goto L4
    L37:
        if (r.f(r3) == true) goto L40;
        kotlin.collections.r.y(r3);
        ((z) r3.get(r3.size() - 1)).p(true);
    L40:
        if (r.f(r4) == true) goto L43;
        kotlin.collections.r.y(r4);
        ((z) r4.get(r4.size() - 1)).p(true);
    L43:
        if (r.f(r5) == true) goto L46;
        kotlin.collections.r.y(r5);
        ((z) r5.get(r5.size() - 1)).p(true);
    L46:
        if (r.f(r6) == true) goto L49;
        kotlin.collections.r.y(r6);
        ((z) r6.get(r6.size() - 1)).p(true);
    L49:
        if (r.f(r7) == true) goto L51;
        kotlin.collections.r.y(r7);
        ((z) r7.get(r7.size() - 1)).p(true);
    L51:
        u.X(new f(this, r12, r3, r4, r5, r6, r7), 0);
    }

    public static /* synthetic */ void uc(ProfileChannelListWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.user.profile.channel.a wc(ProfileChannelListWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean xc(ProfileChannelListWindow r0) {
        return r0.h;
    }

    @Nullable
    public final com.yy.hiyo.user.profile.channel.b getMCallback() {
        return this.c;
    }

    @Nullable
    public final Context getMContext() {
        return this.a;
    }

    public final long getMUid() {
        return this.b;
    }

    public final void setData(@NotNull List<z> r5) {
        Intrinsics.checkNotNullParameter(r5, "datas");
        this.g.clear();
        this.g.addAll(r5);
        if (u.O() == false) goto L5;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(this, r5), 0, r2.a());
        return;
    L5:
        Jc(r5);
    }

    public final void setMCallback(@Nullable com.yy.hiyo.user.profile.channel.b r1) {
        this.c = r1;
    }

    public final void setMContext(@Nullable Context r1) {
        this.a = r1;
    }
}
