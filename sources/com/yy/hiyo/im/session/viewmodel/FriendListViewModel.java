package com.yy.hiyo.im.session.viewmodel;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.o;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.model.i0;
import com.yy.hiyo.im.session.model.j0;
import com.yy.hiyo.im.v;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class FriendListViewModel extends BizViewModel {
    private static final long r = 0;
    private t<List<com.yy.hiyo.im.session.ui.adapter.d>> f;
    private androidx.databinding.k<com.yy.hiyo.relation.base.friend.data.a> g;
    private androidx.databinding.k<Long> h;
    private boolean i;
    private boolean j;
    private final List<com.yy.hiyo.im.session.base.data.f> k;
    private final List<WeakReference<e>> l;
    private boolean m;
    private FriendInfoList n;

    @Nullable
    private LiveData<Map<Long, UserOnlineDBBean>> o;
    private final Map<Long, UserOnlineDBBean> p;
    private final u<Map<Long, UserOnlineDBBean>> q;

    class a extends com.yy.hiyo.im.session.interfaces.a<androidx.databinding.k<Long>> {
        final /* synthetic */ FriendListViewModel a;

        a(FriendListViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.interfaces.a
        public void i(androidx.databinding.k<Long> r1) {
            FriendListViewModel.hf(this.a);
        }
    }

    class b implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ FriendListViewModel a;

        b(FriendListViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r5) {
            if (r.f(r5) == true) goto L16;
            Iterator<MyJoinChannelItem> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L16;
            MyJoinChannelItem r0 = r6.next();
            ChannelUser r2 = r0.myRoleData;
            if (r2 == null) goto L6;
            if (r2.roleType != 15) goto L6;
            ChannelPluginData r1 = r0.mPluginData;
            if (r1 == null) goto L15;
            if ("base".equals(r1.getPluginId()) == false) goto L6;
        L15:
            boolean r7 = true;
        L17:
            FriendListViewModel.m783if(this.a, !r7);
            FriendListViewModel.jf(this.a);
            return;
        L16:
            r7 = false;
            goto L17
        }
    }

    class c implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.hiyo.relation.base.potential.a b;
        final /* synthetic */ FriendListViewModel c;

        c(FriendListViewModel r1, List r2, com.yy.hiyo.relation.base.potential.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(Integer r3) {
            if (r3.intValue() <= 0) goto L13;
            ArrayList r4 = new ArrayList();
            int r0 = 0;
        L6:
            if (r0 >= this.a.size()) goto L9;
            r4.add((Long) this.a.get(r0));
            r0 = r0 + 1;
            goto L6
        L9:
            if (r4.isEmpty() == true) goto L14;
            this.b.FM(r4);
            return;
        L14:
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class d implements com.yy.appbase.data.j.l<ImMessageDBBean> {
        final /* synthetic */ FriendInfoList a;
        final /* synthetic */ FriendListViewModel b;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ d b;

            a(d r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.b;
                FriendListViewModel.kf(r0.b, r0.a, this.a);
            }
        }

        d(FriendListViewModel r1, FriendInfoList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<ImMessageDBBean> r2) {
            com.yy.base.taskexecutor.u.q(new a(this, r2));
        }
    }

    public interface e {
        void a(List<Long> r1);
    }

    static {
        r = s1.e.a(6);
    }

    public FriendListViewModel(@NonNull Application r2) {
        super(r2);
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new ObservableArrayList();
        this.h = new ObservableArrayList();
        this.i = false;
        this.j = false;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = false;
        this.o = null;
        this.p = new HashMap();
        this.q = new h(this);
        z.i().p(q.t, this);
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.hiyo.im.session.constant.b.o, this);
        z.i().p(com.yy.hiyo.im.session.constant.b.p, this);
        z.i().p(com.yy.framework.core.e.q, this);
        this.f.q(new ArrayList());
        this.h.addOnListChangedCallback(new a(this));
    }

    private synchronized void Af() {
        monitor-enter(this);
        com.yy.base.logger.m.l("FriendListViewModel", "notifyCallback friend return lifeCallback", new Object[0]);     // Catch: Throwable -> L41
        List<com.yy.hiyo.im.session.base.data.f> r0 = this.k;     // Catch: Throwable -> L41
        monitor-enter(r0);     // Catch: Throwable -> L41
        List<com.yy.hiyo.im.session.base.data.f> r1 = this.k;     // Catch: Throwable -> L38
        if (r1 != null) goto L8;
    L35:
        monitor-exit(r0);     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L8:
        if (r1.isEmpty() == true) goto L35;
        Iterator<com.yy.hiyo.im.session.base.data.f> r2 = this.k.iterator();     // Catch: Throwable -> L38
    L11:
        if (r2.hasNext() == false) goto L35;
        com.yy.hiyo.im.session.base.data.f r3 = r2.next();     // Catch: Throwable -> L38
        if (r3 == null) goto L34;
        WeakReference<com.yy.hiyo.im.session.base.interfaces.c> r4 = r3.a;     // Catch: Throwable -> L38
        if (r4 == null) goto L34;
        if (r4.get() == null) goto L34;
        List<Long> r5 = r3.b;     // Catch: Throwable -> L38
        if (r5 == null) goto L34;
        if (r5.isEmpty() == true) goto L34;
        com.yy.hiyo.im.session.base.interfaces.c r6 = r3.a.get();     // Catch: Throwable -> L38
        List<Long> r7 = r3.b;     // Catch: Throwable -> L38
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L38
        Iterator<Long> r9 = r7.iterator();     // Catch: Throwable -> L38
    L24:
        if (r9.hasNext() == false) goto L31;
        Long r10 = r9.next();     // Catch: Throwable -> L38
        if (this.h.contains(r10) == false) goto L28;
        int r11 = 1;
    L29:
        r8.add(Integer.valueOf(r11));     // Catch: Throwable -> L38
        goto L24
    L28:
        r11 = 0;
        goto L29
    L31:
        if (this.i == false) goto L33;
        r6.a(r7, r8);     // Catch: Throwable -> L38
        goto L34
    L33:
        r6.b(r7, 0);     // Catch: Throwable -> L38
    L34:
        r2.remove();     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;
    }

    private void Bf() {
        List<WeakReference<e>> r0 = this.l;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.l.isEmpty() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L8:
        Iterator<WeakReference<e>> r1 = this.l.iterator();     // Catch: Throwable -> L20
    L10:
        if (r1.hasNext() == false) goto L18;
        WeakReference<e> r2 = r1.next();     // Catch: Throwable -> L20
        if (r2 == null) goto L17;
        if (r2.get() == null) goto L17;
        r2.get().a(this.h);     // Catch: Throwable -> L20
    L17:
        r1.remove();     // Catch: Throwable -> L20
        goto L10
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
    }

    private void Cf(boolean r2) {
        FriendInfoList r3 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(r2);
        this.n = r3;
        com.yy.base.event.kvo.a.e(r3, this);
        com.yy.base.event.kvo.a.c(this.n, this);
    }

    private synchronized void Df(FriendInfoList r3, List<Long> r4, List<Long> r5) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(r3.getFriendList().size() + 1);     // Catch: Throwable -> L6
        r0.addAll(r3.getFriendList());     // Catch: Throwable -> L6
        this.g.clear();     // Catch: Throwable -> L6
        this.g.addAll(r0);     // Catch: Throwable -> L6
        List<com.yy.hiyo.im.session.ui.adapter.d> r6 = uf(r0, r4, r5);     // Catch: Throwable -> L6
        this.f.n(r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void Ef(FriendInfoList r1) {
        monitor-enter(this);
        tf(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void Ff(e r6) {
        if (r6 != null) goto L5;
        com.yy.base.logger.m.d("FriendListViewModel", "unregisterFriendListObs obs null", new Object[0]);
        return;
    L5:
        List<WeakReference<e>> r0 = this.l;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L24
        Iterator<WeakReference<e>> r2 = this.l.iterator();     // Catch: Throwable -> L24
    L9:
        if (r2.hasNext() == false) goto L20;
        WeakReference<e> r3 = r2.next();     // Catch: Throwable -> L24
        if (r3 == null) goto L18;
        if (r3.get() == null) goto L18;
        if (r3.get() != r6) goto L9;
        r1.add(r3);     // Catch: Throwable -> L24
    L18:
        r1.add(r3);     // Catch: Throwable -> L24
    L20:
        if (r1.isEmpty() == true) goto L22;
        this.l.removeAll(r1);     // Catch: Throwable -> L24
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void gf(FriendListViewModel r0, Map r1) {
        r0.rf(r1);
    }

    static /* synthetic */ void hf(FriendListViewModel r0) {
        r0.Bf();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    static /* synthetic */ boolean m783if(FriendListViewModel r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ void jf(FriendListViewModel r0) {
        r0.nf();
    }

    static /* synthetic */ void kf(FriendListViewModel r0, FriendInfoList r1, List r2) {
        r0.pf(r1, r2);
    }

    private void lf() {
        com.yy.base.logger.m.l("FriendListViewModel", "checkCreateRoomPermiss permiss", new Object[0]);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).s7(new b(this), true);
    }

    private void nf() {
        List<com.yy.hiyo.im.session.ui.adapter.d> r0 = this.f.f();
    }

    private void pf(FriendInfoList r17, List<ImMessageDBBean> r18) {
        long r1 = System.currentTimeMillis();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        r.f(r18);
        ArrayList r5 = new ArrayList(r17.getUidList());
        r5.add(10L);
        long r6 = com.yy.appbase.account.b.n();
        Iterator r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L21;
        Long r8 = (Long) r7.next();
        String r9 = v.e(r6, r8.longValue());
        Iterator<ImMessageDBBean> r10 = r18.iterator();
        boolean r11 = false;
        boolean r12 = false;
    L7:
        if (r10.hasNext() == false) goto L4;
        ImMessageDBBean r13 = r10.next();
        if (p1.k(r9, r13.getSessionId()) == false) goto L7;
        if (yf(r1, r13.getClientSendTime()) == true) goto L20;
        if (r13.isSendByMe() == false) goto L16;
        r11 = true;
    L17:
        if (r11 == false) goto L7;
        if (r12 == false) goto L7;
        r3.add(r8);
        goto L4
    L16:
        r12 = true;
        goto L17
    L20:
        r4.add(r8);
        goto L4
    L21:
        Df(r17, r3, r4);
    }

    private synchronized void qf() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(1);     // Catch: Throwable -> L6
        this.g.clear();     // Catch: Throwable -> L6
        this.g.addAll(r0);     // Catch: Throwable -> L6
        this.f.n(uf(r0, null, null));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @MainThread
    private synchronized void rf(Map<Long, UserOnlineDBBean> r8) {
        monitor-enter(this);
        this.p.putAll(r8);     // Catch: Throwable -> L32
        ArrayList r9 = new ArrayList(10);     // Catch: Throwable -> L32
        Iterator<Map.Entry<Long, UserOnlineDBBean>> r0 = this.p.entrySet().iterator();     // Catch: Throwable -> L32
    L5:
        if (r0.hasNext() == false) goto L12;
        Map.Entry<Long, UserOnlineDBBean> r1 = r0.next();     // Catch: Throwable -> L32
        if (Math.abs(r1.getValue().getUpdateTimestamp() - System.currentTimeMillis()) <= 600000) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L5;
        r9.add(r1.getKey());     // Catch: Throwable -> L32
        goto L5
    L9:
        r2 = false;
        goto L10
    L12:
        Iterator r10 = r9.iterator();     // Catch: Throwable -> L32
    L14:
        if (r10.hasNext() == false) goto L16;
        Long r3 = (Long) r10.next();     // Catch: Throwable -> L32
        this.p.remove(r3);     // Catch: Throwable -> L32
        goto L14
    L16:
        List<com.yy.hiyo.im.session.ui.adapter.d> r11 = this.f.f();     // Catch: Throwable -> L32
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L32
        if (r11 != null) goto L19;
    L30:
        monitor-exit(this);
        return;
    L19:
        if (r11.isEmpty() == true) goto L30;
        Iterator<com.yy.hiyo.im.session.ui.adapter.d> r5 = r11.iterator();     // Catch: Throwable -> L32
    L22:
        if (r5.hasNext() == false) goto L27;
        com.yy.hiyo.im.session.ui.adapter.d r6 = r5.next();     // Catch: Throwable -> L32
        if ((r6 instanceof j0) == false) goto L22;
        j0 r7 = (j0) r6;     // Catch: Throwable -> L32
        long r12 = r7.getUid();     // Catch: Throwable -> L32
        r7.u(this.p.get(Long.valueOf(r12)));     // Catch: Throwable -> L32
        r4.add(Long.valueOf(r12));     // Catch: Throwable -> L32
        goto L22
    L27:
        if (r4.isEmpty() == true) goto L29;
        xf(r4);     // Catch: Throwable -> L32
    L29:
        this.f.n(r11);     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    private void tf(FriendInfoList r3) {
        com.yy.appbase.data.j r0 = ((o) ServiceManagerProxy.getService(o.class)).Pk(ImMessageDBBean.class);
        if (r0 == null) goto L6;
        r0.F(new d(this, r3));
        return;
    }

    private List<com.yy.hiyo.im.session.ui.adapter.d> uf(List<com.yy.hiyo.relation.base.friend.data.a> r9, List<Long> r10, List<Long> r11) {
        if (r10 != null) goto L4;
        r10 = new ArrayList(2);
    L4:
        ArrayList r0 = new ArrayList(r10.size());
        int r2 = 0;
        if (r11 != null) goto L7;
        int r12 = 0;
    L8:
        ArrayList r1 = new ArrayList(r12);
        r0.add(new j0(10, x0.k(R.string.public_chat_name)));
        r0.add(new j0(13, x0.k(R.string.title_hago_recharge)));
        if (r.f(r9) == true) goto L11;
        r0.add(new com.yy.hiyo.im.session.model.n());
        i0 r13 = new i0();
        r13.i(x0.l(R.string.title_have_friends, new Object[]{Integer.valueOf(r9.size())}));
        r0.add(r13);
    L11:
        com.yy.hiyo.cp.base.a r14 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.cp.base.a.class);
    L13:
        if (r2 >= r9.size()) goto L22;
        com.yy.hiyo.relation.base.friend.data.a r3 = r9.get(r2);
        j0 r4 = new j0(r3);
        long r5 = r4.getUid();
        r4.s(r14.gg(r5));
        if (r3.b() == false) goto L17;
    L20:
        r0.add(r4);
    L21:
        r2 = r2 + 1;
        goto L13
    L17:
        if (r10.contains(Long.valueOf(r5)) == true) goto L20;
        r1.add(r4);
        goto L21
    L22:
        r0.addAll(r1);
        return r0;
    L7:
        r12 = r11.size();
        goto L8
    }

    private void xf(List<Long> r3) {
        com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        if (r0 == null) goto L6;
        r0.Qj(new c(this, r3, r0));
        return;
    }

    private boolean yf(long r2, long r4) {
        if ((r2 - r4) <= r) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel
    protected void cf() {
        super.cf();
        com.yy.base.logger.m.l("FriendListViewModel", "resetWhenLogout", new Object[0]);
        this.f.q(new ArrayList());
        this.g.clear();
        this.h.clear();
        this.i = false;
        this.j = false;
    }

    public void mf(com.yy.hiyo.im.session.base.data.f r6) {
        WeakReference<com.yy.hiyo.im.session.base.interfaces.c> r0 = r6.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L37;
        List<Long> r1 = r6.b;
        com.yy.hiyo.im.session.base.interfaces.c r7 = r6.a.get();
        if (r1 != null) goto L10;
    L28:
        if (r7 == null) goto L36;
        r7.b(r1, 1);
        return;
    L36:
        return;
    L10:
        if (r1.isEmpty() == true) goto L28;
        if (this.i == false) goto L19;
        ArrayList r2 = new ArrayList();
        Iterator<Long> r3 = r1.iterator();
    L16:
        if (r3.hasNext() == false) goto L18;
        Long r4 = r3.next();
        r2.add(Integer.valueOf(this.h.contains(r4) ? 1 : 0));
        goto L16
    L18:
        r7.a(r1, r2);
        return;
    L19:
        List<com.yy.hiyo.im.session.base.data.f> r5 = this.k;
        monitor-enter(r5);
        this.k.add(new com.yy.hiyo.im.session.base.data.f(r7, r1));     // Catch: Throwable -> L25
        monitor-exit(r5);     // Catch: Throwable -> L25
        zf();
        return;
    L25:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel, com.yy.framework.core.t
    public void notify(y r4) {
        super.notify(r4);
        int r0 = r4.a;
        if (r0 != q.t) goto L8;
        Object r1 = r4.b;
        if ((r1 instanceof com.yy.hiyo.im.session.base.data.f) == false) goto L8;
        mf((com.yy.hiyo.im.session.base.data.f) r1);
        return;
    L8:
        if (r0 != com.yy.framework.core.e.j) goto L11;
    L9:
        zf();
        return;
    L11:
        if (r0 != com.yy.hiyo.im.session.constant.b.p) goto L14;
        return;
    L14:
        if (r0 != com.yy.hiyo.im.session.constant.b.o) goto L19;
        Object r5 = r4.b;
        if ((r5 instanceof e) == false) goto L19;
        Ff((e) r5);
        return;
    L19:
        if (r0 != com.yy.framework.core.e.q) goto L22;
        com.yy.base.logger.m.l("FriendListViewModel", "N_LOGIN_SUCCESS loadfriends", new Object[0]);
        goto L9
    L22:
        if (r0 != com.yy.appbase.notify.a.x0) goto L28;
        lf();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cp_map", sourceClass = CpModuleData.class, thread = 1)
    public void onCpChange(com.yy.base.event.kvo.b r6) {
        List<com.yy.hiyo.im.session.ui.adapter.d> r7 = this.f.f();
        com.yy.hiyo.cp.base.a r0 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.cp.base.a.class);
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == true) goto L20;
        Iterator<com.yy.hiyo.im.session.ui.adapter.d> r1 = r7.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.im.session.ui.adapter.d r2 = r1.next();
        if ((r2 instanceof j0) == false) goto L8;
        j0 r3 = (j0) r2;
        r3.s(r0.gg(r3.getUid()));
        goto L8
    L12:
        this.f.n(r7);
        return;
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public void onFriendsList(com.yy.base.event.kvo.b r5) {
        FriendInfoList r6 = (FriendInfoList) r5.t();
        this.j = false;
        this.i = true;
        r6.getUidList().isEmpty();
        this.h.clear();
        if (r6.getUidList().isEmpty() == true) goto L14;
        List<Long> r1 = r6.getUidList();
        this.h.addAll(r1);
        Af();
        Ef(r6);
        g0 r7 = (g0) ServiceManagerProxy.c().U(g0.class);
        if (r7 == null) goto L7;
        LiveData<Map<Long, UserOnlineDBBean>> r8 = r7.r5(r1, true);
    L8:
        if (r8 == null) goto L13;
        LiveData<Map<Long, UserOnlineDBBean>> r0 = this.o;
        if (r0 == null) goto L12;
        r0.o(this.q);
        this.o = null;
    L12:
        this.o = r8;
        r8.k(this.q);
    L13:
        ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.symbol.c.class)).Xx(r1, null);
        return;
    L7:
        r8 = null;
        goto L8
    L14:
        Af();
        qf();
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowAttach() {
        super.onWindowAttach();
        Cf(true);
        z.i().p(com.yy.appbase.notify.a.x0, this);
        lf();
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowDetach() {
        super.onWindowDetach();
        z.i().t(com.yy.appbase.notify.a.x0, this);
    }

    public t<List<com.yy.hiyo.im.session.ui.adapter.d>> sf() {
        return this.f;
    }

    public androidx.databinding.k<Long> vf() {
        return this.h;
    }

    public androidx.databinding.k<com.yy.hiyo.relation.base.friend.data.a> wf() {
        zf();
        return this.g;
    }

    public void zf() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        return;
    L6:
        if (this.i == false) goto L9;
        return;
    L9:
        if (this.j == false) goto L11;
        return;
    L11:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L13;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
    L13:
        this.j = true;
        Cf(false);
    }
}
