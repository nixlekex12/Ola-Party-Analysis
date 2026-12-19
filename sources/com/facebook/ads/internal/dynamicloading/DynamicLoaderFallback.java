package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.InterstitialAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
@Keep
class DynamicLoaderFallback {
    private static final WeakHashMap<Object, AdListener> sApiProxyToAdListenersMap = null;

    class a implements InvocationHandler {
        final /* synthetic */ List a;
        final /* synthetic */ Map b;
        final /* synthetic */ List c;
        final /* synthetic */ List d;
        final /* synthetic */ Map f;
        final /* synthetic */ List g;
        final /* synthetic */ List h;
        final /* synthetic */ Method i;
        final /* synthetic */ Method j;

        a(List r1, Map r2, List r3, List r4, Map r5, List r6, List r7, Method r8, Method r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object r8, Method r9, Object[] r10) {
            if (r9.getReturnType().isPrimitive() == false) goto L25;
            if (r9.getReturnType().equals(Void.TYPE) == false) goto L23;
            Iterator r11 = this.a.iterator();
        L8:
            if (r11.hasNext() == false) goto L13;
            if (DynamicLoaderFallback.access$100(r9, (Method) r11.next()) == false) goto L8;
            if (DynamicLoaderFallback.access$200(r8, this.b) == false) goto L8;
        L13:
            Iterator r12 = this.c.iterator();
        L15:
            if (r12.hasNext() == false) goto L20;
            if (DynamicLoaderFallback.access$100(r9, (Method) r12.next()) == false) goto L15;
            if (DynamicLoaderFallback.access$200(r8, this.b) == false) goto L15;
            return null;
        L20:
            return null;
        L23:
            return Array.get(Array.newInstance(r9.getReturnType(), 1), 0);
        L25:
            if (r9.getReturnType().equals(String.class) == false) goto L29;
            return "";
        L29:
            if (r9.getReturnType().equals(r8.getClass().getInterfaces()[0]) == false) goto L31;
            Object r0 = r8;
        L32:
            Iterator r3 = this.d.iterator();
        L34:
            if (r3.hasNext() == false) goto L38;
            if (DynamicLoaderFallback.access$100(r9, (Method) r3.next()) == false) goto L34;
            DynamicLoaderFallback.access$300().put(this.f.get(r8), (AdListener) r10[0]);
        L38:
            Iterator r4 = this.g.iterator();
        L40:
            if (r4.hasNext() == false) goto L44;
            if (DynamicLoaderFallback.access$100(r9, (Method) r4.next()) == false) goto L40;
            this.f.put(r0, r8);
            goto L40
        L44:
            Iterator r13 = this.h.iterator();
        L46:
            if (r13.hasNext() == false) goto L56;
            if (DynamicLoaderFallback.access$100(r9, (Method) r13.next()) == false) goto L46;
            int r5 = r10.length;
            int r6 = 0;
        L50:
            if (r6 >= r5) goto L46;
            Object r7 = r10[r6];
            if ((r7 instanceof Ad) == false) goto L54;
            this.b.put(r0, (Ad) r7);
        L54:
            r6 = r6 + 1;
            goto L50
        L56:
            if (DynamicLoaderFallback.access$100(r9, this.i) == false) goto L59;
            this.b.put(r10[1], (Ad) r10[0]);
        L59:
            if (DynamicLoaderFallback.access$100(r9, this.j) == false) goto L61;
            this.b.put(r10[1], (Ad) r10[0]);
        L61:
            return r0;
        L31:
            r0 = Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{r9.getReturnType()}, this);
            goto L32
        }
    }

    class b implements Runnable {
        final /* synthetic */ AdListener a;
        final /* synthetic */ Ad b;

        b(AdListener r1, Ad r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onError(this.b, new AdError(-1, "Can't load Audience Network Dex. Please, check that audience_network.dex is inside of assets folder."));
        }
    }

    private static class c {

        @Nullable
        private Method a;
        private final InvocationHandler b;

        class a implements InvocationHandler {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.reflect.InvocationHandler
            @Nullable
            public Object invoke(Object r1, Method r2, Object[] r3) {
                if ("toString".equals(r2.getName()) == true) goto L7;
                c.a(this.a, r2);
                return null;
            L7:
                return null;
            }
        }

        private c() {
            this.b = new a(this);
        }

        /* synthetic */ c(a r1) {
            this();
        }

        static /* synthetic */ Method a(c r0, Method r1) {
            r0.a = r1;
            return r1;
        }

        @Nullable
        Method b() {
            return this.a;
        }

        public <T> T c(Class<T> r4) {
            return r4.cast(Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{r4}, this.b));
        }
    }

    static {
        sApiProxyToAdListenersMap = new WeakHashMap();
    }

    DynamicLoaderFallback() {
    }

    static /* synthetic */ boolean access$100(Method r0, Method r1) {
        return equalsMethods(r0, r1);
    }

    static /* synthetic */ boolean access$200(Object r0, Map r1) {
        return reportError(r0, r1);
    }

    static /* synthetic */ WeakHashMap access$300() {
        return sApiProxyToAdListenersMap;
    }

    private static boolean equalsMethodParams(Method r0, Method r1) {
        return Arrays.equals(r0.getParameterTypes(), r1.getParameterTypes());
    }

    private static boolean equalsMethods(Method r2, Method r3) {
        if (r2 == null) goto L11;
        if (r3 == null) goto L11;
        if (r2.getDeclaringClass().equals(r3.getDeclaringClass()) == false) goto L11;
        if (r2.getName().equals(r3.getName()) == false) goto L11;
        if (equalsMethodParams(r2, r3) == false) goto L11;
        return true;
    L11:
        return false;
    }

    @SuppressLint({"Parameter Not Nullable", "CatchGeneralException"})
    static DynamicLoader makeFallbackLoader() {
        ArrayList r2 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r7 = new ArrayList();
        ArrayList r8 = new ArrayList();
        HashMap r3 = new HashMap();
        HashMap r6 = new HashMap();
        c r1 = new c(null);
        DynamicLoader r10 = (DynamicLoader) r1.c(DynamicLoader.class);
        r10.createInterstitialAd(null, null, null);
        r8.add(r1.b());
        r10.createRewardedVideoAd(null, null, null);
        r8.add(r1.b());
        r10.createAdViewApi(null, null, null, null, null);
        r8.add(r1.b());
        r10.createAdViewApi(null, null, null, null, null);     // Catch: Exception -> L6
    L4:
        r8.add(r1.b());
        r10.createNativeAdApi(null, null);
        Method r11 = r1.b();
        r10.createNativeBannerAdApi(null, null);
        Method r12 = r1.b();
        NativeAdBaseApi r13 = (NativeAdBaseApi) r1.c(NativeAdBaseApi.class);
        r13.loadAd();
        r2.add(r1.b());
        r13.loadAd(null);
        r4.add(r1.b());
        r13.buildLoadAdConfig(null);
        r7.add(r1.b());
        InterstitialAdApi r14 = (InterstitialAdApi) r1.c(InterstitialAdApi.class);
        r14.loadAd();
        r2.add(r1.b());
        r14.loadAd(null);
        r4.add(r1.b());
        r14.buildLoadAdConfig();
        r7.add(r1.b());
        RewardedVideoAdApi r15 = (RewardedVideoAdApi) r1.c(RewardedVideoAdApi.class);
        r15.loadAd();
        r2.add(r1.b());
        r15.loadAd(null);
        r4.add(r1.b());
        r15.buildLoadAdConfig();
        r7.add(r1.b());
        AdViewApi r16 = (AdViewApi) r1.c(AdViewApi.class);
        r16.loadAd();
        r2.add(r1.b());
        r16.loadAd(null);
        r4.add(r1.b());
        r16.buildLoadAdConfig();
        r7.add(r1.b());
        ((AdView.AdViewLoadConfigBuilder) r1.c(AdView.AdViewLoadConfigBuilder.class)).withAdListener(null);
        r5.add(r1.b());
        ((NativeAdBase.NativeAdLoadConfigBuilder) r1.c(NativeAdBase.NativeAdLoadConfigBuilder.class)).withAdListener(null);
        r5.add(r1.b());
        ((InterstitialAd.InterstitialAdLoadConfigBuilder) r1.c(InterstitialAd.InterstitialAdLoadConfigBuilder.class)).withAdListener(null);
        r5.add(r1.b());
        ((RewardedVideoAd.RewardedVideoAdLoadConfigBuilder) r1.c(RewardedVideoAd.RewardedVideoAdLoadConfigBuilder.class)).withAdListener(null);
        r5.add(r1.b());
        a r17 = new a(r2, r3, r4, r5, r6, r7, r8, r11, r12);
        return (DynamicLoader) Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{DynamicLoader.class}, r17);
    }

    private static boolean reportError(@Nullable Object r3, Map<Object, Ad> r4) {
        if (r3 != null) goto L5;
        return false;
    L5:
        AdListener r1 = sApiProxyToAdListenersMap.get(r3);
        Ad r5 = r4.get(r3);
        if (r1 == null) goto L9;
        new Handler(Looper.getMainLooper()).postDelayed(new b(r1, r5), 500);
        return true;
    L9:
        return false;
    }
}
