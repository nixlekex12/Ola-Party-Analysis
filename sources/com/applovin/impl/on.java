package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class on extends ne {
    private com.applovin.impl.sdk.k a;
    private zb b;

    class a extends zb {
        final /* synthetic */ ArrayList f;
        final /* synthetic */ ArrayList g;
        final /* synthetic */ boolean h;
        final /* synthetic */ on i;

        a(on r1, Context r2, ArrayList r3, ArrayList r4, boolean r5) {
            this.i = r1;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return b.values().length;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r2) {
            if (r2 != b.a.ordinal()) goto L7;
            return this.f;
        L7:
            return this.g;
        }

        @Override // com.applovin.impl.zb
        protected int d(int r2) {
            if (r2 != b.a.ordinal()) goto L7;
            ArrayList r3 = this.f;
        L6:
            return r3.size();
        L7:
            r3 = this.g;
            goto L6
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != b.a.ordinal()) goto L7;
            return new bj("TCF VENDORS (TC STRING)");
        L7:
            if (this.h == false) goto L9;
            String r0 = "ATP NETWORKS (AC STRING)";
        L11:
            return new bj(r0);
        L9:
            r0 = "APPLOVIN PRIVACY SETTING";
            goto L11
        }
    }

    private static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        private static final /* synthetic */ b[] c = null;

        static {
            a = new b("TC_NETWORKS", 0);
            b = new b("AC_NETWORKS", 1);
            c = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) c.clone();
        }
    }

    public on() {
    }

    private yb a(String r2, String r3) {
        return yb.a().d(r2).c(r3).a();
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(com.applovin.impl.sdk.k r9) {
        this.a = r9;
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        String r0 = y3.b().a(this);
        boolean r5 = r9.m0().b();
        if (r5 == true) goto L5;
        r4.add(a("Has User Consent", r0));
    L5:
        Iterator r10 = r9.m0().i().iterator();
    L7:
        if (r10.hasNext() == false) goto L21;
        sn r1 = (sn) r10.next();
        Boolean r2 = r1.a();
        if (r2 != null) goto L11;
        if (r5 == false) goto L7;
        if (r1.f() != sn.a.b) goto L7;
        yb r6 = a(r1.b(), r0);
    L20:
        r4.add(r6);
        goto L7
    L11:
        if (r1.f() == sn.a.a) goto L12;
        if (r1.f() != sn.a.b) goto L7;
        r6 = a(r1.b(), String.valueOf(r2));
        goto L20
    L12:
        r3.add(a(r1.b(), String.valueOf(r2)));
        goto L7
    L21:
        a r11 = new a(this, this, r3, r4, r5);
        this.b = r11;
        r11.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Network Consent Statuses");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.b);
    }
}
