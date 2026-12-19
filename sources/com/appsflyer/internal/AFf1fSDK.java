package com.appsflyer.internal;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1fSDK implements AFf1eSDK {
    private static final BitSet afErrorLog = null;
    final Handler AFInAppEventParameterName;
    final Object AFInAppEventType;
    final Runnable AFKeystoreWrapper;
    private final Map<AFf1gSDK, Map<String, Object>> AFLogger;
    private long AFLogger$LogLevel;
    private final Runnable AFVersionDeclaration;
    private final Map<AFf1gSDK, AFf1gSDK> afDebugLog;
    private int afErrorLogForExcManagerOnly;
    private boolean afInfoLog;
    private final SensorManager afRDLog;
    private Runnable afWarnLog;
    boolean valueOf;
    final Runnable values;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1fSDK$4, reason: invalid class name */
    final class AnonymousClass4 implements Runnable {
        private /* synthetic */ AFf1fSDK AFInAppEventParameterName;

        AnonymousClass4(AFf1fSDK r1) {
            this.AFInAppEventParameterName = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
        L9:
            th = move-exception;
            AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th);
        L11:
            AFf1fSDK.AFInAppEventType(this.AFInAppEventParameterName, 0);
            AFf1fSDK.valueOf(this.AFInAppEventParameterName, false);
            return;
        L3:
            if (AFf1fSDK.values(this.AFInAppEventParameterName).isEmpty() == true) goto L11;
            Iterator r0 = AFf1fSDK.values(this.AFInAppEventParameterName).values().iterator();     // Catch: Throwable -> L9
        L6:
            if (r0.hasNext() == false) goto L11;
            AFf1gSDK r1 = (AFf1gSDK) r0.next();     // Catch: Throwable -> L9
            AFf1fSDK.AFInAppEventParameterName(this.AFInAppEventParameterName).unregisterListener(r1);     // Catch: Throwable -> L9
            r1.values(AFf1fSDK.AFInAppEventType(this.AFInAppEventParameterName), true);     // Catch: Throwable -> L9
            goto L6
        }
    }

    static {
        BitSet r0 = new BitSet(6);
        afErrorLog = r0;
        r0.set(1);
        r0.set(2);
        r0.set(4);
    }

    public AFf1fSDK(@NonNull Context r5) {
        SensorManager r6 = (SensorManager) r5.getApplicationContext().getSystemService("sensor");
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("internal", "\u200bcom.appsflyer.internal.AFf1fSDK", "com.appsflyer.internal.AFf1fSDK#<init>");
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.appsflyer.internal.AFf1fSDK").start();
        this(r6, new Handler(r0.getLooper()));
    }

    @VisibleForTesting
    private AFf1fSDK(@NonNull SensorManager r4, Handler r5) {
        this.AFInAppEventType = new Object();
        BitSet r1 = afErrorLog;
        this.afDebugLog = new HashMap(r1.size());
        this.AFLogger = new ConcurrentHashMap(r1.size());
        this.values = new AnonymousClass2(this);
        this.AFKeystoreWrapper = new t(this);
        this.afWarnLog = new AnonymousClass3(this);
        this.afErrorLogForExcManagerOnly = 1;
        this.AFLogger$LogLevel = 0;
        this.AFVersionDeclaration = new AnonymousClass5(this);
        this.afRDLog = r4;
        this.AFInAppEventParameterName = r5;
    }

    static /* synthetic */ SensorManager AFInAppEventParameterName(AFf1fSDK r0) {
        return r0.afRDLog;
    }

    static /* synthetic */ boolean AFInAppEventParameterName(int r0) {
        return values(r0);
    }

    static /* synthetic */ int AFInAppEventType(AFf1fSDK r0, int r1) {
        r0.afErrorLogForExcManagerOnly = r1;
        return r1;
    }

    static /* synthetic */ Map AFInAppEventType(AFf1fSDK r0) {
        return r0.AFLogger;
    }

    static /* synthetic */ int AFKeystoreWrapper(AFf1fSDK r0) {
        return r0.afErrorLogForExcManagerOnly;
    }

    public static /* synthetic */ void a(AFf1fSDK r0) {
        r0.afInfoLog();
    }

    @NonNull
    @VisibleForTesting
    private List<Map<String, Object>> afDebugLog() {
        Object r0 = this.AFInAppEventType;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.afDebugLog.isEmpty() == true) goto L13;
        if (this.afInfoLog == false) goto L13;
        Iterator<AFf1gSDK> r1 = this.afDebugLog.values().iterator();     // Catch: Throwable -> L20
    L10:
        if (r1.hasNext() == false) goto L13;
        r1.next().values(this.AFLogger, false);     // Catch: Throwable -> L20
    L13:
        if (this.AFLogger.isEmpty() == false) goto L17;
        CopyOnWriteArrayList r2 = new CopyOnWriteArrayList(Collections.emptyList());     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r2;
    L17:
        CopyOnWriteArrayList r3 = new CopyOnWriteArrayList(this.AFLogger.values());     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r3;
    }

    private /* synthetic */ void afInfoLog() {
        Object r0 = this.AFInAppEventType;
        monitor-enter(r0);
        this.AFInAppEventParameterName.post(new AnonymousClass4(this));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ Runnable valueOf(AFf1fSDK r0) {
        return r0.AFVersionDeclaration;
    }

    static /* synthetic */ boolean valueOf(AFf1fSDK r0, boolean r1) {
        r0.afInfoLog = r1;
        return r1;
    }

    @VisibleForTesting
    private List<Map<String, Object>> values() {
        Iterator<AFf1gSDK> r0 = this.afDebugLog.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().values(this.AFLogger, true);
        goto L4
    L6:
        Map<AFf1gSDK, Map<String, Object>> r1 = this.AFLogger;
        if (r1 == null) goto L14;
        if (r1.isEmpty() == true) goto L14;
        return new CopyOnWriteArrayList(this.AFLogger.values());
    L14:
        return new CopyOnWriteArrayList(Collections.emptyList());
    }

    static /* synthetic */ Map values(AFf1fSDK r0) {
        return r0.afDebugLog;
    }

    private static boolean values(int r1) {
        if (r1 >= 0) goto L4;
        return false;
    L4:
        if (afErrorLog.get(r1) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.appsflyer.internal.AFf1eSDK
    @NonNull
    public final Map<String, Object> AFInAppEventParameterName() {
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        List<Map<String, Object>> r1 = afDebugLog();
        if (r1.isEmpty() == true) goto L5;
    L4:
        r0.put("sensors", r1);
    L8:
        return r0;
    L5:
        r1 = values();
        if (r1.isEmpty() == true) goto L8;
        goto L8
    }

    @Override // com.appsflyer.internal.AFf1eSDK
    public final void AFInAppEventType() {
        this.AFInAppEventParameterName.post(this.afWarnLog);
        this.AFInAppEventParameterName.post(this.values);
    }

    @Override // com.appsflyer.internal.AFf1eSDK
    public final synchronized void AFKeystoreWrapper() {
        monitor-enter(this);
        this.AFInAppEventParameterName.post(this.afWarnLog);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFf1eSDK
    @NonNull
    public final Map<String, Object> valueOf() throws ParseException {
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        List<Map<String, Object>> r1 = values();
        String r3 = "na";
        String r4 = "sensors";
        if (r1.isEmpty() == true) goto L48;
        new AFf1jSDK();
        String r2 = "n";
        HashMap r6 = new HashMap();
        Iterator<Map<String, Object>> r5 = r1.iterator();
    L6:
        if (r5.hasNext() == false) goto L46;
        Map<String, Object> r7 = r5.next();
        HashMap r8 = new HashMap();
        if (r7.get("sVS") == null) goto L10;
        boolean r10 = true;
    L12:
        if (r7.get("sVE") == null) goto L14;
        boolean r14 = true;
    L15:
        if (r10 == false) goto L18;
        if (r14 == false) goto L18;
        AFf1jSDK.AFa1wSDK r11 = AFf1jSDK.AFa1wSDK.AFInAppEventParameterName;
    L22:
        if (r11 == AFf1jSDK.AFa1wSDK.AFInAppEventType) goto L45;
        Integer r15 = (Integer) r7.get("sT");
        String r16 = (String) r7.get("sN");
        if (r16 != null) goto L27;
        r16 = "uk";
    L27:
        r8.put(r2, r16);
        AFf1jSDK.AFa1ySDK r17 = AFf1jSDK.AFa1ySDK.values()[r15.intValue()];
        ArrayList r12 = new ArrayList(AFf1jSDK.valueOf(r7.get("sVS")));
        if (r11 != AFf1jSDK.AFa1wSDK.AFInAppEventParameterName) goto L31;
        r12.addAll(AFf1jSDK.valueOf(r7.get("sVE")));
    L31:
        if (r17 != AFf1jSDK.AFa1ySDK.values) goto L37;
        ArrayList r9 = new ArrayList();
        BigDecimal r13 = (BigDecimal) r12.get(0);
        BigDecimal r18 = (BigDecimal) r12.get(1);
        double r19 = r13.doubleValue();
        BigDecimal r20 = BigDecimal.valueOf(Math.atan2(r18.doubleValue(), r19) * 57.29577951308232d);
        DecimalFormat r21 = new DecimalFormat("##.#");
        r21.setRoundingMode(RoundingMode.DOWN);
        r9.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r21.format(r20))));
        BigDecimal r110 = (BigDecimal) r12.get(2);
        DecimalFormat r22 = new DecimalFormat("##.#");
        r22.setRoundingMode(RoundingMode.DOWN);
        r9.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r22.format(r110))));
        ArrayList r23 = new ArrayList();
        if (r12.size() <= 5) goto L36;
        BigDecimal r111 = (BigDecimal) r12.get(3);
        BigDecimal r112 = (BigDecimal) r12.get(4);
        double r24 = r111.doubleValue();
        BigDecimal r25 = BigDecimal.valueOf(Math.atan2(r112.doubleValue(), r24) * 57.29577951308232d).subtract(r20);
        DecimalFormat r26 = new DecimalFormat("##.#");
        r26.setRoundingMode(RoundingMode.DOWN);
        r23.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r26.format(r25))));
        BigDecimal r27 = ((BigDecimal) r12.get(5)).subtract((BigDecimal) r12.get(2));
        DecimalFormat r28 = new DecimalFormat("##.#");
        r28.setRoundingMode(RoundingMode.DOWN);
        r23.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r28.format(r27))));
    L36:
        ArrayList r29 = new ArrayList();
        r29.add(r9);
        r29.add(r23);
    L41:
        r8.put("v", r29);
        r6.put(AFf1jSDK.AFa1xSDK.values()[r15.intValue()].values, r8);
        if (r11 != AFf1jSDK.AFa1wSDK.values) goto L44;
        r6.put("er", "no_svs");
    L44:
        r2 = r2;
        r5 = r5;
        r3 = r3;
        r4 = r4;
        goto L6
    L37:
        r3 = r3;
        r4 = r4;
        ArrayList r30 = new ArrayList();
        if (r12.size() <= 5) goto L40;
        BigDecimal r31 = ((BigDecimal) r12.get(3)).subtract((BigDecimal) r12.get(0));
        DecimalFormat r32 = new DecimalFormat("##.#");
        r32.setRoundingMode(RoundingMode.DOWN);
        r30.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r32.format(r31))));
        BigDecimal r33 = ((BigDecimal) r12.get(4)).subtract((BigDecimal) r12.get(1));
        DecimalFormat r34 = new DecimalFormat("##.#");
        r34.setRoundingMode(RoundingMode.DOWN);
        r30.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r34.format(r33))));
        BigDecimal r35 = ((BigDecimal) r12.get(5)).subtract((BigDecimal) r12.get(2));
        DecimalFormat r36 = new DecimalFormat("##.#");
        r36.setRoundingMode(RoundingMode.DOWN);
        r30.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r36.format(r35))));
    L40:
        ArrayList r37 = new ArrayList();
        BigDecimal r38 = (BigDecimal) r12.get(0);
        DecimalFormat r39 = new DecimalFormat("##.#");
        r39.setRoundingMode(RoundingMode.DOWN);
        r37.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r39.format(r38))));
        BigDecimal r40 = (BigDecimal) r12.get(1);
        DecimalFormat r41 = new DecimalFormat("##.#");
        r41.setRoundingMode(RoundingMode.DOWN);
        r37.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r41.format(r40))));
        BigDecimal r42 = (BigDecimal) r12.get(2);
        DecimalFormat r43 = new DecimalFormat("##.#");
        r43.setRoundingMode(RoundingMode.DOWN);
        r37.add(Double.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r43.format(r42))));
        ArrayList r44 = new ArrayList();
        r44.add(r37);
        r44.add(r30);
        r29 = r44;
        goto L41
    L45:
        r6 = new HashMap();
        r6.put("er", r3);
        String r45 = r4;
    L47:
        r0.put(r45, r6);
    L49:
        return r0;
    L18:
        if (r10 == false) goto L20;
        r11 = AFf1jSDK.AFa1wSDK.values;
        goto L22
    L20:
        r11 = AFf1jSDK.AFa1wSDK.AFInAppEventType;
        goto L22
    L14:
        r14 = false;
        goto L15
    L10:
        r10 = false;
        goto L12
    L46:
        r45 = r4;
        goto L47
    L48:
        r0.put("sensors", "na");
        goto L49
    }
}
