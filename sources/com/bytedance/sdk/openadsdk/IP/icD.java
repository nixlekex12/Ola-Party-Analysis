package com.bytedance.sdk.openadsdk.IP;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private final String icD;
    private SharedPreferences pvs;

    public icD(Context r2, String r3) {
        this.icD = r3;
        if (TextUtils.isEmpty(r3) == true) goto L8;
        if (r2 == null) goto L9;
        this.pvs = r2.getSharedPreferences(r3, 0);
        return;
    L9:
        return;
    }

    public long icD(String r3, long r4) {
        SharedPreferences r0 = this.pvs;     // Catch: Throwable -> L10
        if (r0 != null) goto L5;
    L9:
        return r4;
    L5:
        if (r0.contains(r3) == false) goto L9;
        return this.pvs.getLong(r3, r4);
    L10:
        th = move-exception;
        Log.i("SPUnit", this.icD + th.getMessage());
        return r4;
    }

    public int pvs(String r3, int r4) {
        SharedPreferences r0 = this.pvs;     // Catch: Throwable -> L10
        if (r0 != null) goto L5;
    L9:
        return r4;
    L5:
        if (r0.contains(r3) == false) goto L9;
        return this.pvs.getInt(r3, r4);
    L10:
        th = move-exception;
        Log.i("SPUnit", this.icD + th.getMessage());
        return r4;
    }

    public void pvs() {
        SharedPreferences r0 = this.pvs;
        if (r0 == null) goto L6;
        SharedPreferences.Editor r1 = r0.edit();
        r1.clear();
        r1.commit();
        return;
    }

    public void pvs(String r2, long r3) {
        SharedPreferences r0 = this.pvs;     // Catch: Throwable -> L6
        if (r0 == null) goto L11;
        SharedPreferences.Editor r1 = r0.edit();     // Catch: Throwable -> L6
        r1.putLong(r2, r3);     // Catch: Throwable -> L6
        r1.apply();     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        Log.e("SPUnit", th.getMessage());
    }

    public void pvs(JSONObject r7) {
        SharedPreferences r1 = this.pvs;     // Catch: Throwable -> L35
        if (r1 == null) goto L64;
        SharedPreferences.Editor r2 = r1.edit();     // Catch: Throwable -> L35
        Iterator<String> r3 = r7.keys();     // Catch: Throwable -> L35
    L7:
        if (r3.hasNext() == false) goto L33;
        String r4 = r3.next();     // Catch: Throwable -> L35
    L10:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        Object r5 = r7.get(r4);     // Catch: Throwable -> L31
        if ((r5 instanceof Integer) == true) goto L13;
        if ((r5 instanceof Long) == true) goto L16;
        if ((r5 instanceof String) == true) goto L19;
        if ((r5 instanceof Boolean) == true) goto L22;
        if ((r5 instanceof Float) == true) goto L25;
        if ((r5 instanceof Double) == false) goto L7;
        float r6 = Double.valueOf(((Double) r5).doubleValue()).floatValue();     // Catch: Throwable -> L31
    L26:
        r2.putFloat(r4, r6);     // Catch: Throwable -> L31
        goto L7
    L25:
        r6 = ((Float) r5).floatValue();     // Catch: Throwable -> L31
        goto L26
    L22:
        r2.putBoolean(r4, ((Boolean) r5).booleanValue());     // Catch: Throwable -> L31
        goto L7
    L19:
        r2.putString(r4, (String) r5);     // Catch: Throwable -> L31
        goto L7
    L16:
        r2.putLong(r4, ((Long) r5).longValue());     // Catch: Throwable -> L31
        goto L7
    L13:
        r2.putInt(r4, ((Integer) r5).intValue());     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        Log.e("SPUnit", th.getMessage());     // Catch: Throwable -> L35
        goto L7
    L33:
        r2.apply();     // Catch: Throwable -> L35
        return;
    L64:
        return;
    L35:
        th = move-exception;
        Log.e("SPUnit", th.getMessage());
    }
}
