package com.yy.hiyo.user.profile.sevice;

import androidx.annotation.Nullable;
import com.yy.appbase.service.callback.h;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import common.Header;
import ikxd.online.GetUserStatusReq;
import ikxd.online.IKXDOnlineProto;
import ikxd.online.Uri;
import ikxd.online.UserOnlineStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends k {
    private final HashMap<Long, Boolean> a;
    private final ArrayList<e> b;
    private volatile long c;
    private Runnable d;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.tO(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.sevice.b$b, reason: collision with other inner class name */
    class C2422b extends com.yy.hiyo.proto.callback.d<IKXDOnlineProto> {
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Object[] f;
        final /* synthetic */ b g;

        C2422b(b r1, ArrayList r2, Object[] r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDOnlineProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            if (((Integer) this.f[0]).intValue() <= 0) goto L6;
            Object[] r6 = this.f;
            r6[0] = Integer.valueOf(((Integer) r6[0]).intValue() - 1);
            return true;
        L6:
            b.uO(this.g, this.d, r4, new RuntimeException(r4));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            if (((Integer) this.f[0]).intValue() <= 0) goto L6;
            Object[] r6 = this.f;
            r6[0] = Integer.valueOf(((Integer) r6[0]).intValue() - 1);
            return true;
        L6:
            b.uO(this.g, this.d, "TimeOut", new RuntimeException("timeOut!"));
            return false;
        }

        public void m(@Nullable IKXDOnlineProto r4) {
            if (r4 != null) goto L6;
            b.uO(this.g, this.d, "11112", new RuntimeException("11112"));
            return;
        L6:
            if (r4.uri != Uri.kUriGetUserStatusRes) goto L9;
            List<UserOnlineStatus> r5 = r4.user_online_status_res.user_list;
            b.vO(this.g, this.d, r5);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ String b;
        final /* synthetic */ RuntimeException c;
        final /* synthetic */ b d;

        c(b r1, ArrayList r2, String r3, RuntimeException r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L10;
            e r1 = (e) r0.next();
            if (r1 == null) goto L4;
            h r2 = r1.b;
            if (r2 == null) goto L4;
            r2.c(this.b, this.c);
            goto L4
        }
    }

    class d implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ b c;

        d(b r1, h r2, HashMap r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b);
            return;
        }
    }

    class e {
        private ArrayList<Long> a;
        h b;
        final /* synthetic */ b c;

        e(b r1, ArrayList<Long> r2, h r3) {
            this.c = r1;
            if (r.f(r2) == true) goto L5;
            ArrayList<Long> r4 = new ArrayList(r2);
            this.a = r4;
            r4.remove(null);
        L5:
            this.b = r3;
        }

        public ArrayList<Long> a() {
            if (r.f(this.a) == false) goto L7;
            return null;
        L7:
            return new ArrayList(this.a);
        }
    }

    public b(m r3) {
        super(r3);
        this.a = new HashMap();
        this.b = new ArrayList();
        this.c = System.currentTimeMillis();
        this.d = new a(this);
    }

    static /* synthetic */ void tO(b r0) {
        r0.xO();
    }

    static /* synthetic */ void uO(b r0, ArrayList r1, String r2, RuntimeException r3) {
        r0.yO(r1, r2, r3);
    }

    static /* synthetic */ void vO(b r0, ArrayList r1, List r2) {
        r0.wO(r1, r2);
    }

    private void wO(ArrayList<e> r7, List<UserOnlineStatus> r8) {
        if (r8 != null) goto L4;
    L16:
        new HashMap();
        Iterator<e> r9 = r7.iterator();
    L18:
        if (r9.hasNext() == false) goto L41;
        e r10 = r9.next();
        if (r10 == null) goto L18;
        ArrayList<Long> r0 = r10.a();
        if (r.f(r0) == true) goto L18;
        HashMap r1 = new HashMap();
        HashMap<Long, Boolean> r2 = this.a;
        monitor-enter(r2);
        Iterator<Long> r3 = r0.iterator();     // Catch: Throwable -> L38
    L28:
        if (r3.hasNext() == false) goto L36;
        Long r4 = r3.next();     // Catch: Throwable -> L38
        if (SystemUtils.r(r4.longValue()) == false) goto L33;
        Boolean r5 = Boolean.TRUE;     // Catch: Throwable -> L38
    L32:
        r1.put(r4, r5);     // Catch: Throwable -> L38
        goto L28
    L33:
        r5 = this.a.get(r4);     // Catch: Throwable -> L38
        if (r5 != null) goto L32;
        r5 = Boolean.FALSE;     // Catch: Throwable -> L38
        goto L32
    L36:
        monitor-exit(r2);     // Catch: Throwable -> L38
        u.W(new d(this, r10.b, r1));
    L38:
        th = move-exception;
        throw th;
    L41:
        return;
    L4:
        if (r8.size() <= 0) goto L16;
        HashMap<Long, Boolean> r6 = this.a;
        monitor-enter(r6);
        Iterator<UserOnlineStatus> r11 = r8.iterator();     // Catch: Throwable -> L13
    L9:
        if (r11.hasNext() == false) goto L11;
        UserOnlineStatus r12 = r11.next();     // Catch: Throwable -> L13
        this.a.put(r12.uid, r12.online);     // Catch: Throwable -> L13
        goto L9
    L11:
        monitor-exit(r6);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    private void xO() {
        this.c = System.currentTimeMillis();
        ArrayList<e> r0 = this.b;
        monitor-enter(r0);
    L40:
        th = move-exception;
        throw th;
    L5:
        if (this.b.size() != 0) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L40
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L40
        ArrayList<e> r1 = new ArrayList();
        ArrayList<e> r2 = this.b;
        monitor-enter(r2);
        r1.addAll(this.b);     // Catch: Throwable -> L37
        this.b.clear();     // Catch: Throwable -> L37
        monitor-exit(r2);     // Catch: Throwable -> L37
        ArrayList r3 = new ArrayList();
        Iterator<e> r4 = r1.iterator();
    L15:
        if (r4.hasNext() == false) goto L32;
        e r5 = r4.next();
        if (r5 == null) goto L15;
        ArrayList<Long> r6 = r5.a();
        if (r6 == null) goto L15;
        Iterator<Long> r7 = r6.iterator();
    L22:
        if (r7.hasNext() == false) goto L15;
        Long r8 = r7.next();
        if (r8.longValue() < 900000000) goto L28;
        if (r8.longValue() <= 900099999) goto L22;
    L28:
        if ((r8.longValue() & (-1)) < 65535) goto L22;
        r3.add(r8);
        goto L22
    L32:
        if (r3.size() > 0) goto L35;
        wO(r1, new ArrayList(0));
        return;
    L35:
        GetUserStatusReq r9 = new GetUserStatusReq.Builder().uids(r3).from_type(1L).build();
        com.yy.base.logger.m.l("OnlineService", "sendtime" + Long.valueOf(System.currentTimeMillis()), new Object[0]);
        com.yy.hiyo.proto.r.o().G(new IKXDOnlineProto.Builder().header(new Header.Builder().sname("ikxd_online_d").code(0L).back_ground(Boolean.valueOf(g.t ^ true)).lang(SystemUtils.g()).build()).uri(Uri.kUriGetUserStatusReq).user_online_status_req(r9).build(), new C2422b(this, r1, new Object[]{3}));
        return;
    L37:
        th = move-exception;
        throw th;
    }

    private void yO(ArrayList<e> r2, String r3, RuntimeException r4) {
        u.W(new c(this, r2, r3, r4));
    }

    public HashMap<Long, Boolean> oy(ArrayList<Long> r7, h r8) {
        if (r7 != null) goto L4;
    L42:
        if (r8 == null) goto L45;
        r8.c("11113", new RuntimeException());
    L45:
        return new HashMap(0);
    L4:
        if (r7.size() < 0) goto L42;
        HashMap<Long, Boolean> r0 = new HashMap(r7.size());
        HashMap<Long, Boolean> r1 = this.a;
        monitor-enter(r1);
        Iterator<Long> r2 = r7.iterator();     // Catch: Throwable -> L39
    L10:
        if (r2.hasNext() == false) goto L21;
        Long r3 = r2.next();     // Catch: Throwable -> L39
        if (r3 != null) goto L16;
        Boolean r4 = Boolean.FALSE;     // Catch: Throwable -> L39
    L14:
        r0.put(r3, r4);     // Catch: Throwable -> L39
        goto L10
    L16:
        if (SystemUtils.r(r3.longValue()) == false) goto L18;
        r4 = Boolean.TRUE;     // Catch: Throwable -> L39
        goto L14
    L18:
        r4 = this.a.get(r3);     // Catch: Throwable -> L39
        if (r4 != null) goto L14;
        r4 = Boolean.FALSE;     // Catch: Throwable -> L39
        goto L14
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L39
        long r5 = System.currentTimeMillis() - this.c;
        ArrayList<e> r6 = this.b;
        monitor-enter(r6);
        this.b.add(new e(this, r7, r8));     // Catch: Throwable -> L36
        monitor-exit(r6);     // Catch: Throwable -> L36
        u.Z(this.d);
        if (r5 <= 1500) goto L29;
    L34:
        u.q(this.d);
    L35:
        return r0;
    L29:
        if (r5 < 0) goto L31;
    L33:
        u.r(this.d, r5);
        goto L35
    L31:
        if (r5 >= (-1500)) goto L33;
    L36:
        th = move-exception;
        throw th;
    L39:
        th = move-exception;
        throw th;
    }
}
