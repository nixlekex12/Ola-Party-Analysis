package com.yy.hiyo.im.session.fb;

import com.yy.appbase.data.p;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.hiyo.im.session.base.callback.c;
import com.yy.hiyo.relation.base.data.LoadState;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.socialplatformbase.callback.g;
import com.yy.socialplatformbase.data.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k implements com.yy.hiyo.im.session.base.service.b {
    private FriendInfoList a;
    private c b;
    private List<Long> c;
    private List<UserInfoKS> d;

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.fb.a$a, reason: collision with other inner class name */
    class C1953a implements com.yy.hiyo.im.session.base.callback.b {
        final /* synthetic */ c a;
        final /* synthetic */ a b;

        C1953a(a r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.im.session.base.callback.b
        public void a(List<UserInfoKS> r3, List<Long> r4) {
            if (r4 != null) goto L4;
        L6:
            c r0 = this.a;
            if (r0 == null) goto L11;
            r0.a(r3, r4);
            return;
        L11:
            return;
        L4:
            if (r4.isEmpty() == true) goto L6;
            a.tO(this.b, r3, r4, this.a);
        }

        @Override // com.yy.hiyo.im.session.base.callback.b
        public void onError(int r2, String r3) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r2, r3);
            return;
        }
    }

    class b implements g {
        final /* synthetic */ com.yy.hiyo.im.session.base.callback.b a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.fb.a$b$a, reason: collision with other inner class name */
        class C1954a implements com.yy.appbase.user.a {
            final /* synthetic */ b a;

            C1954a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.user.a
            public void b(ArrayList<p> r4) {
                if (r4 != null) goto L4;
            L15:
                com.yy.hiyo.im.session.base.callback.b r5 = this.a.a;
                if (r5 == null) goto L24;
                r5.a(new ArrayList(), new ArrayList());
                return;
            L24:
                return;
            L4:
                if (r4.isEmpty() == true) goto L15;
                ArrayList r0 = new ArrayList();
                Iterator<p> r6 = r4.iterator();
            L7:
                if (r6.hasNext() == false) goto L12;
                UserInfoKS r1 = r6.next().b;
                if (r1 == null) goto L7;
                r0.add(Long.valueOf(r1.uid));
                goto L7
            L12:
                if (r0.isEmpty() == true) goto L15;
                b.c(this.a, r0);
            }

            @Override // com.yy.appbase.user.a
            public void c(String r2, Exception r3) {
                com.yy.hiyo.im.session.base.callback.b r0 = this.a.a;
                if (r0 == null) goto L6;
                r0.onError(p1.V(r2), r3.getMessage());
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.fb.a$b$b, reason: collision with other inner class name */
        class C1955b implements t {
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            C1955b(b r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
                com.yy.hiyo.im.session.base.callback.b r3 = this.b.a;
                if (r3 == null) goto L6;
                r3.onError(0, r1);
                return;
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(List<UserInfoKS> r3) {
                com.yy.hiyo.im.session.base.callback.b r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(r3, this.a);
                return;
            }
        }

        b(a r1, com.yy.hiyo.im.session.base.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        static /* synthetic */ void c(b r0, List r1) {
            r0.e(r1);
        }

        private void d(ArrayList<f> r3) {
            com.yy.appbase.user.b.c((g0) this.b.getServiceManager().U(g0.class), r3, new C1954a(this));
        }

        private void e(List<Long> r3) {
            ((g0) this.b.getServiceManager().U(g0.class)).O6(r3, new C1955b(this, r3));
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r4, Exception r5) {
            if (r4 != 101) goto L5;
            m.d("FBService", "errorCode:token invalid", new Object[0]);
        L6:
            com.yy.hiyo.im.session.base.callback.b r0 = this.a;
            if (r0 == null) goto L10;
            r0.onError(r4, r5.getMessage());
            return;
        L10:
            return;
        L5:
            m.e("FBService", r5);
            goto L6
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(ArrayList<f> r3) {
            if (r3 != null) goto L4;
        L8:
            com.yy.hiyo.im.session.base.callback.b r4 = this.a;
            if (r4 == null) goto L12;
            r4.a(new ArrayList(), new ArrayList());
            return;
        L12:
            return;
        L4:
            if (r3.isEmpty() == true) goto L8;
            d(r3);
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ void tO(a r0, List r1, List r2, c r3) {
        r0.uO(r1, r2, r3);
    }

    private void uO(List<UserInfoKS> r2, List<Long> r3, c r4) {
        if (r2 != null) goto L6;
        r2 = Collections.emptyList();
    L6:
        this.d = new ArrayList(r2);
        FriendInfoList r5 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
        this.a = r5;
        com.yy.base.event.kvo.a.c(r5, this);
        this.c = r3;
        this.b = r4;
    }

    @Override // com.yy.hiyo.im.session.base.service.b
    public void a5(c r2) {
        vO(new C1953a(this, r2));
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public void onFriendsList(com.yy.base.event.kvo.b r7) {
        FriendInfoList r8 = (FriendInfoList) r7.t();
        if (r8.getLoadState() != LoadState.SUCCESS) goto L25;
        if (r8.getUidList().isEmpty() == true) goto L21;
        List<Long> r9 = r8.getUidList();
        c r0 = this.b;
        if (r0 == null) goto L10;
        r0.b(r9);
    L10:
        if (r.f(this.d) == true) goto L21;
        if (r.f(this.c) == true) goto L21;
        Iterator<UserInfoKS> r1 = this.d.iterator();
    L15:
        if (r1.hasNext() == false) goto L21;
        UserInfoKS r2 = r1.next();
        if (r2 == null) goto L15;
        if (r9.contains(Long.valueOf(r2.uid)) == false) goto L15;
        r1.remove();
        this.c.remove(Long.valueOf(r2.uid));
    L21:
        c r10 = this.b;
        if (r10 == null) goto L33;
    L23:
        r10.a(this.d, this.c);
        this.b = null;
        return;
    L33:
        return;
    L25:
        if (r8.getLoadState() != LoadState.FAIL) goto L42;
        Object[] r3 = new Object[1];
        if (r8.getFailStateMsg() != null) goto L29;
        String r11 = "";
    L30:
        r3[0] = r11;
        m.l("FBService", "load friend list fail %s", r3);
        r10 = this.b;
        if (r10 != null) goto L23;
        return;
    L29:
        r11 = r8.getFailStateMsg().a();
        goto L30
    }

    public void vO(com.yy.hiyo.im.session.base.callback.b r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        if (r0 == null) goto L6;
        r0.d(new b(this, r3));
        return;
    }
}
