package com.huawei.hms.aaid.utils;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.content.e;
import androidx.core.content.f;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class PushPreferences {
    public static final String TAG = "PushPreferences";
    public SharedPreferences a;

    public PushPreferences(Context r5, String r6) {
        if (r5 == null) goto L18;
        if (Build.VERSION.SDK_INT < 24) goto L13;
        Context r0 = e.a(r5);
        SharedPreferences r1 = r0.getSharedPreferences("move_to_de_records", 0);
        if (r1.getBoolean(r6, false) == false) goto L9;
    L12:
        r5 = r0;
        goto L13
    L9:
        if (a.a(r0, r5, r6) == false) goto L13;
        SharedPreferences.Editor r7 = r1.edit();
        r7.putBoolean(r6, true);
        r7.apply();
    L13:
        SharedPreferences r2 = b(r5, r6);
        this.a = r2;
        if (r2 != null) goto L19;
        HMSLog.w(TAG, "get new sharedPreferences failed,start to get from context. ");
        this.a = r5.getSharedPreferences(r6, 0);
        return;
    L19:
        return;
    L18:
        throw new NullPointerException("context is null!");
    }

    public final File a(Context r6, String r7) {
    L12:
        e = move-exception;
        HMSLog.e(TAG, "get failed error." + e.getMessage());
        return null;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L7;
        File r1 = new File(f.a(r6) + "/shared_prefs", r7 + ".xml");     // Catch: Exception -> L12
    L8:
        if (r1.exists() == true) goto L11;
        return null;
    L11:
        return r1;
    L7:
        r1 = new File(r6.getFilesDir().getParent() + "/shared_prefs", r7 + ".xml");     // Catch: Exception -> L12
        goto L8
    }

    public final SharedPreferences b(Context r7, String r8) {
        File r9 = a(r7, r8);
        if (r9 != null) goto L11;
        return null;
    L11:
        Constructor<?> r0 = Class.forName("android.app.SharedPreferencesImpl").getDeclaredConstructor(new Class[]{File.class, Integer.TYPE});     // Catch: Exception -> L8
        r0.setAccessible(true);     // Catch: Exception -> L8
        return (SharedPreferences) r0.newInstance(new Object[]{r9, 0});
    L8:
        e = move-exception;
        HMSLog.e(TAG, "get SharedPreferences error." + e.getMessage());
        return null;
    }

    public boolean clear() {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.edit().clear().commit();
    }

    public boolean containsKey(String r2) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(r2) == false) goto L7;
        return true;
    }

    public Map<String, ?> getAll() {
        SharedPreferences r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getAll();
    L7:
        return new HashMap();
    }

    public boolean getBoolean(String r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getBoolean(r3, false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public int getInt(String r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getInt(r3, 0);
    }

    public long getLong(String r4) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getLong(r4, 0);
    }

    public String getString(String r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getString(r3, "");
    }

    public ContentValues read() {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        Map<String, ?> r1 = r0.getAll();
        if (r1 != null) goto L8;
        return null;
    L8:
        ContentValues r2 = new ContentValues();
        Iterator<Map.Entry<String, ?>> r3 = r1.entrySet().iterator();
    L10:
        if (r3.hasNext() == false) goto L35;
        Map.Entry<String, ?> r4 = r3.next();
        String r5 = r4.getKey();
        Object r6 = r4.getValue();
        if ((r6 instanceof String) == true) goto L13;
        if ((r6 instanceof Integer) == true) goto L34;
        if ((r6 instanceof Short) == true) goto L34;
        if ((r6 instanceof Byte) == true) goto L34;
        if ((r6 instanceof Long) == true) goto L23;
        if ((r6 instanceof Float) == true) goto L26;
        if ((r6 instanceof Double) == true) goto L30;
        if ((r6 instanceof Boolean) == false) goto L10;
        r2.put(r5, (Boolean) r6);
        goto L10
    L30:
        Float r7 = Float.valueOf((float) ((Double) r6).doubleValue());
    L27:
        r2.put(r5, r7);
        goto L10
    L26:
        r7 = (Float) r6;
        goto L27
    L23:
        r2.put(r5, (Long) r6);
    L34:
        r2.put(r5, (Integer) r6);
        goto L10
    L13:
        r2.put(r5, String.valueOf(r6));
        goto L10
    L35:
        return r2;
    }

    public boolean removeKey(String r2) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.contains(r2) == false) goto L12;
        SharedPreferences.Editor r1 = this.a.edit();
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.remove(r2).commit();
    L12:
        return false;
    }

    public boolean removeKey(String[] r5) {
        int r1 = 0;
        if (this.a != null) goto L5;
        return false;
    L5:
        int r0 = r5.length;
    L6:
        if (r1 >= r0) goto L11;
        String r2 = r5[r1];
        if (this.a.contains(r2) == false) goto L10;
        this.a.edit().remove(r2);
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        this.a.edit().commit();
        return true;
    }

    public boolean save(String r4, Object r5) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        SharedPreferences.Editor r1 = r0.edit();
        if ((r5 instanceof String) == false) goto L10;
        r1.putString(r4, String.valueOf(r5));
    L33:
        return r1.commit();
    L10:
        if ((r5 instanceof Integer) == false) goto L14;
        int r6 = ((Integer) r5).intValue();
    L12:
        r1.putInt(r4, r6);
        goto L33
    L14:
        if ((r5 instanceof Short) == false) goto L17;
        r6 = ((Short) r5).shortValue();
        goto L12
    L17:
        if ((r5 instanceof Byte) == false) goto L20;
        r6 = ((Byte) r5).byteValue();
        goto L12
    L20:
        if ((r5 instanceof Long) == false) goto L23;
        r1.putLong(r4, ((Long) r5).longValue());
        goto L33
    L23:
        if ((r5 instanceof Float) == false) goto L27;
        float r7 = ((Float) r5).floatValue();
    L25:
        r1.putFloat(r4, r7);
        goto L33
    L27:
        if ((r5 instanceof Double) == false) goto L30;
        r7 = (float) ((Double) r5).doubleValue();
        goto L25
    L30:
        if ((r5 instanceof Boolean) == false) goto L33;
        r1.putBoolean(r4, ((Boolean) r5).booleanValue());
        goto L33
    }

    public void saveBoolean(String r2, boolean r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L9;
        r1.putBoolean(r2, r3).commit();
        return;
    }

    public void saveInt(String r2, Integer r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L9;
        r1.putInt(r2, r3.intValue()).commit();
        return;
    }

    public void saveLong(String r4, Long r5) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L9;
        r1.putLong(r4, r5.longValue()).commit();
        return;
    }

    public void saveMap(Map<String, Object> r3) {
        Iterator<Map.Entry<String, Object>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<String, Object> r0 = r4.next();
        save(r0.getKey(), r0.getValue());
        goto L4
    }

    public boolean saveString(String r3, String r4) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 != null) goto L8;
        return false;
    L8:
        return r1.putString(r3, r4).commit();
    }

    public boolean write(ContentValues r5) {
        if (this.a == null) goto L13;
        if (r5 == null) goto L13;
        boolean r0 = true;
        Iterator<Map.Entry<String, Object>> r6 = r5.valueSet().iterator();
    L8:
        if (r6.hasNext() == false) goto L12;
        Map.Entry<String, Object> r2 = r6.next();
        if (save(r2.getKey(), r2.getValue()) == true) goto L8;
        r0 = false;
        goto L8
    L12:
        return r0;
    L13:
        return false;
    }
}
