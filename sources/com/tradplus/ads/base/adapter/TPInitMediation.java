package com.tradplus.ads.base.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.pushcenter.reqeust.InitNetworkRequest;
import com.tradplus.ads.pushcenter.utils.PushMessageUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPInitMediation {
    public static Map<String, Boolean> isInitMap;
    private String adapterVersion;
    public Runnable checkResultRunnable;
    public Map<String, ArrayList<InitCallback>> initCallbackMap;
    protected long initStartTime;
    protected String initState;
    protected boolean isOpenPersonalizedAd;
    protected String networkId;

    public interface InitCallback {
        void onFailed(String r1, String r2);

        void onSuccess();
    }

    static {
        isInitMap = new HashMap();
    }

    public TPInitMediation() {
        this.initCallbackMap = new HashMap();
        this.isOpenPersonalizedAd = true;
        this.initState = "3";
        this.initStartTime = System.currentTimeMillis();
        this.checkResultRunnable = new AnonymousClass1(this);
        this.adapterVersion = "";
    }

    public static synchronized boolean isInited(String r2) {
        monitor-enter(TPInitMediation.class);
        if (isInitMap.get(r2) == null) goto L7;
        boolean r3 = true;
    L8:
        monitor-exit(TPInitMediation.class);
        return r3;
    L7:
        r3 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public String getAdapterVersionCode() {
        Field r0 = Class.forName(getClass().getPackage().getName() + ".BuildConfig").getField("VERSION_NAME");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        return (String) r0.get(this);
    L4:
        return "";
    }

    public abstract String getNetworkVersionCode();

    public abstract String getNetworkVersionName();

    public final Context getValidContext() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        Context r1 = GlobalTradPlus.getInstance().getContext();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    public String getVersionString(Class r1, String r2) {
        Field r3 = r1.getField(r2);     // Catch: Throwable -> L4
        r3.setAccessible(true);     // Catch: Throwable -> L4
        return (String) r3.get(this);
    L4:
        th = move-exception;
        th.printStackTrace();
        return "";
    }

    public synchronized boolean hasInit(String r5, InitCallback r6) {
        monitor-enter(this);
        ArrayList<InitCallback> r0 = this.initCallbackMap.get(r5);     // Catch: Throwable -> L14
        boolean r1 = false;
        if (r0 == null) goto L6;
        int r2 = r0.size();     // Catch: Throwable -> L14
    L7:
        putInitMap(r5, r6);     // Catch: Throwable -> L14
        if (r2 == 0) goto L10;
        r1 = true;
    L10:
        if (r1 == true) goto L12;
        TPTaskManager.getInstance().getThreadHandler().postDelayed(this.checkResultRunnable, 60000);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return r1;
    L6:
        r2 = 0;
    L14:
        th = move-exception;
        throw th;
    }

    public final void initMediationSDK(int r3, ConfigResponse.WaterfallBean.ConfigBean r4) {
        this.networkId = r3 + "";
        this.initState = "1";
        HashMap r5 = new HashMap();
        r5.putAll(GlobalTradPlus.getInstance().getLocalParam());
        initSDK(getValidContext(), r5, JSONHelper.beanToMap(r4), new AnonymousClass2(this));
    }

    public abstract void initSDK(Context r1, Map<String, Object> r2, Map<String, String> r3, InitCallback r4);

    public void postDelayResult(final String r3, long r4) {
        new Handler().postDelayed(new AnonymousClass3(this, r3), r4);
    }

    public String printAdapterVersion() {
        Class<?> r1 = Class.forName(getClass().getPackage().getName() + ".BuildConfig");     // Catch: Throwable -> L10
        Field r2 = r1.getField("VERSION_NAME");     // Catch: Throwable -> L10
        Field r3 = r1.getField("NETWORK_VERSION");     // Catch: Throwable -> L10
        r2.setAccessible(true);     // Catch: Throwable -> L10
        r3.setAccessible(true);     // Catch: Throwable -> L10
        this.adapterVersion = (String) r2.get(this);     // Catch: Throwable -> L10
        String r4 = (String) r3.get(this);     // Catch: Throwable -> L10
        String r5 = getNetworkVersionCode();     // Catch: Throwable -> L10
        if (CustomLogUtils.getInstance().isLogCNLanguage() == false) goto L7;
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L10
        r6.append("当前集成的源为");     // Catch: Throwable -> L10
        r6.append(getNetworkVersionName());     // Catch: Throwable -> L10
        r6.append("，adapter版本为");     // Catch: Throwable -> L10
        r6.append(this.adapterVersion);     // Catch: Throwable -> L10
        r6.append("，适配三方版本为");     // Catch: Throwable -> L10
        r6.append(r4);     // Catch: Throwable -> L10
        r6.append("，当前集成的三方版本为");     // Catch: Throwable -> L10
        r6.append(r5);     // Catch: Throwable -> L10
    L8:
        Log.i("TradPlusLog", r6.toString());     // Catch: Throwable -> L10
        return r4;
    L7:
        r6 = new StringBuilder();     // Catch: Throwable -> L10
        r6.append("The currently integrated ad platform is ");     // Catch: Throwable -> L10
        r6.append(getNetworkVersionName());     // Catch: Throwable -> L10
        r6.append("，\nthe adapter version is ");     // Catch: Throwable -> L10
        r6.append(this.adapterVersion);     // Catch: Throwable -> L10
        r6.append("，\nadapted to the ad platform version is ");     // Catch: Throwable -> L10
        r6.append(r4);     // Catch: Throwable -> L10
        r6.append("，\nthe currently integrated ad platform version is ");     // Catch: Throwable -> L10
        r6.append(r5);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.printStackTrace();
        return "";
    }

    public synchronized void putInitMap(String r2, InitCallback r3) {
        monitor-enter(this);
        ArrayList<InitCallback> r0 = this.initCallbackMap.get(r2);     // Catch: Throwable -> L9
        if (r0 != null) goto L6;
        r0 = new ArrayList();     // Catch: Throwable -> L9
    L6:
        r0.add(r3);     // Catch: Throwable -> L9
        this.initCallbackMap.put(r2, r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void putInited(String r3) {
        monitor-enter(this);
        isInitMap.put(r3, Boolean.TRUE);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void removeInited(String r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.isOpenPersonalizedAd == GlobalTradPlus.getInstance().isOpenPersonalizedAd()) goto L6;
        isInitMap.remove(r3);     // Catch: Throwable -> L9
    L6:
        this.isOpenPersonalizedAd = GlobalTradPlus.getInstance().isOpenPersonalizedAd();     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public void sendInitRequest(boolean r7, String r8, String r9) {
        InitNetworkRequest r0 = new InitNetworkRequest(getValidContext(), PushMessageUtils.PushStatus.EV_REQ_INIT_RESULT.getValue());
        r0.setLt((System.currentTimeMillis() - this.initStartTime) + "");
        r0.setCf(r8);
    L14:
        th = move-exception;
        th.printStackTrace();
    L16:
        if (r7 == false) goto L18;
        String r10 = "1";
    L19:
        r0.setEc(r10);
        TPPushCenter.getInstance().saveEvent(r0);
        return;
    L18:
        r10 = "2";
        goto L19
    L4:
        if (TextUtils.isEmpty(this.networkId) == true) goto L6;
    L12:
        r0.setAs(this.networkId);     // Catch: Throwable -> L14
        r0.setAsn(getNetworkVersionName());     // Catch: Throwable -> L14
        r0.setMsg("Adapter version:" + this.adapterVersion + ",Compatible version:" + r9 + ",Current version:" + getNetworkVersionCode());     // Catch: Throwable -> L14
        goto L16
    L6:
        if (TextUtils.isEmpty(this.adapterVersion) == true) goto L12;
        String[] r11 = this.adapterVersion.split("\\.");     // Catch: Throwable -> L14
        if (r11 == null) goto L12;
        if (r11.length <= 0) goto L12;
        this.networkId = r11[0];     // Catch: Throwable -> L14
        goto L12
    }

    public void sendResult(String r2, boolean r3) {
        sendResult(r2, r3, "", "");
    }

    public synchronized void sendResult(String r4, boolean r5, String r6, String r7) {
        monitor-enter(this);
        String r0 = printAdapterVersion();     // Catch: Throwable -> L24
        if (isInitMap.get(r4) != null) goto L6;
    L7:
        sendInitRequest(r5, this.initState, r0);     // Catch: Throwable -> L24
    L8:
        if (r5 == false) goto L10;
        putInited(r4);     // Catch: Throwable -> L24
    L10:
        TPTaskManager.getInstance().getThreadHandler().removeCallbacks(this.checkResultRunnable);     // Catch: Throwable -> L24
        ArrayList<InitCallback> r8 = this.initCallbackMap.get(r4);     // Catch: Throwable -> L24
        if (r8 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        if (r8.size() == 0) goto L22;
        InitCallback r1 = r8.get(0);     // Catch: Throwable -> L24
        if (r5 == false) goto L19;
        r1.onSuccess();     // Catch: Throwable -> L24
    L20:
        r8.remove(r1);     // Catch: Throwable -> L24
        goto L14
    L19:
        r1.onFailed(r6 + "", r7);     // Catch: Throwable -> L24
        goto L20
    L22:
        monitor-exit(this);
        return;
    L6:
        if (Boolean.FALSE.equals(isInitMap.get(r4)) == false) goto L8;
    L24:
        th = move-exception;
        throw th;
    }

    public void setInitState(String r1) {
        this.initState = r1;
    }

    public abstract void suportGDPR(Context r1, Map<String, Object> r2);

    public Boolean updateCCPA(Map<String, Object> r3) {
        if (r3.containsKey("CCPA") == false) goto L8;
        Object r4 = r3.get("CCPA");
        if ((r4 instanceof Boolean) == false) goto L10;
        boolean r5 = ((Boolean) r4).booleanValue();
        Log.i("privacylaws", "ccpa: " + r5);
        return Boolean.valueOf(r5);
    L10:
        return null;
    L8:
        return null;
    }

    public Boolean updateCOPPA(Map<String, Object> r3) {
        if (r3.containsKey("COPPA") == false) goto L8;
        Object r4 = r3.get("COPPA");
        if ((r4 instanceof Boolean) == false) goto L10;
        boolean r5 = ((Boolean) r4).booleanValue();
        Log.i("privacylaws", "coppa: " + r5);
        return Boolean.valueOf(r5);
    L10:
        return null;
    L8:
        return null;
    }

    public Boolean updateUserConsent(Map<String, Object> r6) {
        if (r6.containsKey("isue") == false) goto L16;
        boolean r0 = ((Boolean) r6.get("isue")).booleanValue();
        Log.i("privacylaws", "isEu: " + r0);
        if (r0 == false) goto L16;
        if (r6.containsKey("gdpr_consent") == false) goto L16;
        int r7 = ((Integer) r6.get("gdpr_consent")).intValue();
        Log.i("privacylaws", "updateUserConsent: " + r7);
        if (r7 != 0) goto L13;
        return Boolean.TRUE;
    L13:
        if (r7 == 1) goto L15;
    L17:
        Log.i("privacylaws", "updateUserConsent: " + r7);
        return null;
    L15:
        return Boolean.FALSE;
    L16:
        r7 = 2;
        goto L17
    }
}
