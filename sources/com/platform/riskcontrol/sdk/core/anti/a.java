package com.platform.riskcontrol.sdk.core.anti;

import android.content.Context;
import android.os.Build;
import com.dw.android.itna.DwItna;
import com.google.protobuf.ByteString;
import com.platform.riskcontrol.sdk.core.anti.network.f;
import com.platform.riskcontrol.sdk.core.anti.network.g;
import com.platform.riskcontrol.sdk.core.anti.network.h;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHw;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHw;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwResponse;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeRspHw;
import com.platform.riskcontrol.sdk.core.e;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private String a;
    private String b;
    private final String c;
    private final String d;
    private String e;
    private Context f;
    private boolean g;
    private volatile String h;
    private d i;
    private com.platform.riskcontrol.sdk.core.report.a j;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.a$a, reason: collision with other inner class name */
    class C0601a implements f<PcidGetSdkCodeRspHw> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ a e;

        C0601a(a r1, long r2, String r4, String r5, int r6) {
            this.e = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public void a(int r16, String r17, String r18, long r19) {
            this.e.q("pcid_getcode", r19, r16, r17, false);
            a.b(this.e, this.a, "pcid_getcode", r16, r17, r18);
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public /* bridge */ /* synthetic */ void b(int r1, String r2, PcidGetSdkCodeRspHw r3, long r4) {
            c(r1, r2, r3, r4);
        }

        public void c(int r8, String r9, PcidGetSdkCodeRspHw r10, long r11) {
            this.e.q("pcid_getcode", r11, r8, r9, true);
            ByteString r12 = r10.getCode();
            a r0 = this.e;
            long r1 = this.a;
            String r3 = this.b;
            String r4 = this.c;
            if (r12 != null) goto L5;
            byte[] r13 = "".getBytes();
        L6:
            a.a(r0, r1, r3, r4, r13, this.d);
            return;
        L5:
            r13 = r12.toByteArray();
            goto L6
        }
    }

    class b implements f<AntiGetPcidProxyHwResponse> {
        final /* synthetic */ long a;
        final /* synthetic */ a b;

        b(a r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public void a(int r16, String r17, String r18, long r19) {
            this.b.q("pcid_report", r19, r16, r17, false);
            a.b(this.b, this.a, "pcid_report", r16, r17, r18);
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public /* bridge */ /* synthetic */ void b(int r1, String r2, AntiGetPcidProxyHwResponse r3, long r4) {
            c(r1, r2, r3, r4);
        }

        public void c(int r18, String r19, AntiGetPcidProxyHwResponse r20, long r21) {
            com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> doPcidTask AntiGetPcidProxyHwResponse Success size" + r20.getPcid().size());
            ByteString r1 = r20.getPcid();
            if (r1.isEmpty() == true) goto L5;
            a.d(this.b, r1);
            this.b.q("pcid_report", r21, 21010, r19, true);
            return;
        L5:
            this.b.q("pcid_report", r21, 21011, r19, true);
        }
    }

    class c implements f<AntiGetSdkCodeRspHw> {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ byte[] d;
        final /* synthetic */ int e;
        final /* synthetic */ String f;
        final /* synthetic */ a g;

        /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.a$c$a, reason: collision with other inner class name */
        class C0602a implements f<AntiVerifySdkResultRspHw> {
            final /* synthetic */ c a;

            C0602a(c r1) {
                this.a = r1;
            }

            @Override // com.platform.riskcontrol.sdk.core.anti.network.f
            public void a(int r9, String r10, String r11, long r12) {
                com.platform.riskcontrol.sdk.core.utils.d.c("AntiFraud", "<Anti> FullVerifyRequest code" + r9, new Object[0]);
                this.a.g.q("full_verify", r12, r9, r10, false);
                c r13 = this.a;
                a.b(r13.g, r13.b, "full_verify", r9, r10, r11);
            }

            @Override // com.platform.riskcontrol.sdk.core.anti.network.f
            public /* bridge */ /* synthetic */ void b(int r1, String r2, AntiVerifySdkResultRspHw r3, long r4) {
                c(r1, r2, r3, r4);
            }

            public void c(int r8, String r9, AntiVerifySdkResultRspHw r10, long r11) {
                com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> FullVerifyRequest:" + r10.getRes() + ", code" + r8);
                if (r10.getRes() != 1) goto L12;
                int r12 = 21012;
                ByteString r13 = r10.getPcid();
                if (r13 != null) goto L7;
            L9:
                r12 = 21014;
            L10:
                int r4 = r12;
            L15:
                this.a.g.q("full_verify", r11, r4, r9, true);
                return;
            L7:
                if (r13.isEmpty() == true) goto L9;
                com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> FullVerifyRequest pcid:" + r13.toString());
                a.d(this.a.g, r13);
                goto L10
            L12:
                if (r10.getRes() != 2) goto L14;
                r4 = 21013;
                goto L15
            L14:
                r4 = 21019;
                goto L15
            }
        }

        c(a r1, int r2, long r3, String r5, byte[] r6, int r7, String r8) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public void a(int r16, String r17, String r18, long r19) {
            this.g.q("full_getcode", r19, r16, r17, false);
            a.b(this.g, this.b, "full_getcode", r16, r17, r18);
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.network.f
        public /* bridge */ /* synthetic */ void b(int r1, String r2, AntiGetSdkCodeRspHw r3, long r4) {
            c(r1, r2, r3, r4);
        }

        public void c(int r19, String r20, AntiGetSdkCodeRspHw r21, long r22) {
            this.g.q("full_getcode", r22, r19, r20, true);
            ByteString r1 = r21.getCode();
            long r4 = System.currentTimeMillis();
            Context r2 = a.e(this.g);
            if (r1 != null) goto L5;
            byte[] r3 = "".getBytes();
        L6:
            byte[] r15 = DwItna.c(r2, r3, a.f(this.g), 0, this.a);
            a.g(this.g, this.b, "full_runcode");
            if (r15 != null) goto L9;
        L13:
            int r5 = DwItna.d();
            if (r5 != 0) goto L16;
        L19:
            a r6 = this.g;
            int r7 = 21001;
            boolean r8 = false;
            String r9 = "full_runcode";
            String r10 = "run code error";
        L20:
            r6.q(r9, r4, r7, r10, r8);
            return;
        L16:
            if (r5 == 2) goto L19;
            r6 = this.g;
            r7 = 21002;
            r8 = false;
            r9 = "full_runcode";
            r10 = "load so error";
            goto L20
        L9:
            if (r15.length == 0) goto L13;
            this.g.q("full_runcode", r4, 21000, "run code success", true);
            new com.platform.riskcontrol.sdk.core.anti.network.d(a.f(this.g), a.i(this.g), this.c, a.j(this.g), a.k(this.g), a.c(this.g), r15, this.d, this.e).l(a.h(this.g)).a(this.b, this.f, new C0602a(this));
            return;
        L5:
            r3 = r1.toByteArray();
            goto L6
        }
    }

    public interface d {
        void a(String r1);
    }

    public a(Context r2, com.platform.riskcontrol.sdk.core.report.a r3, e r4) {
        this.a = "0";
        this.b = "0";
        this.a = r4.m();
        this.b = r4.p();
        Context r5 = r2.getApplicationContext();
        this.f = r5;
        this.e = com.platform.riskcontrol.sdk.core.utils.a.a(r5);
        this.j = r3;
        this.c = r4.r();
        this.d = r4.q();
        DwItna.e(r4.v());
    }

    static /* synthetic */ void a(a r0, long r1, String r3, String r4, byte[] r5, int r6) {
        r0.n(r1, r3, r4, r5, r6);
    }

    static /* synthetic */ void b(a r0, long r1, String r3, int r4, String r5, String r6) {
        r0.p(r1, r3, r4, r5, r6);
    }

    static /* synthetic */ String c(a r0) {
        return r0.d;
    }

    static /* synthetic */ void d(a r0, ByteString r1) {
        r0.u(r1);
    }

    static /* synthetic */ Context e(a r0) {
        return r0.f;
    }

    static /* synthetic */ String f(a r0) {
        return r0.a;
    }

    static /* synthetic */ void g(a r0, long r1, String r3) {
        r0.l(r1, r3);
    }

    static /* synthetic */ boolean h(a r0) {
        return r0.g;
    }

    static /* synthetic */ String i(a r0) {
        return r0.b;
    }

    static /* synthetic */ String j(a r0) {
        return r0.e;
    }

    static /* synthetic */ String k(a r0) {
        return r0.c;
    }

    private void l(long r11, String r13) {
        String r0 = DwItna.x4();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L9;
        p(r11, r13, 21001, "fin:" + Build.FINGERPRINT + ";err:" + r0, "");
        return;
    }

    private void n(long r19, String r21, String r22, byte[] r23, int r24) {
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> do antiexec");
        long r2 = System.currentTimeMillis();
        Context r1 = this.f;
        if (r23 != null) goto L5;
        byte[] r4 = "".getBytes();
    L6:
        byte[] r15 = DwItna.c(r1, r4, this.a, 0, r24);
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "reason=" + DwItna.d());
        l(r19, "pcid_runcode");
        if (r15 != null) goto L9;
    L13:
        int r0 = DwItna.d();
        if (r0 != 0) goto L16;
    L19:
        int r5 = 21001;
        boolean r6 = false;
        String r3 = "pcid_runcode";
        String r7 = "run code error";
    L20:
        q(r3, r2, r5, r7, r6);
        return;
    L16:
        if (r0 == 2) goto L19;
        r5 = 21002;
        r6 = false;
        r3 = "pcid_runcode";
        r7 = "load so error";
        goto L20
    L9:
        if (r15.length == 0) goto L13;
        q("pcid_runcode", r2, 21000, "run code success", true);
        new g(this.a, this.b, r22, this.e, this.c, this.d, r15).l(this.g).a(r19, r21, new b(this, r19));
        return;
    L5:
        r4 = r23;
        goto L6
    }

    private void p(long r6, String r8, int r9, String r10, String r11) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.isEmpty() == true) goto L23;
        if (r11 != null) goto L8;
    L10:
        com.platform.riskcontrol.sdk.core.utils.d.c("AntiFraud", "e:" + r10, new Object[0]);
        com.platform.riskcontrol.sdk.core.report.b r12 = new com.platform.riskcontrol.sdk.core.report.b();     // Catch: Exception -> L17
        r12.a(this.a);     // Catch: Exception -> L17
        r12.n(String.valueOf(r6));     // Catch: Exception -> L17
        r12.b(com.platform.riskcontrol.sdk.core.report.c.a.a);     // Catch: Exception -> L17
        r12.c(this.e);     // Catch: Exception -> L17
        r12.f(Locale.getDefault().getLanguage());     // Catch: Exception -> L17
        r12.j("riskcontrol");     // Catch: Exception -> L17
        r12.o("1.6.1-intl");     // Catch: Exception -> L17
        r12.k("1.6.1-intl");     // Catch: Exception -> L17
        r12.m(Build.BRAND);     // Catch: Exception -> L17
        r12.l(Build.MODEL);     // Catch: Exception -> L17
        r12.g(Build.VERSION.RELEASE);     // Catch: Exception -> L17
        if (this.h != null) goto L14;
        String r7 = "";
    L15:
        r12.i(r7);     // Catch: Exception -> L17
        r12.e(r8);     // Catch: Exception -> L17
        r12.d(String.valueOf(r9));     // Catch: Exception -> L17
        r12.h(r10);     // Catch: Exception -> L17
        this.j.b("yyantisdkhw", r12.p());     // Catch: Exception -> L17
        return;
    L14:
        r7 = this.h;     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.platform.riskcontrol.sdk.core.utils.d.c("AntiFraud", "e:" + e.getMessage(), new Object[0]);
        return;
    L8:
        if (r11.isEmpty() == true) goto L10;
        r10 = "traceId:" + r11 + ";" + r10;
        goto L10
    }

    private void u(ByteString r3) {
        DwItna.b(this.f, r3.toByteArray());     // Catch: Exception -> L8
        this.h = com.platform.riskcontrol.sdk.core.anti.c.c(this.f);     // Catch: Exception -> L8
        d r4 = this.i;     // Catch: Exception -> L8
        if (r4 == null) goto L6;
        r4.a(this.h);     // Catch: Exception -> L8
    L6:
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> updatePcid > " + this.h);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> updatePcid() error!!");
        e.printStackTrace();
    }

    public boolean m(String r14, String r15, long r16, byte[] r18, int r19, int r20) {
        if (r14 != null) goto L5;
    L9:
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> no anti bizName for run anticodeHw");
        return false;
    L5:
        if (r14.isEmpty() == true) goto L9;
        new com.platform.riskcontrol.sdk.core.anti.network.c(this.a, this.b, r15, this.e, this.c, this.d).l(this.g).a(r16, r14, new c(this, r20, r16, r15, r18, r19, r14));
        return true;
    }

    @Nullable
    public String o() {
        if (this.h != null) goto L6;
        this.h = com.platform.riskcontrol.sdk.core.anti.c.c(this.f);
    L6:
        return this.h;
    }

    public void q(String r7, long r8, int r10, String r11, boolean r12) {
        if (this.j == null) goto L5;
        long r3 = System.currentTimeMillis() - r8;
        String r2 = com.platform.riskcontrol.sdk.core.report.c.c().d(r7);
        this.j.d(com.platform.riskcontrol.sdk.core.report.c.b.a, r2, r3, String.valueOf(r10));
        return;
    L5:
        com.platform.riskcontrol.sdk.core.utils.d.c("AntiFraud", "iReporter = null, can not report!", new Object[0]);
    }

    public void r(d r1) {
        this.i = r1;
    }

    public void s(boolean r1) {
        this.g = r1;
    }

    public boolean t(long r10, String r12, String r13, int r14) {
        if (r12 != null) goto L5;
    L9:
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "no anti_hw bizName for check anticode");
        return false;
    L5:
        if (r12.isEmpty() == true) goto L9;
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiFraud", "<Anti> syncPcid " + r12);
        new h(this.a, this.b, r13, this.e, this.c, this.d).l(this.g).a(r10, r12, new C0601a(this, r10, r12, r13, r14));
        return true;
    }
}
