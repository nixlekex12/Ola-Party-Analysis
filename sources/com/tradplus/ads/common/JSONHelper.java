package com.tradplus.ads.common;

import android.util.Log;
import co.touchlab.stately.collections.IsoMutableList;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.LogUtil;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes4.dex */
public class JSONHelper {
    private static String TAG = "JSONHelper";

    static {
    }

    public JSONHelper() {
    }

    public static Map<String, String> beanToMap(Object r12) {
        Class<?> r0 = r12.getClass();
        HashMap r1 = new HashMap();
        Method[] r2 = r0.getDeclaredMethods();
        Field[] r3 = r0.getDeclaredFields();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L16;
        Field r7 = r3[r6];
        String r8 = r7.getType().getSimpleName();     // Catch: Exception -> L17
        String r9 = parseMethodName(r7.getName(), "get");     // Catch: Exception -> L17
        if (haveMethod(r2, r9) == false) goto L15;
        Object r10 = r0.getMethod(r9, new Class[0]).invoke(r12, new Object[0]);     // Catch: Exception -> L17
        String r11 = null;
        if ("Date".equals(r8) == false) goto L11;
        String r13 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format((Date) r10);     // Catch: Exception -> L17
    L13:
        r11 = r13;
    L14:
        r1.put(r7.getName(), r11);     // Catch: Exception -> L17
        goto L15
    L11:
        if (r10 == null) goto L14;
        r13 = String.valueOf(r10);     // Catch: Exception -> L17
    L15:
        r6 = r6 + 1;
        goto L3
    L16:
        return r1;
    }

    public static <T> T fromJson(String r0, Class<T> r1) {
        return (T) JSON.parseObject(r0, r1);
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static boolean haveMethod(Method[] r4, String r5) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5.equals(r4[r2].getName()) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean isArray(Class<?> r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.isArray() == false) goto L6;
        return true;
    }

    private static boolean isBasicType(Object r3) {
        if (r3.getClass() != Integer.TYPE) goto L5;
    L47:
        return true;
    L5:
        if ((r3 instanceof Integer) == true) goto L47;
        if (r3.getClass() == Long.TYPE) goto L47;
        if ((r3 instanceof Long) == true) goto L47;
        if (r3.getClass() == Short.TYPE) goto L47;
        if ((r3 instanceof Short) == true) goto L47;
        if (r3.getClass() == Byte.TYPE) goto L47;
        if ((r3 instanceof Byte) == true) goto L47;
        if (r3.getClass() == Boolean.TYPE) goto L47;
        if ((r3 instanceof Boolean) == true) goto L47;
        if (r3.getClass() == Double.TYPE) goto L47;
        if ((r3 instanceof Double) == true) goto L47;
        if (r3.getClass() == Float.TYPE) goto L47;
        if ((r3 instanceof Float) == true) goto L47;
        if (r3.getClass() == Character.TYPE) goto L47;
        if ((r3 instanceof Character) == true) goto L47;
        if ((r3 instanceof String) == false) goto L45;
        return true;
    L45:
        return false;
    }

    public static boolean isBoolean(Class<?> r1) {
        if (r1 != null) goto L4;
    L8:
        return false;
    L4:
        if (Boolean.TYPE.isAssignableFrom(r1) == false) goto L6;
    L7:
        return true;
    L6:
        if (Boolean.class.isAssignableFrom(r1) == false) goto L8;
        goto L7
    }

    public static boolean isCollection(Class<?> r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (Collection.class.isAssignableFrom(r1) == false) goto L6;
        return true;
    }

    public static boolean isList(Class<?> r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (List.class.isAssignableFrom(r1) == false) goto L6;
        return true;
    }

    public static boolean isMap(Class<?> r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (Map.class.isAssignableFrom(r1) == false) goto L6;
        return true;
    }

    private static boolean isNull(Object r1) {
        if ((r1 instanceof JSONObject) == true) goto L5;
        if (r1 != null) goto L8;
        return true;
    L8:
        return false;
    L5:
        return JSONObject.NULL.equals(r1);
    }

