package com.bytedance.adsdk.lottie;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pvs<E> implements Collection<E>, Set<E> {
    private static final Object[] Jd = null;
    private static Object[] NB;
    private static int sUS;
    private static int so;
    private static final int[] vG = null;
    private static Object[] yiw;
    private int[] Mxy;
    private IP<E, E> Wyp;
    int icD;
    Object[] pvs;

    static {
        vG = new int[0];
        Jd = new Object[0];
    }

    public pvs() {
        this(0);
    }

    public pvs(int r1) {
        if (r1 != 0) goto L5;
        this.Mxy = vG;
        this.pvs = Jd;
    L6:
        this.icD = 0;
        return;
    L5:
        Jd(r1);
        goto L6
    }

    private void Jd(int r6) {
        if (r6 != 8) goto L17;
        Class<pvs> r3 = pvs.class;
        monitor-enter(r3);
        Object[] r4 = yiw;     // Catch: Throwable -> L13
        if (r4 == null) goto L11;
        this.pvs = r4;     // Catch: Throwable -> L13
        yiw = (Object[]) r4[0];     // Catch: Throwable -> L13
        this.Mxy = (int[]) r4[1];     // Catch: Throwable -> L13
        r4[1] = null;     // Catch: Throwable -> L13
        r4[0] = null;     // Catch: Throwable -> L13
        so--;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L11:
        monitor-exit(r3);
    L28:
        this.Mxy = new int[r6];
        this.pvs = new Object[r6];
        return;
    L13:
        th = move-exception;
        throw th;
    L17:
        if (r6 != 4) goto L28;
        r3 = pvs.class;
        monitor-enter(r3);
        Object[] r5 = NB;     // Catch: Throwable -> L25
        if (r5 == null) goto L11;
        this.pvs = r5;     // Catch: Throwable -> L25
        NB = (Object[]) r5[0];     // Catch: Throwable -> L25
        this.Mxy = (int[]) r5[1];     // Catch: Throwable -> L25
        r5[1] = null;     // Catch: Throwable -> L25
        r5[0] = null;     // Catch: Throwable -> L25
        sUS--;     // Catch: Throwable -> L25
        monitor-exit(r3);     // Catch: Throwable -> L25
        return;
    L25:
        th = move-exception;
        throw th;
    }

    private IP<E, E> icD() {
        if (this.Wyp != null) goto L6;
        this.Wyp = new AnonymousClass1(this);
    L6:
        return this.Wyp;
    }

    private int pvs() {
        int r0 = this.icD;
        if (r0 != 0) goto L6;
        return -1;
    L6:
        int r1 = icD.pvs(this.Mxy, r0, 0);
        if (r1 >= 0) goto L10;
        return r1;
    L10:
        if (this.pvs[r1] != null) goto L12;
        return r1;
    L12:
        int r2 = r1 + 1;
    L13:
        if (r2 >= r0) goto L20;
        if (this.Mxy[r2] != 0) goto L20;
        if (this.pvs[r2] == null) goto L18;
        r2 = r2 + 1;
        goto L13
    L18:
        return r2;
    L20:
        int r3 = r1 - 1;
    L21:
        if (r3 < 0) goto L29;
        if (this.Mxy[r3] != 0) goto L29;
        if (this.pvs[r3] == null) goto L26;
        r3 = r3 - 1;
        goto L21
    L26:
        return r3;
    L29:
        return ~r2;
    }

    private int pvs(Object r5, int r6) {
        int r0 = this.icD;
        if (r0 != 0) goto L6;
        return -1;
    L6:
        int r1 = icD.pvs(this.Mxy, r0, r6);
        if (r1 >= 0) goto L10;
        return r1;
    L10:
        if (r5.equals(this.pvs[r1]) == false) goto L12;
        return r1;
    L12:
        int r2 = r1 + 1;
    L13:
        if (r2 >= r0) goto L20;
        if (this.Mxy[r2] != r6) goto L20;
        if (r5.equals(this.pvs[r2]) == true) goto L18;
        r2 = r2 + 1;
        goto L13
    L18:
        return r2;
    L20:
        int r3 = r1 - 1;
    L21:
        if (r3 < 0) goto L29;
        if (this.Mxy[r3] != r6) goto L29;
        if (r5.equals(this.pvs[r3]) == true) goto L26;
        r3 = r3 - 1;
        goto L21
    L26:
        return r3;
    L29:
        return ~r2;
    }

    private static void pvs(int[] r7, Object[] r8, int r9) {
        if (r7.length != 8) goto L18;
        monitor-enter(pvs.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (so >= 10) goto L12;
        r8[0] = yiw;     // Catch: Throwable -> L14
        r8[1] = r7;     // Catch: Throwable -> L14
        int r10 = r9 - 1;     // Catch: Throwable -> L14
    L9:
        if (r10 < 2) goto L11;
        r8[r10] = null;     // Catch: Throwable -> L14
        r10 = r10 - 1;     // Catch: Throwable -> L14
        goto L9
    L11:
        yiw = r8;     // Catch: Throwable -> L14
        so++;     // Catch: Throwable -> L14
    L12:
        monitor-exit(pvs.class);     // Catch: Throwable -> L14
        return;
    L18:
        if (r7.length == 4) goto L20;
        return;
    L20:
        monitor-enter(pvs.class);
    L29:
        th = move-exception;
        throw th;
    L22:
        if (sUS >= 10) goto L27;
        r8[0] = NB;     // Catch: Throwable -> L29
        r8[1] = r7;     // Catch: Throwable -> L29
        int r11 = r9 - 1;     // Catch: Throwable -> L29
    L24:
        if (r11 < 2) goto L26;
        r8[r11] = null;     // Catch: Throwable -> L29
        r11 = r11 - 1;     // Catch: Throwable -> L29
        goto L24
    L26:
        NB = r8;     // Catch: Throwable -> L29
        sUS++;     // Catch: Throwable -> L29
    L27:
        monitor-exit(pvs.class);     // Catch: Throwable -> L29
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E r9) {
        if (r9 != null) goto L5;
        int r1 = pvs();
        int r2 = 0;
    L6:
        if (r1 < 0) goto L8;
        return false;
    L8:
        int r3 = ~r1;
        int r4 = this.icD;
        int[] r5 = this.Mxy;
        if (r4 < r5.length) goto L19;
        int r6 = 4;
        if (r4 < 8) goto L13;
        r6 = (r4 >> 1) + r4;
    L15:
        Object[] r7 = this.pvs;
        Jd(r6);
        int[] r8 = this.Mxy;
        if (r8.length <= 0) goto L18;
        System.arraycopy(r5, 0, r8, 0, r5.length);
        System.arraycopy(r7, 0, this.pvs, 0, r7.length);
    L18:
        pvs(r5, r7, this.icD);
        goto L19
    L13:
        if (r4 < 4) goto L15;
        r6 = 8;
    L19:
        int r0 = this.icD;
        if (r3 >= r0) goto L22;
        int[] r10 = this.Mxy;
        int r11 = r3 + 1;
        System.arraycopy(r10, r3, r10, r11, r0 - r3);
        Object[] r12 = this.pvs;
        System.arraycopy(r12, r3, r12, r11, this.icD - r3);
    L22:
        this.Mxy[r3] = r2;
        this.pvs[r3] = r9;
        this.icD++;
        return true;
    L5:
        int r13 = r9.hashCode();
        r2 = r13;
        r1 = pvs(r9, r13);
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> r3) {
        pvs(this.icD + r3.size());
        Iterator<? extends E> r4 = r3.iterator();
        boolean r0 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 | add(r4.next());
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int r0 = this.icD;
        if (r0 == 0) goto L6;
        pvs(this.Mxy, this.pvs, r0);
        this.Mxy = vG;
        this.pvs = Jd;
        this.icD = 0;
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object r1) {
        if (pvs(r1) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (contains(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L18;
        Set r6 = (Set) r5;
        if (size() == r6.size()) goto L10;
        return false;
    L10:
        int r1 = 0;
    L20:
        if (r1 >= this.icD) goto L17;
        if (r6.contains(icD(r1)) == false) goto L15;
        r1 = r1 + 1;
        goto L20
    L15:
        return false;
    L17:
        return true;
    L18:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] r0 = this.Mxy;
        int r1 = this.icD;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r3 = r3 + r0[r2];
        r2 = r2 + 1;
        goto L3
    L5:
        return r3;
    }

    public E icD(int r2) {
        return (E) this.pvs[r2];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.icD > 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return icD().Jd().iterator();
    }

    public int pvs(Object r2) {
        if (r2 != null) goto L6;
        return pvs();
    L6:
        return pvs(r2, r2.hashCode());
    }

    public void pvs(int r5) {
        int[] r0 = this.Mxy;
        if (r0.length >= r5) goto L9;
        Object[] r1 = this.pvs;
        Jd(r5);
        int r6 = this.icD;
        if (r6 <= 0) goto L7;
        System.arraycopy(r0, 0, this.Mxy, 0, r6);
        System.arraycopy(r1, 0, this.pvs, 0, this.icD);
    L7:
        pvs(r0, r1, this.icD);
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object r1) {
        int r2 = pvs(r1);
        if (r2 < 0) goto L6;
        vG(r2);
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
        boolean r0 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 | remove(r4.next());
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> r5) {
        int r0 = this.icD - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L8;
        if (r5.contains(this.pvs[r0]) == true) goto L7;
        vG(r0);
        r2 = true;
    L7:
        r0 = r0 - 1;
        goto L3
    L8:
        return r2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.icD;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int r0 = this.icD;
        Object[] r1 = new Object[r0];
        System.arraycopy(this.pvs, 0, r1, 0, r0);
        return r1;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] r4) {
        if (r4.length >= this.icD) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), this.icD));
    L5:
        T[] r5 = r4;
        System.arraycopy(this.pvs, 0, r5, 0, this.icD);
        int r0 = r4.length;
        int r1 = this.icD;
        if (r0 <= r1) goto L8;
        r4[r1] = null;
    L8:
        return r4;
    }

    public String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r0 = new StringBuilder(this.icD * 14);
        r0.append('{');
        int r1 = 0;
    L8:
        if (r1 >= this.icD) goto L16;
        if (r1 <= 0) goto L11;
        r0.append(", ");
    L11:
        E r2 = icD(r1);
        if (r2 == this) goto L14;
        r0.append(r2);
    L15:
        r1 = r1 + 1;
        goto L8
    L14:
        r0.append("(this Set)");
        goto L15
    L16:
        r0.append('}');
        return r0.toString();
    }

    public E vG(int r9) {
        Object[] r0 = this.pvs;
        E r1 = (E) r0[r9];
        int r2 = this.icD;
        if (r2 > 1) goto L5;
        pvs(this.Mxy, r0, r2);
        this.Mxy = vG;
        this.pvs = Jd;
        this.icD = 0;
    L21:
        return r1;
    L5:
        int[] r5 = this.Mxy;
        int r7 = 8;
        if (r5.length > 8) goto L8;
    L17:
        int r3 = r2 - 1;
        this.icD = r3;
        if (r9 >= r3) goto L20;
        int r4 = r9 + 1;
        System.arraycopy(r5, r4, r5, r9, r3 - r9);
        Object[] r6 = this.pvs;
        System.arraycopy(r6, r4, r6, r9, this.icD - r9);
    L20:
        this.pvs[this.icD] = null;
        goto L21
    L8:
        if (r2 >= (r5.length / 3)) goto L17;
        if (r2 <= 8) goto L11;
        r7 = r2 + (r2 >> 1);
    L11:
        Jd(r7);
        this.icD--;
        if (r9 <= 0) goto L14;
        System.arraycopy(r5, 0, this.Mxy, 0, r9);
        System.arraycopy(r0, 0, this.pvs, 0, r9);
    L14:
        int r8 = this.icD;
        if (r9 >= r8) goto L21;
        int r10 = r9 + 1;
        System.arraycopy(r5, r10, this.Mxy, r9, r8 - r9);
        System.arraycopy(r0, r10, this.pvs, r9, this.icD - r9);
        goto L21
    }
}
