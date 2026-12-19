package com.yy.hiyo.module.splash.ad;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.splash.RedirectTargetType;
import net.ihago.base.srv.splash.UserSplashConfig;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public a() {
    }

    public final void a(@Nullable UserSplashConfig r7) {
        m.l("AppOpenAdPreload", "saveSplashAd config: " + r7, new Object[0]);
        if (r7 != null) goto L6;
        d1.w("flag_splash_ad_id", 0);
        return;
    L6:
        boolean r4 = true;
        if (g.e != 1) goto L26;
        m.w("AppOpenAdPreload", "saveSplashAd disable on low phone", new Object[0]);
        d1.w("flag_splash_ad_id", 0);
        return;
    L26:
        Integer r2 = r7.redirect_type;     // Catch: Exception -> L25
        int r5 = RedirectTargetType.TargetAdvertise.getValue();     // Catch: Exception -> L25
        if (r2 == null) goto L22;
        if (r2.intValue() != r5) goto L22;
        String r3 = r7.advertise_id;     // Catch: Exception -> L25
        Intrinsics.checkNotNullExpressionValue(r3, "config.advertise_id");     // Catch: Exception -> L25
        if (r3.length() > 0) goto L19;
        r4 = false;
    L19:
        if (r4 == false) goto L22;
        int r6 = p1.O(r7.advertise_id, 0);     // Catch: Exception -> L25
    L23:
        d1.w("flag_splash_ad_id", r6);
        d1.x("flag_splash_ad_time", System.currentTimeMillis());
        d1.w("app_open_ad_wait_time", (int) CommonExtensionsKt.p(r7.resource_load_limit));
        m.l("AppOpenAdPreload", "saveSplashAd adId: " + r6, new Object[0]);
        return;
    L22:
        r6 = 0;
        goto L23
    }
}
