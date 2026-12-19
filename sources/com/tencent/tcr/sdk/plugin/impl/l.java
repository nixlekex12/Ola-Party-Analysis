package com.tencent.tcr.sdk.plugin.impl;

import com.tencent.tcr.sdk.plugin.webrtc.t;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class l implements Runnable {
    public final /* synthetic */ m a;

    public l(m r1) {
        this.a = r1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public void run() {
        m r0 = this.a;
        m.j r1 = r0.t;
        m.j r2 = m.j.d;
        if (r1 != r2) goto L30;
        boolean r3 = com.tencent.component.utils.e.b(com.tencent.tcr.sdk.hide.h.a);
        byte[] r4 = r0.s;
        monitor-enter(r4);
    L25:
        th = move-exception;
        throw th;
    L8:
        if (r0.t != r2) goto L13;
        int r5 = com.tencent.tcr.sdk.plugin.manager.a.e;     // Catch: Throwable -> L25
        if (com.tencent.tcr.sdk.plugin.manager.a.b.a.d == false) goto L13;
        if (r3 == false) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == true) goto L18;
        com.tencent.component.utils.d.a("TcrSessionImpl", "checkReconnect() !condition");     // Catch: Throwable -> L25
        monitor-exit(r4);     // Catch: Throwable -> L25
        return;
    L18:
        r0.t = m.j.e;     // Catch: Throwable -> L25
        monitor-exit(r4);     // Catch: Throwable -> L25
        com.tencent.component.utils.d.g("TcrSessionImpl", "checkReconnect() mState=PENDING_RECONNECT change to RECONNECTING");
        com.tencent.tcr.sdk.plugin.webrtc.l r7 = r0.h;
        r7.getClass();
        Executor r8 = com.tencent.tcr.sdk.plugin.webrtc.l.v;
        r8.execute(new com.tencent.tcr.sdk.plugin.webrtc.i(r7));
        int r9 = t.h;
        t.a.a.d();
        com.tencent.tcr.sdk.plugin.webrtc.l r10 = r0.a(r0);
        r0.h = r10;
        r10.a(r0.q);
        com.tencent.tcr.sdk.plugin.webrtc.l r11 = r0.h;
        boolean r12 = r0.n;
        r11.getClass();
        r8.execute(new com.tencent.tcr.sdk.plugin.webrtc.g(r11, r12, true));
        com.tencent.tcr.sdk.plugin.webrtc.l r13 = r0.h;
        boolean r14 = r0.m;
        r13.getClass();
        r8.execute(new com.tencent.tcr.sdk.plugin.webrtc.h(r13, r14, true));
        c r15 = r0.i;
        r15.c = r0.h;
        r15.a();
        Iterator<b> r16 = r15.a.values().iterator();
    L22:
        if (r16.hasNext() == false) goto L31;
        b r17 = r16.next();
        com.tencent.component.utils.d.g("DataChannelMgr", "createCustomDataChannels() port=" + r17.a);
        r15.c.a(r17.b, r17);
        goto L22
    L31:
        return;
    L13:
        r6 = false;
        goto L14
    }
}
