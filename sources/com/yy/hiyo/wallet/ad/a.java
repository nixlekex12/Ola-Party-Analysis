package com.yy.hiyo.wallet.ad;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.socialplatformbase.data.AdPlatform;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.a$a, reason: collision with other inner class name */
    private static class C2443a {
        static a a;

        static {
            a = new a();
        }
    }

    public a() {
    }

    public static a d() {
        return C2443a.a;
    }

    private void g() {
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        r0.getAllowedAdPlatformConfigList().clear();
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.facebook);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.google);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.vungle);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.unity);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.pangle);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.topon);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.tradplus);
        com.yy.appbase.unifyconfig.config.g r1 = (com.yy.appbase.unifyconfig.config.g) UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.b() != null) goto L7;
        return;
    L7:
        if (r1.b().a() == null) goto L15;
        Iterator<Integer> r2 = r1.b().a().iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        int r3 = r2.next().intValue();
        AdConfigureManager.INSTANCE.getAllowedAdPlatformConfigList().remove(AdPlatform.platform(r3));
        goto L10
    L16:
        return;
    }

    void a(int r4, int r5) {
        com.yy.base.logger.m.l("FTAdv", "addLocalAdConfig localId=%s, advertiseType=%s", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        g();
        com.yy.hiyo.wallet.ad.config.b.d().a(r4, r5);
    }

    public com.yy.hiyo.wallet.ad.config.e b(int r2) {
        if (com.yy.hiyo.wallet.ad.config.a.s().o().isEmpty() == false) goto L7;
        return com.yy.hiyo.wallet.ad.config.b.d().b(r2);
    L7:
        return com.yy.hiyo.wallet.ad.config.a.s().n(r2);
    }

    Map<Integer, com.yy.hiyo.wallet.ad.config.e> c() {
        if (com.yy.hiyo.wallet.ad.config.a.s().o().isEmpty() == false) goto L7;
        return com.yy.hiyo.wallet.ad.config.b.d().c();
    L7:
        return com.yy.hiyo.wallet.ad.config.a.s().o();
    }

    boolean e(int r2) {
        if (com.yy.hiyo.wallet.ad.config.a.s().o().isEmpty() == true) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.hiyo.wallet.ad.config.b.d().c().containsKey(Integer.valueOf(r2)) == false) goto L7;
        return true;
    }

    boolean f(int r2) {
        if (com.yy.hiyo.wallet.ad.config.a.s().o().isEmpty() == true) goto L5;
    L9:
        return false;
    L5:
        if (com.yy.hiyo.wallet.ad.config.b.d().c().isEmpty() == false) goto L7;
    L8:
        return true;
    L7:
        if (com.yy.hiyo.wallet.ad.config.b.d().c().containsKey(Integer.valueOf(r2)) == true) goto L9;
        goto L8
    }
}
