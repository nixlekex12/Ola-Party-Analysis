package com.bytedance.adsdk.lottie.Jd;

import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final enum vG extends Enum<vG> {
    private static final /* synthetic */ vG[] Jd = null;
    public static final vG icD = null;
    public static final vG pvs = null;
    public final String vG;

    static {
        vG r0 = new vG("JSON", 0, ".json");
        pvs = r0;
        vG r1 = new vG("ZIP", 1, ".zip");
        icD = r1;
        Jd = new vG[]{r0, r1};
    }

    private vG(String r1, int r2, String r3) {
        super(r1, r2);
        this.vG = r3;
    }

    public static vG valueOf(String r1) {
        return (vG) Enum.valueOf(vG.class, r1);
    }

    public static vG[] values() {
        return (vG[]) Jd.clone();
    }

    public String pvs() {
        return ".temp" + this.vG;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.vG;
    }
}
