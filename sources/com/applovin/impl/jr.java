package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class jr extends ne {
    private String a;
    private com.applovin.impl.sdk.k b;
    private zb c;

    class a extends zb {
        final /* synthetic */ List f;
        final /* synthetic */ jr g;

        a(jr r1, Context r2, List r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return 1;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r1) {
            return this.f;
        }

        @Override // com.applovin.impl.zb
        protected int d(int r1) {
            return this.f.size();
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            return new bj("KEYWORDS");
        }
    }

    public jr() {
    }

    private List a(List r5) {
        ArrayList r0 = new ArrayList();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        String r1 = ((String) r6.next()).replace("1:", "+").replace("0:", "-");
        r0.add(yb.a(yb.c.f).d(r1).a());
        goto L4
    L6:
        return r0;
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.b;
    }

    public void initialize(String r1, List<String> r2, com.applovin.impl.sdk.k r3) {
        this.a = r1;
        this.b = r3;
        a r4 = new a(this, this, a(r2));
        this.c = r4;
        r4.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle(this.a);
        ListView r3 = (ListView) findViewById(R.id.listView);
        r3.setAdapter(this.c);
        r3.setDividerHeight(0);
    }
}
