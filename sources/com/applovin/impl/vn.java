package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.sdk.utils.StringUtils;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class vn extends ne {
    private com.applovin.impl.sdk.k a;
    private List b;
    private List c;
    private zb d;
    private List f;
    private List g;
    private ListView h;

    class a extends zb {
        final /* synthetic */ vn f;

        a(vn r1, Context r2) {
            this.f = r1;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected yb a() {
            return new yb.b(yb.c.c).d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return c.c.ordinal();
        }

        @Override // com.applovin.impl.zb
        protected List c(int r2) {
            if (r2 != c.a.ordinal()) goto L7;
            return vn.a(this.f);
        L7:
            return vn.b(this.f);
        }

        @Override // com.applovin.impl.zb
        protected int d(int r2) {
            if (r2 != c.a.ordinal()) goto L7;
            List r3 = vn.a(this.f);
        L6:
            return r3.size();
        L7:
            r3 = vn.b(this.f);
            goto L6
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != c.a.ordinal()) goto L7;
            return new bj("BIDDERS");
        L7:
            return new bj("WATERFALL");
        }
    }

    class b extends xf {
        final /* synthetic */ ec p;
        final /* synthetic */ vn q;

        b(vn r1, fe r2, Context r3, ec r4) {
            this.q = r1;
            this.p = r4;
            super(r2, r3);
        }

        @Override // com.applovin.impl.xf, com.applovin.impl.yb
        public int d() {
            if (vn.c(this.q).n0().b() != null) goto L5;
            return 0;
        L5:
            if (vn.c(this.q).n0().b().equals(this.p.b()) == false) goto L10;
            return R.drawable.applovin_ic_check_mark_borderless;
        L10:
            return 0;
        }

        @Override // com.applovin.impl.xf, com.applovin.impl.yb
        public int e() {
            if (vn.c(this.q).n0().b() == null) goto L9;
            if (vn.c(this.q).n0().b().equals(this.p.b()) == false) goto L9;
            return -16776961;
        L9:
            return super.e();
        }

        @Override // com.applovin.impl.yb
        public SpannedString k() {
            if (o() == false) goto L5;
            int r0 = -16777216;
        L7:
            return StringUtils.createSpannedString(this.p.a(), r0, 18, 1);
        L5:
            r0 = -7829368;
            goto L7
        }
    }

    static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        private static final /* synthetic */ c[] d = null;

        static {
            a = new c("BIDDERS", 0);
            b = new c("WATERFALL", 1);
            c = new c("COUNT", 2);
            d = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) d.clone();
        }
    }

    public vn() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    private ec a(hb r3) {
        if (r3.b() != c.a.ordinal()) goto L7;
        List r0 = this.b;
    L6:
        return (ec) r0.get(r3.a());
    L7:
        r0 = this.c;
        goto L6
    }

    static /* synthetic */ List a(vn r0) {
        return r0.f;
    }

    private List a(List r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ec r1 = (ec) r6.next();
        r0.add(new b(this, r1.d(), this, r1));
        goto L4
    L6:
        return r0;
    }

    private /* synthetic */ void a(com.applovin.impl.sdk.k r1, hb r2, yb r3) {
        List r4 = a(r2).b();
        boolean r5 = r4.equals(r1.n0().b());
        xn r6 = r1.n0();
        if (r5 == false) goto L5;
        r4 = null;
    L5:
        r6.a(r4);
        this.d.notifyDataSetChanged();
    }

    public static /* synthetic */ void a(vn r0, com.applovin.impl.sdk.k r1, hb r2, yb r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ List b(vn r0) {
        return r0.g;
    }

    static /* synthetic */ com.applovin.impl.sdk.k c(vn r0) {
        return r0.a;
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<ec> r1, List<ec> r2, final com.applovin.impl.sdk.k r3) {
        this.a = r3;
        this.b = r1;
        this.c = r2;
        this.f = a(r1);
        this.g = a(r2);
        a r4 = new a(this, this);
        this.d = r4;
        r4.a(new r80(this, r3));
        this.d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setTitle("Select Live Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView r3 = (ListView) findViewById(R.id.listView);
        this.h = r3;
        r3.setAdapter(this.d);
    }

    @Override // com.applovin.impl.ne, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r1) {
        this.f = a(this.b);
        this.g = a(this.c);
        this.d.c();
    }
}
