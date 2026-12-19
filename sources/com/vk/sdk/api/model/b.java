package com.vk.sdk.api.model;

import android.os.Parcelable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class b {
    private static Object a(JSONArray r4, Class r5) throws JSONException {
        Object r0 = Array.newInstance(r5.getComponentType(), r4.length());
        Class<?> r6 = r5.getComponentType();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L21;
        Object r2 = r4.opt(r1);     // Catch: IllegalArgumentException -> L12 IllegalAccessException -> L15 InstantiationException -> L18
        if (VKApiModel.class.isAssignableFrom(r6) == true) goto L8;
    L10:
        Array.set(r0, r1, r2);     // Catch: IllegalArgumentException -> L12 IllegalAccessException -> L15 InstantiationException -> L18
        r1 = r1 + 1;
        goto L4
    L8:
        if ((r2 instanceof JSONObject) == false) goto L10;
        r2 = ((VKApiModel) r6.newInstance()).parse((JSONObject) r2);     // Catch: IllegalArgumentException -> L12 IllegalAccessException -> L15 InstantiationException -> L18
        goto L10
    L15:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L12:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L18:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L21:
        return r0;
    }

    public static boolean b(JSONObject r2, String r3) {
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.optInt(r3, 0) != 1) goto L7;
        return true;
    }

    public static int c(JSONObject r1, String r2) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return r1.optInt(r2, 0);
    }

    public static long d(JSONObject r2, String r3) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return r2.optLong(r3, 0);
    }

    public static <T> T e(T r10, JSONObject r11) throws JSONException {
        if (r11.has("response") == false) goto L5;
        r11 = r11.optJSONObject("response");
    L5:
        if (r11 != null) goto L7;
        return r10;
    L7:
        Field[] r0 = r10.getClass().getFields();
        int r1 = r0.length;
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L97;
        Field r4 = r0[r3];
        boolean r5 = true;
        r4.setAccessible(true);
        String r6 = r4.getName();
        Class<?> r7 = r4.getType();
        Object r8 = r11.opt(r6);
        if (r8 == null) goto L81;
        if (r7.isPrimitive() == true) goto L15;
    L41:
        Object r9 = r4.get(r10);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        if (r8.getClass().equals(r7) == false) goto L45;
    L80:
        r4.set(r10, r8);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L45:
        if (r7.isArray() == false) goto L50;
        if ((r8 instanceof JSONArray) == false) goto L50;
        r8 = a((JSONArray) r8, r7);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
    L50:
        if (VKPhotoSizes.class.isAssignableFrom(r7) == false) goto L55;
        if ((r8 instanceof JSONArray) == false) goto L55;
        r8 = r7.getConstructor(new Class[]{JSONArray.class}).newInstance(new Object[]{(JSONArray) r8});     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
    L55:
        if (VKAttachments.class.isAssignableFrom(r7) == false) goto L60;
        if ((r8 instanceof JSONArray) == false) goto L60;
        r8 = r7.getConstructor(new Class[]{JSONArray.class}).newInstance(new Object[]{(JSONArray) r8});     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
    L60:
        if (VKList.class.equals(r7) == false) goto L75;
        Class r12 = (Class) ((ParameterizedType) r4.getGenericType()).getActualTypeArguments()[0];     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        if (VKApiModel.class.isAssignableFrom(r12) == true) goto L64;
    L79:
        r8 = r9;
        goto L80
    L64:
        if (Parcelable.class.isAssignableFrom(r12) == false) goto L79;
        if (a.class.isAssignableFrom(r12) == false) goto L79;
        if ((r8 instanceof JSONArray) == false) goto L72;
        VKList r13 = new VKList((JSONArray) r8, r12);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
    L70:
        r8 = r13;
        goto L80
    L72:
        if ((r8 instanceof JSONObject) == false) goto L79;
        r13 = new VKList((JSONObject) r8, r12);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L70
    L75:
        if (VKApiModel.class.isAssignableFrom(r7) == false) goto L79;
        if ((r8 instanceof JSONObject) == false) goto L79;
        r8 = ((VKApiModel) r7.newInstance()).parse((JSONObject) r8);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L80
    L15:
        if ((r8 instanceof Number) == false) goto L41;
        Number r14 = (Number) r8;     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        if (r7.equals(Integer.TYPE) == false) goto L20;
        r4.setInt(r10, r14.intValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L20:
        if (r7.equals(Long.TYPE) == false) goto L23;
        r4.setLong(r10, r14.longValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L23:
        if (r7.equals(Float.TYPE) == false) goto L26;
        r4.setFloat(r10, r14.floatValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L26:
        if (r7.equals(Double.TYPE) == false) goto L29;
        r4.setDouble(r10, r14.doubleValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L29:
        if (r7.equals(Boolean.TYPE) == false) goto L36;
        if (r14.intValue() == 1) goto L34;
        r5 = false;
    L34:
        r4.setBoolean(r10, r5);     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L36:
        if (r7.equals(Short.TYPE) == false) goto L39;
        r4.setShort(r10, r14.shortValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L39:
        if (r7.equals(Byte.TYPE) == false) goto L81;
        r4.setByte(r10, r14.byteValue());     // Catch: NoSuchMethodError -> L82 InvocationTargetException -> L85 NoSuchMethodException -> L88 IllegalAccessException -> L91 InstantiationException -> L94
        goto L81
    L91:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L94:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L82:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L88:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L85:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L81:
        r3 = r3 + 1;
        goto L8
    L97:
        return r10;
    }
}
