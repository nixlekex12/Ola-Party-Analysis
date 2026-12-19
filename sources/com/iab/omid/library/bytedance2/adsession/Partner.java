package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String r1, String r2) {
        this.name = r1;
        this.version = r2;
    }

    public static Partner createPartner(String r1, String r2) {
        g.a(r1, "Name is null or empty");
        g.a(r2, "Version is null or empty");
        return new Partner(r1, r2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
