package com.tradplus.ads.base.config;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.bean.UserValueInfo;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class UserValueGroupManager {
    private static ConcurrentHashMap<String, UserValueGroupManager> uvaManagerMap;
    private int ecpm_type;
    private int impTimes;
    private String mAdUnitId;
    private ArrayList<Double> mImpressionEcpm;
    private int status;
    private UserValueInfo userValueInfo;
    private float uvaEcpm;

    static {
        uvaManagerMap = new ConcurrentHashMap();
    }

    private UserValueGroupManager(String r2) {
        this.uvaEcpm = 0.0f;
        this.impTimes = 1;
        this.mAdUnitId = r2;
    }

    static /* synthetic */ String access$000(UserValueGroupManager r0) {
        return r0.mAdUnitId;
    }

    static /* synthetic */ ArrayList access$100(UserValueGroupManager r0) {
        return r0.mImpressionEcpm;
    }

    static /* synthetic */ float access$200(UserValueGroupManager r0) {
        return r0.uvaEcpm;
    }

    static /* synthetic */ UserValueInfo access$300(UserValueGroupManager r0) {
        return r0.userValueInfo;
    }

    public static synchronized UserValueGroupManager getInstance(String r3) {
        monitor-enter(UserValueGroupManager.class);
        UserValueGroupManager r1 = uvaManagerMap.get(r3);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new UserValueGroupManager(r3);     // Catch: Throwable -> L9
        r1.initStoreData();     // Catch: Throwable -> L9
        uvaManagerMap.put(r3, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(UserValueGroupManager.class);
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    private void initStoreData() {
        UserValueInfo r0 = TradPlusConfigUtils.getInstance().getUvaConfigByUnitId(this.mAdUnitId);     // Catch: Throwable -> L25
        this.userValueInfo = r0;     // Catch: Throwable -> L25
        if (r0 == null) goto L35;
        this.status = r0.getStatus();     // Catch: Throwable -> L25
        this.ecpm_type = this.userValueInfo.getEcpm_type();     // Catch: Throwable -> L25
        this.impTimes = this.userValueInfo.getImp_times();     // Catch: Throwable -> L25
        if (this.userValueInfo.getEcpmList() == null) goto L16;
        ArrayList<Double> r1 = this.userValueInfo.getImpressionEcpm();     // Catch: Throwable -> L25
        if (r1 == null) goto L16;
        if (this.mImpressionEcpm != null) goto L16;
        this.mImpressionEcpm = new ArrayList();     // Catch: Throwable -> L25
        Iterator<Double> r2 = r1.iterator();     // Catch: Throwable -> L25
    L12:
        if (r2.hasNext() == false) goto L16;
        Double r3 = r2.next();     // Catch: Throwable -> L25
        if (r3 == null) goto L12;
        this.mImpressionEcpm.add(Double.valueOf(r3.doubleValue()));     // Catch: Throwable -> L25
    L16:
        int r4 = this.status;     // Catch: Throwable -> L25
        if (r4 != 2) goto L20;
        setDevUvaEcpm(this.mAdUnitId);     // Catch: Throwable -> L25
    L23:
        LogUtil.show("UserValueGroup checkOpen Store adUnitId : " + this.mAdUnitId + ", uvaConfigByUnitId : " + this.userValueInfo.toString());     // Catch: Throwable -> L25
        return;
    L20:
        if (r4 != 1) goto L22;
        this.uvaEcpm = this.userValueInfo.getUvaEcpm();     // Catch: Throwable -> L25
        goto L23
    L22:
        TradPlusConfigUtils.getInstance().clearUvaConfig();     // Catch: Throwable -> L25
        goto L23
    L35:
        return;
    L25:
        th = move-exception;
        th.printStackTrace();
    }

    public void calculateUvaEcpm(double r8) {
        if (this.status != 0) goto L6;
        return;
    L6:
        if (this.mImpressionEcpm != null) goto L8;
        this.mImpressionEcpm = new ArrayList();
    L8:
        int r0 = this.mImpressionEcpm.size();
        this.mImpressionEcpm.add(Double.valueOf(r8));
        if (r0 < this.impTimes) goto L11;
        this.mImpressionEcpm.remove(0);
    L11:
        double r1 = 0.0d;
        int r3 = 1;
        if (this.status != 1) goto L23;
        if (this.ecpm_type != 1) goto L23;
        int r9 = this.mImpressionEcpm.size();     // Catch: Throwable -> L32
        int r4 = 0;
    L17:
        if (r4 >= r9) goto L19;
        r1 = r1 + this.mImpressionEcpm.get(r4).doubleValue();     // Catch: Throwable -> L32
        r4 = r4 + 1;     // Catch: Throwable -> L32
        goto L17
    L19:
        if (r0 <= 0) goto L21;
        r1 = r1 / ((double) r9);     // Catch: Throwable -> L32
    L21:
        this.uvaEcpm = (float) r1;     // Catch: Throwable -> L32
    L23:
        if (this.status != 1) goto L35;
        if (this.ecpm_type != 2) goto L35;
        this.uvaEcpm = this.mImpressionEcpm.get(0).floatValue();     // Catch: Throwable -> L32
        if (this.mImpressionEcpm.size() <= 1) goto L35;
    L28:
        if (r3 >= this.mImpressionEcpm.size()) goto L35;
        this.uvaEcpm = (float) Math.max(this.mImpressionEcpm.get(r3).doubleValue(), this.uvaEcpm);     // Catch: Throwable -> L32
        r3 = r3 + 1;
    L35:
        if (this.uvaEcpm <= 9999.0f) goto L37;
        this.uvaEcpm = 9999.0f;
    L37:
        TPTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
        return;
    L32:
        th = move-exception;
        th.printStackTrace();
        goto L35
    }

    public boolean checkUvaGroupStatus(ConfigResponse r2) {
        if (r2 == null) goto L9;
        ConfigResponse.UvaEcpmBean r3 = r2.getUva_config();
        if (r3 == null) goto L9;
        if (r3.getStatus() == 0) goto L9;
        return true;
    L9:
        this.impTimes = 1;
        this.uvaEcpm = 0.0f;
        this.mImpressionEcpm = null;
        this.status = 0;
        this.userValueInfo = null;
        TradPlusConfigUtils.getInstance().clearUvaConfig();
        return false;
    }

    public String getConfigEcpmUid(ConfigResponse r5) {
        String r0 = this.mAdUnitId;
        if (r5 != null) goto L5;
        return r0;
    L5:
        ConfigResponse.UvaEcpmBean r6 = r5.getUva_config();
        if (r6 != null) goto L10;
        return this.mAdUnitId;
    L10:
        if (r6.getStatus() == 0) goto L12;
        float r1 = r6.getEcpm_min();
        float r7 = r6.getEcpm_max();
        if (r1 == 0.0f) goto L16;
    L17:
        r0 = r1 + "_" + r7 + "_" + this.mAdUnitId;
    L18:
        LogUtil.show("UserValueGroup getConfigEcpmUid configByEcpmUid:" + r0);
        return r0;
    L16:
        if (r7 == 0.0f) goto L18;
    L12:
        return this.mAdUnitId;
    }

    public float getUvaEcpm() {
        if (this.status != 2) goto L6;
        setDevUvaEcpm(this.mAdUnitId);
    L6:
        return this.uvaEcpm;
    }

    public String matchConfigByEcpmUid() {
        String r0 = this.mAdUnitId;
        UserValueInfo r1 = this.userValueInfo;     // Catch: Throwable -> L20
        if (r1 != null) goto L6;
    L22:
        LogUtil.show("UserValueGroup matchConfigByEcpmUid configByEcpmUid:" + r0 + ", uvaEcpm :" + this.uvaEcpm);
        return r0;
    L6:
        if (this.status == 0) goto L22;
        ArrayList<UserValueInfo.EcpmList> r2 = r1.getEcpmList();     // Catch: Throwable -> L20
        if (r2 == null) goto L22;
        Iterator<UserValueInfo.EcpmList> r3 = r2.iterator();     // Catch: Throwable -> L20
    L11:
        if (r3.hasNext() == false) goto L22;
        UserValueInfo.EcpmList r4 = r3.next();     // Catch: Throwable -> L20
        if (r4 == null) goto L11;
        float r5 = r4.getMin();     // Catch: Throwable -> L20
        float r6 = r4.getMax();     // Catch: Throwable -> L20
        String r7 = r4.getPriceRange();     // Catch: Throwable -> L20
        float r8 = this.uvaEcpm;     // Catch: Throwable -> L20
        if (r8 >= r6) goto L11;
        if (r8 < r5) goto L11;
        r0 = r7;
    L20:
        th = move-exception;
        th.printStackTrace();
        goto L22
    }

    public synchronized void putConfigByEcpmUidToLocal(final Context r9, final ConfigResponse r10) {
        monitor-enter(this);
        if (r10 != null) goto L46;
        monitor-exit(this);
        return;
    L46:
        final String r0 = this.mAdUnitId;     // Catch: Throwable -> L41
        if (this.userValueInfo != null) goto L9;
        this.userValueInfo = new UserValueInfo();     // Catch: Throwable -> L41
    L9:
        ConfigResponse.UvaEcpmBean r1 = r10.getUva_config();     // Catch: Throwable -> L41
        if (r1 == null) goto L38;
        int r2 = r1.getStatus();     // Catch: Throwable -> L41
        this.status = r2;     // Catch: Throwable -> L41
        this.userValueInfo.setStatus(r2);     // Catch: Throwable -> L41
        if (this.status != 2) goto L14;
        setDevUvaEcpm(this.mAdUnitId);     // Catch: Throwable -> L41
    L14:
        int r3 = r1.getImp_times();     // Catch: Throwable -> L41
        this.impTimes = r3;     // Catch: Throwable -> L41
        this.userValueInfo.setImp_times(r3);     // Catch: Throwable -> L41
        int r4 = r1.getEcpm_type();     // Catch: Throwable -> L41
        this.ecpm_type = r4;     // Catch: Throwable -> L41
        this.userValueInfo.setEcpm_type(r4);     // Catch: Throwable -> L41
        float r5 = r1.getEcpm_max();     // Catch: Throwable -> L41
        if (r5 <= 9999.0f) goto L17;
        r5 = 9999.0f;
    L17:
        this.userValueInfo.setEcpmMax(r5);     // Catch: Throwable -> L41
        float r6 = r1.getEcpm_min();     // Catch: Throwable -> L41
        if (r6 >= 0.0f) goto L20;
        r6 = 0.0f;
    L20:
        this.userValueInfo.setEcpmMin(r6);     // Catch: Throwable -> L41
        this.userValueInfo.setUvaEcpm(this.uvaEcpm);     // Catch: Throwable -> L41
        this.userValueInfo.setUvaEcpmRange(r6 + "-" + r5);     // Catch: Throwable -> L41
        this.userValueInfo.setImpressionEcpm(this.mImpressionEcpm);     // Catch: Throwable -> L41
        if (r6 == 0.0f) goto L23;
    L24:
        r0 = r6 + "_" + r5 + "_" + this.mAdUnitId;     // Catch: Throwable -> L41
    L25:
        this.userValueInfo.setConfigByEcpmUid(r0);     // Catch: Throwable -> L41
        ArrayList<ConfigResponse.EcpmList> r7 = r1.getEcpm_list();     // Catch: Throwable -> L36
        ArrayList<UserValueInfo.EcpmList> r8 = new ArrayList();     // Catch: Throwable -> L36
        if (r7 == null) goto L34;
        Iterator<ConfigResponse.EcpmList> r11 = r7.iterator();     // Catch: Throwable -> L36
    L30:
        if (r11.hasNext() == false) goto L34;
        ConfigResponse.EcpmList r12 = r11.next();     // Catch: Throwable -> L36
        if (r12 == null) goto L30;
        UserValueInfo.EcpmList r13 = new UserValueInfo.EcpmList();     // Catch: Throwable -> L36
        float r14 = r12.getMax();     // Catch: Throwable -> L36
        float r15 = r12.getMin();     // Catch: Throwable -> L36
        String r16 = r15 + "_" + r14 + "_" + this.mAdUnitId;     // Catch: Throwable -> L36
        r13.setMax(r14);     // Catch: Throwable -> L36
        r13.setMin(r15);     // Catch: Throwable -> L36
        r13.setPriceRange(r16);     // Catch: Throwable -> L36
        r8.add(r13);     // Catch: Throwable -> L36
    L34:
        this.userValueInfo.setEcpmList(r8);     // Catch: Throwable -> L36
        LogUtil.show("UserValueGroup putConfigByEcpmUidToLocal，userValueInfo：" + this.userValueInfo.toString());     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L41
        goto L38
    L23:
        if (r5 == 0.0f) goto L25;
    L38:
        TPTaskManager.getInstance().runNormalTask(new AnonymousClass3(this, r9, r0, r10));     // Catch: Throwable -> L41
        monitor-exit(this);
        return;
    L41:
        th = move-exception;
        throw th;
    }

    public void setDevUvaEcpm(final String r4) {
        Map<String, Map<String, String>> r1 = SegmentUtils.customPlacementMap;     // Catch: Throwable -> L20
        if (r1 == null) goto L16;
        if (TextUtils.isEmpty(r4) == true) goto L16;
        Map<String, String> r2 = r1.get(r4);     // Catch: Throwable -> L20
        if (r2 == null) goto L16;
        if (r2.containsKey("uva_ecpm") == false) goto L16;
        String r0 = r2.get("uva_ecpm");     // Catch: Throwable -> L20
        if (TextUtils.isEmpty(r0) == true) goto L16;
        if (r0 == null) goto L16;
        this.uvaEcpm = Float.parseFloat(r0);     // Catch: Throwable -> L20
    L16:
        if (this.uvaEcpm <= 9999.0f) goto L18;
        this.uvaEcpm = 9999.0f;     // Catch: Throwable -> L20
    L18:
        TPTaskManager.getInstance().runNormalTask(new AnonymousClass2(this, r4));     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        th.printStackTrace();
    }
}
