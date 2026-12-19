package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinInitializer {
    private static AppLovinInitializer d;
    private final h a;
    private final HashMap<String, Integer> b;
    private final HashMap<String, ArrayList<b>> c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InitializationStatus {
    }

    class a implements AppLovinSdk.SdkInitializationListener {
        final /* synthetic */ String a;
        final /* synthetic */ AppLovinInitializer b;

        a(AppLovinInitializer r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration r4) {
            AppLovinInitializer.a(this.b).put(this.a, 2);
            ArrayList r5 = (ArrayList) AppLovinInitializer.b(this.b).get(this.a);
            if (r5 == null) goto L11;
            Iterator r0 = r5.iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            ((b) r0.next()).onInitializeSuccess(this.a);
            goto L6
        L8:
            r5.clear();
            return;
        }
    }

    public interface b {
        void onInitializeSuccess(@NonNull String r1);
    }

    static {
    }

    private AppLovinInitializer() {
        this.b = new HashMap();
        this.c = new HashMap();
        this.a = new h();
    }

    static /* synthetic */ HashMap a(AppLovinInitializer r0) {
        return r0.b;
    }

    static /* synthetic */ HashMap b(AppLovinInitializer r0) {
        return r0.c;
    }

    public static AppLovinInitializer c() {
        if (d != null) goto L6;
        d = new AppLovinInitializer();
    L6:
        return d;
    }

    public void d(@NonNull Context r4, @NonNull String r5, @NonNull b r6) {
        if (this.b.containsKey(r5) == true) goto L5;
        this.b.put(r5, 0);
        this.c.put(r5, new ArrayList());
    L5:
        Integer r0 = 2;
        if (r0.equals(this.b.get(r5)) == false) goto L9;
        r6.onInitializeSuccess(r5);
        return;
    L9:
        this.c.get(r5).add(r6);
        Integer r1 = 1;
        if (r1.equals(this.b.get(r5)) == false) goto L12;
        return;
    L12:
        this.b.put(r5, 1);
        String.format("Attempting to initialize SDK with SDK Key: %s", new Object[]{r5});
        AppLovinSdk r7 = this.a.b(r5, this.a.c(r4), r4);
        r7.setPluginVersion("12.5.0.1");
        r7.setMediationProvider("admob");
        r7.initializeSdk(new a(this, r5));
    }

    public AppLovinSdk e(Bundle r3, Context r4) {
        if (r3 == null) goto L4;
        String r5 = r3.getString("sdkKey");
    L5:
        AppLovinSdkSettings r0 = this.a.c(r4);
        if (TextUtils.isEmpty(r5) == true) goto L8;
        AppLovinSdk r6 = this.a.b(r5, r0, r4);
    L9:
        r6.setPluginVersion("12.5.0.1");
        r6.setMediationProvider("admob");
        return r6;
    L8:
        r6 = this.a.a(r0, r4);
        goto L9
    L4:
        r5 = null;
        goto L5
    }
}
