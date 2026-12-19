package com.yy.hiyo.channel.component.invite.online.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.l;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class e implements f {
    protected com.yy.hiyo.channel.base.service.j a;
    protected t<Long> b;

    class a implements d1.d {
        final /* synthetic */ r.d a;
        final /* synthetic */ com.yy.appbase.common.e b;
        final /* synthetic */ e c;

        a(e r1, r.d r2, com.yy.appbase.common.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(a r0, List r1, com.yy.appbase.common.c r2) {
            r0.h(r1, r2);
        }

        public static /* synthetic */ void d(a r0, g r1, com.yy.appbase.common.e r2) {
            r0.j(r1, r2);
        }

        public static /* synthetic */ void e(a r0, List r1, com.yy.appbase.common.c r2) {
            r0.g(r1, r2);
        }

        public static /* synthetic */ void f(a r0, List r1, com.yy.appbase.common.c r2) {
            r0.i(r1, r2);
        }

        private /* synthetic */ void g(List r2, com.yy.appbase.common.c r3) {
            this.c.i(r2, r3);
        }

        private /* synthetic */ void h(List r2, com.yy.appbase.common.c r3) {
            this.c.h(r2, r3);
        }

        private /* synthetic */ void i(List r2, com.yy.appbase.common.c r3) {
            this.c.g(r2, r3);
        }

        private /* synthetic */ void j(g r2, com.yy.appbase.common.e r3) {
            this.c.e(r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void a(String r1, int r2, String r3, Exception r4) {
            com.yy.appbase.common.e r5 = this.b;
            if (r5 == null) goto L6;
            r5.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void b(String r9, r.d r10, y0 r11) {
            t<Long> r12 = this.c.b;
            if (r10 == null) goto L5;
            long r2 = r10.d;
        L6:
            r12.q(Long.valueOf(r2));
            ArrayList r13 = new ArrayList();
            if (r11 != null) goto L9;
        L27:
            final g r14 = new g(this.a, r13);
            if (com.yy.base.utils.r.f(r13) == false) goto L30;
            this.c.e(r14, this.b);
            return;
        L30:
            DataTransformGroup r15 = DataTransformGroup.j(r13).h(new com.yy.hiyo.channel.component.invite.online.data.a(this)).h(new com.yy.hiyo.channel.component.invite.online.data.b(this)).h(new com.yy.hiyo.channel.component.invite.online.data.c(this));
            final com.yy.appbase.common.e r16 = this.b;
            r15.o(new com.yy.hiyo.channel.component.invite.online.data.d(this, r14, r16));
            return;
        L9:
            if (r11.c() == null) goto L27;
            Iterator<Long> r17 = r11.c().iterator();
        L12:
            if (r17.hasNext() == false) goto L27;
            Long r3 = r17.next();
            if (r3.longValue() <= 0) goto L12;
            com.yy.hiyo.channel.component.invite.base.b r4 = new com.yy.hiyo.channel.component.invite.base.b();
            r4.a = r3.longValue();
            if (r11.f() != null) goto L18;
        L20:
            boolean r5 = false;
        L21:
            r4.d = r5;
            r4.i = this.c.f(r11.g().i(r3.longValue()));
            r4.j = ((l) ServiceManagerProxy.getService(l.class)).OE(r11.e().i(r3.longValue()));
            r4.r = this.c.a.t3().ig(r3.longValue());
            r4.v = this.c.a.e();
            androidx.collection.e<Integer> r6 = r11.b();
            if (r6 != null) goto L24;
        L26:
            r13.add(r4);
            goto L12
        L24:
            if (r6.i(r3.longValue()) == null) goto L26;
            r4.w = r6.i(r3.longValue()).intValue();
            goto L26
        L18:
            if (r11.f().contains(r3) == false) goto L20;
            r5 = true;
            goto L21
        L5:
            r2 = 0;
            goto L6
        }
    }

    class b implements com.yy.appbase.common.e<g> {
        final /* synthetic */ com.yy.appbase.common.e a;
        final /* synthetic */ e b;

        b(e r1, com.yy.appbase.common.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@Nullable g r5) {
            com.yy.appbase.common.e r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r5 == null) goto L7;
            r0.onResult(new h(r5.b(), null, r5.a()));
            return;
        L7:
            r0.onResult(null);
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(@Nullable g r1) {
            a(r1);
        }
    }

    class c implements a0 {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.common.c b;
        final /* synthetic */ e c;

        c(e r1, List r2, com.yy.appbase.common.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            this.b.onFinish();
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            HashMap r7 = new HashMap();
            if (r6 == null) goto L8;
            Iterator<UserInfoKS> r0 = r6.iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            UserInfoKS r1 = r0.next();
            r7.put(Long.valueOf(r1.uid), r1);
        L8:
            StringBuilder r2 = new StringBuilder();
            r2.append("userInfoKSList = ");
            if (r6 == null) goto L11;
            int r8 = r6.size();
        L12:
            r2.append(r8);
            m.l("DefaultOnlineDataProvider", r2.toString(), new Object[0]);
            StringBuilder r9 = new StringBuilder();
            r9.append("onlineBeanList = ");
            List r3 = this.a;
            if (r3 == null) goto L15;
            int r4 = r3.size();
        L16:
            r9.append(r4);
            m.l("DefaultOnlineDataProvider", r9.toString(), new Object[0]);
            Iterator r10 = this.a.iterator();
        L18:
            if (r10.hasNext() == false) goto L20;
            com.yy.hiyo.channel.component.invite.base.b r11 = (com.yy.hiyo.channel.component.invite.base.b) r10.next();
            r11.c = (UserInfoKS) r7.get(Long.valueOf(r11.a));
            goto L18
        L20:
            this.b.onFinish();
            return;
        L15:
            r4 = 0;
            goto L16
        L11:
            r8 = 0;
            goto L12
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class d implements d1.h {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.common.c b;
        final /* synthetic */ e c;

        d(e r1, List r2, com.yy.appbase.common.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.h
        public void a(String r1, int r2, String r3, Exception r4) {
            m.d("DefaultOnlineDataProvider", "getRoles error, code=%d, msg=%s", new Object[]{Integer.valueOf(r2), r3});
            this.b.onFinish();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.h
        public void b(String r8, HashMap<Long, Integer> r9) {
            if (1 != this.c.a.x().U5(null).baseInfo.type) goto L5;
            boolean r10 = true;
        L7:
            if (this.c.a.x().U5(null).baseInfo.version != 0) goto L9;
            boolean r0 = true;
        L10:
            Iterator r3 = this.a.iterator();
        L12:
            if (r3.hasNext() == false) goto L30;
            com.yy.hiyo.channel.component.invite.base.b r4 = (com.yy.hiyo.channel.component.invite.base.b) r3.next();
            Integer r5 = r9.get(Long.valueOf(r4.a));
            if (r5 == null) goto L16;
            int r6 = r5.intValue();
        L17:
            r4.g = r6;
            if (r0 == true) goto L21;
            if (r10 == false) goto L12;
        L21:
            if (r6 != 10) goto L23;
        L28:
            boolean r7 = true;
        L29:
            r4.h = r7;
            goto L12
        L23:
            if (r6 == 15) goto L28;
            if (r6 == 5) goto L28;
            r7 = false;
            goto L29
        L16:
            r6 = 1;
            goto L17
        L30:
            this.b.onFinish();
            return;
        L9:
            r0 = false;
            goto L10
        L5:
            r10 = false;
            goto L7
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.data.e$e, reason: collision with other inner class name */
    class C1310e implements d1.h {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.common.c b;
        final /* synthetic */ e c;

        C1310e(e r1, List r2, com.yy.appbase.common.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.h
        public void a(String r1, int r2, String r3, Exception r4) {
            m.d("DefaultOnlineDataProvider", "getRoles error, code=%d, msg=%s", new Object[]{Integer.valueOf(r2), r3});
            com.yy.appbase.common.c r5 = this.b;
            if (r5 == null) goto L6;
            r5.onFinish();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.h
        public void b(String r5, HashMap<Long, Integer> r6) {
            Iterator r7 = this.a.iterator();
        L4:
            if (r7.hasNext() == false) goto L16;
            com.yy.hiyo.channel.component.invite.base.b r0 = (com.yy.hiyo.channel.component.invite.base.b) r7.next();
            Integer r1 = r6.get(Long.valueOf(r0.a));
            if (r1 != null) goto L8;
        L14:
            boolean r2 = false;
        L15:
            r0.h = r2;
            goto L4
        L8:
            if (r1.intValue() != 10) goto L10;
        L13:
            r2 = true;
            goto L15
        L10:
            if (r1.intValue() == 15) goto L13;
            if (r1.intValue() != 5) goto L14;
        L16:
            com.yy.appbase.common.c r8 = this.b;
            if (r8 == null) goto L23;
            r8.onFinish();
            return;
        }
    }

    public e(com.yy.hiyo.channel.base.service.j r4) {
        t<Long> r0 = new t();
        this.b = r0;
        this.a = r4;
        r0.q(0L);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.f
    public LiveData<Long> a() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.f
    public void b(r.d r2, com.yy.appbase.common.e<h> r3) {
        c(r2, new b(this, r3));
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.f
    public void c(r.d r3, com.yy.appbase.common.e<g> r4) {
        this.a.t3().M2(r3, new a(this, r3, r4));
    }

    public String d() {
        return this.a.e();
    }

    protected void e(g r2, com.yy.appbase.common.e<g> r3) {
        j(r2.a());
        if (r3 == null) goto L6;
        r3.onResult(r2);
        return;
    }

    protected List<h0> f(List<Integer> r3) {
        ArrayList r0 = new ArrayList();
        if (com.yy.base.utils.r.f(r3) == true) goto L9;
        l r1 = (l) ServiceManagerProxy.getService(l.class);
        if (r1 == null) goto L9;
        List<h0> r4 = r1.sD(r3);
        if (r4 == null) goto L9;
        r0.addAll(r4);
    L9:
        return r0;
    }

    protected void g(List<com.yy.hiyo.channel.component.invite.base.b> r6, com.yy.appbase.common.c r7) {
        ChannelInfo r0 = this.a.x().U5(null).baseInfo;
        if (r0.version != 0) goto L5;
        boolean r1 = true;
    L6:
        boolean r2 = r0.isGroupParty();
        if (r1 == false) goto L11;
        if (r7 == null) goto L25;
        r7.onFinish();
        return;
    L25:
        return;
    L11:
        String r3 = r0.pid;
        if (r2 == true) goto L14;
        r3 = r0.getChannelId();
    L14:
        ArrayList r4 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r5 = r6.iterator();
    L16:
        if (r5.hasNext() == false) goto L18;
        r4.add(Long.valueOf(r5.next().a));
        goto L16
    L18:
        com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r3);
        if (r8 == null) goto L21;
        r8.t3().sa(r4, new C1310e(this, r6, r7));
        return;
    L21:
        if (r7 == null) goto L27;
        r7.onFinish();
        return;
    L27:
        return;
    L5:
        r1 = false;
        goto L6
    }

    protected void h(List<com.yy.hiyo.channel.component.invite.base.b> r5, com.yy.appbase.common.c r6) {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r1.next().a));
        goto L4
    L6:
        this.a.t3().sa(r0, new d(this, r5, r6));
    }

    protected void i(List<com.yy.hiyo.channel.component.invite.base.b> r5, com.yy.appbase.common.c r6) {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r1.next().a));
        goto L4
    L6:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new c(this, r5, r6));
    }

    protected void j(List<com.yy.hiyo.channel.component.invite.base.b> r1) {
    }
}
