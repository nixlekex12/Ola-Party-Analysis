package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class EnumSerializer implements ObjectSerializer {
    public static final EnumSerializer instance = null;
    private final Member member;

    static {
        instance = new EnumSerializer();
    }

    public EnumSerializer() {
        this.member = null;
    }

    public EnumSerializer(Member r1) {
        this.member = r1;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        Member r6 = this.member;
        if (r6 != null) goto L15;
        r1.out.writeEnum((Enum) r2);
        return;
    L15:
    L12:
        e = move-exception;
        throw new JSONException("getEnumValue error", e);
    L7:
        if ((r6 instanceof Field) == false) goto L9;
        Object r7 = ((Field) r6).get(r2);     // Catch: Exception -> L12
    L10:
        r1.write(r7);
        return;
    L9:
        r7 = ((Method) r6).invoke(r2, new Object[0]);     // Catch: Exception -> L12
        goto L10
    }
}