    public static boolean isNumber(Class<?> r1) {
        if (r1 != null) goto L4;
    L18:
        return false;
    L4:
        if (Byte.TYPE.isAssignableFrom(r1) == false) goto L6;
    L17:
        return true;
    L6:
        if (Short.TYPE.isAssignableFrom(r1) == true) goto L17;
        if (Integer.TYPE.isAssignableFrom(r1) == true) goto L17;
        if (Long.TYPE.isAssignableFrom(r1) == true) goto L17;
        if (Float.TYPE.isAssignableFrom(r1) == true) goto L17;
        if (Double.TYPE.isAssignableFrom(r1) == true) goto L17;
        if (Number.class.isAssignableFrom(r1) == false) goto L18;
        goto L17
    }

    private static boolean isObject(Class<?> r1) {
        if (r1 != null) goto L4;
    L12:
        return false;
    L4:
        if (isSingle(r1) == true) goto L12;
        if (isArray(r1) == true) goto L12;
        if (isCollection(r1) == true) goto L12;
        if (isMap(r1) == true) goto L12;
        return true;
    }

    private static boolean isSingle(Class<?> r1) {
        if (isBoolean(r1) == false) goto L5;
    L10:
        return true;
    L5:
        if (isNumber(r1) == true) goto L10;
        if (isString(r1) == true) goto L10;
        return false;
    }

    public static boolean isString(Class<?> r1) {
        if (r1 != null) goto L4;
    L10:
        return false;
    L4:
        if (String.class.isAssignableFrom(r1) == false) goto L6;
    L9:
        return true;
    L6:
        if (Character.TYPE.isAssignableFrom(r1) == true) goto L9;
        if (Character.class.isAssignableFrom(r1) == false) goto L10;
        goto L9
    }

