package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import com.squareup.wire.ProtoAdapter;
import com.yy.base.utils.p1;
import common.Header;
import common.Response;
import common.Result;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class t {
    private static final Map<Class<? extends AndroidMessage>, ProtoAdapter> a = null;

    static {
        a = new ConcurrentHashMap();
    }

    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> com.yy.hiyo.proto.rpc.a<REQ, RES> a(REQ r3, com.yy.hiyo.proto.callback.d<RES> r4) {
        com.yy.hiyo.proto.rpc.a<REQ, RES> r0 = f(r3);
        if (r4 == null) goto L12;
        Class r5 = e(r4);
        if (r5 == null) goto L12;
        if (r5 == r0.e) goto L12;
        throw new IllegalArgumentException("检查你的请求res和响应res是否是对应关系 type:" + r5 + ",method.res" + r0.e);
    L12:
        if (com.yy.base.g.f == false) goto L14;
    L15:
        s0.c(r3);
    L16:
        return r0;
    L14:
        if (com.yy.base.utils.g.e() == false) goto L16;
        goto L15
    }

    public static Type b(Object r8, Class<?> r9) {
        Class<?> r10 = r8.getClass();
        Type[] r0 = r10.getGenericInterfaces();
        int r1 = r0.length;
        ParameterizedType r5 = null;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L10;
        Type r6 = r0[r4];
        if ((r6 instanceof ParameterizedType) == false) goto L9;
        ParameterizedType r7 = (ParameterizedType) r6;
        if (r9.isAssignableFrom((Class) r7.getRawType()) == false) goto L9;
        r5 = r7;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        if (r5 != null) goto L16;
        Type r11 = r10.getGenericSuperclass();
        if ((r11 instanceof ParameterizedType) == false) goto L16;
        ParameterizedType r12 = (ParameterizedType) r11;
        if (r9.isAssignableFrom((Class) r12.getRawType()) == false) goto L16;
        r5 = r12;
    L16:
        if (r5 != null) goto L18;
    L21:
        return null;
    L18:
        if (r5.getActualTypeArguments().length <= 0) goto L21;
        return r5.getActualTypeArguments()[0];
    }

    public static <T> Type c(T r5, Class<T> r6) {
        Type[] r0 = r5.getClass().getGenericInterfaces();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        Type r3 = r0[r2];
        if ((r3 instanceof ParameterizedType) == false) goto L9;
        if (r6.isAssignableFrom((Class) ((ParameterizedType) r3).getRawType()) == false) goto L9;
        return r3;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        Type r7 = r5.getClass().getGenericSuperclass();
        if ((r7 instanceof ParameterizedType) == true) goto L13;
        return null;
    L13:
        if (r6.isAssignableFrom((Class) ((ParameterizedType) r7).getRawType()) == false) goto L21;
        return r7;
    L21:
        return null;
    }

    public static <T extends AndroidMessage> ProtoAdapter<T> d(Class<T> r3) {
        ProtoAdapter<T> r0 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        Map<Class<? extends AndroidMessage>, ProtoAdapter> r1 = a;
        if (r1.containsKey(r3) == true) goto L8;
        r0 = ProtoAdapter.get(r3);     // Catch: Exception -> L11
        r1.put(r3, r0);     // Catch: Exception -> L11
        return r0;
    L11:
        e = move-exception;
        if (com.yy.base.g.f == true) goto L16;
        com.yy.base.logger.m.e("ProtoUtils", e);
        return r0;
    L16:
        throw e;
    L8:
        return r1.get(r3);
    }

    public static <RES extends AndroidMessage<RES, ?>> Class<RES> e(com.yy.hiyo.proto.callback.d<RES> r2) {
        ParameterizedType r3 = (ParameterizedType) c(r2, com.yy.hiyo.proto.callback.d.class);
        if (r3 != null) goto L5;
    L7:
        return null;
    L5:
        if ((r3.getActualTypeArguments()[0] instanceof Class) == false) goto L7;
        return (Class) r3.getActualTypeArguments()[0];
    }

    @Deprecated
    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> com.yy.hiyo.proto.rpc.a<REQ, RES> f(REQ r0) {
        return com.yy.hiyo.proto.rpc.b.b(r0.getClass());
    }

    public static String g(com.joyy.hagorpc.v r4) {
        if (r4 != null) goto L6;
        return "header is null";
    L6:
        return p1.o("name: %s, method: %s, seq: %d, lang: %s, code: %d, version: %s, msgtype: %s, extend: %d", new Object[]{r4.a, r4.g, Long.valueOf(r4.b), r4.d, Long.valueOf(r4.c), r4.h, r4.i, Integer.valueOf(r4.l.size())});
    }

    public static String h(Header r3) {
        if (r3 != null) goto L6;
        return "header is null";
    L6:
        return p1.o("name: %s, method: %s, seq: %d, lang: %s, code: %d, version: %s, msgtype: %s, extend: %d", new Object[]{r3.sname, r3.method, r3.seqid, r3.lang, r3.code, r3.version, r3.msgtype, Integer.valueOf(r3.extend.size())});
    }

    public static boolean i(Response r4) {
        if (r4 == null) goto L8;
        Result r5 = r4.result;
        if (r5 == null) goto L8;
        if (r5.magic.longValue() != 1214343023) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean j(com.yy.hiyo.proto.rpc.a r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.f != 21000) goto L6;
        return true;
    }

    public static <T extends AndroidMessage<T, ?>> T k(ProtoAdapter<T> r0, byte[] r1) {
        return r0.decode(r1);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("ProtoUtils", e);
        return null;
    }

    public static Object l(Type r2, byte[] r3) {
    L28:
        e = move-exception;
        com.yy.base.logger.m.c("ProtoUtils", "parseObject fail, type: " + r2, e, new Object[0]);
        return null;
    L3:
        if ((r2 instanceof Class) == false) goto L16;
        Class r0 = (Class) r2;     // Catch: Exception -> L28
        if (byte[].class.isAssignableFrom(r0) == false) goto L8;
        return r3;
    L8:
        if (AndroidMessage.class.isAssignableFrom(r0) == false) goto L14;
        ProtoAdapter r1 = d(r0);     // Catch: Exception -> L28
        if (r1 != null) goto L12;
        return null;
    L12:
        return k(r1, r3);
    L14:
        return com.yy.base.utils.json.a.k(p1.a(r3), r2);
    L16:
        if ((r2 instanceof GenericArrayType) == false) goto L26;
        Type r4 = ((GenericArrayType) r2).getGenericComponentType();     // Catch: Exception -> L28
        if ((r4 instanceof Class) == false) goto L23;
        if (Byte.TYPE.isAssignableFrom((Class) r4) == false) goto L34;
        return r3;
    L34:
        return null;
    L23:
        if (p1.k(r4.toString(), "byte") == false) goto L35;
        return r3;
    L35:
        return null;
    L26:
        if (p1.k(r2.toString(), "byte[]") == false) goto L36;
        return r3;
    L36:
        return null;
    }
}
