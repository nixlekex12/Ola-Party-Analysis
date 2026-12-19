package com.yy.hiyo.channel.service.data.local;

import com.yy.base.taskexecutor.g;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.service.data.l;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a implements l {
    private ChannelDataList a;
    private ChannelMembersListNew b;
    private boolean c;
    private j d;
    private g e;
    private g f;
    private long g;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$a, reason: collision with other inner class name */
    class RunnableC1685a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ChannelData b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$a$a, reason: collision with other inner class name */
        class RunnableC1686a implements Runnable {
            final /* synthetic */ RunnableC1685a a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$a$a$a, reason: collision with other inner class name */
            class RunnableC1687a implements Runnable {
                final /* synthetic */ RunnableC1686a a;

                RunnableC1687a(RunnableC1686a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ChannelDataList.saveFile(a.j(this.a.a.c), a.g(this.a.a.c));
                }
            }

            RunnableC1686a(RunnableC1685a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.h(this.a.c) != null) goto L5;
                a.i(this.a.c, u.h(10000, false));
            L5:
                a.h(this.a.c).execute(new RunnableC1687a(this));
            }
        }

        RunnableC1685a(a r1, String r2, ChannelData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f(this.c);
            monitor-enter(ChannelDataList.class);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (a.g(this.c) != null) goto L7;
        L13:
            monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L15
            return;
        L7:
            if (a.g(this.c).groupDataList == null) goto L13;
            ChannelData r1 = a.g(this.c).groupDataList.get(this.a);     // Catch: Throwable -> L15
            if (r1 == null) goto L11;
            ChannelData r2 = this.b;     // Catch: Throwable -> L15
            r2.index = r1.index;     // Catch: Throwable -> L15
        L12:
            a.g(this.c).groupDataList.put(this.a, this.b);     // Catch: Throwable -> L15
            u.r(new RunnableC1686a(this), 3000);     // Catch: Throwable -> L15
            goto L13
        L11:
            ChannelData r3 = this.b;     // Catch: Throwable -> L15
            r3.index = a.g(this.c).generateIndex();     // Catch: Throwable -> L15
            goto L12
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ ArrayList c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$b$a, reason: collision with other inner class name */
        class RunnableC1688a implements Runnable {
            final /* synthetic */ b a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$b$a$a, reason: collision with other inner class name */
            class RunnableC1689a implements Runnable {
                final /* synthetic */ RunnableC1688a a;

                /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.local.a$b$a$a$a, reason: collision with other inner class name */
                class RunnableC1690a implements Runnable {
                    final /* synthetic */ RunnableC1689a a;

                    RunnableC1690a(RunnableC1689a r1) {
                        this.a = r1;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ChannelMembersListNew.saveFile(a.j(this.a.a.a.d), a.l(this.a.a.a.d));
                    }
                }

                RunnableC1689a(RunnableC1688a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.o(this.a.a.d).execute(new RunnableC1690a(this), 0);
                }
            }

            RunnableC1688a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.m(this.a.d) != null) goto L5;
                a.n(this.a.d, u.h(15000, false));
            L5:
                a.m(this.a.d).execute(new RunnableC1689a(this));
            }
        }

        b(a r1, String r2, long r3, ArrayList r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.k(this.d);
            monitor-enter(ChannelMembersList.class);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (a.l(this.d) != null) goto L7;
        L13:
            monitor-exit(ChannelMembersList.class);     // Catch: Throwable -> L15
            return;
        L7:
            if (a.l(this.d).membersList == null) goto L13;
            ChannelMembers r1 = a.l(this.d).membersList.get(this.a);     // Catch: Throwable -> L15
            HashMap<String, ChannelMembers> r2 = a.l(this.d).membersList;     // Catch: Throwable -> L15
            String r3 = this.a;     // Catch: Throwable -> L15
            long r5 = this.b;     // Catch: Throwable -> L15
            ArrayList r7 = this.c;     // Catch: Throwable -> L15
            if (r1 == null) goto L11;
            long r8 = r1.index;     // Catch: Throwable -> L15
        L12:
            r2.put(r3, new ChannelMembers(r5, r7, r8));     // Catch: Throwable -> L15
            u.r(new RunnableC1688a(this), 5000);     // Catch: Throwable -> L15
            goto L13
        L11:
            r8 = a.l(this.d).generateIndex();     // Catch: Throwable -> L15
            goto L12
        }
    }

    public a(long r2) {
        this.d = u.k();
        this.g = r2;
    }

    static /* synthetic */ void f(a r0) {
        r0.p();
    }

    static /* synthetic */ ChannelDataList g(a r0) {
        return r0.a;
    }

    static /* synthetic */ g h(a r0) {
        return r0.f;
    }

    static /* synthetic */ g i(a r0, g r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ long j(a r2) {
        return r2.g;
    }

    static /* synthetic */ void k(a r0) {
        r0.q();
    }

    static /* synthetic */ ChannelMembersListNew l(a r0) {
        return r0.b;
    }

    static /* synthetic */ g m(a r0) {
        return r0.e;
    }

    static /* synthetic */ g n(a r0, g r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ j o(a r0) {
        return r0.d;
    }

    private synchronized void p() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        this.a = ChannelDataList.loadFromFile(this.g);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void q() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.b != null) goto L6;
        this.b = ChannelMembersListNew.loadFromFile(this.g);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public void a(String r6, ChannelData r7) {
        if (this.c == false) goto L5;
        return;
    L5:
        if (this.g <= 0) goto L10;
        this.d.execute(new RunnableC1685a(this, r6, r7), 0);
        return;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public ChannelInfo b(String r7) {
        if (this.c == false) goto L5;
    L21:
        return null;
    L5:
        if (this.g <= 0) goto L21;
        monitor-enter(ChannelDataList.class);
        ChannelDataList r2 = this.a;     // Catch: Throwable -> L18
        if (r2 != null) goto L12;
    L16:
        monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L18
        return null;
    L12:
        if (r2.groupDataList == null) goto L16;
        ChannelInfo r8 = r2.getChannelInfo(r7);     // Catch: Throwable -> L18
        monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L18
        return r8;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public ChannelMembers c(String r7) {
        if (this.c == false) goto L5;
    L23:
        return null;
    L5:
        if (this.g <= 0) goto L23;
        q();
        monitor-enter(ChannelMembersList.class);
        ChannelMembersListNew r2 = this.b;     // Catch: Throwable -> L20
        if (r2 == null) goto L18;
        HashMap<String, ChannelMembers> r3 = r2.membersList;     // Catch: Throwable -> L20
        if (r3 == null) goto L18;
        ChannelMembers r8 = r3.get(r7);     // Catch: Throwable -> L20
        if (r8 == null) goto L16;
        r8.index = this.b.generateIndex();     // Catch: Throwable -> L20
    L16:
        monitor-exit(ChannelMembersList.class);     // Catch: Throwable -> L20
        return r8;
    L18:
        monitor-exit(ChannelMembersList.class);     // Catch: Throwable -> L20
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public void d(String r11, long r12, ArrayList<ChannelUser> r14) {
        if (this.c == false) goto L5;
        return;
    L5:
        if (this.g <= 0) goto L10;
        this.d.execute(new b(this, r11, r12, r14), 0);
        return;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public void destroy() {
        this.c = true;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public ChannelData e(String r7) {
        if (this.c == false) goto L5;
    L23:
        return null;
    L5:
        if (this.g <= 0) goto L23;
        p();
        monitor-enter(ChannelDataList.class);
        ChannelDataList r2 = this.a;     // Catch: Throwable -> L20
        if (r2 == null) goto L18;
        HashMap<String, ChannelData> r3 = r2.groupDataList;     // Catch: Throwable -> L20
        if (r3 == null) goto L18;
        ChannelData r8 = r3.get(r7);     // Catch: Throwable -> L20
        if (r8 == null) goto L16;
        r8.index = this.a.generateIndex();     // Catch: Throwable -> L20
    L16:
        monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L20
        return r8;
    L18:
        monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L20
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.service.data.l
    public void onTrimMemory() {
        monitor-enter(ChannelDataList.class);
        ChannelDataList r1 = this.a;     // Catch: Throwable -> L18
        if (r1 == null) goto L7;
        r1.clearData();     // Catch: Throwable -> L18
    L7:
        monitor-exit(ChannelDataList.class);     // Catch: Throwable -> L18
        monitor-enter(ChannelMembersList.class);
        ChannelMembersListNew r0 = this.b;     // Catch: Throwable -> L15
        if (r0 == null) goto L13;
        r0.clearData();     // Catch: Throwable -> L15
    L13:
        monitor-exit(ChannelMembersList.class);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }
}
