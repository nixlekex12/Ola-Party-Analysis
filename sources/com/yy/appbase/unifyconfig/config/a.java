package com.yy.appbase.unifyconfig.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.BssConfigStatistic;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public String mConfigContent;
    protected HashMap<String, Object> mKeyAndValues;
    private final AtomicBoolean mReported;

    public a() {
        this.mKeyAndValues = new HashMap();
        this.mReported = new AtomicBoolean(false);
    }

    public com.yy.base.iboss.a answer(@NonNull com.yy.base.iboss.b r1) {
        return null;
    }

    public void checkReportGet() {
        if (this.mReported.getAndSet(true) == true) goto L6;
        BssConfigStatistic.a.j(getBssCode().code());
        return;
    }

    public boolean containsKey(String r2) {
        return this.mKeyAndValues.containsKey(r2);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof a) == true) goto L6;
        return false;
    L6:
        if (getBssCode() != ((a) r3).getBssCode()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean getBoolValue(String r4, boolean r5) {
        Object r6 = this.mKeyAndValues.get(r4);
        if ((r6 instanceof Boolean) == false) goto L7;
        return ((Boolean) r6).booleanValue();
    L7:
        if ((r6 instanceof String) == false) goto L13;
        if (com.yy.base.utils.p1.N((String) r6) != 1) goto L19;
        return true;
    L19:
        return false;
    L13:
        if ((r6 instanceof Integer) == true) goto L15;
        return r5;
    L15:
        if (((Integer) r6).intValue() != 1) goto L20;
        return true;
    L20:
        return false;
    }

    public abstract BssCode getBssCode();

    public int getIntValue(String r2, int r3) {
        Object r4 = this.mKeyAndValues.get(r2);
        if ((r4 instanceof Integer) == false) goto L7;
        return ((Integer) r4).intValue();
    L7:
        if ((r4 instanceof String) == true) goto L9;
        return r3;
    L9:
        return com.yy.base.utils.p1.O((String) r4, r3);
    }

    public long getLongValue(String r2, long r3) {
        Object r4 = this.mKeyAndValues.get(r2);
        if ((r4 instanceof Long) == false) goto L7;
        return ((Long) r4).longValue();
    L7:
        if ((r4 instanceof String) == true) goto L9;
        return r3;
    L9:
        return com.yy.base.utils.p1.Q((String) r4, r3);
    }

    public String getStringValue(String r2) {
        return getStringValue(r2, null);
    }

    public String getStringValue(String r2, String r3) {
        Object r4 = this.mKeyAndValues.get(r2);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof Boolean) == false) goto L14;
        if (((Boolean) r4).booleanValue() == false) goto L11;
        return "1";
    L11:
        return "0";
    L14:
        if ((r4 instanceof Integer) == true) goto L16;
        return r3;
    L16:
        return String.valueOf(r4);
    }

    @Nullable
    public Object getValue(String r2) {
        return this.mKeyAndValues.get(r2);
    }

    public int hashCode() {
        if (getBssCode() == null) goto L7;
        return getBssCode().hashCode() * 31;
    L7:
        return super.hashCode();
    }

    protected void parseBoolValueToKeysAndValues(JSONObject r4, String r5) {
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("parseBoolValueToKeysAndValues, key %s", r5, e, new Object[0]);
        return;
    L4:
        if (r4.has(r5) == false) goto L17;
        Object r1 = r4.get(r5);     // Catch: Exception -> L14
        if ((r1 instanceof Boolean) == false) goto L8;
        this.mKeyAndValues.put(r5, r1);     // Catch: Exception -> L14
        goto L17
    L8:
        HashMap<String, Object> r2 = this.mKeyAndValues;     // Catch: Exception -> L14
        boolean r3 = true;
        if (r4.getInt(r5) == 1) goto L12;
        r3 = false;
    L12:
        r2.put(r5, Boolean.valueOf(r3));     // Catch: Exception -> L14
    L17:
    }

    @WorkerThread
    public abstract void parseConfig(String r1);

    public boolean parseDefault() {
        return false;
    }

    protected void parseIntValueToKeysAndValues(JSONObject r2, String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r2.has(r3) == false) goto L11;
        this.mKeyAndValues.put(r3, Integer.valueOf(r2.getInt(r3)));     // Catch: Exception -> L6
        return;
    }

    protected void parseIntValueToKeysAndValues(JSONObject r2, String r3, int r4) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r2.has(r3) == false) goto L11;
        this.mKeyAndValues.put(r3, Integer.valueOf(r2.optInt(r3, r4)));     // Catch: Exception -> L6
        return;
    }

    protected void parseLongValueToKeysAndValues(JSONObject r4, String r5) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r4.has(r5) == false) goto L11;
        this.mKeyAndValues.put(r5, Long.valueOf(r4.getLong(r5)));     // Catch: Exception -> L6
        return;
    }

    protected void parseStringValueToKeysAndValues(JSONObject r2, String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r2.has(r3) == false) goto L11;
        this.mKeyAndValues.put(r3, r2.getString(r3));     // Catch: Exception -> L6
        return;
    }

    public void recycle() {
        this.mKeyAndValues.clear();
    }

    public boolean recycleAfterParse() {
        return false;
    }
}
