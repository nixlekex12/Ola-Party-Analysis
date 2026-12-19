package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class qn extends ne {
    private com.applovin.impl.sdk.k a;
    private zb b;
    private final List c;
    private final List d;
    private final List f;
    private final List g;
    private final List h;

    class a extends zb {
        final /* synthetic */ qn f;

        a(qn r1, Context r2) {
            this.f = r1;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return e.values().length;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r2) {
            if (r2 != e.a.ordinal()) goto L7;
            return qn.a(this.f);
        L7:
            return qn.b(this.f);
        }

        @Override // com.applovin.impl.zb
        protected int d(int r2) {
            if (r2 != e.a.ordinal()) goto L7;
            return d.values().length;
        L7:
            return c.values().length;
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != e.a.ordinal()) goto L7;
            return new bj("IAB TCF Parameters");
        L7:
            return new bj("CMP CONFIGURATION");
        }
    }

    class b implements zb.a {
        final /* synthetic */ rn a;
        final /* synthetic */ com.applovin.impl.sdk.k b;
        final /* synthetic */ qn c;

        class a implements r.b {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            a(b r1, String r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerTcfStringActivity) r1);
            }

            public void a(MaxDebuggerTcfStringActivity r4) {
                r4.initialize(this.a, this.b, this.c.b);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qn$b$b, reason: collision with other inner class name */
        class C0137b implements r.b {
            final /* synthetic */ b a;

            C0137b(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerCmpNetworksListActivity) r1);
            }

            public void a(MaxDebuggerCmpNetworksListActivity r9) {
                r9.initialize(qn.c(this.a.c), qn.d(this.a.c), qn.e(this.a.c), qn.f(this.a.c), qn.g(this.a.c), this.a.b);
            }
        }

        b(qn r1, rn r2, com.applovin.impl.sdk.k r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r4, yb r5) {
            int r0 = r4.b();
            int r1 = e.a.ordinal();
            int r6 = r4.a();
            if (r0 != r1) goto L10;
            if (r6 != d.b.ordinal()) goto L7;
            String r7 = qj.s.a();
            String r8 = this.a.k();
        L8:
            r.a(this.c, MaxDebuggerTcfStringActivity.class, this.b.e(), new a(this, r7, r8));
            return;
        L7:
            r7 = qj.t.a();
            r8 = this.a.c();
            goto L8
        L10:
            if (r6 != c.d.ordinal()) goto L12;
            r.a(this.c, MaxDebuggerCmpNetworksListActivity.class, this.b.e(), new C0137b(this));
            return;
        L12:
            zp.a(r5.c(), r5.b(), this.c);
        }
    }

    private static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        public static final c d = null;
        private static final /* synthetic */ c[] f = null;

        static {
            a = new c("CMP_SDK_ID", 0);
            b = new c("CMP_SDK_VERSION", 1);
            c = new c("INSTRUCTIONS", 2);
            d = new c("CONFIGURED_NETWORKS", 3);
            f = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c, d};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) f.clone();
        }
    }

    private static final enum d extends Enum {
        public static final d a = null;
        public static final d b = null;
        public static final d c = null;
        private static final /* synthetic */ d[] d = null;

        static {
            a = new d("GDPR_APPLIES", 0);
            b = new d("TC_STRING", 1);
            c = new d("AC_STRING", 2);
            d = a();
        }

        private d(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b, c};
        }

        public static d valueOf(String r1) {
            return (d) Enum.valueOf(d.class, r1);
        }

        public static d[] values() {
            return (d[]) d.clone();
        }
    }

    private static final enum e extends Enum {
        public static final e a = null;
        public static final e b = null;
        private static final /* synthetic */ e[] c = null;

        static {
            a = new e("IAB_TCF_PARAMETERS", 0);
            b = new e("CMP_CONFIGURATION", 1);
            c = a();
        }

        private e(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ e[] a() {
            return new e[]{a, b};
        }

        public static e valueOf(String r1) {
            return (e) Enum.valueOf(e.class, r1);
        }

        public static e[] values() {
            return (e[]) c.clone();
        }
    }

    public qn() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    private yb a(String r2, Integer r3) {
        yb.b r4 = yb.a(yb.c.g).d(r2);
        if (r3 == null) goto L5;
        String r0 = r3.toString();
    L6:
        yb.b r5 = r4.c(r0);
        if (r3 == null) goto L9;
        int r6 = -16777216;
    L11:
        return r5.c(r6).a();
    L9:
        r6 = -65536;
        goto L11
    L5:
        r0 = "No value set";
        goto L6
    }

    private yb a(String r5, String r6, boolean r7) {
        boolean r0 = StringUtils.isValidString(r6);
        if (r0 == true) goto L5;
    L7:
        yb.b r8 = yb.a(yb.c.f).d(r5);
        if (r0 == true) goto L11;
        r6 = "No value set";
    L11:
        yb.b r9 = r8.c(r6);
        if (r7 == false) goto L14;
        int r10 = -65536;
    L15:
        yb.b r11 = r9.c(r10).a(r0);
        if (r0 == false) goto L19;
        r11.a(this);
    L19:
        return r11.a();
    L14:
        r10 = -16777216;
        goto L15
    L5:
        if (r6.length() <= 35) goto L7;
        r6 = r6.substring(0, 35) + "...";
        goto L7
    }

    private List a() {
        ArrayList r0 = new ArrayList(c.values().length);
        int r1 = this.f.size() + this.g.size();
        r0.add(b());
        r0.add(a(qj.q.a(), this.a.m0().f()));
        r0.add(yb.a(yb.c.f).d("To check which networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").a());
        yb.b r2 = yb.a(yb.c.g).d("Configured CMP Networks");
        if (r1 <= 0) goto L5;
        String r3 = "Missing " + r1 + " network(s)";
    L6:
        yb.b r4 = r2.c(r3);
        if (r1 <= 0) goto L9;
        int r5 = -65536;
    L10:
        r0.add(r4.c(r5).a(this).a(true).a());
        return r0;
    L9:
        r5 = -16777216;
        goto L10
    L5:
        r3 = "";
        goto L6
    }

    static /* synthetic */ List a(qn r0) {
        return r0.c();
    }

    private void a(sn r4, List r5) {
        if (r4.d() == null) goto L10;
        Iterator r0 = r5.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        sn r1 = (sn) r0.next();
        if (r4.d().equals(r1.d()) == false) goto L6;
        return;
    L10:
        r5.add(r4);
    }

    private void a(List r5) {
        boolean r0 = this.a.m0().b();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L20;
        sn r1 = (sn) r6.next();
        if (r1.f() == sn.a.a) goto L8;
        if (r1.f() != sn.a.b) goto L19;
        if (r0 == false) goto L19;
        if (Boolean.TRUE.equals(r1.a()) == false) goto L18;
        List r2 = this.d;
    L11:
        a(r1, r2);
        goto L4
    L18:
        r2 = this.g;
    L19:
        this.h.add(r1);
        goto L4
    L8:
        if (Boolean.TRUE.equals(r1.a()) == false) goto L10;
        r2 = this.c;
        goto L11
    L10:
        r2 = this.f;
        goto L11
    }

    private yb b() {
        String r0 = qj.p.a();
        Integer r1 = this.a.m0().e();
        if (StringUtils.isValidString(this.a.m0().d()) == false) goto L5;
        yb.b r2 = yb.a(yb.c.g);
    L6:
        r2.d(r0);
        if (r1 == null) goto L9;
        String r3 = r1.toString();
    L10:
        r2.c(r3);
        if (r1 == null) goto L13;
        int r4 = -16777216;
    L14:
        r2.c(r4);
        return r2.a();
    L13:
        r4 = -65536;
        goto L14
    L9:
        r3 = "No value set";
        goto L10
    L5:
        yb.b r5 = yb.a(yb.c.f).b("Unknown CMP SDK ID");
        r2 = r5.a("Your integrated CMP might not be Google-certified. " + ("SharedPreferences value for key " + r0 + " is " + r1 + ".") + "\n\nIf you use Google AdMob or Google Ad Manager, make sure that the integrated CMP is included in the list of Google-certified CMPs at: https://support.google.com/admob/answer/13554116").a(R.drawable.applovin_ic_warning).b(r3.a(R.color.applovin_sdk_warningColor, this)).a(true);
        goto L6
    }

    static /* synthetic */ List b(qn r0) {
        return r0.a();
    }

    private List c() {
        ArrayList r0 = new ArrayList(d.values().length);
        Integer r1 = this.a.m0().g();
        String r2 = this.a.m0().k();
        String r3 = this.a.m0().c();
        r0.add(a(qj.r.a(), r1));
        r0.add(a(qj.s.a(), r2, !un.b(r2)));
        r0.add(a(qj.t.a(), r3, false));
        return r0;
    }

    static /* synthetic */ List c(qn r0) {
        return r0.f;
    }

    static /* synthetic */ List d(qn r0) {
        return r0.g;
    }

    static /* synthetic */ List e(qn r0) {
        return r0.c;
    }

    static /* synthetic */ List f(qn r0) {
        return r0.d;
    }

    static /* synthetic */ List g(qn r0) {
        return r0.h;
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(com.applovin.impl.sdk.k r4) {
        this.a = r4;
        rn r0 = r4.m0();
        a(r0.i());
        a r1 = new a(this, this);
        this.b = r1;
        r1.a(new b(this, r0, r4));
        this.b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.b);
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        zb r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(null);
        return;
    }
}
