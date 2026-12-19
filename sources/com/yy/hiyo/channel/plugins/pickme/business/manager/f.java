package com.yy.hiyo.channel.plugins.pickme.business.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.room.srv.makefriend.CPData;
import net.ihago.room.srv.makefriend.GetConfigReq;
import net.ihago.room.srv.makefriend.GetConfigRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class f extends com.yy.hiyo.channel.plugins.pickme.business.manager.a implements com.yy.hiyo.channel.plugins.pickme.business.manager.c, j1 {
    private final androidx.collection.e<com.yy.hiyo.channel.plugins.pickme.bean.d> f;
    private final t<PlayerUpdateData> g;
    private final t<Boolean> h;
    private final t<com.yy.hiyo.channel.plugins.pickme.bean.g> i;
    private final t<Boolean> j;
    private final t<List<CPData>> k;
    private final t<Boolean> l;
    private com.yy.hiyo.channel.plugins.pickme.bean.c m;
    private boolean n;
    private final com.yy.hiyo.channel.plugins.pickme.model.base.a o;

    class a extends k<GetConfigRes> {
        final /* synthetic */ f g;

        a(f r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            m.l("FTPickMe#PlayerManager", "getConfig onError code:$code $reason", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        public void x(@NonNull GetConfigRes r7, long r8, String r10) {
            super.w(r7, r8, r10);
            m.l("FTPickMe#PlayerManager", "getConfig onResponse code $code ${message.is_queue_white_room}", new Object[0]);
            if (r.u(r8) == false) goto L5;
            f.I(this.g, new com.yy.hiyo.channel.plugins.pickme.bean.c(r7.cp_diamond, r7.host_gift_ids, r7.show_configs, r7.vip_diamond.longValue()));
            return;
        L5:
            m.d("FTPickMe#PlayerManager", "getConfig onError code:$code", new Object[0]);
        }
    }

    class b implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ long a;
        final /* synthetic */ f b;

        b(f r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r4, String r6) {
            m.d("FTPickMe#PlayerManager", "publishPlayerChoice failed, uid=%d, code=%d, msg=%s", new Object[]{Long.valueOf(this.a), Long.valueOf(r4), r6});
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#PlayerManager", "publishPlayerChoice success, uid=%d", new Object[]{Long.valueOf(this.a)});
        }
    }

    class c implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ f c;

        c(f r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r4, String r6) {
            m.d("FTPickMe#PlayerManager", "selectFriend failed, uid=%d, isSelect=%b, code=%d, msg=%s", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b), Long.valueOf(r4), r6});
            f.J(this.c).q(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#PlayerManager", "selectFriend success, uid=%d, isSelect=%b", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b)});
            f.J(this.c).q(Boolean.FALSE);
        }
    }

    class d extends com.yy.hiyo.channel.plugins.pickme.model.base.e {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void c(List<CPData> r15) {
            com.yy.hiyo.channel.plugins.pickme.base.d r0 = this.a.a;
            if (r0 != null) goto L5;
        L7:
            h1 r1 = null;
        L8:
            androidx.collection.e r2 = new androidx.collection.e(r15.size());
            Iterator<CPData> r16 = r15.iterator();
        L10:
            if (r16.hasNext() == false) goto L32;
            CPData r3 = r16.next();
            if (r1 == null) goto L14;
            int r4 = r1.Eb(r3.uid.longValue());
        L15:
            if (r1 == null) goto L17;
            int r5 = r1.Eb(r3.cp_uid.longValue());
        L18:
            if (r4 < r5) goto L20;
            long r6 = r3.uid.longValue();
            long r8 = r3.cp_uid.longValue();
        L22:
            if (r6 <= 0) goto L31;
            if (r8 <= 0) goto L31;
            if (r2.i(r6) != null) goto L10;
            if (r2.i(r8) != null) goto L10;
            com.yy.hiyo.channel.plugins.pickme.bean.b r7 = new com.yy.hiyo.channel.plugins.pickme.bean.b();
            r7.n(r6);
            r7.m(r4);
            r7.r(r8);
            r7.q(r5);
            r7.j(r3.total_cp.longValue());
            com.yy.hiyo.channel.plugins.pickme.bean.g r9 = new com.yy.hiyo.channel.plugins.pickme.bean.g();
            r9.b(r7);
            r9.c(System.currentTimeMillis());
            f.P(this.a).q(r9);
            r2.m(r6, r7);
            r2.m(r8, r7);
        L31:
            m.d("FTPickMe#PlayerManager", "onCPShowAnimNotify error uid!", new Object[0]);
            goto L10
        L20:
            r6 = r3.cp_uid.longValue();
            r8 = r3.uid.longValue();
            int r13 = r5;
            r5 = r4;
            r4 = r13;
            goto L22
        L17:
            r5 = 0;
            goto L18
        L14:
            r4 = 0;
            goto L15
        L32:
            return;
        L5:
            if (r0.b() == null) goto L7;
            r1 = this.a.a.c().getChannel().T2();
            goto L8
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void d(List<com.yy.hiyo.channel.plugins.pickme.bean.d> r3) {
            m.o();
            Iterator<com.yy.hiyo.channel.plugins.pickme.bean.d> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            com.yy.hiyo.channel.plugins.pickme.bean.d r0 = r4.next();
            f.K(this.a, r0);
            goto L4
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void f(com.yy.hiyo.channel.plugins.pickme.bean.e r4) {
            m.o();
            Iterator<com.yy.hiyo.channel.plugins.pickme.bean.d> r0 = r4.b().iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            com.yy.hiyo.channel.plugins.pickme.bean.d r1 = r0.next();
            f.M(this.a, r1);
            goto L4
        L7:
            if (f.N(this.a) == true) goto L9;
            return;
        L9:
            if (com.yy.base.utils.r.f(r4.a()) == true) goto L14;
            f.O(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void h(List<CPData> r9, boolean r10) {
            if (r10 == false) goto L20;
            if (r9 != null) goto L5;
            return;
        L5:
            if (r9.isEmpty() == true) goto L27;
            List r11 = (List) f.Q(this.a).f();
            if (r11 == null) goto L20;
            if (r11.isEmpty() == true) goto L20;
            CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(r9);
            Iterator r12 = r11.iterator();
        L14:
            if (r12.hasNext() == false) goto L18;
            CPData r1 = (CPData) r12.next();
            if (f.R(this.a, r9, r1.uid.longValue(), r1.cp_uid.longValue()) == true) goto L14;
            r0.add(r1);
            goto L14
        L18:
            f.Q(this.a).q(r0);
            return;
        L27:
            return;
        L20:
            f.Q(this.a).q(r9);
        }
    }

    public f(@NotNull com.yy.hiyo.channel.plugins.pickme.base.d r2, @NotNull com.yy.hiyo.channel.plugins.pickme.model.base.b r3, String r4) {
        super(r2, r3);
        this.f = new androidx.collection.e();
        this.g = new t();
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.k = new t();
        this.l = new t();
        this.o = new d(this);
        this.n = com.yy.hiyo.channel.cbase.e.b.getBoolean("key_pick_me_show_cp_rule", true);
        Y(r4);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.bean.c I(f r0, com.yy.hiyo.channel.plugins.pickme.bean.c r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ t J(f r0) {
        return r0.j;
    }

    static /* synthetic */ void K(f r0, com.yy.hiyo.channel.plugins.pickme.bean.d r1) {
        r0.Z(r1);
    }

    static /* synthetic */ void M(f r0, com.yy.hiyo.channel.plugins.pickme.bean.d r1) {
        r0.d0(r1);
    }

    static /* synthetic */ boolean N(f r0) {
        return r0.n;
    }

    static /* synthetic */ void O(f r0) {
        r0.T();
    }

    static /* synthetic */ t P(f r0) {
        return r0.i;
    }

    static /* synthetic */ t Q(f r0) {
        return r0.k;
    }

    static /* synthetic */ boolean R(f r0, List r1, long r2, long r4) {
        return r0.V(r1, r2, r4);
    }

    private boolean S() {
        int r1 = 0;
    L4:
        if (r1 >= this.f.q()) goto L9;
        if (this.f.r(r1).b() == 1) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L9:
        return false;
    }

    private void T() {
        if (this.n == true) goto L5;
        return;
    L5:
        this.n = false;
        com.yy.hiyo.channel.cbase.e.b.putBoolean("key_pick_me_show_cp_rule", false);
        this.l.q(Boolean.TRUE);
    }

    private long U(long r6) {
        List<CPData> r0 = this.k.f();
        if (com.yy.base.utils.r.f(r0) == true) goto L15;
        Iterator<CPData> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L21;
        CPData r2 = r1.next();
        if (r2.uid.longValue() == r6) goto L9;
        if (r2.cp_uid.longValue() != r6) goto L6;
        Long r7 = r2.uid;
    L11:
        return r7.longValue();
    L9:
        r7 = r2.cp_uid;
        goto L11
    L21:
        return 0;
    L15:
        return 0;
    }

    private boolean V(List<CPData> r5, long r6, long r8) {
        Iterator<CPData> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        CPData r0 = r7.next();
        if (r0.uid.longValue() == r6) goto L13;
        if (r0.uid.longValue() == r8) goto L23;
        if (r0.cp_uid.longValue() == r6) goto L24;
        if (r0.cp_uid.longValue() != r8) goto L4;
        return true;
    L24:
        return true;
    L23:
        return true;
    L13:
        return true;
    L15:
        return false;
    }

    private boolean W(long r6) {
        List<CPData> r0 = this.k.f();
        if (com.yy.base.utils.r.f(r0) == true) goto L13;
        Iterator<CPData> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L20;
        CPData r2 = r1.next();
        if (r2.uid.longValue() == r6) goto L11;
        if (r2.cp_uid.longValue() != r6) goto L6;
        return true;
    L11:
        return true;
    L20:
        return false;
    L13:
        return false;
    }

    private void X(int r3, long r4) {
        this.g.q(new PlayerUpdateData(r3, r4));
        f0();
    }

    private void Y(String r4) {
        GetConfigReq r0 = new GetConfigReq().newBuilder().build();
        r.o().I(r4, r0, new a(this));
    }

    private void Z(com.yy.hiyo.channel.plugins.pickme.bean.d r1) {
        a0(r1);
    }

    private void a0(com.yy.hiyo.channel.plugins.pickme.bean.d r6) {
        if (r6 != null) goto L6;
        m.d("FTPickMe#PlayerManager", "player info update, but player is null", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.plugins.pickme.bean.d r2 = this.f.i(r6.c());
        if (r2 != null) goto L10;
        m.d("FTPickMe#PlayerManager", "player info update, but uid not in players", new Object[0]);
        return;
    L10:
        m.l("FTPickMe#PlayerManager", "player info update, %s -> %s", new Object[]{r2, r6});
        r2.d(r6.a());
        r2.e(r6.b());
        X(2, r6.c());
    }

    private void b0(long r5) {
        m.l("FTPickMe#PlayerManager", "player join, uid=" + r5, new Object[0]);
        if (this.f.i(r5) == null) goto L5;
        this.f.n(r5);
    L5:
        com.yy.hiyo.channel.plugins.pickme.bean.d r0 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
        r0.f(r5);
        r0.e(0);
        if (W(r5) == false) goto L8;
        r0.d(U(r5));
        r0.e(2);
    L8:
        this.f.m(r5, r0);
        X(0, r5);
    }

    private void c0(long r4) {
        m.l("FTPickMe#PlayerManager", "player leave, uid=" + r4, new Object[0]);
        this.f.n(r4);
        X(1, r4);
    }

    private void d0(com.yy.hiyo.channel.plugins.pickme.bean.d r1) {
        a0(r1);
    }

    private void e0(long r5, boolean r7) {
        m.l("FTPickMe#PlayerManager", "selectPeopleReal, uid=%d, isSelect=%b", new Object[]{Long.valueOf(r5), Boolean.valueOf(r7)});
        if (this.j.f() != null) goto L5;
    L8:
        this.j.q(Boolean.TRUE);
        this.b.c(r5, r7, new c(this, r5, r7));
        return;
    L5:
        if (this.j.f().booleanValue() == false) goto L8;
        m.d("FTPickMe#PlayerManager", "selectPeopleReal, but select people requesting", new Object[0]);
    }

    private void f0() {
        boolean r0 = S();
        if (this.h.f() != null) goto L5;
    L7:
        this.h.q(Boolean.valueOf(r0));
        return;
    L5:
        if (this.h.f().booleanValue() != r0) goto L7;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    public LiveData<Boolean> A() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void B(List<com.yy.hiyo.channel.plugins.pickme.bean.d> r5) {
        this.f.c();
        if (r5 != null) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.channel.plugins.pickme.bean.d> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        com.yy.hiyo.channel.plugins.pickme.bean.d r0 = r6.next();
        this.f.m(r0.c(), r0);
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void E(List<CPData> r2) {
        this.k.q(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void a() {
        super.a();
        this.a.c().getChannel().T2().Q6(this);
        this.b.d(this.o);
        this.f.c();
        this.k.q(null);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    public LiveData<Boolean> b() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void c() {
        int r1 = 0;
    L4:
        if (r1 >= this.f.q()) goto L6;
        com.yy.hiyo.channel.plugins.pickme.bean.d r2 = this.f.r(r1);
        r2.d(0);
        r2.e(0);
        a0(r2);
        r1 = r1 + 1;
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    @Nullable
    public com.yy.hiyo.channel.plugins.pickme.bean.c getConfig() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void h(long r4) {
        m.l("FTPickMe#PlayerManager", "publishPlayerChoice, uid=%d", new Object[]{Long.valueOf(r4)});
        this.b.f(r4, new b(this, r4));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    public LiveData<com.yy.hiyo.channel.plugins.pickme.bean.g> j() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void o(long r4) {
        m.l("FTPickMe#PlayerManager", "selfLikePeople, uid=" + r4, new Object[0]);
        e0(r4, true);
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class, thread = 1)
    public void onSeatDataChanged(com.yy.base.event.kvo.b r9) {
        List<Long> r10 = ((SeatData) r9.t()).getSeatUidsList();
        HashSet r0 = new HashSet(this.f.q());
        int r1 = 0;
    L4:
        if (r1 >= this.f.q()) goto L6;
        r0.add(Long.valueOf(this.f.l(r1)));
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator<Long> r2 = r10.iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Long r3 = r2.next();
        if (r3.longValue() <= 0) goto L8;
        if (r0.contains(r3) == true) goto L8;
        b0(r3.longValue());
        goto L8
    L15:
        Iterator r4 = r0.iterator();
    L17:
        if (r4.hasNext() == false) goto L21;
        Long r5 = (Long) r4.next();
        if (r10.contains(r5) == true) goto L17;
        c0(r5.longValue());
        goto L17
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r9) {
        List<Long> r10 = this.a.c().getChannel().T2().d6();
        HashSet r0 = new HashSet(this.f.q());
        int r1 = 0;
    L4:
        if (r1 >= this.f.q()) goto L6;
        r0.add(Long.valueOf(this.f.l(r1)));
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator<Long> r2 = r10.iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Long r3 = r2.next();
        if (r3.longValue() <= 0) goto L8;
        if (r0.contains(r3) == true) goto L8;
        b0(r3.longValue());
        goto L8
    L15:
        Iterator r4 = r0.iterator();
    L17:
        if (r4.hasNext() == false) goto L21;
        Long r5 = (Long) r4.next();
        if (r10.contains(r5) == true) goto L17;
        c0(r5.longValue());
        goto L17
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    public LiveData<PlayerUpdateData> s() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.c
    public void t(long r5) {
        m.l("FTPickMe#PlayerManager", "selfUnlikePeople, uid=" + r5, new Object[0]);
        e0(r5, false);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    @Nullable
    public com.yy.hiyo.channel.plugins.pickme.bean.d u(long r2) {
        return this.f.i(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void v() {
        super.v();
        f0();
        this.j.q(Boolean.FALSE);
        this.a.c().getChannel().T2().o2(this);
        this.b.j(this.o);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
    public LiveData<List<CPData>> w() {
        return this.k;
    }
}
