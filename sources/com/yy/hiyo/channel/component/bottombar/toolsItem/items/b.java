package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.g5;
import com.yy.base.utils.x1;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.videochat.VideoChatPresenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r2) {
            b.t(this.a, r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.toolsItem.items.b$b, reason: collision with other inner class name */
    public static final class C1270b extends com.yy.hiyo.camera.base.ablum_select.listener.b {
        final /* synthetic */ com.yy.hiyo.camera.base.a a;
        final /* synthetic */ b b;

        C1270b(com.yy.hiyo.camera.base.a r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void L5(@Nullable String r4) {
            super.L5(r4);
            if (com.yy.base.utils.r.e(r4) == false) goto L7;
            com.yy.base.logger.m.d("BaseToolEvent", "chooseFromGallery onFinish path null", new Object[0]);
            return;
        L7:
            if (x1.A(r4) == false) goto L12;
            BottomPresenter r0 = (BottomPresenter) this.b.k(BottomPresenter.class);
            if (r0 == null) goto L13;
            Intrinsics.e(r4);
            r0.Ph(new String[]{r4});
            return;
        L13:
            return;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            super.V5();
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            VideoChatPresenter r0 = (VideoChatPresenter) this.b.k(VideoChatPresenter.class);
            if (r0 == null) goto L5;
            r0.qf(r3);
        L5:
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void onBackPress() {
            super.onBackPress();
            this.a.Zq();
        }
    }

    public b() {
    }

    public static /* synthetic */ void s(Ref$LongRef r0, com.yy.hiyo.channel.base.bean.k r1) {
        v(r0, r1);
    }

    public static final /* synthetic */ void t(b r0, MyChannelControlConfig r1) {
        r0.x(r1);
    }

    private final void u() {
        l();
        boolean r1 = true;
        if (((BottomPresenter) k(BottomPresenter.class)).La() == 1) goto L5;
    L8:
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L17;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L17;
        MyChannelControlConfig r3 = r2.FK();
        if (r3 == null) goto L17;
        if (r3.showRecordInVoicePlugin != true) goto L17;
        boolean r4 = true;
    L18:
        int r5 = -1;
        final Ref$LongRef r6 = new Ref$LongRef();
        r6.element = 3;
        if (r4 == false) goto L26;
        com.yy.hiyo.channel.base.service.w r7 = i().Q();
        if (r7 == null) goto L23;
        r7.a9(new com.yy.hiyo.channel.component.bottombar.toolsItem.items.a(r6));
    L23:
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_VIDEO_MSG);
        if ((r8 instanceof g5) == false) goto L26;
        r5 = ((g5) r8).b();
    L26:
        AlbumConfig r9 = AlbumConfig.getDefault();
        if (r4 == false) goto L29;
        int r10 = 1;
    L30:
        r9.type = r10;
        r9.mMediaMode = 4;
        r9.styleType = 3;
        Map<String, Object> r11 = r9.toolMap;
        Intrinsics.checkNotNullExpressionValue(r11, "toolMap");
        r11.put("PAGESOURCE", "6");
        Map<String, Object> r12 = r9.toolMap;
        Intrinsics.checkNotNullExpressionValue(r12, "toolMap");
        r12.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        long r13 = r6.element;
        if (r13 > 0) goto L34;
        r1 = false;
    L34:
        r9.videoDisable = r1;
        r9.groupVideoPermissionDays = r13;
        Map<String, Object> r14 = r9.toolMap;
        Intrinsics.checkNotNullExpressionValue(r14, "toolMap");
        r14.put("MAX_RECORD_TIME", Integer.valueOf(r5));
        com.yy.appbase.permission.i r15 = new com.yy.appbase.permission.i(2);
        com.yy.hiyo.camera.base.d r16 = new com.yy.hiyo.camera.base.d(6, 1.0f);
        r16.h(r15);
        com.yy.hiyo.camera.base.a r17 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r17 == null) goto L37;
        r17.Ep("FTChannelBottomBar", r16, r9, new C1270b(r17, this));
    L37:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y2();
        return;
    L29:
        r10 = 2;
    L17:
        r4 = false;
        goto L18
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
        String r2 = com.yy.base.utils.x0.k(R.string.title_bottom_add_photo);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_bottom_add_photo)");
        r0.C(r2);
        if (r1 == false) goto L9;
        int r3 = R.drawable.icon_bottom_add_photo_gray;
    L10:
        r0.s(r3);
        if (r1 == true) goto L13;
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
    L13:
        return r0;
    L9:
        r3 = R.drawable.icon_bottom_add_photo;
        goto L10
    }

    private final void x(MyChannelControlConfig r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.showAlbumInVoicePlugin == false) goto L8;
        h().onSuccess(w());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.PHOTO;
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
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        u();
        com.yy.hiyo.channel.base.service.plugin.a r4 = j().getChannel().R2();
        if (r4 == null) goto L7;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L7;
        boolean r6 = r5.isVideoMode();
    L8:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(2, r6);
        return;
    L7:
        r6 = false;
        goto L8
    }
}
