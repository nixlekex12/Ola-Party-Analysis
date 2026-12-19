package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.page.h2;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ManageIdentifyWindow;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class l0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.s {

    @Nullable
    private ManageIdentifyWindow a;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j b;
    private int c;

    @Nullable
    private GroupSettingViewModel d;
    private int f;
    private long g;

    @NotNull
    private String h;
    private int i;
    private boolean j;

    public static final class a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ l0 a;

        a(l0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            GroupSettingViewModel r0 = l0.AO(this.a);
            if (r0 == null) goto L9;
            ChannelDetailInfo r1 = r0.z(null);
            if (r1 == null) goto L9;
            ChannelInfo r2 = r1.baseInfo;
            if (r2 == null) goto L9;
            long r3 = r2.ownerUid;
        L10:
            ManageIdentifyWindow r5 = l0.xO(this.a);
            if (r5 == null) goto L16;
            h2 r6 = r5.getPage();
            if (r6 == null) goto L17;
            r6.Mc(r4.get(Long.valueOf(r3)));
            return;
        L17:
            return;
        L16:
            return;
        L9:
            r3 = 0;
            goto L10
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if ((!r2.isEmpty()) == false) goto L14;
            boolean r4 = l0.BO(this.a);
            ChannelUser r0 = r2.get(0).c().a();
            if (r0 == null) goto L8;
            r0.isShowChannelNick = r4;
        L8:
            ManageIdentifyWindow r5 = l0.xO(this.a);
            if (r5 == null) goto L15;
            h2 r6 = r5.getPage();
            if (r6 == null) goto L16;
            r6.Jc(r2.get(0));
            return;
        L16:
            return;
        L15:
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ l0 a;

        b(l0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            ManageIdentifyWindow r0 = l0.xO(this.a);
            if (r0 == null) goto L8;
            h2 r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.Oc(r2);
            return;
        L9:
            return;
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r10, long r11) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            boolean r1 = l0.BO(this.a);
            l0 r2 = this.a;
            Iterator<T> r3 = r10.iterator();
        L3:
            Boolean r5 = null;
            if (r3.hasNext() == false) goto L40;
            com.yy.hiyo.channel.component.setting.data.i r4 = (com.yy.hiyo.channel.component.setting.data.i) r3.next();
            ChannelUser r6 = r4.c().a();
            if (r6 == null) goto L10;
            r6.isShowChannelNick = r1;
        L10:
            if (r4.c().a() == null) goto L3;
            com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r7 == null) goto L18;
            com.yy.hiyo.channel.base.service.j r8 = r7.tm(l0.uO(r2));
            if (r8 == null) goto L18;
            com.yy.hiyo.channel.base.service.s r9 = r8.V2();
            if (r9 == null) goto L18;
            String r12 = l0.uO(r2);
            ChannelUser r13 = r4.c().a();
            Intrinsics.e(r13);
            String r14 = r9.xM(r12, r13.title);
        L20:
            if (com.yy.base.utils.r.e(r14) == true) goto L3;
            ChannelUser r15 = r4.c().a();
            if (r15 == null) goto L25;
            r15.channelTitleName = r14;
        L25:
            com.yy.hiyo.channel.base.l r16 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r16 == null) goto L28;
            com.yy.hiyo.channel.base.service.j r17 = r16.tm(l0.uO(r2));
        L29:
            if (r17 == null) goto L3;
            com.yy.hiyo.channel.base.service.s r18 = r17.V2();
            ChannelUser r19 = r4.c().a();
            Intrinsics.e(r19);
            String r20 = r18.xG(r19.title);
            ChannelUser r21 = r4.c().a();
            Intrinsics.e(r21);
            r21.channelTitleBg = r20;
            com.yy.hiyo.channel.base.l r22 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r22 == null) goto L37;
            com.yy.hiyo.channel.base.service.j r23 = r22.tm(l0.uO(r2));
            if (r23 == null) goto L37;
            com.yy.hiyo.channel.base.service.o r24 = r23.r3();
            if (r24 == null) goto L37;
            r5 = r24.I3(l0.uO(r2));
        L37:
            if (r5 == null) goto L3;
            ChannelUser r25 = r4.c().a();
            Intrinsics.e(r25);
            r25.isShowChannelTitle = r5.booleanValue();
            goto L3
        L28:
            r17 = null;
        L18:
            r14 = null;
            goto L20
        L40:
            if (l0.zO(this.a) != 0) goto L56;
            l0.DO(this.a, (int) r11);
            l0 r0 = this.a;
            l0.EO(r0, l0.zO(r0) + r10.size());
            ArrayList r26 = new ArrayList();
            if (l0.yO(this.a) == 15) goto L50;
            GroupSettingViewModel r27 = l0.AO(this.a);
            boolean r28 = true;
            if (r27 != null) goto L46;
        L48:
            r28 = false;
        L49:
            if (r28 == true) goto L50;
        L51:
            r26.addAll(r10);
            ManageIdentifyWindow r110 = l0.xO(this.a);
            if (r110 == null) goto L62;
            h2 r111 = r110.getPage();
            if (r111 == null) goto L62;
            l0 r29 = this.a;
            r111.setData(r26);
            r111.Fc(l0.vO(r29), l0.CO(r29));
        L62:
            if (l0.zO(this.a) < r11) goto L80;
            ManageIdentifyWindow r112 = l0.xO(this.a);
            if (r112 == null) goto L81;
            h2 r113 = r112.getPage();
            if (r113 == null) goto L82;
            r113.wc();
            return;
        L82:
            return;
        L81:
            return;
        L80:
            return;
        L46:
            if (r27.K() != true) goto L48;
        L50:
            String r30 = x0.k(R.string.title_channel_add_new_master);
            Intrinsics.checkNotNullExpressionValue(r30, "getString(R.string.title_channel_add_new_master)");
            r26.add(new com.yy.hiyo.channel.component.setting.data.b(r30, false, 2, null));
            goto L51
        L56:
            l0 r31 = this.a;
            l0.EO(r31, l0.zO(r31) + r10.size());
            ManageIdentifyWindow r32 = l0.xO(this.a);
            if (r32 == null) goto L62;
            h2 r33 = r32.getPage();
            if (r33 == null) goto L62;
            r33.Bc(r10);
            goto L62
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ l0 a;

        c(l0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            if (r5 == null) goto L13;
            l0 r6 = this.a;
            ManageIdentifyWindow r0 = l0.xO(r6);
            if (r0 == null) goto L14;
            h2 r1 = r0.getPage();
            if (r1 == null) goto L15;
            ChannelInfo r7 = r5.baseInfo;
            if (r7 == null) goto L10;
            long r2 = r7.masterLimit;
        L11:
            l0.FO(r6, r2);
            r1.Fc(l0.vO(r6), l0.CO(r6));
            return;
        L10:
            r2 = 0;
            goto L11
        L15:
            return;
        L14:
            return;
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ l0 a;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i b;
        final /* synthetic */ int c;

        public static final class a implements GroupSettingViewModel.b {
            final /* synthetic */ l0 a;
            final /* synthetic */ int b;

            a(l0 r1, int r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void b(long r1, @Nullable String r3) {
                GroupSettingViewModel.b.a.a(this, r1, r3);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void d(@Nullable String r3, long r4, boolean r6) {
                ManageIdentifyWindow r5 = l0.xO(this.a);
                if (r5 == null) goto L13;
                h2 r7 = r5.getPage();
                if (r7 == null) goto L13;
                int r8 = this.b;
                l0 r9 = this.a;
                r7.Cc(r8);
                if (l0.vO(r9) < 1) goto L9;
                int r10 = l0.vO(r9) - 1;
            L10:
                l0.DO(r9, r10);
                r7.Fc(r10, l0.CO(r9));
                if (r10 != 0) goto L13;
                l0.tO(r9, false);
                goto L13
            L9:
                r10 = 0;
            L13:
                ToastUtils.q(l0.wO(this.a), x0.k(R.string.tips_channel_remove_master_success), 0);
            }
        }

        d(l0 r1, com.yy.hiyo.channel.component.setting.data.i r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            GroupSettingViewModel r0 = l0.AO(this.a);
            boolean r1 = false;
            if (r0 != null) goto L5;
        L7:
            if (r1 == false) goto L9;
            int r7 = 5;
        L10:
            GroupSettingViewModel r3 = l0.AO(this.a);
            if (r3 == null) goto L17;
            Context r4 = l0.wO(this.a);
            Intrinsics.checkNotNullExpressionValue(r4, "mContext");
            ChannelUser r2 = this.b.c().a();
            if (r2 == null) goto L15;
            long r5 = r2.uid;
        L16:
            String r8 = x0.k(R.string.tips_channel_remove_master_failed);
            Intrinsics.checkNotNullExpressionValue(r8, "getString(R\n            …nel_remove_master_failed)");
            GroupSettingViewModel.U(r3, r4, r5, r7, r8, true, new a(this.a, this.c), null, 64, null);
            goto L17
        L15:
            r5 = -1;
        L17:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.L0("2");
            return;
        L9:
            r7 = 1;
            goto L10
        L5:
            if (r0.G() != true) goto L7;
            r1 = true;
            goto L7
        }
    }

    public static final class e implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> {
        final /* synthetic */ l0 a;

        e(l0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.setting.data.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable com.yy.hiyo.channel.component.setting.data.i r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L14;
            l0 r6 = this.a;
            ChannelUser r0 = r4.c().a();
            if (r0 == null) goto L8;
            r0.roleType = 10;
        L8:
            l0.DO(r6, l0.vO(r6) + 1);
            ManageIdentifyWindow r1 = l0.xO(r6);
            if (r1 == null) goto L15;
            h2 r2 = r1.getPage();
            if (r2 == null) goto L16;
            r2.Ac(r4);
            r2.Fc(l0.vO(r6), l0.CO(r6));
            return;
        L16:
            return;
        L15:
            return;
        }
    }

    public static final class f implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ l0 a;
        final /* synthetic */ String b;

        f(l0 r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            List<com.yy.hiyo.channel.component.setting.data.i> r4 = this.a.MO(r2, this.b);
            l0.GO(this.a, false);
            ManageIdentifyWindow r5 = l0.xO(this.a);
            if (r5 == null) goto L8;
            h2 r6 = r5.getPage();
            if (r6 == null) goto L8;
            r6.setChannelStaticViewVisible(8);
        L8:
            if (r4.isEmpty() == false) goto L19;
            ManageIdentifyWindow r7 = l0.xO(this.a);
            if (r7 == null) goto L14;
            h2 r8 = r7.getPage();
            if (r8 == null) goto L14;
            r8.uc();
        L14:
            ManageIdentifyWindow r9 = l0.xO(this.a);
            if (r9 == null) goto L24;
            h2 r10 = r9.getPage();
            if (r10 == null) goto L24;
            r10.Ic(x0.k(R.string.no_search_result), 0);
        L24:
            ManageIdentifyWindow r11 = l0.xO(this.a);
            if (r11 == null) goto L30;
            h2 r12 = r11.getPage();
            if (r12 == null) goto L31;
            r12.wc();
            return;
        L31:
            return;
        L30:
            return;
        L19:
            ManageIdentifyWindow r13 = l0.xO(this.a);
            if (r13 == null) goto L24;
            h2 r14 = r13.getPage();
            if (r14 == null) goto L24;
            r14.setData(r4);
            goto L24
        }
    }

    public l0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.h = "";
        this.i = -1;
        this.j = true;
    }

    public static final /* synthetic */ GroupSettingViewModel AO(l0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean BO(l0 r0) {
        return r0.KO();
    }

    public static final /* synthetic */ long CO(l0 r2) {
        return r2.g;
    }

    public static final /* synthetic */ void DO(l0 r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void EO(l0 r0, int r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void FO(l0 r0, long r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void GO(l0 r0, boolean r1) {
        r0.NO(r1);
    }

    private final void HO(boolean r2) {
        ManageIdentifyWindow r0 = this.a;
        if (r0 == null) goto L11;
        h2 r1 = r0.getPage();
        if (r1 == null) goto L12;
        if (r2 == false) goto L8;
        int r3 = 4;
    L9:
        r1.setPermissionVisibility(r3);
        r1.pc();
        return;
    L8:
        r3 = 0;
        goto L9
    L12:
        return;
    }

    private final void IO() {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(15, 1, 0, true, new a(this));
        return;
    }

    private final void JO(int r7) {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(r7, 20, this.c, true, new b(this));
        return;
    }

    private final boolean KO() {
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L31;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.h);
        if (r2 == null) goto L31;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L31;
        ChannelDetailInfo r4 = r3.a1();
        com.yy.hiyo.channel.base.service.o r5 = null;
        if (r4 == null) goto L14;
        ChannelInfo r6 = r4.baseInfo;
        if (r6 == null) goto L14;
        Boolean r7 = Boolean.valueOf(r6.isTopChannel());
    L16:
        if (Intrinsics.c(r7, Boolean.FALSE) == false) goto L18;
        return false;
    L18:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L24;
        com.yy.hiyo.channel.base.service.j r8 = r0.tm(this.h);
        if (r8 == null) goto L24;
        r5 = r8.r3();
    L24:
        if (r5 != null) goto L26;
        return true;
    L26:
        Boolean r9 = r5.o6(this.h);
        if (r9 != null) goto L30;
        return true;
    L30:
        return r9.booleanValue();
    L14:
        r7 = null;
    L31:
        return false;
    }

    private final void LO() {
        this.c = 0;
        ManageIdentifyWindow r1 = this.a;
        if (r1 == null) goto L17;
        h2 r2 = r1.getPage();
        if (r2 == null) goto L17;
        r2.setChannelStaticViewVisible(0);
        String r3 = x0.k(R.string.title_manage_administrator);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title_manage_administrator)");
        r2.setPageTitle(r3);
        r2.setPermissionVisibility(0);
        GroupSettingViewModel r4 = this.d;
        if (r4 != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        r2.Nc(r5);
        GroupSettingViewModel r6 = this.d;
        if (r6 == null) goto L15;
        boolean r7 = Intrinsics.c(r6.H(), Boolean.TRUE);
    L16:
        r2.setIsGroupParty(r7);
        goto L17
    L15:
        r7 = false;
        goto L16
    L9:
        if (r4.K() != true) goto L11;
        r5 = true;
    L17:
        GroupSettingViewModel r8 = this.d;
        if (r8 == null) goto L20;
        r8.s(this.h, new com.yy.hiyo.channel.base.bean.n(true, false, 2, null), new c(this));
    L20:
        IO();
        JO(10);
    }

    private final void NO(boolean r2) {
        ManageIdentifyWindow r0 = this.a;
        if (r0 == null) goto L8;
        h2 r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.setChannelHostViewVisible(r2);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ void tO(l0 r0, boolean r1) {
        r0.HO(r1);
    }

    public static final /* synthetic */ String uO(l0 r0) {
        return r0.h;
    }

    public static final /* synthetic */ int vO(l0 r0) {
        return r0.f;
    }

    public static final /* synthetic */ Context wO(l0 r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ ManageIdentifyWindow xO(l0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ int yO(l0 r0) {
        return r0.i;
    }

    public static final /* synthetic */ int zO(l0 r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void B9() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.h);
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        Integer r3 = Integer.valueOf(r2.mode);
    L11:
        if (r3 == null) goto L17;
        if (r3.intValue() != 14) goto L17;
        int r4 = 3;
    L29:
        sendMessage(com.yy.appbase.a.d.z, 10, r4, this.h);
        return;
    L17:
        if (r3 == null) goto L23;
        if (r3.intValue() != 19) goto L23;
        r4 = 4;
    L23:
        if (r3 != null) goto L26;
    L28:
        r4 = -1;
        goto L29
    L26:
        if (r3.intValue() != 1) goto L28;
        r4 = 2;
    L9:
        r3 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public boolean J() {
        GroupSettingViewModel r0 = this.d;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.K();
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.i> MO(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r9, "searchKey");
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L32;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r10.next();
        UserInfoKS r2 = r1.c().c();
        String r3 = null;
        if (r2 == null) goto L8;
        String r4 = r2.nick;
    L9:
        ChannelUser r5 = r1.c().a();
        boolean r6 = false;
        if (r5 != null) goto L12;
    L14:
        boolean r7 = false;
    L15:
        if (r7 == false) goto L19;
        ChannelUser r11 = r1.c().a();
        if (r11 == null) goto L20;
        r3 = r11.remark;
    L20:
        if (r4 != null) goto L22;
    L24:
        boolean r12 = false;
    L25:
        if (r12 == true) goto L31;
        if (r3 != null) goto L28;
    L30:
        if (r6 == false) goto L4;
    L28:
        if (kotlin.text.h.S(r3, r9, true) != true) goto L30;
        r6 = true;
    L31:
        r0.add(r1);
        goto L4
    L22:
        if (kotlin.text.h.S(r4, r9, true) != true) goto L24;
        r12 = true;
        goto L25
    L19:
        r3 = "";
        goto L20
    L12:
        if (r5.isShowChannelNick != true) goto L14;
        r7 = true;
        goto L15
    L8:
        r4 = null;
        goto L9
    L32:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    @NotNull
    public List<com.yy.hiyo.channel.component.setting.data.i> Nw() {
        return com.yy.hiyo.channel.component.setting.callback.s.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void R(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        LO();
        return;
    L9:
        com.yy.hiyo.channel.component.setting.viewmodel.j r1 = this.b;
        if (r1 == null) goto L13;
        r1.j(Integer.MAX_VALUE, 0, new f(this, r5));
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void X() {
        com.yy.hiyo.channel.component.setting.callback.s.a.k(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        com.yy.hiyo.channel.component.setting.callback.s.a.i(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public boolean d1(@Nullable Long r4) {
        GroupSettingViewModel r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.M(r4) != true) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void dc(int r1, @NotNull IGroupItem<?> r2, @NotNull View r3) {
        com.yy.hiyo.channel.component.setting.callback.s.a.j(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    /* JADX INFO: renamed from: do */
    public void mo758do(int r8, @NotNull com.yy.hiyo.channel.component.setting.data.i r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "item");
        Object[] r0 = new Object[1];
        UserInfoKS r1 = r9.c().c();
        if (r1 == null) goto L5;
        String r2 = r1.nick;
    L6:
        r0[0] = r2;
        com.yy.appbase.ui.dialog.f0 r11 = new com.yy.appbase.ui.dialog.f0(x0.l(R.string.tips_ensure_remove_master_role, r0), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new d(this, r9, r8));
        this.mDialogLinkManager.x(r11);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E1();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    @Nullable
    public DefaultWindow getCurWindow() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public int getMyRole() {
        GroupSettingViewModel r0 = this.d;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.B();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void h8(int r8, @NotNull IGroupItem<?> r9) {
        Intrinsics.checkNotNullParameter(r9, "item");
        ManageIdentifyWindow r10 = this.a;
        boolean r0 = true;
        boolean r1 = false;
        if (r10 == null) goto L9;
        h2 r11 = r10.getPage();
        if (r11 == null) goto L9;
        if (r11.v3() != true) goto L9;
    L10:
        if (r0 == false) goto L13;
        return;
    L13:
        if ((r9 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L15;
        com.yy.hiyo.channel.component.setting.data.i r12 = (com.yy.hiyo.channel.component.setting.data.i) r9;
    L16:
        if (r12 == null) goto L25;
        com.yy.hiyo.channel.component.setting.data.g r13 = r12.c();
        if (r13 == null) goto L25;
        ChannelUser r14 = r13.a();
        if (r14 == null) goto L25;
        if (r14.uid <= 0) goto L25;
        ProfileReportBean r2 = new ProfileReportBean();
        r2.setUid(Long.valueOf(r14.uid));
        r2.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r2.setChannelId(this.h);
        r2.setSource(21);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r2);
    L25:
        if ((r9 instanceof com.yy.hiyo.channel.component.setting.data.b) == false) goto L27;
        com.yy.hiyo.channel.component.setting.data.b r15 = (com.yy.hiyo.channel.component.setting.data.b) r9;
    L28:
        if (r15 == null) goto L50;
        Message r16 = Message.obtain();
        if (this.j == false) goto L32;
        r16.what = com.yy.appbase.a.d.O;
        Bundle r17 = new Bundle();
        r17.putString("currentChannelId", this.h);
        r17.putInt("openFromWhere", 2);
        r16.setData(r17);
    L48:
        r16.obj = new e(this);
        sendMessage(r16);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.K0("2");
        return;
    L32:
        GroupSettingViewModel r18 = this.d;
        if (r18 == null) goto L39;
        ChannelDetailInfo r19 = r18.z(null);
        if (r19 == null) goto L39;
        ChannelInfo r20 = r19.baseInfo;
        if (r20 == null) goto L39;
        String r21 = r20.pid;
    L40:
        r16.what = com.yy.appbase.a.d.g0;
        Bundle r3 = new Bundle();
        r3.putString("currentChannelId", this.h);
        r3.putString("parentChannelId", r21);
        GroupSettingViewModel r22 = this.d;
        if (r22 == null) goto L47;
        ChannelDetailInfo r23 = r22.z(null);
        if (r23 == null) goto L47;
        ChannelInfo r24 = r23.baseInfo;
        if (r24 == null) goto L47;
        r1 = r24.isGroupParty();
    L47:
        r3.putBoolean("isGroupParty", r1);
        r16.setData(r3);
    L39:
        r21 = null;
        goto L40
    L50:
        return;
    L27:
        r15 = null;
        goto L28
    L15:
        r12 = null;
    L9:
        r0 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L18;
        ManageIdentifyWindow r3 = this.a;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        this.h = (String) r6;
        this.c = 0;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new ManageIdentifyWindow(r1, this);
        this.b = new com.yy.hiyo.channel.component.setting.viewmodel.j(this.h);
        GroupSettingViewModel r7 = new GroupSettingViewModel(this.h);
        this.d = r7;
        this.i = r7.B();
        GroupSettingViewModel r8 = this.d;
        if (r8 == null) goto L15;
        boolean r9 = r8.G();
    L16:
        this.j = r9;
        this.mWindowMgr.r(this.a, true);
        LO();
        return;
    L15:
        r9 = true;
        goto L16
    L18:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.d.x) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void ls(long r1, int r3) {
        com.yy.hiyo.channel.component.setting.callback.s.a.g(this, r1, r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.h.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.h) == false) goto L27;
        ManageIdentifyWindow r6 = this.a;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void onBack() {
        ManageIdentifyWindow r0 = this.a;
        if (r0 == null) goto L9;
        h2 r1 = r0.getPage();
        if (r1 == null) goto L9;
        if (r1.getMode() != 1) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L16;
        ManageIdentifyWindow r3 = this.a;
        if (r3 == null) goto L18;
        h2 r4 = r3.getPage();
        if (r4 == null) goto L19;
        r4.qc(0);
        return;
    L19:
        return;
    L18:
        return;
    L16:
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    L9:
        r2 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        ManageIdentifyWindow r0 = this.a;
        if (r0 == null) goto L9;
        h2 r1 = r0.getPage();
        if (r1 == null) goto L9;
        if (r1.getEditState() != true) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L17;
        ManageIdentifyWindow r3 = this.a;
        if (r3 == null) goto L16;
        h2 r4 = r3.getPage();
        if (r4 == null) goto L16;
        r4.pc();
    L16:
        return true;
    L17:
        return false;
    L9:
        r2 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        this.a = null;
        this.f = 0;
        this.g = 0;
        this.h = "";
        this.c = 0;
        this.j = true;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void qo(boolean r1) {
        com.yy.hiyo.channel.component.setting.callback.s.a.f(this, r1);
        HO(r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void t1() {
        JO(10);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void tM() {
        com.yy.hiyo.channel.component.setting.callback.s.a.h(this);
    }
}
