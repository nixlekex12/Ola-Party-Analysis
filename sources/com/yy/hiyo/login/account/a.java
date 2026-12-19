package com.yy.hiyo.login.account;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private volatile AccountList a;
    private boolean b;
    private com.yy.base.taskexecutor.j c;

    /* JADX INFO: renamed from: com.yy.hiyo.login.account.a$a, reason: collision with other inner class name */
    class RunnableC2024a implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ a b;

        RunnableC2024a(a r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(a.a(this.b).getAccounts());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ AccountInfo b;
        final /* synthetic */ a c;

        b(a r1, AccountInfo r2, AccountInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.uuid > 0) goto L5;
            return;
        L5:
            if (this.a.loginType > 0) goto L7;
            return;
        L7:
            if (this.b.loginType == 10) goto L13;
            com.yy.base.logger.m.l("FTLoginAccount", "AccountListManager addAccount uid:%s type:%d", new Object[]{String.valueOf(this.b.uuid), Integer.valueOf(this.b.loginType)});
            a.a(this.c).addAccount(this.a);
            a.b(this.c);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ AccountInfo b;
        final /* synthetic */ a c;

        c(a r1, AccountInfo r2, AccountInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.uuid > 0) goto L5;
            return;
        L5:
            if (this.a.loginType > 0) goto L7;
            return;
        L7:
            if (this.b.loginType == 10) goto L13;
            com.yy.base.logger.m.l("FTLoginAccount", "AccountListManager updateAccount uid:%s type:%d", new Object[]{String.valueOf(this.b.uuid), Integer.valueOf(this.b.loginType)});
            a.a(this.c).updateAccount(this.a);
            a.b(this.c);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ a b;

        d(a r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("FTLoginAccount", "AccountListManager delete Account uid:%s", new Object[]{String.valueOf(this.a)});
            if (a.a(this.b).deleteAccount(this.a) == null) goto L6;
            a.b(this.b);
            return;
        }
    }

    class e implements h {
        final /* synthetic */ List a;
        final /* synthetic */ a b;

        e(a r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.account.a.h
        public void a(List<AccountInfo> r12) {
            if (r12 != null) goto L4;
            return;
        L4:
            if (r12.size() <= 0) goto L57;
            ArrayList r0 = new ArrayList(r12.size());
            Iterator<AccountInfo> r13 = r12.iterator();
        L8:
            if (r13.hasNext() == false) goto L36;
            AccountInfo r1 = r13.next();
            if (r1 == null) goto L8;
            Iterator r2 = this.a.iterator();
        L14:
            if (r2.hasNext() == false) goto L32;
            UserInfoKS r3 = (UserInfoKS) r2.next();
            if (r3 == null) goto L14;
            if (r3.uid != r1.uuid) goto L14;
            if (p1.k(r1.userName, r3.nick) == true) goto L22;
            r1.userName = r3.nick;
            boolean r4 = true;
        L24:
            if (p1.k(r1.iconUrl, r3.avatar) == true) goto L26;
            r1.iconUrl = r3.avatar;
            r4 = true;
        L26:
            long r6 = r1.vid;
            long r8 = r3.vid;
            if (r6 == r8) goto L29;
            r1.vid = r8;
            r4 = true;
        L29:
            int r7 = r1.sex;
            int r5 = r3.sex;
            if (r7 == r5) goto L33;
            r1.sex = r5;
            r4 = true;
        L33:
            if (r4 == false) goto L8;
            com.yy.base.logger.m.l("FTLoginAccount", "AccountListManager update info uid:%s nick:%s!", new Object[]{String.valueOf(r1.uuid), r1.userName});
            r0.add(r1);
            goto L8
        L22:
            r4 = false;
            goto L24
        L32:
            r4 = false;
            goto L33
        L36:
            if (r0.size() > 0) goto L38;
            return;
        L38:
            if (a.a(this.b) == null) goto L56;
            a.a(this.b).updateAccounts(r0);
            a.b(this.b);
            return;
        L56:
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ a a;

        g(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.json.a.o(a.a(this.a));
            if (p1.E(r0) == true) goto L5;
        L6:
            com.yy.base.utils.filestorage.b.l().D(true, r0, "LoginAccountList");
            return;
        L5:
            if (a.a(this.a).isEmpty() == true) goto L6;
        }
    }

    public interface h {
        void a(List<AccountInfo> r1);
    }

    public a() {
        this.a = new AccountList();
        this.b = false;
    }

    static /* synthetic */ AccountList a(a r0) {
        return r0.a;
    }

    static /* synthetic */ void b(a r0) {
        r0.k();
    }

    static /* synthetic */ void c(a r0) {
        r0.f();
    }

    private synchronized void f() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        AccountList r0 = j();     // Catch: Throwable -> L13
        if (r0 == null) goto L10;
        this.a = r0;     // Catch: Throwable -> L13
    L10:
        this.b = true;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    private void g(Runnable r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.b == false) goto L7;
        r5.run();
        return;
    L7:
        i().b(new f(this), r5, 0);
    }

    private synchronized com.yy.base.taskexecutor.j i() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.c != null) goto L6;
        this.c = u.k();     // Catch: Throwable -> L9
    L6:
        com.yy.base.taskexecutor.j r0 = this.c;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private AccountList j() {
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "LoginAccountList");
        if (p1.G(r0) == true) goto L5;
        return null;
    L5:
        return (AccountList) com.yy.base.utils.json.a.j(r0, AccountList.class);
    }

    private void k() {
        if (com.yy.base.env.l.P == true) goto L5;
        long r0 = 5000;
    L6:
        u.A().execute(new g(this), r0);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public synchronized void d(AccountInfo r6) {
        monitor-enter(this);
        if (r6 != null) goto L19;
    L17:
        monitor-exit(this);
        return;
    L19:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r6.uuid <= 0) goto L17;
        if (r6.loginType <= 0) goto L17;
        if (r6.loginType == 10) goto L17;
        g(new b(this, AccountInfo.obtain(r6), r6));     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    public synchronized void e(long r2) {
        monitor-enter(this);
        g(new d(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void h(h r2) {
        monitor-enter(this);
        g(new RunnableC2024a(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void l(AccountInfo r6) {
        monitor-enter(this);
        if (r6 != null) goto L19;
    L17:
        monitor-exit(this);
        return;
    L19:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r6.uuid <= 0) goto L17;
        if (r6.loginType <= 0) goto L17;
        if (r6.loginType == 10) goto L17;
        g(new c(this, AccountInfo.obtain(r6), r6));     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    public void m(List<UserInfoKS> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() <= 0) goto L9;
        h(new e(this, r2));
        return;
    }
}
