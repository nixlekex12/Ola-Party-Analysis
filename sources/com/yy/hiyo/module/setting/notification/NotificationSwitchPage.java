package com.yy.hiyo.module.setting.notification;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.push.l;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.weight.SwitchButton;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NotificationSwitchPage extends YYFrameLayout {

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.module.setting.notification.a b;

    @NotNull
    private final DefaultWindow c;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h d;
    private View f;
    private SimpleTitleBar g;
    private SwitchButton h;
    private YYTextView i;
    private SwitchButton j;
    private SwitchButton k;
    private SwitchButton l;
    private SwitchButton m;
    private YYLinearLayout n;
    private YYLinearLayout o;
    private YYLinearLayout p;
    private YYLinearLayout q;
    private YYLinearLayout r;
    private YYLinearLayout s;
    private final int t;

    public static final class a implements h0 {
        final /* synthetic */ NotificationSwitchPage a;
        final /* synthetic */ boolean b;

        a(NotificationSwitchPage r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            NotificationSwitchPage r0 = this.a;
            NotificationSwitchPage.wc(r0, NotificationSwitchPage.xc(r0)).a();
            if (this.b == false) goto L9;
            SwitchButton r1 = NotificationSwitchPage.Ac(this.a);
            if (r1 != null) goto L7;
            Intrinsics.x("noDisturbSwitch");
            r1 = null;
        L7:
            r1.setChecked(false);
            return;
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
            NotificationSwitchPage.Bc(this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ SwitchButton b;

        public b(boolean r1, SwitchButton r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == this.b.isChecked()) goto L6;
            this.b.setChecked(this.a);
            return;
        }
    }

    public NotificationSwitchPage(@NotNull Context r2, @NotNull com.yy.hiyo.module.setting.notification.a r3, @NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mNotiController");
        Intrinsics.checkNotNullParameter(r4, "mUICallBacks");
        super(r2);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.t = 24;
        Kc();
    }

    public static final /* synthetic */ SwitchButton Ac(NotificationSwitchPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Bc(NotificationSwitchPage r0) {
        r0.cd();
    }

    public static final /* synthetic */ void Cc(NotificationSwitchPage r0, boolean r1) {
        r0.dd(r1);
    }

    public static final /* synthetic */ void Ec(NotificationSwitchPage r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Fc(NotificationSwitchPage r0) {
        r0.hd();
    }

    public static final /* synthetic */ void Ic(NotificationSwitchPage r0) {
        r0.id();
    }

    public static final /* synthetic */ void Jc(NotificationSwitchPage r0) {
        r0.kd();
    }

    private final void Kc() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.layout_notification_pager, this);
        Intrinsics.checkNotNullExpressionValue(r0, "from(mContext).inflate(R…notification_pager, this)");
        this.f = r0;
        ad();
        View r1 = findViewById(R.id.mute_msg_switch);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.mute_msg_switch)");
        this.h = (SwitchButton) r1;
        View r2 = findViewById(R.id.mute_msg_text);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.mute_msg_text)");
        this.i = (YYTextView) r2;
        View r3 = findViewById(R.id.friend_message_switch);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.friend_message_switch)");
        this.j = (SwitchButton) r3;
        View r4 = findViewById(R.id.invite_message_switch);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.invite_message_switch)");
        this.k = (SwitchButton) r4;
        View r5 = findViewById(R.id.chat_room_message_switch);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.chat_room_message_switch)");
        this.l = (SwitchButton) r5;
        View r6 = findViewById(R.id.channel_im_message_switch);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.channel_im_message_switch)");
        this.m = (SwitchButton) r6;
        View r7 = findViewById(R.id.ll_go_system_setting);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ll_go_system_setting)");
        this.n = (YYLinearLayout) r7;
        View r8 = findViewById(R.id.ll_friends_message);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.ll_friends_message)");
        this.o = (YYLinearLayout) r8;
        View r9 = findViewById(R.id.ll_invite_message);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.ll_invite_message)");
        this.p = (YYLinearLayout) r9;
        View r10 = findViewById(R.id.ll_chat_room_message);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.ll_chat_room_message)");
        this.q = (YYLinearLayout) r10;
        View r11 = findViewById(R.id.ll_channel_im_message);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.ll_channel_im_message)");
        this.r = (YYLinearLayout) r11;
        View r12 = findViewById(R.id.ll_mute_notification);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.ll_mute_notification)");
        this.s = (YYLinearLayout) r12;
        YYLinearLayout r13 = null;
        if (l.a.n() == false) goto L9;
        String r14 = getResources().getString(R.string.mute_notification_have_valid_time);
        Intrinsics.checkNotNullExpressionValue(r14, "resources.getString(R.st…fication_have_valid_time)");
        YYTextView r15 = this.i;
        if (r15 != null) goto L7;
        Intrinsics.x("noDisturbText");
        r15 = null;
    L7:
        d0 r16 = d0.a;
        String r17 = String.format(r14, Arrays.copyOf(new Object[]{Integer.valueOf(this.t)}, 1));
        Intrinsics.checkNotNullExpressionValue(r17, "format(format, *args)");
        r15.setText(r17);
    L9:
        if (com.yy.base.g.f == false) goto L11;
        m.l("NotificationSwitchPage", "NO_disturb: " + com.yy.appbase.push.e.c.a() + ", Chat : " + com.yy.appbase.push.c.c.a() + " , Invite: " + com.yy.appbase.push.d.c.a() + ",Channel: " + com.yy.appbase.push.b.c.a(), new Object[0]);
    L11:
        ed();
        YYLinearLayout r18 = this.s;
        if (r18 != null) goto L14;
        Intrinsics.x("llMuteNotification");
        YYLinearLayout r19 = null;
    L15:
        k.k(r19, 0, new NotificationSwitchPage$createView$1(this), 1, null);
        SwitchButton r20 = this.h;
        if (r20 != null) goto L18;
        Intrinsics.x("noDisturbSwitch");
        r20 = null;
    L18:
        r20.setOnCheckedChangeListener(new com.yy.hiyo.module.setting.notification.b(this));
        YYLinearLayout r21 = this.o;
        if (r21 != null) goto L21;
        Intrinsics.x("llFriendMessage");
        YYLinearLayout r22 = null;
    L22:
        k.k(r22, 0, new NotificationSwitchPage$createView$3(this), 1, null);
        SwitchButton r23 = this.j;
        if (r23 != null) goto L25;
        Intrinsics.x("friendMsgSwitch");
        r23 = null;
    L25:
        r23.setOnCheckedChangeListener(new c());
        YYLinearLayout r24 = this.p;
        if (r24 != null) goto L28;
        Intrinsics.x("llInviteMessage");
        YYLinearLayout r25 = null;
    L29:
        k.k(r25, 0, new NotificationSwitchPage$createView$5(this), 1, null);
        SwitchButton r26 = this.k;
        if (r26 != null) goto L32;
        Intrinsics.x("inviteMsgSwitch");
        r26 = null;
    L32:
        r26.setOnCheckedChangeListener(new d());
        YYLinearLayout r27 = this.q;
        if (r27 != null) goto L35;
        Intrinsics.x("llChatRoomMessage");
        YYLinearLayout r28 = null;
    L36:
        k.k(r28, 0, new NotificationSwitchPage$createView$7(this), 1, null);
        SwitchButton r29 = this.l;
        if (r29 != null) goto L39;
        Intrinsics.x("chatRoomMsgSwitch");
        r29 = null;
    L39:
        r29.setOnCheckedChangeListener(new e());
        YYLinearLayout r30 = this.r;
        if (r30 != null) goto L42;
        Intrinsics.x("llChatRoomImMessage");
        YYLinearLayout r31 = null;
    L43:
        k.k(r31, 0, new NotificationSwitchPage$createView$9(this), 1, null);
        SwitchButton r32 = this.m;
        if (r32 != null) goto L46;
        Intrinsics.x("chatRoomImMsgSwitch");
        r32 = null;
    L46:
        r32.setOnCheckedChangeListener(new f());
        YYLinearLayout r33 = this.n;
        if (r33 != null) goto L49;
        Intrinsics.x("goSetting");
    L50:
        r13.setOnClickListener(new g(this));
        findViewById(R.id.goBlockMsgSetting).setOnClickListener(new h());
        return;
    L49:
        r13 = r33;
        goto L50
    L42:
        r31 = r30;
        goto L43
    L35:
        r28 = r27;
        goto L36
    L28:
        r25 = r24;
        goto L29
    L21:
        r22 = r21;
        goto L22
    L14:
        r19 = r18;
        goto L15
    }

    private static final void Mc(NotificationSwitchPage r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == true) goto L5;
        return;
    L5:
        if (l.a.n() == true) goto L7;
    L10:
        r0.cd();
        return;
    L7:
        if (com.yy.appbase.push.e.c.a() == true) goto L10;
        r0.dd(true);
    }

    private static final void Nc(SwitchButton r0, boolean r1, boolean r2) {
        if (com.yy.appbase.push.e.c.a() == true) goto L7;
        if (r2 == false) goto L8;
        com.yy.appbase.push.c.c.d();
        return;
    L8:
        return;
    }

    private static final void Oc(SwitchButton r0, boolean r1, boolean r2) {
        if (com.yy.appbase.push.e.c.a() == true) goto L7;
        if (r2 == false) goto L8;
        com.yy.appbase.push.d.c.d();
        return;
    L8:
        return;
    }

    private static final void Sc(SwitchButton r0, boolean r1, boolean r2) {
        if (com.yy.appbase.push.e.c.a() == true) goto L7;
        if (r2 == false) goto L8;
        com.yy.appbase.push.b.c.d();
        return;
    L8:
        return;
    }

    private static final void Tc(SwitchButton r0, boolean r1, boolean r2) {
        if (com.yy.appbase.push.e.c.a() == true) goto L7;
        if (r2 == false) goto L8;
        com.yy.appbase.push.a.c.d();
        return;
    L8:
        return;
    }

    private static final void Uc(NotificationSwitchPage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intent r5 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r5.setData(Uri.fromParts("package", com.yy.base.g.m, null));
        r3.getContext().startActivity(r5);
    }

    private static final void Vc(View r1) {
        v.r().a(com.yy.hiyo.im.m.C);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").e("banner_message_block_list_click"));
    }

    private final com.yy.framework.core.ui.dialog.frame.h Yc(Context r2) {
        if (this.d != null) goto L5;
        this.d = new com.yy.framework.core.ui.dialog.frame.h(r2);
    L5:
        com.yy.framework.core.ui.dialog.frame.h r3 = this.d;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.framework.core.ui.dialog.frame.DialogLinkManager");
        return r3;
    }

    private final void ad() {
        View r0 = findViewById(R.id.stb_title_bar);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.stb_title_bar)");
        SimpleTitleBar r1 = (SimpleTitleBar) r0;
        this.g = r1;
        SimpleTitleBar r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mStbTitleBar");
        r1 = null;
    L5:
        r1.setLeftTitle(x0.k(R.string.manage_notification));
        SimpleTitleBar r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mStbTitleBar");
    L9:
        r2.C3(R.drawable.icon_nav_back, new i(this));
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private static final void bd(NotificationSwitchPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.t();
    }

    private final void cd() {
        com.yy.appbase.push.e.c.d();
        ed();
    }

    private final void dd(boolean r9) {
        String r0 = getResources().getString(R.string.mute_notification_dialog_text);
        Intrinsics.checkNotNullExpressionValue(r0, "resources.getString(R.st…notification_dialog_text)");
        d0 r1 = d0.a;
        String r3 = String.format(r0, Arrays.copyOf(new Object[]{Integer.valueOf(this.t)}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        Yc(this.a).x(new f0(r3, x0.k(R.string.date_picker_confirm), x0.k(R.string.str_button_cancel), false, new a(this, r9)));
    }

    private final void ed() {
        od();
        id();
        kd();
        hd();
        gd();
    }

    public static /* synthetic */ void gc(SwitchButton r0, boolean r1, boolean r2) {
        Tc(r0, r1, r2);
    }

    private final void gd() {
        SwitchButton r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("chatRoomImMsgSwitch");
        r0 = null;
    L5:
        pd(r0, com.yy.appbase.push.a.c.a());
    }

    public static /* synthetic */ void hc(View r0) {
        Vc(r0);
    }

    private final void hd() {
        SwitchButton r0 = this.l;
        if (r0 != null) goto L5;
        Intrinsics.x("chatRoomMsgSwitch");
        r0 = null;
    L5:
        pd(r0, com.yy.appbase.push.b.c.a());
    }

    private final void id() {
        SwitchButton r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("friendMsgSwitch");
        r0 = null;
    L5:
        pd(r0, com.yy.appbase.push.c.c.a());
    }

    public static /* synthetic */ void jc(NotificationSwitchPage r0, SwitchButton r1, boolean r2, boolean r3) {
        Mc(r0, r1, r2, r3);
    }

    private final void kd() {
        SwitchButton r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("inviteMsgSwitch");
        r0 = null;
    L5:
        pd(r0, com.yy.appbase.push.d.c.a());
    }

    public static /* synthetic */ void lc(SwitchButton r0, boolean r1, boolean r2) {
        Sc(r0, r1, r2);
    }

    public static /* synthetic */ void mc(SwitchButton r0, boolean r1, boolean r2) {
        Oc(r0, r1, r2);
    }

    private final void od() {
        SwitchButton r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("noDisturbSwitch");
        r0 = null;
    L5:
        pd(r0, com.yy.appbase.push.e.c.a());
    }

    public static /* synthetic */ void pc(NotificationSwitchPage r0, View r1) {
        Uc(r0, r1);
    }

    private final void pd(SwitchButton r2, boolean r3) {
        u.X(new b(r3, r2), 0);
    }

    public static /* synthetic */ void qc(NotificationSwitchPage r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ void uc(SwitchButton r0, boolean r1, boolean r2) {
        Nc(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h wc(NotificationSwitchPage r0, Context r1) {
        return r0.Yc(r1);
    }

    public static final /* synthetic */ Context xc(NotificationSwitchPage r0) {
        return r0.a;
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h getMDialogLinkManager() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMDialogLinkManager(@Nullable com.yy.framework.core.ui.dialog.frame.h r1) {
        this.d = r1;
    }
}
