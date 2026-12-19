package com.yy.hiyo.channel.plugins.bocai.seat;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.featurelog.d;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.seatview.h;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.seat.bean.WealthSeatItem;
import com.yy.hiyo.mvp.base.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class WealthSeatPresenter extends SeatPresenter<h> implements com.yy.hiyo.channel.plugins.bocai.seat.a, com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c.d {
    private x L;
    private c M;
    private List<WealthSeatItem> N;
    private com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c O;
    private boolean P;
    private List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> Q;
    private com.yy.hiyo.channel.cbase.context.c R;
    private int S;

    class a implements Runnable {
        final /* synthetic */ WealthSeatPresenter a;

        a(WealthSeatPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WealthSeatPresenter.Ug(this.a) == null) goto L6;
            WealthSeatPresenter.Ug(this.a).a();
            return;
        }
    }

    class b extends com.yy.hiyo.channel.component.seat.holder.b<WealthSeatItem, com.yy.hiyo.channel.plugins.bocai.seat.b> {
        final /* synthetic */ WealthSeatPresenter b;

        b(WealthSeatPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            r((com.yy.hiyo.channel.plugins.bocai.seat.b) r1, (WealthSeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull Object r2) {
            r((com.yy.hiyo.channel.plugins.bocai.seat.b) r1, (WealthSeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        protected void r(@NonNull com.yy.hiyo.channel.plugins.bocai.seat.b r1, @NonNull WealthSeatItem r2) {
            super.l(r1, r2);
            if (this.b.getMvpContext() != 0) goto L6;
            return;
        L6:
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).isDestroy() == false) goto L8;
            return;
        L8:
            r1.d0(this.b.getRoomId());
            r1.c0(this.b);
        }

        @NonNull
        protected com.yy.hiyo.channel.plugins.bocai.seat.b s(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.channel.plugins.bocai.seat.b(k(r3, r4, R.layout.voice_room_wealth_item_channel), (com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext());
        }
    }

    public interface c {
        void a();

        void b(List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r1);

        void c(com.yy.hiyo.channel.plugins.bocai.data.bean.a r1, boolean r2);
    }

    public WealthSeatPresenter() {
        this.L = new x();
        this.N = new ArrayList();
        this.P = false;
        this.Q = new ArrayList();
        this.S = -1;
    }

    public static /* synthetic */ void Tg(WealthSeatPresenter r0, Map r1) {
        r0.Wg(r1);
    }

    static /* synthetic */ c Ug(WealthSeatPresenter r0) {
        return r0.M;
    }

    private /* synthetic */ void Wg(Map r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (this.P == false) goto L56;
        List<?> r7 = ((h) this.w).i().s();
        if (r7.size() > 0) goto L9;
    L16:
        ArrayList r0 = new ArrayList();
        int r2 = r7.size();
        int r3 = 0;
    L17:
        if (r3 >= r2) goto L22;
        if ((r7.get(r3) instanceof WealthSeatItem) == false) goto L21;
        r0.add((WealthSeatItem) r7.get(r3));
    L21:
        r3 = r3 + 1;
        goto L17
    L22:
        List<WealthSeatItem> r8 = Xg(r0);
        if (this.O == null) goto L43;
        ArrayList r1 = new ArrayList();
        ArrayList r4 = new ArrayList();
        if (this.Q.size() <= 0) goto L27;
        r1.addAll(this.Q);
    L27:
        Iterator<WealthSeatItem> r9 = r8.iterator();
    L29:
        if (r9.hasNext() == false) goto L36;
        WealthSeatItem r5 = r9.next();
        if (r5.hasShowResult() == true) goto L32;
        if (r5.getGameResultInfo() == null) goto L29;
        r4.add(r5);
        goto L29
    L32:
        r1.add(r5.getGameResultInfo());
        goto L29
    L36:
        c r10 = this.M;
        if (r10 == null) goto L39;
        r10.b(r1);
    L39:
        ((h) this.w).i().notifyDataSetChanged();
        this.O.o(r4);
        if (r4.size() <= 0) goto L42;
        this.O.r((WealthSeatItem) r4.get(0));
        goto L43
    L42:
        u.X(new a(this), 1000);
    L43:
        this.Q.clear();
        this.P = false;
        return;
    L9:
        if ((r7.get(0) instanceof WealthSeatItem) == true) goto L16;
        d.b("FTWealth", "init type not right:%s", new Object[]{r7});
        if (g.f == true) goto L15;
        return;
    L15:
        throw new RuntimeException("init type not right");
    }

    private List<WealthSeatItem> Xg(List<WealthSeatItem> r20) {
        d.b("FTWealth", "resumeData, init currentDiamond:%s", new Object[]{Integer.valueOf(this.S)});
        this.N.clear();
        WealthDataService r3 = WealthDataService.INSTANCE;
        long r6 = r3.getWealthDataModel().h();
        if (r6 <= 0) goto L59;
        long r8 = s1.k() / 1000;
        int r11 = (int) ((r8 - r6) / 6);
        d.b("FTWealth", "resume, serviceCurrentTime:%s, resultBeginTime:%s, timeSpace:%s", new Object[]{Long.valueOf(r8), Long.valueOf(r6), Integer.valueOf(r11)});
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r4 = r3.getWealthDataModel().c();
        if (r11 < r4.size()) goto L31;
        if (r20 == null) goto L59;
        int r7 = r20.size();
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L20;
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r10 = r4.iterator();
    L11:
        if (r10.hasNext() == false) goto L19;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r12 = r10.next();
        WealthSeatItem r13 = r20.get(r9);
        r13.setHasShowResult(false);
        if (r13.uid != r12.f()) goto L11;
        r13.setDiamond(r12.e());
        r13.setGameResultInfo(r12);
        r13.setHasShowResult(true);
        r13.setFirstNumber(false);
        r20.set(r9, r13);
        this.N.add(r13);
        if (r13.hasShowResult() == false) goto L19;
        if (r13.getDiamond() <= this.S) goto L19;
        this.S = r13.getDiamond();
    L19:
        r9 = r9 + 1;
        goto L8
    L20:
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r5 = r4.iterator();
    L22:
        if (r5.hasNext() == false) goto L59;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r14 = r5.next();
        Iterator<WealthSeatItem> r15 = r20.iterator();
        boolean r16 = false;
    L25:
        if (r15.hasNext() == false) goto L29;
        if (r14.f() != r15.next().uid) goto L25;
        r16 = true;
        goto L25
    L29:
        if (r16 == true) goto L22;
        this.Q.add(r14);
        goto L22
    L31:
        int r17 = r20.size();
        int r18 = 0;
        int r19 = 0;
    L32:
        if (r18 >= r17) goto L47;
        int r21 = r4.size();
        int r110 = 0;
    L34:
        if (r110 >= r21) goto L46;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r111 = r4.get(r110);
        WealthSeatItem r112 = r20.get(r18);
        r112.setHasShowResult(false);
        if (r112.uid == r111.f()) goto L37;
        r110 = r110 + 1;
        goto L34
    L37:
        r112.setDiamond(r111.e());
        r112.setGameResultInfo(r111);
        if (r19 > r11) goto L40;
        r112.setHasShowResult(true);
    L40:
        r112.setFirstNumber(false);
        r20.set(r18, r112);
        r19 = r19 + 1;
        this.N.add(r112);
        if (r112.hasShowResult() == false) goto L46;
        if (r112.getDiamond() <= this.S) goto L46;
        this.S = r112.getDiamond();
    L46:
        r18 = r18 + 1;
        goto L32
    L47:
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r22 = r4.iterator();
    L49:
        if (r22.hasNext() == false) goto L58;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r23 = r22.next();
        Iterator<WealthSeatItem> r24 = r20.iterator();
        boolean r25 = false;
    L52:
        if (r24.hasNext() == false) goto L56;
        if (r23.f() != r24.next().uid) goto L52;
        r25 = true;
        goto L52
    L56:
        if (r25 == true) goto L49;
        this.Q.add(r23);
        goto L49
    L58:
        d.b("FTWealth", "resumeData:%s", new Object[]{this.N});
    L59:
        d.b("FTWealth", "resumeData, currentDiamond:%s", new Object[]{Integer.valueOf(this.S)});
        Iterator<WealthSeatItem> r26 = r20.iterator();
    L61:
        if (r26.hasNext() == false) goto L68;
        WealthSeatItem r27 = r26.next();
        if (r27.getDiamond() >= this.S) goto L65;
        r27.setFirstNumber(false);
        goto L61
    L65:
        if (r27.hasShowResult() == false) goto L61;
        r27.setFirstNumber(true);
        goto L61
    L68:
        return r20;
    }

    private List<WealthSeatItem> Yg() {
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealth", "updateSeatResultData roomPageContext destroy", new Object[0]);
        return null;
    L6:
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r0 = WealthDataService.INSTANCE.getWealthDataModel().c();
        List<?> r4 = ((h) this.w).i().s();
        if (r4.size() > 0) goto L9;
    L16:
        d.b("FTWealth", "showResult:%s", new Object[]{r0});
        ArrayList r1 = new ArrayList();
        int r2 = r4.size();
        int r5 = 0;
    L17:
        if (r5 >= r2) goto L22;
        if ((r4.get(r5) instanceof WealthSeatItem) == false) goto L21;
        r1.add((WealthSeatItem) r4.get(r5));
    L21:
        r5 = r5 + 1;
        goto L17
    L22:
        ArrayList r3 = new ArrayList();
        Iterator r6 = r1.iterator();
    L24:
        if (r6.hasNext() == false) goto L31;
        WealthSeatItem r7 = (WealthSeatItem) r6.next();
        int r8 = r0.size();
        int r9 = 0;
    L26:
        if (r9 >= r8) goto L24;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r10 = r0.get(r9);
        if (r7.uid == r10.f()) goto L29;
        r9 = r9 + 1;
        goto L26
    L29:
        r7.setHasShowResult(false);
        r7.setDiamond(r10.e());
        r7.setGameResultInfo(r10);
        r7.setFirstNumber(false);
        this.N.add(r7);
        r3.add(r7);
        goto L24
    L31:
        return r3;
    L9:
        if ((r4.get(0) instanceof WealthSeatItem) == true) goto L16;
        d.b("FTWealth", "updateSeatResultData type not right:%s", new Object[]{r4});
        if (g.f == true) goto L15;
        return null;
    L15:
        throw new RuntimeException("updateSeatResultData type not right");
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void E7(c r4) {
        this.S = -1;
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealth", "showResult roomPageContext destroy", new Object[0]);
        return;
    L6:
        this.N.clear();
        List<WealthSeatItem> r0 = Yg();
        if (r0 == null) goto L11;
        this.O.o(r0);
        if (r0.size() <= 0) goto L11;
        this.O.r(r0.get(0));
    L11:
        ((h) this.w).i().notifyDataSetChanged();
        this.M = r4;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c.d
    public void Hb(WealthSeatItem r2) {
        if (r2 == null) goto L5;
        this.O.r(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected List<SeatItem> Hf(List<m1> r14) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r14.size()) goto L6;
        WealthSeatItem r3 = new WealthSeatItem();
        super.dg(r3, r14.get(r2));
        r0.add(r3);
        r2 = r2 + 1;
        goto L4
    L6:
        d.b("FTWealth", "intercept:%s", new Object[]{this.N});
        List<WealthSeatItem> r4 = this.N;
        if (r4 == null) goto L31;
        Iterator<WealthSeatItem> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L19;
        WealthSeatItem r6 = r5.next();
        int r7 = r0.size();
        int r8 = 0;
    L12:
        if (r8 >= r7) goto L10;
        if (((WealthSeatItem) r0.get(r8)).uid == 0) goto L18;
        if (((WealthSeatItem) r0.get(r8)).uid != r6.uid) goto L18;
        r6.index = ((WealthSeatItem) r0.get(r8)).index;
        r6.roleType = ((WealthSeatItem) r0.get(r8)).roleType;
        r6.isSpeaking = ((WealthSeatItem) r0.get(r8)).isSpeaking;
        r6.payLoad = ((WealthSeatItem) r0.get(r8)).payLoad;
        r6.statusFlag = ((WealthSeatItem) r0.get(r8)).statusFlag;
        r6.uid = ((WealthSeatItem) r0.get(r8)).uid;
        r6.userInfo = ((WealthSeatItem) r0.get(r8)).userInfo;
        r6.mCalculatorData.t(true);
        r0.set(r8, r6);
    L18:
        r8 = r8 + 1;
        goto L12
    L19:
        int r15 = r0.size();
    L20:
        if (r1 >= r15) goto L31;
        Iterator<WealthSeatItem> r9 = this.N.iterator();
    L23:
        if (r9.hasNext() == false) goto L29;
        WealthSeatItem r10 = r9.next();
        WealthSeatItem r11 = (WealthSeatItem) r0.get(r1);
        long r12 = r11.uid;
        if (r12 == 0) goto L23;
        if (r12 != r10.uid) goto L23;
        r11.setDiamond(r10.getDiamond());
        r11.setHasShowResult(r10.hasShowResult());
        r11.setFirstNumber(r10.isFirstNumber());
        r0.set(r1, r10);
    L29:
        r1 = r1 + 1;
    L31:
        return new ArrayList(r0);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Vg();
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void Oe(com.yy.hiyo.channel.cbase.context.c r4, c r5) {
        this.S = -1;
        d.b("FTWealth", "resume", new Object[0]);
        this.M = r5;
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealth", "resume roomPageContext destroy", new Object[0]);
        return;
    L6:
        this.L.E0(Lifecycle.Event.ON_RESUME);
        this.P = true;
    }

    protected h Vg() {
        h r0 = new h();
        r0.i().w(WealthSeatItem.class, new b(this));
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c.d
    public void cb(WealthSeatItem r17, WealthSeatItem r18) {
        boolean r3 = false;
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealthRoomPageContext", "onFinished roomPageContext destroy", new Object[0]);
        return;
    L6:
        d.b("FTWealth", "onFinished, current:%s, next:%s", new Object[]{r17, r18});
        if (this.M == null) goto L66;
        if (r17 != null) goto L10;
        return;
    L10:
        if (this.S != (-1)) goto L12;
    L14:
        List<?> r4 = ((h) this.w).i().s();
        if (r4.size() > 0) goto L17;
    L24:
        d.b("FTWealth", "onFinished list:%s", new Object[]{r4});
        int r8 = r4.size();
        int r9 = 0;
    L26:
        if (r9 >= r8) goto L36;
        if ((r4.get(r9) instanceof WealthSeatItem) == true) goto L30;
        d.b("FTWealth", "onFinished data type not right:%s", new Object[]{r4});
    L35:
        r9 = r9 + 1;
        goto L26
    L30:
        if (((WealthSeatItem) r4.get(r9)).uid != r17.uid) goto L35;
        r17.setHasShowResult(true);
        if (this.S != (-1)) goto L36;
        r17.setFirstNumber(true);
        this.S = r17.getDiamond();
    L36:
        d.b("FTWealth", "mCurrentDiamond:%s", new Object[]{Integer.valueOf(this.S)});
        int r7 = r4.size();
        int r10 = 0;
    L37:
        if (r10 >= r7) goto L50;
        if ((r4.get(r10) instanceof WealthSeatItem) == false) goto L48;
        WealthSeatItem r11 = (WealthSeatItem) r4.get(r10);
        if (r11.getDiamond() >= this.S) goto L46;
        if (r11.hasShowResult() == false) goto L49;
        r11.setFirstNumber(false);
    L49:
        r10 = r10 + 1;
        goto L37
    L46:
        if (r11.hasShowResult() == false) goto L49;
        r11.setFirstNumber(true);
        this.S = r11.getDiamond();
        goto L49
    L48:
        d.b("FTWealth", "onFinished data type not right:%s", new Object[]{r4});
        goto L49
    L50:
        d.b("FTWealth", "onFinished size:%s, item:%s", new Object[]{Integer.valueOf(this.N.size()), this.N});
        ((h) this.w).i().notifyDataSetChanged();
        if (r18 != null) goto L54;
        r3 = true;
    L54:
        this.M.c(r17.getGameResultInfo(), r3);
        return;
    L17:
        if ((r4.get(0) instanceof WealthSeatItem) == true) goto L24;
        d.b("FTWealth", "onFinished type not right:%s", new Object[]{r4});
        if (g.f == true) goto L23;
        return;
    L23:
        throw new RuntimeException("onFinished type not right");
    L12:
        if (r17.getDiamond() <= this.S) goto L14;
        this.S = r17.getDiamond();
        goto L14
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void d1(com.yy.hiyo.channel.cbase.context.c r2, com.yy.hiyo.channel.cbase.tools.h r3) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c r0 = this.O;
        if (r0 == null) goto L6;
        r0.q(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void destroy() {
        d.b("FTWealth", "SeatViewManager destroy", new Object[0]);
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealth", "destroy roomPageContext destroy", new Object[0]);
        return;
    L6:
        this.O.h();
        this.N.clear();
        WealthDataService.INSTANCE.getWealthDataModel().B(null);
        this.L.E0(Lifecycle.Event.ON_PAUSE);
        this.L.E0(Lifecycle.Event.ON_STOP);
        this.L.E0(Lifecycle.Event.ON_DESTROY);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void he(com.yy.hiyo.channel.cbase.context.c r4) {
        this.O = new com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c(r4, this);
        if (r4 != null) goto L5;
        return;
    L5:
        this.R = r4;
        d.b("FTWealthRoomPageContext", "SeatViewManager roomPageContext hashCode:%s", new Object[]{Integer.valueOf(r4.hashCode())});
        if (this.R.isDestroy() == false) goto L9;
        d.b("FTWealth", "SeatViewManager roomPageContext destroy", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void k1(List<Long> r9) {
        if (this.R.isDestroy() == false) goto L7;
        d.b("FTWealth", "updateSeat roomPageContext destroy", new Object[0]);
        return;
    L7:
        if (this.w != 0) goto L10;
        d.a("FTWealth", "updateSeat seatview wrapper is null!", new Object[0]);
        return;
    L10:
        this.N.clear();
        List<?> r0 = ((h) this.w).i().s();
        if (r0.size() > 0) goto L13;
    L20:
        ArrayList r3 = new ArrayList();
        int r5 = r0.size();
        int r6 = 0;
    L21:
        if (r6 >= r5) goto L26;
        if ((r0.get(r6) instanceof WealthSeatItem) == false) goto L25;
        r3.add((WealthSeatItem) r0.get(r6));
    L25:
        r6 = r6 + 1;
        goto L21
    L26:
        if (r9 != null) goto L28;
    L42:
        Iterator r10 = r3.iterator();
    L44:
        if (r10.hasNext() == false) goto L49;
        WealthSeatItem r7 = (WealthSeatItem) r10.next();
        if (r7 == null) goto L44;
        r7.setDiamond(0);
        r7.setReady(false);
        r3.set(r3.indexOf(r7), r7);
        this.N.add(r7);
        goto L44
    L49:
        d.b("FTWealth", "memberList null update seat:%s", new Object[]{r0});
        ((h) this.w).i().notifyDataSetChanged();
        return;
    L28:
        if (r9.size() == 0) goto L42;
        Iterator r1 = r3.iterator();
    L32:
        if (r1.hasNext() == false) goto L40;
        WealthSeatItem r8 = (WealthSeatItem) r1.next();
        if (r8 == null) goto L32;
        r8.setDiamond(0);
        r8.setReady(false);
        if (r9.contains(Long.valueOf(r8.uid)) == false) goto L39;
        r8.setReady(true);
    L39:
        r3.set(r3.indexOf(r8), r8);
        this.N.add(r8);
        goto L32
    L40:
        d.b("FTWealth", "update seat:%s", new Object[]{r3});
        ((h) this.w).i().notifyDataSetChanged();
        return;
    L13:
        if ((r0.get(0) instanceof WealthSeatItem) == true) goto L20;
        d.b("FTWealth", "updateSeat type not right:%s", new Object[]{r0});
        if (g.f == true) goto L19;
        return;
    L19:
        throw new RuntimeException("updateSeat type not right");
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.seat.a
    public void lc(com.yy.hiyo.channel.plugins.voiceroom.b r3) {
        this.O.p(r3);
        if (this.R.isDestroy() == false) goto L6;
        d.b("FTWealth", "init roomPageContext destroy", new Object[0]);
        return;
    L6:
        ((SeatLocationPresenter) this.R.getPresenter(SeatLocationPresenter.class)).K1(false).j(this.L, new com.yy.hiyo.channel.plugins.bocai.seat.c(this));
        this.L.E0(Lifecycle.Event.ON_START);
    }
}
