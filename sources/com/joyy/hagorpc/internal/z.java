package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.MSGTYPE;
import common.Header;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class z {

    @NotNull
    public static final z a = null;

    static {
        a = new z();
    }

    private z() {
    }

    @NotNull
    public final com.joyy.hagorpc.v a(@NotNull Header r21) {
        Intrinsics.checkNotNullParameter(r21, "<this>");
        String r1 = r21.sname;
        String r2 = "";
        if (r1 != null) goto L5;
        String r4 = "";
    L6:
        Long r3 = r21.seqid;
        long r5 = 0;
        if (r3 != null) goto L9;
        long r7 = 0;
    L10:
        Long r6 = r21.code;
        if (r6 == null) goto L14;
        r5 = r6.longValue();
    L14:
        long r9 = r5;
        String r8 = r21.lang;
        if (r8 != null) goto L17;
        r8 = "";
    L17:
        String r10 = r21.tid;
        if (r10 != null) goto L20;
        String r11 = "";
    L21:
        String r12 = r21.roomid;
        if (r12 != null) goto L24;
        String r13 = "";
    L25:
        String r14 = r21.method;
        if (r14 != null) goto L28;
        String r15 = "";
    L29:
        String r16 = r21.version;
        if (r16 != null) goto L32;
        String r17 = "";
    L33:
        MSGTYPE r18 = com.joyy.hagorpc.w.a(r21.msgtype.getValue());
        Boolean r19 = r21.back_ground;
        if (r19 != null) goto L36;
        boolean r110 = false;
    L37:
        ByteString r20 = r21.f1020biz;
        if (r20 == null) goto L41;
        byte[] r22 = r20.toByteArray();
        if (r22 == null) goto L41;
    L42:
        byte[] r111 = r22;
        Map<String, ByteString> r23 = r21.extend;
        if (r23 == null) goto L49;
        LinkedHashMap r24 = new LinkedHashMap();
        Iterator<Map.Entry<String, ByteString>> r25 = r23.entrySet().iterator();
    L46:
        if (r25.hasNext() == false) goto L48;
        Map.Entry<String, ByteString> r26 = r25.next();
        String r112 = r2;
        String r27 = r26.getKey();
        ByteString r28 = r26.getValue();
        Intrinsics.checkNotNullExpressionValue(r27, "key");
        r24.put(r27, r28.toByteArray());
        r25 = r25;
        r2 = r112;
        goto L46
    L48:
        String r113 = r2;
        Map r29 = r24;
    L50:
        ByteString r30 = r21.routing_key;
        if (r30 == null) goto L54;
        byte[] r31 = r30.toByteArray();
        if (r31 == null) goto L54;
    L55:
        byte[] r114 = r31;
        String r0 = r21.gameid;
        if (r0 == null) goto L60;
        r113 = r0;
    L60:
        return new com.joyy.hagorpc.v(r4, r7, r9, r8, r11, r13, r15, r17, r18, r110, r111, r29, r114, r113);
    L54:
        r31 = ByteString.EMPTY.toByteArray();
        goto L55
    L49:
        r113 = "";
        r29 = kotlin.collections.j0.h();
    L41:
        r22 = ByteString.EMPTY.toByteArray();
        goto L42
    L36:
        r110 = r19.booleanValue();
        goto L37
    L32:
        r17 = r16;
        goto L33
    L28:
        r15 = r14;
        goto L29
    L24:
        r13 = r12;
        goto L25
    L20:
        r11 = r10;
        goto L21
    L9:
        r7 = r3.longValue();
        goto L10
    L5:
        r4 = r1;
        goto L6
    }

    @NotNull
    public final Header b(@NotNull com.joyy.hagorpc.v r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<Map.Entry<String, byte[]>> r1 = r7.l.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry<String, byte[]> r2 = r1.next();
        String r3 = r2.getKey();
        byte[] r4 = r2.getValue();
        r0.put(r3, ByteString.Companion.of(Arrays.copyOf(r4, r4.length)));
        goto L4
    L6:
        Header.Builder r5 = new Header.Builder().sname(r7.a).seqid(Long.valueOf(r7.b)).code(Long.valueOf(r7.c)).lang(r7.d).tid(r7.e).roomid(r7.f).method(r7.g).version(r7.h).msgtype(Header.MSGTYPE.fromValue(r7.i.getValue())).back_ground(Boolean.valueOf(r7.j));
        byte[] r6 = r7.k;
        ByteString r8 = null;
        if (r6 == null) goto L9;
        ByteString r9 = ByteString.Companion.of(Arrays.copyOf(r6, r6.length));
    L10:
        Header.Builder r10 = r5.biz(r9).extend(r0);
        byte[] r11 = r7.m;
        if (r11 == null) goto L13;
        r8 = ByteString.Companion.of(Arrays.copyOf(r11, r11.length));
    L13:
        Header r12 = r10.routing_key(r8).gameid(r7.n).build();
        Intrinsics.checkNotNullExpressionValue(r12, "Builder()\n            .s…eid)\n            .build()");
        return r12;
    L9:
        r9 = null;
        goto L10
    }
}
