package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class fm extends xl {
    private final com.applovin.impl.sdk.network.e h;
    private final AppLovinPostbackListener i;
    private final sm.b j;

    class a implements AppLovinPostbackListener {
        final /* synthetic */ fm a;

        a(fm r1) {
            this.a = r1;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String r1, int r2) {
            fm.c(this.a);
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String r2) {
            if (fm.a(this.a) == null) goto L6;
            fm.a(this.a).onPostbackSuccess(fm.b(this.a).f());
            return;
        }
    }

    class b extends en {
        final String n;
        final /* synthetic */ fm o;

        b(fm r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.o = r1;
            super(r2, r3);
            this.n = fm.b(r1).f();
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public void a(String r8, int r9, String r10, Object r11) {
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.c.b(this.b, "Failed to dispatch postback. Error code: " + r9 + " URL: " + this.n);
        L6:
            if (fm.a(this.o) == null) goto L9;
            fm.a(this.o).onPostbackFailure(this.n, r9);
        L9:
            if (fm.b(this.o).t() == false) goto L12;
            this.a.o().a(fm.b(this.o).s(), this.n, r9, r11, r10, false);
            return;
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public void a(String r8, Object r9, int r10) {
            if ((r9 instanceof String) == false) goto L15;
            Iterator r11 = this.a.c(oj.F0).iterator();
        L6:
            if (r11.hasNext() == false) goto L15;
            String r0 = (String) r11.next();
            if (r0.startsWith(r0) == false) goto L6;
            String r1 = (String) r9;
            if (TextUtils.isEmpty(r1) == true) goto L6;
            JSONObject r2 = new JSONObject(r1);     // Catch: JSONException -> L13
            c4.c(r2, this.a);     // Catch: JSONException -> L13
            c4.b(r2, this.a);     // Catch: JSONException -> L13
            c4.a(r2, this.a);     // Catch: JSONException -> L13
        L15:
            if (fm.a(this.o) == null) goto L18;
            fm.a(this.o).onPostbackSuccess(this.n);
        L18:
            if (fm.b(this.o).t() == false) goto L30;
            this.a.o().a(fm.b(this.o).s(), this.n, r10, r9, null, true);
            return;
        }
    }

    public fm(com.applovin.impl.sdk.network.e r2, sm.b r3, com.applovin.impl.sdk.k r4, AppLovinPostbackListener r5) {
        super("TaskDispatchPostback", r4);
        if (r2 == null) goto L7;
        this.h = r2;
        this.i = r5;
        this.j = r3;
        return;
    L7:
        throw new IllegalArgumentException("No request specified");
    }

    static /* synthetic */ AppLovinPostbackListener a(fm r0) {
        return r0.i;
    }

    static /* synthetic */ com.applovin.impl.sdk.network.e b(fm r0) {
        return r0.h;
    }

    static /* synthetic */ void c(fm r0) {
        r0.e();
    }

    private void e() {
        b r0 = new b(this, this.h, b());
        r0.a(this.j);
        b().l0().a(r0);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (StringUtils.isValidString(this.h.f()) == true) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.d(this.b, "Requested URL is not valid; nothing to do...");
    L7:
        AppLovinPostbackListener r0 = this.i;
        if (r0 == null) goto L16;
        r0.onPostbackFailure(this.h.f(), -900);
        return;
    L16:
        return;
    L12:
        if (this.h.u() == false) goto L14;
        b().u0().a(this.h, new a(this));
        return;
    L14:
        e();
    }
}
