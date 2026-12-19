package com.yy.hiyo.tools.revenue.calculator;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import common.Header;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.room.api.calculator.CalculatorBcUri;
import net.ihago.room.api.calculator.CalculatorNotify;
import net.ihago.room.api.calculator.CharmValue;
import net.ihago.room.api.calculator.CharmValueRaiseNotify;
import net.ihago.room.api.calculator.CloseRoomCalculatorReq;
import net.ihago.room.api.calculator.CloseRoomCalculatorRes;
import net.ihago.room.api.calculator.DataExt;
import net.ihago.room.api.calculator.EPlayType;
import net.ihago.room.api.calculator.GetRoomCalculatorReq;
import net.ihago.room.api.calculator.GetRoomCalculatorRes;
import net.ihago.room.api.calculator.OpenRoomCalculatorReq;
import net.ihago.room.api.calculator.OpenRoomCalculatorRes;
import net.ihago.room.api.calculator.ResetRoomCalculatorReq;
import net.ihago.room.api.calculator.ResetRoomCalculatorRes;
import net.ihago.room.api.calculator.RetCode;
import net.ihago.room.api.calculator.SpecialEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class CalculatorPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.framework.core.t {
    private String h;
    private boolean i;
    private com.yy.hiyo.tools.revenue.calculator.a j;
    private SVGAImageView k;
    private com.yy.appbase.degrade.c l;
    private com.yy.appbase.degrade.b<Boolean> m;
    private com.yy.hiyo.mvp.base.j.a<CalculatorNotify> n;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b a;
        final /* synthetic */ CalculatorPresenter b;

        a(CalculatorPresenter r1, com.yy.hiyo.channel.cbase.tools.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "roomId null");
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<ResetRoomCalculatorRes> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b f;
        final /* synthetic */ CalculatorPresenter g;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "message null");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter$b$b, reason: collision with other inner class name */
        class RunnableC2365b implements Runnable {
            final /* synthetic */ ResetRoomCalculatorRes a;
            final /* synthetic */ b b;

            RunnableC2365b(b r1, ResetRoomCalculatorRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.b(this.a.result.errcode.longValue(), this.a.result.errmsg);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ b a;

            c(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                com.yy.hiyo.channel.cbase.tools.b r1 = r0.f;
                if (r1 == null) goto L6;
                r1.onSuccess(r0.d);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ b a;

            d(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.b(-1, "time out");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            e(b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        b(CalculatorPresenter r1, String r2, com.yy.hiyo.channel.cbase.tools.b r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTCalculator", "reset roomId:%s error, code:%s, reason:%s, currentRoomId:%s", new Object[]{this.d, Integer.valueOf(r6), r5, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new e(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "reset roomId:%s timeout, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull ResetRoomCalculatorRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull ResetRoomCalculatorRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (this.g.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r4 != null) goto L10;
            com.yy.base.featurelog.d.b("FTCalculator", "reset roomId:%s onResponse message null, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L10:
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L13;
            com.yy.base.taskexecutor.u.W(new RunnableC2365b(this, r4));
            Result r6 = r4.result;
            com.yy.base.featurelog.d.b("FTCalculator", "reset roomId:%s onResponse result error code:%s, error msg:%s, currentRoomId:%s", new Object[]{this.d, r6.errcode, r6.errmsg, CalculatorPresenter.kf(this.g)});
            return;
        L13:
            com.yy.base.featurelog.d.b("FTCalculator", "reset roomId:%s onResponse success, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new c(this));
        }
    }

    class c implements com.yy.hiyo.channel.cbase.tools.b {
        final /* synthetic */ int a;
        final /* synthetic */ CalculatorPresenter b;

        c(CalculatorPresenter r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.tools.b
        public void b(long r3, String r5) {
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager() == null) goto L6;
            ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager().a();
        L6:
            if (r3 != RetCode.kCalculatorCodeNotPrivilege.getValue()) goto L10;
            Context r4 = com.yy.base.g.b;
            int r6 = R.string.short_tips_only_master_can_open;
        L8:
            ToastUtils.l(r4, r6);
            return;
        L10:
            if (r3 != RetCode.kCalculatorCodeInGame.getValue()) goto L13;
            r4 = com.yy.base.g.b;
            r6 = R.string.short_tips_cur_mode_can_not_open;
            goto L8
        L13:
            if (r3 != RetCode.kCalculatorCodeNobody.getValue()) goto L16;
            r4 = com.yy.base.g.b;
            r6 = R.string.short_tips_cannot_open_with_no_user;
            goto L8
        L16:
            if (r3 != RetCode.kCalculatorCodeOpening.getValue()) goto L18;
            r4 = com.yy.base.g.b;
            r6 = R.string.short_tips_calcu_had_open;
            goto L8
        L18:
            r4 = ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext();
            r6 = R.string.tips_unknown_error;
            goto L8
        }

        @Override // com.yy.hiyo.channel.cbase.tools.b
        public void onSuccess(String r8) {
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager() == null) goto L6;
            ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager().a();
        L6:
            if (TextUtils.isEmpty(CalculatorPresenter.kf(this.b)) == true) goto L10;
            if (CalculatorPresenter.kf(this.b).equals(r8) == true) goto L10;
        L11:
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId not right, currentRoomId:%s, roomId:%s", new Object[]{CalculatorPresenter.kf(this.b), r8});
            return;
        L10:
            if (this.b.isDestroyed() == true) goto L11;
            boolean r0 = d1.g("key_calculator_instruction_showed", false);
            if (r0 == true) goto L19;
            if (this.a != EPlayType.PlayTypeCharm.getValue()) goto L19;
            com.yy.base.featurelog.d.b("FTCalculator", "first open", new Object[0]);
            new com.yy.hiyo.tools.revenue.calculator.ui.d(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext()).show();
            d1.u("key_calculator_instruction_showed", true);
            d1.u("key_calculator_instruction_showed_new", true);
            RoomTrack.INSTANCE.calculatorInstructionShow(this.b.getChannel().e());
        L26:
            if (CalculatorPresenter.xf(this.b) != null) goto L28;
        L31:
            this.b.getChannel().Q2().Z9();
            this.b.getChannel().Q2().W4(true, this.a);
            CalculatorPresenter.wf(this.b);
            return;
        L28:
            if (CalculatorPresenter.yf(this.b) == null) goto L31;
            if (r0 == true) goto L31;
            CalculatorPresenter.xf(this.b).b8(CalculatorPresenter.yf(this.b).e(this.b.getChannel().e(), x0.k(R.string.tips_calculator_play_msg)));
        L19:
            if (d1.e("key_calculator_instruction_showed_new") == true) goto L26;
            if (this.a != EPlayType.PlayTypeCharm.getValue()) goto L26;
            if (d1.g("key_calculator_instruction_level_up", false) == true) goto L26;
            d1.u("key_calculator_instruction_level_up", true);
            new com.yy.hiyo.tools.revenue.calculator.ui.e(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext()).show();
            goto L26
        }
    }

    class d implements t {
        final /* synthetic */ CalculatorPresenter a;

        class a implements com.yy.hiyo.channel.cbase.tools.b {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.cbase.tools.b
            public void b(long r1, String r3) {
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.a.getMvpContext()).getContext(), R.string.check_network_and_retry);
            }

            @Override // com.yy.hiyo.channel.cbase.tools.b
            public void onSuccess(String r4) {
                if (TextUtils.isEmpty(CalculatorPresenter.kf(this.a.a)) == true) goto L7;
                if (CalculatorPresenter.kf(this.a.a).equals(r4) == true) goto L7;
            L8:
                com.yy.base.featurelog.d.b("FTCalculator", "reset roomId not right, currentRoomId:%s, roomId:%s", new Object[]{CalculatorPresenter.kf(this.a.a), r4});
                return;
            L7:
                if (this.a.a.isDestroyed() == true) goto L8;
                this.a.a.getChannel().Q2().Z9();
                CalculatorPresenter.wf(this.a.a);
            }
        }

        class b implements com.yy.hiyo.channel.cbase.tools.b {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.cbase.tools.b
            public void b(long r1, String r3) {
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.a.getMvpContext()).getContext(), R.string.check_network_and_retry);
            }

            @Override // com.yy.hiyo.channel.cbase.tools.b
            public void onSuccess(String r4) {
                if (TextUtils.isEmpty(CalculatorPresenter.kf(this.a.a)) == true) goto L7;
                if (CalculatorPresenter.kf(this.a.a).equals(r4) == true) goto L7;
            L8:
                com.yy.base.featurelog.d.b("FTCalculator", "close roomId not right, currentRoomId:%s, roomId:%s", new Object[]{CalculatorPresenter.kf(this.a.a), r4});
                return;
            L7:
                if (this.a.a.isDestroyed() == true) goto L8;
                this.a.a.getChannel().Q2().Z9();
                this.a.a.getChannel().Q2().W4(false, EPlayType.PlayTypeCharm.getValue());
                this.a.a.getChannel().Q2().setHatOpen(false);
                CalculatorPresenter.wf(this.a.a);
            }
        }

        d(CalculatorPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter.t
        public void V2() {
            RoomTrack.INSTANCE.calculatorPopResetClick(CalculatorPresenter.kf(this.a));
            if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext()) == true) goto L6;
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.check_network_and_retry);
            com.yy.base.featurelog.d.b("FTCalculator", "onReset not network", new Object[0]);
            return;
        L6:
            CalculatorPresenter r0 = this.a;
            r0.Tf(CalculatorPresenter.kf(r0), new a(this));
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter.t
        public void onClose() {
            RoomTrack.INSTANCE.calculatorPopCloseClick(CalculatorPresenter.kf(this.a));
            if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext()) == true) goto L6;
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.check_network_and_retry);
            com.yy.base.featurelog.d.b("FTCalculator", "onClose not network", new Object[0]);
            return;
        L6:
            CalculatorPresenter r0 = this.a;
            r0.Ef(CalculatorPresenter.kf(r0), new b(this));
        }
    }

    class e implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ t a;
        final /* synthetic */ CalculatorPresenter b;

        e(CalculatorPresenter r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            t r0 = this.a;
            if (r0 == null) goto L6;
            r0.V2();
            return;
        }
    }

    class f implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ t a;
        final /* synthetic */ CalculatorPresenter b;

        f(CalculatorPresenter r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            t r0 = this.a;
            if (r0 == null) goto L6;
            r0.onClose();
            return;
        }
    }

    class g implements u {
        final /* synthetic */ CalculatorPresenter a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ GetRoomCalculatorRes b;
            final /* synthetic */ List c;
            final /* synthetic */ List d;
            final /* synthetic */ g f;

            a(g r1, String r2, GetRoomCalculatorRes r3, List r4, List r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(CalculatorPresenter.kf(this.f.a)) == true) goto L9;
                if (CalculatorPresenter.kf(this.f.a).equals(this.a) == true) goto L9;
                com.yy.base.featurelog.d.b("FTCalculator", "getCalculatorStatus roomId not right, currentRoomId:%s, requestRoomId:%s", new Object[]{CalculatorPresenter.kf(this.f.a), this.a});
                return;
            L9:
                if (this.f.a.isDestroyed() == false) goto L13;
                com.yy.base.featurelog.d.b("FTCalculator", "getCalculatorStatus destroyed", new Object[0]);
                return;
            L13:
                if (this.b.is_open.booleanValue() == false) goto L21;
                this.f.a.getChannel().Q2().Z9();
                this.f.a.getChannel().Q2().i9((ArrayList) this.c);
                this.f.a.getChannel().Q2().W4(true, this.b.play_type.intValue());
                if (this.b.is_show_hat.booleanValue() == false) goto L19;
                PickMeHatPresenter r0 = (PickMeHatPresenter) this.f.a.getPresenter(PickMeHatPresenter.class);
                if (r0 == null) goto L19;
                r0.pf(this.d, (ArrayList) this.c, this.b.pickme_round_new);
            L19:
                CalculatorPresenter.wf(this.f.a);
                return;
            }
        }

        g(CalculatorPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter.u
        public void a(String r8, GetRoomCalculatorRes r9, List<com.yy.hiyo.channel.base.bean.g> r10, List<CharmValue> r11) {
            com.yy.base.taskexecutor.u.X(new a(this, r8, r9, r10, r11), 500);
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.CalculatorPresenter.u
        public void b(long r1, String r3) {
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.featurelog.d.b("FTCalculator", "getCalculatorStatus destroyed", new Object[0]);
            return;
        L6:
            this.a.getChannel().Q2().Z9();
            this.a.getChannel().Q2().W4(false, EPlayType.PlayTypeCharm.getValue());
            this.a.getChannel().Q2().setHatOpen(false);
            CalculatorPresenter.wf(this.a);
        }
    }

    class h implements com.yy.hiyo.mvp.base.j.a<CalculatorNotify> {
        final /* synthetic */ CalculatorPresenter a;

        h(CalculatorPresenter r1) {
            this.a = r1;
        }

        public void a(CalculatorNotify r6) {
            if (r6 != null) goto L7;
            com.yy.base.featurelog.d.b("FTCalculator", "onHandleNotify notify null", new Object[0]);
            return;
        L7:
            if (r6.header != null) goto L11;
            com.yy.base.featurelog.d.b("FTCalculator", "onHandleNotify header null", new Object[0]);
            return;
        L11:
            if (this.a.isDestroyed() == false) goto L15;
            com.yy.base.logger.m.d("FTCalculator", "presenter 销毁了, %s", new Object[]{r6.uri});
            return;
        L15:
            if (p1.k(this.a.getChannel().e(), r6.header.roomid) == true) goto L21;
            com.yy.base.featurelog.d.b("FTCalculator", "onHandleNotify roomId not right, currentRoomId:%s, service roomId:%s", new Object[]{this.a.getChannel().e(), r6.header.roomid});
            if (com.yy.base.env.l.F() == true) goto L20;
            return;
        L20:
            throw new RuntimeException("onHandleNotify roomId not right, notifyRoomId " + r6.header.roomid + ",\n roomData" + this.a.getChannel().toString());
        L21:
            CalculatorBcUri r0 = r6.uri;
            if (r0 != CalculatorBcUri.UriCharmValueRaiseNotify) goto L25;
            CalculatorPresenter.zf(this.a, r6);
            return;
        L25:
            if (r0 != CalculatorBcUri.UriCloseCalculatorNotify) goto L28;
            CalculatorPresenter.Af(this.a, r6);
            return;
        L28:
            if (r0 != CalculatorBcUri.UriForceCloseCalculatorNotify) goto L31;
            CalculatorPresenter.Bf(this.a, r6);
            return;
        L31:
            if (r0 != CalculatorBcUri.UriOpenCalculatorNotify) goto L34;
            CalculatorPresenter.Cf(this.a, r6);
            return;
        L34:
            if (r0 != CalculatorBcUri.UriResetCalculatorNotify) goto L41;
            CalculatorPresenter.Df(this.a, r6);
            return;
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(CalculatorNotify r1) {
            a(r1);
        }
    }

    class i implements com.opensource.svgaplayer.e {
        SVGAImageView a;
        final /* synthetic */ CalculatorPresenter b;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i r0 = this.a;
                if (r0.a != null) goto L5;
                return;
            L5:
                if (CalculatorPresenter.mf(r0.b) != null) goto L7;
                return;
            L7:
                if ((CalculatorPresenter.nf(this.a.b).o() instanceof ViewGroup) == false) goto L12;
                ((ViewGroup) CalculatorPresenter.pf(this.a.b).o()).removeView(this.a.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ i a;

            b(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i r0 = this.a;
                if (r0.a != null) goto L5;
                return;
            L5:
                if (CalculatorPresenter.qf(r0.b) != null) goto L7;
                return;
            L7:
                if ((CalculatorPresenter.rf(this.a.b).o() instanceof ViewGroup) == false) goto L12;
                ((ViewGroup) CalculatorPresenter.sf(this.a.b).o()).removeView(this.a.a);
                return;
            }
        }

        i(CalculatorPresenter r1) {
            this.b = r1;
            this.a = CalculatorPresenter.lf(r1);
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            new Handler().post(new b(this));
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
            new Handler().post(new a(this));
        }
    }

    class j implements Runnable {
        final /* synthetic */ CalculatorPresenter a;

        j(CalculatorPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CalculatorPresenter.lf(this.a) != null) goto L5;
            return;
        L5:
            if (CalculatorPresenter.tf(this.a) != null) goto L7;
            return;
        L7:
            if ((CalculatorPresenter.uf(this.a).o() instanceof ViewGroup) == false) goto L12;
            ((ViewGroup) CalculatorPresenter.vf(this.a).o()).removeView(CalculatorPresenter.lf(this.a));
            return;
        }
    }

    class k extends com.yy.appbase.degrade.d<Boolean> {
        final /* synthetic */ CalculatorPresenter a;

        k(CalculatorPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((Boolean) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<Boolean> d(@NotNull List<? extends Boolean> r1, float r2, int r3, int r4) {
            return null;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((Boolean) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((Boolean) r1);
        }

        public boolean h(Boolean r1) {
            return false;
        }

        public void i(Boolean r2) {
            SeatPresenter r3 = (SeatPresenter) this.a.getPresenter(SeatPresenter.class);
            if (r3 == null) goto L6;
            r3.Rg();
            return;
        }

        @NotNull
        public DiscardResult j(Boolean r1, float r2, int r3, int r4) {
            return DiscardResult.DISCARD_ADD_NEW;
        }
    }

    class l implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b a;
        final /* synthetic */ CalculatorPresenter b;

        l(CalculatorPresenter r1, com.yy.hiyo.channel.cbase.tools.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "roomId null");
            return;
        }
    }

    class m extends com.yy.hiyo.proto.callback.d<OpenRoomCalculatorRes> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b f;
        final /* synthetic */ CalculatorPresenter g;

        class a implements Runnable {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ OpenRoomCalculatorRes a;
            final /* synthetic */ m b;

            b(m r1, OpenRoomCalculatorRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                m r0 = this.b;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.b.f.b(this.a.result.errcode.longValue(), this.a.result.errmsg);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ m a;

            c(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m r0 = this.a;
                com.yy.hiyo.channel.cbase.tools.b r1 = r0.f;
                if (r1 == null) goto L6;
                r1.onSuccess(r0.d);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ m a;

            d(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "time out");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ m c;

            e(m r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                m r0 = this.c;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.c.f.b(this.a, this.b);
                return;
            }
        }

        m(CalculatorPresenter r1, String r2, com.yy.hiyo.channel.cbase.tools.b r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId:%s error, code:%s, reason:%s, currentRoomId:%s", new Object[]{this.d, Integer.valueOf(r6), r5, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new e(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId:%s timeout, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull OpenRoomCalculatorRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull OpenRoomCalculatorRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (this.g.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r4 != null) goto L10;
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId:%s onResponse message null， currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L10:
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L13;
            com.yy.base.taskexecutor.u.W(new b(this, r4));
            Result r6 = r4.result;
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId:%s onResponse result error code:%s, error msg:%s, currentRoomId:%s", new Object[]{this.d, r6.errcode, r6.errmsg, CalculatorPresenter.kf(this.g)});
            return;
        L13:
            com.yy.base.featurelog.d.b("FTCalculator", "open roomId:%s onResponse success, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            CalculatorPresenter.jf(this.g, true);
            com.yy.base.taskexecutor.u.W(new c(this));
        }
    }

    class n implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ CalculatorPresenter b;

        n(CalculatorPresenter r1, u r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "context null");
            return;
        }
    }

    class o implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ CalculatorPresenter b;

        o(CalculatorPresenter r1, u r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "not network");
            return;
        }
    }

    class p implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ CalculatorPresenter b;

        p(CalculatorPresenter r1, u r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "roomId null");
            return;
        }
    }

    class q extends com.yy.hiyo.proto.callback.d<GetRoomCalculatorRes> {
        final /* synthetic */ String d;
        final /* synthetic */ u f;
        final /* synthetic */ CalculatorPresenter g;

        class a implements Runnable {
            final /* synthetic */ q a;

            a(q r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ GetRoomCalculatorRes a;
            final /* synthetic */ q b;

            b(q r1, GetRoomCalculatorRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                u r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.b(this.a.result.errcode.longValue(), this.a.result.errmsg);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ GetRoomCalculatorRes a;
            final /* synthetic */ List b;
            final /* synthetic */ List c;
            final /* synthetic */ q d;

            c(q r1, GetRoomCalculatorRes r2, List r3, List r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.d;
                u r1 = r0.f;
                if (r1 == null) goto L6;
                r1.a(r0.d, this.a, this.b, this.c);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ q a;

            d(q r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "time out");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ q c;

            e(q r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.c;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.c.f.b(this.a, this.b);
                return;
            }
        }

        q(CalculatorPresenter r1, String r2, u r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId:%s error, code:%s, reason:%s, currentRoomId:%s", new Object[]{this.d, Integer.valueOf(r6), r5, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new e(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId:%s timeout, currentRoomId", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetRoomCalculatorRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetRoomCalculatorRes r27, long r28, String r30) {
            super.l(r27, r28, r30);
            if (this.g.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r27 != null) goto L10;
            com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId:%s onResponse message null, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L10:
            if (com.yy.hiyo.proto.r.u(r28) == true) goto L13;
            CalculatorPresenter.jf(this.g, false);
            com.yy.base.taskexecutor.u.W(new b(this, r27));
            Result r1 = r27.result;
            com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId:%s onResponse result error code:%s, error msg:%s. currentRoomId:%s", new Object[]{this.d, r1.errcode, r1.errmsg, CalculatorPresenter.kf(this.g)});
            return;
        L13:
            com.yy.hiyo.tools.revenue.calculator.bean.a r6 = com.yy.hiyo.tools.revenue.calculator.bean.a.a(r27.special_effect);
            if (r6 == null) goto L16;
            CalculatorStyleManager.INSTANCE.addData(r6);
        L16:
            com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId:%s onResponse success, status:%s, currentRoomId:%s", new Object[]{this.d, r27.is_open, CalculatorPresenter.kf(this.g)});
            CalculatorPresenter.jf(this.g, r27.is_open.booleanValue());
            this.g.getChannel().Q2().Z9();
            this.g.getChannel().Q2().W4(r27.is_open.booleanValue(), r27.play_type.intValue());
            this.g.getChannel().Q2().setHatOpen(r27.is_show_hat.booleanValue());
            if (r27.is_open.booleanValue() == true) goto L19;
            CalculatorPresenter.wf(this.g);
        L19:
            SpecialEffect r2 = r27.special_effect;
            CalculatorStyleManager.INSTANCE.addData(com.yy.hiyo.tools.revenue.calculator.bean.a.a(r2));
            List<CharmValue> r3 = r27.charm_values;
            ArrayList r7 = new ArrayList();
            if (r3 == null) goto L47;
            Iterator<CharmValue> r8 = r3.iterator();
        L23:
            if (r8.hasNext() == false) goto L47;
            CharmValue r9 = r8.next();
            if (r9 == null) goto L23;
            if (r9.old_level == r9.new_level) goto L29;
            boolean r21 = true;
        L31:
            if (r3.indexOf(r9) != 0) goto L33;
            int r20 = r2.effect_id.intValue();
        L34:
            long r12 = r9.uid.longValue();
            DataExt r10 = r9.ext;
            if (r10 == null) goto L37;
            Long r11 = r10.score;
        L38:
            long r14 = r11.longValue();
            DataExt r13 = r9.ext;
            if (r13 == null) goto L41;
            Long r15 = r13.raise;
        L42:
            long r16 = r15.longValue();
            long r18 = r9.seat.longValue();
            long r22 = r9.upgrade_time.longValue();
            com.yy.hiyo.channel.base.bean.g.a r17 = com.yy.hiyo.channel.base.bean.g.o;
            DataExt r19 = r9.ext;
            if (r19 == null) goto L45;
            int r23 = r19.play_type.intValue();
        L46:
            r7.add(new com.yy.hiyo.channel.base.bean.g(r12, r14, r16, r18, r20, r21, r22, r17.a(r23, r27.is_open.booleanValue())));
            goto L23
        L45:
            r23 = EPlayType.PlayTypeCharm.getValue();
            goto L46
        L41:
            r15 = r9.raise_value;
            goto L42
        L37:
            r11 = r9.charm_value;
            goto L38
        L33:
            r20 = 0;
            goto L34
        L29:
            r21 = false;
        L47:
            com.yy.base.taskexecutor.u.W(new c(this, r27, r7, r3));
        }
    }

    class r implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b a;
        final /* synthetic */ CalculatorPresenter b;

        r(CalculatorPresenter r1, com.yy.hiyo.channel.cbase.tools.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            CalculatorPresenter.jf(this.b, false);
            this.a.b(-1, "roomId null");
            return;
        }
    }

    class s extends com.yy.hiyo.proto.callback.d<CloseRoomCalculatorRes> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.b f;
        final /* synthetic */ CalculatorPresenter g;

        class a implements Runnable {
            final /* synthetic */ s a;

            a(s r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a;
                if (r0.f == null) goto L6;
                CalculatorPresenter.jf(r0.g, false);
                this.a.f.b(-1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ CloseRoomCalculatorRes a;
            final /* synthetic */ s b;

            b(s r1, CloseRoomCalculatorRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.b(this.a.result.errcode.longValue(), this.a.result.errmsg);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ s a;

            c(s r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a;
                com.yy.hiyo.channel.cbase.tools.b r1 = r0.f;
                if (r1 == null) goto L6;
                r1.onSuccess(r0.d);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ s a;

            d(s r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.b(-1, "time out");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ s c;

            e(s r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.cbase.tools.b r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        s(CalculatorPresenter r1, String r2, com.yy.hiyo.channel.cbase.tools.b r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTCalculator", "close roomId:%s error, code:%s, reason:%s, currentRoomId:%s", new Object[]{this.d, Integer.valueOf(r6), r5, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new e(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "close roomId:%s timeout, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull CloseRoomCalculatorRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull CloseRoomCalculatorRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (this.g.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r4 != null) goto L10;
            com.yy.base.featurelog.d.b("FTCalculator", "close roomId:%s onResponse message null, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L10:
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L13;
            com.yy.base.taskexecutor.u.W(new b(this, r4));
            Result r6 = r4.result;
            com.yy.base.featurelog.d.b("FTCalculator", "close roomId:%s onResponse result error code:%s, error msg:%s, currentRoomId:%s", new Object[]{this.d, r6.errcode, r6.errmsg, CalculatorPresenter.kf(this.g)});
            return;
        L13:
            com.yy.base.featurelog.d.b("FTCalculator", "close roomId:%s onResponse success, currentRoomId:%s", new Object[]{this.d, CalculatorPresenter.kf(this.g)});
            CalculatorPresenter.jf(this.g, false);
            com.yy.base.taskexecutor.u.W(new c(this));
        }
    }

    public interface t {
        void V2();

        void onClose();
    }

    public interface u {
        void a(String r1, GetRoomCalculatorRes r2, List<com.yy.hiyo.channel.base.bean.g> r3, List<CharmValue> r4);

        void b(long r1, String r3);
    }

    public CalculatorPresenter() {
        this.h = "";
        this.l = new k(this);
        this.m = null;
        this.n = new h(this);
    }

    static /* synthetic */ void Af(CalculatorPresenter r0, CalculatorNotify r1) {
        r0.Lf(r1);
    }

    static /* synthetic */ void Bf(CalculatorPresenter r0, CalculatorNotify r1) {
        r0.Mf(r1);
    }

    static /* synthetic */ void Cf(CalculatorPresenter r0, CalculatorNotify r1) {
        r0.Nf(r1);
    }

    static /* synthetic */ void Df(CalculatorPresenter r0, CalculatorNotify r1) {
        r0.Of(r1);
    }

    private com.yy.hiyo.channel.cbase.publicscreen.callback.g Gf() {
        if (getPresenter(IPublicScreenModulePresenter.class) != null) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
    }

    private com.yy.hiyo.channel.cbase.publicscreen.callback.j Hf() {
        if (getPresenter(IPublicScreenModulePresenter.class) != null) goto L7;
        return null;
    L7:
        return ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
    }

    private com.yy.appbase.degrade.b<Boolean> Jf() {
        com.yy.appbase.degrade.a r0 = (com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class);
        if (this.m != null) goto L7;
        if (r0 == null) goto L7;
        this.m = r0.pd("calculator", this.l);
    L7:
        return this.m;
    }

    private void Kf(CalculatorNotify r26) {
        if (r26 != null) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "receive charmValueRaise notify null", new Object[0]);
        return;
    L7:
        if (r26.charm_raise.__isDefaultInstance() == false) goto L10;
        com.yy.base.featurelog.d.b("FTCalculator", "receive charmValueRaise null", new Object[0]);
        return;
    L10:
        Header r4 = r26.header;
        if (r4 == null) goto L14;
        CharmValueRaiseNotify r8 = r26.charm_raise;
        com.yy.base.featurelog.d.b("FTCalculator", "receive charmValueRaise:%s, roomId:%s, isOpen:%s", new Object[]{r8.charm_values, r4.roomid, r8.is_open});
    L14:
        if (r26.charm_raise.egg_id.intValue() == 0) goto L19;
        if (r26.charm_raise.is_show_hat.booleanValue() == true) goto L19;
        Pf(r26.charm_raise.egg_id.intValue());
    L19:
        if (r26.charm_raise.room_old_level.intValue() < r26.charm_raise.room_new_level.intValue()) goto L21;
    L27:
        List<CharmValue> r5 = r26.charm_raise.charm_values;
        ArrayList<com.yy.hiyo.channel.base.bean.g> r6 = new ArrayList();
        if (r5 == null) goto L47;
        Iterator<CharmValue> r7 = r5.iterator();
    L31:
        if (r7.hasNext() == false) goto L47;
        CharmValue r9 = r7.next();
        if (r9 == null) goto L31;
        long r10 = r9.uid.longValue();
        DataExt r11 = r9.ext;
        if (r11 == null) goto L37;
        Long r12 = r11.score;
    L38:
        long r13 = r12.longValue();
        DataExt r14 = r9.ext;
        if (r14 == null) goto L41;
        Long r15 = r14.raise;
    L42:
        long r16 = r15.longValue();
        long r17 = r9.seat.longValue();
        int r19 = r9.effect_id.intValue();
        boolean r20 = r9.show_upgrade.booleanValue();
        long r21 = r9.upgrade_time.longValue();
        DataExt r18 = r9.ext;
        if (r18 == null) goto L45;
        int r22 = r18.play_type.intValue();
    L46:
        r6.add(new com.yy.hiyo.channel.base.bean.g(r10, r13, r16, r17, r19, r20, r21, r22));
        goto L31
    L45:
        r22 = EPlayType.PlayTypeCharm.getValue();
        goto L46
    L41:
        r15 = r9.raise_value;
        goto L42
    L37:
        r12 = r9.charm_value;
    L47:
        Header r23 = r26.header;
        if (r23 == null) goto L50;
        com.yy.base.featurelog.d.b("FTCalculator", "receive charmValueRaise, roomId:%s", new Object[]{r23.roomid});
        Uf(r26.header.roomid, r26.charm_raise.is_open.booleanValue());
    L50:
        getChannel().Q2().Z9();
        if (r26.charm_raise.is_open.booleanValue() == false) goto L54;
        getChannel().Q2().i9(r6);
    L54:
        if (r26.charm_raise.is_show_hat.booleanValue() == false) goto L58;
        PickMeHatPresenter r2 = (PickMeHatPresenter) getPresenter(PickMeHatPresenter.class);
        if (r2 == null) goto L58;
        r2.pf(r5, r6, r26.charm_raise.pickme_round_new);
    L58:
        getChannel().Q2().W4(r26.charm_raise.is_open.booleanValue(), r26.charm_raise.ext.play_type.intValue());
        getChannel().Q2().setHatOpen(r26.charm_raise.is_show_hat.booleanValue());
        Xf();
        return;
    L21:
        if (r26.charm_raise.is_show_hat.booleanValue() == true) goto L27;
        if (Hf() == null) goto L27;
        if (Gf() == null) goto L27;
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r24 = Gf();
        String r25 = getChannel().e();
        CharmValueRaiseNotify r27 = r26.charm_raise;
        Hf().b8(r24.e(r25, x0.l(R.string.tips_calculator_level_up, new Object[]{r27.room_old_level, r27.room_new_level})));
        goto L27
    }

    private void Lf(CalculatorNotify r11) {
        if (r11 != null) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "receive closeCalculator notify null", new Object[0]);
        return;
    L7:
        if (r11.close.__isDefaultInstance() == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "receive closeCalculator null", new Object[0]);
        return;
    L11:
        if (isDestroyed() == false) goto L14;
        com.yy.base.featurelog.d.b("FTCalculator", "receive closeCalculator isDestroyed", new Object[0]);
        return;
    L14:
        Header r2 = r11.header;
        if (r2 == null) goto L18;
        com.yy.base.featurelog.d.b("FTCalculator", "receive closeCalculator, roomId:%s", new Object[]{r2.roomid});
        Uf(r11.header.roomid, false);
    L18:
        if (Hf() != null) goto L20;
    L28:
        getChannel().Q2().Z9();
        getChannel().Q2().W4(false, EPlayType.PlayTypeCharm.getValue());
        getChannel().Q2().setHatOpen(false);
        PickMeHatPresenter r12 = (PickMeHatPresenter) getPresenter(PickMeHatPresenter.class);
        if (r12 == null) goto L31;
        r12.nf();
    L31:
        Xf();
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Df("jishuqi");
        return;
    L20:
        if (Gf() == null) goto L28;
        int r0 = R.string.tips_calculator_close_msg;
        if (r11.close.ext.play_type.intValue() != EPlayType.PlayTypeSendUsers.getValue()) goto L25;
        r0 = R.string.tips_gift_num_close_msg;
    L27:
        PureTextMsg r13 = Gf().j(getChannel().e(), x0.k(r0), getChannel().t3().H1(r11.close.uid.longValue()), r11.close.uid.longValue());
        r13.setMsgState(1);
        Hf().b8(r13);
        goto L28
    L25:
        if (r11.close.ext.play_type.intValue() != EPlayType.PlayTypeSpinAge.getValue()) goto L27;
        r0 = R.string.tips_float_game_close_msg;
        goto L27
    }

    private void Mf(CalculatorNotify r6) {
        if (r6 != null) goto L5;
    L32:
        com.yy.base.featurelog.d.b("FTCalculator", "receive forceCloseCalculator notify null", new Object[0]);
        return;
    L5:
        if (isDestroyed() == true) goto L32;
        if (r6.force_close.__isDefaultInstance() == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "receive forceCloseCalculator null", new Object[0]);
        return;
    L11:
        Header r2 = r6.header;
        if (r2 == null) goto L15;
        com.yy.base.featurelog.d.b("FTCalculator", "receive forceCloseCalculator, roomId:%s", new Object[]{r2.roomid});
        Uf(r6.header.roomid, false);
    L15:
        if (Gf() != null) goto L17;
    L27:
        PickMeHatPresenter r7 = (PickMeHatPresenter) getPresenter(PickMeHatPresenter.class);
        if (r7 == null) goto L30;
        r7.nf();
    L30:
        getChannel().Q2().Z9();
        getChannel().Q2().W4(false, EPlayType.PlayTypeCharm.getValue());
        getChannel().Q2().setHatOpen(false);
        Xf();
        return;
    L17:
        if (Hf() == null) goto L27;
        if (r6.force_close.getForce_typeValue() != 0) goto L23;
        int r8 = R.string.tips_calculator_seat_close_msg;
    L26:
        Hf().b8(Gf().e(getChannel().e(), x0.k(r8)));
        goto L27
    L23:
        if (r6.force_close.getForce_typeValue() != 1) goto L25;
        r8 = R.string.tips_calculator_force_close_msg;
        goto L26
    L25:
        r8 = R.string.tips_calculator_close_tips;
        goto L26
    }

    private void Nf(CalculatorNotify r11) {
        if (r11 != null) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "receive openCalculator notify null", new Object[0]);
        return;
    L7:
        if (r11.open.__isDefaultInstance() == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "receive openCalculator null", new Object[0]);
        return;
    L11:
        if (isDestroyed() == false) goto L14;
        com.yy.base.featurelog.d.b("FTCalculator", "receive openCalculator isDestroyed", new Object[0]);
        return;
    L14:
        Header r2 = r11.header;
        if (r2 == null) goto L18;
        com.yy.base.featurelog.d.b("FTCalculator", "receive openCalculator,roomId:%s", new Object[]{r2.roomid});
        Uf(r11.header.roomid, true);
    L18:
        if (Hf() != null) goto L20;
    L28:
        getChannel().Q2().Z9();
        getChannel().Q2().W4(true, r11.open.ext.play_type.intValue());
        Xf();
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Cf("jishuqi");
        return;
    L20:
        if (Gf() == null) goto L28;
        int r0 = R.string.tips_calculator_start_msg;
        if (r11.open.ext.play_type.intValue() != EPlayType.PlayTypeSendUsers.getValue()) goto L25;
        r0 = R.string.tips_gift_num_start_msg;
    L27:
        PureTextMsg r1 = Gf().j(getChannel().e(), x0.k(r0), getChannel().t3().H1(r11.open.uid.longValue()), r11.open.uid.longValue());
        r1.setMsgState(1);
        Hf().b8(r1);
        goto L28
    L25:
        if (r11.open.ext.play_type.intValue() != EPlayType.PlayTypeSpinAge.getValue()) goto L27;
        r0 = R.string.tips_float_game_start_msg;
        goto L27
    }

    private void Of(CalculatorNotify r11) {
        if (r11 != null) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "receive resetCalculator notify null", new Object[0]);
        return;
    L7:
        if (r11.reset.__isDefaultInstance() == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "receive resetCalculator null", new Object[0]);
        return;
    L11:
        if (isDestroyed() == false) goto L14;
        com.yy.base.featurelog.d.b("FTCalculator", "receive resetCalculator isDestroyed", new Object[0]);
        return;
    L14:
        Header r2 = r11.header;
        if (r2 == null) goto L17;
        com.yy.base.featurelog.d.b("FTCalculator", "receive resetCalculator,roomId:%s", new Object[]{r2.roomid});
    L17:
        getChannel().Q2().Z9();
        Xf();
        PickMeHatPresenter r0 = (PickMeHatPresenter) getPresenter(PickMeHatPresenter.class);
        if (r0 == null) goto L21;
        r0.nf();
    L21:
        if (Gf() != null) goto L23;
        return;
    L23:
        if (Hf() != null) goto L25;
        return;
    L25:
        if (getChannel().Q2().Xb() == false) goto L28;
        String r1 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r11.reset.uid.longValue(), null).nick;
        long r8 = r11.reset.uid.longValue();
        int r7 = getChannel().t3().H1(r11.reset.uid.longValue());
        PureTextMsg r12 = Gf().B(getChannel().e(), x0.l(R.string.short_tips_reseat, new Object[]{r1}), r7, r8);
    L27:
        r12.setMsgState(1);
        Hf().b8(r12);
        return;
    L28:
        int r3 = R.string.tips_calculator_reset_msg;
        if (r11.reset.ext.play_type.intValue() != EPlayType.PlayTypeSendUsers.getValue()) goto L32;
        r3 = R.string.tips_gift_num_reset_msg;
    L34:
        r12 = Gf().j(getChannel().e(), x0.k(r3), getChannel().t3().H1(r11.reset.uid.longValue()), r11.reset.uid.longValue());
        goto L27
    L32:
        if (r11.reset.ext.play_type.intValue() != EPlayType.PlayTypeSpinAge.getValue()) goto L34;
        r3 = R.string.tips_float_game_reset_msg;
        goto L34
    }

    private void Pf(int r12) {
        CalculatorStyleManager r0 = CalculatorStyleManager.INSTANCE;
        if (TextUtils.isEmpty(r0.getEggUrl(r12)) == false) goto L5;
        return;
    L5:
        if (this.k != null) goto L7;
        YYSvgaImageView r1 = new YYSvgaImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.k = r1;
        r1.setLoops(1);
        this.k.setCallback(new i(this));
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        this.k.setLayoutParams(r2);
    L7:
        new Handler().post(new j(this));
        ((ViewGroup) bf().o()).addView(this.k);
        com.yy.framework.core.ui.svga.i.o(this.k, r0.getEggUrl(r12), true, 0, 0, null, null, null);
    }

    private void Xf() {
        Jf().b(Boolean.TRUE);
    }

    static /* synthetic */ boolean jf(CalculatorPresenter r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ String kf(CalculatorPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ SVGAImageView lf(CalculatorPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c mf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c nf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c pf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c qf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c rf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c sf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c tf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c uf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c vf(CalculatorPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ void wf(CalculatorPresenter r0) {
        r0.Xf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.callback.j xf(CalculatorPresenter r0) {
        return r0.Hf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.callback.g yf(CalculatorPresenter r0) {
        return r0.Gf();
    }

    static /* synthetic */ void zf(CalculatorPresenter r0, CalculatorNotify r1) {
        r0.Kf(r1);
    }

    public void Ef(String r4, com.yy.hiyo.channel.cbase.tools.b r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.featurelog.d.b("FTCalculator", "close roomId null, currentRoomId:%s", new Object[]{this.h});
        com.yy.base.taskexecutor.u.W(new r(this, r5));
        return;
    L6:
        com.yy.hiyo.proto.r.o().N(r4, new CloseRoomCalculatorReq.Builder().build(), new s(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        z.i().p(com.yy.framework.core.e.p, this);
        String r5 = getChannel().e();
        this.h = r5;
        com.yy.base.featurelog.d.b("FTCalculator", "onPageAttach:%s", new Object[]{r5});
        Ff(getChannel().e());
        com.yy.base.featurelog.d.b("FTCalculator", "onPageAttach addHandler", new Object[0]);
        com.yy.hiyo.tools.revenue.calculator.a r6 = new com.yy.hiyo.tools.revenue.calculator.a();
        this.j = r6;
        r6.a(this.n);
        this.j.k(this.h);
        com.yy.hiyo.proto.r.o().B(this.j);
        CalculatorStyleManager.INSTANCE.getConfig();
        return;
    }

    public void Ff(String r3) {
        If(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r3, new g(this));
    }

    public void If(Context r3, String r4, u r5) {
        if (r3 != null) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus context null", new Object[0]);
        com.yy.base.taskexecutor.u.W(new n(this, r5));
        return;
    L7:
        if (com.yy.base.utils.network.g.N(r3) == true) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus not network", new Object[0]);
        com.yy.base.taskexecutor.u.W(new o(this, r5));
        return;
    L11:
        if (TextUtils.isEmpty(r4) == false) goto L14;
        com.yy.base.featurelog.d.b("FTCalculator", "getRoomStatus roomId null, currentRoomId:%s", new Object[]{this.h});
        com.yy.base.taskexecutor.u.W(new p(this, r5));
        return;
    L14:
        com.yy.hiyo.proto.r.o().N(r4, new GetRoomCalculatorReq.Builder().build(), new q(this, r4, r5));
    }

    public boolean Qf(String r5) {
        if (TextUtils.isEmpty(this.h) == false) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "roomId:%s RoomOpen current roomId null", new Object[]{r5});
        return false;
    L7:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "currentRoomId:%s isRoomOpen target roomId null", new Object[]{this.h});
        return false;
    L11:
        if (this.h.equals(r5) == true) goto L15;
        com.yy.base.featurelog.d.b("FTCalculator", "isRoomOpen target roomId:%s not equals current roomId:%s", new Object[]{r5, this.h});
        return false;
    L15:
        return this.i;
    }

    public void Rf(String r2, int r3, List<Integer> r4, com.yy.hiyo.channel.cbase.tools.b r5) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        com.yy.base.featurelog.d.b("FTCalculator", "open roomId null", new Object[0]);
        com.yy.base.taskexecutor.u.W(new l(this, r5));
        return;
    L6:
        OpenRoomCalculatorReq r6 = new OpenRoomCalculatorReq.Builder().game_id(r4).play_type(Integer.valueOf(r3)).build();
        com.yy.hiyo.proto.r.o().N(r2, r6, new m(this, r2, r5));
    }

    public void Sf(int r3, List<Integer> r4) {
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L6;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.check_network_and_retry);
        com.yy.base.featurelog.d.b("FTCalculator", "handleClickCalculator not network", new Object[0]);
        return;
    L6:
        m0 r0 = new m0();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager() == null) goto L9;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    L9:
        Rf(this.h, r3, r4, new c(this, r3));
    }

    public void Tf(String r4, com.yy.hiyo.channel.cbase.tools.b r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.featurelog.d.b("FTCalculator", "reset roomId null, currentRoomId:%s", new Object[]{this.h});
        com.yy.base.taskexecutor.u.W(new a(this, r5));
        return;
    L6:
        com.yy.hiyo.proto.r.o().N(r4, new ResetRoomCalculatorReq.Builder().build(), new b(this, r4, r5));
    }

    public void Uf(String r4, boolean r5) {
        if (TextUtils.isEmpty(this.h) == false) goto L7;
        com.yy.base.featurelog.d.b("FTCalculator", "updatePanelView current roomId null", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r4) == false) goto L11;
        com.yy.base.featurelog.d.b("FTCalculator", "updatePanelView target roomId null", new Object[0]);
        return;
    L11:
        if (this.h.equals(r4) == true) goto L14;
        com.yy.base.featurelog.d.b("FTCalculator", "updatePanelView target roomId:%s not equals current roomId:%s", new Object[]{r4, this.h});
        return;
    L14:
        this.i = r5;
    }

    public List<com.yy.framework.core.ui.dialog.popmenu.a> Vf(t r5) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_calculator_reset), new e(this, r5)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_calculator_close), new f(this, r5)));
        return r0;
    }

    public void Wf() {
        com.yy.base.featurelog.d.b("FTCalculator", "showCalculatorBottom", new Object[0]);
        RoomTrack.INSTANCE.calculatorPopShow(this.h);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().v(Vf(new d(this)), true, true);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        if (this.k != null) goto L5;
        return;
    L5:
        if ((bf().o() instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) bf().o()).removeView(this.k);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a == com.yy.framework.core.e.p) goto L5;
        return;
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L9;
        Ff(e());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.j == null) goto L5;
        com.yy.base.featurelog.d.b("FTCalculator", "onDestroy unregister handler", new Object[0]);
        this.j.f();
        com.yy.hiyo.proto.r.o().S(this.j);
    L5:
        z.i().t(com.yy.framework.core.e.p, this);
        Jf().destroy();
    }
}
