package com.yy.hiyo.channel.subpage.module.channelinfo;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerOuterLayerLayout;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.general.party.main.PartyModel;
import com.yy.hiyo.channel.subpage.databinding.h;
import com.yy.hiyo.proto.r;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DrawerChannelInfoLayer extends YYFrameLayout implements ChannelDrawerOuterLayerLayout.b {

    @NotNull
    private final String a;

    @Nullable
    private final ChannelDrawerContext b;

    @Nullable
    private final com.yy.hiyo.channel.component.channellist.g c;

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final h f;

    @Nullable
    private com.yy.hiyo.channel.module.selectgroup.data.a g;

    @Nullable
    private j h;
    private boolean i;

    @NotNull
    private final c j;

    public static final class a implements com.yy.appbase.common.e<com.yy.hiyo.channel.component.invite.online.data.h> {
        final /* synthetic */ DrawerChannelInfoLayer a;

        a(DrawerChannelInfoLayer r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.channel.component.invite.online.data.h r4) {
            ChannelDrawerContext r0 = this.a.getDrawerContext();
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            r1 = false;
        L8:
            if (r1 == false) goto L10;
            return;
        L10:
            DrawerChannelInfoLayer.xc(this.a, r4);
            return;
        L5:
            if (r0.isDestroy() != true) goto L7;
            goto L7
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(com.yy.hiyo.channel.component.invite.online.data.h r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements d1.k {
        final /* synthetic */ DrawerChannelInfoLayer a;

        b(DrawerChannelInfoLayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r2) {
            DrawerChannelInfoLayer.uc(this.a).c.setJoinVisible(false);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r2, @Nullable String r3, @Nullable ChannelUser r4) {
            DrawerChannelInfoLayer.uc(this.a).c.setJoinVisible(false);
            n.a.a((n) ServiceManagerProxy.getService(n.class), true, null, 2, null);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r2) {
            DrawerChannelInfoLayer.uc(this.a).c.setJoinVisible(false);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r2) {
            DrawerChannelInfoLayer.uc(this.a).c.setJoinVisible(false);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r2) {
            DrawerChannelInfoLayer.uc(this.a).c.setJoinEnable(false);
        }
    }

    @SourceDebugExtension
    public static final class c implements y.c {
        final /* synthetic */ DrawerChannelInfoLayer a;

        public static final class a extends com.yy.appbase.callback.a<q> {
            final /* synthetic */ DrawerChannelInfoLayer a;

            a(DrawerChannelInfoLayer r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
                a((q) r1, r2);
            }

            public void a(@NotNull q r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r4, "ext");
                ChannelDrawerContext r5 = this.a.getDrawerContext();
                boolean r0 = false;
                if (r5 != null) goto L5;
            L7:
                if (r0 == false) goto L9;
                return;
            L9:
                DrawerChannelInfoLayer.uc(this.a).c.setJoinVisible(!r3.b());
                return;
            L5:
                if (r5.isDestroy() != true) goto L7;
                r0 = true;
                goto L7
            }
        }

        public static final class b extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
            final /* synthetic */ DrawerChannelInfoLayer a;

            b(DrawerChannelInfoLayer r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
                a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
            }

            public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r4, "ext");
                ChannelDrawerContext r5 = this.a.getDrawerContext();
                boolean r0 = true;
                if (r5 != null) goto L5;
            L7:
                r0 = false;
            L8:
                if (r0 == false) goto L10;
                return;
            L10:
                DrawerChannelInfoLayer.uc(this.a).c.setLevel(r3.e());
                DrawerChannelInfoLayer.uc(this.a).c.setBadge(r3);
                return;
            L5:
                if (r5.isDestroy() != true) goto L7;
                goto L7
            }
        }

        c(DrawerChannelInfoLayer r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(DrawerChannelInfoLayer r0, View r1) {
            d(r0, r1);
        }

        private static final void d(DrawerChannelInfoLayer r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            DrawerChannelInfoLayer.Ac(r0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r10, @Nullable ChannelDetailInfo r11) {
            ChannelDrawerContext r0 = this.a.getDrawerContext();
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            r1 = false;
        L8:
            if (r1 == false) goto L10;
            return;
        L10:
            StringBuilder r2 = new StringBuilder();
            r2.append("requestChannelData: ");
            String r3 = null;
            if (r11 == null) goto L13;
            ChannelInfo r4 = r11.baseInfo;
        L14:
            r2.append(com.yy.base.utils.json.a.o(r4));
            m.l("DrawerChannelInfoLayer", r2.toString(), new Object[0]);
            if (r11 == null) goto L39;
            final DrawerChannelInfoLayer r5 = this.a;
            if (r11.baseInfo.whetherHideChannel == false) goto L19;
            k.E(r5);
            return;
        L19:
            com.yy.hiyo.channel.module.selectgroup.data.a r6 = new com.yy.hiyo.channel.module.selectgroup.data.a();
            r6.a(r11);
            DrawerChannelInfoLayer.Cc(r5, r6);
            c0 r7 = ServiceManagerProxy.d();
            if (r7 == null) goto L24;
            l r8 = (l) r7.U(l.class);
            if (r8 == null) goto L24;
            j r9 = r8.tm(r5.getPid());
        L25:
            DrawerChannelInfoLayer.Bc(r5, r9);
            if (r11.baseInfo.isFamily() == false) goto L33;
            FamilyModuleView r12 = DrawerChannelInfoLayer.uc(r5).c;
            Intrinsics.checkNotNullExpressionValue(r12, "binding.familyView");
            k.Y(r12);
            GroupModuleView r13 = DrawerChannelInfoLayer.uc(r5).d;
            Intrinsics.checkNotNullExpressionValue(r13, "binding.groupView");
            k.E(r13);
            DrawerChannelInfoLayer.uc(r5).f.setText(x0.k(R.string.drawer_family_title));
            FamilyModuleView r14 = DrawerChannelInfoLayer.uc(r5).c;
            String r15 = r11.baseInfo.name;
            Intrinsics.checkNotNullExpressionValue(r15, "baseInfo.name");
            r14.setName(r15);
            FamilyModuleView r16 = DrawerChannelInfoLayer.uc(r5).c;
            String r17 = r11.baseInfo.avatar;
            Intrinsics.checkNotNullExpressionValue(r17, "baseInfo.avatar");
            r16.setCover(r17);
            FamilyModuleView r18 = DrawerChannelInfoLayer.uc(r5).c;
            ChannelInfo r19 = r11.baseInfo;
            r18.r3((int) r19.roleCount, (int) r19.roleLimit);
            FamilyModuleView r20 = DrawerChannelInfoLayer.uc(r5).c;
            GroupChatClassificationData r21 = r6.g();
            if (r21 == null) goto L31;
            String r22 = r21.getName();
            if (r22 == null) goto L31;
        L32:
            r20.setCategory(r22);
            ((n) ServiceManagerProxy.getService(n.class)).YD(false, new a(r5));
            n r110 = (n) ServiceManagerProxy.getService(n.class);
            String r111 = r11.baseInfo.getChannelId();
            Intrinsics.checkNotNullExpressionValue(r111, "baseInfo.channelId");
            r110.H0(r111, new b(r5));
            DrawerChannelInfoLayer.uc(r5).c.setJoinClickListener(new e(r5));
        L34:
            DrawerChannelInfoLayer.qc(r5);
            com.yy.hiyo.channel.component.channellist.d r112 = com.yy.hiyo.channel.component.channellist.d.a;
            com.yy.hiyo.channel.module.selectgroup.data.a r113 = DrawerChannelInfoLayer.wc(r5);
            if (r113 == null) goto L37;
            r3 = r113.c();
        L37:
            r112.i(r3);
            return;
        L31:
            r22 = "";
            goto L32
        L33:
            FamilyModuleView r114 = DrawerChannelInfoLayer.uc(r5).c;
            Intrinsics.checkNotNullExpressionValue(r114, "binding.familyView");
            k.E(r114);
            GroupModuleView r115 = DrawerChannelInfoLayer.uc(r5).d;
            Intrinsics.checkNotNullExpressionValue(r115, "binding.groupView");
            k.Y(r115);
            DrawerChannelInfoLayer.uc(r5).f.setText(x0.k(R.string.drawer_party_channel_info_title));
            GroupModuleView r116 = DrawerChannelInfoLayer.uc(r5).d;
            String r23 = r11.baseInfo.name;
            Intrinsics.checkNotNullExpressionValue(r23, "baseInfo.name");
            r116.setName(r23);
            GroupModuleView r117 = DrawerChannelInfoLayer.uc(r5).d;
            String r24 = r11.baseInfo.avatar;
            Intrinsics.checkNotNullExpressionValue(r24, "baseInfo.avatar");
            r117.setCover(r24);
            DrawerChannelInfoLayer.uc(r5).d.setMember((int) r11.baseInfo.roleCount);
        L24:
            r9 = null;
            goto L25
        L39:
            return;
        L13:
            r4 = null;
            goto L14
        L5:
            if (r0.isDestroy() != true) goto L7;
            goto L7
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ ChannelDrawerContext a;
        final /* synthetic */ com.yy.base.callback.a<Object> b;

        d(ChannelDrawerContext r1, com.yy.base.callback.a<Object> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "sidebar_enter_group_confirm_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", this.a.g().e()));
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.b.onResponse("");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "sidebar_group_confirm_check_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", this.a.g().e()));
        }
    }

    public DrawerChannelInfoLayer(@NotNull String r3, @Nullable ChannelDrawerContext r4, @Nullable com.yy.hiyo.channel.component.channellist.g r5, @NotNull Function0<Unit> r6, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r3, "pid");
        Intrinsics.checkNotNullParameter(r6, "mGuideClick");
        if (r4 == null) goto L5;
        Context r1 = r4.getContext();
    L6:
        super(r1, r7, r8);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L9
        h r11 = h.c(r10, this, true);     // Catch: Exception -> L9
    L11:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…nfoLayerBinding::inflate)");
        this.f = r11;
        this.j = new c(this);
        setBackgroundColor(-1);
        r11.c.setOnClickListener(new com.yy.hiyo.channel.subpage.module.channelinfo.a(this));
        r11.d.setOnClickListener(new com.yy.hiyo.channel.subpage.module.channelinfo.b(this));
        Yc();
        Jc();
        return;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = h.c(r12, this, true);
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    public /* synthetic */ DrawerChannelInfoLayer(String r8, ChannelDrawerContext r9, com.yy.hiyo.channel.component.channellist.g r10, Function0 r11, AttributeSet r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r12 = null;
    L5:
        AttributeSet r5 = r12;
        if ((r14 & 32) == 0) goto L8;
        int r6 = 0;
    L9:
        this(r8, r9, r10, r11, r5, r6);
        return;
    L8:
        r6 = r13;
        goto L9
    }

    public static final /* synthetic */ void Ac(DrawerChannelInfoLayer r0) {
        r0.Kc();
    }

    public static final /* synthetic */ void Bc(DrawerChannelInfoLayer r0, j r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Cc(DrawerChannelInfoLayer r0, com.yy.hiyo.channel.module.selectgroup.data.a r1) {
        r0.g = r1;
    }

    private final void Ec(com.yy.hiyo.channel.module.selectgroup.data.a r8, boolean r9) {
        ChannelDrawerContext r1 = this.b;
        String r2 = null;
        if (r1 == null) goto L9;
        j r3 = r1.g();
        if (r3 == null) goto L9;
        y r4 = r3.x();
        if (r4 == null) goto L9;
        ChannelDetailInfo r5 = r4.a1();
    L10:
        EntryInfo r6 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", "1");
        if (r5 != null) goto L13;
    L18:
        EnterParam.b r7 = EnterParam.of(r8.c()).Z(28).a0(r6);
    L19:
        EnterParam r10 = r7.m0(r8.f()).l0(r9).V();
        if (r10 == null) goto L23;
        r10.joinMemberFrom = "59";
    L23:
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.f;
        r11.obj = r10;
        v.r().v(r11);
        if (r9 == false) goto L26;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I5();
        return;
    L26:
        l r12 = (l) ServiceManagerProxy.getService(l.class);
        ChannelDrawerContext r13 = this.b;
        if (r13 == null) goto L29;
        String r14 = r13.h();
    L30:
        j r15 = r12.tm(r14);
        if (r15 == null) goto L37;
        com.yy.hiyo.channel.base.service.plugin.a r16 = r15.R2();
        if (r16 == null) goto L37;
        ChannelPluginData r17 = r16.yf();
        if (r17 == null) goto L37;
        String r18 = r17.getPluginId();
    L38:
        j r19 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.a);
        if (r19 == null) goto L47;
        y r20 = r19.x();
        if (r20 == null) goto L47;
        ChannelDetailInfo r21 = r20.a1();
        if (r21 == null) goto L47;
        ChannelInfo r22 = r21.baseInfo;
        if (r22 == null) goto L47;
        Boolean r23 = Boolean.valueOf(r22.isFamily());
    L48:
        boolean r24 = com.yy.appbase.extension.a.a(r23);
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        ChannelDrawerContext r25 = this.b;
        if (r25 == null) goto L51;
        String r26 = r25.h();
    L52:
        j r27 = r0.tm(r26);
        if (r27 == null) goto L61;
        y r28 = r27.x();
        if (r28 == null) goto L61;
        ChannelDetailInfo r29 = r28.a1();
        if (r29 == null) goto L61;
        ChannelInfo r30 = r29.baseInfo;
        if (r30 == null) goto L61;
        Boolean r31 = Boolean.valueOf(r30.isFamily());
    L62:
        boolean r32 = com.yy.appbase.extension.a.a(r31);
        com.yy.hiyo.channel.cbase.channelhiido.a r33 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        ChannelDrawerContext r34 = this.b;
        if (r34 == null) goto L65;
        r2 = r34.h();
    L65:
        r33.H5(r2, r18, r24, r32);
        return;
    L61:
        r31 = null;
        goto L62
    L51:
        r26 = null;
    L47:
        r23 = null;
    L37:
        r18 = null;
        goto L38
    L29:
        r14 = null;
        goto L30
    L13:
        if (p1.k(r5.baseInfo.getParentId(), r8.c()) == false) goto L18;
        com.yy.hiyo.channel.component.channellist.g r35 = this.c;
        if (r35 == null) goto L17;
        r35.db();
    L17:
        r7 = EnterParam.of(r8.c()).Z(28).a0(r6).o0("subChannelId", r5.baseInfo.getChannelId());
    L9:
        r5 = null;
        goto L10
    }

    private final void Fc() {
        j r0 = this.h;
        if (r0 == null) goto L6;
        PartyModel.a.b(r0, new a(this));
        return;
    }

    private final void Ic(com.yy.hiyo.channel.component.invite.online.data.h r7) {
        List r0 = new ArrayList();
        Long r1 = null;
        if (r7 == null) goto L5;
        List<com.yy.hiyo.channel.component.invite.base.b> r2 = r7.c();
    L7:
        if (r2 == null) goto L19;
        List<com.yy.hiyo.channel.component.invite.base.b> r3 = r7.c();
        Intrinsics.checkNotNullExpressionValue(r3, "data.partyList");
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L19;
        com.yy.hiyo.channel.component.invite.base.b r5 = (com.yy.hiyo.channel.component.invite.base.b) r4.next();
        if (r5 == null) goto L14;
        UserInfoKS r6 = r5.c;
    L15:
        if (r6 == null) goto L10;
        if (TextUtils.isEmpty(r5.c.avatar) == true) goto L10;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r0.add(r5);
        goto L10
    L14:
        r6 = null;
    L19:
        if (r7 == null) goto L21;
        List<com.yy.hiyo.channel.component.invite.base.b> r8 = r7.a();
    L22:
        if (r8 == null) goto L35;
        List<com.yy.hiyo.channel.component.invite.base.b> r9 = r7.a();
        Intrinsics.checkNotNullExpressionValue(r9, "data.onlineList");
        Iterator<T> r10 = r9.iterator();
    L25:
        if (r10.hasNext() == false) goto L35;
        com.yy.hiyo.channel.component.invite.base.b r11 = (com.yy.hiyo.channel.component.invite.base.b) r10.next();
        if (r11 == null) goto L29;
        UserInfoKS r12 = r11.c;
    L30:
        if (r12 == null) goto L25;
        if (TextUtils.isEmpty(r11.c.avatar) == true) goto L25;
        Intrinsics.checkNotNullExpressionValue(r11, "it");
        r0.add(r11);
        goto L25
    L29:
        r12 = null;
    L35:
        if (r0.size() <= 5) goto L37;
        r0 = r0.subList(0, 5);
    L37:
        ArrayList r13 = new ArrayList();
        if (CommonExtensionsKt.o(Integer.valueOf(r0.size())) <= 0) goto L67;
        Iterator r14 = r0.iterator();
    L41:
        if (r14.hasNext() == false) goto L43;
        String r15 = ((com.yy.hiyo.channel.component.invite.base.b) r14.next()).c.avatar;
        Intrinsics.checkNotNullExpressionValue(r15, "it.userInfo.avatar");
        r13.add(r15);
        goto L41
    L43:
        if (r7 == null) goto L47;
        r.d r16 = r7.b();
        if (r16 == null) goto L47;
        r1 = Long.valueOf(r16.d);
    L47:
        long r17 = CommonExtensionsKt.p(r1);
        if (r17 <= 0) goto L50;
        this.f.c.setOnlineCount(r17);
    L50:
        this.f.c.setOnlineAvatar(r13);
        return;
    L67:
        return;
    L21:
        r8 = null;
        goto L22
    L5:
        r2 = null;
        goto L7
    }

    private final void Jc() {
        FamilyBannerView r0 = this.f.b;
        ChannelDrawerContext r1 = this.b;
        if (r1 == null) goto L5;
        String r2 = r1.h();
    L6:
        r0.setChannelId(r2);
        ((n) ServiceManagerProxy.getService(n.class)).Px(new DrawerChannelInfoLayer$inflateFamilyBanners$1(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void Kc() {
        j r0 = this.h;
        if (r0 == null) goto L10;
        j r1 = ((l) ServiceManagerProxy.getService(l.class)).tm(r0.e());
        if (r1 == null) goto L11;
        d1 r2 = r1.t3();
        if (r2 == null) goto L12;
        r2.i2("0", "", "", new b(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void Tc(final com.yy.hiyo.channel.module.selectgroup.data.a r6, final boolean r7) {
        boolean r1 = false;
        m.l("DrawerChannelInfoLayer", "openChannel itemData: " + r6, new Object[0]);
        final ChannelDrawerContext r0 = this.b;
        if (r0 == null) goto L46;
        ChannelPluginData r2 = r0.g().R2().yf();
        y r3 = r0.g().x();
        if (r3 == null) goto L13;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L13;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L13;
        if (r5.isGroupParty() != true) goto L13;
        r1 = true;
    L13:
        if (r1 == false) goto L15;
    L16:
        if (r1 == true) goto L18;
    L27:
        if (r2.mode != 15) goto L44;
        if (r1 == false) goto L30;
    L31:
        if (r1 == false) goto L35;
        if (r0.g().t3().N() == false) goto L35;
    L37:
        if (r0.g().t3().S1() == false) goto L39;
    L42:
        int r8 = R.string.tips_multivideo_owner_leave_room;
    L43:
        String r9 = x0.k(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "showStr");
        com.yy.base.callback.a<Object> r10 = new com.yy.hiyo.channel.subpage.module.channelinfo.d(r0, this, r6, r7);
    L24:
        ad(r9, r10);
        return;
    L39:
        if (r0.g().t3().N() == true) goto L42;
        r8 = R.string.tips_multivideo_on_video_leave_room;
    L35:
        if (r0.g().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L44;
    L30:
        if (r0.g().t3().S1() == true) goto L37;
    L44:
        Ec(r6, r7);
        return;
    L18:
        if (r0.g().t3().N() == false) goto L27;
    L20:
        if (r2.mode != 14) goto L27;
        if (r2.isVideoMode() == false) goto L27;
        r9 = x0.k(R.string.tips_radio_video_back_dialog);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_radio_video_back_dialog)");
        r10 = new com.yy.hiyo.channel.subpage.module.channelinfo.c(r0, this, r6, r7);
        goto L24
    L15:
        if (r0.g().t3().S1() == true) goto L20;
    }

    private static final void Uc(ChannelDrawerContext r2, DrawerChannelInfoLayer r3, com.yy.hiyo.channel.module.selectgroup.data.a r4, boolean r5, Object r6) {
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$itemData");
        v.r().d(com.yy.appbase.a.d.g, -1, -1, r2.g().e());
        r3.Ec(r4, r5);
    }

    private static final void Vc(ChannelDrawerContext r2, DrawerChannelInfoLayer r3, com.yy.hiyo.channel.module.selectgroup.data.a r4, boolean r5, Object r6) {
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$itemData");
        v.r().d(com.yy.appbase.a.d.g, -1, -1, r2.g().e());
        r3.Ec(r4, r5);
    }

    private final void Yc() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L13;
        j r2 = r1.tm(this.a);
        if (r2 == null) goto L14;
        y r3 = r2.x();
        if (r3 == null) goto L15;
        r3.zb(this.j);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void ad(String r10, com.yy.base.callback.a<Object> r11) {
        ChannelDrawerContext r0 = this.b;
        if (r0 == null) goto L6;
        new com.yy.framework.core.ui.dialog.frame.h(r0.getContext()).x(new f0(r10, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, new d(r0, r11)));
        return;
    }

    public static /* synthetic */ void gc(DrawerChannelInfoLayer r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void hc(ChannelDrawerContext r0, DrawerChannelInfoLayer r1, com.yy.hiyo.channel.module.selectgroup.data.a r2, boolean r3, Object r4) {
        Vc(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void jc(ChannelDrawerContext r0, DrawerChannelInfoLayer r1, com.yy.hiyo.channel.module.selectgroup.data.a r2, boolean r3, Object r4) {
        Uc(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void lc(DrawerChannelInfoLayer r0, View r1) {
        mc(r0, r1);
    }

    private static final void mc(DrawerChannelInfoLayer r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.selectgroup.data.a r4 = r2.g;
        if (r4 == null) goto L6;
        r2.Tc(r4, false);
        com.yy.hiyo.channel.component.channellist.d.a.j(r4.c(), true, r4.c());
        return;
    }

    private static final void pc(DrawerChannelInfoLayer r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.selectgroup.data.a r4 = r2.g;
        if (r4 == null) goto L6;
        r2.Tc(r4, false);
        com.yy.hiyo.channel.component.channellist.d.a.j(r4.c(), false, null);
        return;
    }

    public static final /* synthetic */ void qc(DrawerChannelInfoLayer r0) {
        r0.Fc();
    }

    public static final /* synthetic */ h uc(DrawerChannelInfoLayer r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.selectgroup.data.a wc(DrawerChannelInfoLayer r0) {
        return r0.g;
    }

    public static final /* synthetic */ void xc(DrawerChannelInfoLayer r0, com.yy.hiyo.channel.component.invite.online.data.h r1) {
        r0.Ic(r1);
    }

    public void Mc() {
        ChannelDrawerOuterLayerLayout.b.a.a(this);
        this.i = true;
    }

    public void Nc() {
        ChannelDrawerOuterLayerLayout.b.a.b(this);
        this.i = false;
    }

    public final void Oc() {
    }

    public final void Sc() {
        Yc();
    }

    @Nullable
    public final ChannelDrawerContext getDrawerContext() {
        return this.b;
    }

    @NotNull
    public final String getPid() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Oc();
    }

    public final void setTargetFamilyBannerIds(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
        this.f.b.setTargetBannerIds(r2);
    }
}
