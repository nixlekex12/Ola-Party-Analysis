package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.MaxRewardImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediationAdapterRouter {
    private static final Map<String, MediationAdapterRouter> sharedInstances = null;
    private static final Object sharedInstancesLock = null;
    private final Map<String, List<MediationAdapterRouterListenerWrapper>> listeners;
    private final Object listenersLock;
    private final Set<MaxAdapter> loadedAdapters;
    protected MaxAdapter.OnCompletionListener mOnCompletionListener;
    private k mSdk;
    private final String mTag;
    private final Set<MaxAdapter> showingAdapters;

    private final class MediationAdapterRouterListenerWrapper {
        private View mAdView;
        private final MaxAdapter mAdapter;
        private final MaxAdapterListener mListener;
        private final RouterAdLoadType mLoadType;
        final /* synthetic */ MediationAdapterRouter this$0;

        MediationAdapterRouterListenerWrapper(MediationAdapterRouter r1, MaxAdapter r2, MaxAdapterListener r3, RouterAdLoadType r4, View r5) {
            this.this$0 = r1;
            this.mAdapter = r2;
            this.mListener = r3;
            this.mLoadType = r4;
            this.mAdView = r5;
        }

        View getAdView() {
            return this.mAdView;
        }

        MaxAdapter getAdapter() {
            return this.mAdapter;
        }

        MaxAdapterListener getListener() {
            return this.mListener;
        }

        RouterAdLoadType getLoadType() {
            return this.mLoadType;
        }

        void setAdView(View r1) {
            this.mAdView = r1;
        }
    }

    private static final enum RouterAdLoadType extends Enum<RouterAdLoadType> {
        private static final /* synthetic */ RouterAdLoadType[] $VALUES = null;
        public static final RouterAdLoadType ADVIEW = null;
        public static final RouterAdLoadType APPOPEN = null;
        public static final RouterAdLoadType INTERSTITIAL = null;
        public static final RouterAdLoadType REWARDED = null;

        private static /* synthetic */ RouterAdLoadType[] $values() {
            return new RouterAdLoadType[]{INTERSTITIAL, APPOPEN, REWARDED, ADVIEW};
        }

        static {
            INTERSTITIAL = new RouterAdLoadType("INTERSTITIAL", 0);
            APPOPEN = new RouterAdLoadType("APPOPEN", 1);
            REWARDED = new RouterAdLoadType("REWARDED", 2);
            ADVIEW = new RouterAdLoadType("ADVIEW", 3);
            $VALUES = $values();
        }

        private RouterAdLoadType(String r1, int r2) {
            super(r1, r2);
        }

        public static RouterAdLoadType valueOf(String r1) {
            return (RouterAdLoadType) Enum.valueOf(RouterAdLoadType.class, r1);
        }

        public static RouterAdLoadType[] values() {
            return (RouterAdLoadType[]) $VALUES.clone();
        }
    }

    static {
        sharedInstances = new HashMap();
        sharedInstancesLock = new Object();
    }

    protected MediationAdapterRouter() {
        String r0 = getClass().getSimpleName();
        this.mTag = r0;
        this.listeners = new HashMap();
        this.listenersLock = new Object();
        this.loadedAdapters = Collections.synchronizedSet(new HashSet());
        this.showingAdapters = Collections.synchronizedSet(new HashSet());
        if ("max".equalsIgnoreCase(k.A0.Q()) == false) goto L5;
        this.mSdk = k.A0;
        return;
    L5:
        t.h(r0, "Invalid mediation provider detected. Please set AppLovin SDK mediation provider to MAX via AppLovinSdk.getInstance(context).setMediationProvider( AppLovinMediationProvider.MAX )");
    }

    private void addAdapter(MaxAdapter r9, MaxAdapterListener r10, String r11, RouterAdLoadType r12, View r13) {
        Object r0 = this.listenersLock;
        monitor-enter(r0);
        MediationAdapterRouterListenerWrapper r7 = new MediationAdapterRouterListenerWrapper(this, r9, r10, r12, r13);     // Catch: Throwable -> L11
        if (this.listeners.get(r11) == null) goto L7;
        List<MediationAdapterRouterListenerWrapper> r14 = this.listeners.get(r11);     // Catch: Throwable -> L11
    L8:
        r14.add(r7);     // Catch: Throwable -> L11
        this.listeners.put(r11, r14);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        r14 = new ArrayList(1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private List<MediationAdapterRouterListenerWrapper> getListenerWrappers(String r3) {
        if (this.listeners.containsKey(r3) == true) goto L7;
        return null;
    L7:
        return new ArrayList(this.listeners.get(r3));
    }

    private List<MediationAdapterRouterListenerWrapper> getLoadingListenerWrappers(String r5) {
        ArrayList r0 = new ArrayList();
        Object r1 = this.listenersLock;
        monitor-enter(r1);
        List<MediationAdapterRouterListenerWrapper> r6 = getListenerWrappers(r5);     // Catch: Throwable -> L19
        if (r6 != null) goto L7;
    L16:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return null;
    L7:
        if (r6.size() <= 0) goto L16;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();     // Catch: Throwable -> L19
    L10:
        if (r7.hasNext() == false) goto L14;
        MediationAdapterRouterListenerWrapper r2 = r7.next();     // Catch: Throwable -> L19
        if (isAdLoaded(r2.getAdapter()) == true) goto L10;
        r0.add(r2);     // Catch: Throwable -> L19
        goto L10
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return r0;
    L19:
        th = move-exception;
        throw th;
    }

    static MediationAdapterRouter getSharedInstance(Class r5) {
        Object r0 = sharedInstancesLock;
        monitor-enter(r0);
        String r1 = r5.getName();     // Catch: Throwable -> L12
        MediationAdapterRouter r2 = sharedInstances.get(r1);     // Catch: Throwable -> L12
        if (r2 == null) goto L16;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L16:
        Constructor r6 = r5.getDeclaredConstructor(new Class[0]);     // Catch: Throwable -> L15
        r6.setAccessible(true);     // Catch: Throwable -> L15
        r2 = (MediationAdapterRouter) r6.newInstance(new Object[0]);     // Catch: Throwable -> L15
    L9:
        sharedInstances.put(r1, r2);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    private List<MediationAdapterRouterListenerWrapper> getShowingListenerWrappers(String r5) {
        ArrayList r0 = new ArrayList();
        Object r1 = this.listenersLock;
        monitor-enter(r1);
        List<MediationAdapterRouterListenerWrapper> r6 = getListenerWrappers(r5);     // Catch: Throwable -> L19
        if (r6 != null) goto L7;
    L16:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return null;
    L7:
        if (r6.size() <= 0) goto L16;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();     // Catch: Throwable -> L19
    L10:
        if (r7.hasNext() == false) goto L14;
        MediationAdapterRouterListenerWrapper r2 = r7.next();     // Catch: Throwable -> L19
        if (isAdShowing(r2.getAdapter()) == false) goto L10;
        r0.add(r2);     // Catch: Throwable -> L19
        goto L10
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return r0;
    L19:
        th = move-exception;
        throw th;
    }

    private boolean isAdLoaded(MaxAdapter r2) {
        return this.loadedAdapters.contains(r2);
    }

    private boolean isAdShowing(MaxAdapter r2) {
        return this.showingAdapters.contains(r2);
    }

    public void addAdViewAdapter(MaxAdapter r7, MaxAdViewAdapterListener r8, String r9, View r10) {
        addAdapter(r7, r8, r9, RouterAdLoadType.ADVIEW, r10);
    }

    public void addAppOpenAdapter(MaxAdapter r7, MaxAppOpenAdapterListener r8, String r9) {
        addAdapter(r7, r8, r9, RouterAdLoadType.APPOPEN, null);
    }

    public void addInterstitialAdapter(MaxAdapter r7, MaxInterstitialAdapterListener r8, String r9) {
        addAdapter(r7, r8, r9, RouterAdLoadType.INTERSTITIAL, null);
    }

    public void addRewardedAdapter(MaxAdapter r7, MaxRewardedAdapterListener r8, String r9) {
        addAdapter(r7, r8, r9, RouterAdLoadType.REWARDED, null);
    }

    public void addShowingAdapter(MaxAdapter r2) {
        this.showingAdapters.add(r2);
    }

    protected MaxReward getReward(String r3) {
        Object r0 = this.listenersLock;
        monitor-enter(r0);
        List<MediationAdapterRouterListenerWrapper> r4 = getListenerWrappers(r3);     // Catch: Throwable -> L16
        if (r4 != null) goto L7;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return MaxRewardImpl.createDefault();
    L7:
        if (r4.size() <= 0) goto L13;
        MaxAdapter r5 = r4.get(0).getAdapter();     // Catch: Throwable -> L16
        if ((r5 instanceof MediationAdapterBase) == false) goto L13;
        MaxReward r6 = ((MediationAdapterBase) r5).getReward();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r6;
    L16:
        th = move-exception;
        throw th;
    }

    abstract void initialize(MaxAdapterInitializationParameters r1, Activity r2, MaxAdapter.OnCompletionListener r3);

    protected void log(String r3) {
        k r0 = this.mSdk;
        if (r0 == null) goto L8;
        r0.L();
        if (t.a() == false) goto L9;
        this.mSdk.L().d(this.mTag, r3);
        return;
    L9:
        return;
    }

    protected void log(String r3, Throwable r4) {
        k r0 = this.mSdk;
        if (r0 == null) goto L8;
        r0.L();
        if (t.a() == false) goto L9;
        this.mSdk.L().a(this.mTag, r3, r4);
        return;
    L9:
        return;
    }

    protected void onAdClicked(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView clicked");
        ((MaxAdViewAdapterListener) r2).onAdViewAdClicked();
        goto L8
    L17:
        log("Rewarded clicked");
        ((MaxRewardedAdapterListener) r2).onRewardedAdClicked();
        goto L8
    L14:
        log("App open clicked");
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdClicked();
        goto L8
    L11:
        log("Interstitial clicked");
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdClicked();
        goto L8
    L37:
        return;
    }

    protected void onAdDisplayFailed(String r4, MaxAdapterError r5) {
        List<MediationAdapterRouterListenerWrapper> r6 = getShowingListenerWrappers(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r7.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView failed to display with error: " + r5.toString());
        ((MaxAdViewAdapterListener) r2).onAdViewAdDisplayFailed(r5);
        goto L8
    L17:
        log("Rewarded failed to display with error: " + r5.toString());
        ((MaxRewardedAdapterListener) r2).onRewardedAdDisplayFailed(r5);
        goto L8
    L14:
        log("App open failed to display with error: " + r5.toString());
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdDisplayFailed(r5);
        goto L8
    L11:
        log("Interstitial failed to display with error: " + r5.toString());
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdDisplayFailed(r5);
        goto L8
    L37:
        return;
    }

    protected void onAdDisplayed(String r2) {
        onAdDisplayed(r2, null);
    }

    protected void onAdDisplayed(String r4, @Nullable Bundle r5) {
        List<MediationAdapterRouterListenerWrapper> r6 = getShowingListenerWrappers(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r7.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView shown");
        ((MaxAdViewAdapterListener) r2).onAdViewAdDisplayed(r5);
        goto L8
    L17:
        log("Rewarded shown");
        ((MaxRewardedAdapterListener) r2).onRewardedAdDisplayed(r5);
        goto L8
    L14:
        log("App open shown");
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdDisplayed(r5);
        goto L8
    L11:
        log("Interstitial shown");
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdDisplayed(r5);
        goto L8
    L37:
        return;
    }

    protected void onAdHidden(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView hidden");
        ((MaxAdViewAdapterListener) r2).onAdViewAdHidden();
        goto L8
    L17:
        log("Rewarded hidden");
        ((MaxRewardedAdapterListener) r2).onRewardedAdHidden();
        goto L8
    L14:
        log("App open hidden");
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdHidden();
        goto L8
    L11:
        log("Interstitial hidden");
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdHidden();
        goto L8
    L37:
        return;
    }

    protected void onAdLoadFailed(String r4, MaxAdapterError r5) {
        List<MediationAdapterRouterListenerWrapper> r6 = getLoadingListenerWrappers(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r7.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView failed to load with error: " + r5.toString());
        ((MaxAdViewAdapterListener) r2).onAdViewAdLoadFailed(r5);
        goto L8
    L17:
        log("Rewarded failed to load with error: " + r5.toString());
        ((MaxRewardedAdapterListener) r2).onRewardedAdLoadFailed(r5);
        goto L8
    L14:
        log("App open failed to load with error: " + r5.toString());
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdLoadFailed(r5);
        goto L8
    L11:
        log("Interstitial failed to load with error: " + r5.toString());
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdLoadFailed(r5);
        goto L8
    L37:
        return;
    }

    protected void onAdLoaded(String r2) {
        onAdLoaded(r2, null);
    }

    protected void onAdLoaded(String r5, @Nullable Bundle r6) {
        List<MediationAdapterRouterListenerWrapper> r7 = getLoadingListenerWrappers(r5);
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.size() <= 0) goto L36;
        Iterator<MediationAdapterRouterListenerWrapper> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L37;
        MediationAdapterRouterListenerWrapper r0 = r8.next();
        this.loadedAdapters.add(r0.getAdapter());
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 == RouterAdLoadType.INTERSTITIAL) goto L11;
        if (r1 == RouterAdLoadType.APPOPEN) goto L14;
        if (r1 == RouterAdLoadType.REWARDED) goto L17;
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView loaded");
        ((MaxAdViewAdapterListener) r2).onAdViewAdLoaded(r0.getAdView(), r6);
        goto L8
    L17:
        log("Rewarded loaded");
        ((MaxRewardedAdapterListener) r2).onRewardedAdLoaded(r6);
        goto L8
    L14:
        log("App open loaded");
        ((MaxAppOpenAdapterListener) r2).onAppOpenAdLoaded(r6);
        goto L8
    L11:
        log("Interstitial loaded");
        ((MaxInterstitialAdapterListener) r2).onInterstitialAdLoaded(r6);
        goto L8
    L37:
        return;
    }

    protected void onAdViewAdCollapsed(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L18;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L19;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView collapsed");
        ((MaxAdViewAdapterListener) r2).onAdViewAdCollapsed();
        goto L8
    L19:
        return;
    }

    protected void onAdViewAdExpanded(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L18;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L19;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 != RouterAdLoadType.ADVIEW) goto L8;
        log("AdView expanded");
        ((MaxAdViewAdapterListener) r2).onAdViewAdExpanded();
        goto L8
    L19:
        return;
    }

    @Deprecated
    protected void onRewardedAdVideoCompleted(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L18;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L19;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 != RouterAdLoadType.REWARDED) goto L8;
        log("Rewarded video completed");
        ((MaxRewardedAdapterListener) r2).onRewardedAdVideoCompleted();
        goto L8
    L19:
        return;
    }

    @Deprecated
    protected void onRewardedAdVideoStarted(String r4) {
        List<MediationAdapterRouterListenerWrapper> r5 = getShowingListenerWrappers(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L18;
        Iterator<MediationAdapterRouterListenerWrapper> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L19;
        MediationAdapterRouterListenerWrapper r0 = r6.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 != RouterAdLoadType.REWARDED) goto L8;
        log("Rewarded video started");
        ((MaxRewardedAdapterListener) r2).onRewardedAdVideoStarted();
        goto L8
    L19:
        return;
    }

    protected void onUserRewarded(String r4, MaxReward r5) {
        List<MediationAdapterRouterListenerWrapper> r6 = getShowingListenerWrappers(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.size() <= 0) goto L18;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L19;
        MediationAdapterRouterListenerWrapper r0 = r7.next();
        RouterAdLoadType r1 = r0.getLoadType();
        MaxAdapterListener r2 = r0.getListener();
        if (r1 != RouterAdLoadType.REWARDED) goto L8;
        log("Rewarded user with reward: " + r5);
        ((MaxRewardedAdapterListener) r2).onUserRewarded(r5);
        goto L8
    L19:
        return;
    }

    public void removeAdapter(MaxAdapter r6, String r7) {
        this.loadedAdapters.remove(r6);
        this.showingAdapters.remove(r6);
        Object r0 = this.listenersLock;
        monitor-enter(r0);
        List<MediationAdapterRouterListenerWrapper> r8 = this.listeners.get(r7);     // Catch: Throwable -> L18
        if (r8 != null) goto L7;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L7:
        if (r8.size() <= 0) goto L16;
        MediationAdapterRouterListenerWrapper r1 = null;
        Iterator<MediationAdapterRouterListenerWrapper> r2 = r8.iterator();     // Catch: Throwable -> L18
    L10:
        if (r2.hasNext() == false) goto L14;
        MediationAdapterRouterListenerWrapper r3 = r2.next();     // Catch: Throwable -> L18
        if (r3.getAdapter() != r6) goto L10;
        r1 = r3;
    L14:
        if (r1 == null) goto L16;
        r8.remove(r1);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    protected boolean shouldAlwaysRewardUser(String r4) {
        Object r0 = this.listenersLock;
        monitor-enter(r0);
        List<MediationAdapterRouterListenerWrapper> r5 = getListenerWrappers(r4);     // Catch: Throwable -> L15
        if (r5 != null) goto L7;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L7:
        if (r5.size() <= 0) goto L13;
        MaxAdapter r6 = r5.get(0).getAdapter();     // Catch: Throwable -> L15
        if ((r6 instanceof MediationAdapterBase) == false) goto L13;
        boolean r7 = ((MediationAdapterBase) r6).shouldAlwaysRewardUser();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r7;
    L15:
        th = move-exception;
        throw th;
    }

    public void updateAdView(View r4, String r5) {
        Object r0 = this.listenersLock;
        monitor-enter(r0);
        List<MediationAdapterRouterListenerWrapper> r6 = getListenerWrappers(r5);     // Catch: Throwable -> L16
        if (r6 != null) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (r6.size() <= 0) goto L14;
        Iterator<MediationAdapterRouterListenerWrapper> r7 = r6.iterator();     // Catch: Throwable -> L16
    L10:
        if (r7.hasNext() == false) goto L14;
        MediationAdapterRouterListenerWrapper r1 = r7.next();     // Catch: Throwable -> L16
        if (r1.getAdView() != null) goto L10;
        r1.setAdView(r4);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
