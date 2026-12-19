package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.AssistGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel.AssistGameTopPanelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes7.dex */
public class AssistGameSeatPresenter extends AbsRoomSeatPresenter<com.yy.hiyo.channel.component.seat.b> {
    private com.yy.hiyo.game.service.protocol.a L;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ AssistGameSeatPresenter a;

        a(AssistGameSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(j r1, int r2, @Nullable DefaultWindow r3) {
            super.onLoadGameFinish(r1, r2, r3);
            if (this.a.Rf() == null) goto L6;
            this.a.Rf().L();
            return;
        }
    }

    class b extends BaseItemBinder<SeatItem, d> {
        final /* synthetic */ AssistGameSeatPresenter b;

        b(AssistGameSeatPresenter r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ long b(@NonNull Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            r((d) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull SeatItem r2) {
            r((d) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        protected long q(@NonNull SeatItem r3) {
            return r3.index;
        }

        protected void r(@NonNull d r1, @NonNull SeatItem r2) {
            super.l(r1, r2);
            r1.C(this.b.getRoomId());
            r1.B(this.b);
        }

        @NonNull
        protected d s(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new d(k(r3, r4, R.layout.assistgame_seat_style1_item), (com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext());
        }
    }

    public AssistGameSeatPresenter() {
        this.L = new a(this);
    }

    private com.yy.hiyo.channel.component.seat.b Tg() {
        f r0 = new f();
        r0.a().w(SeatItem.class, new b(this));
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected com.yy.hiyo.channel.component.seat.b If() {
        return Tg();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public boolean a9(int r6, com.yy.base.callback.a<w1> r7) {
        if (getChannel().T2().Eb(com.yy.appbase.account.b.n()) != (-1)) goto L6;
        m.l("AssistGameSeatPresenter", "mSeatIndex is -1 can onSitDown", new Object[0]);
        return super.a9(r6, r7);
    L6:
        boolean r0 = getChannel().T2().X1(com.yy.appbase.account.b.n());
        int r3 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).nf();
        if (r0 == false) goto L15;
        if (r3 != 2) goto L11;
    L12:
        m.l("AssistGameSeatPresenter", "onSitDown first and in game can not OP: %s", new Object[]{Integer.valueOf(r3)});
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
        return false;
    L11:
        if (r3 == 3) goto L12;
    L15:
        return super.a9(r6, r7);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).registerGameLifecycle(this.L);
        e.c(((a1.f().m() - w0.d(39.0f)) - (e.b() * 8)) / 9);
        ((AssistGameTopPresenter) getPresenter(AssistGameTopPresenter.class)).Cg();
        ((AssistGameTopPanelPresenter) getPresenter(AssistGameTopPanelPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).unRegisterGameLifecycle(this.L);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void pg(com.yy.base.callback.a<Boolean> r5) {
        boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(com.yy.appbase.account.b.n());
        m.l("AssistGameSeatPresenter", "onStandUp canOP: %s", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L5;
        super.pg(r5);
        return;
    L5:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
    }
}
