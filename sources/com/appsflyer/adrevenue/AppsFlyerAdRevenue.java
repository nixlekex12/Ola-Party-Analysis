package com.appsflyer.adrevenue;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.util.a;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import com.appsflyer.adrevenue.adnetworks.admob.AppsFlyerAdMobWrapper;
import com.appsflyer.adrevenue.adnetworks.mopub.AppsFlyerMoPubWrapper;
import com.appsflyer.adrevenue.data.model.AppsFlyerAdEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyerAdRevenue {
    private static AppsFlyerAdRevenue instance;

    /* JADX INFO: renamed from: com.appsflyer.adrevenue.AppsFlyerAdRevenue$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private final Application application;
        private a<AppsFlyerAdEvent> listener;
        private final List<AppsFlyerAdRevenueWrapperType> networks;

        public Builder(@NonNull Application r2) {
            this.networks = new ArrayList();
            this.application = r2;
        }

        public Builder adEventListener(a<AppsFlyerAdEvent> r1) {
            this.listener = r1;
            return this;
        }

        public Builder addNetworks(AppsFlyerAdRevenueWrapperType... r2) {
            this.networks.addAll(Arrays.asList(r2));
            return this;
        }

        public AppsFlyerAdRevenue build() {
            if (this.networks.isEmpty() == false) goto L6;
            Logger.getLogger(AppsFlyerAdRevenue.class.getName()).warning("No networks added. Use Builder.addNetworks()");
        L6:
            return new AppsFlyerAdRevenue(this.application, this.networks, this.listener, null);
        }
    }

    private AppsFlyerAdRevenue(Application r2, List<AppsFlyerAdRevenueWrapperType> r3, a<AppsFlyerAdEvent> r4) {
        AFProxyManager.init(r2, AppsFlyerLib.getInstance(), r4, r3);
    }

    /* synthetic */ AppsFlyerAdRevenue(Application r1, List r2, a r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    @NotNull
    public static AppsFlyerAdMobWrapper adMobWrapper() {
        return AppsFlyerAdMobWrapper.instance();
    }

    public static void initialize(AppsFlyerAdRevenue r2) {
        monitor-enter(AppsFlyerAdRevenue.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (instance != null) goto L10;
        instance = r2;     // Catch: Throwable -> L11
        monitor-exit(AppsFlyerAdRevenue.class);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Singleton instance already exists.");     // Catch: Throwable -> L11
    }

    @NotNull
    public static AppsFlyerMoPubWrapper moPubWrapper() {
        return AppsFlyerMoPubWrapper.instance();
    }
}
