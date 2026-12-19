package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFf1pSDK extends Observable {
    public final Map<String, Object> AFInAppEventParameterName;
    final Runnable AFInAppEventType;
    public final String AFKeystoreWrapper;
    public AFa1vSDK AFLogger;
    long afDebugLog;
    public final String afInfoLog;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1pSDK$1, reason: invalid class name */
    final class AnonymousClass1 implements Observer {
        private /* synthetic */ AFf1pSDK AFInAppEventType;

        AnonymousClass1(AFf1pSDK r1) {
            this.AFInAppEventType = r1;
        }

        @Override // java.util.Observer
        public final void update(Observable r1, Object r2) {
            this.AFInAppEventType.AFInAppEventType.run();
        }
    }

    public static final enum AFa1vSDK extends Enum<AFa1vSDK> {
        public static final AFa1vSDK AFInAppEventParameterName = null;
        public static final AFa1vSDK AFKeystoreWrapper = null;
        public static final AFa1vSDK valueOf = null;
        private static final /* synthetic */ AFa1vSDK[] values = null;

        static {
            AFa1vSDK r0 = new AFa1vSDK("NOT_STARTED", 0);
            AFKeystoreWrapper = r0;
            AFa1vSDK r1 = new AFa1vSDK("STARTED", 1);
            valueOf = r1;
            AFa1vSDK r3 = new AFa1vSDK("FINISHED", 2);
            AFInAppEventParameterName = r3;
            values = new AFa1vSDK[]{r0, r1, r3};
        }

        private AFa1vSDK(String r1, int r2) {
            super(r1, r2);
        }

        public static AFa1vSDK valueOf(String r1) {
            return (AFa1vSDK) Enum.valueOf(AFa1vSDK.class, r1);
        }

        public static AFa1vSDK[] values() {
            return (AFa1vSDK[]) values.clone();
        }
    }

    public AFf1pSDK(String r2, String r3, Runnable r4) {
        this.AFInAppEventParameterName = new HashMap();
        this.AFLogger = AFa1vSDK.AFKeystoreWrapper;
        this.AFInAppEventType = r4;
        this.AFKeystoreWrapper = r3;
        this.afInfoLog = r2;
    }

    public final void AFInAppEventParameterName() {
        this.AFInAppEventParameterName.put("source", this.AFKeystoreWrapper);
        this.AFInAppEventParameterName.put("type", this.afInfoLog);
        this.AFInAppEventParameterName.put("latency", Long.valueOf(System.currentTimeMillis() - this.afDebugLog));
        this.AFLogger = AFa1vSDK.AFInAppEventParameterName;
        setChanged();
        notifyObservers();
    }

    public abstract void values(Context r1);
}
