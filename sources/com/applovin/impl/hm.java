package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class hm extends xl {
    private final b h;
    private final String i;
    private String j;

    class a extends en {
        final /* synthetic */ hm n;

        a(hm r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (String) r4);
        }

        public void a(String r3, int r4, String r5, String r6) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to fetch app-ads.txt due to: " + r5 + ", and received error code: " + r4);
        L5:
            hm.b(this.n).a(x0.b.b, hm.a(this.n));
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (String) r2, r3);
        }

        public void a(String r2, String r3, int r4) {
            if (TextUtils.isEmpty(r3) == false) goto L10;
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            this.c.b(this.b, "No app-ads.txt found");
        L7:
            hm.b(this.n).a(x0.b.b, hm.a(this.n));
            return;
        L10:
            if (com.applovin.impl.sdk.t.a() == false) goto L12;
            this.c.a(this.b, "Found app-ads.txt");
        L12:
            hm.b(this.n).a(r3, hm.a(this.n));
        }
    }

    public interface b {
        void a(x0.b r1, String r2);

        void a(String r1, String r2);
    }

    public hm(com.applovin.impl.sdk.k r2, String r3, b r4) {
        super("TaskFetchAppAdsContent", r2);
        this.i = r3;
        this.h = r4;
    }

    static /* synthetic */ String a(hm r0) {
        return r0.j;
    }

    static /* synthetic */ b b(hm r0) {
        return r0.h;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList r1 = new ArrayList(Arrays.asList(Uri.parse(this.i).getAuthority().split("\\.")));
        if (r1.size() <= 0) goto L9;
        String r0 = (String) r1.get(0);
        if ("www".equals(r0) == false) goto L7;
    L8:
        r1.remove(0);
        goto L9
    L7:
        if ("m".equals(r0) == true) goto L8;
    L9:
        String r2 = TextUtils.join(".", r1);
        Uri r3 = new Uri.Builder().scheme("https").authority(r2).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.a r4 = com.applovin.impl.sdk.network.a.a(this.a).c("GET").b(r3.toString()).a(new Uri.Builder().scheme("http").authority(r2).appendPath("app-ads.txt").build().toString()).a("").a(false).a();
        this.j = r3.toString();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "Looking up app-ads.txt at " + this.j);
    L12:
        this.a.l0().a(new a(this, r4, this.a));
    }
}
