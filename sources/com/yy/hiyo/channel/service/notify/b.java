package com.yy.hiyo.channel.service.notify;

import androidx.annotation.NonNull;
import biz.IMMsgItem;
import biz.IMMsgSection;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.NotifyReceiveMsg;
import net.ihago.channel.srv.mgr.Uri;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> a;
    private ArrayList<h> b;
    private c c;
    private g d;
    private i e;
    private com.yy.hiyo.proto.callback.f f;

    class a implements com.yy.hiyo.channel.service.notify.a.InterfaceC1713a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.service.notify.a.InterfaceC1713a
        public com.yy.hiyo.channel.service.msg.a S() {
            return b.a(this.a).S();
        }

        @Override // com.yy.hiyo.channel.service.notify.a.InterfaceC1713a
        public g a() {
            return b.b(this.a);
        }

        @Override // com.yy.hiyo.channel.service.notify.a.InterfaceC1713a
        public ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> b() {
            ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = new ArrayList();
            if (b.c(this.a) == null) goto L5;
            r0.addAll(b.c(this.a));
        L5:
            return r0;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.notify.b$b, reason: collision with other inner class name */
    class C1714b implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ b a;

        C1714b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull Notify r4) {
            if (ChannelDefine.a == true) goto L9;
            Object[] r0 = new Object[1];
            if (r4 == null) goto L7;
            String r2 = r4.toString();
        L8:
            r0[0] = r2;
            m.b("FTRoomGroupSigNotify", "onNotify:%s!", r0);
            goto L9
        L7:
            r2 = "";
        L9:
            List<Integer> r1 = r4.uris;
            if (r1 != null) goto L12;
            return;
        L12:
            if (r1.size() <= 0) goto L26;
            Iterator<Integer> r3 = r1.iterator();
        L15:
            if (r3.hasNext() == false) goto L27;
            Integer r5 = r3.next();
            if (r5 == null) goto L15;
            b.b(this.a).e(r5, r4);
            goto L15
        L27:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.channel.srv.mgr";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public interface c {
        com.yy.hiyo.channel.service.msg.a S();
    }

    public b(c r2) {
        this.f = new C1714b(this);
        this.c = r2;
        com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r3 = g();
        this.d = new g(r3);
        this.e = new i(r3);
    }

    static /* synthetic */ c a(b r0) {
        return r0.c;
    }

    static /* synthetic */ g b(b r0) {
        return r0.d;
    }

    static /* synthetic */ ArrayList c(b r0) {
        return r0.a;
    }

    private synchronized h f(com.yy.hiyo.channel.base.callback.h r5) {
        monitor-enter(this);
        if (r5 != null) goto L24;
    L22:
        monitor-exit(this);
        return null;
    L24:
        ArrayList<h> r1 = this.b;     // Catch: Throwable -> L19
        if (r1 == null) goto L22;
        if (r1.size() <= 0) goto L22;
        Iterator<h> r2 = this.b.iterator();     // Catch: Throwable -> L19
    L12:
        if (r2.hasNext() == false) goto L17;
        h r3 = r2.next();     // Catch: Throwable -> L19
        if (r3.a() != r5) goto L12;
        monitor-exit(this);
        return r3;
    L17:
        monitor-exit(this);
        return null;
    L19:
        th = move-exception;
        throw th;
    }

    private com.yy.hiyo.channel.service.notify.a.InterfaceC1713a g() {
        return new a(this);
    }

    public static void j(Notify r5, ArrayList<q> r6) {
        List<Integer> r0 = r5.uris;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L53;
        Iterator<Integer> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L54;
        Integer r2 = r1.next();
        if (r2 == null) goto L8;
        if (r2.intValue() != Uri.UriReceiveMsg.getValue()) goto L8;
        NotifyReceiveMsg r3 = r5.receive_msg;
        if (r3 == null) goto L8;
        String r4 = r3.msgid;
        IMMsgItem r7 = r3.msg;
        if (r7 == null) goto L8;
        if (p1.E(r4) == true) goto L8;
        List<IMMsgSection> r8 = r7.sections;
        if (r8 == null) goto L8;
        if (r8.size() <= 0) goto L8;
        com.yy.hiyo.channel.cbase.publicscreen.c r9 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r9 == null) goto L8;
        BaseImMsg r10 = r9.i8().b(r4, r7, null);
        if (r10 == null) goto L8;
        i.H(r5.cid, r10, r6);
        goto L8
    L54:
        return;
    }

    public static ArrayList<q> k(ArrayList<Notify> r2) {
        if (r2 == null) goto L15;
        if (r2.size() <= 0) goto L15;
        ArrayList<q> r0 = new ArrayList(r2.size());
        Iterator<Notify> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        Notify r1 = r3.next();
        if (r1 == null) goto L8;
        j(r1, r0);
        goto L8
    L13:
        return r0;
    L15:
        return new ArrayList();
    }

    public synchronized void d(com.yy.hiyo.channel.base.callback.f r3) {
        monitor-enter(this);
        if (r3 != null) goto L25;
        monitor-exit(this);
        return;
    L25:
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a;     // Catch: Throwable -> L22
        if (r0 != null) goto L9;
        this.a = new ArrayList();     // Catch: Throwable -> L22
    L19:
        this.a.add(new WeakReference(r3));     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L9:
        if (r0 == null) goto L19;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = r0.iterator();     // Catch: Throwable -> L22
    L12:
        if (r1.hasNext() == false) goto L19;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();     // Catch: Throwable -> L22
        if (r2 == null) goto L12;
        if (r2.get() != r3) goto L12;
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    public synchronized void e(com.yy.hiyo.channel.base.callback.h r2) {
        monitor-enter(this);
        if (r2 != null) goto L19;
        monitor-exit(this);
        return;
    L19:
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L10;
        this.b = new ArrayList();     // Catch: Throwable -> L16
    L10:
        if (f(r2) == null) goto L13;
        monitor-exit(this);
        return;
    L13:
        h r0 = new h(r2);     // Catch: Throwable -> L16
        this.b.add(r0);     // Catch: Throwable -> L16
        d(r0);     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public boolean h(String r2, BaseImMsg r3) {
        return this.e.B(r2, r3);
    }

    public void i(String r3, String r4, BaseImMsg r5) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = this.a.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.callback.f r6 = r2.get();
        if (r6 == null) goto L9;
        r6.B(r3, r4, r5);
        goto L9
    L24:
        return;
    }

    public void l() {
        r.o().B(this.f);
    }

    public synchronized void m(com.yy.hiyo.channel.base.callback.f r4) {
        monitor-enter(this);
        if (r4 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a;     // Catch: Throwable -> L19
        if (r0 == null) goto L22;
        if (r0.size() <= 0) goto L22;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = this.a.iterator();     // Catch: Throwable -> L19
    L11:
        if (r1.hasNext() == false) goto L17;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();     // Catch: Throwable -> L19
        if (r2 == null) goto L11;
        if (r2.get() != r4) goto L11;
        this.a.remove(r2);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public synchronized void n(com.yy.hiyo.channel.base.callback.h r2) {
        monitor-enter(this);
        if (r2 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        h r3 = f(r2);     // Catch: Throwable -> L11
        if (r3 == null) goto L9;
        this.b.remove(r3);     // Catch: Throwable -> L11
        m(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void o() {
        r.o().S(this.f);
    }
}
