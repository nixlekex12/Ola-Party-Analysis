package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.cx;

/* JADX INFO: loaded from: classes4.dex */
public class ax {
    private XMPushService a;

    ax(XMPushService r1) {
        this.a = r1;
    }

    private void a(com.xiaomi.push.cg r4) {
        String r5 = r4.c();
        if (TextUtils.isEmpty(r5) == true) goto L10;
        String[] r6 = r5.split(";");
        com.xiaomi.push.ag r0 = com.xiaomi.push.ak.a().a(com.xiaomi.push.bu.a(), false);
        if (r0 != null) goto L7;
        return;
    L7:
        if (r6.length <= 0) goto L12;
        r0.a(r6);
        this.a.a(20, null);
        this.a.a(true);
        return;
    L12:
        return;
    }

    private void b(com.xiaomi.push.cj r10) {
        String r0 = r10.l();
        String r1 = r10.k();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L11;
        az.b r2 = az.a().a(r1, r0);
        if (r2 == null) goto L12;
        cx.a(this.a, r2.f709a, cx.a(r10.mo427a()), true, true, System.currentTimeMillis());
        return;
    L12:
        return;
    }

    private void c(com.xiaomi.push.bi r10) {
        String r0 = r10.g();
        String r1 = Integer.toString(r10.a());
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L11;
        az.b r2 = az.a().a(r1, r0);
        if (r2 == null) goto L12;
        cx.a(this.a, r2.f709a, r10.c(), true, true, System.currentTimeMillis());
        return;
    L12:
        return;
    }

