package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l3 extends ne {
    private com.applovin.impl.sdk.k a;
    private zb b;

    class a extends zb {
        final /* synthetic */ List f;
        final /* synthetic */ List g;
        final /* synthetic */ List h;
        final /* synthetic */ List i;
        final /* synthetic */ List j;
        final /* synthetic */ l3 k;

        a(l3 r1, Context r2, List r3, List r4, List r5, List r6, List r7) {
            this.k = r1;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            this.i = r6;
            this.j = r7;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return c.values().length;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r5) {
            boolean r1 = true;
            if (r5 != c.a.ordinal()) goto L6;
            List r6 = this.f;
        L16:
            ArrayList r0 = new ArrayList(r6.size());
            Iterator r7 = r6.iterator();
        L18:
            if (r7.hasNext() == false) goto L20;
            sn r2 = (sn) r7.next();
            r0.add(l3.a(this.k, r2, r1));
            goto L18
        L20:
            return r0;
        L6:
            if (r5 != c.b.ordinal()) goto L9;
            r6 = this.g;
            goto L16
        L9:
            if (r5 != c.c.ordinal()) goto L13;
            r6 = this.h;
        L11:
            r1 = false;
            goto L16
        L13:
            if (r5 != c.d.ordinal()) goto L15;
            r6 = this.i;
            goto L11
        L15:
            r6 = this.j;
            goto L11
        }

        @Override // com.applovin.impl.zb
        protected int d(int r2) {
            if (r2 != c.a.ordinal()) goto L8;
            List r3 = this.f;
        L6:
            return r3.size();
        L8:
            if (r2 != c.b.ordinal()) goto L11;
            r3 = this.g;
            goto L6
        L11:
            if (r2 != c.c.ordinal()) goto L14;
            r3 = this.h;
            goto L6
        L14:
            if (r2 != c.d.ordinal()) goto L16;
            r3 = this.i;
            goto L6
        L16:
            r3 = this.j;
            goto L6
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != c.a.ordinal()) goto L7;
            return new bj("MISSING TCF VENDORS (TC STRING)");
        L7:
            if (r2 != c.b.ordinal()) goto L11;
            return new bj("MISSING ATP NETWORKS (AC STRING)");
        L11:
            if (r2 != c.c.ordinal()) goto L15;
            return new bj("LISTED TCF VENDORS (TC STRING)");
        L15:
            if (r2 != c.d.ordinal()) goto L19;
            return new bj("LISTED ATP NETWORKS (AC STRING)");
        L19:
            return new bj("NON-CONFIGURABLE NETWORKS");
        }
    }

    class b implements zb.a {
        final /* synthetic */ l3 a;

        b(l3 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r2, yb r3) {
            zp.a(r3.c(), r3.b(), this.a);
        }
    }

    private static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        public static final c d = null;
        public static final c f = null;
        private static final /* synthetic */ c[] g = null;

        static {
            a = new c("MISSING_TC_NETWORKS", 0);
            b = new c("MISSING_AC_NETWORKS", 1);
            c = new c("LISTED_TC_NETWORKS", 2);
            d = new c("LISTED_AC_NETWORKS", 3);
            f = new c("OTHER_NETWORKS", 4);
            g = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c, d, f};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) g.clone();
        }
    }

    public l3() {
    }

    static /* synthetic */ yb a(l3 r0, sn r1, boolean r2) {
        return r0.a(r1, r2);
    }

    private yb a(sn r6, boolean r7) {
        yb.b r0 = yb.a();
        boolean r1 = this.a.m0().b();
        sn.a r2 = r6.f();
        sn.a r3 = sn.a.a;
        if (r2 != r3) goto L5;
    L9:
        String r4 = r6.c();
        if (r6.f() != r3) goto L12;
        String r5 = "IAB Vendor ID: ";
    L13:
        yb.b r8 = r0.d(r4);
        if (r7 == false) goto L16;
        int r9 = -65536;
    L17:
        r8.d(r9).b(r4).a(r5 + r6.d()).a(true);
    L19:
        return r0.a();
    L16:
        r9 = -16777216;
        goto L17
    L12:
        r5 = "Google ATP ID: ";
        goto L13
    L5:
        if (r6.f() != sn.a.b) goto L8;
        if (r1 == true) goto L9;
    L8:
        r0.d(r6.b());
        goto L19
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<sn> r9, List<sn> r10, List<sn> r11, List<sn> r12, List<sn> r13, com.applovin.impl.sdk.k r14) {
        this.a = r14;
        a r15 = new a(this, this, r9, r10, r11, r12, r13);
        this.b = r15;
        r15.a(new b(this));
        this.b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.b);
    }
}
