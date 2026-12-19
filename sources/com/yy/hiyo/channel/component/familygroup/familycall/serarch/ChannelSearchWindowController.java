package com.yy.hiyo.channel.component.familygroup.familycall.serarch;

import android.os.Message;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.r;
import com.yy.hiyo.proto.callback.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetCinfoByVCIDReq;
import net.ihago.channel.srv.mgr.GetCinfoByVCIDRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelSearchWindowController extends r implements g {

    @NotNull
    private final String b;

    @Nullable
    private ChannelSearchWindow c;

    @Nullable
    private h d;

    public static final class a implements t {
        final /* synthetic */ ChannelSearchWindowController a;
        final /* synthetic */ CInfo b;

        a(ChannelSearchWindowController r1, CInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            m.d(ChannelSearchWindowController.yO(this.a), "getUserInfo error: " + r4 + ", code " + r5, new Object[0]);
            ChannelSearchWindowController.AO(this.a, kotlin.collections.r.m());
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            UserInfoKS r7 = (UserInfoKS) kotlin.collections.r.j0(r6);
            if (r7 != null) goto L5;
            ChannelSearchWindowController r8 = this.a;
            List r0 = kotlin.collections.r.m();
        L6:
            ChannelSearchWindowController.AO(r8, r0);
            return;
        L5:
            String r1 = this.b.cid;
            Intrinsics.checkNotNullExpressionValue(r1, "cInfo.cid");
            String r2 = this.b.ccute_info.vcid;
            Intrinsics.checkNotNullExpressionValue(r2, "cInfo.ccute_info.vcid");
            String r3 = r7.avatar;
            Intrinsics.checkNotNullExpressionValue(r3, "ownerInfo.avatar");
            String r9 = r7.nick;
            Intrinsics.checkNotNullExpressionValue(r9, "ownerInfo.nick");
            com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r4 = new com.yy.hiyo.channel.component.familygroup.familycall.serarch.a(r1, r2, r3, r9);
            r8 = this.a;
            r0 = kotlin.collections.r.e(r4);
            goto L6
        }
    }

    public static final class b extends k<GetCinfoByVCIDRes> {
        final /* synthetic */ ChannelSearchWindowController g;

        b(ChannelSearchWindowController r1) {
            this.g = r1;
            super("searchChannel");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetCinfoByVCIDRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d(ChannelSearchWindowController.yO(this.g), "searchChannel failed code: " + r5 + " , msg: " + r4, new Object[0]);
            ChannelSearchWindowController.AO(this.g, kotlin.collections.r.m());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetCinfoByVCIDRes) r1, r2, r4);
        }

        public void x(@NotNull GetCinfoByVCIDRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l(ChannelSearchWindowController.yO(this.g), "searchChannel code: " + r4, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            ChannelSearchWindowController r5 = this.g;
            CInfo r7 = r3.cinfo;
            Intrinsics.checkNotNullExpressionValue(r7, "res.cinfo");
            ChannelSearchWindowController.xO(r5, r7);
            return;
        L5:
            ChannelSearchWindowController.AO(this.g, kotlin.collections.r.m());
        }
    }

    public ChannelSearchWindowController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "ChannelSearchWindowController";
    }

    public static final /* synthetic */ void AO(ChannelSearchWindowController r0, List r1) {
        r0.EO(r1);
    }

    private final void BO(CInfo r5) {
        g0 r0 = (g0) getServiceManager().U(g0.class);
        Long r1 = r5.owner;
        Intrinsics.checkNotNullExpressionValue(r1, "cInfo.owner");
        r0.EB(r1.longValue(), new a(this, r5));
    }

    private final void CO() {
        ChannelSearchWindow r0 = this.c;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    private final void DO() {
        if (this.c != null) goto L5;
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        ChannelSearchWindow r0 = new ChannelSearchWindow(r1, this);
        r0.setSearchCallback(this);
        this.c = r0;
    L5:
        this.mWindowMgr.r(this.c, true);
    }

    private final void EO(final List<com.yy.hiyo.channel.component.familygroup.familycall.serarch.a> r2) {
        com.yy.weight.extensions.k.w(this, new ChannelSearchWindowController$refreshUi$1(this, r2));
    }

    private final void FO(String r3) {
        GetCinfoByVCIDReq r4 = new GetCinfoByVCIDReq.Builder().vcid(r3).build();
        com.yy.hiyo.proto.r.o().M(r4, new b(this));
    }

    public static final /* synthetic */ void xO(ChannelSearchWindowController r0, CInfo r1) {
        r0.BO(r1);
    }

    public static final /* synthetic */ String yO(ChannelSearchWindowController r0) {
        return r0.b;
    }

    public static final /* synthetic */ ChannelSearchWindow zO(ChannelSearchWindowController r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.serarch.g
    public void RH(@NotNull com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r2) {
        Intrinsics.checkNotNullParameter(r2, "searchItemInfo");
        CO();
        h r0 = this.d;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.serarch.g
    public void Tw(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "vCid");
        FO(r2);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.serarch.g
    public void d() {
        CO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        Object r5 = r4.obj;
        if ((r5 instanceof h) == false) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.component.familygroup.familycall.serarch.ISearchResultItemClickCallback");
        this.d = (h) r5;
        DO();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.d.w0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        this.c = null;
    }
}
