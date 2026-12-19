package com.yy.hiyo.channel.component.seat;

import androidx.lifecycle.t;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privnotify.PrivilegeData;
import net.ihago.money.api.privnotify.PrivilegeNotify;
import net.ihago.money.api.privnotify.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SeatAnimPresenterProxy extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<PrivilegeNotify> {
        final /* synthetic */ SeatAnimPresenterProxy a;

        b(SeatAnimPresenterProxy r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull PrivilegeNotify r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            com.yy.base.logger.m.l("SeatAnimPresenterProxy", "onNotify uri " + r6.uri, new Object[0]);
            Integer r0 = r6.uri;
            int r1 = Uri.UriPrivilegeData.getValue();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.intValue() != r1) goto L20;
            SeatAnimPresenterProxy r2 = this.a;
            PrivilegeData r7 = r6.privilege_info;
            Long r3 = null;
            if (r7 == null) goto L10;
            String r4 = r7.res_url;
        L11:
            if (r4 != null) goto L13;
            r4 = "";
        L13:
            if (r7 == null) goto L15;
            r3 = r7.uid;
        L15:
            if (r3 != null) goto L17;
            long r5 = 0;
        L18:
            SeatAnimPresenterProxy.jf(r2, r4, r5);
            return;
        L17:
            r5 = r3.longValue();
            goto L18
        L10:
            r4 = null;
            goto L11
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.privnotify";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((PrivilegeNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        i = new a(null);
    }

    public SeatAnimPresenterProxy() {
        this.h = new b(this);
    }

    public static final /* synthetic */ void jf(SeatAnimPresenterProxy r0, String r1, long r2) {
        r0.lf(r1, r2);
    }

    private final void lf(String r4, long r5) {
        com.yy.base.logger.m.l("SeatAnimPresenterProxy", "startSeatDownPrivilegeSvga url:" + r4 + ", uid: " + r5, new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((SeatPresenter) getPresenter(SeatPresenter.class)).sg(r5, 1000, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        kf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    public void kf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        com.yy.hiyo.proto.r.o().B(this.h);
        return;
    }

    public final void mf(int r7, @NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "splitSvga");
        if (ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class) != null) goto L5;
    L18:
        com.yy.base.logger.m.l("SeatAnimPresenterProxy", "startSeatFlyAnim chat seat flyType:" + r7 + ", receiverUid: " + r9, new Object[0]);
        ((SeatPresenter) getPresenter(SeatPresenter.class)).sg(r9, r7, r8);
        return;
    L5:
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L18;
        AbsPluginPresenter r0 = (AbsPluginPresenter) getPresenter(AbsPluginPresenter.class);
        boolean r1 = true;
        if (r0 == null) goto L15;
        t<Map<Long, FacePoint>> r2 = r0.kf();
        if (r2 == null) goto L15;
        Map<Long, FacePoint> r3 = r2.f();
        if (r3 == null) goto L15;
        if (r3.containsKey(Long.valueOf(r9)) != true) goto L15;
    L16:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("SeatAnimPresenterProxy", "startSeatFlyAnim game seat flyType:" + r7 + ", receiverUid: " + r9, new Object[0]);
        com.yy.appbase.data.f r10 = com.yy.appbase.data.f.e();
        r10.f("uid", Long.valueOf(r9));
        r10.f("animType", Integer.valueOf(r7));
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyVoiceRoomGiftAnim, r10.b());
        return;
    L15:
        r1 = false;
        goto L16
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.h);
    }
}
