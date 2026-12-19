package com.appsflyer.adrevenue;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.a;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import com.appsflyer.adrevenue.data.model.AppsFlyerAdEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AFProxyManager {
    private static Application application;
    private static AppsFlyerLib appsflyer;
    private static List<AppsFlyerAdRevenueWrapperType> includeNetworks;
    private static a<AppsFlyerAdEvent> listener;

    public AFProxyManager() {
    }

    static void init(@NonNull Application r0, @NonNull AppsFlyerLib r1, @Nullable a<AppsFlyerAdEvent> r2, @NonNull List<AppsFlyerAdRevenueWrapperType> r3) {
        application = r0;
        appsflyer = r1;
        listener = r2;
        includeNetworks = r3;
    }

    public static void send(@NonNull AppsFlyerAdEvent r3) {
        if (includeNetworks.contains(r3.getAdNetworkName()) == false) goto L8;
        appsflyer.sendAdRevenue(application, r3.toHashMap());
        a<AppsFlyerAdEvent> r0 = listener;
        if (r0 == null) goto L9;
        r0.accept(r3);
        return;
    L9:
        return;
    }
}
