package androidx.work;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends h {
    public ArrayCreatingInputMerger() {
    }

    private Object c(Object r4, Object r5) {
        int r0 = Array.getLength(r4);
        Object r1 = Array.newInstance(r5.getClass(), r0 + 1);
        System.arraycopy(r4, 0, r1, 0, r0);
        Array.set(r1, r0, r5);
        return r1;
    }

    private Object d(Object r5, Object r6) {
        int r0 = Array.getLength(r5);
        int r1 = Array.getLength(r6);
        Object r2 = Array.newInstance(r5.getClass().getComponentType(), r0 + r1);
        System.arraycopy(r5, 0, r2, 0, r0);
        System.arraycopy(r6, 0, r2, r0, r1);
        return r2;
    }

    private Object e(Object r3, Object r4) {
        Object r0 = Array.newInstance(r3.getClass(), 2);
        Array.set(r0, 0, r3);
        Array.set(r0, 1, r4);
        return r0;
    }

    private Object f(Object r3) {
        Object r0 = Array.newInstance(r3.getClass(), 1);
        Array.set(r0, 0, r3);
        return r0;
    }

    @Override // androidx.work.h
    @NonNull
    public d b(@NonNull List<d> r10) {
        d.a r0 = new d.a();
        HashMap r1 = new HashMap();
        Iterator<d> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L33;
        Iterator<Map.Entry<String, Object>> r2 = r11.next().h().entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        Map.Entry<String, Object> r3 = r2.next();
        String r4 = r3.getKey();
        Object r5 = r3.getValue();
        Class<?> r6 = r5.getClass();
        Object r7 = r1.get(r4);
        if (r7 == null) goto L11;
        Class<?> r8 = r7.getClass();
        if (r8.equals(r6) == false) goto L21;
        if (r8.isArray() == false) goto L19;
        r5 = d(r7, r5);
    L30:
        r1.put(r4, r5);
        goto L7
    L19:
        r5 = e(r7, r5);
        goto L30
    L21:
        if (r8.isArray() == false) goto L26;
        if (r8.getComponentType().equals(r6) == false) goto L26;
        r5 = c(r7, r5);
    L26:
        if (r6.isArray() == false) goto L32;
        if (r6.getComponentType().equals(r8) == false) goto L32;
        r5 = c(r5, r7);
    L32:
        throw new IllegalArgumentException();
    L11:
        if (r6.isArray() == true) goto L30;
        r5 = f(r5);
        goto L30
    L33:
        r0.d(r1);
        return r0.a();
    }
}
