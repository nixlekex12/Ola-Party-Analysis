package com.yy.hiyo.wallet.ad.config;

import androidx.annotation.NonNull;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.data.AdPlatform;
import com.yy.socialplatformbase.data.AdvertiseType;
import net.ihago.money.api.appconfigcenter.AdvertiseDetail;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private String a;
    private AdvertiseType b;
    private AdPlatform c;
    private String d;

    public f() {
    }

    static f a(AdvertiseDetail r2) {
        f r0 = new f();
        r0.a = r2.ad_id;
        r0.b = AdvertiseType.type(r2.show_type.intValue());
        r0.c = AdPlatform.platform(r2.origin.intValue());
        r0.d = r2.top_on_scene;
        return r0;
    }

    public String b() {
        return this.a;
    }

    @NonNull
    public AdvertiseType c() {
        if (this.b != null) goto L6;
        this.b = AdvertiseType.none;
    L6:
        return this.b;
    }

    @NonNull
    public AdPlatform d() {
        if (this.c != null) goto L6;
        this.c = AdPlatform.unknown;
    L6:
        return this.c;
    }

    @NonNull
    public String e() {
        return this.d;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof f) == true) goto L5;
        return false;
    L5:
        f r4 = (f) r3;
        if (p1.E(r4.a) == false) goto L8;
    L12:
        return false;
    L8:
        if (p1.E(this.a) == true) goto L12;
        return r4.a.equals(this.a);
    }

    public void f(String r1) {
        this.a = r1;
    }

    public void g(AdvertiseType r1) {
        this.b = r1;
    }

    public void h(AdPlatform r1) {
        this.c = r1;
    }

    public String toString() {
        return "AdvertiseDetail:adId=" + this.a + ",adType=" + this.b.name() + ",AdPlatform=" + this.c.name() + ",sceneId=" + this.d;
    }
}
