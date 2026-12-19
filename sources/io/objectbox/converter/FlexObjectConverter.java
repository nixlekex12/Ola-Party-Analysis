package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.a;
import io.objectbox.flatbuffers.c;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class FlexObjectConverter implements PropertyConverter<Object, byte[]> {
    private static final AtomicReference<c> cachedBuilder = null;

    static {
        cachedBuilder = new AtomicReference();
    }

    public FlexObjectConverter() {
    }

    private void addMap(c r6, String r7, Map<Object, Object> r8) {
        int r0 = r6.x();
        Iterator<Map.Entry<Object, Object>> r9 = r8.entrySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L46;
        Map.Entry<Object, Object> r1 = r9.next();
        Object r2 = r1.getKey();
        Object r3 = r1.getValue();
        if (r2 == null) goto L45;
        if (r3 == null) goto L45;
        checkMapKeyType(r2);
        String r4 = r2.toString();
        if ((r3 instanceof Map) == true) goto L10;
        if ((r3 instanceof List) == true) goto L13;
        if ((r3 instanceof String) == true) goto L16;
        if ((r3 instanceof Boolean) == true) goto L19;
        if ((r3 instanceof Byte) == true) goto L22;
        if ((r3 instanceof Short) == true) goto L26;
        if ((r3 instanceof Integer) == true) goto L29;
        if ((r3 instanceof Long) == true) goto L32;
        if ((r3 instanceof Float) == true) goto L35;
        if ((r3 instanceof Double) == true) goto L38;
        if ((r3 instanceof byte[]) == false) goto L43;
        r6.i(r4, (byte[]) r3);
        goto L4
    L43:
        throw new IllegalArgumentException("Map values of this type are not supported: " + r3.getClass().getSimpleName());
    L38:
        r6.o(r4, ((Double) r3).doubleValue());
        goto L4
    L35:
        r6.p(r4, ((Float) r3).floatValue());
        goto L4
    L32:
        r6.t(r4, ((Long) r3).longValue());
        goto L4
    L29:
        int r5 = ((Integer) r3).intValue();
    L23:
        r6.s(r4, r5);
        goto L4
    L26:
        r5 = ((Short) r3).intValue();
        goto L23
    L22:
        r5 = ((Byte) r3).intValue();
        goto L23
    L19:
        r6.k(r4, ((Boolean) r3).booleanValue());
        goto L4
    L16:
        r6.w(r4, (String) r3);
        goto L4
    L13:
        addVector(r6, r4, (List) r3);
        goto L4
    L10:
        addMap(r6, r4, (Map) r3);
    L45:
        throw new IllegalArgumentException("Map keys or values must not be null");
    L46:
        r6.f(r7, r0);
    }

    private void addValue(c r3, Object r4) {
        if ((r4 instanceof Map) == false) goto L6;
        addMap(r3, null, (Map) r4);
        return;
    L6:
        if ((r4 instanceof List) == false) goto L9;
        addVector(r3, null, (List) r4);
        return;
    L9:
        if ((r4 instanceof String) == false) goto L12;
        r3.v((String) r4);
        return;
    L12:
        if ((r4 instanceof Boolean) == false) goto L15;
        r3.l(((Boolean) r4).booleanValue());
        return;
    L15:
        if ((r4 instanceof Byte) == false) goto L19;
        int r5 = ((Byte) r4).intValue();
    L17:
        r3.q(r5);
        return;
    L19:
        if ((r4 instanceof Short) == false) goto L22;
        r5 = ((Short) r4).intValue();
        goto L17
    L22:
        if ((r4 instanceof Integer) == false) goto L25;
        r5 = ((Integer) r4).intValue();
        goto L17
    L25:
        if ((r4 instanceof Long) == false) goto L28;
        r3.r(((Long) r4).longValue());
        return;
    L28:
        if ((r4 instanceof Float) == false) goto L31;
        r3.n(((Float) r4).floatValue());
        return;
    L31:
        if ((r4 instanceof Double) == false) goto L34;
        r3.m(((Double) r4).doubleValue());
        return;
    L34:
        if ((r4 instanceof byte[]) == false) goto L38;
        r3.j((byte[]) r4);
        return;
    L38:
        throw new IllegalArgumentException("Values of this type are not supported: " + r4.getClass().getSimpleName());
    }

    private void addVector(c r5, String r6, List<Object> r7) {
        int r0 = r5.y();
        Iterator<Object> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L45;
        Object r1 = r8.next();
        if (r1 == null) goto L44;
        if ((r1 instanceof Map) == true) goto L9;
        if ((r1 instanceof List) == true) goto L12;
        if ((r1 instanceof String) == true) goto L15;
        if ((r1 instanceof Boolean) == true) goto L18;
        if ((r1 instanceof Byte) == true) goto L21;
        if ((r1 instanceof Short) == true) goto L25;
        if ((r1 instanceof Integer) == true) goto L28;
        if ((r1 instanceof Long) == true) goto L31;
        if ((r1 instanceof Float) == true) goto L34;
        if ((r1 instanceof Double) == true) goto L37;
        if ((r1 instanceof byte[]) == false) goto L42;
        r5.j((byte[]) r1);
        goto L4
    L42:
        throw new IllegalArgumentException("List values of this type are not supported: " + r1.getClass().getSimpleName());
    L37:
        r5.m(((Double) r1).doubleValue());
        goto L4
    L34:
        r5.n(((Float) r1).floatValue());
        goto L4
    L31:
        r5.r(((Long) r1).longValue());
        goto L4
    L28:
        int r2 = ((Integer) r1).intValue();
    L22:
        r5.q(r2);
        goto L4
    L25:
        r2 = ((Short) r1).intValue();
        goto L22
    L21:
        r2 = ((Byte) r1).intValue();
        goto L22
    L18:
        r5.l(((Boolean) r1).booleanValue());
        goto L4
    L15:
        r5.v((String) r1);
        goto L4
    L12:
        addVector(r5, null, (List) r1);
        goto L4
    L9:
        addMap(r5, null, (Map) r1);
        goto L4
    L44:
        throw new IllegalArgumentException("List elements must not be null");
    L45:
        r5.g(r6, r0, false, false);
    }

    private List<Object> buildList(FlexBuffers.j r7) {
        int r0 = r7.b();
        ArrayList r1 = new ArrayList(r0);
        Boolean r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L34;
        FlexBuffers.f r4 = r7.d(r3);
        if (r4.r() == false) goto L8;
        Object r5 = buildMap(r4.h());
    L24:
        r1.add(r5);
    L31:
        r3 = r3 + 1;
        goto L3
    L8:
        if (r4.t() == false) goto L11;
        r5 = buildList(r4.k());
        goto L24
    L11:
        if (r4.s() == false) goto L14;
        r5 = r4.i();
        goto L24
    L14:
        if (r4.n() == false) goto L17;
        r5 = Boolean.valueOf(r4.c());
        goto L24
    L17:
        if (r4.p() == false) goto L26;
        if (r2 != null) goto L21;
        r2 = Boolean.valueOf(shouldRestoreAsLong(r4));
    L21:
        if (r2.booleanValue() == false) goto L23;
        r5 = Long.valueOf(r4.g());
        goto L24
    L23:
        r5 = Integer.valueOf(r4.e());
        goto L24
    L26:
        if (r4.o() == false) goto L29;
        r5 = Double.valueOf(r4.d());
        goto L24
    L29:
        if (r4.m() == false) goto L33;
        r1.add(r4.b().d());
        goto L31
    L33:
        throw new IllegalArgumentException("List values of this type are not supported: " + r4.getClass().getSimpleName());
    L34:
        return r1;
    }

    private Map<Object, Object> buildMap(FlexBuffers.d r8) {
        int r0 = r8.b();
        FlexBuffers.c r1 = r8.f();
        FlexBuffers.j r9 = r8.g();
        HashMap r2 = new HashMap((int) ((((double) r0) / 0.75d) + 1.0d));
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L32;
        Object r4 = convertToKey(r1.a(r3).toString());
        FlexBuffers.f r5 = r9.d(r3);
        if (r5.r() == false) goto L9;
        Object r6 = buildMap(r5.h());
    L7:
        r2.put(r4, r6);
    L29:
        r3 = r3 + 1;
        goto L3
    L9:
        if (r5.t() == false) goto L12;
        r6 = buildList(r5.k());
        goto L7
    L12:
        if (r5.s() == false) goto L15;
        r6 = r5.i();
        goto L7
    L15:
        if (r5.n() == false) goto L18;
        r6 = Boolean.valueOf(r5.c());
        goto L7
    L18:
        if (r5.p() == false) goto L24;
        if (shouldRestoreAsLong(r5) == false) goto L22;
        r6 = Long.valueOf(r5.g());
        goto L7
    L22:
        r6 = Integer.valueOf(r5.e());
        goto L7
    L24:
        if (r5.o() == false) goto L27;
        r6 = Double.valueOf(r5.d());
        goto L7
    L27:
        if (r5.m() == false) goto L31;
        r2.put(r4, r5.b().d());
        goto L29
    L31:
        throw new IllegalArgumentException("Map values of this type are not supported: " + r5.getClass().getSimpleName());
    L32:
        return r2;
    }

    protected void checkMapKeyType(Object r2) {
        if ((r2 instanceof String) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Map keys must be String");
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ byte[] convertToDatabaseValue(Object r1) {
        return convertToDatabaseValue2(r1);
    }

    @Override // io.objectbox.converter.PropertyConverter
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public byte[] convertToDatabaseValue2(Object r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        AtomicReference<c> r1 = cachedBuilder;
        c r0 = r1.getAndSet(null);
        if (r0 != null) goto L8;
        r0 = new c(new a(512), 3);
    L8:
        addValue(r0, r5);
        ByteBuffer r6 = r0.h();
        byte[] r2 = new byte[r6.limit()];
        r6.get(r2);
        if (r6.limit() > 262144) goto L11;
        r0.c();
        r1.getAndSet(r0);
    L11:
        return r2;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Object convertToEntityProperty(byte[] r1) {
        return convertToEntityProperty2(r1);
    }

    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public Object convertToEntityProperty2(byte[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        FlexBuffers.f r5 = FlexBuffers.g(new a(r4, r4.length));
        if (r5.r() == false) goto L10;
        return buildMap(r5.h());
    L10:
        if (r5.t() == false) goto L14;
        return buildList(r5.k());
    L14:
        if (r5.s() == false) goto L18;
        return r5.i();
    L18:
        if (r5.n() == false) goto L22;
        return Boolean.valueOf(r5.c());
    L22:
        if (r5.p() == false) goto L30;
        if (shouldRestoreAsLong(r5) == false) goto L28;
        return Long.valueOf(r5.g());
    L28:
        return Integer.valueOf(r5.e());
    L30:
        if (r5.o() == false) goto L34;
        return Double.valueOf(r5.d());
    L34:
        if (r5.m() == false) goto L38;
        return r5.b().d();
    L38:
        throw new IllegalArgumentException("FlexBuffers type is not supported: " + r5.l());
    }

    Object convertToKey(String r1) {
        return r1;
    }

    protected boolean shouldRestoreAsLong(FlexBuffers.f r3) {
        Field r0 = r3.getClass().getDeclaredField("parentWidth");     // Catch: Exception -> L8
        r0.setAccessible(true);     // Catch: Exception -> L8
        if (((Integer) r0.get(r3)).intValue() == 8) goto L13;
        return false;
    L13:
        return true;
    L8:
        e = move-exception;
        throw new RuntimeException("FlexMapConverter could not determine FlexBuffers integer bit width.", e);
    }
}
