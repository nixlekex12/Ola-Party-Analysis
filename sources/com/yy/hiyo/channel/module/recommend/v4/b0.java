package com.yy.hiyo.channel.module.recommend.v4;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.EBannerLocation;
import net.ihago.money.api.appconfigcenter.GetRoomBannersByLocationReq;
import net.ihago.money.api.appconfigcenter.GetRoomBannersByLocationRsp;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends androidx.lifecycle.d0 {

    @NotNull
    private final com.yy.hiyo.channel.base.l a;

    @NotNull
    private final androidx.lifecycle.t<DiscoveryChannelWindow.State> b;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.j>> c;

    @NotNull
    private final androidx.lifecycle.t<com.yy.appbase.recommend.bean.b> d;

    public static final class a extends com.yy.hiyo.proto.callback.k<GetRoomBannersByLocationRsp> {
        final /* synthetic */ b0 g;

        a(b0 r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomBannersByLocationRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomBannersByLocationRsp) r1, r2, r4);
        }

        public void x(@NotNull GetRoomBannersByLocationRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L8;
            List<RoomBanner> r5 = r3.banners;
            Intrinsics.checkNotNullExpressionValue(r5, "res.banners");
            RoomBanner r7 = (RoomBanner) kotlin.collections.r.k0(r5, 0);
            if (r7 == null) goto L9;
            androidx.lifecycle.t<com.yy.appbase.recommend.bean.b> r8 = this.g.Xe();
            com.yy.appbase.recommend.bean.b r9 = new com.yy.appbase.recommend.bean.b(String.valueOf(r7.id));
            String r10 = r7.banner_pic;
            Intrinsics.checkNotNullExpressionValue(r10, "it.banner_pic");
            r9.g(r10);
            String r11 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r11, "it.jump_url");
            r9.f(r11);
            Long r12 = r7.begin_time;
            Intrinsics.checkNotNullExpressionValue(r12, "it.begin_time");
            r9.d(r12.longValue());
            Long r13 = r7.end_time;
            Intrinsics.checkNotNullExpressionValue(r13, "it.end_time");
            r9.e(r13.longValue());
            r8.q(r9);
            return;
        L9:
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends com.yy.appbase.recommend.bean.j>> {
        final /* synthetic */ b0 a;

        b(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.appbase.recommend.bean.j> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("DiscoveryChannelVM", "request group tab error. errorCode:" + r2 + " msg:" + r3, new Object[0]);
            this.a.Ze().q(DiscoveryChannelWindow.State.ERROR);
        }

        public void a(@Nullable List<com.yy.appbase.recommend.bean.j> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 != null) goto L7;
            com.yy.base.logger.m.l("DiscoveryChannelVM", "request group tab is null", new Object[0]);
            androidx.lifecycle.t<DiscoveryChannelWindow.State> r4 = this.a.Ze();
            DiscoveryChannelWindow.State r5 = DiscoveryChannelWindow.State.ERROR;
        L5:
            r4.q(r5);
            return;
        L7:
            this.a.Ye().q(r2);
            r4 = this.a.Ze();
            r5 = DiscoveryChannelWindow.State.DATA;
            goto L5
        }
    }

    public b0() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().getService…enterService::class.java)");
        this.a = (com.yy.hiyo.channel.base.l) r0;
        this.b = new androidx.lifecycle.t();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        bf();
    }

    private final void af() {
        GetRoomBannersByLocationReq r0 = new GetRoomBannersByLocationReq.Builder().location(Integer.valueOf(EBannerLocation.LOCATION_GROUP_DISCOVERY.getValue())).build();
        com.yy.hiyo.proto.r.o().H(r0, new a(this));
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.appbase.recommend.bean.b> Xe() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.j>> Ye() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<DiscoveryChannelWindow.State> Ze() {
        return this.b;
    }

    public final void bf() {
        DiscoveryChannelWindow.State r0 = this.b.f();
        DiscoveryChannelWindow.State r1 = DiscoveryChannelWindow.State.LOADING;
        if (r0 != r1) goto L5;
        return;
    L5:
        this.b.q(r1);
        af();
        this.a.hx(new b(this));
    }
}
