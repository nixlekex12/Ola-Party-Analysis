package com.yy.hiyo.channel.service.role;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import biz.ChannelMember;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.bean.w0;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.service.data.l;
import com.yy.hiyo.channel.service.data.local.ChannelMembers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private final MemBerData a;
    private String b;
    private int c;
    private l d;
    private com.yy.hiyo.channel.service.request.a e;
    private ArrayList<j> f;
    private k g;
    private ChannelUser h;
    private ArrayList<d1.c> i;
    private boolean j;

    class a implements Runnable {
        final /* synthetic */ d1.c a;
        final /* synthetic */ b b;

        a(b r1, d1.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(b.a(this.b), b.b(this.b).members);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.b$b, reason: collision with other inner class name */
    class RunnableC1763b implements Runnable {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.b$b$a */
        class a implements Runnable {
            final /* synthetic */ ChannelMembers a;
            final /* synthetic */ RunnableC1763b b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.role.b$b$a$a, reason: collision with other inner class name */
            class C1764a implements d1.c {
                final /* synthetic */ a a;

                C1764a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.channel.base.service.d1.c
                public void a(String r5, int r6, String r7, Exception r8) {
                    ArrayList r0 = new ArrayList();
                    ArrayList r1 = b.d(this.a.b.a);
                    monitor-enter(r1);
                    b.e(this.a.b.a, false);     // Catch: Throwable -> L11
                    r0.addAll(b.d(this.a.b.a));     // Catch: Throwable -> L11
                    b.d(this.a.b.a).clear();     // Catch: Throwable -> L11
                    monitor-exit(r1);     // Catch: Throwable -> L11
                    Iterator r2 = r0.iterator();
                L8:
                    if (r2.hasNext() == false) goto L10;
                    ((d1.c) r2.next()).a(r5, r6, r7, r8);
                    goto L8
                L10:
                    return;
                L11:
                    th = move-exception;
                    throw th;
                }

                @Override // com.yy.hiyo.channel.base.service.d1.c
                public void b(String r7, ArrayList<ChannelUser> r8) {
                    ArrayList r0 = new ArrayList();
                    ArrayList r1 = b.d(this.a.b.a);
                    monitor-enter(r1);
                    b.e(this.a.b.a, false);     // Catch: Throwable -> L16
                    r0.addAll(b.d(this.a.b.a));     // Catch: Throwable -> L16
                    b.d(this.a.b.a).clear();     // Catch: Throwable -> L16
                    monitor-exit(r1);     // Catch: Throwable -> L16
                    if (com.yy.base.utils.g.e() == false) goto L9;
                    m.l("ChannelRoleModel", "getAllMemberListFromServer notify callbacks:%d", new Object[]{Integer.valueOf(r0.size())});
                L9:
                    Iterator r2 = r0.iterator();
                L11:
                    if (r2.hasNext() == false) goto L15;
                    d1.c r3 = (d1.c) r2.next();
                    if (r3 == null) goto L11;
                    r3.b(r7, r8);
                    goto L11
                L15:
                    return;
                L16:
                    th = move-exception;
                    throw th;
                }
            }

            a(RunnableC1763b r1, ChannelMembers r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == null) goto L5;
                MemBerData r0 = b.b(this.b.a);
                r0.members = this.a.users;
                MemBerData r1 = b.b(this.b.a);
                r1.membersVer = this.a.ver;
            L5:
                b.f(this.b.a, new C1764a(this));
            }
        }

        RunnableC1763b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.b(this.a).hasLoaded == false) goto L5;
        L7:
            ChannelMembers r0 = null;
        L8:
            b.b(this.a).hasLoaded = true;
            u.W(new a(this, r0));
            return;
        L5:
            if (b.c(this.a) == null) goto L7;
            r0 = b.c(this.a).c(b.a(this.a));
            goto L8
        }
    }

    class c implements com.yy.hiyo.channel.base.a.InterfaceC1205a {
        final /* synthetic */ d1.c a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        c(b r1, d1.c r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.InterfaceC1205a
        public void a(String r2, int r3, String r4, Exception r5) {
            if (b.b(this.c).members != null) goto L5;
        L9:
            d1.c r6 = this.a;
            if (r6 == null) goto L15;
            r6.a(this.b, r3, r4, r5);
            return;
        L15:
            return;
        L5:
            if (b.b(this.c).members.size() <= 0) goto L9;
            d1.c r7 = this.a;
            if (r7 == null) goto L13;
            r7.b(this.b, b.b(this.c).members);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.InterfaceC1205a
        public void b(w0 r3, w0 r4) {
            this.c.I(r3, this.a);
            if (TextUtils.isEmpty(r4.a()) == true) goto L12;
            com.yy.hiyo.channel.base.l r5 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r5 == null) goto L13;
            com.yy.hiyo.channel.base.service.j r6 = r5.tm(r4.a());
            if (r6 != null) goto L9;
            return;
        L9:
            if (r6.t3() == null) goto L15;
            r6.t3().g0(r4, this.a);
            return;
        L15:
            return;
        L13:
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.InterfaceC1205a
        public void c(String r4, int r5) {
            if (b.b(this.c).members != null) goto L5;
        L6:
            b.b(this.c).hasSynced = true;
            MemBerData r6 = b.b(this.c);
            r6.lastSyncTime = System.currentTimeMillis();
        L7:
            d1.c r7 = this.a;
            if (r7 == null) goto L11;
            r7.a(this.b, r5, "", new Exception("topGroupNotExist!"));
            return;
        L11:
            return;
        L5:
            if (b.b(this.c).members.size() > 0) goto L7;
            goto L6
        }
    }

    class d implements d1.c {
        final /* synthetic */ long a;
        final /* synthetic */ d1.f b;
        final /* synthetic */ b c;

        d(b r1, long r2, d1.f r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r4, int r5, String r6, Exception r7) {
            int r0 = this.c.q(this.a);
            if (r0 == (-1)) goto L7;
            d1.f r8 = this.b;
            if (r8 == null) goto L11;
            r8.onSuccess(r4, r0);
        L11:
            if (ChannelDefine.a == true) goto L14;
            m.l("FTRoomGroupRoleService", r4 + ",getPermission errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r5), r6});
            return;
        L14:
            return;
        L7:
            d1.f r1 = this.b;
            if (r1 == null) goto L11;
            r1.a(r4, r5, "", r7);
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r12, ArrayList<ChannelUser> r13) {
            if (r13 != null) goto L5;
        L35:
            d1.f r14 = this.b;
            if (r14 == null) goto L48;
            r14.onSuccess(r12, this.c.q(this.a));
            if (ChannelDefine.a == true) goto L49;
            m.l("FTRoomGroupRoleService", r12 + ",getPermission roleType:%d", new Object[]{1});
            return;
        L49:
            return;
        L48:
            return;
        L5:
            if (r13.size() <= 0) goto L35;
            Iterator<ChannelUser> r4 = r13.iterator();
        L8:
            if (r4.hasNext() == false) goto L35;
            ChannelUser r5 = r4.next();
            if (r5 == null) goto L8;
            if (r5.uid != this.a) goto L8;
            if (com.yy.base.g.f == true) goto L16;
        L18:
            int r15 = r5.roleType;
            if (this.a != com.yy.appbase.account.b.n()) goto L28;
            if (r15 > 0) goto L28;
            ChannelDetailInfo r6 = b.g(this.c).x().U5(null);
            if (r6 == null) goto L28;
            long r7 = r6.baseInfo.ownerUid;
            long r8 = this.a;
            if (r7 != r8) goto L28;
            if (r8 <= 0) goto L28;
            r15 = 15;
        L28:
            d1.f r9 = this.b;
            if (r9 == null) goto L32;
            r9.onSuccess(r12, r15);
        L32:
            if (ChannelDefine.a == true) goto L47;
            m.l("FTRoomGroupRoleService", r12 + ",getPermission roleType:%d", new Object[]{Integer.valueOf(r5.roleType)});
            return;
        L47:
            return;
        L16:
            if (r5.roleType > 0) goto L18;
            m.d("ChannelRoleModel", "发现是成员，但是roleType 无效：" + r13.toString(), new Object[0]);
            goto L18
        }
    }

    class e implements d1.c {
        final /* synthetic */ List a;
        final /* synthetic */ d1.g b;
        final /* synthetic */ b c;

        e(b r1, List r2, d1.g r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r3, int r4, String r5, Exception r6) {
            d1.g r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r3, r4, "", r6);
        L6:
            if (ChannelDefine.a == true) goto L9;
            m.l("FTRoomGroupRoleService", r3 + ",getPermission errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r4), r5});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r2, ArrayList<ChannelUser> r3) {
            HashMap<Long, ChannelUser> r4 = b.h(this.c, this.a);
            d1.g r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r2, r4);
            return;
        }
    }

    class f implements d1.c {
        final /* synthetic */ List a;
        final /* synthetic */ d1.h b;
        final /* synthetic */ b c;

        f(b r1, List r2, d1.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r3, int r4, String r5, Exception r6) {
            d1.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r3, r4, "", r6);
        L6:
            if (ChannelDefine.a == true) goto L9;
            m.l("FTRoomGroupRoleService", r3 + ",getPermission errorCode:%d, errorTips:%s", new Object[]{Integer.valueOf(r4), r5});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r2, ArrayList<ChannelUser> r3) {
            HashMap<Long, Integer> r4 = b.i(this.c, this.a);
            d1.h r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r2, r4);
            return;
        }
    }

    class g implements d1.c {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ d1.i c;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j d;
        final /* synthetic */ int e;
        final /* synthetic */ b f;

        g(b r1, int r2, int r3, d1.i r4, com.yy.hiyo.channel.base.service.j r5, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r2, int r3, String r4, Exception r5) {
            d1.i r6 = this.c;
            if (r6 == null) goto L6;
            r6.a(this.d, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r6, ArrayList<ChannelUser> r7) {
            ArrayList r8 = new ArrayList();
            if (r7 != null) goto L5;
        L14:
            long r0 = r8.size();
            if (this.b < r8.size()) goto L20;
            d1.i r9 = this.c;
            if (r9 == null) goto L41;
            r9.b(this.d, r0, new ArrayList());
            return;
        L41:
            return;
        L20:
            if (this.e >= 0) goto L22;
        L30:
            d1.i r10 = this.c;
            if (r10 == null) goto L45;
            r10.b(this.d, r0, r8);
            return;
        L45:
            return;
        L22:
            if (r8.size() <= 0) goto L30;
            if ((this.e + this.b) < r8.size()) goto L26;
            int r11 = r8.size();
        L27:
            d1.i r2 = this.c;
            if (r2 == null) goto L43;
            r2.b(this.d, r0, r8.subList(this.b, r11));
            return;
        L43:
            return;
        L26:
            r11 = this.e + this.b;
            goto L27
        L5:
            if (r7.size() <= 0) goto L14;
            Iterator<ChannelUser> r12 = r7.iterator();
        L8:
            if (r12.hasNext() == false) goto L14;
            ChannelUser r1 = r12.next();
            if (r1 == null) goto L8;
            if (r1.roleType != this.a) goto L8;
            r8.add(r1);
            goto L8
        }
    }

    class h implements d1.c {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.c
        public void b(String r1, ArrayList<ChannelUser> r2) {
        }
    }

    class i implements Runnable {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.g(this.a) == null) goto L6;
            b.b(this.a).hasSynced = false;
            b.e(this.a, false);
            return;
        }
    }

    private static class j {
        String a;
        WeakReference<d1.m> b;

        public j(String r1, d1.m r2) {
            this.a = r1;
            this.b = new WeakReference(r2);
        }
    }

    public interface k {
        y x();
    }

    public b(String r2, l r3, k r4) {
        this.a = new MemBerData();
        this.c = -1000;
        this.i = new ArrayList();
        this.j = false;
        this.d = r3;
        this.b = r2;
        this.g = r4;
        this.e = new com.yy.hiyo.channel.service.request.a();
    }

    static /* synthetic */ String a(b r0) {
        return r0.b;
    }

    static /* synthetic */ MemBerData b(b r0) {
        return r0.a;
    }

    static /* synthetic */ l c(b r0) {
        return r0.d;
    }

    static /* synthetic */ ArrayList d(b r0) {
        return r0.i;
    }

    static /* synthetic */ boolean e(b r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void f(b r0, d1.c r1) {
        r0.k(r1);
    }

    static /* synthetic */ k g(b r0) {
        return r0.g;
    }

    static /* synthetic */ HashMap h(b r0, List r1) {
        return r0.v(r1);
    }

    static /* synthetic */ HashMap i(b r0, List r1) {
        return r0.t(r1);
    }

    private void k(d1.c r6) {
        MemBerData r0 = this.a;
        if (r0.hasPullAll == false) goto L5;
        long r1 = r0.membersVer;
    L6:
        String r2 = this.b;
        this.e.y(r2, r1, new c(this, r6, r2));
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private HashMap<Long, Integer> t(List<Long> r13) {
        HashMap<Long, Integer> r0 = new HashMap(r13.size());
        ArrayList<ChannelUser> r1 = this.a.members;
        if (r1 != null) goto L5;
    L19:
        return r0;
    L5:
        if (r1.size() <= 0) goto L19;
        Iterator<Long> r14 = r13.iterator();
    L8:
        if (r14.hasNext() == false) goto L19;
        Long r2 = r14.next();
        boolean r3 = false;
        Iterator<ChannelUser> r4 = r1.iterator();
    L11:
        if (r4.hasNext() == false) goto L17;
        ChannelUser r5 = r4.next();
        if (r5 == null) goto L11;
        if (r5.uid != r2.longValue()) goto L11;
        r0.put(r2, Integer.valueOf(r5.roleType));
        r3 = true;
    L17:
        if (r3 == true) goto L8;
        r0.put(r2, 1);
        goto L8
    }

    private HashMap<Long, ChannelUser> v(List<Long> r13) {
        HashMap<Long, ChannelUser> r0 = new HashMap(r13.size());
        ArrayList<ChannelUser> r1 = this.a.members;
        if (r1 != null) goto L5;
    L19:
        return r0;
    L5:
        if (r1.size() <= 0) goto L19;
        Iterator<Long> r14 = r13.iterator();
    L8:
        if (r14.hasNext() == false) goto L19;
        Long r2 = r14.next();
        boolean r3 = false;
        Iterator<ChannelUser> r4 = r1.iterator();
    L11:
        if (r4.hasNext() == false) goto L17;
        ChannelUser r5 = r4.next();
        if (r5 == null) goto L11;
        if (r5.uid != r2.longValue()) goto L11;
        r0.put(r2, r5);
        r3 = true;
    L17:
        if (r3 == true) goto L8;
        r0.put(r2, ChannelUser.obtain(r2.longValue(), 1));
        goto L8
    }

    private void w(long r4, ArrayList<ChannelUser> r6) {
        if (com.yy.base.env.l.E() == false) goto L8;
        Object[] r0 = new Object[2];
        int r2 = 0;
        r0[0] = String.valueOf(r4);
        if (r6 == null) goto L7;
        r2 = r6.size();
    L7:
        r0[1] = Integer.valueOf(r2);
        m.l("ChannelRoleModel", "handleMemberListChange ver:%s, member size:%d!", r0);
    L8:
        MemBerData r1 = this.a;
        r1.membersVer = r4;
        r1.members = r6;
        int r5 = this.c;
        this.c = q(com.yy.appbase.account.b.n());
        y();
        int r7 = this.c;
        if (r7 == (-1000)) goto L12;
        if (r7 == r5) goto L12;
        z(r7);
        x(com.yy.appbase.account.b.n(), this.c);
    L12:
        l r8 = this.d;
        if (r8 == null) goto L16;
        String r9 = this.b;
        MemBerData r10 = this.a;
        r8.d(r9, r10.membersVer, r10.members);
        return;
    }

    private void x(long r4, int r6) {
        ArrayList<j> r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L27;
        Iterator r1 = new ArrayList(this.f).iterator();
    L9:
        if (r1.hasNext() == false) goto L28;
        j r2 = (j) r1.next();
        if (r2 == null) goto L9;
        WeakReference<d1.m> r3 = r2.b;
        if (r3 == null) goto L9;
        d1.m r5 = r3.get();
        if (r5 == null) goto L9;
        r5.onRoleChanged(r2.a, r4, r6);
        goto L9
    L28:
        return;
    }

    private void y() {
        ArrayList<j> r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L27;
        Iterator r1 = new ArrayList(this.f).iterator();
    L9:
        if (r1.hasNext() == false) goto L28;
        j r2 = (j) r1.next();
        if (r2 == null) goto L9;
        WeakReference<d1.m> r3 = r2.b;
        if (r3 == null) goto L9;
        d1.m r4 = r3.get();
        if (r4 == null) goto L9;
        r4.onMemberListChanged(r2.a, this.a.members);
        goto L9
    L28:
        return;
    }

    private void z(int r4) {
        ArrayList<j> r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L27;
        Iterator r1 = new ArrayList(this.f).iterator();
    L9:
        if (r1.hasNext() == false) goto L28;
        j r2 = (j) r1.next();
        if (r2 == null) goto L9;
        WeakReference<d1.m> r3 = r2.b;
        if (r3 == null) goto L9;
        d1.m r5 = r3.get();
        if (r5 == null) goto L9;
        r5.onMyRoleChanged(r2.a, r4);
        goto L9
    L28:
        return;
    }

    public void A(long r1, boolean r3, long r4) {
        ArrayList<j> r5 = this.f;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() == 0) goto L27;
        Iterator r6 = new ArrayList(this.f).iterator();
    L9:
        if (r6.hasNext() == false) goto L28;
        j r7 = (j) r6.next();
        if (r7 == null) goto L9;
        WeakReference<d1.m> r8 = r7.b;
        if (r8 == null) goto L9;
        d1.m r9 = r8.get();
        if (r9 == null) goto L9;
        r9.onSpeakBanned(r1, r3);
        goto L9
    L28:
        return;
    }

    public void B(long r6, int r8) {
        ArrayList<ChannelUser> r0 = this.a.members;
        if (r0 != null) goto L5;
    L14:
        ChannelUser r1 = null;
    L15:
        if (r1 != null) goto L18;
        return;
    L18:
        if (r1.msgReceiveMode != r8) goto L20;
        return;
    L20:
        r1.msgReceiveMode = r8;
        l r7 = this.d;
        if (r7 == null) goto L30;
        String r9 = this.b;
        MemBerData r10 = this.a;
        r7.d(r9, r10.membersVer, r10.members);
        return;
    L30:
        return;
    L5:
        if (r0.size() <= 0) goto L14;
        Iterator<ChannelUser> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L14;
        r1 = r2.next();
        if (r1 == null) goto L8;
        if (r1.uid != r6) goto L8;
        goto L15
    }

    public void C(boolean r5, ChannelDetailInfo r6, x r7) {
        if (r7 == null) goto L10;
        ChannelUser r8 = r7.f;
        if (r8 == null) goto L10;
        if (r8.uid != com.yy.appbase.account.b.n()) goto L10;
        ChannelUser r9 = r7.f;
        if (r9.roleType <= 0) goto L10;
        this.h = r9;
    L10:
        if (r5 == false) goto L13;
        n(null);
        return;
    }

    public void D() {
        u.X(new i(this), 1000);
    }

    public void E(long r8, long r10, int r12) {
        ChannelUser r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        ArrayList<ChannelUser> r1 = this.a.members;
        ChannelUser r2 = null;
        if (r1 != null) goto L10;
    L19:
        MemBerData r3 = this.a;
        if (r3.members != null) goto L22;
        r3.members = new ArrayList();
    L22:
        if (r2 == null) goto L27;
        if (r2.roleType != r12) goto L27;
        return;
    L27:
        if (r2 == null) goto L32;
        if (1 != r12) goto L30;
        r1.remove(r2);
    L37:
        x(r8, r12);
        MemBerData r9 = this.a;
        w(r9.membersVer, r9.members);
        return;
    L30:
        r2.roleType = r12;
        goto L37
    L32:
        if (r8 <= 0) goto L37;
        if (r12 == 1) goto L37;
        if (r12 == (-1)) goto L37;
        this.a.members.add(ChannelUser.obtain(r8, r10, r12));
        goto L37
    L10:
        if (r1.size() <= 0) goto L19;
        Iterator<ChannelUser> r4 = r1.iterator();
    L13:
        if (r4.hasNext() == false) goto L19;
        ChannelUser r5 = r4.next();
        if (r5 == null) goto L13;
        if (r5.uid != r8) goto L13;
        r2 = r5;
        goto L19
    L5:
        if (r0.uid != r8) goto L7;
        r0.roleType = r12;
        goto L7
    }

    public void F(String r1, p r2) {
        if (p1.G(r1) == false) goto L12;
        ArrayList<ChannelUser> r3 = this.a.members;
        if (r3 != null) goto L7;
    L8:
        MemBerData r4 = this.a;
        if (r4.hasSynced == false) goto L14;
        r4.hasSynced = false;
        return;
    L14:
        return;
    L7:
        if (r3.size() <= 0) goto L8;
        return;
    }

    public void G(boolean r2) {
        if (r2 == true) goto L5;
        this.a.hasSynced = false;
        this.j = false;
        return;
    }

    public synchronized void H(String r4, d1.m r5) {
        monitor-enter(this);
    L33:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.utils.g.e() == true) goto L6;
    L10:
        if (r5 != null) goto L13;
        monitor-exit(this);
        return;
    L13:
        ArrayList<j> r0 = this.f;     // Catch: Throwable -> L33
        if (r0 != null) goto L17;
        monitor-exit(this);
        return;
    L17:
        Iterator<j> r1 = r0.iterator();     // Catch: Throwable -> L33
    L19:
        if (r1.hasNext() == false) goto L31;
        j r2 = r1.next();     // Catch: Throwable -> L33
        if (r2 == null) goto L19;
        WeakReference<d1.m> r3 = r2.b;     // Catch: Throwable -> L33
        if (r3 == null) goto L19;
        if (r3.get() != r5) goto L19;
        if (p1.k(r4, r2.a) == false) goto L19;
        this.f.remove(r2);     // Catch: Throwable -> L33
        monitor-exit(this);
        return;
    L31:
        monitor-exit(this);
        return;
    L6:
        if (u.O() == true) goto L10;
        throw new IllegalStateException("Not in main thread!");     // Catch: Throwable -> L33
    }

    public void I(w0 r12, d1.c r13) {
        MemBerData r0 = this.a;
        r0.hasSynced = true;
        r0.lastSyncTime = System.currentTimeMillis();
        int r6 = 0;
        if (r12.d() <= 0) goto L22;
        long r2 = r12.d();
        MemBerData r7 = this.a;
        if (r2 != r7.membersVer) goto L22;
        if (r7.hasPullAll == false) goto L22;
        if (r13 == null) goto L19;
        ArrayList<ChannelUser> r3 = r7.members;
        if (r3.size() > 0) goto L12;
    L17:
        r13.b(r12.a(), this.a.members);
        goto L19
    L12:
        if (r12.c().size() != r3.size()) goto L17;
        int r4 = 0;
    L15:
        if (r4 >= r3.size()) goto L17;
        r3.get(r4).status = com.yy.appbase.util.y.b(r12.c().get(r4));
        r4 = r4 + 1;
    L19:
        if (com.yy.base.env.l.E() == false) goto L56;
        m.l("ChannelRoleModel", "GetAllMember ver equal:%s!", new Object[]{String.valueOf(r12.d())});
        return;
    L56:
        return;
    L22:
        this.a.hasPullAll = true;
        if (com.yy.base.env.l.E() == false) goto L26;
        m.l("ChannelRoleModel", "GetAllMember newver:%s, oldver:%s!", new Object[]{String.valueOf(r12.d()), String.valueOf(this.a.membersVer)});
    L26:
        if (r12.b() != null) goto L28;
    L45:
        w(r12.d(), new ArrayList(0));
        if (r13 == null) goto L58;
        String r14 = r12.a();
        ArrayList<ChannelUser> r1 = new ArrayList(0);
    L48:
        r13.b(r14, r1);
        return;
    L58:
        return;
    L28:
        if (r12.b().size() <= 0) goto L45;
        r1 = new ArrayList(r12.b().size());
    L31:
        if (r6 >= r12.b().size()) goto L42;
        if (r6 >= r12.c().size()) goto L42;
        ChannelMember r5 = r12.b().get(r6);
        if (r5.uid.longValue() <= 0) goto L38;
        ChannelUser r8 = ChannelUser.obtain(r5);
        r8.status = com.yy.appbase.util.y.b(r12.c().get(r6));
        r1.add(r8);
    L39:
        r6 = r6 + 1;
        goto L31
    L38:
        if (com.yy.base.g.f == false) goto L39;
        throw new RuntimeException("服务器返回的数据有问题，uid无效，" + r5.toString());
    L42:
        w(r12.d(), r1);
        if (r13 == null) goto L57;
        r14 = r12.a();
        goto L48
    }

    public synchronized void j(String r6, d1.m r7) {
        monitor-enter(this);
    L35:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.utils.g.e() == true) goto L6;
    L10:
        if (r7 != null) goto L13;
        monitor-exit(this);
        return;
    L13:
        boolean r0 = false;
        ArrayList<j> r1 = this.f;     // Catch: Throwable -> L35
        if (r1 != null) goto L17;
        this.f = new ArrayList(36);     // Catch: Throwable -> L35
    L31:
        if (r0 == true) goto L33;
        this.f.add(new j(r6, r7));     // Catch: Throwable -> L35
    L33:
        monitor-exit(this);
        return;
    L17:
        Iterator<j> r2 = r1.iterator();     // Catch: Throwable -> L35
    L19:
        if (r2.hasNext() == false) goto L31;
        j r3 = r2.next();     // Catch: Throwable -> L35
        d1.m r4 = null;
        if (r3 == null) goto L25;
        WeakReference<d1.m> r5 = r3.b;     // Catch: Throwable -> L35
        if (r5 == null) goto L25;
        r4 = r5.get();     // Catch: Throwable -> L35
    L25:
        if (r4 == null) goto L26;
        if (r4 != r7) goto L19;
        if (p1.k(r6, r3.a) == false) goto L19;
        r0 = true;
        goto L19
    L26:
        r2.remove();     // Catch: Throwable -> L35
        goto L19
    L6:
        if (u.O() == true) goto L10;
        throw new IllegalStateException("Not in main thread!");     // Catch: Throwable -> L35
    }

    public void l(d1.c r3) {
        if (this.a.hasSynced == true) goto L5;
        n(r3);
        return;
    L5:
        if (u.O() == false) goto L8;
        if (r3 == null) goto L12;
        r3.b(this.b, this.a.members);
        return;
    L12:
        return;
    L8:
        u.W(new a(this, r3));
    }

    @Nullable
    public List<ChannelUser> m() {
        MemBerData r0 = this.a;
        if (r0.hasSynced == false) goto L7;
        return r0.members;
    L7:
        return Collections.emptyList();
    }

    public void n(d1.c r3) {
        ArrayList<d1.c> r0 = this.i;
        monitor-enter(r0);
        if (r3 == null) goto L7;
        this.i.add(r3);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L7:
        if (this.j == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        this.j = true;     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        u.q(new RunnableC1763b(this));
    }

    public long o() {
        MemBerData r0 = this.a;
        if (r0.hasPullAll == true) goto L7;
        return 0;
    L7:
        return r0.membersVer;
    }

    public int p(long r2, d1.f r4) {
        l(new d(this, r2, r4));
        return q(r2);
    }

    public int q(long r6) {
        ArrayList<ChannelUser> r0 = this.a.members;
        if (r0 == null) goto L16;
        if (r0.size() <= 0) goto L16;
        Iterator<ChannelUser> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L19;
        ChannelUser r2 = r1.next();
        if (r2 == null) goto L8;
        if (r2.uid != r6) goto L8;
        return r2.roleType;
    L19:
        if (r6 != com.yy.appbase.account.b.n()) goto L28;
        ChannelDetailInfo r3 = this.g.x().a1();
        if (r3 == null) goto L28;
        if (r3.baseInfo.ownerUid != r6) goto L28;
        if (r6 <= 0) goto L28;
        return 15;
    L28:
        ChannelUser r4 = this.h;
        if (r4 == null) goto L35;
        if (r4.uid != r6) goto L35;
        return r4.roleType;
    L35:
        if (this.a.hasSynced == false) goto L38;
        return 1;
    L38:
        return -1;
    L16:
        if (this.a.hasSynced == true) goto L19;
        l(new h(this));
        goto L19
    }

    public void r(com.yy.hiyo.channel.base.service.j r9, int r10, int r11, int r12, d1.i r13) {
        l(new g(this, r10, r12, r13, r9, r11));
    }

    public HashMap<Long, Integer> s(List<Long> r2, d1.h r3) {
        l(new f(this, r2, r3));
        return t(r2);
    }

    public HashMap<Long, ChannelUser> u(List<Long> r2, d1.g r3) {
        l(new e(this, r2, r3));
        return v(r2);
    }
}
