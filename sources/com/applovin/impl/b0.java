package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallKeywordsActivity;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends ne {
    private z a;
    private com.applovin.impl.sdk.k b;
    private zb c;

    class a extends zb {
        final /* synthetic */ z f;
        final /* synthetic */ b0 g;

        a(b0 r1, Context r2, z r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return this.f.g().size();
        }

        @Override // com.applovin.impl.zb
        protected List c(int r5) {
            ArrayList r0 = new ArrayList();
            a0 r6 = (a0) this.f.g().get(r5);
            r0.add(b0.a(this.g, r6.c()));
            if (r6.b() == null) goto L5;
            r0.add(b0.a(this.g, "AB Test Experiment Name", r6.b()));
        L5:
            lr r7 = r6.d();
            b0 r1 = this.g;
            r0.add(b0.a(r1, "Device ID Targeting", b0.b(r1, r7.a())));
            b0 r2 = this.g;
            r0.add(b0.a(r2, "Device Type Targeting", b0.c(r2, r7.b())));
            if (r7.c() == null) goto L9;
            b0 r3 = this.g;
            r0.add(b0.a(r3, "Gender", b0.a(r3, r7.c())));
        L9:
            if (r7.f() == null) goto L14;
            if (r7.e() == null) goto L14;
            r0.add(b0.a(this.g, "Age", r7.f() + "-" + r7.e()));
        L14:
            if (r7.d() == null) goto L16;
            r0.add(b0.b(this.g, r7.d()));
        L16:
            return r0;
        }

        @Override // com.applovin.impl.zb
        protected int d(int r5) {
            a0 r6 = (a0) this.f.g().get(r5);
            if (r6.b() == null) goto L5;
            int r0 = 1;
        L6:
            int r2 = 2;
            lr r7 = r6.d();
            if (r7.f() == null) goto L12;
            if (r7.e() == null) goto L12;
            r2 = 3;
        L12:
            if (r7.c() == null) goto L15;
            r2 = r2 + 1;
        L15:
            if (r7.d() == null) goto L18;
            r2 = r2 + 1;
        L18:
            return (r0 + 1) + r2;
        L5:
            r0 = 0;
            goto L6
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != b.a.ordinal()) goto L7;
            return new bj("TARGETED WATERFALL FOR CURRENT DEVICE");
        L7:
            if (r2 != b.b.ordinal()) goto L11;
            return new bj("OTHER WATERFALLS");
        L11:
            return new bj("");
        }
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        private static final /* synthetic */ b[] c = null;

        static {
            a = new b("TARGETED_WATERFALL", 0);
            b = new b("OTHER_WATERFALLS", 1);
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

    public b0() {
    }

    static /* synthetic */ yb a(b0 r0, String r1) {
        return r0.c(r1);
    }

    static /* synthetic */ yb a(b0 r0, String r1, String r2) {
        return r0.a(r1, r2);
    }

    private yb a(String r2, String r3) {
        return yb.a(yb.c.g).d(r2).c(r3).a();
    }

    static /* synthetic */ String a(b0 r0, List r1) {
        return r0.a(r1);
    }

    private String a(String r2) {
        if (r2.equals("idfa") == false) goto L7;
        return "IDFA Only";
    L7:
        if (r2.equals("dnt") == false) goto L10;
        return "No IDFA Only";
    L10:
        return "All";
    }

    private String a(List r4) {
        ArrayList r0 = new ArrayList();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L14;
        String r1 = (String) r5.next();
        if (r1.equals("m") == false) goto L10;
        String r2 = "Male";
    L8:
        r0.add(r2);
        goto L4
    L10:
        if (r1.equals("f") == false) goto L12;
        r2 = "Female";
        goto L8
    L12:
        r2 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L8
    L14:
        return lt.a(", ", r0);
    }

    private /* synthetic */ void a(final com.applovin.impl.sdk.k r2, final z r3, final hb r4, yb r5) {
        if (r4.a() != 0) goto L7;
        q r6 = r2.e();
        r.b r0 = new nt(r3, r4, r2);
        Class r7 = MaxDebuggerAdUnitDetailActivity.class;
    L5:
        r.a(this, r7, r6, r0);
        return;
    L7:
        if (r5.k().toString().equals("Keywords") == false) goto L10;
        r6 = r2.e();
        r0 = new ot(r3, r4, r2);
        r7 = MaxDebuggerWaterfallKeywordsActivity.class;
        goto L5
    }

    private static /* synthetic */ void a(z r1, hb r2, com.applovin.impl.sdk.k r3, MaxDebuggerAdUnitDetailActivity r4) {
        r4.initialize(r1, (a0) r1.g().get(r2.b()), null, r3);
    }

    private static /* synthetic */ void a(z r0, hb r1, com.applovin.impl.sdk.k r2, MaxDebuggerWaterfallKeywordsActivity r3) {
        a0 r4 = (a0) r0.g().get(r1.b());
        List r5 = r4.d().d();
        r3.initialize(r4.c(), r5, r2);
    }

    static /* synthetic */ yb b(b0 r0, List r1) {
        return r0.b(r1);
    }

    private yb b(List r4) {
        return yb.a(yb.c.f).d("Keywords").a(StringUtils.createSpannedString(r4.size() + " keyword group(s)", -7829368, 14)).a(this).a(true).a();
    }

    static /* synthetic */ String b(b0 r0, String r1) {
        return r0.a(r1);
    }

    private String b(String r2) {
        if (r2.equals("phone") == false) goto L7;
        return "Phones";
    L7:
        if (r2.equals("tablet") == false) goto L10;
        return "Tablets";
    L10:
        return "All";
    }

    public static /* synthetic */ void b(z r0, hb r1, com.applovin.impl.sdk.k r2, MaxDebuggerWaterfallKeywordsActivity r3) {
        a(r0, r1, r2, r3);
    }

    private yb c(String r5) {
        return yb.a(yb.c.g).b(StringUtils.createSpannedString(r5, -16777216, 18, 1)).a(this).a(true).a();
    }

    static /* synthetic */ String c(b0 r0, String r1) {
        return r0.b(r1);
    }

    public static /* synthetic */ void c(b0 r0, com.applovin.impl.sdk.k r1, z r2, hb r3, yb r4) {
        r0.a(r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(z r0, hb r1, com.applovin.impl.sdk.k r2, MaxDebuggerAdUnitDetailActivity r3) {
        a(r0, r1, r2, r3);
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.b;
    }

    public void initialize(final z r3, final com.applovin.impl.sdk.k r4) {
        this.a = r3;
        this.b = r4;
        a r0 = new a(this, this, r3);
        this.c = r0;
        r0.a(new mt(this, r4, r3));
        this.c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle(this.a.d());
        ListView r3 = (ListView) findViewById(R.id.listView);
        r3.setAdapter(this.c);
        r3.setDividerHeight(0);
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        zb r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(null);
        return;
    }
}
