package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class me extends ne {
    private oe a;
    private DataSetObserver b;
    private FrameLayout c;
    private ListView d;
    private o f;

    class a extends DataSetObserver {
        final /* synthetic */ me a;

        a(me r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            me.a(this.a);
            me r0 = this.a;
            me.a(r0, r0);
        }
    }

    class b implements zb.a {
        final /* synthetic */ q a;
        final /* synthetic */ me b;

        class a implements r.b {
            final /* synthetic */ com.applovin.impl.sdk.k a;
            final /* synthetic */ b b;

            a(b r1, com.applovin.impl.sdk.k r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerUnifiedFlowActivity) r1);
            }

            public void a(MaxDebuggerUnifiedFlowActivity r2) {
                r2.initialize(this.a);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.me$b$b, reason: collision with other inner class name */
        class C0126b implements r.b {
            final /* synthetic */ b a;

            C0126b(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerTcfInfoListActivity) r1);
            }

            public void a(MaxDebuggerTcfInfoListActivity r2) {
                r2.initialize(me.b(this.a.b).t());
            }
        }

        class c implements r.b {
            final /* synthetic */ b a;

            c(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerTcfConsentStatusesListActivity) r1);
            }

            public void a(MaxDebuggerTcfConsentStatusesListActivity r2) {
                r2.initialize(me.b(this.a.b).t());
            }
        }

        class d implements r.b {
            final /* synthetic */ b a;

            d(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerAdUnitsListActivity) r1);
            }

            public void a(MaxDebuggerAdUnitsListActivity r4) {
                r4.initialize(me.b(this.a.b).e(), false, me.b(this.a.b).t());
            }
        }

        class e implements r.b {
            final /* synthetic */ b a;

            e(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerTestLiveNetworkActivity) r1);
            }

            public void a(MaxDebuggerTestLiveNetworkActivity r4) {
                r4.initialize(me.b(this.a.b).j(), me.b(this.a.b).w(), me.b(this.a.b).t());
            }
        }

        class f implements r.b {
            final /* synthetic */ b a;

            f(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerTestModeNetworkActivity) r1);
            }

            public void a(MaxDebuggerTestModeNetworkActivity r3) {
                r3.initialize(me.b(this.a.b).v(), me.b(this.a.b).t());
            }
        }

        class g implements r.b {
            final /* synthetic */ b a;

            g(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerAdUnitsListActivity) r1);
            }

            public void a(MaxDebuggerAdUnitsListActivity r4) {
                r4.initialize(me.b(this.a.b).n(), true, me.b(this.a.b).t());
            }
        }

        class h implements r.b {
            final /* synthetic */ yb a;
            final /* synthetic */ b b;

            h(b r1, yb r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerDetailActivity) r1);
            }

            public void a(MaxDebuggerDetailActivity r2) {
                r2.initialize(((xf) this.a).r());
            }
        }

        b(me r1, q r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r7, yb r8) {
            int r1 = r7.b();
            if (r1 != oe.f.a.ordinal()) goto L6;
        L4:
            zp.a(r8.c(), r8.b(), this.b);
            return;
        L6:
            if (r1 != oe.f.b.ordinal()) goto L29;
            com.applovin.impl.sdk.k r0 = me.b(this.b).t();
            if (r0.t().k() == false) goto L4;
            int r9 = r7.a();
            if (r0.t().e() == g4.a.c) goto L12;
            int r10 = r9 + 1;
            if (r10 != oe.d.g.ordinal()) goto L23;
            if (r0.t().h() == null) goto L20;
            up.a(r0.t().h(), com.applovin.impl.sdk.k.k(), r0);
            return;
        L20:
            zp.a("Missing Privacy Policy URL", "You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", this.b);
            return;
        L23:
            if (r10 != oe.d.h.ordinal()) goto L4;
            if (r0.t().i() == null) goto L82;
            up.a(r0.t().i(), com.applovin.impl.sdk.k.k(), r0);
            return;
        L82:
            return;
        L12:
            if (r9 != oe.d.d.ordinal()) goto L4;
            r.a(this.b, MaxDebuggerUnifiedFlowActivity.class, this.a, new a(this, r0));
            return;
        L29:
            if (r1 != oe.f.c.ordinal()) goto L40;
            if (r7.a() != oe.e.a.ordinal()) goto L36;
            if (StringUtils.isValidString(me.b(this.b).t().m0().k()) == false) goto L4;
            me r11 = this.b;
            q r12 = this.a;
            r.b r2 = new C0126b(this);
            Class r3 = MaxDebuggerTcfInfoListActivity.class;
        L38:
            r.a(r11, r3, r12, r2);
            return;
        L36:
            if (r7.a() != oe.e.b.ordinal()) goto L84;
            r11 = this.b;
            r12 = this.a;
            r2 = new c(this);
            r3 = MaxDebuggerTcfConsentStatusesListActivity.class;
            goto L38
        L84:
            return;
        L40:
            if (r1 != oe.f.d.ordinal()) goto L74;
            if (r7.a() != oe.b.a.ordinal()) goto L49;
            if (me.b(this.b).e().size() <= 0) goto L47;
            me r13 = this.b;
            q r14 = this.a;
            r.b r4 = new d(this);
        L46:
            r.a(r13, MaxDebuggerAdUnitsListActivity.class, r14, r4);
            return;
        L47:
            zp.a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", this.b);
            return;
        L49:
            if (r7.a() != oe.b.b.ordinal()) goto L62;
            if (me.b(this.b).j().size() > 0) goto L57;
            if (me.b(this.b).w().size() > 0) goto L57;
        L55:
            zp.a("Complete Integrations", "Please complete integrations in order to access this.", this.b);
            return;
        L57:
            if (me.b(this.b).t().n0().c() == false) goto L60;
            zp.a("Restart Required", r8.b(), this.b);
            return;
        L60:
            r11 = this.b;
            r12 = this.a;
            r2 = new e(this);
            r3 = MaxDebuggerTestLiveNetworkActivity.class;
            goto L38
        L62:
            if (r7.a() != oe.b.c.ordinal()) goto L71;
            if (me.b(this.b).t().n0().c() == true) goto L68;
            this.b.getSdk().n0().a();
            zp.a("Restart Required", r8.b(), this.b);
            return;
        L68:
            if (me.b(this.b).v().size() <= 0) goto L55;
            r11 = this.b;
            r12 = this.a;
            r2 = new f(this);
            r3 = MaxDebuggerTestModeNetworkActivity.class;
            goto L38
        L71:
            if (r7.a() != oe.b.d.ordinal()) goto L89;
            r13 = this.b;
            r14 = this.a;
            r4 = new g(this);
            goto L46
        L89:
            return;
        L74:
            if (r1 == oe.f.f.ordinal()) goto L78;
            if (r1 == oe.f.g.ordinal()) goto L78;
            return;
        L78:
            if ((r8 instanceof xf) == false) goto L91;
            r.a(this.b, MaxDebuggerDetailActivity.class, this.a, new h(this, r8));
            return;
        }
    }

    public me() {
    }

    private void a() {
        o r0 = this.f;
        if (r0 == null) goto L6;
        r0.b();
        this.c.removeView(this.f);
        this.f = null;
        return;
    }

    private /* synthetic */ void a(Context r3) {
        zp.a(this.a.h(), this.a.g(), r3);
    }

    static /* synthetic */ void a(me r0) {
        r0.a();
    }

    static /* synthetic */ void a(me r0, Context r1) {
        r0.b(r1);
    }

    static /* synthetic */ oe b(me r0) {
        return r0.a;
    }

    private void b() {
        String r0 = this.a.o();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        Intent r1 = new Intent("android.intent.action.SEND");
        r1.setType("text/plain");
        r1.putExtra("android.intent.extra.TEXT", r0);
        r1.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        r1.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        startActivity(Intent.createChooser(r1, null));
    }

    private void b(final Context r3) {
        if (StringUtils.isValidString(this.a.g()) == true) goto L5;
        return;
    L5:
        if (this.a.d() == true) goto L9;
        this.a.b(true);
        runOnUiThread(new wz(this, r3));
        return;
    }

    public static /* synthetic */ void b(me r0, Context r1) {
        r0.a(r1);
    }

    private void c() {
        a();
        o r0 = new o(this, 50, R.attr.progressBarStyleLarge);
        this.f = r0;
        r0.setColor(-3355444);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1, 17);
        this.c.addView(this.f, r1);
        this.c.bringChildToFront(this.f);
        this.f.a();
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        oe r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.t();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setTitle("MAX Mediation Debugger");
        setContentView(com.live.party.R.layout.mediation_debugger_list_view);
        this.c = (FrameLayout) findViewById(R.id.content);
        ListView r3 = (ListView) findViewById(com.live.party.R.id.listView);
        this.d = r3;
        r3.setAdapter(this.a);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu r3) {
        getMenuInflater().inflate(com.live.party.R.menu.mediation_debugger_activity_menu, r3);
        return true;
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        oe r0 = this.a;
        if (r0 == null) goto L6;
        r0.unregisterDataSetObserver(this.b);
        this.a.a(null);
        return;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem r3) {
        if (com.live.party.R.id.action_share != r3.getItemId()) goto L7;
        b();
        return true;
    L7:
        return super.onOptionsItemSelected(r3);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        oe r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.x() == true) goto L9;
        c();
        return;
    }

    public void setListAdapter(oe r3, q r4) {
        oe r0 = this.a;
        if (r0 == null) goto L7;
        DataSetObserver r1 = this.b;
        if (r1 == null) goto L7;
        r0.unregisterDataSetObserver(r1);
    L7:
        this.a = r3;
        this.b = new a(this);
        b(this);
        this.a.registerDataSetObserver(this.b);
        this.a.a(new b(this, r4));
    }
}
