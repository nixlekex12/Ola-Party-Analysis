package com.yy.hiyo.tools.revenue;

import androidx.annotation.UiThread;
import androidx.lifecycle.d0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.module.radio.IRoomFloatPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.tools.revenue.argift.ArGiftPresenter;
import com.yy.hiyo.tools.revenue.calculator.AudioPkCalculatorPresenter;
import com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter;
import com.yy.hiyo.tools.revenue.cp.CpGiftPresenter;
import com.yy.hiyo.tools.revenue.cp.privilege.SeatCpPrivilegeGuidePresenter;
import com.yy.hiyo.tools.revenue.giftact.GiftActNotifyPresenter;
import com.yy.hiyo.tools.revenue.giftact.PrivilegeGuidePresenter;
import com.yy.hiyo.tools.revenue.giftmenu.GiftMenuPresenter;
import com.yy.hiyo.tools.revenue.giftmenuv2.longclick.LongClickGiftMenuNewPresenter;
import com.yy.hiyo.tools.revenue.giftwall.GiftWallPresenter;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.tools.revenue.redpacket.RoomRedPacketPresenter;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.tools.revenue.roomnotify.RoomNotifyPresenter;
import com.yy.hiyo.tools.revenue.seat.waitqueue.WaitingSeatPresenter;
import com.yy.hiyo.tools.revenue.seat.waitqueue.WaitingSeatService;
import com.yy.hiyo.tools.revenue.turntable.TurnTablePresenter;
import java.lang.reflect.GenericDeclaration;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@ChannelModuleEntry
public final class RevenueToolsModule implements com.yy.hiyo.channel.cbase.module.a, com.yy.hiyo.channel.cbase.module.e {

    public static final class a implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.channel.service.seat.b> {
        a() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.channel.service.seat.b b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new WaitingSeatService(r2);
        }
    }

    public RevenueToolsModule() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void a(@NotNull String r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(@NotNull AbsPlugin<?, ?> r2, @NotNull PAGE r3, @NotNull CONTEXT r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        com.yy.hiyo.channel.cbase.module.e.a.c(this, r2, r3, r4);
        if (r2.Nd().mode == 1) goto L16;
        r4.getPresenter(CalculatorPresenter.class);
        r4.getPresenter(TurnTablePresenter.class);
        r4.getPresenter(RoomRedPacketPresenter.class);
        r4.getPresenter(RoomFloatPresenter.class);
        r4.getPresenter(GiftActNotifyPresenter.class);
        r4.getPresenter(PrivilegeGuidePresenter.class);
        r4.getPresenter(RoomNotifyPresenter.class);
        r4.getPresenter(RoomPropPresenter.class);
        r4.getPresenter(GiftWallPresenter.class);
        r4.getPresenter(CpGiftPresenter.class);
        r4.getPresenter(SeatCpPrivilegeGuidePresenter.class);
        r4.getPresenter(GiftMenuPresenter.class);
        int r5 = r2.getChannel().R2().yf().mode;
        if (r5 != 14) goto L7;
    L12:
        GenericDeclaration r6 = ArGiftPresenter.class;
    L13:
        r4.getPresenter(r6);
    L14:
        r4.getPresenter(WaitingSeatPresenter.class);
        return;
    L7:
        if (r5 == 15) goto L12;
        if (r5 != 22) goto L14;
        r6 = LongClickGiftMenuNewPresenter.class;
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void c(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void d(boolean r1, @NotNull ChannelDetailInfo r2, @NotNull x r3, @NotNull EnterParam r4) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void e(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public boolean f(@NotNull j r1) {
        return com.yy.hiyo.channel.cbase.module.a.C1230a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        com.yy.hiyo.channel.cbase.module.a.C1230a.f(this, r2, r3, r4);
        r2.g(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "loader");
        Intrinsics.checkNotNullParameter(r3, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r2, r3);
        r3.a3(com.yy.hiyo.channel.service.seat.b.class, new a());
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r9) {
        Intrinsics.checkNotNullParameter(r9, "plugin");
        int r10 = r9.getChannel().R2().yf().mode;
        if (r10 == 16) goto L8;
        if (r10 == 17) goto L8;
        return j0.k(new Pair[]{o.a(IRevenueToolsModulePresenter.class, RevenueToolsModulePresenter.class), o.a(IRoomFloatPresenter.class, RoomFloatPresenter.class)});
    L8:
        return j0.k(new Pair[]{o.a(IRevenueToolsModulePresenter.class, RevenueToolsModulePresenter.class), o.a(CalculatorPresenter.class, AudioPkCalculatorPresenter.class), o.a(IRoomFloatPresenter.class, RoomFloatPresenter.class)});
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r1);
    }
}
