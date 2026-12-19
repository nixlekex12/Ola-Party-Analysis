package com.yy.hiyo.channel.plugins.party3d.switchscene;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hago.virtualscenelist.base.bean.SceneType;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.d;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.party3d.databinding.m;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dSceneSwitchPanel extends l {

    @NotNull
    private final String a;

    @Nullable
    private DefaultWindow b;

    @Nullable
    private c<com.yy.hiyo.channel.cbase.c> c;

    @NotNull
    private final m d;

    @NotNull
    private final j f;

    @NotNull
    private String g;

    @NotNull
    private ScenePanelType h;

    public static final class a implements com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a {
        final /* synthetic */ Party3dSceneSwitchPanel a;
        final /* synthetic */ ScenePanelType b;
        final /* synthetic */ c<com.yy.hiyo.channel.cbase.c> c;

        a(Party3dSceneSwitchPanel r1, ScenePanelType r2, c<com.yy.hiyo.channel.cbase.c> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        @NotNull
        public h W() {
            c r0 = Party3dSceneSwitchPanel.V(this.a);
            Intrinsics.e(r0);
            h r1 = r0.getDialogLinkManager();
            Intrinsics.checkNotNullExpressionValue(r1, "mvpContext!!.dialogLinkManager");
            return r1;
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        public void X(@NotNull String r2, @NotNull VirtualSceneListItemInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "sceneId");
            Intrinsics.checkNotNullParameter(r3, "itemInfo");
            Party3dSceneSwitchPanel.W(this.a, r2);
            if (this.b != ScenePanelType.SWITCH) goto L30;
            c r4 = Party3dSceneSwitchPanel.V(this.a);
            String r0 = null;
            if (r4 == null) goto L13;
            e0 r5 = r4.getChannel();
            if (r5 == null) goto L13;
            com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
            if (r6 == null) goto L13;
            ChannelPluginData r7 = r6.yf();
            if (r7 == null) goto L13;
            String r8 = r7.getPluginId();
        L15:
            if (TextUtils.isEmpty(r8) == true) goto L28;
            c r9 = Party3dSceneSwitchPanel.V(this.a);
            if (r9 == null) goto L26;
            e0 r10 = r9.getChannel();
            if (r10 == null) goto L26;
            com.yy.hiyo.channel.base.service.plugin.a r11 = r10.R2();
            if (r11 == null) goto L26;
            ChannelPluginData r12 = r11.yf();
            if (r12 == null) goto L26;
            r0 = r12.getPluginId();
        L26:
            if (Intrinsics.c(r0, r2) == false) goto L28;
            return;
        L28:
            this.a.g0(r2);
            this.a.b0();
            return;
        L13:
            r8 = null;
            goto L15
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        public void Y(@NotNull Function1<? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            r2.invoke(Boolean.valueOf(this.c.getChannel().M2().J1().a().getTeam().d()));
        }
    }

    public static final class b implements x {
        final /* synthetic */ Party3dSceneSwitchPanel a;

        b(Party3dSceneSwitchPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            this.a.b0();
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannelId());
            this.a.Z();
            com.yy.hiyo.channel.cbase.module.party3d.a.a.f();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.hiyo.channel.cbase.module.party3d.a.a.e();
        }
    }

    public Party3dSceneSwitchPanel(@Nullable Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        m r7 = m.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        this.d = r7;
        this.f = k.b(Party3dSceneSwitchPanel$sceneListService$2.INSTANCE);
        this.g = "";
        this.h = ScenePanelType.SWITCH;
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        setContent(r7.b(), r8);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        c0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = m.c(r9, this, false);
        goto L7
    }

    public static /* synthetic */ void U(Party3dSceneSwitchPanel r0, View r1) {
        d0(r0, r1);
    }

    public static final /* synthetic */ c V(Party3dSceneSwitchPanel r0) {
        return r0.c;
    }

    public static final /* synthetic */ void W(Party3dSceneSwitchPanel r0, String r1) {
        r0.g = r1;
    }

    private final void X(ScenePanelType r5) {
        c<com.yy.hiyo.channel.cbase.c> r0 = this.c;
        String r1 = null;
        if (r0 == null) goto L11;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L11;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L11;
        String r6 = r4.getPluginId();
    L12:
        if (r6 != null) goto L14;
        r6 = "";
    L14:
        this.g = r6;
        c<com.yy.hiyo.channel.cbase.c> r7 = this.c;
        if (r7 == null) goto L35;
        com.duowan.hago.virtualscenelist.base.bean.a r8 = new com.duowan.hago.virtualscenelist.base.bean.a();
        com.yy.hiyo.channel.base.service.plugin.a r9 = r7.getChannel().R2();
        if (r9 == null) goto L21;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L21;
        r1 = r10.getPluginId();
    L21:
        r8.k(r1);
        r8.j(r7.getChannel().e());
        ScenePanelType r11 = ScenePanelType.SWITCH;
        if (r5 != r11) goto L24;
        boolean r12 = true;
    L25:
        r8.p(r12);
        if (r5 != r11) goto L28;
        int r13 = 2;
    L29:
        r8.m(r13);
        if (r5 != ScenePanelType.UPGRADE) goto L32;
        SceneType r14 = SceneType.ONLY_PAY_MANAGE;
    L33:
        r8.n(r14);
        r8.i(new a(this, r5, r7));
        r8.o(-16777216);
        d r15 = getSceneListService();
        FragmentActivity r16 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "this.context");
        this.d.c.c(r15.WK(r16, r8).getView());
        return;
    L32:
        r14 = SceneType.ALL;
        goto L33
    L28:
        r13 = 3;
        goto L29
    L24:
        r12 = false;
        goto L25
    L35:
        return;
    L11:
        r6 = null;
        goto L12
    }

    private final void Y() {
        if (this.h != ScenePanelType.UPGRADE) goto L11;
        com.yy.appbase.ui.dialog.e0 r0 = new com.yy.appbase.ui.dialog.e0();
        r0.p(false);
        String r1 = x0.k(R.string.party3d_scene_confirm_upgrade);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.party3d_scene_confirm_upgrade)");
        r0.w(r1);
        String r2 = x0.k(R.string.party3d_scene_whether_upgrade);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(\n             …upgrade\n                )");
        r0.q(r2);
        r0.n(new b(this));
        c<com.yy.hiyo.channel.cbase.c> r3 = this.c;
        if (r3 == null) goto L9;
        h r4 = r3.getDialogLinkManager();
        if (r4 == null) goto L9;
        r4.x(r0);
    L9:
        com.yy.hiyo.channel.cbase.module.party3d.a.a.g();
        return;
    }

    private static final void d0(Party3dSceneSwitchPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Y();
    }

    private final d getSceneListService() {
        return (d) this.f.getValue();
    }

    public final void Z() {
        if (TextUtils.isEmpty(this.g) == true) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.M0;
        Bundle r1 = new Bundle();
        r1.putString("gid", this.g);
        r1.putBoolean("sceneUpgrade", true);
        r1.putBoolean("skipConfirm", true);
        r0.setData(r1);
        v.r().v(r0);
        return;
    }

    public final void b0() {
        DefaultWindow r0 = this.b;
        if (r0 == null) goto L7;
        com.yy.framework.core.ui.e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.b = null;
    }

    public final void c0() {
        this.d.b.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.switchscene.a(this));
    }

    public final void f0(@NotNull DefaultWindow r4, @NotNull c<com.yy.hiyo.channel.cbase.c> r5, @NotNull ScenePanelType r6) {
        Intrinsics.checkNotNullParameter(r4, "window");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "type");
        YYTextView r0 = this.d.d;
        ScenePanelType r1 = ScenePanelType.UPGRADE;
        if (r6 != r1) goto L5;
        int r2 = R.string.party3d_choose_my_scene;
    L6:
        r0.setText(x0.k(r2));
        this.h = r6;
        this.b = r4;
        this.c = r5;
        r4.getPanelLayer().xc(this, true);
        YYTextView r7 = this.d.b;
        if (r6 != r1) goto L9;
        int r8 = 0;
    L10:
        r7.setVisibility(r8);
        X(r6);
        return;
    L9:
        r8 = 8;
        goto L10
    L5:
        r2 = R.string.party3d_menu_switch;
        goto L6
    }

    public final void g0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, UserInfoKS.kvo_scene);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.M;
        r0.obj = r3;
        v.r().v(r0);
    }

    @NotNull
    public final String getChannelId() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }
}
