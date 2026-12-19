package com.xiaomi.push;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class br implements ce {
    public static boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f216a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bt f217a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bv f218a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f219a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f220a;
    private a b;

    class a implements bx, cf {
        final /* synthetic */ br a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f221a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f222a;

        a(br r1, boolean r2) {
            this.a = r1;
            this.f222a = r2;
            if (r2 == false) goto L5;
            String r3 = " RCV ";
        L6:
            this.f221a = r3;
            return;
        L5:
            r3 = " Sent ";
            goto L6
        }

        @Override // com.xiaomi.push.bx
        public void a(bi r6) {
            if (br.a == false) goto L5;
            StringBuilder r0 = new StringBuilder();
            r0.append("[Slim] ");
            r0.append(br.m388a(this.a).format(new Date()));
            r0.append(this.f221a);
            String r1 = r6.toString();
        L6:
            r0.append(r1);
            com.xiaomi.channel.commonutils.logger.b.c(r0.toString());
            if (r6 != null) goto L9;
            return;
        L9:
            if (r6.a() != 99999) goto L34;
            String r2 = r6.m371a();
            bi r3 = null;
            if (this.f222a == false) goto L13;
        L21:
            if (r3 == null) goto L35;
            Iterator<Map.Entry<bx, bt.a>> r7 = br.m387a(this.a).m393a().entrySet().iterator();
        L24:
            if (r7.hasNext() == false) goto L36;
            Map.Entry<bx, bt.a> r4 = r7.next();
            if (br.a(this.a) == r4.getKey()) goto L24;
            r4.getValue().a(r3);
            goto L24
        L36:
            return;
        L35:
            return;
        L13:
            if ("BIND".equals(r2) == false) goto L16;
            com.xiaomi.channel.commonutils.logger.b.m189a("build binded result for loopback.");
            au.d r5 = new au.d();
            r5.a(true);
            r5.c("login success.");
            r5.b("success");
            r5.a("success");
            bi r8 = new bi();
            r8.a(r5.m549a(), null);
            r8.a(2);
            r8.a(99999);
            r8.a("BIND", null);
            r8.a(r6.e());
            r8.b(null);
            r8.c(r6.g());
            r3 = r8;
            goto L21
        L16:
            if ("UBND".equals(r2) == true) goto L21;
            if ("SECMSG".equals(r2) == false) goto L21;
            bi r9 = new bi();
            r9.a(99999);
            r9.a("SECMSG", null);
            r9.c(r6.g());
            r9.a(r6.e());
            r9.a(r6.m373a());
            r9.b(r6.f());
            r9.a(r6.m376a(com.xiaomi.push.service.az.a().a(String.valueOf(99999), r6.g()).h), null);
            r3 = r9;
            goto L21
        L34:
            return;
        L5:
            r0 = new StringBuilder();
            r0.append("[Slim] ");
            r0.append(br.m388a(this.a).format(new Date()));
            r0.append(this.f221a);
            r0.append(" Blob [");
            r0.append(r6.m371a());
            r0.append(",");
            r0.append(r6.a());
            r0.append(",");
            r0.append(com.xiaomi.push.service.aw.a(r6.e()));
            r1 = "]";
            goto L6
        }

        @Override // com.xiaomi.push.bx
        public void a(cj r4) {
            if (br.a == false) goto L5;
            StringBuilder r0 = new StringBuilder();
            r0.append("[Slim] ");
            r0.append(br.m388a(this.a).format(new Date()));
            r0.append(this.f221a);
            r0.append(" PKT ");
            String r5 = r4.mo427a();
        L6:
            r0.append(r5);
            com.xiaomi.channel.commonutils.logger.b.c(r0.toString());
            return;
        L5:
            r0 = new StringBuilder();
            r0.append("[Slim] ");
            r0.append(br.m388a(this.a).format(new Date()));
            r0.append(this.f221a);
            r0.append(" PKT [");
            r0.append(r4.k());
            r0.append(",");
            r0.append(r4.j());
            r5 = "]";
            goto L6
        }

        @Override // com.xiaomi.push.cf
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean mo389a(cj r1) {
            return true;
        }
    }

    static {
    }

    public br(bt r3) {
        this.f220a = new SimpleDateFormat("hh:mm:ss aaa");
        this.f216a = null;
        this.b = null;
        this.f218a = null;
        this.f219a = "[Slim] ";
        this.f217a = r3;
        a();
    }

    static /* synthetic */ a a(br r0) {
        return r0.f216a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ bt m387a(br r0) {
        return r0.f217a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ SimpleDateFormat m388a(br r0) {
        return r0.f220a;
    }

    private void a() {
        this.f216a = new a(this, true);
        this.b = new a(this, false);
        bt r0 = this.f217a;
        a r1 = this.f216a;
        r0.a(r1, r1);
        bt r2 = this.f217a;
        a r3 = this.b;
        r2.b(r3, r3);
        this.f218a = new bs(this);
    }
}
