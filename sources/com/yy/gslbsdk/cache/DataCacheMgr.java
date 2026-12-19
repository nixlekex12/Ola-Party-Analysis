package com.yy.gslbsdk.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.yy.gslbsdk.db.DelayTB;
import com.yy.gslbsdk.db.ProbeTB;
import com.yy.gslbsdk.db.ResultTB;
import com.yy.gslbsdk.protocol.g;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final enum DataCacheMgr extends Enum<DataCacheMgr> {
    private static final /* synthetic */ DataCacheMgr[] $VALUES = null;
    public static final DataCacheMgr INSTANCE = null;
    private final String KEY_HIJACK_DATE;
    private String mCacheIdentity;
    private volatile com.yy.gslbsdk.device.b mCacheNetStatusInfo;
    private int mCountFailedDns;
    private int mCountLocalDns;
    private final HashMap<String, ArrayList<DelayTB>> mDelayCacheLower;
    private final HashMap<String, ArrayList<DelayTB>> mDelayCacheUpper;
    private final Map<String, Integer> mHitCacheNum;
    private final ConcurrentHashMap<String, ResultTB> mHttpDNSCache;
    private final Map<String, Integer> mInvokeApiNum;
    private List<Long> mListDnsCost;
    private final ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> mLocalDNSCache;
    private final List<ProbeTB> mProbeCache;

    static {
        DataCacheMgr r0 = new DataCacheMgr("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new DataCacheMgr[]{r0};
    }

    private DataCacheMgr(String r1, int r2) {
        super(r1, r2);
        this.KEY_HIJACK_DATE = "last_hijack_date";
        this.mLocalDNSCache = new ConcurrentHashMap();
        this.mHttpDNSCache = new ConcurrentHashMap();
        this.mProbeCache = new CopyOnWriteArrayList();
        this.mDelayCacheUpper = new HashMap();
        this.mDelayCacheLower = new HashMap();
        this.mInvokeApiNum = new HashMap();
        this.mHitCacheNum = new HashMap();
        this.mCacheNetStatusInfo = null;
        this.mCacheIdentity = null;
        this.mCountFailedDns = 0;
        this.mCountLocalDns = 0;
        this.mListDnsCost = new LinkedList();
    }

    public static DataCacheMgr valueOf(String r1) {
        return (DataCacheMgr) Enum.valueOf(DataCacheMgr.class, r1);
    }

    public static DataCacheMgr[] values() {
        return (DataCacheMgr[]) $VALUES.clone();
    }

    public void addDelay(DelayTB r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.getDelay() < 500) goto L16;
        HashMap<String, ArrayList<DelayTB>> r0 = this.mDelayCacheUpper;
        monitor-enter(r0);
        ArrayList<DelayTB> r1 = this.mDelayCacheUpper.get(r6.getHost());     // Catch: Throwable -> L13
        if (r1 != null) goto L10;
        r1 = new ArrayList();     // Catch: Throwable -> L13
        this.mDelayCacheUpper.put(r6.getHost(), r1);     // Catch: Throwable -> L13
    L10:
        r1.add(r6);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        HashMap<String, ArrayList<DelayTB>> r2 = this.mDelayCacheLower;
        monitor-enter(r2);
        ArrayList<DelayTB> r3 = this.mDelayCacheLower.get(r6.getHost());     // Catch: Throwable -> L24
        if (r3 != null) goto L21;
        r3 = new ArrayList();     // Catch: Throwable -> L24
        this.mDelayCacheLower.put(r6.getHost(), r3);     // Catch: Throwable -> L24
    L21:
        r3.add(r6);     // Catch: Throwable -> L24
        monitor-exit(r2);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public void addDnsCost(long r3) {
        if (this.mListDnsCost != null) goto L5;
        this.mListDnsCost = new LinkedList();
    L5:
        List<Long> r0 = this.mListDnsCost;
        monitor-enter(r0);
        this.mListDnsCost.add(Long.valueOf(r3));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void addFailedDnsCount() {
        this.mCountFailedDns++;
    }

    public synchronized void addHitCacheNum(String r3) {
        monitor-enter(this);
        int r0 = 0;
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mHitCacheNum.containsKey(r3) == false) goto L7;
        r0 = this.mHitCacheNum.get(r3).intValue();     // Catch: Throwable -> L10
    L7:
        this.mHitCacheNum.put(r3, Integer.valueOf(r0 + 1));     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized void addInvokeApiNum(String r3) {
        monitor-enter(this);
        int r0 = 0;
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mInvokeApiNum.containsKey(r3) == false) goto L7;
        r0 = this.mInvokeApiNum.get(r3).intValue();     // Catch: Throwable -> L10
    L7:
        this.mInvokeApiNum.put(r3, Integer.valueOf(r0 + 1));     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public void addLocalDnsCount() {
        this.mCountLocalDns++;
    }

    public void addProbe(ProbeTB r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.mProbeCache.contains(r2) == true) goto L8;
        this.mProbeCache.add(r2);
        return;
    }

    public synchronized void clearAllHitCacheNum() {
        monitor-enter(this);
        this.mHitCacheNum.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void clearAllInvokeApiNum() {
        monitor-enter(this);
        this.mInvokeApiNum.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void clearHitCacheNum(String r2) {
        monitor-enter(this);
        this.mHitCacheNum.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void clearInvokeApiNum(String r2) {
        monitor-enter(this);
        this.mInvokeApiNum.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void deleteAllDelay() {
        HashMap<String, ArrayList<DelayTB>> r0 = this.mDelayCacheLower;
        monitor-enter(r0);
        this.mDelayCacheLower.clear();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        HashMap<String, ArrayList<DelayTB>> r1 = this.mDelayCacheUpper;
        monitor-enter(r1);
        this.mDelayCacheUpper.clear();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        throw th;
    }

    public void deleteDelayByHostFromLower(String r3) {
        if (r3 == null) goto L11;
        HashMap<String, ArrayList<DelayTB>> r0 = this.mDelayCacheLower;
        monitor-enter(r0);
        this.mDelayCacheLower.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void deleteDelayByHostFromUpper(String r3) {
        if (r3 == null) goto L11;
        HashMap<String, ArrayList<DelayTB>> r0 = this.mDelayCacheUpper;
        monitor-enter(r0);
        this.mDelayCacheUpper.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void deleteHttpDNSFromMemCache(String r6) {
        this.mHttpDNSCache.remove(r6);     // Catch: Exception -> L5
        com.yy.gslbsdk.util.e.d("DataCacheMgr", String.format(Locale.US, "deleteHttpDNSCache host = %s, total = %d", new Object[]{r6, Integer.valueOf(this.mHttpDNSCache.size())}));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataCacheMgr", e);
    }

    public ProbeTB[] getALlProbe() {
        return (ProbeTB[]) this.mProbeCache.toArray(new ProbeTB[0]);
    }

    public ArrayList<DelayTB> getAllDelayLower() {
        ArrayList<DelayTB> r0 = new ArrayList();
        HashMap<String, ArrayList<DelayTB>> r1 = this.mDelayCacheLower;
        monitor-enter(r1);
        Iterator<Map.Entry<String, ArrayList<DelayTB>>> r2 = this.mDelayCacheLower.entrySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.addAll(r2.next().getValue());     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L10
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public ArrayList<DelayTB> getAllDelayUpper() {
        ArrayList<DelayTB> r0 = new ArrayList();
        HashMap<String, ArrayList<DelayTB>> r1 = this.mDelayCacheUpper;
        monitor-enter(r1);
        Iterator<Map.Entry<String, ArrayList<DelayTB>>> r2 = this.mDelayCacheUpper.entrySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.addAll(r2.next().getValue());     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L10
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> getAllLocalDNSFromCache() {
        return this.mLocalDNSCache;
    }

    public com.yy.gslbsdk.device.b getCachedNetStatusInfo() {
        if (this.mCacheNetStatusInfo != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.mCacheNetStatusInfo != null) goto L8;
        this.mCacheNetStatusInfo = com.yy.gslbsdk.device.a.b(com.yy.gslbsdk.util.c.a);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.mCacheNetStatusInfo;
    }

    public int getFailedDnsCount() {
        return this.mCountFailedDns;
    }

    public synchronized int getHitCacheNum(String r3) {
        monitor-enter(this);
        int r0 = 0;
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mHitCacheNum.containsKey(r3) == false) goto L7;
        r0 = this.mHitCacheNum.get(r3).intValue();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r0;
    }

    public int getHttpDNSFromCache(Context r5, String r6, String r7, com.yy.gslbsdk.protocol.b r8) {
        if (r8 == null) goto L15;
        ResultTB r0 = getHttpDNSFromMemCache(r6, r7);
        if (r0 != null) goto L10;
        List<ResultTB> r9 = com.yy.gslbsdk.db.a.u(r5).v(r6, r7);
        if (r9 == null) goto L10;
        if (r9.isEmpty() == true) goto L10;
        r0 = r9.get(0);
    L10:
        if (r0 == null) goto L13;
        r8.u(r0.getHost());
        r8.E(r0.getTtl());
        r8.v(r0.getIp());
        r8.s(r0.getCmd());
        r8.G(r0.getView());
        r8.F(r0.getUip());
        r8.C(r0.getSource());
        r8.z(r0.getServerId());
        r8.A(r0.getServerIp());
        r8.B(r0.getServerIpList());
        r8.t(r0.getEndTime());
        r8.y(r0.getUpdateTime() + ((long) ((r0.getTtl() * com.yy.gslbsdk.util.c.q) * 1000.0f)));
        return 0;
    L13:
        return 2;
    L15:
        return 5;
    }

    public ResultTB getHttpDNSFromMemCache(String r7, String r8) {
        ResultTB r1 = this.mHttpDNSCache.get(r8);     // Catch: Exception -> L10
        if (r1 != null) goto L6;
        return null;
    L6:
        if (Objects.equals(r7, r1.getNetwork()) == false) goto L8;
        return r1;
    L8:
        com.yy.gslbsdk.util.e.d("DataCacheMgr", String.format(Locale.US, "getHttpDNSFromMemCache not hit, host = %s, current network = %s, cache network = %s", new Object[]{r8, r7, r1.getNetwork()}));     // Catch: Exception -> L10
        return null;
    L10:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataCacheMgr", e);
        return null;
    }

    public synchronized String getIdentity(Context r5) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(this.mCacheIdentity) == true) goto L8;
        String r6 = this.mCacheIdentity;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r6;
    L8:
        SharedPreferences r0 = b.a(r5);     // Catch: Throwable -> L14
        String r7 = r0.getString("gslb_identity", PreferenceManager.getDefaultSharedPreferences(r5).getString("gslb_identity", ""));     // Catch: Throwable -> L14
        this.mCacheIdentity = r7;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r7) == false) goto L11;
        this.mCacheIdentity = UUID.randomUUID().toString();     // Catch: Throwable -> L14
        r0.edit().putString("gslb_identity", this.mCacheIdentity).apply();     // Catch: Throwable -> L14
    L11:
        String r8 = this.mCacheIdentity;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r8;
    }

    public synchronized int getInvokeApiNum(String r3) {
        monitor-enter(this);
        int r0 = 0;
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mInvokeApiNum.containsKey(r3) == false) goto L7;
        r0 = this.mInvokeApiNum.get(r3).intValue();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r0;
    }

    public List<Long> getListDnsCost() {
        if (this.mListDnsCost != null) goto L5;
        this.mListDnsCost = new LinkedList();
    L5:
        List<Long> r0 = this.mListDnsCost;
        monitor-enter(r0);
        List<Long> r1 = (List) ((LinkedList) this.mListDnsCost).clone();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public int getLocalDNSFromCache(String r7, com.yy.gslbsdk.protocol.b r8) {
        if (r8 == null) goto L10;
        com.yy.gslbsdk.protocol.b r9 = this.mLocalDNSCache.get(r7);
        if (r9 != null) goto L6;
    L9:
        return 2;
    L6:
        if (r9.d() <= System.currentTimeMillis()) goto L9;
        r8.a(r9);
        return 0;
    L10:
        return 5;
    }

    public int getLocalDnsCount() {
        return this.mCountLocalDns;
    }

    public String getReportDate(Context r7) {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd");
        return b.a(r7).getString("last_hijack_date", r0.format(new Date(System.currentTimeMillis() - com.yy.gslbsdk.util.c.O)));
    }

    public int putHttpDNSIntoCache(Context r8, g r9) {
        if (r9.d() == null) goto L14;
        com.yy.gslbsdk.db.a r10 = com.yy.gslbsdk.db.a.u(r8);
        String r0 = r9.d().b();
        if (r9.b() == null) goto L14;
        ArrayList r1 = new ArrayList();
        Iterator<com.yy.gslbsdk.protocol.b> r11 = r9.b().values().iterator();
    L8:
        if (r11.hasNext() == false) goto L12;
        com.yy.gslbsdk.protocol.b r2 = r11.next();
        String r3 = r2.f();
        if (TextUtils.isEmpty(r3) == true) goto L8;
        ResultTB r4 = new ResultTB();
        r4.setNetwork(r0);
        r4.setHost(r2.e());
        r4.setTtl(r2.o());
        r4.setEndTime(r2.d());
        r4.setCmd(r2.c());
        r4.setUpdateTime(System.currentTimeMillis());
        r4.setView(r2.q());
        r4.setUip(r2.p());
        r4.setSource(r2.m());
        r4.setServerId(r2.j());
        r4.setServerIp(r2.k());
        r4.setServerIpList(r2.l());
        r4.setIp(r3);
        r1.add(r4);
        goto L8
    L12:
        r10.c(r1, true);
        putHttpDNSIntoMemCache(r1);
        return 0;
    L14:
        return 5;
    }

    public int putHttpDNSIntoMemCache(ResultTB r9) {
        if (r9 != null) goto L9;
    L8:
        return 0;
    L9:
        this.mHttpDNSCache.put(r9.getHost(), r9);     // Catch: Exception -> L6
        com.yy.gslbsdk.util.e.d("DataCacheMgr", String.format(Locale.US, "putHttpDNSCache, total = %d, host = %s, network = %s, updateTime = %d", new Object[]{Integer.valueOf(this.mHttpDNSCache.size()), r9.getHost(), r9.getNetwork(), Long.valueOf(r9.getUpdateTime())}));     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DataCacheMgr", e);
        goto L8
    }

    public int putHttpDNSIntoMemCache(List<ResultTB> r2) {
        if (r2 != null) goto L4;
        return 0;
    L4:
        if (r2.size() <= 0) goto L12;
        Iterator<ResultTB> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        putHttpDNSIntoMemCache(r3.next());
        goto L7
    L13:
        return 0;
    L12:
        return 0;
    }

    public void putLocalDNSIntoCache(com.yy.gslbsdk.protocol.b r3) {
        if (r3 == null) goto L5;
        this.mLocalDNSCache.put(r3.e(), r3);
        return;
    }

    public void resetFailedDnsCount() {
        this.mCountFailedDns = 0;
    }

    public void resetListDnsCost() {
        List<Long> r0 = this.mListDnsCost;
        if (r0 != null) goto L5;
        this.mListDnsCost = new LinkedList();
        return;
    L5:
        monitor-enter(r0);
        this.mListDnsCost.clear();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void resetLocalDnsCount() {
        this.mCountLocalDns = 0;
    }

    public void setCachedNetStateInfo(com.yy.gslbsdk.device.b r1) {
        monitor-enter(this);
        this.mCacheNetStatusInfo = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void setReportDate(Context r2, String r3) {
        b.a(r2).edit().putString("last_hijack_date", r3).apply();
    }
}
