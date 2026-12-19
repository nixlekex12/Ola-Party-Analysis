package com.inmobi.media;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class m6<T> {

    @NotNull
    public static final a b = null;
    public static boolean c;

    @NotNull
    public final Map<kc, jc<?>> a;

    public static final class a {
        public a() {
        }

        public static final Object a(a r0, JSONArray r1, int r2, Class r3) {
            if (Intrinsics.c(Integer.TYPE, r3) == false) goto L6;
            Object r4 = Integer.valueOf(r1.getInt(r2));
        L21:
            Intrinsics.checkNotNullExpressionValue(r4, "when {\n                I…          }\n            }");
            return r4;
        L6:
            if (Intrinsics.c(Double.TYPE, r3) == false) goto L9;
            r4 = Double.valueOf(r1.getDouble(r2));
            goto L21
        L9:
            if (Intrinsics.c(Float.TYPE, r3) == false) goto L12;
            r4 = Float.valueOf((float) r1.getDouble(r2));
            goto L21
        L12:
            if (Intrinsics.c(Long.TYPE, r3) == false) goto L15;
            r4 = Long.valueOf(r1.getLong(r2));
            goto L21
        L15:
            if (Intrinsics.c(Byte.TYPE, r3) == false) goto L18;
            r4 = Byte.valueOf((byte) r1.getInt(r2));
            goto L21
        L18:
            if (Intrinsics.c(Short.TYPE, r3) == false) goto L20;
            r4 = Short.valueOf((short) r1.getInt(r2));
            goto L21
        L20:
            r4 = r1.get(r2);
            goto L21
        }

        public static final Object a(a r0, JSONObject r1, String r2, Class r3) {
            if (Intrinsics.c(Integer.TYPE, r3) == false) goto L6;
            Object r4 = Integer.valueOf(r1.getInt(r2));
        L21:
            Intrinsics.checkNotNullExpressionValue(r4, "when {\n                I…          }\n            }");
            return r4;
        L6:
            if (Intrinsics.c(Double.TYPE, r3) == false) goto L9;
            r4 = Double.valueOf(r1.getDouble(r2));
            goto L21
        L9:
            if (Intrinsics.c(Float.TYPE, r3) == false) goto L12;
            r4 = Float.valueOf((float) r1.getDouble(r2));
            goto L21
        L12:
            if (Intrinsics.c(Long.TYPE, r3) == false) goto L15;
            r4 = Long.valueOf(r1.getLong(r2));
            goto L21
        L15:
            if (Intrinsics.c(Byte.TYPE, r3) == false) goto L18;
            r4 = Byte.valueOf((byte) r1.getInt(r2));
            goto L21
        L18:
            if (Intrinsics.c(Short.TYPE, r3) == false) goto L20;
            r4 = Short.valueOf((short) r1.getInt(r2));
            goto L21
        L20:
            r4 = r1.get(r2);
            goto L21
        }

        public static final boolean a(a r0, Class r1) {
            if (Intrinsics.c(Integer.class, r1) == false) goto L5;
        L20:
            return true;
        L5:
            if (Intrinsics.c(Boolean.class, r1) == true) goto L20;
            if (Intrinsics.c(Double.class, r1) == true) goto L20;
            if (Intrinsics.c(Float.class, r1) == true) goto L20;
            if (Intrinsics.c(Long.class, r1) == true) goto L20;
            if (Intrinsics.c(String.class, r1) == true) goto L20;
            if (Intrinsics.c(Byte.class, r1) == true) goto L20;
            if (Intrinsics.c(Short.class, r1) == true) goto L20;
            return false;
        }

        public static final boolean a(a r0, Class r1, Class r2) {
            if (Modifier.isStatic(r1.getModifiers()) == false) goto L5;
        L7:
            return false;
        L5:
            if (Intrinsics.c(r1.getEnclosingClass(), r2) == false) goto L7;
            return true;
        }

        public static final boolean b(a r1, Class r2) {
            Class r3 = Integer.TYPE;
            if (Intrinsics.c(r3, r2) == false) goto L5;
        L34:
            return true;
        L5:
            if (Intrinsics.c(r3, r2) == true) goto L34;
            Class r4 = Boolean.TYPE;
            if (Intrinsics.c(r4, r2) == true) goto L34;
            if (Intrinsics.c(r4, r2) == true) goto L34;
            if (Intrinsics.c(Double.TYPE, r2) == true) goto L34;
            if (Intrinsics.c(Double.TYPE, r2) == true) goto L34;
            Class r5 = Float.TYPE;
            if (Intrinsics.c(r5, r2) == true) goto L34;
            if (Intrinsics.c(r5, r2) == true) goto L34;
            Class r6 = Long.TYPE;
            if (Intrinsics.c(r6, r2) == true) goto L34;
            if (Intrinsics.c(r6, r2) == true) goto L34;
            if (Intrinsics.c(String.class, r2) == true) goto L34;
            if (Intrinsics.c(Byte.TYPE, r2) == true) goto L34;
            if (Intrinsics.c(Byte.TYPE, r2) == true) goto L34;
            if (Intrinsics.c(Short.TYPE, r2) == true) goto L34;
            if (Intrinsics.c(Short.TYPE, r2) == true) goto L34;
            return false;
        }

        public final boolean a(Object r6, Object r7) {
            if (Intrinsics.c(r6.getClass(), r7.getClass()) == false) goto L35;
            Class<?> r0 = r6.getClass();
            if (Intrinsics.c(r0, Integer.TYPE) == false) goto L10;
            if (((Integer) r6).intValue() == ((Integer) r7).intValue()) goto L61;
        L62:
            return false;
        L61:
            return true;
        L10:
            if (Intrinsics.c(r0, Long.TYPE) == false) goto L15;
            if (((Long) r6).longValue() != ((Long) r7).longValue()) goto L62;
        L15:
            if (Intrinsics.c(r0, Boolean.TYPE) == false) goto L20;
            if (((Boolean) r6).booleanValue() != ((Boolean) r7).booleanValue()) goto L62;
        L20:
            if (Intrinsics.c(r0, Double.TYPE) == false) goto L25;
            if (((Double) r6).doubleValue() != ((Double) r7).doubleValue()) goto L62;
        L25:
            if (Intrinsics.c(r0, Byte.TYPE) == false) goto L30;
            if (((Byte) r6).byteValue() != ((Byte) r7).byteValue()) goto L62;
        L30:
            if (Intrinsics.c(r0, Short.TYPE) == false) goto L64;
            if (((Short) r6).shortValue() != ((Short) r7).shortValue()) goto L62;
        L64:
            return Intrinsics.c(r6, r7);
        L35:
            if (Intrinsics.c(r6.getClass(), Integer.class) == false) goto L42;
            if (Intrinsics.c(r7.getClass(), Long.class) == false) goto L42;
            if (((Integer) r6).intValue() != ((int) ((Long) r7).longValue())) goto L62;
        L42:
            if (Intrinsics.c(r6.getClass(), Long.class) == false) goto L49;
            if (Intrinsics.c(r7.getClass(), Integer.class) == false) goto L49;
            if (((int) ((Long) r6).longValue()) != ((Integer) r7).intValue()) goto L62;
        L49:
            if (Intrinsics.c(r6.getClass(), Integer.class) == false) goto L56;
            if (Intrinsics.c(r7.getClass(), Byte.class) == false) goto L56;
            if (((Integer) r6).intValue() != ((Byte) r7).byteValue()) goto L62;
        L56:
            if (Intrinsics.c(r6.getClass(), Byte.class) == false) goto L64;
            if (Intrinsics.c(r7.getClass(), Integer.class) == false) goto L64;
            if (((Byte) r6).byteValue() != ((Integer) r7).intValue()) goto L62;
            goto L61
        }

        public final boolean a(JSONArray r7, JSONArray r8) {
            if (r7.length() != r8.length()) goto L39;
            int r0 = r7.length();
            if (r0 <= 0) goto L31;
            int r1 = 0;
        L7:
            int r3 = r1 + 1;
            Object r4 = r7.get(r1);     // Catch: JSONException -> L28
            Object r2 = r8.get(r1);     // Catch: JSONException -> L28
            if ((r4 instanceof JSONObject) == false) goto L16;
            if ((r2 instanceof JSONObject) == false) goto L16;
            if (a((JSONObject) r4, (JSONObject) r2) == false) goto L14;
        L25:
            if (r3 >= r0) goto L31;
            r1 = r3;
            goto L7
        L14:
            return false;
        L16:
            if ((r4 instanceof JSONArray) == true) goto L18;
        L22:
            Intrinsics.checkNotNullExpressionValue(r4, "o1");     // Catch: JSONException -> L28
            Intrinsics.checkNotNullExpressionValue(r2, "o2");     // Catch: JSONException -> L28
            if (a(r4, r2) == true) goto L25;
            return false;
        L18:
            if ((r2 instanceof JSONArray) == false) goto L22;
            if (a((JSONArray) r4, (JSONArray) r2) == true) goto L25;
            return false;
        L28:
            e = move-exception;
            Intrinsics.o("Exception caught compareJSON : ", e.getMessage());
            return false;
        L31:
            return true;
        L39:
            return false;
        }

        @JvmStatic
        public final boolean a(@NotNull JSONObject r6, @NotNull JSONObject r7) {
            Intrinsics.checkNotNullParameter(r6, "json1");
            Intrinsics.checkNotNullParameter(r7, "json2");
            if (r6.length() != r7.length()) goto L46;
            Iterator<String> r0 = r6.keys();
        L6:
            if (r0.hasNext() == false) goto L28;
            String r1 = r0.next();
            Object r3 = r6.get(r1);     // Catch: JSONException -> L25
            Object r2 = r7.get(r1);     // Catch: JSONException -> L25
            if ((r3 instanceof JSONObject) == false) goto L16;
            if ((r2 instanceof JSONObject) == false) goto L16;
            if (a((JSONObject) r3, (JSONObject) r2) == true) goto L6;
            return false;
        L16:
            if ((r3 instanceof JSONArray) == false) goto L22;
            if ((r2 instanceof JSONArray) == false) goto L22;
            if (a((JSONArray) r3, (JSONArray) r2) == true) goto L6;
            return false;
        L22:
            Intrinsics.checkNotNullExpressionValue(r3, "o1");     // Catch: JSONException -> L25
            Intrinsics.checkNotNullExpressionValue(r2, "o2");     // Catch: JSONException -> L25
            if (a(r3, r2) == true) goto L6;
            return false;
        L25:
            e = move-exception;
            Intrinsics.o("Exception caught compareJSON : ", e.getMessage());
            return false;
        L28:
            return true;
        L46:
            return false;
        }

        @JvmStatic
        public final void b(@NotNull Object r6, @NotNull Object r7) {
            Intrinsics.checkNotNullParameter(r6, "copyFrom");
            Intrinsics.checkNotNullParameter(r7, "copyTo");
            Class<?> r0 = r6.getClass();
            if (r0.isAssignableFrom(r7.getClass()) == false) goto L11;
            Object r8 = r0.cast(r7);
            Intrinsics.checkNotNullExpressionValue(r8, "type.cast(_copyTo)");
            Field[] r1 = r0.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(r1, "type.declaredFields");
            int r2 = 0;
            int r3 = r1.length;
        L5:
            if (r2 >= r3) goto L18;
            Field r4 = r1[r2];
            r2 = r2 + 1;
            r4.setAccessible(true);     // Catch: IllegalAccessException -> L9
            r4.set(r8, r4.get(r6));     // Catch: IllegalAccessException -> L9
        L9:
            e = move-exception;
            Intrinsics.o("Exception while copying : ", e.getMessage());
            goto L5
        L18:
            return;
        }
    }

    static {
        b = new a();
    }

    public m6() {
        this.a = new HashMap();
    }

    @JvmStatic
    public static final void a(@NotNull Object r1, @NotNull Object r2) {
        b.b(r1, r2);
    }

    public static final /* synthetic */ void a(boolean r0) {
        c = r0;
    }

    public static final /* synthetic */ boolean a() {
        return c;
    }

    @JvmStatic
    public static final boolean a(@NotNull JSONObject r1, @NotNull JSONObject r2) {
        return b.a(r1, r2);
    }

    public static final /* synthetic */ String b() {
        return "m6";
    }

    @JvmStatic
    public static final void b(boolean r0) {
        a(r0);
    }

    @NotNull
    public final m6<T> a(@NotNull kc r2, @NotNull jc<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "types");
        this.a.put(r2, r3);
        return this;
    }

    @Nullable
    public final T a(@NotNull JSONObject r2, @NotNull Class<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "jsonObject");
        Intrinsics.checkNotNullParameter(r3, "type");
        return r3.cast(a(r2, r3, null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(JSONObject r18, Class<?> r19, Object r20, Object r21) {
        Object r3 = null;
        r19.getSimpleName();     // Catch: Exception -> L239
        r19.toString();     // Catch: Exception -> L239
        Objects.toString(r20);     // Catch: Exception -> L239
        boolean r4 = true;
        if (r21 == null) goto L251;
        Object r6 = r21;
    L40:
        if (r19.getSuperclass() == null) goto L42;
        Class<? super Object> r7 = r19.getSuperclass();     // Catch: Exception -> L239
        Intrinsics.o("fromJSON : Processing for parent ", r7.getSimpleName());     // Catch: Exception -> L239
        Intrinsics.checkNotNullExpressionValue(r7, "parentType");     // Catch: Exception -> L239
        r6 = a(r18, r7, r20, r6);     // Catch: Exception -> L239
    L42:
        Field[] r8 = r19.getDeclaredFields();     // Catch: Exception -> L239
        Intrinsics.checkNotNullExpressionValue(r8, "type.declaredFields");     // Catch: Exception -> L239
        int r9 = r8.length;     // Catch: Exception -> L239
        int r10 = 0;
    L43:
        if (r10 >= r9) goto L284;
        Field r11 = r8[r10];     // Catch: Exception -> L239
        r10 = r10 + 1;     // Catch: Exception -> L239
        r11.setAccessible(r4);     // Catch: Exception -> L239
        String r12 = r11.getName();     // Catch: Exception -> L239
        Intrinsics.o("Parsing : ", r12);     // Catch: Exception -> L239
        if (Intrinsics.c(r12, "shadow$_klass_") == false) goto L48;
    L46:
        Field[] r22 = r8;
    L235:
        r8 = r22;
        r4 = true;
        goto L43
    L48:
        if (Modifier.isStatic(r11.getModifiers()) == true) goto L46;
        if (r11.isAnnotationPresent(e5.class) == true) goto L46;
        if (r18.has(r12) == true) goto L56;
    L232:
        r22 = r8;
        if (r11.isAnnotationPresent(ia.class) == false) goto L235;
        throw new JSONException("NonNullable field " + r12 + " is not present or null in the JSONObject");     // Catch: Exception -> L239
    L56:
        if (r18.isNull(r12) == true) goto L232;
        Class<?> r13 = r11.getType();     // Catch: Exception -> L239
        Class<?> r14 = Integer.TYPE;     // Catch: Exception -> L239
        if (Intrinsics.c(r14, r13) == false) goto L62;
    L226:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        int r2 = r18.getInt(r11.getName());     // Catch: Exception -> L239
        if (r11.getType() != r14) goto L230;
        r11.getName();     // Catch: Exception -> L180
        r11.setInt(r6, r2);     // Catch: Exception -> L180
        goto L235
    L230:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Integer.valueOf(r2));     // Catch: Exception -> L180
        goto L235
    L62:
        if (Intrinsics.c(r14, r13) == true) goto L226;
        if (Intrinsics.c(Integer.class, r13) == true) goto L226;
        Class r15 = Boolean.TYPE;     // Catch: Exception -> L239
        if (Intrinsics.c(r15, r13) == false) goto L69;
    L210:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        String r5 = r11.getName();     // Catch: Exception -> L239
        boolean r16 = r18.getBoolean(r5);     // Catch: JSONException -> L214 Exception -> L239
    L218:
        Boolean r17 = Boolean.valueOf(r16);     // Catch: Exception -> L239
        if (r11.getType() != Boolean.TYPE) goto L223;
        if (r17 == null) goto L223;
        r11.setBoolean(r6, r17.booleanValue());     // Catch: Exception -> L225
    L223:
        r11.set(r6, r17);     // Catch: Exception -> L225
        goto L235
    L225:
        Intrinsics.o("Not assigning ", r11.getName());     // Catch: Exception -> L239
        goto L235
    L215:
        if (r18.getInt(r5) == 0) goto L217;
        r16 = true;
        goto L218
    L217:
        r16 = false;
        goto L218
    L69:
        if (Intrinsics.c(r15, r13) == true) goto L210;
        if (Intrinsics.c(Boolean.class, r13) == true) goto L210;
        if (Intrinsics.c(Double.TYPE, r13) == false) goto L76;
    L203:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        double r23 = r18.getDouble(r11.getName());     // Catch: Exception -> L239
        if (r11.getType() != Double.TYPE) goto L208;
        r11.getName();     // Catch: Exception -> L180
        r11.setDouble(r6, r23);     // Catch: Exception -> L180
        goto L235
    L208:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Double.valueOf(r23));     // Catch: Exception -> L180
        goto L235
    L76:
        if (Intrinsics.c(Double.TYPE, r13) == true) goto L203;
        if (Intrinsics.c(Double.class, r13) == true) goto L203;
        Class<?> r110 = Float.TYPE;     // Catch: Exception -> L239
        if (Intrinsics.c(r110, r13) == false) goto L83;
    L195:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        float r24 = (float) r18.getDouble(r11.getName());
        if (r11.getType() != r110) goto L201;
        r11.getName();     // Catch: Exception -> L180
        r11.setFloat(r6, r24);     // Catch: Exception -> L180
        goto L235
    L201:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Float.valueOf(r24));     // Catch: Exception -> L180
        goto L235
    L83:
        if (Intrinsics.c(r110, r13) == true) goto L195;
        if (Intrinsics.c(Float.class, r13) == true) goto L195;
        Class<?> r111 = Long.TYPE;     // Catch: Exception -> L239
        if (Intrinsics.c(r111, r13) == false) goto L90;
    L188:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        long r25 = r18.getLong(r11.getName());     // Catch: Exception -> L239
        if (r11.getType() != r111) goto L193;
        r11.getName();     // Catch: Exception -> L180
        r11.setLong(r6, r25);     // Catch: Exception -> L180
        goto L235
    L193:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Long.valueOf(r25));     // Catch: Exception -> L180
        goto L235
    L90:
        if (Intrinsics.c(r111, r13) == true) goto L188;
        if (Intrinsics.c(Long.class, r13) == true) goto L188;
        if (Intrinsics.c(Byte.TYPE, r13) == false) goto L97;
    L181:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        byte r26 = (byte) r18.getInt(r11.getName());
        if (r11.getType() != Byte.TYPE) goto L186;
        r11.getName();     // Catch: Exception -> L180
        r11.setByte(r6, r26);     // Catch: Exception -> L180
        goto L235
    L186:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Byte.valueOf(r26));     // Catch: Exception -> L180
        goto L235
    L97:
        if (Intrinsics.c(Byte.TYPE, r13) == true) goto L181;
        if (Intrinsics.c(Byte.class, r13) == true) goto L181;
        if (Intrinsics.c(String.class, r13) == false) goto L106;
        Object r112 = r18.getString(r12);     // Catch: Exception -> L239
    L104:
        r11.set(r6, r112);     // Catch: Exception -> L239
        goto L46
    L106:
        if (Intrinsics.c(Short.TYPE, r13) == false) goto L108;
    L173:
        r22 = r8;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        short r27 = (short) r18.getInt(r11.getName());
        if (r11.getType() != Short.TYPE) goto L178;
        r11.getName();     // Catch: Exception -> L180
        r11.setShort(r6, r27);     // Catch: Exception -> L180
        goto L235
    L178:
        r11.getName();     // Catch: Exception -> L180
        r11.set(r6, Short.valueOf(r27));     // Catch: Exception -> L180
        goto L235
    L180:
        r11.getName();     // Catch: Exception -> L239
        goto L235
    L108:
        if (Intrinsics.c(Short.TYPE, r13) == true) goto L173;
        if (Intrinsics.c(Short.class, r13) == true) goto L173;
        if (Intrinsics.c(JSONObject.class, r13) == false) goto L118;
        Intrinsics.checkNotNullExpressionValue(r11, "field");     // Catch: Exception -> L239
        r112 = r18.getJSONObject(r11.getName());     // Catch: Exception -> L239
        JSONObject r113 = new JSONObject();     // Catch: Exception -> L239
        Intrinsics.checkNotNullParameter(r11, "<this>");     // Catch: Exception -> L239
        if (r112 != null) goto L104;
        r112 = r113;
        goto L104
    L118:
        if (Intrinsics.c(JSONArray.class, r13) == false) goto L122;
        r112 = r18.getJSONArray(r12);     // Catch: Exception -> L239
        goto L104
    L122:
        if (Map.class.isAssignableFrom(r13) == false) goto L141;
        Map<kc, jc<?>> r114 = this.a;     // Catch: Exception -> L239
        Intrinsics.checkNotNullExpressionValue(r12, "fieldName");     // Catch: Exception -> L239
        jc<?> r115 = r114.get(new kc(r12, r19));     // Catch: Exception -> L239
        if ((r115 instanceof v7) == false) goto L140;
        JSONObject r116 = r18.optJSONObject(r12);     // Catch: Exception -> L239
        v7 r117 = (v7) r115;     // Catch: Exception -> L239
        if (r116 == null) goto L46;
        Intrinsics.o("fromJSON : Found Map object - ", r116);     // Catch: Exception -> L239
        Map r118 = kotlin.jvm.internal.e0.d((Map) ((v7) r115).a().construct());     // Catch: Exception -> L239
        Iterator<String> r119 = r116.keys();     // Catch: Exception -> L239
    L129:
        if (r119.hasNext() == false) goto L139;
        String r28 = r119.next();     // Catch: Exception -> L239
        a r29 = b;     // Catch: Exception -> L239
        Intrinsics.checkNotNullExpressionValue(r28, "key");     // Catch: Exception -> L171
        Object r30 = a.a(r29, r116, r28, ((v7) r115).b);     // Catch: Exception -> L171
        Field[] r210 = r8;
        if (a.b(r29, ((v7) r115).b) == false) goto L135;
        r30 = ((v7) r115).b.cast(r30);     // Catch: Exception -> L171
    L138:
        r117.getClass();     // Catch: Exception -> L171
        Intrinsics.checkNotNullParameter(r118, "map");     // Catch: Exception -> L171
        r118.put(r28, r30);     // Catch: Exception -> L171
        r8 = r210;
        goto L129
    L135:
        if (a.a(r29, ((v7) r115).b) == true) goto L138;
        JSONObject r31 = r116.getJSONObject(r28);     // Catch: Exception -> L171
        Intrinsics.checkNotNullExpressionValue(r31, "mapJson.getJSONObject(key)");     // Catch: Exception -> L171
        r30 = a(r31, r117.b);     // Catch: Exception -> L171
    L171:
        e = e;
        r3 = null;
    L240:
        Log.getStackTraceString(e);
        return r3;
    L139:
        r22 = r8;
        r11.set(r6, r118);     // Catch: Exception -> L171
    L170:
        r3 = null;
        goto L235
    L140:
        r22 = r8;
        Intrinsics.o("fromJSON : Ignoring field, as Map rule not defined - ", r13.getSimpleName());     // Catch: Exception -> L171
        goto L170
    L141:
        r22 = r8;
        if (List.class.isAssignableFrom(r13) == false) goto L165;
        Map<kc, jc<?>> r32 = this.a;     // Catch: Exception -> L171
        Intrinsics.checkNotNullExpressionValue(r12, "fieldName");     // Catch: Exception -> L171
        jc<?> r33 = r32.get(new kc(r12, r19));     // Catch: Exception -> L171
        if ((r33 instanceof d7) == false) goto L170;
        JSONArray r34 = r18.optJSONArray(r12);     // Catch: Exception -> L171
        if (r34 == null) goto L170;
        List r35 = kotlin.jvm.internal.e0.c(((d7) r33).b());     // Catch: Exception -> L171
        int r36 = r34.length();     // Catch: Exception -> L171
        if (r36 <= 0) goto L164;
        int r120 = 0;
    L150:
        int r121 = r120 + 1;     // Catch: Exception -> L171
        a r122 = b;     // Catch: Exception -> L171
        Object r123 = a.a(r122, r34, r120, ((d7) r33).c());     // Catch: Exception -> L171
        if (a.b(r122, r123.getClass()) == false) goto L155;
        Object r37 = ((d7) r33).c().cast(r123);     // Catch: Exception -> L171
    L153:
        r123 = r37;
    L158:
        if (r123 != null) goto L160;
        Intrinsics.o("fromJSON : Found null object for JSONArray : ", r12);     // Catch: Exception -> L171
    L161:
        if (r121 >= r36) goto L164;
        r120 = r121;
        goto L150
    L160:
        r35.add(r123);     // Catch: Exception -> L171
        goto L161
    L155:
        if (a.a(r122, r123.getClass()) == true) goto L158;
        JSONObject r38 = r34.getJSONObject(r120);     // Catch: Exception -> L171
        Intrinsics.checkNotNullExpressionValue(r38, "listJson.getJSONObject(i)");     // Catch: Exception -> L171
        r37 = a(r38, ((d7) r33).c());     // Catch: Exception -> L171
    L164:
        r11.set(r6, r35);     // Catch: Exception -> L171
        goto L170
    L165:
        JSONObject r39 = r18.optJSONObject(r12);     // Catch: Exception -> L171
        if (r39 == null) goto L170;
        Intrinsics.o("fromJSON : Found JSONObject - ", r6);     // Catch: Exception -> L171
        Intrinsics.checkNotNullExpressionValue(r13, "fieldType");     // Catch: Exception -> L171
        r3 = null;
        r11.set(r6, a(r39, r13, r6, null));     // Catch: Exception -> L239
        goto L235
    L284:
        return r6;
    L251:
        Constructor<?>[] r40 = r19.getDeclaredConstructors();     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r40, "constructors");     // Catch: Exception -> L36
        if (r40.length != 0) goto L9;
        boolean r41 = true;
    L10:
        if (r41 == false) goto L12;
        r6 = r19.newInstance();     // Catch: Exception -> L36
        goto L40
    L12:
        Constructor<?> r42 = r40[0];     // Catch: Exception -> L36
        r42.setAccessible(true);     // Catch: Exception -> L36
        int r43 = r42.getParameterTypes().length;     // Catch: Exception -> L36
        if (r43 != 0) goto L15;
        r6 = r42.newInstance(new Object[0]);     // Catch: Exception -> L36
        goto L40
    L15:
        Object[] r44 = new Object[r43];     // Catch: Exception -> L36
        Class<?>[] r45 = r42.getParameterTypes();     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r45, "constructor.parameterTypes");     // Catch: Exception -> L36
        int r124 = r45.length;     // Catch: Exception -> L36
        int r125 = 0;
        int r126 = 0;
    L16:
        if (r125 >= r124) goto L34;
        Class<?> r127 = r45[r125];     // Catch: Exception -> L36
        r125 = r125 + 1;     // Catch: Exception -> L36
        int r128 = r126 + 1;     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r127, "p");     // Catch: Exception -> L36
        if (Intrinsics.c(Integer.TYPE, r127) == false) goto L20;
    L32:
        Object r129 = 0;     // Catch: Exception -> L36
    L33:
        r44[r126] = r129;     // Catch: Exception -> L36
        r126 = r128;
        goto L16
    L20:
        if (Intrinsics.c(Long.TYPE, r127) == true) goto L32;
        if (Intrinsics.c(Boolean.TYPE, r127) == false) goto L26;
        r129 = Boolean.FALSE;     // Catch: Exception -> L36
        goto L33
    L26:
        if (Intrinsics.c(Double.TYPE, r127) == false) goto L28;
    L31:
        r129 = Double.valueOf(0.0d);     // Catch: Exception -> L36
        goto L33
    L28:
        if (Intrinsics.c(Float.TYPE, r127) == true) goto L31;
        r129 = null;
        goto L33
    L34:
        r6 = r42.newInstance(Arrays.copyOf(r44, r43));     // Catch: Exception -> L36
        goto L40
    L9:
        r41 = false;
    L36:
        r19.toString();     // Catch: Exception -> L239
        return null;
    L239:
        e = e;
        goto L240
    }

    @Nullable
    public final JSONObject a(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        return a(r2, r2.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Byte] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Short] */
    /* JADX WARN: Type inference failed for: r3v38, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v44, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final JSONObject a(Object r17, Class<?> r18) {
        Intrinsics.o("toJSON : Processing for ", r18.getSimpleName());     // Catch: Exception -> L168
        Class<? super Object> r4 = r18.getSuperclass();     // Catch: Exception -> L168
        if (r4 != null) goto L6;
    L8:
        ?? r5 = 0;
    L9:
        if (r5 != 0) goto L11;
        r5 = new JSONObject();     // Catch: Exception -> L168
    L11:
        Field[] r6 = r18.getDeclaredFields();     // Catch: Exception -> L168
        Intrinsics.checkNotNullExpressionValue(r6, "type.declaredFields");     // Catch: Exception -> L168
        int r7 = 0;
        int r8 = r6.length;     // Catch: Exception -> L168
    L12:
        if (r7 >= r8) goto L250;
        Field r9 = r6[r7];     // Catch: Exception -> L168
        r7 = r7 + 1;     // Catch: Exception -> L168
        r9.setAccessible(true);     // Catch: Exception -> L168
        if (r9.get(r17) == null) goto L15;
        Class<?> r10 = r9.getType();     // Catch: Exception -> L168
        if (Modifier.isStatic(r9.getModifiers()) == true) goto L12;
        if (r9.isAnnotationPresent(e5.class) == true) goto L12;
        a r11 = b;     // Catch: Exception -> L168
        Intrinsics.checkNotNullExpressionValue(r10, "fieldType");     // Catch: Exception -> L168
        if (a.a(r11, r18, r10) == true) goto L12;
        String r12 = r9.getName();     // Catch: Exception -> L168
        Class r13 = Integer.TYPE;     // Catch: Exception -> L168
        if (Intrinsics.c(r13, r10) == true) goto L162;
        if (Intrinsics.c(r13, r10) == true) goto L162;
        if (Intrinsics.c(Integer.class, r10) == true) goto L162;
        Class r14 = Boolean.TYPE;     // Catch: Exception -> L168
        if (Intrinsics.c(r14, r10) == true) goto L157;
        if (Intrinsics.c(r14, r10) == true) goto L157;
        if (Intrinsics.c(Boolean.class, r10) == true) goto L157;
        if (Intrinsics.c(Double.TYPE, r10) == true) goto L152;
        if (Intrinsics.c(Double.TYPE, r10) == true) goto L152;
        if (Intrinsics.c(Double.class, r10) == true) goto L152;
        Class r15 = Float.TYPE;     // Catch: Exception -> L168
        if (Intrinsics.c(r15, r10) == true) goto L147;
        if (Intrinsics.c(r15, r10) == true) goto L147;
        if (Intrinsics.c(Float.class, r10) == true) goto L147;
        Class r16 = Long.TYPE;     // Catch: Exception -> L168
        if (Intrinsics.c(r16, r10) == true) goto L142;
        if (Intrinsics.c(r16, r10) == true) goto L142;
        if (Intrinsics.c(Long.class, r10) == true) goto L142;
        if (Intrinsics.c(Byte.TYPE, r10) == true) goto L137;
        if (Intrinsics.c(Byte.TYPE, r10) == true) goto L137;
        if (Intrinsics.c(Byte.class, r10) == true) goto L137;
        if (Intrinsics.c(String.class, r10) == true) goto L136;
        if (Intrinsics.c(JSONObject.class, r10) == true) goto L136;
        if (Intrinsics.c(JSONArray.class, r10) == true) goto L136;
        if (Intrinsics.c(Short.TYPE, r10) == true) goto L131;
        if (Intrinsics.c(Short.TYPE, r10) == true) goto L131;
        if (Intrinsics.c(Short.class, r10) == true) goto L131;
        if (Map.class.isAssignableFrom(r10) == true) goto L84;
        if (List.class.isAssignableFrom(r10) == false) goto L127;
        Map<kc, jc<?>> r3 = this.a;     // Catch: Exception -> L168
        Intrinsics.checkNotNullExpressionValue(r12, "fieldName");     // Catch: Exception -> L168
        jc<?> r19 = r3.get(new kc(r12, r18));     // Catch: Exception -> L168
        Intrinsics.e(r19);     // Catch: Exception -> L168
        if ((r19 instanceof d7) == false) goto L126;
        ?? r20 = new JSONArray();     // Catch: Exception -> L168
        Object r21 = r9.get(r17);     // Catch: Exception -> L168
        if (r21 == null) goto L125;
        Iterator r22 = ((List) r21).iterator();     // Catch: Exception -> L168
    L111:
        if (r22.hasNext() == false) goto L125;
        Object r23 = r22.next();     // Catch: Exception -> L168
        if (r23 == null) goto L111;
        a r110 = b;     // Catch: Exception -> L168
        if (a.b(r110, r23.getClass()) == false) goto L118;
    L121:
        Object r111 = r23;
    L122:
        if (r111 == null) goto L123;
        r20.put(r111);     // Catch: Exception -> L168
        goto L111
    L123:
        Intrinsics.o("toJSON : Found null object for JSONArray : ", r23.getClass());     // Catch: Exception -> L168
        goto L111
    L118:
        if (a.a(r110, r23.getClass()) == true) goto L121;
        r111 = a(r23, r23.getClass());     // Catch: Exception -> L168
    L125:
        r5.put(r12, r20);     // Catch: Exception -> L168
        goto L12
    L126:
        String r24 = "toJSON : Ignoring field, as List rule not defined - ";
        String r25 = r10.getSimpleName();     // Catch: Exception -> L168
    L102:
        Intrinsics.o(r24, r25);     // Catch: Exception -> L168
        goto L12
    L127:
        Object r26 = r9.get(r17);     // Catch: Exception -> L168
        if (r26 == null) goto L130;
        r20 = a(r26, r26.getClass());     // Catch: Exception -> L168
        goto L125
    L130:
        r24 = "toJSON : Ignoring field, as type can't be converted - ";
        r25 = r10.getSimpleName();     // Catch: Exception -> L168
        goto L102
    L84:
        Map<kc, jc<?>> r112 = this.a;     // Catch: Exception -> L168
        Intrinsics.checkNotNullExpressionValue(r12, "fieldName");     // Catch: Exception -> L168
        jc<?> r113 = r112.get(new kc(r12, r18));     // Catch: Exception -> L168
        if ((r113 instanceof v7) == true) goto L86;
        r24 = "toJSON : Ignoring field, as Map rule not defined - ";
        r25 = r10.getSimpleName();     // Catch: Exception -> L168
        goto L102
    L86:
        JSONObject r27 = new JSONObject();     // Catch: Exception -> L168
        Object r28 = r9.get(r17);     // Catch: Exception -> L168
        if (r28 == null) goto L100;
        Map r29 = (Map) r28;     // Catch: Exception -> L168
        v7 r114 = (v7) r113;     // Catch: Exception -> L168
        Iterator r115 = r29.keySet().iterator();     // Catch: Exception -> L168
    L90:
        if (r115.hasNext() == false) goto L100;
        Object r116 = r115.next();     // Catch: Exception -> L168
        r114.getClass();     // Catch: Exception -> L168
        Intrinsics.checkNotNullParameter(r29, "map");     // Catch: Exception -> L168
        Object r117 = r29.get(r116);     // Catch: Exception -> L168
        if (r117 == null) goto L90;
        a r118 = b;     // Catch: Exception -> L168
        if (a.b(r118, r117.getClass()) == false) goto L96;
    L99:
        r27.put(r116.toString(), r117);     // Catch: Exception -> L168
        goto L90
    L96:
        if (a.a(r118, r117.getClass()) == true) goto L99;
        r117 = a(r117, r117.getClass());     // Catch: Exception -> L168
    L100:
        r5.put(r12, r27);     // Catch: Exception -> L168
    L131:
        Object r30 = r9.get(r17);     // Catch: Exception -> L168
        if (r30 == null) goto L135;
        r20 = Short.valueOf(((Short) r30).shortValue());     // Catch: Exception -> L168
        goto L125
    L135:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Short");     // Catch: Exception -> L168
    L136:
        r20 = r9.get(r17);     // Catch: Exception -> L168
    L137:
        Object r31 = r9.get(r17);     // Catch: Exception -> L168
        if (r31 == null) goto L141;
        r20 = Byte.valueOf(((Byte) r31).byteValue());     // Catch: Exception -> L168
        goto L125
    L141:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");     // Catch: Exception -> L168
    L142:
        Object r32 = r9.get(r17);     // Catch: Exception -> L168
        if (r32 == null) goto L146;
        r5.put(r12, ((Long) r32).longValue());     // Catch: Exception -> L168
        goto L12
    L146:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");     // Catch: Exception -> L168
    L147:
        Object r33 = r9.get(r17);     // Catch: Exception -> L168
        if (r33 == null) goto L151;
        r20 = Float.valueOf(((Float) r33).floatValue());     // Catch: Exception -> L168
        goto L125
    L151:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");     // Catch: Exception -> L168
    L152:
        Object r34 = r9.get(r17);     // Catch: Exception -> L168
        if (r34 == null) goto L156;
        r5.put(r12, ((Double) r34).doubleValue());     // Catch: Exception -> L168
        goto L12
    L156:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");     // Catch: Exception -> L168
    L157:
        Object r35 = r9.get(r17);     // Catch: Exception -> L168
        if (r35 == null) goto L161;
        r5.put(r12, ((Boolean) r35).booleanValue());     // Catch: Exception -> L168
        goto L12
    L161:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L168
    L162:
        Object r36 = r9.get(r17);     // Catch: Exception -> L168
        if (r36 == null) goto L166;
        r5.put(r12, ((Integer) r36).intValue());     // Catch: Exception -> L168
        goto L12
    L166:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L168
    L15:
        Intrinsics.o("toJSON : Ignoring for field as no entry in Object ", r9.getName());     // Catch: Exception -> L168
        goto L12
    L250:
        return r5;
    L6:
        if (Intrinsics.c(Object.class, r4) == true) goto L8;
        Class<? super Object> r37 = r18.getSuperclass();     // Catch: Exception -> L168
        Intrinsics.o("toJSON : Processing for parent ", r37.getSimpleName());     // Catch: Exception -> L168
        Intrinsics.checkNotNullExpressionValue(r37, "parentType");     // Catch: Exception -> L168
        r5 = a(r17, r37);     // Catch: Exception -> L168
    L168:
        e = move-exception;
        Intrinsics.o("Returning null, Exception caught toJSON : ", e.getMessage());
        return null;
    }
}