    private static <T> T newInstance(Class<T> r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isInterface() == true) goto L8;
        return r3.newInstance();
    L21:
        throw new JSONException("unknown class type: " + r3);
    L8:
        if (r3.equals(Map.class) == false) goto L11;
        return (T) new HashMap();
    L11:
        if (r3.equals(List.class) == false) goto L14;
        return (T) new ArrayList();
    L14:
        if (r3.equals(Set.class) == false) goto L17;
        return (T) new HashSet();
    L17:
        throw new JSONException("unknown interface: " + r3);
    }

    public static String obj2Json(Object r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return JSON.toJSONString(r0);
    }

    public static <T> T[] parseArray(String r2, Class<T> r3) {
        if (r3 == null) goto L17;
        if (r2 == null) goto L17;
        if (r2.length() == 0) goto L17;
        JSONArray r1 = new JSONArray(r2);     // Catch: JSONException -> L10
    L13:
        if (isNull(r1) == false) goto L16;
        return null;
    L16:
        return (T[]) parseArray(r1, r3);
    L10:
        e = move-exception;
        e.printStackTrace();
        r1 = null;
    L17:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] parseArray(JSONArray r4, Class<T> r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (isNull(r4) == true) goto L21;
        int r0 = r4.length();
        T[] r1 = (T[]) ((Object[]) Array.newInstance(r5, r0));
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L13;
        r1[r2] = parseObject(r4.getJSONObject(r2), r5);     // Catch: JSONException -> L10
    L12:
        r2 = r2 + 1;
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L13:
        return r1;
    L21:
        return null;
    }

    public static <T> Collection<T> parseCollection(String r3, Class<?> r4, Class<T> r5) {
        if (r4 == null) goto L24;
        if (r5 == null) goto L24;
        if (r3 == null) goto L24;
        if (r3.length() == 0) goto L24;
        int r1 = r3.indexOf("[");     // Catch: JSONException -> L17
        if ((-1) == r1) goto L12;
        String r2 = r3.substring(r1);     // Catch: JSONException -> L17
    L13:
        if (r2 == null) goto L16;
        JSONArray r6 = new JSONArray(r2);     // Catch: JSONException -> L17
    L20:
        if (isNull(r6) == false) goto L23;
        return null;
    L23:
        return parseCollection(r6, r4, r5);
    L16:
        r6 = new JSONArray(r3);     // Catch: JSONException -> L17
        goto L20
    L12:
        r2 = null;
    L17:
        e = move-exception;
        e.printStackTrace();
        r6 = null;
    L24:
        return null;
    }

    public static <T> Collection<T> parseCollection(JSONArray r2, Class<?> r3, Class<T> r4) {
        if (r3 == null) goto L16;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (isNull(r2) == true) goto L24;
        IsoMutableList r5 = (Collection<T>) ((Collection) newInstance(r3));
        int r0 = 0;
    L9:
        if (r0 >= r2.length()) goto L15;
        r5.add(parseObject(r2.getJSONObject(r0), r4));     // Catch: JSONException -> L12
    L14:
        r0 = r0 + 1;
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L14
    L15:
        return r5;
    L24:
        return null;
    L16:
        return null;
    }

    public static String parseMethodName(String r3, String r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if ("".equals(r3) == false) goto L7;
        return null;
    L7:
        return r4 + r3.substring(0, 1).toUpperCase(Locale.ENGLISH) + r3.substring(1);
    }

    public static <T> T parseObject(String r2, Class<T> r3) {
        if (r3 == null) goto L13;
        if (r2 == null) goto L13;
        if (r2.length() == 0) goto L13;
        JSONObject r1 = new JSONObject(r2);
        if (isNull(r1) == false) goto L12;
        return null;
    L12:
        return (T) parseObject(r1, r3);
    L13:
        return null;
    }

    public static <T> T parseObject(JSONObject r10, Class<T> r11) {
        if (r11 != null) goto L5;
    L25:
        return null;
    L5:
        if (isNull(r10) == true) goto L25;
        T r1 = (T) newInstance(r11);
        if (r1 != null) goto L11;
        return null;
    L11:
        if (isMap(r11) == false) goto L13;
        setField(r1, r10);
    L24:
        return r1;
    L13:
        Method[] r0 = r11.getDeclaredMethods();
        Field[] r2 = r11.getDeclaredFields();
        int r3 = r2.length;
        int r5 = 0;
    L14:
        if (r5 >= r3) goto L24;
        Field r6 = r2[r5];
        String r7 = parseMethodName(r6.getName(), "set");
        LogUtil.ownShow("locale 转换前 = " + r7);
        String r8 = r7.replace("İ", "I");
        LogUtil.ownShow("locale 转换后 = " + r8);
        if (haveMethod(r0, r8) == false) goto L23;
        setField(r1, r11.getMethod(r8, new Class[]{r6.getType()}), r6, r10);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
    L23:
        r5 = r5 + 1;
        goto L14
    }

    private static void serialize(JSONStringer r2, Object r3) {
        if (isNull(r3) == true) goto L29;
        Class<?> r0 = r3.getClass();
        if (isObject(r0) == false) goto L14;
        serializeObject(r2, r3);
        return;
    L14:
        if (isArray(r0) == false) goto L17;
        serializeArray(r2, r3);
        return;
    L17:
        if (isCollection(r0) == false) goto L20;
        serializeCollect(r2, (Collection) r3);
        return;
    L20:
        if (isMap(r0) == false) goto L27;
        serializeMap(r2, (HashMap) r3);
        return;
    L27:
        r2.value(r3);     // Catch: JSONException -> L24
        return;
    L24:
        e = move-exception;
        e.printStackTrace();
        return;
    L29:
        r2.value(null);     // Catch: JSONException -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    private static void serializeArray(JSONStringer r2, Object r3) {
        r2.array();     // Catch: Exception -> L8
        int r0 = 0;
    L4:
        if (r0 >= Array.getLength(r3)) goto L6;
        serialize(r2, Array.get(r3, r0));     // Catch: Exception -> L8
        r0 = r0 + 1;     // Catch: Exception -> L8
        goto L4
    L6:
        r2.endArray();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private static void serializeCollect(JSONStringer r1, Collection<?> r2) {
        r1.array();     // Catch: Exception -> L8
        Iterator<?> r3 = r2.iterator();     // Catch: Exception -> L8
    L4:
        if (r3.hasNext() == false) goto L6;
        serialize(r1, r3.next());     // Catch: Exception -> L8
        goto L4
    L6:
        r1.endArray();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private static void serializeMap(JSONStringer r2, Map<?, ?> r3) {
        r2.object();     // Catch: Exception -> L8
        Iterator<Map.Entry<?, ?>> r4 = r3.entrySet().iterator();     // Catch: Exception -> L8
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<?, ?> r0 = r4.next();     // Catch: Exception -> L8
        r2.key((String) r0.getKey());     // Catch: Exception -> L8
        serialize(r2, r0.getValue());     // Catch: Exception -> L8
        goto L4
    L6:
        r2.endObject();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private static void serializeObject(JSONStringer r11, Object r12) {
        r11.object();     // Catch: Exception -> L18
        Class<?> r0 = r12.getClass();     // Catch: Exception -> L18
        Method[] r1 = r0.getDeclaredMethods();     // Catch: Exception -> L18
        Field[] r2 = r0.getDeclaredFields();     // Catch: Exception -> L18
        int r3 = r2.length;     // Catch: Exception -> L18
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L16;
        Field r6 = r2[r5];     // Catch: Exception -> L18
        String r7 = r6.getType().getSimpleName();     // Catch: Exception -> L21
        String r8 = parseMethodName(r6.getName(), "get");     // Catch: Exception -> L21
        if (haveMethod(r1, r8) == false) goto L15;
        Object r9 = r0.getMethod(r8, new Class[0]).invoke(r12, new Object[0]);     // Catch: Exception -> L21
        String r10 = null;
        if ("Date".equals(r7) == false) goto L11;
        String r13 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format((Date) r9);     // Catch: Exception -> L21
    L13:
        r10 = r13;
    L14:
        r11.key(r6.getName());     // Catch: Exception -> L21
        serialize(r11, r10);     // Catch: Exception -> L21
        goto L15
    L11:
        if (r9 == null) goto L14;
        r13 = String.valueOf(r9);     // Catch: Exception -> L21
    L15:
        r5 = r5 + 1;
        goto L3
    L16:
        r11.endObject();     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        e.printStackTrace();
    }

    public static void setFiedlValue(Object r4, Method r5, String r6, Object r7) {
        if (r7 == null) goto L35;
    L28:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if ("".equals(r7) == false) goto L6;
    L31:
        return;
    L6:
        if ("String".equals(r6) == false) goto L9;
        r5.invoke(r4, new Object[]{r7.toString()});     // Catch: Exception -> L28
        goto L31
    L9:
        if ("Date".equals(r6) == false) goto L12;
        r5.invoke(r4, new Object[]{new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).parse(r7.toString())});     // Catch: Exception -> L28
        goto L31
    L12:
        if ("Integer".equals(r6) == false) goto L14;
    L26:
        r5.invoke(r4, new Object[]{Integer.valueOf(Integer.parseInt(r7.toString()))});     // Catch: Exception -> L28
        goto L31
    L14:
        if ("int".equals(r6) == true) goto L26;
        if ("Long".equalsIgnoreCase(r6) == false) goto L20;
        r5.invoke(r4, new Object[]{Long.valueOf(Long.parseLong(r7.toString()))});     // Catch: Exception -> L28
        goto L31
    L20:
        if ("Double".equalsIgnoreCase(r6) == false) goto L23;
        r5.invoke(r4, new Object[]{Double.valueOf(Double.parseDouble(r7.toString()))});     // Catch: Exception -> L28
        goto L31
    L23:
        if ("Boolean".equalsIgnoreCase(r6) == false) goto L25;
        r5.invoke(r4, new Object[]{Boolean.valueOf(Boolean.parseBoolean(r7.toString()))});     // Catch: Exception -> L28
        goto L31
    L25:
        r5.invoke(r4, new Object[]{r7});     // Catch: Exception -> L28
        Log.e(TAG, TAG + ">>>>setFiedlValue -> not supper type" + r6);     // Catch: Exception -> L28
        goto L31
    }

    private static void setField(Object r2, Field r3, JSONObject r4) {
        String r0 = r3.getName();
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (isSingle(r3.getType()) == false) goto L8;
        Object r5 = r4.opt(r0);     // Catch: Exception -> L12
        if (r5 != null) goto L10;
        return;
    L10:
        r3.set(r2, r5);     // Catch: Exception -> L12
        return;
    L8:
        r5 = r4.optString(r0);     // Catch: Exception -> L12
        if (r5 != null) goto L10;
    }

    private static void setField(Object r2, Method r3, Field r4, JSONObject r5) {
        String r0 = r4.getName();
        Class<?> r6 = r4.getType();
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (isSingle(r6) == false) goto L8;
        Object r7 = r5.opt(r0);     // Catch: Exception -> L13
        if (r7 != null) goto L11;
        return;
    L11:
        setFiedlValue(r2, r3, r6.getSimpleName(), r7);     // Catch: Exception -> L13
        return;
    L8:
        r7 = r5.optString(r0);     // Catch: Exception -> L13
        if (r7 != null) goto L11;
    }

    private static void setField(Object r3, JSONObject r4) {
        Iterator<String> r0 = r4.keys();     // Catch: JSONException -> L7
        Map r5 = (Map) r3;     // Catch: JSONException -> L7
    L4:
        if (r0.hasNext() == false) goto L14;
        String r1 = r0.next();     // Catch: JSONException -> L7
        r5.put(r1, r4.get(r1));     // Catch: JSONException -> L7
        goto L4
    L14:
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    public static void setFieldValue(Object r12, Map<String, String> r13) {
        Class<?> r0 = r12.getClass();
        Method[] r1 = r0.getDeclaredMethods();
        Field[] r2 = r0.getDeclaredFields();
        int r3 = r2.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L34;
        Field r6 = r2[r5];
        String r7 = parseMethodName(r6.getName(), "set");     // Catch: Exception -> L35
        if (haveMethod(r1, r7) == false) goto L33;
        Method r8 = r0.getMethod(r7, new Class[]{r6.getType()});     // Catch: Exception -> L35
        String r9 = r13.get(r6.getName());     // Catch: Exception -> L35
        if (r9 == null) goto L33;
        if ("".equals(r9) == true) goto L33;
        String r10 = r6.getType().getSimpleName();     // Catch: Exception -> L35
        if ("String".equals(r10) == false) goto L16;
        r8.invoke(r12, new Object[]{r9});     // Catch: Exception -> L35
        goto L33
    L16:
        if ("Date".equals(r10) == false) goto L19;
        r8.invoke(r12, new Object[]{new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(r9)});     // Catch: Exception -> L35
        goto L33
    L19:
        if ("Integer".equals(r10) == false) goto L21;
    L32:
        r8.invoke(r12, new Object[]{Integer.valueOf(Integer.parseInt(r9))});     // Catch: Exception -> L35
        goto L33
    L21:
        if ("int".equals(r10) == true) goto L32;
        if ("Long".equalsIgnoreCase(r10) == false) goto L27;
        r8.invoke(r12, new Object[]{Long.valueOf(Long.parseLong(r9))});     // Catch: Exception -> L35
        goto L33
    L27:
        if ("Double".equalsIgnoreCase(r10) == false) goto L30;
        r8.invoke(r12, new Object[]{Double.valueOf(Double.parseDouble(r9))});     // Catch: Exception -> L35
        goto L33
    L30:
        if ("Boolean".equalsIgnoreCase(r10) == false) goto L33;
        r8.invoke(r12, new Object[]{Boolean.valueOf(Boolean.parseBoolean(r9))});     // Catch: Exception -> L35
    L33:
        r5 = r5 + 1;
        goto L3
    }

    public static String toJSON(Object r0) {
        return JSON.toJSONString(r0);
    }
}
