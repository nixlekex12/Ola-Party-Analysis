package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class bn extends xl {
    private final AppLovinAdLoadListener h;
    private final a i;

    private static final class a extends fq {
        a(JSONObject r1, JSONObject r2, com.applovin.impl.sdk.k r3) {
            super(r1, r2, r3);
        }

        void a(fs r2) {
            if (r2 == null) goto L6;
            this.b.add(r2);
            return;
        L6:
            throw new IllegalArgumentException("No aggregated vast response specified");
        }
    }

    private static final class b extends bn {
        private final String j;

        b(String r1, fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
            super(r2, r3, r4);
            this.j = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            fs r0 = b(this.j);
            if (r0 == null) goto L6;
            a(r0);
            return;
        L6:
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            this.c.b(this.b, "Unable to process XML: " + this.j);
        L8:
            c(this.j);
            a(gq.g);
        }
    }

    private static final class c extends bn {
        private final JSONObject j;

        c(fq r1, AppLovinAdLoadListener r2, com.applovin.impl.sdk.k r3) {
            super(r1, r2, r3);
            this.j = r1.b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.a(this.b, "Processing SDK JSON response...");
        L5:
            String r0 = JsonUtils.getString(this.j, "xml", null);
            if (StringUtils.isValidString(r0) == false) goto L21;
            if (r0.length() >= ((Integer) this.a.a(oj.P4)).intValue()) goto L17;
            fs r1 = b(r0);
            if (r1 == null) goto L13;
            a(r1);
            return;
        L13:
            if (com.applovin.impl.sdk.t.a() == false) goto L15;
            this.c.b(this.b, "Unable to process XML: " + r0);
        L15:
            c(r0);
        L19:
            gq r2 = gq.g;
        L24:
            a(r2);
            return;
        L17:
            if (com.applovin.impl.sdk.t.a() == false) goto L19;
            this.c.b(this.b, "VAST response is over max length");
            goto L19
        L21:
            if (com.applovin.impl.sdk.t.a() == false) goto L23;
            this.c.b(this.b, "No VAST response received.");
        L23:
            r2 = gq.k;
            goto L24
        }
    }

    private static final class d extends bn {
        private final fs j;

        d(fs r1, fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
            super(r2, r3, r4);
            if (r1 == null) goto L13;
            if (r2 == null) goto L11;
            if (r3 == null) goto L9;
            this.j = r1;
            return;
        L9:
            throw new IllegalArgumentException("No callback specified.");
        L11:
            throw new IllegalArgumentException("No context specified.");
        L13:
            throw new IllegalArgumentException("No response specified.");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.a(this.b, "Processing VAST Wrapper response...");
        L5:
            a(this.j);
        }
    }

    bn(fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        super("TaskProcessVastResponse", r4);
        if (r2 == null) goto L7;
        this.h = r3;
        this.i = (a) r2;
        return;
    L7:
        throw new IllegalArgumentException("No context specified.");
    }

    public static bn a(fs r1, fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        return new d(r1, r2, r3, r4);
    }

    public static bn a(String r1, JSONObject r2, JSONObject r3, AppLovinAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        return new b(r1, new a(r2, r3, r5), r4, r5);
    }

    public static bn a(JSONObject r1, JSONObject r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        return new c(new a(r1, r2, r4), r3, r4);
    }

    void a(fs r6) {
        int r0 = this.i.d();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Finished parsing XML at depth " + r0);
    L5:
        this.i.a(r6);
        if (nq.b(r6) == false) goto L18;
        int r7 = ((Integer) this.a.a(oj.Q4)).intValue();
        if (r0 >= r7) goto L14;
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "VAST response is wrapper. Resolving...");
    L12:
        xl r8 = new in(this.i, this.h, this.a);
    L23:
        this.a.l0().a(r8);
        return;
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.c.b(this.b, "Reached beyond max wrapper depth of " + r7);
    L16:
        gq r9 = gq.j;
    L28:
        a(r9);
        return;
    L18:
        if (nq.a(r6) == false) goto L25;
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.a(this.b, "VAST response is inline. Rendering ad...");
    L22:
        r8 = new dn(this.i, this.h, this.a);
        goto L23
    L25:
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.b(this.b, "VAST response is an error");
    L27:
        r9 = gq.k;
        goto L28
    }

    void a(gq r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.b(this.b, "Failed to process VAST response due to VAST error code " + r5);
    L5:
        nq.a(this.i, this.h, r5, -6, this.a);
    }

    protected fs b(String r4) {
        return gs.a(r4, this.a);
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.b, "Failed to process VAST response", th);
    L8:
        a(gq.g);
        return null;
    }

    protected void c(String r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Iterator<String> r5 = StringUtils.getRegexMatches(StringUtils.match(r4, (String) this.a.a(oj.i5)), 1).iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        fs r0 = b("<VAST>" + r5.next() + "</VAST>");
        if (r0 == null) goto L6;
        this.i.a(r0);
        goto L6
    }
}
