package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class az {
    private static az a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f699a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f700a;

    public interface a {
        void a();
    }

    public static class b {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Context f701a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f702a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Messenger f703a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService.c f704a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService f705a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final C0704b f706a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        c f707a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public j f708a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f709a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final CopyOnWriteArrayList<a> f710a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f711a;
        c b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f712b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f713b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        public interface a {
            void a(c r1, c r2, int r3);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.az$b$b, reason: collision with other inner class name */
        class C0704b extends XMPushService.j {
            final /* synthetic */ b a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            String f714a;
            int b;

            /* JADX INFO: renamed from: b, reason: collision with other field name */
            String f715b;
            int c;

            public C0704b(b r1) {
                this.a = r1;
                super(0);
            }

            public XMPushService.j a(int r1, int r2, String r3, String r4) {
                this.b = r1;
                this.c = r2;
                this.f715b = r4;
                this.f714a = r3;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* JADX INFO: renamed from: a */
            public void mo422a() {
                if (b.a(this.a, this.b, this.c, this.f715b) == false) goto L5;
                b.a(this.a, this.b, this.c, this.f714a, this.f715b);
                return;
            L5:
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + this.a.g);
            }
        }

        class c implements IBinder.DeathRecipient {
            final Messenger a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            final b f716a;
            final /* synthetic */ b b;

            c(b r1, b r2, Messenger r3) {
                this.b = r1;
                this.f716a = r2;
                this.a = r3;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f716a.g);
                b.m657a(this.b).a(new bb(this, 0), 0);
                if ("9".equals(this.f716a.g) == true) goto L5;
                return;
            L5:
                if ("com.xiaomi.xmsf".equals(b.m657a(this.b).getPackageName()) == false) goto L9;
                b.m657a(this.b).a(new bc(this, 0), 60000);
                return;
            }
        }

        public b() {
            this.f707a = c.a;
            this.f710a = new CopyOnWriteArrayList();
            this.b = null;
            this.f713b = false;
            this.f704a = new XMPushService.c(this);
            this.f702a = null;
            this.f706a = new C0704b(this);
        }

        public b(XMPushService r3) {
            this.f707a = c.a;
            this.f710a = new CopyOnWriteArrayList();
            this.b = null;
            this.f713b = false;
            this.f704a = new XMPushService.c(this);
            this.f702a = null;
            this.f706a = new C0704b(this);
            this.f705a = r3;
            a(new ba(this));
        }

        static /* synthetic */ XMPushService.c a(b r0) {
            return r0.f704a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        static /* synthetic */ XMPushService m657a(b r0) {
            return r0.f705a;
        }

        public static String a(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return "";
        L5:
            int r0 = r3.lastIndexOf("/");
            if (r0 != (-1)) goto L8;
            return "";
        L8:
            return r3.substring(r0 + 1);
        }

        private void a(int r10, int r11, String r12, String r13) {
            c r0 = this.f707a;
            this.b = r0;
            if (r10 != 2) goto L6;
            this.f708a.a(this.f701a, this, r11);
            return;
        L6:
            if (r10 != 3) goto L9;
            this.f708a.a(this.f701a, this, r13, r12);
            return;
        L9:
            if (r10 == 1) goto L11;
            return;
        L11:
            if (r0 != c.c) goto L13;
            boolean r6 = true;
        L14:
            if (r6 == false) goto L16;
        L18:
            if (r6 == false) goto L23;
            this.a = 0;
            if (this.f703a == null) goto L23;
            this.f703a.send(Message.obtain(null, 16, this.f705a.f631a));     // Catch: RemoteException -> L25
        L23:
            this.f708a.a(this.f705a, this, r6, r11, r12);
            return;
        L16:
            if ("wait".equals(r13) == false) goto L18;
            this.a++;
            goto L23
        L13:
            r6 = false;
            goto L14
        }

        static /* synthetic */ void a(b r0, int r1, int r2, String r3, String r4) {
            r0.a(r1, r2, r3, r4);
        }

        private boolean a(int r3, int r4, String r5) {
            c r6 = this.b;
            if (r6 == null) goto L18;
            boolean r7 = this.f713b;
            if (r7 == false) goto L18;
            if (r6 != this.f707a) goto L13;
            StringBuilder r8 = new StringBuilder();
            String r9 = " status recovered, don't notify client:";
        L10:
            r8.append(r9);
            r8.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(r8.toString());
            return false;
        L13:
            if (this.f703a == null) goto L17;
            if (r7 == false) goto L17;
            com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
            return true;
        L17:
            r8 = new StringBuilder();
            r9 = "peer died, ignore notify ";
        L18:
            return true;
        }

        static /* synthetic */ boolean a(b r0, int r1, int r2, String r3) {
            return r0.a(r1, r2, r3);
        }

        private boolean b(int r5, int r6, String r7) {
            if (r5 == 1) goto L14;
            if (r5 == 2) goto L12;
            if (r5 == 3) goto L10;
            return false;
        L10:
            return !"wait".equals(r7);
        L12:
            return this.f705a.m615d();
        L14:
            if (this.f707a != c.c) goto L17;
            return false;
        L17:
            if (this.f705a.m615d() == true) goto L20;
            return false;
        L20:
            if (r6 != 21) goto L22;
        L27:
            return false;
        L22:
            if (r6 == 7) goto L24;
        L26:
            return true;
        L24:
            if ("wait".equals(r7) == false) goto L26;
            goto L26
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.a + 1) * 15))) * 1000;
        }

        public String a(int r2) {
            if (r2 != 1) goto L5;
            return "OPEN";
        L5:
            if (r2 != 2) goto L7;
            return "CLOSE";
        L7:
            if (r2 == 3) goto L10;
            return "unknown";
        L10:
            return "KICK";
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m658a() {
            Messenger r0 = this.f703a;     // Catch: Exception -> L9
            if (r0 == null) goto L7;
            if (this.f702a == null) goto L7;
            r0.getBinder().unlinkToDeath(this.f702a, 0);     // Catch: Exception -> L9
        L7:
            this.b = null;
        }

        void a(Messenger r4) {
            m658a();
            if (r4 == null) goto L5;
            this.f703a = r4;     // Catch: Exception -> L7
            this.f713b = true;     // Catch: Exception -> L7
            this.f702a = new c(this, this, r4);     // Catch: Exception -> L7
            r4.getBinder().linkToDeath(this.f702a, 0);     // Catch: Exception -> L7
        L10:
            return;
        L5:
            com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);     // Catch: Exception -> L7
        L7:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
            this.f703a = null;
            this.f713b = false;
        }

        public void a(a r2) {
            this.f710a.add(r2);
        }

        public void a(c r5, int r6, int r7, String r8, String r9) {
            Iterator<a> r0 = this.f710a.iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            a r1 = r0.next();
            if (r1 == null) goto L4;
            r1.a(this.f707a, r5, r7);
            goto L4
        L8:
            c r2 = this.f707a;
            int r3 = 0;
            if (r2 == r5) goto L12;
            com.xiaomi.channel.commonutils.logger.b.m189a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", new Object[]{r2, r5, a(r6), bd.a(r7), r8, r9, this.g}));
            this.f707a = r5;
        L12:
            if (this.f708a != null) goto L16;
            com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
            return;
        L16:
            if (r5 != c.b) goto L19;
            return;
        L19:
            if (this.b == null) goto L28;
            boolean r4 = this.f713b;
            if (r4 == false) goto L28;
            if (this.f703a == null) goto L27;
            if (r4 == false) goto L27;
            r3 = 1000;
        L27:
            r3 = 10100;
        L28:
            this.f705a.b(this.f706a);
            if (b(r6, r7, r9) == false) goto L31;
            a(r6, r7, r8, r9);
            return;
        L31:
            this.f705a.a(this.f706a.a(r6, r7, r8, r9), r3);
        }
    }

    public static final enum c extends Enum<c> {
        public static final c a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private static final /* synthetic */ c[] f717a = null;
        public static final c b = null;
        public static final c c = null;

        static {
            c r0 = new c("unbind", 0);
            a = r0;
            c r1 = new c("binding", 1);
            b = r1;
            c r3 = new c("binded", 2);
            c = r3;
            f717a = new c[]{r0, r1, r3};
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) f717a.clone();
        }
    }

    private az() {
        this.f700a = new ConcurrentHashMap();
        this.f699a = new ArrayList();
    }

    public static synchronized az a() {
        monitor-enter(az.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new az();     // Catch: Throwable -> L10
    L7:
        az r1 = a;     // Catch: Throwable -> L10
        monitor-exit(az.class);
        return r1;
    }

    private String a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        int r0 = r3.indexOf("@");
        if (r0 > 0) goto L9;
        return r3;
    L9:
        return r3.substring(0, r0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m650a() {
        monitor-enter(this);
        int r0 = this.f700a.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized b a(String r2, String r3) {
        monitor-enter(this);
        HashMap<String, b> r4 = this.f700a.get(r2);     // Catch: Throwable -> L11
        if (r4 == null) goto L6;
        b r5 = r4.get(a(r3));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L6:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m651a() {
        monitor-enter(this);
        ArrayList<b> r0 = new ArrayList();     // Catch: Throwable -> L10
        Iterator<HashMap<String, b>> r1 = this.f700a.values().iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L8;
        r0.addAll(r1.next().values());     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m652a(String r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f700a.containsKey(r2) == true) goto L8;
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r3;
    L8:
        Collection<b> r4 = ((HashMap) this.f700a.get(r2).clone()).values();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m653a(String r6) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L15
        Iterator<HashMap<String, b>> r1 = this.f700a.values().iterator();     // Catch: Throwable -> L15
    L5:
        if (r1.hasNext() == false) goto L13;
        Iterator<b> r2 = r1.next().values().iterator();     // Catch: Throwable -> L15
    L8:
        if (r2.hasNext() == false) goto L5;
        b r3 = r2.next();     // Catch: Throwable -> L15
        if (r6.equals(r3.f709a) == false) goto L8;
        r0.add(r3.g);     // Catch: Throwable -> L15
        goto L8
    L13:
        monitor-exit(this);
        return r0;
    L15:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m654a() {
        monitor-enter(this);
        Iterator<b> r0 = m651a().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().m658a();     // Catch: Throwable -> L10
        goto L5
    L7:
        this.f700a.clear();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void a(Context r9) {
        monitor-enter(this);
        Iterator<HashMap<String, b>> r10 = this.f700a.values().iterator();     // Catch: Throwable -> L13
    L5:
        if (r10.hasNext() == false) goto L11;
        Iterator<b> r0 = r10.next().values().iterator();     // Catch: Throwable -> L13
    L8:
        if (r0.hasNext() == false) goto L5;
        r0.next().a(c.a, 1, 3, null, null);     // Catch: Throwable -> L13
        goto L8
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void a(Context r9, int r10) {
        monitor-enter(this);
        Iterator<HashMap<String, b>> r11 = this.f700a.values().iterator();     // Catch: Throwable -> L13
    L5:
        if (r11.hasNext() == false) goto L11;
        Iterator<b> r0 = r11.next().values().iterator();     // Catch: Throwable -> L13
    L8:
        if (r0.hasNext() == false) goto L5;
        r0.next().a(c.a, 2, r10, null, null);     // Catch: Throwable -> L13
        goto L8
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void a(a r2) {
        monitor-enter(this);
        this.f699a.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(b r4) {
        monitor-enter(this);
        HashMap<String, b> r0 = this.f700a.get(r4.g);     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
        r0 = new HashMap();     // Catch: Throwable -> L13
        this.f700a.put(r4.g, r0);     // Catch: Throwable -> L13
    L6:
        r0.put(a(r4.f712b), r4);     // Catch: Throwable -> L13
        com.xiaomi.channel.commonutils.logger.b.m189a("add active client. " + r4.f709a);     // Catch: Throwable -> L13
        Iterator<a> r5 = this.f699a.iterator();     // Catch: Throwable -> L13
    L7:
        if (r5.hasNext() == false) goto L11;
        r5.next().a();     // Catch: Throwable -> L13
        goto L7
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m655a(String r4) {
        monitor-enter(this);
        HashMap<String, b> r0 = this.f700a.get(r4);     // Catch: Throwable -> L17
        if (r0 == null) goto L10;
        Iterator<b> r1 = r0.values().iterator();     // Catch: Throwable -> L17
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next().m658a();     // Catch: Throwable -> L17
        goto L7
    L9:
        r0.clear();     // Catch: Throwable -> L17
        this.f700a.remove(r4);     // Catch: Throwable -> L17
    L10:
        Iterator<a> r5 = this.f699a.iterator();     // Catch: Throwable -> L17
    L11:
        if (r5.hasNext() == false) goto L15;
        r5.next().a();     // Catch: Throwable -> L17
        goto L11
    L15:
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m656a(String r3, String r4) {
        monitor-enter(this);
        HashMap<String, b> r0 = this.f700a.get(r3);     // Catch: Throwable -> L18
        if (r0 == null) goto L11;
        b r1 = r0.get(a(r4));     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        r1.m658a();     // Catch: Throwable -> L18
    L8:
        r0.remove(a(r4));     // Catch: Throwable -> L18
        if (r0.isEmpty() == false) goto L11;
        this.f700a.remove(r3);     // Catch: Throwable -> L18
    L11:
        Iterator<a> r5 = this.f699a.iterator();     // Catch: Throwable -> L18
    L12:
        if (r5.hasNext() == false) goto L16;
        r5.next().a();     // Catch: Throwable -> L18
        goto L12
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized void b() {
        monitor-enter(this);
        this.f699a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
