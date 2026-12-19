package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.ListView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends ne {
    private com.applovin.impl.sdk.k a;
    private zb b;
    private List c;
    private boolean d;
    private ListView f;

    class a extends zb {
        final /* synthetic */ List f;
        final /* synthetic */ c0 g;

        a(c0 r1, Context r2, List r3) {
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
            return c0.a(this.g);
        }

        @Override // com.applovin.impl.zb
        protected int d(int r1) {
            return this.f.size();
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            return new bj("");
        }
    }

    public c0() {
    }

    static /* synthetic */ List a(c0 r0) {
        return r0.c;
    }

    private List a(List r8) {
        ArrayList r0 = new ArrayList(r8.size());
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        z r1 = (z) r9.next();
        SpannableStringBuilder r2 = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
        r2.append(StringUtils.createListItemDetailSpannedString(r1.c(), -16777216));
        r2.append(new SpannedString("\n"));
        r2.append(StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
        r2.append(StringUtils.createListItemDetailSpannedString(r1.b(), -16777216));
        r0.add(yb.a(yb.c.f).b(StringUtils.createSpannedString(r1.d(), -16777216, 18, 1)).a(new SpannedString(r2)).a(this).a(true).a());
        goto L4
    L6:
        return r0;
    }

    public static /* synthetic */ void a(c0 r0, List r1, com.applovin.impl.sdk.k r2, hb r3, yb r4) {
        r0.a(r1, r2, r3, r4);
    }

    private static /* synthetic */ void a(z r1, com.applovin.impl.sdk.k r2, MaxDebuggerAdUnitDetailActivity r3) {
        r3.initialize(r1, null, null, r2);
    }

    private static /* synthetic */ void a(z r0, com.applovin.impl.sdk.k r1, MaxDebuggerAdUnitWaterfallsListActivity r2) {
        r2.initialize(r0, r1);
    }

    private /* synthetic */ void a(List r1, final com.applovin.impl.sdk.k r2, hb r3, yb r4) {
        final z r5 = (z) r1.get(r3.a());
        if (r5.g().size() != 1) goto L5;
        q r6 = r2.e();
        r.b r7 = new rv(r5, r2);
        Class r8 = MaxDebuggerAdUnitDetailActivity.class;
    L6:
        r.a(this, r8, r6, r7);
        return;
    L5:
        r6 = r2.e();
        r7 = new sv(r5, r2);
        r8 = MaxDebuggerAdUnitWaterfallsListActivity.class;
        goto L6
    }

    public static /* synthetic */ void b(z r0, com.applovin.impl.sdk.k r1, MaxDebuggerAdUnitWaterfallsListActivity r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void c(z r0, com.applovin.impl.sdk.k r1, MaxDebuggerAdUnitDetailActivity r2) {
        a(r0, r1, r2);
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(final List<z> r2, boolean r3, final com.applovin.impl.sdk.k r4) {
        this.d = r3;
        this.a = r4;
        this.c = a(r2);
        a r5 = new a(this, this, r2);
        this.b = r5;
        r5.a(new tv(this, r2, r4));
        this.b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        StringBuilder r3 = new StringBuilder();
        if (this.d == false) goto L5;
        String r0 = "Selective Init ";
    L6:
        r3.append(r0);
        r3.append("Ad Units");
        setTitle(r3.toString());
        setContentView(R.layout.mediation_debugger_list_view);
        ListView r4 = (ListView) findViewById(R.id.listView);
        this.f = r4;
        r4.setAdapter(this.b);
        return;
    L5:
        r0 = "";
        goto L6
    }
}
