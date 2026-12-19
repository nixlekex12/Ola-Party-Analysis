package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.os.Message;
import com.live.party.R;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public j0() {
    }

    public static /* synthetic */ void s(com.yy.appbase.push.pushhiido.a r0, j0 r1, com.yy.hiyo.channel.component.robot.bean.a r2) {
        y(r0, r1, r2);
    }

    private final void t() {
        l();
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.r;
        com.yy.hiyo.channel.base.service.e0 r1 = i();
        if (r1 == null) goto L5;
        String r2 = r1.e();
    L6:
        r0.obj = r2;
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.W4(1);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final com.yy.hiyo.channel.base.bean.e u() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.robot_list_channel_group_window_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.robot…annel_group_window_title)");
        r6.C(r0);
        r6.s(R.drawable.robot_icon);
        r6.v(w());
        return r6;
    }

    private final boolean v() {
        if (z() == false) goto L15;
        com.yy.hiyo.channel.base.service.e0 r0 = i();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        int r3 = r2.mode;
    L13:
        if (ChannelDefine.f(r3) == true) goto L17;
        return true;
    L17:
        return false;
    L11:
        r3 = 1;
        goto L13
    L15:
        return false;
    }

    private final boolean w() {
        com.yy.hiyo.channel.base.service.e0 r0 = i();
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        if (r1.O(com.yy.appbase.account.b.n()) != true) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L12;
        return false;
    L12:
        if (com.yy.base.utils.d1.g("key_robot_title_red" + com.yy.appbase.account.b.n(), true) == false) goto L16;
        return true;
    L16:
        return false;
    L9:
        r2 = false;
        goto L10
    }

    private final void x(com.yy.hiyo.channel.base.service.e0 r5, final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r6) {
        com.yy.hiyo.channel.component.robot.e.a r0 = com.yy.hiyo.channel.component.robot.e.g;
        String r1 = r5.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.g(r1, r5.getOwnerUid(), new i0(r6, this));
    }

    private static final void y(com.yy.appbase.push.pushhiido.a r1, j0 r2, com.yy.hiyo.channel.component.robot.bean.a r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r3.a);
    L7:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L10;
        r1.onSuccess(r2.u());
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L7
    }

    private final boolean z() {
        long r0 = com.yy.appbase.account.b.n();
        int r2 = i().R2().yf().mode;
        if (r2 != 1) goto L5;
        d1 r3 = i().t3();
        if (r3 != null) goto L45;
    L47:
        boolean r4 = false;
    L48:
        if (r4 == false) goto L50;
    L41:
        return true;
    L50:
        if (i().t3().H1(r0) == 10) goto L41;
        return false;
    L45:
        if (r3.S1() != true) goto L47;
        r4 = true;
        goto L48
    L5:
        if (r2 == 14) goto L26;
        if (i().T2().Fa(r0) == false) goto L52;
        d1 r5 = i().t3();
        if (r5 != null) goto L11;
    L13:
        boolean r6 = false;
    L14:
        if (r6 == true) goto L41;
        if (i().t3().H1(r0) == 10) goto L41;
        d1 r1 = i().t3();
        if (r1 != null) goto L20;
    L22:
        boolean r7 = false;
    L23:
        if (r7 == true) goto L41;
        return false;
    L20:
        if (r1.N() != true) goto L22;
        r7 = true;
        goto L23
    L11:
        if (r5.S1() != true) goto L13;
        r6 = true;
        goto L14
    L52:
        return false;
    L26:
        if (i().T2().Fa(r0) == true) goto L41;
        d1 r8 = i().t3();
        if (r8 != null) goto L30;
    L32:
        boolean r9 = false;
    L33:
        if (r9 == true) goto L41;
        d1 r10 = i().t3();
        if (r10 != null) goto L37;
    L39:
        boolean r11 = false;
    L40:
        if (r11 == true) goto L41;
        return false;
    L37:
        if (r10.N() != true) goto L39;
        r11 = true;
        goto L40
    L30:
        if (r8.S1() != true) goto L32;
        r9 = true;
        goto L33
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.ROBOT;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        com.yy.hiyo.channel.base.service.e0 r4 = i();
        if (r4 != null) goto L5;
        return;
    L5:
        if (v() == false) goto L9;
        x(r4, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        t();
        com.yy.base.utils.d1.u("key_robot_title_red" + com.yy.appbase.account.b.n(), false);
    }
}
