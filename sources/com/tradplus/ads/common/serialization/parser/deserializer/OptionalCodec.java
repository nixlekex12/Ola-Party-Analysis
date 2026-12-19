package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes4.dex */
public class OptionalCodec implements ObjectSerializer, ObjectDeserializer {
    public static OptionalCodec instance;

    static {
        instance = new OptionalCodec();
    }

    public OptionalCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3) {
        if (r2 != OptionalInt.class) goto L11;
        Integer r4 = TypeUtils.castToInt(r1.parseObject(Integer.class));
        if (r4 != null) goto L9;
        return (T) b1.a();
    L9:
        return (T) c1.a(r4.intValue());
    L11:
        if (r2 != OptionalLong.class) goto L19;
        Long r5 = TypeUtils.castToLong(r1.parseObject(Long.class));
        if (r5 != null) goto L17;
        return (T) o0.a();
    L17:
        return (T) p0.a(r5.longValue());
    L19:
        if (r2 != OptionalDouble.class) goto L26;
        Double r6 = TypeUtils.castToDouble(r1.parseObject(Double.class));
        if (r6 != null) goto L25;
        return (T) q0.a();
    L25:
        return (T) r0.a(r6.doubleValue());
    L26:
        Object r7 = r1.parseObject(TypeUtils.unwrapOptional(r2));
        if (r7 != null) goto L31;
        return (T) s0.a();
    L31:
        return (T) t0.a(r7);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        if (r2 != null) goto L6;
        r1.writeNull();
        return;
    L6:
        if ((r2 instanceof Optional) == false) goto L14;
        Optional r6 = (Optional) r2;
        if (n0.a(r6) == false) goto L10;
        Object r7 = u0.a(r6);
    L11:
        r1.write(r7);
        return;
    L10:
        r7 = null;
        goto L11
    L14:
        if ((r2 instanceof OptionalDouble) == false) goto L21;
        OptionalDouble r8 = (OptionalDouble) r2;
        if (v0.a(r8) == false) goto L18;
        r1.write(Double.valueOf(w0.a(r8)));
        return;
    L18:
        r1.writeNull();
        return;
    L21:
        if ((r2 instanceof OptionalInt) == false) goto L28;
        OptionalInt r9 = (OptionalInt) r2;
        if (x0.a(r9) == false) goto L25;
        r1.out.writeInt(y0.a(r9));
        return;
    L25:
        r1.writeNull();
        return;
    L28:
        if ((r2 instanceof OptionalLong) == false) goto L35;
        OptionalLong r10 = (OptionalLong) r2;
        if (z0.a(r10) == false) goto L32;
        r1.out.writeLong(a1.a(r10));
        return;
    L32:
        r1.writeNull();
        return;
    L35:
        throw new JSONException("not support optional : " + r2.getClass());
    }
}
