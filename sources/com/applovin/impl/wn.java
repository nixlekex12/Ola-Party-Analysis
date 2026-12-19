package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.sdk.utils.StringUtils;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class wn extends ne {
    private com.applovin.impl.sdk.k a;
    private List b;
    private zb c;
    private List d;
    private ListView f;

    class a extends zb {
        final /* synthetic */ List f;
        final /* synthetic */ wn g;

        a(wn r1, Context r2, List r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected yb a() {
            return new yb.b(yb.c.c).d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return 1;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r1) {
            return wn.a(this.g);
        }

        @Override // com.applovin.impl.zb
        protected int d(int r1) {
            return this.f.size();
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            return new bj("TEST MODE NETWORKS");
        }
    }

    class b implements zb.a {
        final /* synthetic */ List a;
        final /* synthetic */ com.applovin.impl.sdk.k b;
        final /* synthetic */ wn c;

        b(wn r1, List r2, com.applovin.impl.sdk.k r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r1, yb r2) {
            List r3 = Collections.singletonList(((fe) this.a.get(r1.a())).m());
            if (r3.equals(this.b.n0().b()) == false) goto L5;
            this.b.n0().a(null);
        L6:
            wn.b(this.c).notifyDataSetChanged();
            return;
        L5:
            this.b.n0().a(r3);
            goto L6
        }
    }

    class c extends xf {
        final /* synthetic */ fe p;
        final /* synthetic */ wn q;

        c(wn r1, fe r2, Context r3, fe r4) {
            this.q = r1;
            this.p = r4;
            super(r2, r3);
        }

        @Override // com.applovin.impl.xf, com.applovin.impl.yb
        public int d() {
            if (Collections.singletonList(this.p.m()).equals(wn.c(this.q).n0().b()) == false) goto L6;
            return R.drawable.applovin_ic_check_mark_borderless;
        L6:
            return 0;
        }

        @Override // com.applovin.impl.xf, com.applovin.impl.yb
        public int e() {
            if (Collections.singletonList(this.p.m()).equals(wn.c(this.q).n0().b()) == false) goto L7;
            return -16776961;
        L7:
            return super.e();
        }

        @Override // com.applovin.impl.yb
        public SpannedString k() {
            if (o() == false) goto L5;
            int r0 = -16777216;
        L7:
            return StringUtils.createSpannedString(this.p.g(), r0, 18, 1);
        L5:
            r0 = -7829368;
            goto L7
        }
    }

    public wn() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    static /* synthetic */ List a(wn r0) {
        return r0.d;
    }

    private List a(List r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        fe r1 = (fe) r5.next();
        r0.add(new c(this, r1, this, r1));
        goto L4
    L6:
        return r0;
    }

    static /* synthetic */ zb b(wn r0) {
        return r0.c;
    }

    static /* synthetic */ com.applovin.impl.sdk.k c(wn r0) {
        return r0.a;
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<fe> r3, com.applovin.impl.sdk.k r4) {
        this.a = r4;
        this.b = r3;
        this.d = a(r3);
        a r0 = new a(this, this, r3);
        this.c = r0;
        r0.a(new b(this, r3, r4));
        this.c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setTitle("Select Test Mode Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView r3 = (ListView) findViewById(R.id.listView);
        this.f = r3;
        r3.setAdapter(this.c);
    }

    @Override // com.applovin.impl.ne, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r1) {
        this.d = a(this.b);
        this.c.notifyDataSetChanged();
    }
}
