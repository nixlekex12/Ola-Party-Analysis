package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class JsonUtil {
    private static final String BYTE_BYTE = "_byte_";
    private static final String LIST_FIELD_VALUE = "_value_";
    private static final String LIST_ITEM_VALUE = "_list_item_";
    private static final String LIST_SIZE = "_list_size_";
    private static final String MAP_MAP = "_map_";
    private static final String NEXT_ITEM = "_next_item_";
    private static final String PRE_PKG = "com.huawei";
    private static final String TAG = "JsonUtil";
    protected static final int VAL_BYTE = 2;
    protected static final int VAL_ENTITY = 0;
    protected static final int VAL_LIST = 1;
    protected static final int VAL_MAP = 3;
    protected static final int VAL_NULL = -1;
    protected static final String VAL_TYPE = "_val_type_";

    public JsonUtil() {
    }

    private static String createInnerJsonString(IMessageEntity r9) throws IllegalAccessException, JSONException {
        Class<?> r0 = r9.getClass();
        JSONObject r1 = new JSONObject();
    L3:
        if (r0 == null) goto L12;
        Field[] r2 = r0.getDeclaredFields();
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L10;
        Field r5 = r2[r4];
        if (r5.isAnnotationPresent(Packed.class) == false) goto L9;
        boolean r6 = r5.isAccessible();
        setAccessible(r5, true);
        String r7 = r5.getName();
        Object r8 = r5.get(r9);
        setAccessible(r5, r6);
        disposeType(r7, r8, r1);
    L9:
        r4 = r4 + 1;
        goto L5
    L10:
        r0 = r0.getSuperclass();
        goto L3
    L12:
        return r1.toString();
    }

    public static String createJsonString(IMessageEntity r4) {
        if (r4 != null) goto L14;
        HMSLog.e(TAG, "createJsonString error, the input IMessageEntity is null");
        return "";
    L14:
        return createInnerJsonString(r4);
    L10:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "catch IllegalAccessException ";
    L12:
        r2.append(r3);
        r2.append(e.getMessage());
        HMSLog.e(TAG, r2.toString());
        return "";
    L8:
        e = e;
        r2 = new StringBuilder();
        r3 = "catch JSONException ";
        goto L12
    }

    private static boolean disposeType(String r2, Object r3, JSONObject r4) throws JSONException, IllegalAccessException {
        if ((r3 instanceof String) == false) goto L7;
        Object r5 = (String) r3;
    L5:
        r4.put(r2, r5);
        return true;
    L7:
        if ((r3 instanceof Integer) == false) goto L10;
        r4.put(r2, ((Integer) r3).intValue());
        return true;
    L10:
        if ((r3 instanceof Short) == false) goto L13;
        r5 = (Short) r3;
        goto L5
    L13:
        if ((r3 instanceof Long) == false) goto L16;
        r5 = (Long) r3;
        goto L5
    L16:
        if ((r3 instanceof Float) == false) goto L19;
        r5 = (Float) r3;
        goto L5
    L19:
        if ((r3 instanceof Double) == false) goto L22;
        r5 = (Double) r3;
        goto L5
    L22:
        if ((r3 instanceof Boolean) == false) goto L25;
        r5 = (Boolean) r3;
        goto L5
    L25:
        if ((r3 instanceof JSONObject) == false) goto L28;
        r5 = (JSONObject) r3;
        goto L5
    L28:
        if ((r3 instanceof byte[]) == false) goto L31;
        writeByte(r2, (byte[]) r3, r4);
        return true;
    L31:
        if ((r3 instanceof List) == false) goto L34;
        writeList(r2, (List) r3, r4);
        return true;
    L34:
        if ((r3 instanceof Map) == false) goto L37;
        writeMap(r2, (Map) r3, r4);
        return true;
    L37:
        if ((r3 instanceof IMessageEntity) == true) goto L44;
    L43:
        return false;
    L44:
        r4.put(r2, createInnerJsonString((IMessageEntity) r3));     // Catch: IllegalAccessException -> L41
        return true;
    L41:
        e = move-exception;
        HMSLog.e(TAG, "IllegalAccessException , " + e);
        goto L43
    }

    public static Object getInfoFromJsonobject(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L14:
        return null;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L14;
        JSONObject r0 = new JSONObject(r2);     // Catch: JSONException -> L13
        if (r0.has(r3) == true) goto L10;
        return null;
    L10:
        Object r4 = r0.get(r3);     // Catch: JSONException -> L13
        if ((r4 instanceof String) == false) goto L14;
        return r4;
    L13:
        HMSLog.e(TAG, "getInfoFromJsonobject:parser json error :" + r3);
        goto L14
    }

    public static int getIntValue(JSONObject r1, String r2) throws JSONException {
        if (r1 != null) goto L4;
    L6:
        return -1;
    L4:
        if (r1.has(r2) == false) goto L6;
        return r1.getInt(r2);
    }

    private static Object getObjectValue(String r2, JSONObject r3) throws JSONException {
        if (r3.has(r2) == true) goto L5;
        String r0 = "header";
        if (r3.has("header") == true) goto L9;
    L12:
        r0 = "body";
        if (r3.has("body") == true) goto L15;
        return null;
    L15:
        if (r3.getJSONObject("body").has(r2) == true) goto L11;
        return null;
    L11:
        return r3.getJSONObject(r0).get(r2);
    L9:
        if (r3.getJSONObject("header").has(r2) == false) goto L12;
    L5:
        return r3.get(r2);
    }

    public static String getStringValue(JSONObject r1, String r2) throws JSONException {
        if (r1 != null) goto L4;
    L6:
        return null;
    L4:
        if (r1.has(r2) == false) goto L6;
        return r1.getString(r2);
    }

    public static IMessageEntity jsonToEntity(String r8, IMessageEntity r9) {
        Class<?> r1 = r9.getClass();     // Catch: JSONException -> L15
        JSONObject r2 = new JSONObject(r8);     // Catch: JSONException -> L15
    L4:
        if (r1 == null) goto L17;
        Field[] r10 = r1.getDeclaredFields();     // Catch: JSONException -> L15
        int r3 = r10.length;     // Catch: JSONException -> L15
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L13;
        Field r5 = r10[r4];     // Catch: JSONException -> L15
        if (r5.isAnnotationPresent(Packed.class) == false) goto L12;
        readFiled(r9, r5, r2);     // Catch: IllegalAccessException -> L11 JSONException -> L15
    L11:
        HMSLog.e(TAG, "jsonToEntity, set value of the field exception, field name:" + r5.getName());     // Catch: JSONException -> L15
    L12:
        r4 = r4 + 1;     // Catch: JSONException -> L15
        goto L6
    L13:
        r1 = r1.getSuperclass();     // Catch: JSONException -> L15
    L17:
        return r9;
    L15:
        e = move-exception;
        HMSLog.e(TAG, "catch JSONException when parse jsonString" + e.getMessage());
        goto L17
    }

    private static byte[] readByte(JSONObject r2) throws JSONException {
        return Base64.decode(r2.getString(BYTE_BYTE));
    L4:
        e = move-exception;
        HMSLog.e(TAG, "readByte failed : " + e.getMessage());
        return null;
    }

    private static void readFiled(IMessageEntity r2, Field r3, JSONObject r4) throws JSONException, IllegalAccessException {
        Object r5 = readJson(r2, r3, r4);
        if (r5 == null) goto L6;
        boolean r0 = r3.isAccessible();
        setAccessible(r3, true);
        r3.set(r2, r5);
        setAccessible(r3, r0);
        return;
    }

    private static Object readJson(IMessageEntity r4, Field r5, JSONObject r6) throws JSONException, IllegalAccessException {
        Object r7 = getObjectValue(r5.getName(), r6);
        if (r7 != null) goto L32;
    L31:
        return null;
    L32:
    L30:
        HMSLog.e(TAG, "InstantiationException  ");
        goto L31
    L5:
        if (r5.getType().getName().startsWith(PRE_PKG) == false) goto L11;
        if ((r5.getType().newInstance() instanceof IMessageEntity) == false) goto L11;
        return jsonToEntity((String) r7, (IMessageEntity) r5.getType().newInstance());
    L11:
        if ((r7 instanceof JSONObject) == true) goto L13;
    L29:
        return r7;
    L13:
        if (((JSONObject) r7).has(VAL_TYPE) == false) goto L29;
        int r8 = ((JSONObject) r7).getInt(VAL_TYPE);     // Catch: InstantiationException -> L30
        if (r8 == 1) goto L28;
        if (r8 == 0) goto L28;
        if (r8 != 2) goto L23;
        return readByte((JSONObject) r7);
    L23:
        if (r8 == 3) goto L25;
        HMSLog.e(TAG, "cannot support type : " + r8);     // Catch: InstantiationException -> L30
        goto L31
    L25:
        return readMap(r5.getGenericType(), (JSONObject) r7);
    L28:
        return readList(r5.getGenericType(), (JSONObject) r7);
    }

    private static List<Object> readList(Type r7, JSONObject r8) throws JSONException, IllegalAccessException, InstantiationException {
        int r0 = r8.getInt(LIST_SIZE);
        int r1 = r8.getInt(VAL_TYPE);
        ArrayList r2 = new ArrayList(r0);
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L12;
        Object r5 = r8.get(LIST_ITEM_VALUE + r4);
        if (r1 != 0) goto L9;
        r5 = jsonToEntity((String) r5, (IMessageEntity) ((Class) ((ParameterizedType) r7).getActualTypeArguments()[0]).newInstance());
    L7:
        r2.add(r5);
    L11:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r1 != 1) goto L11;
    L12:
        return r2;
    }

    private static Map readMap(Type r4, JSONObject r5) throws JSONException, IllegalAccessException, InstantiationException {
        Class r6 = (Class) ((ParameterizedType) r4).getActualTypeArguments()[1];
        JSONArray r0 = new JSONArray(r5.getString(MAP_MAP));
        HashMap r7 = new HashMap();
        int r1 = 0;
    L4:
        if (r1 >= r0.length()) goto L10;
        if ((r6.newInstance() instanceof IMessageEntity) == false) goto L8;
        IMessageEntity r2 = jsonToEntity(r0.getString(r1 + 1), (IMessageEntity) r6.newInstance());
        r7.put(r0.get(r1), r2);
    L9:
        r1 = r1 + 2;
        goto L4
    L8:
        r7.put(r0.get(r1), r0.get(r1 + 1));
        goto L9
    L10:
        return r7;
    }

    private static void setAccessible(final Field r1, final boolean r2) {
        AccessController.doPrivileged(new AnonymousClass1(r1, r2));
    }

    private static void writeByte(String r3, byte[] r4, JSONObject r5) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put(VAL_TYPE, 2);
        r0.put(BYTE_BYTE, Base64.encode(r4));     // Catch: IllegalArgumentException -> L5
    L7:
        r5.put(r3, r0);
        return;
    L5:
        e = move-exception;
        HMSLog.e(TAG, "writeByte failed : " + e.getMessage());
        goto L7
    }

    private static void writeList(String r6, List<?> r7, JSONObject r8) throws JSONException, IllegalAccessException {
        JSONObject r0 = new JSONObject();
        r0.put(VAL_TYPE, 1);
        r0.put(LIST_SIZE, r7.size());
        int r3 = 0;
    L4:
        if (r3 >= r7.size()) goto L9;
        disposeType(LIST_ITEM_VALUE + r3, r7.get(r3), r0);
        if ((r7.get(r3) instanceof IMessageEntity) == false) goto L8;
        r0.put(VAL_TYPE, 0);
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        r8.put(r6, r0);
    }

    private static void writeMap(String r4, Map r5, JSONObject r6) throws JSONException, IllegalAccessException {
        Iterator r7 = r5.entrySet().iterator();
        JSONArray r0 = new JSONArray();
    L4:
        if (r7.hasNext() == false) goto L12;
        Map.Entry r1 = (Map.Entry) r7.next();
        Object r2 = r1.getKey();
        Object r3 = r1.getValue();
        if ((r2 instanceof IMessageEntity) == false) goto L8;
        r2 = createInnerJsonString((IMessageEntity) r2);
    L8:
        r0.put(r2);
        if ((r3 instanceof IMessageEntity) == false) goto L11;
        r3 = createInnerJsonString((IMessageEntity) r3);
    L11:
        r0.put(r3);
        goto L4
    L12:
        JSONObject r8 = new JSONObject();
        r8.put(VAL_TYPE, 3);
        r8.put(MAP_MAP, r0.toString());
        r6.put(r4, r8);
    }
}
