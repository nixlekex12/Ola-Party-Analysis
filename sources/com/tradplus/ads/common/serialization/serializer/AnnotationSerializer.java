package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AnnotationSerializer implements ObjectSerializer {
    public static AnnotationSerializer instance;
    private static volatile Class sun_AnnotationType;
    private static volatile boolean sun_AnnotationType_error;
    private static volatile Method sun_AnnotationType_getInstance;
    private static volatile Method sun_AnnotationType_members;

    static {
        instance = new AnnotationSerializer();
    }

    public AnnotationSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r6, Object r7, Object r8, Type r9, int r10) {
        Class<?>[] r11 = r7.getClass().getInterfaces();
        if (r11.length == 1) goto L5;
        return;
    L5:
        if (r11[0].isAnnotation() == false) goto L75;
        Class<?> r12 = r11[0];
        if (sun_AnnotationType != null) goto L16;
        if (sun_AnnotationType_error == true) goto L16;
        sun_AnnotationType = Class.forName("sun.reflect.annotation.AnnotationType");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        sun_AnnotationType_error = true;
        throw new JSONException("not support Type Annotation.", th);
    L16:
        if (sun_AnnotationType == null) goto L58;
        if (sun_AnnotationType_getInstance != null) goto L27;
        if (sun_AnnotationType_error == true) goto L27;
        sun_AnnotationType_getInstance = sun_AnnotationType.getMethod("getInstance", new Class[]{Class.class});     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        sun_AnnotationType_error = true;
        throw new JSONException("not support Type Annotation.", th);
    L27:
        if (sun_AnnotationType_members != null) goto L36;
        if (sun_AnnotationType_error == true) goto L36;
        sun_AnnotationType_members = sun_AnnotationType.getMethod("members", new Class[0]);     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        sun_AnnotationType_error = true;
        throw new JSONException("not support Type Annotation.", th);
    L36:
        if (sun_AnnotationType_getInstance == null) goto L56;
        if (sun_AnnotationType_error == true) goto L56;
        Object[] r2 = {r12};     // Catch: Throwable -> L52
        Object r13 = null;
        Map r0 = (Map) sun_AnnotationType_members.invoke(sun_AnnotationType_getInstance.invoke(null, r2), new Object[0]);     // Catch: Throwable -> L49
        JSONObject r14 = new JSONObject(r0.size());
        Iterator r1 = r0.entrySet().iterator();
    L43:
        if (r1.hasNext() == false) goto L47;
        Map.Entry r3 = (Map.Entry) r1.next();
        r13 = ((Method) r3.getValue()).invoke(r7, new Object[0]);     // Catch: Throwable -> L60
    L46:
        r14.put2((String) r3.getKey(), JSON.toJSON(r13));
        goto L43
    L47:
        r6.write(r14);
        return;
    L49:
        th = move-exception;
        sun_AnnotationType_error = true;
        throw new JSONException("not support Type Annotation.", th);
    L52:
        th = move-exception;
        sun_AnnotationType_error = true;
        throw new JSONException("not support Type Annotation.", th);
    L56:
        throw new JSONException("not support Type Annotation.");
    L58:
        throw new JSONException("not support Type Annotation.");
    }
}
