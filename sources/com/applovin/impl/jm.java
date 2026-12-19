package com.applovin.impl;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class jm extends xl {
    private final b h;

    class a extends en {
        final /* synthetic */ jm n;

        a(jm r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (String) r4);
        }

        public void a(String r3, int r4, String r5, String r6) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to fetch developer URI due to: " + r5 + ", and received error code: " + r4);
        L5:
            jm.a(this.n).a(x0.b.a);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (String) r2, r3);
        }

        public void a(String r3, String r4, int r5) {
            if (TextUtils.isEmpty(r4) == true) goto L5;
        L8:
            Matcher r6 = Pattern.compile("(?<=\"appstore:developer_url\" content=\").+?(?=\">)").matcher(r4);
            if (r6.find() == false) goto L16;
            String r7 = r6.group();
            if (com.applovin.impl.sdk.t.a() == false) goto L13;
            this.c.a(this.b, "Found developer URI: " + r7);
        L13:
            jm.a(this.n).a(r7);
            return;
        L16:
            if (com.applovin.impl.sdk.t.a() == false) goto L18;
            this.c.b(this.b, "Unable to find developer URI from the Play Store listing metadata");
        L18:
            jm.a(this.n).a(x0.b.a);
            return;
        L5:
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            this.c.b(this.b, "No developer URI found - response is empty");
        L7:
            jm.a(this.n).a(x0.b.a);
            goto L8
        }
    }

    public interface b {
        void a(x0.b r1);

        void a(String r1);
    }

    public jm(com.applovin.impl.sdk.k r2, b r3) {
        super("TaskFetchDeveloperUri", r2);
        this.h = r3;
    }

    static /* synthetic */ b a(jm r0) {
        return r0.h;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.y() == null) goto L5;
        Object r0 = this.a.z().g().f();
    L6:
        String r1 = String.valueOf(r0);
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.a(this.b, "Looking up developer URI for package name: " + r1);
    L9:
        this.a.l0().a(new a(this, com.applovin.impl.sdk.network.a.a(this.a).c("GET").b("https://play.google.com/store/apps/details?id=" + r1).a("").a(false).a(), this.a));
        return;
    L5:
        r0 = this.a.x().A().get("package_name");
        goto L6
    }
}
