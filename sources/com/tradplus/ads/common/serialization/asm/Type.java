package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class Type {
    public static final Type BOOLEAN_TYPE = null;
    public static final Type BYTE_TYPE = null;
    public static final Type CHAR_TYPE = null;
    public static final Type DOUBLE_TYPE = null;
    public static final Type FLOAT_TYPE = null;
    public static final Type INT_TYPE = null;
    public static final Type LONG_TYPE = null;
    public static final Type SHORT_TYPE = null;
    public static final Type VOID_TYPE = null;
    private final char[] buf;
    private final int len;
    private final int off;
    protected final int sort;

    static {
        VOID_TYPE = new Type(0, null, 1443168256, 1);
        BOOLEAN_TYPE = new Type(1, null, 1509950721, 1);
        CHAR_TYPE = new Type(2, null, 1124075009, 1);
        BYTE_TYPE = new Type(3, null, 1107297537, 1);
        SHORT_TYPE = new Type(4, null, 1392510721, 1);
        INT_TYPE = new Type(5, null, 1224736769, 1);
        FLOAT_TYPE = new Type(6, null, 1174536705, 1);
        LONG_TYPE = new Type(7, null, 1241579778, 1);
        DOUBLE_TYPE = new Type(8, null, 1141048066, 1);
    }

    private Type(int r1, char[] r2, int r3, int r4) {
        this.sort = r1;
        this.buf = r2;
        this.off = r3;
        this.len = r4;
    }

    static Type[] getArgumentTypes(String r8) {
        char[] r9 = r8.toCharArray();
        int r1 = 1;
        int r2 = 1;
        int r3 = 0;
    L3:
        int r4 = r2 + 1;
        char r5 = r9[r2];
        if (r5 == ')') goto L5;
        if (r5 == 'L') goto L16;
        if (r5 != '[') goto L21;
        r2 = r4;
        goto L3
    L21:
        r2 = r4;
    L22:
        r3 = r3 + 1;
    L16:
        r2 = r4 + 1;
        if (r9[r4] == ';') goto L22;
        r4 = r2;
        goto L16
    L5:
        Type[] r6 = new Type[r3];
        int r7 = 0;
    L7:
        if (r9[r1] == ')') goto L13;
        Type r10 = getType(r9, r1);
        r6[r7] = r10;
        int r11 = r10.len;
        if (r10.sort != 10) goto L11;
        int r12 = 2;
    L12:
        r1 = r1 + (r11 + r12);
        r7 = r7 + 1;
        goto L7
    L11:
        r12 = 0;
        goto L12
    L13:
        return r6;
    }

    public static int getArgumentsAndReturnSizes(String r7) {
        int r0 = 1;
        int r1 = 1;
        int r2 = 1;
    L3:
        int r3 = r1 + 1;
        char r4 = r7.charAt(r1);
        if (r4 == ')') goto L5;
        if (r4 == 'L') goto L15;
        if (r4 == 'D') goto L23;
        if (r4 == 'J') goto L23;
        r1 = r3;
    L22:
        r2 = r2 + 1;
    L23:
        r2 = r2 + 2;
        r1 = r3;
    L15:
        r1 = r3 + 1;
        if (r7.charAt(r3) == ';') goto L22;
        r3 = r1;
        goto L15
    L5:
        char r8 = r7.charAt(r3);
        int r5 = r2 << 2;
        if (r8 != 'V') goto L8;
        r0 = 0;
    L12:
        return r5 | r0;
    L8:
        if (r8 == 'D') goto L10;
        if (r8 != 'J') goto L12;
    L10:
        r0 = 2;
        goto L12
    }

    private int getDimensions() {
        int r0 = 1;
    L4:
        if (this.buf[this.off + r0] != '[') goto L6;
        r0 = r0 + 1;
        goto L4
    L6:
        return r0;
    }

    public static Type getType(String r1) {
        return getType(r1.toCharArray(), 0);
    }

    private static Type getType(char[] r5, int r6) {
        char r0 = r5[r6];
        if (r0 == 'F') goto L51;
        if (r0 == 'S') goto L49;
        if (r0 == 'V') goto L47;
        if (r0 == 'I') goto L45;
        if (r0 == 'J') goto L43;
        if (r0 == 'Z') goto L41;
        if (r0 == '[') goto L29;
        switch(r0) {
            case 66: goto L28;
            case 67: goto L26;
            case 68: goto L24;
            default: goto L17;
        };
    L17:
        int r1 = 1;
    L19:
        if (r5[r6 + r1] == ';') goto L22;
        r1 = r1 + 1;
        goto L19
    L22:
        return new Type(10, r5, r6 + 1, r1 - 1);
    L24:
        return DOUBLE_TYPE;
    L26:
        return CHAR_TYPE;
    L28:
        return BYTE_TYPE;
    L29:
        int r2 = 1;
    L30:
        char r4 = r5[r6 + r2];
        if (r4 != '[') goto L34;
        r2 = r2 + 1;
        goto L30
    L34:
        if (r4 != 'L') goto L39;
    L35:
        r2 = r2 + 1;
        if (r5[r6 + r2] != ';') goto L35;
    L39:
        return new Type(9, r5, r6, r2 + 1);
    L41:
        return BOOLEAN_TYPE;
    L43:
        return LONG_TYPE;
    L45:
        return INT_TYPE;
    L47:
        return VOID_TYPE;
    L49:
        return SHORT_TYPE;
    L51:
        return FLOAT_TYPE;
    }

    protected String getClassName() {
        switch(this.sort) {
            case 0: goto L27;
            case 1: goto L25;
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L11;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r1 = new StringBuilder(getType(this.buf, this.off + getDimensions()).getClassName());
        int r0 = getDimensions();
    L7:
        if (r0 <= 0) goto L10;
        r1.append("[]");
        r0 = r0 - 1;
        goto L7
    L10:
        return r1.toString();
    L11:
        return "double";
    L13:
        return "long";
    L15:
        return "float";
    L17:
        return "int";
    L19:
        return "short";
    L21:
        return "byte";
    L23:
        return "char";
    L25:
        return "boolean";
    L27:
        return "void";
    L5:
        return new String(this.buf, this.off, this.len).replace('/', '.');
    }

    String getDescriptor() {
        return new String(this.buf, this.off, this.len);
    }

    public String getInternalName() {
        return new String(this.buf, this.off, this.len);
    }
}