    public void a(com.xiaomi.push.bi r4) {
        if (5 == r4.a()) goto L10;
        c(r4);
    L10:
        b(r4);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + r4.a() + " cmd = " + r4.m371a() + " packetid = " + r4.e() + " failure ", e);
    }

    public void a(com.xiaomi.push.cj r10) {
        if ("5".equals(r10.k()) == true) goto L5;
        b(r10);
    L5:
        String r0 = r10.k();
        if (TextUtils.isEmpty(r0) == false) goto L9;
        r0 = "1";
        r10.l("1");
    L9:
        if (r0.equals("0") == false) goto L12;
        com.xiaomi.channel.commonutils.logger.b.m189a("Received wrong packet with chid = 0 : " + r10.mo427a());
    L12:
        if ((r10 instanceof com.xiaomi.push.ch) == false) goto L23;
        com.xiaomi.push.cg r1 = r10.a("kick");
        if (r1 == null) goto L30;
        String r11 = r10.l();
        String r8 = r1.a("type");
        String r7 = r1.a("reason");
        com.xiaomi.channel.commonutils.logger.b.m189a("kicked by server, chid=" + r0 + " res=" + az.b.a(r11) + " type=" + r8 + " reason=" + r7);
        if ("wait".equals(r8) == false) goto L20;
        az.b r3 = az.a().a(r0, r11);
        if (r3 == null) goto L32;
        this.a.a(r3);
        r3.a(az.c.a, 3, 0, r7, r8);
        return;
    L32:
        return;
    L20:
        this.a.a(r0, r11, 3, r7, r8);
        az.a().m656a(r0, r11);
        return;
    L30:
        this.a.m611b().a(this.a, r0, r10);
        return;
    L23:
        if ((r10 instanceof com.xiaomi.push.ci) == false) goto L30;
        com.xiaomi.push.ci r2 = (com.xiaomi.push.ci) r10;
        if ("redir".equals(r2.b()) == false) goto L30;
        com.xiaomi.push.cg r12 = r2.a("hosts");
        if (r12 == null) goto L34;
        a(r12);
        return;
    }

    public void b(com.xiaomi.push.bi r13) {
        String r0 = r13.m371a();
        if (r13.a() == 0) goto L43;
        String r1 = Integer.toString(r13.a());
        if ("SECMSG".equals(r13.m371a()) == false) goto L13;
        if (r13.m374a() == true) goto L9;
        this.a.m611b().a(this.a, r1, r13);
        return;
    L9:
        StringBuilder r2 = new StringBuilder();
        r2.append("Recv SECMSG errCode = ");
        r2.append(r13.b());
        r2.append(" errStr = ");
        String r14 = r13.m378c();
    L10:
        r2.append(r14);
        String r15 = r2.toString();
    L11:
        com.xiaomi.channel.commonutils.logger.b.m189a(r15);
        return;
    L13:
        if ("BIND".equals(r0) == false) goto L35;
        com.xiaomi.push.au.d r3 = com.xiaomi.push.au.d.a(r13.m375a());
        String r4 = r13.g();
        az.b r6 = az.a().a(r1, r4);
        if (r6 != null) goto L18;
        return;
    L18:
        if (r3.m310a() == false) goto L20;
        com.xiaomi.channel.commonutils.logger.b.m189a("SMACK: channel bind succeeded, chid=" + r13.a());
        r6.a(az.c.c, 1, 0, null, null);
        return;
    L20:
        String r11 = r3.m309a();
        if ("auth".equals(r11) == false) goto L27;
        if ("invalid-sig".equals(r3.m311b()) == false) goto L25;
        com.xiaomi.channel.commonutils.logger.b.m189a("SMACK: bind error invalid-sig token = " + r6.c + " sec = " + r6.h);
    L25:
        az.c r7 = az.c.a;
        int r8 = 1;
        int r9 = 5;
    L29:
        r6.a(r7, r8, r9, r3.m311b(), r11);
        az.a().m656a(r1, r4);
    L33:
        r15 = "SMACK: channel bind failed, chid=" + r1 + " reason=" + r3.m311b();
        goto L11
    L27:
        if ("cancel".equals(r11) == false) goto L31;
        r7 = az.c.a;
        r8 = 1;
        r9 = 7;
        goto L29
    L31:
        if ("wait".equals(r11) == false) goto L33;
        this.a.a(r6);
        r6.a(az.c.a, 1, 7, r3.m311b(), r11);
        goto L33
    L35:
        if ("KICK".equals(r0) == false) goto L78;
        com.xiaomi.push.au.g r5 = com.xiaomi.push.au.g.a(r13.m375a());
        String r16 = r13.g();
        String r10 = r5.m331a();
        String r12 = r5.m333b();
        com.xiaomi.channel.commonutils.logger.b.m189a("kicked by server, chid=" + r1 + " res= " + az.b.a(r16) + " type=" + r10 + " reason=" + r12);
        if ("wait".equals(r10) == false) goto L41;
        az.b r17 = az.a().a(r1, r16);
        if (r17 == null) goto L79;
        this.a.a(r17);
        r17.a(az.c.a, 3, 0, r12, r10);
        return;
    L79:
        return;
    L41:
        this.a.a(r1, r16, 3, r12, r10);
        az.a().m656a(r1, r16);
        return;
    L78:
        return;
    L43:
        if ("PING".equals(r0) == false) goto L59;
        byte[] r18 = r13.m375a();
        if (r18 == null) goto L52;
        if (r18.length <= 0) goto L52;
        com.xiaomi.push.au.j r19 = com.xiaomi.push.au.j.a(r18);
        if (r19.m344b() == false) goto L52;
        bn.a().a(r19.m342a());
    L52:
        if ("com.xiaomi.xmsf".equals(this.a.getPackageName()) == true) goto L55;
        this.a.m608a();
    L55:
        if ("1".equals(r13.e()) == false) goto L57;
        com.xiaomi.channel.commonutils.logger.b.m189a("received a server ping");
    L57:
        this.a.m612b();
        return;
    L59:
        if ("SYNC".equals(r0) == false) goto L73;
        if ("CONF".equals(r13.m377b()) == false) goto L64;
        bn.a().a(com.xiaomi.push.au.b.a(r13.m375a()));
        return;
    L64:
        if (TextUtils.equals("U", r13.m377b()) == false) goto L67;
        com.xiaomi.push.bi r20 = new com.xiaomi.push.bi();
        r20.a(0);
        r20.a(r13.m371a(), "UCA");
        r20.a(r13.e());
        XMPushService r110 = this.a;
        r110.a(new bl(r110, r20));
        return;
    L67:
        if (TextUtils.equals("P", r13.m377b()) == false) goto L85;
        com.xiaomi.push.au.i r21 = com.xiaomi.push.au.i.a(r13.m375a());
        com.xiaomi.push.bi r22 = new com.xiaomi.push.bi();
        r22.a(0);
        r22.a(r13.m371a(), "PCA");
        r22.a(r13.e());
        com.xiaomi.push.au.i r23 = new com.xiaomi.push.au.i();
        if (r21.m340a() == false) goto L71;
        r23.a(r21.m339a());
    L71:
        r22.a(r23.m549a(), null);
        XMPushService r24 = this.a;
        r24.a(new bl(r24, r22));
        r2 = new StringBuilder();
        r2.append("ACK msgP: id = ");
        r14 = r13.e();
        goto L10
    L85:
        return;
    L73:
        if ("NOTIFY".equals(r13.m371a()) == false) goto L86;
        com.xiaomi.push.au.h r111 = com.xiaomi.push.au.h.a(r13.m375a());
        r2 = new StringBuilder();
        r2.append("notify by server err = ");
        r2.append(r111.c());
        r2.append(" desc = ");
        r14 = r111.m336a();
        goto L10
    }
}
