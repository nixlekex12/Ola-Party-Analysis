package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.service.at;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d implements AbstractPushManager {
    private static volatile d a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f61a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PushConfiguration f62a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<c, AbstractPushManager> f63a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f64a;

    private d(Context r2) {
        this.f63a = new HashMap();
        this.f61a = r2.getApplicationContext();
    }

    static /* synthetic */ Context a(d r0) {
        return r0.f61a;
    }

    public static d a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(d.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new d(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(d.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private void a() {
        PushConfiguration r0 = this.f62a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getOpenHmsPush() == false) goto L8;
        StringBuilder r2 = new StringBuilder();
        r2.append("ASSEMBLE_PUSH : ");
        r2.append(" HW user switch : " + this.f62a.getOpenHmsPush() + " HW online switch : " + g.m239a(this.f61a, c.a) + " HW isSupport : " + y.a.equals(l.a(this.f61a)));
        com.xiaomi.channel.commonutils.logger.b.m189a(r2.toString());
    L8:
        if (this.f62a.getOpenHmsPush() == false) goto L17;
        Context r1 = this.f61a;
        c r3 = c.a;
        if (g.m239a(r1, r3) == false) goto L17;
        if (y.a.equals(l.a(this.f61a)) == false) goto L17;
        if (m233a(r3) == true) goto L16;
        a(r3, ac.a(this.f61a, r3));
    L16:
        com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
    L23:
        if (this.f62a.getOpenFCMPush() == false) goto L26;
        StringBuilder r4 = new StringBuilder();
        r4.append("ASSEMBLE_PUSH : ");
        r4.append(" FCM user switch : " + this.f62a.getOpenFCMPush() + " FCM online switch : " + g.m239a(this.f61a, c.b) + " FCM isSupport : " + l.m243a(this.f61a));
        com.xiaomi.channel.commonutils.logger.b.m189a(r4.toString());
    L26:
        if (this.f62a.getOpenFCMPush() == false) goto L35;
        Context r5 = this.f61a;
        c r6 = c.b;
        if (g.m239a(r5, r6) == false) goto L35;
        if (l.m243a(this.f61a) == false) goto L35;
        if (m233a(r6) == true) goto L34;
        a(r6, ac.a(this.f61a, r6));
    L34:
        FCMPushHelper.saveSenderId(this.f61a, this.f62a.getFCMSenderId());
        com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
    L41:
        if (this.f62a.getOpenCOSPush() == false) goto L44;
        StringBuilder r7 = new StringBuilder();
        r7.append("ASSEMBLE_PUSH : ");
        r7.append(" COS user switch : " + this.f62a.getOpenCOSPush() + " COS online switch : " + g.m239a(this.f61a, c.c) + " COS isSupport : " + l.b(this.f61a));
        com.xiaomi.channel.commonutils.logger.b.m189a(r7.toString());
    L44:
        if (this.f62a.getOpenCOSPush() == false) goto L50;
        Context r8 = this.f61a;
        c r9 = c.c;
        if (g.m239a(r8, r9) == false) goto L50;
        if (l.b(this.f61a) == false) goto L50;
        a(r9, ac.a(this.f61a, r9));
    L56:
        if (this.f62a.getOpenFTOSPush() == false) goto L62;
        Context r10 = this.f61a;
        c r11 = c.d;
        if (g.m239a(r10, r11) == false) goto L62;
        if (l.c(this.f61a) == false) goto L62;
        a(r11, ac.a(this.f61a, r11));
        return;
    L62:
        c r12 = c.d;
        if (m233a(r12) == false) goto L70;
        AbstractPushManager r13 = a(r12);
        if (r13 == null) goto L71;
        m232a(r12);
        r13.unregister();
        return;
    L71:
        return;
    L70:
        return;
    L50:
        c r14 = c.c;
        if (m233a(r14) == false) goto L56;
        AbstractPushManager r15 = a(r14);
        if (r15 == null) goto L56;
        m232a(r14);
        r15.unregister();
    L35:
        c r16 = c.b;
        if (m233a(r16) == false) goto L41;
        AbstractPushManager r17 = a(r16);
        if (r17 == null) goto L41;
        m232a(r16);
        r17.unregister();
    L17:
        c r18 = c.a;
        if (m233a(r18) == false) goto L23;
        AbstractPushManager r19 = a(r18);
        if (r19 == null) goto L23;
        m232a(r18);
        r19.unregister();
        goto L23
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ boolean m231a(d r0) {
        return r0.f64a;
    }

    static /* synthetic */ boolean a(d r0, boolean r1) {
        r0.f64a = r1;
        return r1;
    }

    public AbstractPushManager a(c r2) {
        return this.f63a.get(r2);
    }

    public void a(PushConfiguration r4) {
        this.f62a = r4;
        this.f64a = true;
        if (r4.getOpenHmsPush() == false) goto L5;
    L10:
        at.a(this.f61a).a(new e(this, 101, "assemblePush"));
        return;
    L5:
        if (this.f62a.getOpenFCMPush() == true) goto L10;
        if (this.f62a.getOpenCOSPush() == true) goto L10;
        if (this.f62a.getOpenFTOSPush() == true) goto L10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m232a(c r2) {
        this.f63a.remove(r2);
    }

    public void a(c r2, AbstractPushManager r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.f63a.containsKey(r2) == false) goto L6;
        this.f63a.remove(r2);
    L6:
        this.f63a.put(r2, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m233a(c r2) {
        return this.f63a.containsKey(r2);
    }

    public boolean b(c r3) {
        int r4 = f.a[r3.ordinal()];
        boolean r1 = false;
        if (r4 != 1) goto L5;
        PushConfiguration r5 = this.f62a;
        if (r5 != null) goto L23;
        return false;
    L23:
        return r5.getOpenHmsPush();
    L5:
        if (r4 != 2) goto L7;
        PushConfiguration r6 = this.f62a;
        if (r6 != null) goto L27;
        return false;
    L27:
        return r6.getOpenFCMPush();
    L7:
        if (r4 != 3) goto L9;
        PushConfiguration r7 = this.f62a;
        if (r7 == null) goto L14;
        r1 = r7.getOpenCOSPush();
    L14:
        PushConfiguration r8 = this.f62a;
        if (r8 != null) goto L25;
        return r1;
    L25:
        return r8.getOpenFTOSPush();
    L9:
        if (r4 == 4) goto L14;
        return false;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : assemble push register");
        if (this.f63a.size() > 0) goto L6;
        a();
    L6:
        if (this.f63a.size() <= 0) goto L20;
        Iterator<AbstractPushManager> r0 = this.f63a.values().iterator();
    L9:
        if (r0.hasNext() == false) goto L13;
        AbstractPushManager r1 = r0.next();
        if (r1 == null) goto L9;
        r1.register();
        goto L9
    L13:
        g.m235a(this.f61a);
        return;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : assemble push unregister");
        Iterator<AbstractPushManager> r0 = this.f63a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        AbstractPushManager r1 = r0.next();
        if (r1 == null) goto L4;
        r1.unregister();
        goto L4
    L8:
        this.f63a.clear();
    }
}
