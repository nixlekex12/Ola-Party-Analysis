package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.a;
import io.objectbox.flatbuffers.c;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class StringMapConverter implements PropertyConverter<Map<String, String>, byte[]> {
    private static final AtomicReference<c> cachedBuilder = null;

    static {
        cachedBuilder = new AtomicReference();
    }

    public StringMapConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ byte[] convertToDatabaseValue(Map<String, String> r1) {
        return convertToDatabaseValue2(r1);
    }

    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public byte[] convertToDatabaseValue2(Map<String, String> r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        c r1 = cachedBuilder.getAndSet(null);
        if (r1 != null) goto L8;
        r1 = new c(new a(512), 3);
    L8:
        int r2 = r1.x();
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L10:
        if (r7.hasNext() == false) goto L18;
        Map.Entry<String, String> r3 = r7.next();
        if (r3.getKey() == null) goto L17;
        if (r3.getValue() == null) goto L17;
        r1.w(r3.getKey(), r3.getValue());
    L17:
        throw new IllegalArgumentException("Map keys or values must not be null");
    L18:
        r1.f(null, r2);
        ByteBuffer r8 = r1.h();
        byte[] r0 = new byte[r8.limit()];
        r8.get(r0);
        if (r8.limit() > 262144) goto L21;
        r1.c();
        cachedBuilder.getAndSet(r1);
    L21:
        return r0;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Map<String, String> convertToEntityProperty(byte[] r1) {
        return convertToEntityProperty2(r1);
    }

    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public Map<String, String> convertToEntityProperty2(byte[] r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        FlexBuffers.d r9 = FlexBuffers.g(new a(r8, r8.length)).h();
        int r0 = r9.b();
        FlexBuffers.c r1 = r9.f();
        FlexBuffers.j r10 = r9.g();
        HashMap r2 = new HashMap((int) ((((double) r0) / 0.75d) + 1.0d));
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L8;
        r2.put(r1.a(r3).toString(), r10.d(r3).i());
        r3 = r3 + 1;
        goto L6
    L8:
        return r2;
    }
}
