package com.yy.hiyo.channel.module.main.enter.upgard;

import android.content.Context;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.main.enter.upgard.ui.i;
import com.yy.hiyo.channel.module.main.enter.upgard.ui.n;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class UpgardPresenter extends BasePresenter<h> {
    private n a;
    private l b;
    private RelativeLayout.LayoutParams c;
    private f d;
    private com.yy.framework.core.ui.dialog.frame.h f;
    private Context g;
    private e0 h;
    private i i;
    private int j;
    private String k;
    private j l;
    private ChannelDetailInfo m;
    private List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> n;
    private e o;
    private com.yy.hiyo.channel.module.main.enter.upgard.d p;
    private com.yy.hiyo.channel.module.main.enter.upgard.a q;
    private y.c r;
    private com.yy.hiyo.channel.module.main.enter.upgard.ui.c.a s;

    class a implements com.yy.hiyo.channel.module.main.enter.upgard.d {
        final /* synthetic */ UpgardPresenter a;

        a(UpgardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.d
        public void a() {
            RoomTrack.INSTANCE.reportMoveClick();
            m0 r0 = new m0();
            if (UpgardPresenter.Xe(this.a) == null) goto L6;
            UpgardPresenter.Xe(this.a).x(r0);
        L6:
            if (UpgardPresenter.Ye(this.a) != null) goto L8;
            return;
        L8:
            if (UpgardPresenter.m766if(this.a) != null) goto L10;
            return;
        L10:
            if (UpgardPresenter.kf(this.a) != null) goto L12;
            return;
        L12:
            if (UpgardPresenter.lf(this.a) == null) goto L18;
            m.l("UpgardPresenter", "upgard:%s", new Object[]{UpgardPresenter.m766if(this.a).getSelectData()});
            UpgardPresenter.Ye(this.a).d(UpgardPresenter.mf(this.a), UpgardPresenter.m766if(this.a).getSelectData(), UpgardPresenter.pf(this.a));
            UpgardPresenter.lf(this.a).jc(UpgardPresenter.kf(this.a), true);
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.d
        public void c() {
            RoomTrack.INSTANCE.reportCancelSelectClick();
            m.l("UpgardPresenter", "close", new Object[0]);
            if (UpgardPresenter.kf(this.a) != null) goto L5;
            return;
        L5:
            if (UpgardPresenter.lf(this.a) == null) goto L9;
            UpgardPresenter.lf(this.a).jc(UpgardPresenter.kf(this.a), true);
            return;
        }
    }

    class b implements com.yy.hiyo.channel.module.main.enter.upgard.a {
        final /* synthetic */ UpgardPresenter a;

        class a implements com.yy.hiyo.channel.module.main.enter.upgard.c {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.module.main.enter.upgard.c
            public void a() {
                RoomTrack.INSTANCE.reportMoveFailPopRetryClick();
                if (UpgardPresenter.rf(this.a.a) == null) goto L11;
                if (UpgardPresenter.Ze(this.a.a) != 2) goto L11;
                m0 r0 = new m0();
                if (UpgardPresenter.Xe(this.a.a) == null) goto L9;
                UpgardPresenter.Xe(this.a.a).x(r0);
            L9:
                UpgardPresenter.rf(this.a.a).x().U5(UpgardPresenter.af(this.a.a));
                m.l("UpgardPresenter", "upgard retry, from_room", new Object[0]);
                return;
            L11:
                if (UpgardPresenter.bf(this.a.a) != null) goto L13;
                return;
            L13:
                if (UpgardPresenter.Ze(this.a.a) == 1) goto L15;
                return;
            L15:
                if (UpgardPresenter.cf(this.a.a) != null) goto L17;
                return;
            L17:
                if (UpgardPresenter.cf(this.a.a).size() <= 0) goto L27;
                m.l("UpgardPresenter", "upgard retry, from_setting", new Object[0]);
                if (UpgardPresenter.m766if(this.a.a) != null) goto L21;
                UpgardPresenter.jf(this.a.a, new n(UpgardPresenter.df(this.a.a)));
            L21:
                UpgardPresenter.ef(this.a.a);
                UpgardPresenter.m766if(this.a.a).setListener(UpgardPresenter.ff(this.a.a));
                UpgardPresenter.m766if(this.a.a).D3(UpgardPresenter.bf(this.a.a));
                UpgardPresenter.m766if(this.a.a).C3(UpgardPresenter.cf(this.a.a));
                return;
            }
        }

        b(UpgardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.a
        public void b(long r2, @Nullable String r4) {
            RoomTrack.INSTANCE.reportMoveFailShow();
            m.l("UpgardPresenter", "upgard fail, code:%s, reason：%s", new Object[]{Long.valueOf(r2), r4});
            UpgardPresenter.qf(this.a);
            com.yy.hiyo.channel.module.main.enter.upgard.ui.f r3 = new com.yy.hiyo.channel.module.main.enter.upgard.ui.f();
            if (UpgardPresenter.Xe(this.a) == null) goto L5;
            UpgardPresenter.Xe(this.a).x(r3);
        L5:
            r3.e(new a(this));
        }
    }

    class c implements y.c {
        final /* synthetic */ UpgardPresenter a;

        class a implements com.yy.hiyo.channel.module.main.enter.upgard.b {
            final /* synthetic */ String a;
            final /* synthetic */ ChannelDetailInfo b;
            final /* synthetic */ c c;

            a(c r1, String r2, ChannelDetailInfo r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.hiyo.channel.module.main.enter.upgard.b
            public void a(boolean r4, @NotNull List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r5) {
                UpgardPresenter.qf(this.c.a);
                if (UpgardPresenter.Ze(this.c.a) != 2) goto L5;
                d1.u(com.yy.appbase.i.h(this.a), true);
            L5:
                if (r5 != null) goto L7;
            L14:
                if (r4 == false) goto L19;
                d1.u(com.yy.appbase.i.i(this.b.baseInfo.gid), true);
                return;
            L19:
                return;
            L7:
                if (r5.size() <= 0) goto L14;
                if (UpgardPresenter.Ze(this.c.a) != 2) goto L11;
                d1.u("key_first_enter_channel" + com.yy.appbase.account.b.n(), false);
            L11:
                UpgardPresenter.ef(this.c.a);
                if (UpgardPresenter.m766if(this.c.a) == null) goto L17;
                UpgardPresenter.m766if(this.c.a).D3(this.b);
                UpgardPresenter.m766if(this.c.a).C3(r5);
                return;
            }

            @Override // com.yy.hiyo.channel.module.main.enter.upgard.b
            public void b(long r2, @Nullable String r4) {
                UpgardPresenter.qf(this.c.a);
                m.l("UpgardPresenter", "getUpgardChannel fail, code:%s, reason:%s", new Object[]{Long.valueOf(r2), r4});
                ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
            }
        }

        c(UpgardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r1, int r2, String r3, Exception r4) {
            m.l("UpgardPresenter", "GetDetailInfo error, code:%s, reason:%s", new Object[]{Integer.valueOf(r2), r3});
            UpgardPresenter.qf(this.a);
            ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r6, ChannelDetailInfo r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            if (r7.baseInfo.ownerUid == com.yy.appbase.account.b.n()) goto L6;
            return;
        L6:
            if (r7.baseInfo.version != 1) goto L11;
            m.l("UpgardPresenter", "GetDetailInfo success:%s", new Object[]{r7});
            UpgardPresenter.nf(this.a, r7.baseInfo.gid);
            UpgardPresenter.m766if(this.a).setListener(UpgardPresenter.ff(this.a));
            UpgardPresenter.Ye(this.a).c(r7.baseInfo.gid, new a(this, r6, r7));
            return;
        }
    }

    class d implements com.yy.hiyo.channel.module.main.enter.upgard.ui.c.a {
        final /* synthetic */ UpgardPresenter a;

        class a implements com.yy.hiyo.channel.base.service.d1.i {
            final /* synthetic */ d a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.upgard.UpgardPresenter$d$a$a, reason: collision with other inner class name */
            class C1416a implements t {
                final /* synthetic */ a a;

                C1416a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.appbase.service.callback.t
                public void a(String r3, long r4) {
                    m.l("UpgardPresenter", "fetch userInfo error:%s, %d", new Object[]{r3, Long.valueOf(r4)});
                    ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
                }

                @Override // com.yy.appbase.service.callback.t
                public void b(List<UserInfoKS> r4) {
                    m.l("UpgardPresenter", "fetch userInfo success", new Object[0]);
                    if (UpgardPresenter.gf(this.a.a.a) == null) goto L6;
                    UpgardPresenter.gf(this.a.a.a).c(r4);
                    return;
                }
            }

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.i
            public void a(j r1, int r2, String r3, Exception r4) {
                m.l("UpgardPresenter", "onNumberClick error, code:%s, reason:%s", new Object[]{Integer.valueOf(r2), r3});
                if (UpgardPresenter.gf(this.a.a) == null) goto L5;
                UpgardPresenter.gf(this.a.a).c(null);
            L5:
                ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.i
            public void b(j r5, long r6, List<ChannelUser> r8) {
                if (r6 != 0) goto L8;
                m.l("UpgardPresenter", "onNumberClick total 0", new Object[0]);
                if (UpgardPresenter.gf(this.a.a) == null) goto L8;
                UpgardPresenter.gf(this.a.a).c(null);
                return;
            L8:
                m.l("UpgardPresenter", "onNumberClick success:%s", new Object[]{r8});
                ArrayList r7 = new ArrayList();
                Iterator<ChannelUser> r9 = r8.iterator();
            L10:
                if (r9.hasNext() == false) goto L14;
                ChannelUser r10 = r9.next();
                if (r10.uid == com.yy.appbase.account.b.n()) goto L10;
                r7.add(Long.valueOf(r10.uid));
                goto L10
            L14:
                ((g0) ServiceManagerProxy.getService(g0.class)).O6(r7, new C1416a(this));
            }
        }

        d(UpgardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.ui.c.a
        public void a(@NotNull String r4) {
            if (UpgardPresenter.gf(this.a) != null) goto L6;
            UpgardPresenter.hf(this.a, new i());
        L6:
            if (UpgardPresenter.Xe(this.a) == null) goto L8;
            UpgardPresenter.Xe(this.a).x(UpgardPresenter.gf(this.a));
        L8:
            UpgardPresenter.gf(this.a).d();
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r4).t3().Ha(Integer.MAX_VALUE, 0, new a(this));
        }
    }

    public interface e {
    }

    public UpgardPresenter() {
        this.p = new a(this);
        this.q = new b(this);
        this.r = new c(this);
        this.s = new d(this);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h Xe(UpgardPresenter r0) {
        return r0.f;
    }

    static /* synthetic */ f Ye(UpgardPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ int Ze(UpgardPresenter r0) {
        return r0.j;
    }

    static /* synthetic */ y.c af(UpgardPresenter r0) {
        return r0.r;
    }

    static /* synthetic */ ChannelDetailInfo bf(UpgardPresenter r0) {
        return r0.m;
    }

    static /* synthetic */ List cf(UpgardPresenter r0) {
        return r0.n;
    }

    static /* synthetic */ Context df(UpgardPresenter r0) {
        return r0.g;
    }

    static /* synthetic */ void ef(UpgardPresenter r0) {
        r0.xf();
    }

    static /* synthetic */ com.yy.hiyo.channel.module.main.enter.upgard.ui.c.a ff(UpgardPresenter r0) {
        return r0.s;
    }

    static /* synthetic */ i gf(UpgardPresenter r0) {
        return r0.i;
    }

    static /* synthetic */ i hf(UpgardPresenter r0, i r1) {
        r0.i = r1;
        return r1;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    static /* synthetic */ n m766if(UpgardPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ n jf(UpgardPresenter r0, n r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ l kf(UpgardPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ e0 lf(UpgardPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ String mf(UpgardPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ String nf(UpgardPresenter r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.module.main.enter.upgard.a pf(UpgardPresenter r0) {
        return r0.q;
    }

    static /* synthetic */ void qf(UpgardPresenter r0) {
        r0.tf();
    }

    static /* synthetic */ j rf(UpgardPresenter r0) {
        return r0.l;
    }

    private void sf() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        this.c = r0;
        r0.addRule(12);
        l r1 = new l(this.g);
        this.b = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        l r2 = this.b;
        r2.setHideAnim(r2.createBottomHideAnimation());
    }

    private void tf() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private void xf() {
        sf();
        this.b.setContent(this.a, this.c);
        this.h.xc(this.b, true);
        RoomTrack.INSTANCE.reportMovePopShow();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void uf(e r1) {
        this.o = r1;
    }

    public void vf(Context r1, com.yy.hiyo.channel.base.service.e0 r2, e0 r3, int r4) {
        this.g = r1;
        this.h = r3;
        this.j = r4;
        this.d = new f();
        this.l = r2.q();
        if (this.a != null) goto L5;
        this.a = new n(r1);
    L5:
        this.a.B3();
        this.a.setCallback(this.p);
        if (this.f != null) goto L8;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(r1);
    L8:
        m.l("UpgardPresenter", "show from_room topId %s", new Object[]{this.l.e()});
        this.l.x().zb(this.r);
    }

    public void wf(Context r2, List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r3, e0 r4, ChannelDetailInfo r5) {
        this.g = r2;
        this.h = r4;
        this.j = 1;
        if (this.a != null) goto L5;
        this.a = new n(r2);
    L5:
        this.a.B3();
        this.a.setCallback(this.p);
        if (this.f != null) goto L8;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(r2);
    L8:
        this.d = new f();
        this.m = r5;
        this.k = r5.baseInfo.gid;
        this.n = r3;
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.size() <= 0) goto L17;
        m.l("UpgardPresenter", "show from_setting", new Object[0]);
        xf();
        this.a.setListener(this.s);
        n r6 = this.a;
        if (r6 == null) goto L18;
        r6.D3(r5);
        this.a.C3(r3);
        return;
    L18:
        return;
    }
}
