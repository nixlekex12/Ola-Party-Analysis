package com.yy.hiyo.channel.plugins.pickme.business;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.channel.plugins.pickme.bean.f;
import com.yy.hiyo.channel.plugins.pickme.bean.g;
import com.yy.hiyo.channel.plugins.pickme.model.base.d;
import java.util.List;
import net.ihago.room.srv.makefriend.CPData;

/* JADX INFO: loaded from: classes7.dex */
public class b extends com.yy.hiyo.channel.plugins.pickme.business.a {
    private com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a c;

    class a implements d<f> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.base.c a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.channel.plugins.pickme.business.base.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public void a(long r2, String r4) {
            m.d("FTPickMe#PickMePlayController", "preparePickMe, getRoundInfo failed, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
            com.yy.hiyo.channel.plugins.pickme.business.base.c r3 = this.a;
            if (r3 == null) goto L6;
            r3.onFailure();
            return;
        }

        public void b(f r5) {
            m.o();
            if (r5.e() == true) goto L8;
            com.yy.hiyo.channel.plugins.pickme.business.base.c r6 = this.a;
            if (r6 == null) goto L12;
            r6.a();
            return;
        L12:
            return;
        L8:
            boolean r0 = r5.d();
            m.l("FTPickMe#PickMePlayController", "preparePickMe is new pick me: %s", new Object[]{Boolean.valueOf(r0)});
            this.b.a.e(r0);
            b.h(this.b, r5);
            com.yy.hiyo.channel.plugins.pickme.business.base.c r7 = this.a;
            if (r7 == null) goto L13;
            r7.onSuccess();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public /* bridge */ /* synthetic */ void onSuccess(f r1) {
            b(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.business.b$b, reason: collision with other inner class name */
    class C1618b implements d<f> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.base.c a;
        final /* synthetic */ b b;

        C1618b(b r1, com.yy.hiyo.channel.plugins.pickme.business.base.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public void a(long r2, String r4) {
            m.d("FTPickMe#PickMePlayController", "updateRoundInfo, getRoundInfo failed, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
            com.yy.hiyo.channel.plugins.pickme.business.base.c r3 = this.a;
            if (r3 == null) goto L6;
            r3.onFailure();
            return;
        }

        public void b(f r5) {
            m.o();
            if (r5.e() == true) goto L8;
            com.yy.hiyo.channel.plugins.pickme.business.base.c r6 = this.a;
            if (r6 == null) goto L12;
            r6.a();
            return;
        L12:
            return;
        L8:
            boolean r0 = r5.d();
            m.l("FTPickMe#PickMePlayController", "updateRoundInfo, is new pick me: %s", new Object[]{Boolean.valueOf(r0)});
            this.b.a.e(r0);
            b.i(this.b, r5);
            com.yy.hiyo.channel.plugins.pickme.business.base.c r7 = this.a;
            if (r7 == null) goto L13;
            r7.onSuccess();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public /* bridge */ /* synthetic */ void onSuccess(f r1) {
            b(r1);
        }
    }

    class c implements com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        public LiveData<Boolean> A() {
            return this.a.b.D().A();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.d
        public LiveData<Integer> L() {
            return this.a.b.z().L();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        public LiveData<Boolean> b() {
            return this.a.b.D().b();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        @Nullable
        public com.yy.hiyo.channel.plugins.pickme.bean.c getConfig() {
            return this.a.b.D().getConfig();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.b
        public LiveData<Integer> getStatus() {
            return this.a.b.F().getStatus();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        public LiveData<g> j() {
            return this.a.b.D().j();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.b
        public long m() {
            return this.a.b.F().m();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        public LiveData<PlayerUpdateData> s() {
            return this.a.b.D().s();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        @Nullable
        public com.yy.hiyo.channel.plugins.pickme.bean.d u(long r2) {
            return this.a.b.D().u(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.c
        public LiveData<List<CPData>> w() {
            return this.a.b.D().w();
        }
    }

    public b(@NonNull com.yy.hiyo.channel.plugins.pickme.base.d r1) {
        super(r1);
    }

    static /* synthetic */ void h(b r0, f r1) {
        r0.q(r1);
    }

    static /* synthetic */ void i(b r0, f r1) {
        r0.r(r1);
    }

    private void j() {
        m.l("FTPickMe#PickMePlayController", "handleChooseClicked", new Object[0]);
        this.b.F().i();
    }

    private void k() {
        m.l("FTPickMe#PickMePlayController", "handleNewRoundClicked", new Object[0]);
        this.b.F().k();
    }

    private void l() {
        m.l("FTPickMe#PickMePlayController", "handlePublishClicked", new Object[0]);
        this.b.F().p();
    }

    private void m(Bundle r6) {
        m.l("FTPickMe#PickMePlayController", "handlePublishPlayerChoice", new Object[0]);
        if (r6 != null) goto L6;
        m.d("FTPickMe#PickMePlayController", "handlePublishPlayerChoice, but data is null", new Object[0]);
        return;
    L6:
        long r3 = r6.getLong("seatUid", 0);
        if (r3 <= 0) goto L10;
        this.b.D().h(r3);
        return;
    }

    private void n(Bundle r6) {
        m.l("FTPickMe#PickMePlayController", "handleSelectPeople", new Object[0]);
        if (r6 != null) goto L6;
        m.d("FTPickMe#PickMePlayController", "handleSelectPeople, but data is null", new Object[0]);
        return;
    L6:
        long r3 = r6.getLong("seatUid", 0);
        if (r3 <= 0) goto L10;
        this.b.D().o(r3);
        return;
    }

    private void o() {
        m.l("FTPickMe#PickMePlayController", "handleStartCpAnimShow", new Object[0]);
        this.b.F().f();
    }

    private void p(Bundle r6) {
        m.l("FTPickMe#PickMePlayController", "handleUnselectPeople", new Object[0]);
        if (r6 != null) goto L6;
        m.d("FTPickMe#PickMePlayController", "handleUnselectPeople, but data is null", new Object[0]);
        return;
    L6:
        long r3 = r6.getLong("seatUid", 0);
        if (r3 <= 0) goto L10;
        this.b.D().t(r3);
        return;
    }

    private void q(f r3) {
        this.b.D().e(this);
        this.b.F().e(this);
        this.b.z().e(this);
        this.b.F().r(r3.c());
        this.b.D().B(r3.b());
        this.b.D().E(r3.a());
        this.b.v();
    }

    private void r(f r3) {
        this.b.F().r(r3.c());
        this.b.D().B(r3.b());
        this.b.D().E(r3.a());
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.a, com.yy.hiyo.channel.plugins.pickme.base.a
    public void Gd(int r2, @org.jetbrains.annotations.Nullable Bundle r3) {
        super.Gd(r2, r3);
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.e) goto L6;
        k();
        return;
    L6:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.b) goto L9;
        j();
        return;
    L9:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.c) goto L12;
        l();
        return;
    L12:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.g) goto L15;
        n(r3);
        return;
    L15:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.h) goto L18;
        p(r3);
        return;
    L18:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.i) goto L21;
        m(r3);
        return;
    L21:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.d) goto L24;
        o();
        return;
    L24:
        if (r2 != com.yy.hiyo.channel.plugins.pickme.common.a.j) goto L34;
        this.b.D().c();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public com.yy.hiyo.channel.plugins.pickme.model.base.b a() {
        return this.b.C();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public void b() {
        m.l("FTPickMe#PickMePlayController", "closePickMe", new Object[0]);
        this.b.F().close();
        this.b.a();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public com.yy.hiyo.channel.plugins.pickme.base.a c() {
        return this;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public void d(@Nullable com.yy.hiyo.channel.plugins.pickme.business.base.c r3) {
        this.b.C().l(new C1618b(this, r3));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public void e(@Nullable com.yy.hiyo.channel.plugins.pickme.business.base.c r5) {
        m.l("FTPickMe#PickMePlayController", "preparePickMe", new Object[0]);
        com.yy.hiyo.channel.plugins.pickme.base.d r1 = this.a;
        if (r1 != null) goto L7;
        m.d("FTPickMe#PickMePlayController", "preparePickMe, context is null", new Object[0]);
        return;
    L7:
        if (r1.b() != null) goto L10;
        m.d("FTPickMe#PickMePlayController", "preparePickMe, roomData is null", new Object[0]);
        return;
    L10:
        this.b.C().l(new a(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.b
    public com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a f() {
        if (this.c != null) goto L6;
        this.c = new c(this);
    L6:
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.a
    protected com.yy.hiyo.channel.plugins.pickme.business.base.d g() {
        return new com.yy.hiyo.channel.plugins.pickme.business.c(this.a);
    }
}
