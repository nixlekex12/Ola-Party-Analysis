package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum Value$KindCase extends Enum<Value$KindCase> {
    private static final /* synthetic */ Value$KindCase[] $VALUES = null;
    public static final Value$KindCase BOOL_VALUE = null;
    public static final Value$KindCase KIND_NOT_SET = null;
    public static final Value$KindCase LIST_VALUE = null;
    public static final Value$KindCase NULL_VALUE = null;
    public static final Value$KindCase NUMBER_VALUE = null;
    public static final Value$KindCase STRING_VALUE = null;
    public static final Value$KindCase STRUCT_VALUE = null;
    private final int value;

    private static /* synthetic */ Value$KindCase[] $values() {
        return new Value$KindCase[]{NULL_VALUE, NUMBER_VALUE, STRING_VALUE, BOOL_VALUE, STRUCT_VALUE, LIST_VALUE, KIND_NOT_SET};
    }

    static {
        NULL_VALUE = new Value$KindCase("NULL_VALUE", 0, 1);
        NUMBER_VALUE = new Value$KindCase("NUMBER_VALUE", 1, 2);
        STRING_VALUE = new Value$KindCase("STRING_VALUE", 2, 3);
        BOOL_VALUE = new Value$KindCase("BOOL_VALUE", 3, 4);
        STRUCT_VALUE = new Value$KindCase("STRUCT_VALUE", 4, 5);
        LIST_VALUE = new Value$KindCase("LIST_VALUE", 5, 6);
        KIND_NOT_SET = new Value$KindCase("KIND_NOT_SET", 6, 0);
        $VALUES = $values();
    }

    private Value$KindCase(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Value$KindCase forNumber(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return LIST_VALUE;
    L8:
        return STRUCT_VALUE;
    L10:
        return BOOL_VALUE;
    L12:
        return STRING_VALUE;
    L14:
        return NUMBER_VALUE;
    L16:
        return NULL_VALUE;
    L18:
        return KIND_NOT_SET;
    }

    @Deprecated
    public static Value$KindCase valueOf(int r0) {
        return forNumber(r0);
    }

    public static Value$KindCase valueOf(String r1) {
        return (Value$KindCase) Enum.valueOf(Value$KindCase.class, r1);
    }

    public static Value$KindCase[] values() {
        return (Value$KindCase[]) $VALUES.clone();
    }

    public int getNumber() {
        return this.value;
    }
}
