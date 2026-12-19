package com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.channel.srv.amongus.SeatReportType;
import net.ihago.room.srv.follow.EPath;

/* JADX INFO: loaded from: classes7.dex */
public class AmongUsSeatPresenter extends AbsRoomSeatPresenter<com.yy.hiyo.channel.component.seat.seatview.h> {
    private com.yy.hiyo.relation.base.a L;
    private com.yy.hiyo.amongus.base.d M;
    private int N;
    private long O;

    class a extends com.yy.hiyo.channel.component.seat.holder.b<SeatItem, com.yy.hiyo.channel.component.seat.holder.h<SeatItem>> {
        final /* synthetic */ AmongUsSeatPresenter b;

        a(AmongUsSeatPresenter r1) {
            this.b = r1;
        }

        public static /* synthetic */ void r(a r0, SeatItem r1, View r2) {
            r0.w(r1, r2);
        }

        public static /* synthetic */ Unit s(Long r0, String r1) {
            return v(r0, r1);
        }

        public static /* synthetic */ Unit t(a r0, RelationInfo r1) {
            return r0.u(r1);
        }

        private /* synthetic */ Unit u(RelationInfo r2) {
            ToastUtils.l(AmongUsSeatPresenter.Vg(this.b), R.string.tips_subscr_success);
            return Unit.a;
        }

        private static /* synthetic */ Unit v(Long r1, String r2) {
            m.d("AmongUsSeatPresenter", "AmongUsSeatPresenter requestFollow fail,cause = " + r2, new Object[0]);
            return Unit.a;
        }

        private /* synthetic */ void w(SeatItem r7, View r8) {
            if (AmongUsSeatPresenter.Ug(this.b) == null) goto L6;
            AmongUsSeatPresenter.Ug(this.b).Bd(r7.uid, EPath.PATH_VOICE.getValue(), new j(this), new k());
            return;
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ long b(@NonNull Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            x((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return y(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull Object r2) {
            x((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return y(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b
        protected long q(@NonNull SeatItem r3) {
            return r3.index;
        }

        protected void x(@NonNull com.yy.hiyo.channel.component.seat.holder.h r2, @NonNull final SeatItem r3) {
            super.l(r2, r3);
            r2.d0(this.b.getRoomId());
            r2.c0(this.b);
            r2.itemView.findViewById(R.id.followIcon).setOnClickListener(new i(this, r3));
        }

        @NonNull
        protected com.yy.hiyo.channel.component.seat.holder.h y(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new g(k(r3, r4, R.layout.among_us_seat_item), (com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext());
        }
    }

    public AmongUsSeatPresenter() {
    }

    public static /* synthetic */ void Tg(com.yy.base.callback.a r0, w1 r1) {
        Zg(r0, r1);
    }

    static /* synthetic */ com.yy.hiyo.relation.base.a Ug(AmongUsSeatPresenter r0) {
        return r0.L;
    }

    static /* synthetic */ FragmentActivity Vg(AmongUsSeatPresenter r0) {
        return r0.getContext();
    }

    private boolean Wg(int r7) {
        if (this.N > 3) goto L9;
        if (r7 <= 3) goto L11;
        long r0 = SystemClock.elapsedRealtime();
        if ((r0 - this.O) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L12;
        this.O = r0;
        return true;
    L12:
        return false;
    L11:
        return false;
    L9:
        return false;
    }

    private int Yg() {
        Iterator<SeatItem> r0 = Of().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        SeatItem r2 = r0.next();
        if (r2.uid != com.yy.appbase.account.b.n()) goto L4;
        r1 = r2.index;
        goto L4
    L8:
        return r1;
    }

    private static /* synthetic */ void Zg(com.yy.base.callback.a r0, w1 r1) {
        if (r0 == null) goto L5;
        r0.onResponse(r1);
        return;
    }

    private void ah(SeatReportType r8) {
        com.yy.hiyo.amongus.base.d r0 = this.M;
        if (r0 == null) goto L5;
        r0.Yj(e(), r8, 1, Yg(), null);
        return;
    L5:
        m.d("AmongUsSeatPresenter", "reportSeatStatus fail mAmongUsService is null", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Xg();
    }

    protected com.yy.hiyo.channel.component.seat.seatview.h Xg() {
        com.yy.hiyo.channel.component.seat.seatview.h r0 = new com.yy.hiyo.channel.component.seat.seatview.h();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L5;
        this.L = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        this.M = (com.yy.hiyo.amongus.base.d) r1.U(com.yy.hiyo.amongus.base.d.class);
    L5:
        r0.i().w(SeatItem.class, new a(this));
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public boolean a9(int r2, final com.yy.base.callback.a<w1> r3) {
        return super.a9(r2, new h(r3));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected boolean fg() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ah(SeatReportType.REPORT_TYPE_LEAVE);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r3) {
        super.onSeatUpdate(r3);
        int r4 = Qf().g6().getHasUserSeatList().size();
        if (Wg(r4) == false) goto L5;
        ((AmongUsPresenter) getPresenter(AmongUsPresenter.class)).wf(x0.k(R.string.short_tips_among_us_create_guide));
    L5:
        this.N = r4;
        m.l("AmongUsSeatPresenter", "seat size change size = " + r4, new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    void onWindowStart() {
        m.l("AmongUsSeatPresenter", "onWindowStart", new Object[0]);
        ah(SeatReportType.REPORT_TYPE_FRONT);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onWindowStop() {
        m.l("AmongUsSeatPresenter", "onWindowStop", new Object[0]);
        ah(SeatReportType.REPORT_TYPE_BACKEND);
    }
}
