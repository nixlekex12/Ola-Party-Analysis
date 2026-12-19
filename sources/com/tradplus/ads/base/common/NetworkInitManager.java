package com.tradplus.ads.base.common;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkInitManager {
    public static boolean isOpenInit = true;
    private TPOpenResponse openResponse;

    static {
    }

    public NetworkInitManager(TPOpenResponse r1) {
        this.openResponse = r1;
    }

    private synchronized TPInitMediation create(String r1) {
        monitor-enter(this);
        TPInitMediation r2 = internalCreate(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L11
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    private TPInitMediation internalCreate(String r6) {
        Class<?> r7 = Class.forName(r6);
        Constructor<?> r1 = r7.getDeclaredConstructor(new Class[0]);
        r1.setAccessible(true);
        Object r2 = r1.newInstance(new Object[0]);
        Method r8 = r7.getDeclaredMethod("getInstance", new Class[0]);
        r8.setAccessible(true);
        return (TPInitMediation) r8.invoke(r2, new Object[0]);
    }

    public static void setOpenInit(boolean r0) {
        isOpenInit = r0;
    }

    public void checkClassAndInit() {
        if (this.openResponse.isCa() == false) goto L5;
        return;
    L5:
        if (this.openResponse.isUe() == false) goto L7;
        return;
    L7:
        if (isOpenInit == true) goto L9;
        return;
    L9:
        if (TestDeviceUtil.getInstance().isTools() == true) goto L39;
        ArrayList<TPOpenResponse.NetworkInitBean> r0 = this.openResponse.getNetworkinit();
        if (r0 == null) goto L38;
        Iterator<TPOpenResponse.NetworkInitBean> r1 = r0.iterator();
    L15:
        if (r1.hasNext() == false) goto L40;
        TPOpenResponse.NetworkInitBean r2 = r1.next();
        String r3 = r2.getInitManagerName();
        int r4 = r2.getId();
        if (TextUtils.isEmpty(r3) == true) goto L15;
        TPInitMediation r5 = create(r3);     // Catch: Throwable -> L23
        if (r5 == null) goto L20;
        r5.initMediationSDK(r4, r2.getConfig());     // Catch: Throwable -> L23
        goto L15
    L20:
        String r6 = RequestUtils.getInstance().getCustomAs(r4 + "");     // Catch: Throwable -> L23
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.OPEN_NOTFOUNT_ADAPTER, r6 + " Adapter，请开发者根据自动打包平台正确引入Adapter。");     // Catch: Throwable -> L23
        goto L15
    L40:
        return;
    L38:
        return;
    }
}
