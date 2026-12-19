package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.page.e2;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.GroupChatBgWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.q {

    @NotNull
    public static final a d = null;

    @Nullable
    private GroupChatBgWindow a;

    @Nullable
    private ChannelDetailInfo b;

    @Nullable
    private GroupSettingViewModel c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.j {
        final /* synthetic */ k0 a;

        b(k0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.j
        public void onError(int r3, @Nullable String r4) {
            GroupChatBgWindow r0 = k0.wO(this.a);
            if (r0 == null) goto L7;
            e2 r1 = r0.getPage();
            if (r1 == null) goto L7;
            r1.hideLoading();
        L7:
            ToastUtils.l(com.yy.base.g.b, R.string.tips_group_chat_bg_set_fail);
            com.yy.base.logger.m.l("GroupChatBgController", "updateGroupChatBg error, code = " + r3 + ", msg = " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.j
        public void onSuccess() {
            GroupChatBgWindow r0 = k0.wO(this.a);
            if (r0 == null) goto L7;
            e2 r1 = r0.getPage();
            if (r1 == null) goto L7;
            r1.hideLoading();
        L7:
            k0.zO(this.a);
            k0.AO(this.a);
            com.yy.base.logger.m.l("GroupChatBgController", "updateGroupChatBg success", new Object[0]);
        }
    }

    public static final class c extends com.yy.appbase.ui.dialog.o0 {
        final /* synthetic */ k0 a;

        public static final class a implements com.yy.hiyo.channel.base.service.y.j {
            final /* synthetic */ k0 a;

            a(k0 r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.j
            public void onError(int r3, @Nullable String r4) {
                GroupChatBgWindow r0 = k0.wO(this.a);
                if (r0 == null) goto L7;
                e2 r1 = r0.getPage();
                if (r1 == null) goto L7;
                r1.hideLoading();
            L7:
                ToastUtils.l(com.yy.base.g.b, R.string.tips_group_chat_bg_set_fail);
                com.yy.base.logger.m.l("GroupChatBgController", "clearGroupChatBg error, code = " + r3 + ", msg = " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.j
            public void onSuccess() {
                GroupChatBgWindow r0 = k0.wO(this.a);
                if (r0 == null) goto L7;
                e2 r1 = r0.getPage();
                if (r1 == null) goto L7;
                r1.hideLoading();
            L7:
                ToastUtils.l(com.yy.base.g.b, R.string.tips_group_chat_bg_set_success);
                k0.AO(this.a);
                com.yy.base.logger.m.l("GroupChatBgController", "clearGroupChatBg success", new Object[0]);
            }
        }

        c(k0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.o0, com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            super.onCancel();
            RoomTrack r0 = RoomTrack.INSTANCE;
            ChannelDetailInfo r1 = k0.vO(this.a);
            if (r1 == null) goto L7;
            ChannelInfo r2 = r1.baseInfo;
            if (r2 == null) goto L7;
            String r3 = r2.gid;
        L8:
            r0.onResetGroupBgCancel(r3);
            return;
        L7:
            r3 = null;
            goto L8
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            GroupChatBgWindow r0 = k0.wO(this.a);
            if (r0 == null) goto L7;
            e2 r1 = r0.getPage();
            if (r1 == null) goto L7;
            r1.showLoading();
        L7:
            GroupSettingViewModel r2 = k0.xO(this.a);
            if (r2 == null) goto L10;
            r2.h(new a(this.a));
        L10:
            RoomTrack r3 = RoomTrack.INSTANCE;
            ChannelDetailInfo r4 = k0.vO(this.a);
            if (r4 == null) goto L15;
            ChannelInfo r5 = r4.baseInfo;
            if (r5 == null) goto L15;
            String r6 = r5.gid;
        L16:
            r3.onResetGroupBgConfirm(r6);
            return;
        L15:
            r6 = null;
            goto L16
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ k0 a;

        d(k0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            k0.yO(this.a, r2);
            GroupChatBgWindow r3 = k0.wO(this.a);
            if (r3 == null) goto L8;
            e2 r4 = r3.getPage();
            if (r4 == null) goto L9;
            r4.Ac();
            return;
        L9:
            return;
        }
    }

    static {
        d = new a(null);
    }

    public k0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    public static final /* synthetic */ void AO(k0 r0) {
        r0.FO();
    }

    private final boolean BO() {
        ChannelDetailInfo r0 = this.b;
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        String r2 = r1.chatBg;
    L9:
        return TextUtils.isEmpty(r2);
    L7:
        r2 = null;
        goto L9
    }

    private static final void CO(k0 r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("GroupChatBgController", "select bg localPath = " + r4, new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.r;
        r0.getData().putString("bgPath", r4);
        r3.sendMessage(r0);
        RoomTrack r5 = RoomTrack.INSTANCE;
        ChannelDetailInfo r6 = r3.b;
        if (r6 == null) goto L7;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L7;
        String r8 = r7.gid;
    L8:
        r5.onSelectBgImg(r8);
        return;
    L7:
        r8 = null;
        goto L8
    }

    private final void DO() {
        this.mDialogLinkManager.x(com.yy.appbase.ui.dialog.l.c().k(false).r(false).p(x0.k(R.string.tips_group_bg_success_in_review)).n(new i0(this)).j());
    }

    private static final void EO(k0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.sendMessage(com.yy.appbase.a.d.n);
        r1.t();
    }

    private final void FO() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(new d(this), true);
        return;
    }

    private final void t() {
        GroupChatBgWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    public static /* synthetic */ void tO(k0 r0, String r1) {
        CO(r0, r1);
    }

    public static /* synthetic */ void uO(k0 r0) {
        EO(r0);
    }

    public static final /* synthetic */ ChannelDetailInfo vO(k0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ GroupChatBgWindow wO(k0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ GroupSettingViewModel xO(k0 r0) {
        return r0.c;
    }

    public static final /* synthetic */ void yO(k0 r0, ChannelDetailInfo r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void zO(k0 r0) {
        r0.DO();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.q
    public void Cq() {
        if (Xr() == false) goto L6;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_group_chat_bg_in_reviewing);
        return;
    L6:
        AlbumConfig r0 = new AlbumConfig();
        r0.maxCount = 1;
        r0.type = 5;
        ChannelDetailInfo r2 = this.b;
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        Boolean r4 = Boolean.valueOf(r3.isFamily());
    L13:
        if (com.yy.appbase.extension.a.a(r4) == true) goto L15;
    L17:
        r0.styleType = 0;
        r0.mMediaMode = 0;
        r0.mFocusMediaTab = 4;
        r0.singleSelectMode = true;
        r0.originalMaxSize = 10;
        com.yy.appbase.permission.i r5 = new com.yy.appbase.permission.i(1);
        com.yy.hiyo.camera.base.d r1 = new com.yy.hiyo.camera.base.d(10, 1.0f);
        r1.h(r5);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        ((com.yy.hiyo.camera.base.a) r6.U(com.yy.hiyo.camera.base.a.class)).Ep("FTChannelChatBg", r1, r0, new j0(this));
        return;
    L15:
        if (d1.g("key_is_family_chat_bg_gif_enable", false) == false) goto L17;
        r0.type = 2;
    L11:
        r4 = null;
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.q
    public boolean Xr() {
        ChannelDetailInfo r0 = this.b;
        if (r0 == null) goto L9;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L9;
        if (r1.isBgInReview != true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        String r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.what);
    L6:
        int r2 = com.yy.hiyo.channel.b.p;
        if (r1 != null) goto L10;
    L26:
        int r3 = com.yy.hiyo.channel.b.q;
        if (r1 != null) goto L30;
        return;
    L30:
        if (r1.intValue() == r3) goto L32;
        return;
    L32:
        if (this.a != null) goto L34;
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        this.a = new GroupChatBgWindow(r4, this);
    L34:
        this.mWindowMgr.n(this.a, true);
        ChannelDetailInfo r5 = this.b;
        if (r5 == null) goto L46;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 != null) goto L39;
        return;
    L39:
        if (r6.gid == null) goto L48;
        GroupChatBgWindow r8 = this.a;
        Intrinsics.e(r8);
        r8.getPage().showLoading();
        Object r9 = r7.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.String");
        String r10 = (String) r9;
        GroupSettingViewModel r11 = this.c;
        if (r11 == null) goto L49;
        r11.e0(r10, new b(this));
        return;
    L49:
        return;
    L48:
        return;
    L46:
        return;
    L10:
        if (r1.intValue() != r2) goto L26;
        GroupChatBgWindow r12 = this.a;
        if (r12 == null) goto L14;
        this.mWindowMgr.p(false, r12);
    L14:
        this.b = (ChannelDetailInfo) r7.obj;
        String r13 = r7.getData().getString("currentGroupId");
        Intrinsics.e(r13);
        this.c = new GroupSettingViewModel(r13);
        Context r14 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r14, "mContext");
        GroupChatBgWindow r15 = new GroupChatBgWindow(r14, this);
        this.a = r15;
        this.mWindowMgr.r(r15, true);
        StringBuilder r16 = new StringBuilder();
        r16.append("OPEN_GROUP_CHAT_BG isInReview:");
        ChannelDetailInfo r17 = this.b;
        if (r17 == null) goto L19;
        ChannelInfo r18 = r17.baseInfo;
        if (r18 == null) goto L19;
        Boolean r19 = Boolean.valueOf(r18.isBgInReview);
    L20:
        r16.append(r19);
        r16.append(", bgUrl:");
        ChannelDetailInfo r20 = this.b;
        if (r20 == null) goto L25;
        ChannelInfo r21 = r20.baseInfo;
        if (r21 == null) goto L25;
        r0 = r21.chatBg;
    L25:
        r16.append(r0);
        com.yy.base.logger.m.l("GroupChatBgController", r16.toString(), new Object[0]);
        return;
    L19:
        r19 = null;
        goto L20
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.q
    public void onBack() {
        GroupChatBgWindow r0 = this.a;
        boolean r1 = true;
        if (r0 == null) goto L9;
        e2 r2 = r0.getPage();
        if (r2 == null) goto L9;
        if (r2.xc() != true) goto L9;
    L10:
        if (r1 == false) goto L12;
        return;
    L12:
        t();
        return;
    L9:
        r1 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
        this.c = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r4, @Nullable KeyEvent r5) {
        GroupChatBgWindow r0 = this.a;
        boolean r1 = false;
        if (r0 == null) goto L9;
        e2 r2 = r0.getPage();
        if (r2 == null) goto L9;
        if (r2.xc() != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L12;
        return true;
    L12:
        return super.onWindowKeyEvent(r4, r5);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.q
    public void rb() {
        if (Xr() == false) goto L5;
    L8:
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_group_chat_bg_dialog_confirm), x0.k(R.string.btn_ok), x0.k(R.string.cancel), new c(this));
        this.mDialogLinkManager.x(r0);
        RoomTrack r1 = RoomTrack.INSTANCE;
        ChannelDetailInfo r2 = this.b;
        if (r2 == null) goto L13;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L13;
        String r4 = r3.gid;
    L14:
        r1.onResetGroupBg(r4);
        return;
    L13:
        r4 = null;
        goto L14
    L5:
        if (BO() == false) goto L8;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_group_chat_bg_default_already);
    }
}
