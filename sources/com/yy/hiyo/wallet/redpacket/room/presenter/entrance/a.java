package com.yy.hiyo.wallet.redpacket.room.presenter.entrance;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;
import net.ihago.money.api.redpacket.Code;
import net.ihago.money.api.redpacket.GetEntranceConfigReq;
import net.ihago.money.api.redpacket.GetEntranceConfigRes;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {
    private d a;
    private com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b b;
    private int c;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a$a, reason: collision with other inner class name */
    class C2547a extends com.yy.hiyo.proto.callback.d<GetEntranceConfigRes> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c f;
        final /* synthetic */ a g;

        C2547a(a r1, com.yy.appbase.callback.b r2, com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            m.l("FTRedPacketEntrancePresenter", "retryWhenError canRetry: %b, reason: %s", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r6), r5});
            com.yy.appbase.callback.b r7 = this.d;
            if (r7 == null) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L5:
            a.e(this.g, this.f);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("FTRedPacketEntrancePresenter", "retryWhenTimeout canRetry: %b", new Object[]{Boolean.valueOf(r5)});
            com.yy.appbase.callback.b r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "request time out without response", new Object[0]);
        L5:
            a.e(this.g, this.f);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetEntranceConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetEntranceConfigRes r5, long r6, String r8) {
            super.l(r5, r6, r8);
            m.l("FTRedPacketEntrancePresenter", "onResponse code: %d, msg: %s", new Object[]{Long.valueOf(r6), r8});
            if (r6 != Code.CodeOk.getValue()) goto L7;
            a.d(this.g, new com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b(r5.has.booleanValue(), r5.getModeValue(), r5.pos.intValue(), r5.icon_url));
            com.yy.appbase.callback.b r7 = this.d;
            if (r7 == null) goto L11;
            r7.O1(a.a(this.g), new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b r9 = this.d;
            if (r9 == null) goto L13;
            r9.W8((int) r6, r8, new Object[0]);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c a;
        final /* synthetic */ a b;

        b(a r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f(this.b, this.a, null);
        }
    }

    public a() {
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b a(a r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b d(a r0, com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void e(a r0, com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r1) {
        r0.g(r1);
    }

    static /* synthetic */ void f(a r0, com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r1, com.yy.appbase.callback.b r2) {
        r0.j(r1, r2);
    }

    private void g(@NonNull com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r4) {
        if (this.b != null) goto L8;
        int r0 = this.c;
        if (r0 >= 5) goto L9;
        this.c = r0 + 1;
        u.r(new b(this, r4), this.c * 1000);
        return;
    L9:
        return;
    }

    private void j(@NonNull com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r5, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b> r6) {
        if (this.a != null) goto L5;
        return;
    L5:
        GetEntranceConfigReq r0 = new GetEntranceConfigReq.Builder().room_tag(r5.b()).gameid(r5.a()).build();
        r.o().N(this.a.c(), r0, new C2547a(this, r6, r5));
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void b(Object r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.c(this, r1);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b h(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r2) {
        if (this.b != null) goto L6;
        j(r2, null);
    L6:
        return this.b;
    }

    public void i(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r4, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b> r5) {
        m.l("FTRedPacketEntrancePresenter", "reqRedPacketEntrance param: %s", new Object[]{r4});
        if (r4 != null) goto L5;
        return;
    L5:
        j(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.a(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onPause() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.b(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void t(ViewGroup r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.d(this, r1);
    }
}
