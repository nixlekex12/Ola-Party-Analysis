package com.yy.hiyo.channel.service.invite;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.eb;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.p0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.activity.ChannelActivityInviteBehavior;
import com.yy.hiyo.channel.component.invite.friend.data.j;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.service.a implements p0 {

    @NotNull
    public static final C1703a h = null;

    @Nullable
    private WeakReference<l> d;

    @Nullable
    private com.yy.hiyo.channel.component.invite.friend.b f;

    @Nullable
    private j g;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.invite.a$a, reason: collision with other inner class name */
    public static final class C1703a {
        private C1703a() {
        }

        public /* synthetic */ C1703a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.channel.base.bean.invite.a {
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.invite.a$b$a, reason: collision with other inner class name */
        public static final class C1704a implements y.e {
            final /* synthetic */ com.yy.appbase.common.e<String> a;

            C1704a(com.yy.appbase.common.e<String> r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void a(@NotNull String r2, int r3, @NotNull String r4, @NotNull Exception r5) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r4, "errorTips");
                Intrinsics.checkNotNullParameter(r5, "e");
                m.d("InviteService", "getInviteEnterToken error, code=%d, msg=%d", new Object[]{Integer.valueOf(r3), r4});
                this.a.onResult("");
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void onSuccess(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r3, "enterToken");
                this.a.onResult(r3);
            }
        }

        b(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.a
        public void f(@NotNull com.yy.appbase.common.e<String> r3) {
            Intrinsics.checkNotNullParameter(r3, "cb");
            a.Zh(this.d).x().H5(new C1704a(r3));
        }
    }

    public static final class c extends com.yy.hiyo.channel.base.bean.invite.a {
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.invite.a$c$a, reason: collision with other inner class name */
        public static final class C1705a implements y.e {
            final /* synthetic */ com.yy.appbase.common.e<String> a;

            C1705a(com.yy.appbase.common.e<String> r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void a(@NotNull String r2, int r3, @NotNull String r4, @NotNull Exception r5) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r4, "errorTips");
                Intrinsics.checkNotNullParameter(r5, "e");
                m.d("InviteService", "getInviteEnterToken error, code=%d, msg=%d", new Object[]{Integer.valueOf(r3), r4});
                this.a.onResult("");
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void onSuccess(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r3, "enterToken");
                this.a.onResult(r3);
            }
        }

        c(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.a
        public void f(@NotNull com.yy.appbase.common.e<String> r3) {
            Intrinsics.checkNotNullParameter(r3, "cb");
            a.Zh(this.d).x().H5(new C1705a(r3));
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.bean.invite.b {
        d() {
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.b
        public boolean a() {
            return true;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.b
        public boolean b() {
            return true;
        }
    }

    public static final class e extends com.yy.hiyo.channel.base.bean.invite.a {
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.invite.a$e$a, reason: collision with other inner class name */
        public static final class C1706a implements y.e {
            final /* synthetic */ com.yy.appbase.common.e<String> a;

            C1706a(com.yy.appbase.common.e<String> r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void a(@NotNull String r2, int r3, @NotNull String r4, @NotNull Exception r5) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r4, "errorTips");
                Intrinsics.checkNotNullParameter(r5, "e");
                m.d("InviteService", "getInviteEnterToken error, code=%d, msg=%d", new Object[]{Integer.valueOf(r3), r4});
                this.a.onResult("");
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void onSuccess(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "cid");
                Intrinsics.checkNotNullParameter(r3, "enterToken");
                this.a.onResult(r3);
            }
        }

        e(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.a
        public void f(@NotNull com.yy.appbase.common.e<String> r3) {
            Intrinsics.checkNotNullParameter(r3, "cb");
            a.Zh(this.d).x().H5(new C1706a(r3));
        }
    }

    public static final class f implements com.yy.hiyo.channel.component.invite.friend.b {
        f() {
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void U(long r1) {
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void V() {
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void W(int r1) {
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void X(long r1) {
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.component.invite.friend.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public /* synthetic */ void p() {
            com.yy.hiyo.channel.component.invite.friend.a.b(this);
        }
    }

    public static final class g implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.e b;
        final /* synthetic */ MyJoinChannelItem c;

        g(a r1, com.yy.hiyo.channel.component.invite.friend.behavior.e r2, MyJoinChannelItem r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @NotNull
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NotNull com.yy.hiyo.mvp.base.h r5) {
            Intrinsics.checkNotNullParameter(r5, "mvpContext");
            ArrayList r0 = new ArrayList();
            com.yy.hiyo.channel.component.invite.friend.f r1 = new com.yy.hiyo.channel.component.invite.friend.f(r5, a.Zh(this.a));
            this.b.h(a.Wh(this.a, this.c));
            r1.setFriendInviteBehavior(this.b);
            r1.setListCallback(a.ci(this.a));
            r1.setFriendDataProvider(a.bi(this.a));
            r0.add(new com.yy.hiyo.channel.component.invite.b.a(this.b.b(), r1));
            return r0;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @Nullable
        public com.yy.weight.tablayout.e b() {
            return null;
        }
    }

    public static final class h implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ a a;
        final /* synthetic */ ChannelActivityInviteBehavior b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ long f;

        h(a r1, ChannelActivityInviteBehavior r2, String r3, String r4, String r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @NotNull
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NotNull com.yy.hiyo.mvp.base.h r9) {
            Intrinsics.checkNotNullParameter(r9, "mvpContext");
            ArrayList r0 = new ArrayList();
            com.yy.hiyo.channel.component.invite.friend.f r1 = new com.yy.hiyo.channel.component.invite.friend.f(r9, a.Zh(this.a));
            this.b.h(a.Nh(this.a, this.c, this.d, this.e, this.f));
            r1.setFriendInviteBehavior(this.b);
            r1.setListCallback(a.ci(this.a));
            j r10 = a.bi(this.a);
            if (r10 == null) goto L5;
            r10.b = false;
        L6:
            r1.setFriendDataProvider(r10);
            r1.setPanelFrom(InvitePanelFrom.CHANNEL_ACTIVITY);
            r0.add(new com.yy.hiyo.channel.component.invite.b.a(this.b.b(), r1));
            return r0;
        L5:
            r10 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @Nullable
        public com.yy.weight.tablayout.e b() {
            return null;
        }
    }

    public static final class i implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.e b;

        i(a r1, com.yy.hiyo.channel.component.invite.friend.behavior.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @NotNull
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NotNull com.yy.hiyo.mvp.base.h r4) {
            Intrinsics.checkNotNullParameter(r4, "mvpContext");
            ArrayList r0 = new ArrayList();
            com.yy.hiyo.channel.component.invite.friend.f r1 = new com.yy.hiyo.channel.component.invite.friend.f(r4, a.Zh(this.a));
            this.b.h(a.Th(this.a));
            r1.setFriendInviteBehavior(this.b);
            r1.setListCallback(a.ci(this.a));
            j r5 = a.bi(this.a);
            if (r5 == null) goto L5;
            r5.b = false;
        L6:
            r1.setFriendDataProvider(r5);
            r0.add(new com.yy.hiyo.channel.component.invite.b.a(this.b.b(), r1));
            return r0;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @Nullable
        public com.yy.weight.tablayout.e b() {
            return null;
        }
    }

    static {
        h = new C1703a(null);
    }

    public a(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    private final com.yy.hiyo.channel.component.invite.friend.b Bi() {
        if (this.f != null) goto L6;
        this.f = new f();
    L6:
        return this.f;
    }

    private final void Hi(com.yy.hiyo.channel.component.invite.a r4, l.e r5, com.yy.hiyo.mvp.base.h r6, InvitePanelFrom r7) {
        if (ui() != null) goto L6;
        m.d("InviteService", "window is null", new Object[0]);
        return;
    L6:
        WeakReference<l> r0 = this.d;
        if (r0 == null) goto L11;
        Intrinsics.e(r0);
        if (r0.get() == null) goto L11;
        e0 r1 = ui().getPanelLayer();
        WeakReference<l> r2 = this.d;
        Intrinsics.e(r2);
        r1.jc(r2.get(), true);
    L11:
        com.yy.hiyo.channel.component.invite.b r3 = new com.yy.hiyo.channel.component.invite.b(r6, r4);
        r3.setPanelFrom(r7);
        r3.setListener(r5);
        ui().getPanelLayer().xc(r3, true);
        this.d = new WeakReference(r3);
    }

    static /* synthetic */ void Mi(a r0, com.yy.hiyo.channel.component.invite.a r1, l.e r2, com.yy.hiyo.mvp.base.h r3, InvitePanelFrom r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = InvitePanelFrom.NONE;
    L5:
        r0.Hi(r1, r2, r3, r4);
    }

    public static final /* synthetic */ InviteData Nh(a r0, String r1, String r2, String r3, long r4) {
        return r0.fi(r1, r2, r3, r4);
    }

    public static final /* synthetic */ InviteData Th(a r0) {
        return r0.hi();
    }

    public static final /* synthetic */ InviteData Wh(a r0, MyJoinChannelItem r1) {
        return r0.ki(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j Zh(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ j bi(a r0) {
        return r0.vi();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b ci(a r0) {
        return r0.Bi();
    }

    private final InviteData fi(String r4, String r5, String r6, long r7) {
        InviteData r0 = new InviteData();
        r0.a = Fi();
        r0.c = this.a.e();
        String r1 = si();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.d = r1;
        r0.a(this.a.R2().yf().mode);
        r0.b(this.a.R2().yf());
        r0.e = oi().baseInfo.roomAvatar;
        r0.z = this.a.t3().d4();
        r0.f = oi().baseInfo.roleCount;
        r0.g = com.yy.appbase.account.b.n();
        r0.h = oi().baseInfo.ownerUid;
        r0.k = oi().baseInfo.isSameCity;
        r0.l = oi().baseInfo.sameCityInfo;
        CInterregion r2 = oi().baseInfo.region;
        if (r2 == null) goto L8;
        String r3 = r2.region;
    L9:
        r0.m = r3;
        r0.n = oi().baseInfo.isFamily();
        r0.p = this.a.E3();
        r0.s = oi().baseInfo.source;
        com.yy.hiyo.channel.base.bean.invite.d r8 = r0.C;
        r8.e(r4);
        r8.h(r5);
        r8.f(r6);
        r8.g(r7);
        r0.j = new b(this);
        return r0;
    L8:
        r3 = null;
        goto L9
    }

    private final String gi(int r7, MyJoinChannelItem r8) {
        if (r7 != 2) goto L5;
        String r9 = oi().baseInfo.roomAvatar;
        String r0 = "channelDetailInfo.baseInfo.roomAvatar";
    L9:
        Intrinsics.checkNotNullExpressionValue(r9, r0);
    L11:
        if (p1.E(r9) == false) goto L13;
    L14:
        long r1 = r8.ownerUid;
        if (oi().baseInfo.showUid == 0) goto L17;
        r1 = oi().baseInfo.showUid;
    L17:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (r10.ver <= 0) goto L22;
        String r11 = r10.avatar;
        Intrinsics.checkNotNullExpressionValue(r11, "userInfo.avatar");
        return r11;
    L22:
        return r9;
    L13:
        if (Intrinsics.c("https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png", r9) == true) goto L14;
        return r9;
    L5:
        if (r7 == 3) goto L7;
        r9 = "";
        goto L11
    L7:
        r9 = r8.channelAvatar;
        r0 = "channelItem.channelAvatar";
        goto L9
    }

    private final InviteData hi() {
        InviteData r0 = new InviteData();
        r0.a = Fi();
        r0.c = this.a.e();
        String r1 = si();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.d = r1;
        r0.a(this.a.R2().yf().mode);
        r0.b(this.a.R2().yf());
        if (ChannelDefine.b(this.a.R2().yf().mode) == false) goto L12;
        String r2 = oi().baseInfo.avatar;
        if (r2.length() != 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == true) goto L12;
    L13:
        r0.e = r2;
        r0.z = this.a.t3().d4();
        r0.f = oi().baseInfo.roleCount;
        r0.g = com.yy.appbase.account.b.n();
        r0.h = oi().baseInfo.ownerUid;
        r0.k = oi().baseInfo.isSameCity;
        r0.l = oi().baseInfo.sameCityInfo;
        CInterregion r4 = oi().baseInfo.region;
        if (r4 == null) goto L16;
        String r5 = r4.region;
    L17:
        r0.m = r5;
        r0.n = oi().baseInfo.isFamily();
        r0.p = this.a.E3();
        r0.s = oi().baseInfo.source;
        r0.j = new e(this);
        return r0;
    L16:
        r5 = null;
        goto L17
    L10:
        r3 = false;
    L12:
        r2 = oi().baseInfo.roomAvatar;
        goto L13
    }

    private final InviteData ki(MyJoinChannelItem r6) {
        InviteData r0 = new InviteData();
        ChannelPluginData r1 = r6.mPluginData;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getPluginId();
    L6:
        r0.a = r3;
        r0.c = r6.cid;
        r0.d = r6.name;
        ChannelPluginData r4 = r6.mPluginData;
        if (r4 != null) goto L10;
        r4 = this.a.R2().yf();
    L10:
        r0.a(r4.mode);
        if (this.a == null) goto L15;
        ChannelPluginData r5 = r6.mPluginData;
        if (r5 == null) goto L15;
        r0.b(r5);
    L15:
        r0.e = gi(r0.q, r6);
        if (r0.q != 4) goto L24;
        eb.a r7 = eb.b;
        ChannelPluginData r8 = r6.mPluginData;
        if (r8 == null) goto L20;
        String r9 = r8.getPluginId();
    L21:
        if (r9 != null) goto L23;
        r9 = Fi();
    L23:
        r0.t = r7.a(r9);
        goto L24
    L20:
        r9 = null;
    L24:
        r0.z = r6.myRoleData.roleType;
        r0.f = oi().baseInfo.roleCount;
        r0.g = com.yy.appbase.account.b.n();
        r0.h = r6.ownerUid;
        r0.k = oi().baseInfo.isSameCity;
        r0.l = r6.sameCityInfo;
        CInterregion r10 = r6.region;
        if (r10 == null) goto L27;
        r2 = r10.region;
    L27:
        r0.m = r2;
        r0.n = r6.isFamily();
        r0.p = this.a.E3();
        r0.j = new c(this);
        r0.i = new d();
        r0.s = r6.source;
        return r0;
    L5:
        r3 = null;
        goto L6
    }

    private final DefaultWindow ui() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.appbase.service.h r1 = (com.yy.appbase.service.h) r0.U(com.yy.appbase.service.h.class);
        if (r1 == null) goto L11;
        com.yy.framework.service.h r2 = r1.mN();
        if (r2 == null) goto L11;
        com.yy.framework.core.ui.f r3 = r2.k2();
        if (r3 == null) goto L11;
        AbstractWindow r4 = r3.f();
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        return (DefaultWindow) r4;
    L11:
        r4 = null;
        goto L12
    }

    private final j vi() {
        if (this.g != null) goto L6;
        this.g = new j(this.a);
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.p0
    public void C7(@NotNull String r12, @NotNull String r13, @NotNull String r14, long r15) {
        Intrinsics.checkNotNullParameter(r12, "actId");
        Intrinsics.checkNotNullParameter(r13, "name");
        Intrinsics.checkNotNullParameter(r14, "coverUrl");
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r0 == null) goto L6;
        PageMvpContext r1 = PageMvpContext.k.c(r0);
        Hi(new h(this, new ChannelActivityInviteBehavior(r1, null), r12, r13, r14, r15), null, r1, InvitePanelFrom.CHANNEL_ACTIVITY);
        return;
    }

    @NotNull
    public final String Fi() {
        String r0 = this.a.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.curPluginData.pluginId");
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.p0
    public void N9(@NotNull com.yy.hiyo.mvp.base.h r10, @NotNull MyJoinChannelItem r11) {
        Intrinsics.checkNotNullParameter(r10, "mvpContext");
        Intrinsics.checkNotNullParameter(r11, "channelItem");
        Mi(this, new g(this, new com.yy.hiyo.channel.component.invite.friend.behavior.e(r10, null), r11), null, r10, null, 8, null);
    }

    @Override // com.yy.hiyo.channel.base.service.p0
    public void n9() {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r0 == null) goto L6;
        PageMvpContext r5 = PageMvpContext.k.c(r0);
        Mi(this, new i(this, new com.yy.hiyo.channel.component.invite.friend.behavior.e(r5, null)), null, r5, null, 8, null);
        return;
    }

    @NotNull
    public final ChannelDetailInfo oi() {
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ChannelDetailInfo();
    }

    @Nullable
    public final String si() {
        ChannelInfo r0 = oi().baseInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.name;
    }
}
