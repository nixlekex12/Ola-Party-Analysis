package com.yy.hiyo.channel.component.invite.online;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameChannelInfoPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class i implements com.yy.hiyo.channel.component.invite.base.a, com.yy.hiyo.channel.component.invite.online.handler.d.a {
    private Context a;
    private com.yy.hiyo.mvp.base.h b;
    private View c;
    private RecyclerView d;
    private me.drakeet.multitype.f f;
    private List<Object> g;
    private CommonStatusLayout h;
    private SmartRefreshLayout i;
    private com.yy.hiyo.channel.component.invite.online.viewholder.k.a j;
    private com.yy.hiyo.channel.component.invite.online.viewholder.l.a k;
    private com.yy.hiyo.channel.component.invite.online.handler.d l;
    private com.yy.hiyo.channel.component.invite.online.data.f m;
    private com.yy.hiyo.channel.component.invite.online.c n;
    private long o;
    private long p;
    private com.yy.hiyo.channel.component.invite.base.b q;
    public boolean r;
    private c s;

    class a extends com.yy.hiyo.channel.component.seat.holder.n<com.yy.hiyo.channel.component.invite.base.b, com.yy.hiyo.channel.component.invite.online.b> {
        final /* synthetic */ i b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.i$a$a, reason: collision with other inner class name */
        class C1313a implements com.yy.hiyo.channel.component.invite.online.b.f {
            final /* synthetic */ a a;

            C1313a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.invite.online.b.f
            public void a(com.yy.hiyo.channel.component.invite.base.b r2) {
                if (i.g(this.a.b) == null) goto L6;
                i.g(this.a.b).a(r2);
                return;
            }

            @Override // com.yy.hiyo.channel.component.invite.online.b.f
            public void b(com.yy.hiyo.channel.component.invite.base.b r2, TextView r3) {
                if (i.h(this.a.b) == null) goto L6;
                i.h(this.a.b).g(r2, r3);
                return;
            }
        }

        a(i r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.n
        public /* bridge */ /* synthetic */ View q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return u(r1, r2);
        }

        public com.yy.hiyo.channel.component.invite.online.b u(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            com.yy.hiyo.channel.component.invite.online.b r3 = new com.yy.hiyo.channel.component.invite.online.b(r2.getContext());
            r3.setOnlineListCallback(i.g(this.b));
            r3.setItemListener(new C1313a(this));
            return r3;
        }
    }

    class b implements com.yy.hiyo.channel.component.invite.online.viewholder.j.b {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.viewholder.j.b
        public void a(@NonNull com.yy.hiyo.channel.component.invite.base.b r2) {
            if (i.g(this.a) == null) goto L6;
            i.g(this.a).a(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.viewholder.j.b
        public void b(@NonNull com.yy.hiyo.channel.component.invite.base.b r9) {
            BottomPresenter r1 = (BottomPresenter) i.i(this.a).getPresenter(BottomPresenter.class);
            if (r1.isDestroyed() == false) goto L5;
            return;
        L5:
            if (r9.c == null) goto L9;
            i.j(this.a);
            String r2 = "@" + r9.c.nick;
            UserInfoKS r10 = r9.c;
            r1.H9(r2, true, r10.nick, r10.uid, null);
            return;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.viewholder.j.b
        public void c(@NonNull com.yy.hiyo.channel.component.invite.base.b r2) {
            if (i.h(this.a) == null) goto L6;
            i.h(this.a).c(r2);
            return;
        }
    }

    interface c {
        void a();
    }

    public i(com.yy.hiyo.mvp.base.h r3) {
        this.g = new ArrayList();
        this.j = new com.yy.hiyo.channel.component.invite.online.viewholder.k.a();
        this.k = new com.yy.hiyo.channel.component.invite.online.viewholder.l.a();
        this.o = 0;
        this.p = 0;
        this.q = null;
        this.r = false;
        this.a = r3.getContext();
        this.b = r3;
        l();
        p();
    }

    public static /* synthetic */ void b(i r0, com.scwang.smartrefresh.layout.api.i r1) {
        r0.r(r1);
    }

    public static /* synthetic */ int c(int r0, com.yy.hiyo.channel.component.invite.base.b r1) {
        return u(r0, r1);
    }

    public static /* synthetic */ int d(int r0, com.yy.hiyo.channel.component.invite.online.viewholder.b.a r1) {
        return v(r0, r1);
    }

    public static /* synthetic */ void e(i r0, com.yy.hiyo.channel.component.invite.online.data.g r1) {
        r0.t(r1);
    }

    public static /* synthetic */ void f(i r0, com.yy.hiyo.channel.component.invite.online.data.h r1) {
        r0.s(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.online.c g(i r0) {
        return r0.n;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.online.handler.d h(i r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.mvp.base.h i(i r0) {
        return r0.b;
    }

    static /* synthetic */ void j(i r0) {
        r0.k();
    }

    private void k() {
        InvitePresenter r0 = (InvitePresenter) this.b.getPresenter(InvitePresenter.class);
        if (r0.isDestroyed() == true) goto L6;
        r0.j();
        return;
    }

    private void l() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.room_online_list_page_channel, null);
        this.c = r0;
        this.h = (CommonStatusLayout) r0.findViewById(R.id.status_layout);
        this.d = (RecyclerView) this.c.findViewById(R.id.recycler);
        SmartRefreshLayout r1 = (SmartRefreshLayout) this.c.findViewById(R.id.layout_refresh);
        this.i = r1;
        r1.K(false);
        this.i.L(false);
        this.f = new me.drakeet.multitype.f(this.g);
        x();
        this.d.setAdapter(this.f);
    }

    private void m(com.yy.hiyo.channel.component.invite.online.data.g r8, List<com.yy.hiyo.channel.component.invite.base.b> r9, List<Object> r10) {
        int r0 = this.g.indexOf(this.j);
        if (r0 >= 0) goto L5;
        this.g.add(this.j);
        this.g.addAll(0, r10);
        this.f.notifyDataSetChanged();
    L6:
        ArrayList r11 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r12 = r9.iterator();
    L8:
        if (r12.hasNext() == false) goto L19;
        com.yy.hiyo.channel.component.invite.base.b r1 = r12.next();
        r11.add(Long.valueOf(r1.a));
        if (this.q != null) goto L8;
        if (r1.a == com.yy.appbase.account.b.n()) goto L8;
        if (r1.d == false) goto L8;
        this.q = r1;
        int r2 = this.g.indexOf(r1);
        if (r2 < 0) goto L8;
        this.g.add(r2, this.k);
        goto L8
    L19:
        if (r11.isEmpty() == true) goto L25;
        com.yy.hiyo.channel.component.invite.online.c r13 = this.n;
        if (r13 == null) goto L25;
        if (ChannelDefine.b(r13.b().R2().yf().mode) == true) goto L25;
        ((GameChannelInfoPresenter) this.n.getMvpContext().getPresenter(GameChannelInfoPresenter.class)).mf(r11, null);
    L25:
        this.p = r8.b().a;
        long r14 = this.o + ((long) r8.a().size());
        this.o = r14;
        if (r14 >= r8.b().d) goto L28;
        this.i.K(true);
        return;
    L28:
        this.i.K(false);
        return;
    L5:
        this.g.addAll(r0, r10);
        this.f.notifyItemRangeInserted(r0, r10.size());
        goto L6
    }

    private void n(List<com.yy.hiyo.channel.component.invite.base.b> r5, int r6, List<Object> r7) {
        int r1 = 0;
        com.yy.base.logger.m.l("OnlineListComponent", "inSeatCount" + r6 + " onlineList.size():" + r5.size(), new Object[0]);
        if (r6 <= 0) goto L6;
        r7.add(0, new com.yy.hiyo.channel.component.invite.online.viewholder.a.C1315a(x0.k(R.string.title_invite_seat_count), String.valueOf(r6)));
    L6:
        if ((r5.size() - r6) <= 0) goto L11;
        if (r6 <= 0) goto L9;
        r1 = r6 + 1;
    L9:
        r7.add(r1, new com.yy.hiyo.channel.component.invite.online.viewholder.a.C1315a(x0.k(R.string.title_invite_online_count), String.valueOf(r5.size() - r6)));
        return;
    }

    private void p() {
        this.i.R(new h(this));
    }

    private boolean q() {
        com.yy.hiyo.mvp.base.h r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.isDestroy() == true) goto L8;
        return false;
    }

    private /* synthetic */ void r(com.scwang.smartrefresh.layout.api.i r1) {
        w();
    }

    private /* synthetic */ void s(com.yy.hiyo.channel.component.invite.online.data.h r7) {
        if (q() == false) goto L5;
        return;
    L5:
        this.i.r();
        this.h.hideLoading();
        if (r7 == null) goto L25;
        if (r7.b().d == 0) goto L25;
        if (r7.b().b != 0) goto L13;
        this.g.clear();
    L13:
        List<com.yy.hiyo.channel.component.invite.base.b> r0 = this.l.h(r7.a());
        List<com.yy.hiyo.channel.component.invite.base.b> r1 = this.l.h(r7.c());
        List<Object> r2 = new ArrayList();
        if (r.t(r1) <= 0) goto L17;
        r2.add(new com.yy.hiyo.channel.component.invite.online.viewholder.b.a(x0.k(R.string.group_title_in_group), r1.size()));
        r2.addAll(r1);
    L17:
        if (r0.size() > 0) goto L19;
    L22:
        m(r7, r0, r2);
        return;
    L19:
        if (r.t(r1) <= 0) goto L21;
        r2.add(new com.yy.hiyo.channel.component.invite.online.viewholder.b.a(x0.k(R.string.group_title_online), r0.size()));
    L21:
        r2.addAll(r0);
    L25:
        if (this.o != 0) goto L30;
        this.h.showNoData();
        c r8 = this.s;
        if (r8 == null) goto L31;
        r8.a();
        return;
    L31:
        return;
    }

    private /* synthetic */ void t(com.yy.hiyo.channel.component.invite.online.data.g r8) {
        if (q() == false) goto L5;
        return;
    L5:
        this.i.r();
        this.h.hideLoading();
        if (r8 == null) goto L31;
        if (r.f(r8.a()) == true) goto L31;
        if (r8.b().b != 0) goto L13;
        this.g.clear();
    L13:
        List<com.yy.hiyo.channel.component.invite.base.b> r0 = this.l.h(r8.a());
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r1 = r0.iterator();
        boolean r2 = false;
        int r3 = 0;
    L15:
        if (r1.hasNext() == false) goto L22;
        com.yy.hiyo.channel.component.invite.base.b r4 = r1.next();
        if (r4.k != 15) goto L20;
        r2 = true;
    L20:
        if (r4.p == false) goto L15;
        r3 = r3 + 1;
        goto L15
    L22:
        ArrayList r5 = new ArrayList();
        r5.addAll(r0);
        if (r2 == false) goto L25;
        n(r0, r3, r5);
    L28:
        m(r8, r0, r5);
        return;
    L25:
        com.yy.hiyo.channel.component.invite.online.data.f r6 = this.m;
        if ((r6 instanceof com.yy.hiyo.channel.component.invite.online.data.j) == false) goto L28;
        ((com.yy.hiyo.channel.component.invite.online.data.j) r6).k(r0, r5);
    L31:
        if (this.o != 0) goto L41;
        this.h.showNoData();
        c r9 = this.s;
        if (r9 == null) goto L42;
        r9.a();
        return;
    L42:
        return;
    }

    private static /* synthetic */ int u(int r3, com.yy.hiyo.channel.component.invite.base.b r4) {
        if (r4.t <= 0) goto L6;
        return 1;
    L6:
        return 0;
    }

    private static /* synthetic */ int v(int r0, com.yy.hiyo.channel.component.invite.online.viewholder.b.a r1) {
        return r1.a;
    }

    private void w() {
        if (this.m != null) goto L5;
        return;
    L5:
        com.yy.hiyo.proto.r.d r0 = new com.yy.hiyo.proto.r.d();
        r0.a = this.p;
        r0.b = this.o;
        r0.c = 20;
        if (((InvitePresenter) this.b.getPresenter(InvitePresenter.class)).Jf() == false) goto L8;
        this.m.b(r0, new f(this));
        return;
    L8:
        this.m.c(r0, new g(this));
    }

    private void x() {
        this.f.v(com.yy.hiyo.channel.component.invite.base.b.class).c(new me.drakeet.multitype.d[]{new a(this), com.yy.hiyo.channel.component.invite.online.viewholder.j.u.a(new b(this))}).a(new d());
        this.f.w(com.yy.hiyo.channel.component.invite.online.viewholder.a.C1315a.class, new com.yy.hiyo.channel.component.invite.online.viewholder.a());
        this.f.v(com.yy.hiyo.channel.component.invite.online.viewholder.b.a.class).c(new me.drakeet.multitype.d[]{new com.yy.hiyo.channel.component.invite.online.viewholder.b(), new com.yy.hiyo.channel.component.invite.online.viewholder.c()}).a(new e());
        this.f.w(com.yy.hiyo.channel.component.invite.online.viewholder.k.a.class, new com.yy.hiyo.channel.component.invite.online.viewholder.k(-1, x0.d(R.dimen.common_load_more_height)));
        this.f.w(com.yy.hiyo.channel.component.invite.online.viewholder.l.a.class, new com.yy.hiyo.channel.component.invite.online.viewholder.l());
    }

    public void A(com.yy.hiyo.channel.component.invite.online.c r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d.a
    public void a(com.yy.hiyo.channel.component.invite.base.b r2) {
        int r3 = this.g.indexOf(r2);
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.g.size()) goto L9;
        this.f.notifyItemChanged(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public View getPage() {
        return this.c;
    }

    public void o() {
        w();
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onHide() {
        this.l.onDestroy();
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onShow() {
        o();
        this.l.a();
    }

    public void y(@NonNull com.yy.hiyo.channel.component.invite.online.data.f r1) {
        this.m = r1;
    }

    public void z(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r1) {
        r1.d(this);
        this.l = r1;
    }
}
