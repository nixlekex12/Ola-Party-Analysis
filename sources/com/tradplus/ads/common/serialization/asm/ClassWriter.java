package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class ClassWriter {
    private int access;
    FieldWriter firstField;
    MethodWriter firstMethod;
    int index;
    private int interfaceCount;
    private int[] interfaces;
    Item[] items;
    final Item key;
    final Item key2;
    final Item key3;
    FieldWriter lastField;
    MethodWriter lastMethod;
    private int name;
    final ByteVector pool;
    private int superName;
    String thisName;
    int threshold;
    Item[] typeTable;
    int version;

    public ClassWriter() {
        this(0);
    }

    private ClassWriter(int r5) {
        this.index = 1;
        this.pool = new ByteVector();
        this.items = new Item[256];
        this.threshold = (int) (((double) 256) * 0.75d);
        this.key = new Item();
        this.key2 = new Item();
        this.key3 = new Item();
    }

    private Item get(Item r4) {
        Item[] r0 = this.items;
        Item r1 = r0[r4.hashCode % r0.length];
    L3:
        if (r1 == null) goto L9;
        if (r1.type != r4.type) goto L8;
        if (r4.isEqualTo(r1) == true) goto L9;
    L8:
        r1 = r1.next;
    L9:
        return r1;
    }

    private Item newString(String r4) {
        this.key2.set(8, r4, null, null);
        Item r0 = get(this.key2);
        if (r0 != null) goto L6;
        this.pool.put12(8, newUTF8(r4));
        int r5 = this.index;
        this.index = r5 + 1;
        Item r1 = new Item(r5, this.key2);
        put(r1);
        return r1;
    L6:
        return r0;
    }

    private void put(Item r8) {
        if (this.index <= this.threshold) goto L11;
        int r0 = this.items.length;
        int r1 = (r0 * 2) + 1;
        Item[] r2 = new Item[r1];
        int r3 = r0 - 1;
    L5:
        if (r3 < 0) goto L10;
        Item r4 = this.items[r3];
    L7:
        if (r4 == null) goto L9;
        int r5 = r4.hashCode % r1;
        Item r6 = r4.next;
        r4.next = r2[r5];
        r2[r5] = r4;
        r4 = r6;
        goto L7
    L9:
        r3 = r3 - 1;
        goto L5
    L10:
        this.items = r2;
        this.threshold = (int) (((double) r1) * 0.75d);
    L11:
        int r7 = r8.hashCode;
        Item[] r9 = this.items;
        int r10 = r7 % r9.length;
        r8.next = r9[r10];
        r9[r10] = r8;
    }

    public Item newClassItem(String r4) {
        this.key2.set(7, r4, null, null);
        Item r0 = get(this.key2);
        if (r0 != null) goto L6;
        this.pool.put12(7, newUTF8(r4));
        int r5 = this.index;
        this.index = r5 + 1;
        Item r1 = new Item(r5, this.key2);
        put(r1);
        return r1;
    L6:
        return r0;
    }

    Item newConstItem(Object r4) {
        if ((r4 instanceof Integer) == false) goto L9;
        int r5 = ((Integer) r4).intValue();
        this.key.set(r5);
        Item r0 = get(this.key);
        if (r0 != null) goto L22;
        this.pool.putByte(3).putInt(r5);
        int r6 = this.index;
        this.index = r6 + 1;
        Item r1 = new Item(r6, this.key);
        put(r1);
        return r1;
    L22:
        return r0;
    L9:
        if ((r4 instanceof String) == false) goto L13;
        return newString((String) r4);
    L13:
        if ((r4 instanceof Type) == false) goto L21;
        Type r7 = (Type) r4;
        if (r7.sort != 10) goto L17;
        String r8 = r7.getInternalName();
    L19:
        return newClassItem(r8);
    L17:
        r8 = r7.getDescriptor();
        goto L19
    L21:
        throw new IllegalArgumentException("value " + r4);
    }

    Item newFieldItem(String r3, String r4, String r5) {
        this.key3.set(9, r3, r4, r5);
        Item r0 = get(this.key3);
        if (r0 != null) goto L6;
        int r6 = newClassItem(r3).index;
        int r7 = newNameTypeItem(r4, r5).index;
        this.pool.put12(9, r6).putShort(r7);
        int r8 = this.index;
        this.index = r8 + 1;
        Item r1 = new Item(r8, this.key3);
        put(r1);
        return r1;
    L6:
        return r0;
    }

    Item newMethodItem(String r2, String r3, String r4, boolean r5) {
        if (r5 == false) goto L4;
        int r6 = 11;
    L5:
        this.key3.set(r6, r2, r3, r4);
        Item r0 = get(this.key3);
        if (r0 != null) goto L9;
        int r7 = newClassItem(r2).index;
        int r8 = newNameTypeItem(r3, r4).index;
        this.pool.put12(r6, r7).putShort(r8);
        int r9 = this.index;
        this.index = r9 + 1;
        Item r1 = new Item(r9, this.key3);
        put(r1);
        return r1;
    L9:
        return r0;
    L4:
        r6 = 10;
        goto L5
    }

    public Item newNameTypeItem(String r4, String r5) {
        this.key2.set(12, r4, r5, null);
        Item r0 = get(this.key2);
        if (r0 != null) goto L6;
        int r6 = newUTF8(r4);
        int r7 = newUTF8(r5);
        this.pool.put12(12, r6).putShort(r7);
        int r8 = this.index;
        this.index = r8 + 1;
        Item r1 = new Item(r8, this.key2);
        put(r1);
        return r1;
    L6:
        return r0;
    }

    public int newUTF8(String r4) {
        this.key.set(1, r4, null, null);
        Item r0 = get(this.key);
        if (r0 != null) goto L6;
        this.pool.putByte(1).putUTF8(r4);
        int r5 = this.index;
        this.index = r5 + 1;
        r0 = new Item(r5, this.key);
        put(r0);
    L6:
        return r0.index;
    }

    public byte[] toByteArray() {
        int r0 = (this.interfaceCount * 2) + 24;
        FieldWriter r1 = this.firstField;
        int r3 = 0;
    L3:
        if (r1 == null) goto L5;
        r3 = r3 + 1;
        r0 = r0 + r1.getSize();
        r1 = r1.next;
        goto L3
    L5:
        MethodWriter r2 = this.firstMethod;
        int r4 = 0;
    L6:
        if (r2 == null) goto L8;
        r4 = r4 + 1;
        r0 = r0 + r2.getSize();
        r2 = r2.next;
        goto L6
    L8:
        ByteVector r5 = new ByteVector(r0 + this.pool.length);
        r5.putInt(-889275714).putInt(this.version);
        ByteVector r6 = r5.putShort(this.index);
        ByteVector r7 = this.pool;
        r6.putByteArray(r7.data, 0, r7.length);
        r5.putShort(this.access & (-393217)).putShort(this.name).putShort(this.superName);
        r5.putShort(this.interfaceCount);
        int r8 = 0;
    L10:
        if (r8 >= this.interfaceCount) goto L12;
        r5.putShort(this.interfaces[r8]);
        r8 = r8 + 1;
        goto L10
    L12:
        r5.putShort(r3);
        FieldWriter r9 = this.firstField;
    L13:
        if (r9 == null) goto L15;
        r9.put(r5);
        r9 = r9.next;
        goto L13
    L15:
        r5.putShort(r4);
        MethodWriter r10 = this.firstMethod;
    L16:
        if (r10 == null) goto L18;
        r10.put(r5);
        r10 = r10.next;
        goto L16
    L18:
        r5.putShort(0);
        return r5.data;
    }

    public void visit(int r1, int r2, String r3, String r4, String[] r5) {
        this.version = r1;
        this.access = r2;
        this.name = newClassItem(r3).index;
        this.thisName = r3;
        int r6 = 0;
        if (r4 != null) goto L5;
        int r7 = 0;
    L6:
        this.superName = r7;
        if (r5 != null) goto L9;
        return;
    L9:
        if (r5.length <= 0) goto L16;
        int r8 = r5.length;
        this.interfaceCount = r8;
        this.interfaces = new int[r8];
    L12:
        if (r6 >= this.interfaceCount) goto L17;
        this.interfaces[r6] = newClassItem(r5[r6]).index;
        r6 = r6 + 1;
        goto L12
    L17:
        return;
    L16:
        return;
    L5:
        r7 = newClassItem(r4).index;
        goto L6
    }
}
