package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelPermissionSettingController extends com.yy.framework.core.k implements ChannelPermissionSettingWindow.a, com.yy.hiyo.im.base.f {

    @Nullable
    private ChannelPermissionSettingWindow a;

    @NotNull
    private final String b;

    @Nullable
    private String c;

    @Nullable
    private GroupSettingViewModel d;
    private int f;
    private int g;

    @Nullable
    private ChannelTagItem h;

    public static final class a implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ChannelPermissionSettingController a;

        a(ChannelPermissionSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            ChannelPermissionSettingController r5 = this.a;
            if (r4 == null) goto L7;
            ChannelInfo r1 = r4.baseInfo;
            if (r1 == null) goto L7;
            Integer r2 = Integer.valueOf(r1.postSyncRole);
        L8:
            Intrinsics.e(r2);
            ChannelPermissionSettingController.BO(r5, r2.intValue());
            ChannelPermissionSettingController r6 = this.a;
            if (r4 == null) goto L13;
            ChannelInfo r7 = r4.baseInfo;
            if (r7 == null) goto L13;
            Integer r8 = Integer.valueOf(r7.postSyncContent);
        L14:
            Intrinsics.e(r8);
            ChannelPermissionSettingController.AO(r6, r8.intValue());
            ChannelPermissionSettingController r9 = this.a;
            if (r4 == null) goto L21;
            ChannelInfo r10 = r4.baseInfo;
            if (r10 == null) goto L21;
            ChannelTag r11 = r10.tag;
            if (r11 == null) goto L21;
            ChannelTagItem r12 = r11.getFirstTag();
        L22:
            ChannelPermissionSettingController.CO(r9, r12);
            if (ChannelPermissionSettingController.wO(this.a) != 0) goto L26;
            ChannelPermissionSettingController.BO(this.a, 1);
        L26:
            if (ChannelPermissionSettingController.xO(this.a) == null) goto L32;
            ChannelPermissionSettingWindow r13 = ChannelPermissionSettingController.yO(this.a);
            if (r13 == null) goto L38;
            com.yy.hiyo.channel.component.setting.page.u r14 = r13.getPage();
            if (r14 == null) goto L39;
            r14.N3(ChannelPermissionSettingController.wO(this.a), ChannelPermissionSettingController.uO(this.a), ChannelPermissionSettingController.xO(this.a));
            return;
        L39:
            return;
        L38:
            return;
        L32:
            ChannelPermissionSettingWindow r15 = ChannelPermissionSettingController.yO(this.a);
            if (r15 == null) goto L41;
            com.yy.hiyo.channel.component.setting.page.u r16 = r15.getPage();
            if (r16 == null) goto L42;
            r16.N3(ChannelPermissionSettingController.wO(this.a), ChannelPermissionSettingController.uO(this.a), null);
            return;
        L42:
            return;
        L41:
            return;
        L21:
            r12 = null;
        L13:
            r8 = null;
        L7:
            r2 = null;
            goto L8
        }
    }

    public static final class b implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ChannelPermissionSettingController a;

        b(ChannelPermissionSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            ChannelPermissionSettingController.zO(this.a);
            ChannelPermissionSettingController.vO(this.a).a();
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
            ChannelPermissionSettingController.DO(this.a);
            ChannelPermissionSettingController.vO(this.a).a();
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelPermissionSettingController a;

        c(ChannelPermissionSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("zwb", "updateTagContent onError:%s, tips:%s", new Object[]{Integer.valueOf(r2), r3});
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            com.yy.base.logger.m.l("zwb", "updateTagContent onSuccess, content:%s, tag:%s", new Object[]{Integer.valueOf(ChannelPermissionSettingController.uO(this.a)), ChannelPermissionSettingController.xO(this.a)});
            ChannelPermissionSettingController.zO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    public ChannelPermissionSettingController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "ChannelPermissionSettingController";
        this.f = 1;
        this.g = 1;
    }

    public static final /* synthetic */ void AO(ChannelPermissionSettingController r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void BO(ChannelPermissionSettingController r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void CO(ChannelPermissionSettingController r0, ChannelTagItem r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void DO(ChannelPermissionSettingController r0) {
        r0.GO();
    }

    private final void EO() {
        com.yy.appbase.ui.dialog.f0 r7 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.short_tips_permission_save), x0.k(R.string.btn_voice_room_history_sure), x0.k(R.string.btn_voice_room_history_cancel), true, false, new b(this));
        r7.c(new t(this));
        this.mDialogLinkManager.x(r7);
    }

    private static final void FO(ChannelPermissionSettingController r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hideWindow();
        r0.mDialogLinkManager.a();
    }

    private final void GO() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "post_trends_per_set_click").p("user_role", String.valueOf(this.f)).p("post_trends_per_type", String.valueOf(this.g)));
        GroupSettingViewModel r0 = this.d;
        if (r0 == null) goto L6;
        r0.d0(this.g, this.f, new c(this));
        return;
    }

    private final void hideWindow() {
        ChannelPermissionSettingWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    public static /* synthetic */ void tO(ChannelPermissionSettingController r0, DialogInterface r1) {
        FO(r0, r1);
    }

    public static final /* synthetic */ int uO(ChannelPermissionSettingController r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h vO(ChannelPermissionSettingController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ int wO(ChannelPermissionSettingController r0) {
        return r0.f;
    }

    public static final /* synthetic */ ChannelTagItem xO(ChannelPermissionSettingController r0) {
        return r0.h;
    }

    public static final /* synthetic */ ChannelPermissionSettingWindow yO(ChannelPermissionSettingController r0) {
        return r0.a;
    }

    public static final /* synthetic */ void zO(ChannelPermissionSettingController r0) {
        r0.hideWindow();
    }

    @Override // com.yy.hiyo.im.base.f
    public void Cu(@Nullable View r1) {
        EO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.yy.hiyo.bbs.base.bean.TagBean] */
    @Override // com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow.a
    public void FE(@NotNull FromType r10, @Nullable TagBean r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.FROM);
        if (com.yy.base.utils.r.e(this.c) == false) goto L5;
        return;
    L5:
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = TagBean.Companion.a().h();
        if (r11 == 0) goto L8;
        r0.element = r11;
    L8:
        b1 r12 = new b1(r10, ((TagBean) r0.element).getMTopicId(), true, ((TagBean) r0.element).getMId(), this.c, new ChannelPermissionSettingController$onClickTag$param$1(this, r0));
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, r12);
    }

    @Override // com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow.a
    public void L0() {
        EO();
    }

    @Override // com.yy.hiyo.im.base.f
    public void Ud(@Nullable View r1) {
        EO();
    }

    @Override // com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow.a
    public void bl(int r1) {
        this.f = r1;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        Object r3 = null;
        if (r2 == true) goto L11;
        if (r6 != null) goto L30;
    L32:
        r0 = false;
    L33:
        if (r0 == false) goto L53;
        if (r6 == null) goto L36;
        Bundle r7 = r6.getData();
    L37:
        if (r7 != null) goto L39;
        return;
    L39:
        if (r7.containsKey("fromType") == true) goto L41;
        return;
    L41:
        if (r7.containsKey(RemoteMessageConst.Notification.TAG) == true) goto L43;
        return;
    L43:
        if (r7.get(RemoteMessageConst.Notification.TAG) == null) goto L47;
        ChannelPermissionSettingWindow r4 = this.a;
        if (r4 == null) goto L57;
        Object r1 = r7.get("fromType");
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.FromType");
        Object r8 = r7.get(RemoteMessageConst.Notification.TAG);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.TagBean");
        r4.Bc((FromType) r1, (TagBean) r8);
        return;
    L57:
        return;
    L47:
        ChannelPermissionSettingWindow r5 = this.a;
        if (r5 == null) goto L59;
        Object r9 = r7.get("fromType");
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.FromType");
        r5.Bc((FromType) r9, null);
        return;
    L59:
        return;
    L36:
        r7 = null;
        goto L37
    L53:
        return;
    L30:
        if (r6.what != com.yy.appbase.a.d.T) goto L32;
    L11:
        if (this.a != null) goto L13;
        Context r10 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r10, "mContext");
        ChannelPermissionSettingWindow r11 = new ChannelPermissionSettingWindow(r10, this, this);
        this.a = r11;
        r11.setUiCallback(this);
    L13:
        if (r6 == null) goto L15;
        Object r12 = r6.obj;
    L16:
        if (r12 == null) goto L25;
        if (r6 == null) goto L19;
        Object r13 = r6.obj;
    L21:
        if ((r13 instanceof String) == false) goto L25;
        if (r6 == null) goto L24;
        r3 = r6.obj;
    L24:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) r3;
        goto L25
    L19:
        r13 = null;
    L25:
        this.mWindowMgr.r(this.a, true);
        if (com.yy.base.utils.r.e(this.c) == true) goto L51;
        String r14 = this.c;
        Intrinsics.e(r14);
        GroupSettingViewModel r15 = new GroupSettingViewModel(r14);
        this.d = r15;
        r15.z(new a(this));
        return;
    L51:
        return;
    L15:
        r12 = null;
        goto L16
    L5:
        if (r6.what != com.yy.appbase.a.d.S) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        EO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow.a
    public void up(int r1, @Nullable String r2) {
        this.g = r1;
        ChannelTagItem r3 = this.h;
        if (r3 == null) goto L7;
        r3.setTagId(r2);
        return;
    }
}
