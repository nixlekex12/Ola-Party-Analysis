package com.bytedance.sdk.openadsdk.sUS;

import android.content.Context;
import com.bytedance.sdk.component.NB.Wyp;
import com.bytedance.sdk.component.NB.bNS;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Gp;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {

    private static final class pvs {
        private static final bNS pvs = null;

        static {
            pvs = pvs(mnm.pvs());
        }

        private static Wyp icD(com.bytedance.sdk.openadsdk.core.model.bNS r2) {
            return pvs(pvs.pvs(r2.pvs()).pvs(r2.icD()).icD(r2.vG()).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).pvs(r2.yiw()));
        }

        private static Wyp icD(String r1) {
            return pvs(pvs.pvs(r1).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())));
        }

        private static InputStream icD(String r1, String r2) {
            return pvs.pvs(r1, r2);
        }

        private static boolean icD(String r1, String r2, String r3) {
            return pvs.pvs(r1, r2, r3);
        }

        private static Wyp pvs(Wyp r1) {
            if (Gp.pvs() == true) goto L5;
            return r1;
        L5:
            return r1.pvs(new NB());
        }

        static /* synthetic */ Wyp pvs(com.bytedance.sdk.openadsdk.core.model.bNS r0) {
            return icD(r0);
        }

        static /* synthetic */ Wyp pvs(String r0) {
            return icD(r0);
        }

        static /* synthetic */ bNS pvs() {
            return pvs;
        }

        private static bNS pvs(Context r5) {
            com.bytedance.sdk.component.NB.vG.pvs.pvs r1 = new com.bytedance.sdk.component.NB.vG.pvs.pvs(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040, new File(CacheDirFactory.getImageCacheDir()));
            return com.bytedance.sdk.component.NB.vG.icD.pvs(r5, new com.bytedance.sdk.component.NB.vG.NB.pvs().pvs(r1).pvs(new AnonymousClass2()).pvs(new AnonymousClass1()).pvs());
        }

        static /* synthetic */ InputStream pvs(String r0, String r1) {
            return icD(r0, r1);
        }

        static /* synthetic */ boolean pvs(String r0, String r1, String r2) {
            return icD(r0, r1, r2);
        }
    }

    public static Wyp pvs(com.bytedance.sdk.openadsdk.core.model.bNS r0) {
        return pvs.pvs(r0);
    }

    public static Wyp pvs(String r0) {
        return pvs.pvs(r0);
    }

    public static bNS pvs() {
        return pvs.pvs();
    }

    public static InputStream pvs(String r0, String r1) {
        return pvs.pvs(r0, r1);
    }

    public static boolean pvs(String r0, String r1, String r2) {
        return pvs.pvs(r0, r1, r2);
    }
}
