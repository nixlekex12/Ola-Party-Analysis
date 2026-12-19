package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ic;
import com.yy.base.utils.x1;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.camera.base.ablum_select.listener.b {
        final /* synthetic */ com.yy.hiyo.camera.base.a a;
        final /* synthetic */ m0 b;

        b(com.yy.hiyo.camera.base.a r1, m0 r2) {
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
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void onBackPress() {
            super.onBackPress();
            this.a.Zq();
        }
    }

    static {
        e = new a(null);
    }

    public m0() {
    }

    private final void s() {
        l();
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.singleSelectMode = true;
        r0.maxCount = 1;
        r0.type = 5;
        r0.mMediaMode = 4;
        r0.styleType = 3;
        Map<String, Object> r1 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r1, "toolMap");
        r1.put("PAGESOURCE", "6");
        Map<String, Object> r2 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r2, "toolMap");
        r2.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        com.yy.appbase.permission.i r3 = new com.yy.appbase.permission.i(2);
        com.yy.hiyo.camera.base.d r4 = new com.yy.hiyo.camera.base.d(6, 1.0f);
        r4.h(r3);
        com.yy.hiyo.camera.base.a r5 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r5 == null) goto L6;
        r5.Ep("FTChannelBottomBar", r4, r0, new b(r5, this));
        return;
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_bottom_add_teamup_screenshot);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title…om_add_teamup_screenshot)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_pic);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SCREENSHOT;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super.e(r4, r5);
        String r6 = i().R2().yf().getPluginId();
        boolean r0 = i().t().baseInfo.sendPicSwitch;
        ic.b r1 = ic.b.a();
        if (r1 == null) goto L19;
        ic.c r2 = r1.d();
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.b() == true) goto L9;
        return;
    L9:
        if (r2.c() == null) goto L16;
        List<String> r3 = r2.c();
        if (r3 == null) goto L13;
        Boolean r7 = Boolean.valueOf(r3.contains(r6));
    L15:
        if (com.yy.appbase.extension.a.a(r7) == true) goto L16;
        return;
    L13:
        r7 = null;
    L16:
        if (r0 == false) goto L23;
        r5.onSuccess(t());
        return;
    L23:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        s();
    }
}
