package com.tradplus.ads.base.network;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.common.TPDataManager;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPUrlGenerator extends TPAdUrlGenerator {
    public TPUrlGenerator(Context r1) {
        super(r1);
    }

    public void generateCallback(Map<String, String> r5) {
        if (r5 == null) goto L24;
        Iterator<String> r0 = r5.keySet().iterator();     // Catch: Exception -> L12
    L5:
        if (r0.hasNext() == false) goto L25;
        String r1 = r0.next();     // Catch: Exception -> L12
        if (r1 == null) goto L5;
        if (r5.get(r1) == null) goto L5;
        getParamMap().put(r1, r5.get(r1));     // Catch: Exception -> L12
        goto L5
    L25:
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void generateConfig() {
        setApiVersion("1.2");
        addBaseParams(TPDataManager.getInstance(), false);
        addDefaultMap(TPDataManager.getInstance());
        addCustomMapParams();
        addUvaEcpm();
    }

    public void generateCrossConfig() {
        setApiVersion("1.2");
        addCPBaseParams(TPDataManager.getInstance());
        addSegmentChannel();
    }

    public void generateOpen() {
        setApiVersion("1.2");
        addBaseParams(TPDataManager.getInstance(), true);
        addCustomMapParamsToOpen();
    }

    public void generatePrivacy() {
        setApiVersion("1.2");
        addPrivacyParams(TPDataManager.getInstance());
    }

    public void generateTools(String r3) {
        setApiVersion("1.2");
        addBaseParams(TPDataManager.getInstance(), false);
        addDefaultMap(TPDataManager.getInstance());
        addCustomMapParams();
        if (TextUtils.isEmpty(r3) == true) goto L6;
        addParam("networkid", r3);
        return;
    }
}
