package com.yy.hiyo.plugintools.throwthunder.service;

import android.content.Context;
import android.os.SystemClock;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.throwthunder.ECode;
import net.ihago.money.api.throwthunder.EndGameReq;
import net.ihago.money.api.throwthunder.GameStatus;
import net.ihago.money.api.throwthunder.GetGameMicsReq;
import net.ihago.money.api.throwthunder.GetMicThunderReq;
import net.ihago.money.api.throwthunder.GetPgInfoReq;
import net.ihago.money.api.throwthunder.GetPgInfoRes;
import net.ihago.money.api.throwthunder.MicThunderMsg;
import net.ihago.money.api.throwthunder.Reason;
import net.ihago.money.api.throwthunder.StartGameReq;
import net.ihago.money.api.throwthunder.ThunderMsg;
import net.ihago.money.api.throwthunder.ThunderResMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ThrowThunderService extends b {

    @Nullable
    private d d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @SourceDebugExtension
    public static final class a implements c {
        final /* synthetic */ ThrowThunderService a;

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.throwthunder.service.ThrowThunderService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2244a implements Runnable {
            final /* synthetic */ ThrowThunderService a;
            final /* synthetic */ int b;
            final /* synthetic */ ThunderResMsg c;

            public RunnableC2244a(ThrowThunderService r1, int r2, ThunderResMsg r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ThrowThunderData r0 = this.a.a();
                r0.status2ThunderGameStatus(this.b);
                r0.setThunderUser(null);
                r0.setThunderUserEndTime(null);
                UserInfo r2 = this.c.info;
                Intrinsics.checkNotNullExpressionValue(r2, "msg.info");
                Boolean r3 = this.c.is_stand_up;
                Intrinsics.checkNotNullExpressionValue(r3, "msg.is_stand_up");
                boolean r4 = r3.booleanValue();
                Boolean r5 = this.c.is_run;
                Intrinsics.checkNotNullExpressionValue(r5, "msg.is_run");
                r0.setResult(new com.yy.hiyo.plugintools.throwthunder.data.b(r2, r4, r5.booleanValue(), false));
            }
        }

        a(ThrowThunderService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.throwthunder.service.c
        public void a(int r2, int r3) {
            ThrowThunderData r0 = this.a.a();
            r0.status2ThunderGameStatus(r2);
            r0.clearData();
            ThrowThunderService.Th(this.a, r3);
        }

        @Override // com.yy.hiyo.plugintools.throwthunder.service.c
        public void b() {
            this.a.a().setGuide(new com.yy.hiyo.plugintools.throwthunder.data.a(System.currentTimeMillis(), false));
        }

        @Override // com.yy.hiyo.plugintools.throwthunder.service.c
        public void c(int r3, @NotNull ThunderResMsg r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            u.X(new RunnableC2244a(this.a, r3, r4), 1000);
            ThrowThunderService.Th(this.a, r5);
        }

        @Override // com.yy.hiyo.plugintools.throwthunder.service.c
        public void d(int r3, @Nullable MicThunderMsg r4) {
            if (r3 != GameStatus.ReadyGame.getValue()) goto L5;
            this.a.a().setReadyInterval(5);
        L5:
            ThrowThunderService.Wh(this.a, r3, r4);
        }

        @Override // com.yy.hiyo.plugintools.throwthunder.service.c
        public void e(long r11) {
            if (this.a.a().isPlaying() == false) goto L20;
            ThrowThunderData r0 = this.a.a();
            long r2 = SystemClock.elapsedRealtime() + (((long) 1000) * r11);
            ThunderMsg r4 = this.a.a().getThunderUser();
            Long r5 = null;
            if (r4 == null) goto L7;
            Long r6 = r4.uid;
        L8:
            long r7 = 0;
            if (r6 != null) goto L11;
            long r8 = 0;
        L12:
            r0.setThunderUserEndTime(new com.yy.hiyo.plugintools.throwthunder.data.c(r2, r8));
            StringBuilder r1 = new StringBuilder();
            r1.append("uid: ");
            ThunderMsg r3 = this.a.a().getThunderUser();
            if (r3 == null) goto L15;
            r5 = r3.uid;
        L15:
            if (r5 == null) goto L18;
            r7 = r5.longValue();
        L18:
            r1.append(r7);
            r1.append(" thunder.interval: ");
            r1.append(r11);
            m.b("ThrowThunderService", r1.toString(), new Object[0]);
            return;
        L11:
            r8 = r6.longValue();
            goto L12
        L7:
            r6 = null;
            goto L8
        }
    }

    public ThrowThunderService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.f = k.b(ThrowThunderService$rpcService$2.INSTANCE);
        this.g = k.b(ThrowThunderService$_data$2.INSTANCE);
    }

    public static final /* synthetic */ void Nh(ThrowThunderService r0, int r1) {
        r0.ci(r1);
    }

    public static final /* synthetic */ void Th(ThrowThunderService r0, int r1) {
        r0.fi(r1);
    }

    public static final /* synthetic */ void Wh(ThrowThunderService r0, int r1, MicThunderMsg r2) {
        r0.gi(r1, r2);
    }

    private final net.ihago.money.api.throwthunder.a Zh() {
        return (net.ihago.money.api.throwthunder.a) this.f.getValue();
    }

    private final ThrowThunderData bi() {
        return (ThrowThunderData) this.g.getValue();
    }

    private final void ci(int r2) {
        if (r2 != ECode.ECode_Mic_User_NotEnough.getValue()) goto L7;
        Context r3 = g.b;
        int r0 = R.string.tips_throw_thunder_member_not_allow;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ECode.ECode_On_Game.getValue()) goto L10;
        r3 = g.b;
        r0 = R.string.in_game;
        goto L5
    }

    private final void fi(int r3) {
        if (r3 != Reason.SwitchMod.getValue()) goto L10;
        if (this.a.t3().O(com.yy.appbase.account.b.n()) == false) goto L7;
        Context r4 = g.b;
        int r0 = R.string.throw_thunder_plugin_no_support_master;
    L8:
        ToastUtils.l(r4, r0);
        return;
    L7:
        r4 = g.b;
        r0 = R.string.throw_thunder_plugin_no_support;
        goto L8
    L10:
        if (r3 == Reason.ReduceMic.getValue()) goto L12;
        boolean r1 = true;
        if (r3 != Reason.CalculateFail.getValue()) goto L19;
    L22:
        if (r1 == false) goto L25;
        r4 = g.b;
        r0 = R.string.throw_thunder_error_interrupt;
        goto L8
    L25:
        return;
    L19:
        if (r3 == Reason.UserNotEnough.getValue()) goto L22;
        r1 = false;
        goto L22
    L12:
        if (this.a.t3().O(com.yy.appbase.account.b.n()) == false) goto L14;
        r4 = g.b;
        r0 = R.string.throw_thunder_plugin_seat_changed_master;
        goto L8
    L14:
        r4 = g.b;
        r0 = R.string.throw_thunder_plugin_seat_changed;
        goto L8
    }

    private final void gi(int r8, MicThunderMsg r9) {
        ThrowThunderData r0 = a();
        r0.status2ThunderGameStatus(r8);
        if (r9 == null) goto L9;
        Boolean r10 = r9.is_stand_up;
        Intrinsics.checkNotNullExpressionValue(r10, "msg.is_stand_up");
        r0.setStandUp(r10.booleanValue());
        com.yy.base.event.kvo.list.a<Long> r11 = r0.getGameMics();
        r11.clear();
        List<Long> r1 = r9.mics;
        Intrinsics.checkNotNullExpressionValue(r1, "msg.mics");
        if ((!r1.isEmpty()) == false) goto L7;
        r11.addAll(r9.mics);
    L7:
        r0.setThunderUser(r9.thunder);
        long r2 = SystemClock.elapsedRealtime() + (r9.thunder.interval.longValue() * ((long) 1000));
        Long r12 = r9.thunder.uid;
        Intrinsics.checkNotNullExpressionValue(r12, "msg.thunder.uid");
        r0.setThunderUserEndTime(new com.yy.hiyo.plugintools.throwthunder.data.c(r2, r12.longValue()));
        return;
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void C(@Nullable final Function2<? super Integer, ? super String, Unit> r4) {
        EndGameReq r0 = new EndGameReq.Builder().cid(this.a.e()).build();
        net.ihago.money.api.throwthunder.a r1 = Zh();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).d(this.a.e()).a().a(new ThrowThunderService$endGame$1(r4)).a(new ThrowThunderService$endGame$2(r4));
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void L4(@Nullable final Function2<? super Integer, ? super String, Unit> r4) {
        if (this.a.R2().yf().mode != 21) goto L5;
        List<Long> r0 = new ArrayList();
        r0.add(1L);
        r0.add(2L);
    L6:
        StartGameReq r1 = new StartGameReq.Builder().cid(this.a.e()).plugin_type(Integer.valueOf(this.a.R2().yf().mode)).mics(r0).is_stand_up(Boolean.valueOf(a().isStandUp())).is_first(Boolean.FALSE).build();
        net.ihago.money.api.throwthunder.a r2 = Zh();
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        r2.e(r1).d(this.a.e()).a().a(new ThrowThunderService$restartGame$1(r4)).a(new ThrowThunderService$restartGame$2(r4, this));
        return;
    L5:
        r0 = a().getGameMics();
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void R9(@Nullable final Function2<? super Integer, ? super String, Unit> r4) {
        GetMicThunderReq r0 = new GetMicThunderReq.Builder().cid(this.a.e()).plugin_type(Integer.valueOf(this.a.R2().yf().mode)).build();
        net.ihago.money.api.throwthunder.a r1 = Zh();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).d(this.a.e()).a().a(new ThrowThunderService$getMicThunder$1(this, r4)).a(new ThrowThunderService$getMicThunder$2(r4));
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    @NotNull
    public ThrowThunderData a() {
        return bi();
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void e(@NotNull final Function1<? super GetPgInfoRes, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetPgInfoReq r0 = new GetPgInfoReq.Builder().cid(this.a.e()).build();
        net.ihago.money.api.throwthunder.a r1 = Zh();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.d(r0).d(this.a.e()).a().a(new ThrowThunderService$getPgInfo$1(r4)).a(ThrowThunderService$getPgInfo$2.INSTANCE);
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void i() {
        d r0 = this.d;
        if (r0 == null) goto L5;
        r.o().S(r0);
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void i3(@NotNull final List<Long> r4, final boolean r5, @Nullable final Function2<? super Integer, ? super String, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "micList");
        StartGameReq r0 = new StartGameReq.Builder().cid(this.a.e()).plugin_type(Integer.valueOf(this.a.R2().yf().mode)).mics(r4).is_stand_up(Boolean.valueOf(r5)).is_first(Boolean.TRUE).build();
        net.ihago.money.api.throwthunder.a r1 = Zh();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.e(r0).d(this.a.e()).a().a(new ThrowThunderService$startGame$1(this, r5, r6, r4)).a(new ThrowThunderService$startGame$2(this, r6));
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void m() {
        if (this.d != null) goto L5;
        this.d = new d(new a(this));
    L5:
        r.o().B(this.d);
    }

    @Override // com.yy.hiyo.plugintools.throwthunder.service.a
    public void yg() {
        GetGameMicsReq r0 = new GetGameMicsReq.Builder().cid(this.a.e()).build();
        net.ihago.money.api.throwthunder.a r1 = Zh();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).d(this.a.e()).a().a(new ThrowThunderService$getGameMics$1(this)).a(ThrowThunderService$getGameMics$2.INSTANCE);
    }
}
