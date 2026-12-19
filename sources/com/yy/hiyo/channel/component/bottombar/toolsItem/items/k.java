package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.g5;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.videochat.VideoChatPresenter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r2) {
            k.t(this.a, r2);
        }
    }

    public static final class b extends com.yy.hiyo.camera.base.ablum_select.listener.b {
        final /* synthetic */ com.yy.hiyo.camera.base.a a;
        final /* synthetic */ k b;

        b(com.yy.hiyo.camera.base.a r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void E7(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            ((VideoChatPresenter) this.b.k(VideoChatPresenter.class)).qf(r3);
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            super.V5();
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void i9(@NotNull List<com.yy.base.image.compress.a> r3) {
            Intrinsics.checkNotNullParameter(r3, "infos");
            super.i9(r3);
            if (com.yy.base.utils.r.f(r3) == true) goto L5;
            String[] r0 = {r3.get(0).b};
        L6:
            ((BottomPresenter) this.b.k(BottomPresenter.class)).Ph(r0);
            this.a.Zq();
            return;
        L5:
            r0 = new String[0];
            goto L6
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void onBackPress() {
            super.onBackPress();
            this.a.Zq();
        }
    }

    public k() {
    }

    public static /* synthetic */ void s(Ref$LongRef r0, com.yy.hiyo.channel.base.bean.k r1) {
        v(r0, r1);
    }

    public static final /* synthetic */ void t(k r0, MyChannelControlConfig r1) {
        r0.x(r1);
    }

    private final void u(com.yy.hiyo.channel.base.service.e0 r9) {
        l();
        boolean r1 = true;
        if (((BottomPresenter) k(BottomPresenter.class)).La() == 1) goto L5;
    L8:
        int r0 = 11;
        int r2 = -1;
        final Ref$LongRef r3 = new Ref$LongRef();
        r3.element = 3;
        if (r9.T2().T9() == true) goto L27;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L19;
        com.yy.hiyo.channel.base.l r5 = (com.yy.hiyo.channel.base.l) r4.U(com.yy.hiyo.channel.base.l.class);
        if (r5 == null) goto L19;
        MyChannelControlConfig r6 = r5.FK();
        if (r6 == null) goto L19;
        if (r6.showRecordInVoicePlugin != true) goto L19;
        boolean r7 = true;
    L20:
        if (r7 == false) goto L27;
        com.yy.hiyo.channel.base.service.w r10 = r9.Q();
        if (r10 == null) goto L24;
        r10.a9(new j(r3));
    L24:
        r0 = 16;
        com.yy.appbase.unifyconfig.config.a r11 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_VIDEO_MSG);
        if ((r11 instanceof g5) == false) goto L27;
        r2 = ((g5) r11).b();
    L19:
        r7 = false;
    L27:
        AlbumConfig r12 = AlbumConfig.getDefault();
        r12.mFocusMediaTab = 1;
        r12.mMediaMode = r0;
        long r8 = r3.element;
        if (r8 > 0) goto L31;
        r1 = false;
    L31:
        r12.videoDisable = r1;
        r12.groupVideoPermissionDays = r8;
        Map<String, Object> r13 = r12.toolMap;
        Intrinsics.checkNotNullExpressionValue(r13, "toolMap");
        r13.put("PAGESOURCE", "6");
        Map<String, Object> r14 = r12.toolMap;
        Intrinsics.checkNotNullExpressionValue(r14, "toolMap");
        r14.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        Map<String, Object> r15 = r12.toolMap;
        Intrinsics.checkNotNullExpressionValue(r15, "toolMap");
        r15.put("MAX_RECORD_TIME", Integer.valueOf(r2));
        com.yy.hiyo.camera.base.a r16 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        com.yy.hiyo.camera.base.d r17 = new com.yy.hiyo.camera.base.d(6, 1.0f);
        r17.h(new com.yy.appbase.permission.i(9));
        if (r16 == null) goto L34;
        r16.a7("FTChannelBottomBar", r17, r12, new b(r16, this));
    L34:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.d1();
        return;
    L5:
        if (((GuestLimitPresenter) k(GuestLimitPresenter.class)).qf() == false) goto L8;
        r();
    }

    private static final void v(Ref$LongRef r2, com.yy.hiyo.channel.base.bean.k r3) {
        Intrinsics.checkNotNullParameter(r2, "$groupVideoDays");
        if (r3 == null) goto L5;
        long r0 = r3.b();
    L6:
        r2.element = r0;
        return;
    L5:
        r0 = 3;
        goto L6
    }

    private final com.yy.hiyo.channel.base.bean.e w() {
        boolean r1 = true;
        if (i().R2().yf().mode == 1) goto L6;
        r1 = false;
    L6:
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r2 = com.yy.base.utils.x0.k(R.string.title_bottom_add_camera);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_bottom_add_camera)");
        r0.C(r2);
        if (r1 == false) goto L9;
        int r3 = R.drawable.icon_bottom_add_camera_gray;
    L10:
        r0.s(r3);
        if (r1 == true) goto L13;
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
    L13:
        return r0;
    L9:
        r3 = R.drawable.icon_bottom_add_camera;
        goto L10
    }

    private final void x(MyChannelControlConfig r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.showCameraInVoicePlugin == false) goto L8;
        h().onSuccess(w());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.CAMERA;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (i().R2().yf().mode != 1) goto L5;
        r3.onSuccess(w());
        return;
    L5:
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.base.l r5 = (com.yy.hiyo.channel.base.l) r4.U(com.yy.hiyo.channel.base.l.class);
        if (r5 == null) goto L13;
        r5.SJ(new a(this));
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        u(i());
    }
}
