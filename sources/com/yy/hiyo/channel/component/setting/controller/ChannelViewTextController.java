package com.yy.hiyo.channel.component.setting.controller;

import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.SelectStatus;
import com.yy.hiyo.channel.component.announcement.ui.NoticePushSelectView;
import com.yy.hiyo.channel.component.setting.page.x3;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.TextViewWindow;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelViewTextController extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.x {

    @Nullable
    private TextViewWindow a;
    private int b;

    @Nullable
    private GroupSettingViewModel c;

    @NotNull
    private String d;

    @NotNull
    private String f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;
    private boolean i;

    public static final class a implements com.yy.hiyo.channel.base.service.y.m {
        final /* synthetic */ ChannelViewTextController a;

        a(ChannelViewTextController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ChannelViewTextController.EO(this.a, false);
            if (r2 != ECode.NO_PERMIT.getValue()) goto L6;
            ToastUtils.q(ChannelViewTextController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
            return;
        L6:
            if (r2 == 1016) goto L10;
            ToastUtils.l(ChannelViewTextController.wO(this.a), R.string.tips_channel_join_net_error);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r4) {
            ChannelViewTextController.EO(this.a, false);
            this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
            TextViewWindow r5 = ChannelViewTextController.yO(this.a);
            if (r5 == null) goto L7;
            x3 r6 = r5.getPage();
            if (r6 == null) goto L7;
            r6.setContent(ChannelViewTextController.vO(this.a));
        L7:
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_NAME});
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void c(@Nullable String r3) {
            ChannelViewTextController.EO(this.a, false);
            Context r0 = ChannelViewTextController.wO(this.a);
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            ToastUtils.q(r0, r3, 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void d() {
            ChannelViewTextController.EO(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void e() {
            ChannelViewTextController.EO(this.a, false);
            ToastUtils.q(ChannelViewTextController.wO(this.a), x0.k(R.string.tips_channel_name_sensitive), 0);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelViewTextController a;

        b(ChannelViewTextController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ChannelViewTextController.EO(this.a, false);
            if (r2 != 1016) goto L6;
            return;
        L6:
            if (r2 != 1006) goto L8;
            ToastUtils.q(ChannelViewTextController.wO(this.a), x0.k(R.string.tips_channel_contain_sensitive_word), 0);
            return;
        L8:
            ToastUtils.l(ChannelViewTextController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r4) {
            ChannelViewTextController.EO(this.a, false);
            this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
            TextViewWindow r5 = ChannelViewTextController.yO(this.a);
            if (r5 == null) goto L7;
            x3 r6 = r5.getPage();
            if (r6 == null) goto L7;
            r6.setContent(ChannelViewTextController.vO(this.a));
        L7:
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_BULLETIN});
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ChannelViewTextController.EO(this.a, false);
            ToastUtils.q(ChannelViewTextController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ChannelViewTextController.EO(this.a, false);
            ToastUtils.q(ChannelViewTextController.wO(this.a), x0.k(R.string.tip_save_notice_contains_sensitive), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    public static final class c implements com.yy.appbase.callback.d {

        @Nullable
        private NoticePushSelectView a;
        final /* synthetic */ ChannelViewTextController b;
        final /* synthetic */ int c;

        public static final class a implements com.yy.appbase.ui.dialog.h0 {
            final /* synthetic */ ChannelViewTextController a;

            a(ChannelViewTextController r1) {
                this.a = r1;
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
                this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
            }
        }

        c(ChannelViewTextController r1, int r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.appbase.callback.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "text");
            boolean r1 = false;
            if (ChannelViewTextController.zO(this.b) == false) goto L6;
            com.yy.base.logger.m.w("ChannelViewTextController", "isRequesting == true", new Object[0]);
            return;
        L6:
            int r0 = this.c;
            if (r0 != com.yy.appbase.a.d.q) goto L9;
        L22:
            ChannelViewTextController.DO(this.b, kotlin.text.h.f1(r4).toString());
            ChannelViewTextController.AO(this.b);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.L2();
            return;
        L9:
            if (r0 == com.yy.appbase.a.d.o) goto L22;
            if (r0 != com.yy.appbase.a.d.v0) goto L14;
            ChannelViewTextController.DO(this.b, kotlin.text.h.f1(r4).toString());
            ChannelViewTextController.BO(this.b);
            return;
        L14:
            ChannelViewTextController.DO(this.b, kotlin.text.h.f1(r4).toString());
            NoticePushSelectView r5 = this.a;
            if (r5 == null) goto L17;
            SelectStatus r6 = r5.getCurrSelectStatus();
        L19:
            if (r6 != SelectStatus.SELETED) goto L21;
            r1 = true;
        L21:
            ChannelViewTextController.CO(this.b, r1);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.W2(r1);
            return;
        L17:
            r6 = null;
            goto L19
        }

        @Override // com.yy.appbase.callback.d
        public void b() {
            com.yy.appbase.callback.d.a.c(this);
        }

        @Override // com.yy.appbase.callback.d
        public void c(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CONTENT);
            if (Intrinsics.c(ChannelViewTextController.vO(this.b), r8) == true) goto L5;
            com.yy.appbase.ui.dialog.f0 r9 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_no_save_to_leave), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this.b));
            ChannelViewTextController.xO(this.b).x(r9);
            return;
        L5:
            this.b.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
        }

        @Override // com.yy.appbase.callback.d
        public void d(@NotNull FrameLayout r4) {
            Intrinsics.checkNotNullParameter(r4, "container");
            if (this.c != com.yy.appbase.a.d.p) goto L6;
            r4.removeAllViews();
            NoticePushSelectView r0 = new NoticePushSelectView(ChannelViewTextController.wO(this.b));
            r0.w3(ChannelViewTextController.tO(this.b));
            this.a = r0;
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -2);
            r1.topMargin = w0.d(16.0f);
            r1.setMarginStart(w0.d(10.0f));
            r1.setMarginEnd(w0.d(10.0f));
            r4.addView(this.a, r1);
            return;
        }

        @Override // com.yy.appbase.callback.d
        @NotNull
        public String getText() {
            return ChannelViewTextController.vO(this.b);
        }
    }

    public ChannelViewTextController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.d = "";
        this.f = "";
        this.g = kotlin.k.b(ChannelViewTextController$mClipBoardManager$2.INSTANCE);
        this.h = kotlin.k.b(new ChannelViewTextController$mClipBoardListener$2(this));
    }

    public static final /* synthetic */ void AO(ChannelViewTextController r0) {
        r0.KO();
    }

    public static final /* synthetic */ void BO(ChannelViewTextController r0) {
        r0.LO();
    }

    public static final /* synthetic */ void CO(ChannelViewTextController r0, boolean r1) {
        r0.MO(r1);
    }

    public static final /* synthetic */ void DO(ChannelViewTextController r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void EO(ChannelViewTextController r0, boolean r1) {
        r0.i = r1;
    }

    private final void FO(Message r4) {
        Bundle r0 = r4.getData();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getString("currentGroupId");
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.f = r2;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L12;
        r1 = r5.getString("contentData");
    L12:
        if (r1 == null) goto L15;
        r3 = r1;
    L15:
        this.d = r3;
        this.c = new GroupSettingViewModel(this.f);
        NO(com.yy.appbase.a.d.p);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void GO(Message r4) {
        Bundle r0 = r4.getData();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getString("currentGroupId");
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.f = r2;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L12;
        r1 = r5.getString("contentData");
    L12:
        if (r1 == null) goto L15;
        r3 = r1;
    L15:
        this.d = r3;
        this.c = new GroupSettingViewModel(this.f);
        NO(com.yy.appbase.a.d.v0);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void HO(Message r4) {
        Bundle r0 = r4.getData();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getString("currentGroupId");
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.f = r2;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L12;
        r1 = r5.getString("contentData");
    L12:
        if (r1 == null) goto L15;
        r3 = r1;
    L15:
        this.d = r3;
        this.c = new GroupSettingViewModel(this.f);
        NO(com.yy.appbase.a.d.o);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final ClipboardManager.OnPrimaryClipChangedListener IO() {
        return (ClipboardManager.OnPrimaryClipChangedListener) this.h.getValue();
    }

    private final ClipboardManager JO() {
        return (ClipboardManager) this.g.getValue();
    }

    private final void KO() {
        this.i = true;
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.h0(this.d, new a(this));
        return;
    }

    private final void LO() {
    }

    private final void MO(boolean r4) {
        this.i = true;
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.j0(this.d, r4, new b(this));
        return;
    }

    private final void NO(int r5) {
        Message r0 = Message.obtain();
        r0.what = r5;
        Bundle r1 = new Bundle();
        r1.putBoolean("checkContentSync", true);
        r0.setData(r1);
        r0.obj = new c(this, r5);
        sendMessage(r0);
    }

    private final void OO(String r5, Message r6) {
        TextViewWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Bundle r1 = r6.getData();
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getString("currentGroupId");
    L9:
        String r4 = "";
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        this.f = r3;
        Bundle r7 = r6.getData();
        if (r7 == null) goto L15;
        r2 = r7.getString("contentData");
    L15:
        if (r2 == null) goto L18;
        r4 = r2;
    L18:
        this.d = r4;
        Context r8 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r8, "mContext");
        this.a = new TextViewWindow(r8, this);
        GroupSettingViewModel r9 = new GroupSettingViewModel(this.f);
        this.c = r9;
        int r10 = r9.B();
        TextViewWindow r11 = this.a;
        if (r11 == null) goto L33;
        x3 r12 = r11.getPage();
        if (r12 == null) goto L33;
        if (r10 >= 10) goto L31;
        GroupSettingViewModel r13 = this.c;
        if (r13 != null) goto L27;
    L29:
        boolean r14 = false;
    L30:
        if (r14 == true) goto L31;
    L32:
        r12.setTitle(r5);
        r12.setContent(this.d);
        goto L33
    L27:
        if (r13.K() != true) goto L29;
        r14 = true;
    L31:
        r12.setEditBtnVisibility(0);
    L33:
        this.mWindowMgr.r(this.a, true);
        PO();
        return;
    L8:
        r3 = null;
        goto L9
    }

    private final void PO() {
        JO().addPrimaryClipChangedListener(IO());
    }

    private final void QO() {
        JO().removePrimaryClipChangedListener(IO());
    }

    public static final /* synthetic */ String tO(ChannelViewTextController r0) {
        return r0.f;
    }

    public static final /* synthetic */ ClipboardManager uO(ChannelViewTextController r0) {
        return r0.JO();
    }

    public static final /* synthetic */ String vO(ChannelViewTextController r0) {
        return r0.d;
    }

    public static final /* synthetic */ Context wO(ChannelViewTextController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h xO(ChannelViewTextController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ TextViewWindow yO(ChannelViewTextController r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean zO(ChannelViewTextController r0) {
        return r0.i;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        this.b = r5.what;
        String r1 = x0.k(R.string.title_channel_name);
        String r3 = "getString(R.string.title_channel_name)";
    L10:
        Intrinsics.checkNotNullExpressionValue(r1, r3);
        OO(r1, r5);
        return;
    L11:
        if (r5 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L18;
        this.b = r5.what;
        r1 = x0.k(R.string.title_channel_notice);
        r3 = "getString(R.string.title_channel_notice)";
        goto L10
    L18:
        if (r5 != null) goto L20;
    L22:
        boolean r6 = false;
    L23:
        if (r6 == false) goto L25;
        HO(r5);
        return;
    L25:
        if (r5 != null) goto L27;
    L29:
        boolean r7 = false;
    L30:
        if (r7 == false) goto L32;
        FO(r5);
        return;
    L32:
        if (r5 != null) goto L34;
    L36:
        r0 = false;
    L37:
        if (r0 == false) goto L43;
        GO(r5);
        return;
    L43:
        return;
    L34:
        if (r5.what != com.yy.appbase.a.d.u0) goto L36;
    L27:
        if (r5.what != com.yy.appbase.a.d.M) goto L29;
        r7 = true;
        goto L30
    L20:
        if (r5.what != com.yy.appbase.a.d.F) goto L22;
        r6 = true;
        goto L23
    L13:
        if (r5.what != com.yy.appbase.a.d.w) goto L15;
        r4 = true;
        goto L16
    L5:
        if (r5.what != com.yy.appbase.a.d.q) goto L7;
        r2 = true;
        goto L8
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
        if (this.f.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.f) == false) goto L27;
        TextViewWindow r6 = this.a;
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

    @Override // com.yy.hiyo.channel.component.setting.callback.x
    public void onBack() {
        this.mWindowMgr.o(true);
        this.a = null;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.x
    public void onEdit() {
        int r0 = this.b;
        if (r0 != com.yy.appbase.a.d.q) goto L6;
        int r1 = com.yy.appbase.a.d.o;
    L9:
        if (r1 == 0) goto L12;
        NO(r1);
        return;
    L12:
        return;
    L6:
        if (r0 != com.yy.appbase.a.d.w) goto L8;
        r1 = com.yy.appbase.a.d.p;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.G1();
        goto L9
    L8:
        r1 = 0;
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        QO();
        this.a = null;
    }
}
