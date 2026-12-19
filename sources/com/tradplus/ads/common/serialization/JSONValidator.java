package com.tradplus.ads.common.serialization;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JSONValidator implements Cloneable, Closeable {
    protected char ch;
    protected int count;
    protected boolean eof;
    protected int pos;
    protected boolean supportMultiValue;
    protected Type type;

    static class ReaderValidator extends JSONValidator {
        private static final ThreadLocal<char[]> bufLocal = null;
        private char[] buf;
        private int end;
        final Reader r;
        private int readCount;

        static {
            bufLocal = new ThreadLocal();
        }

        ReaderValidator(Reader r2) {
            this.end = -1;
            this.readCount = 0;
            this.r = r2;
            ThreadLocal<char[]> r3 = bufLocal;
            char[] r0 = r3.get();
            this.buf = r0;
            if (r0 == null) goto L5;
            r3.set(null);
        L6:
            next();
            skipWhiteSpace();
            return;
        L5:
            this.buf = new char[Segment.SIZE];
            goto L6
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            bufLocal.set(this.buf);
            this.r.close();
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        void next() {
            int r1 = this.pos;
            if (r1 >= this.end) goto L6;
            char[] r0 = this.buf;
            int r2 = r1 + 1;
            this.pos = r2;
            this.ch = r0[r2];
            return;
        L6:
            if (this.eof == true) goto L20;
            Reader r3 = this.r;     // Catch: IOException -> L15
            char[] r4 = this.buf;     // Catch: IOException -> L15
            int r5 = r3.read(r4, 0, r4.length);     // Catch: IOException -> L15
            this.readCount++;     // Catch: IOException -> L15
            if (r5 <= 0) goto L10;
            this.ch = this.buf[0];
            this.pos = 0;
            this.end = r5 - 1;
            return;
        L10:
            this.pos = 0;
            this.end = 0;
            this.buf = null;
            this.ch = 0;
            this.eof = true;
            if (r5 != (-1)) goto L14;
            return;
        L14:
            throw new JSONException("read error");
        L16:
            throw new JSONException("read error");
        }
    }

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type Array = null;
        public static final Type Object = null;
        public static final Type Value = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{Object, Array, Value};
        }

        static {
            Object = new Type("Object", 0);
            Array = new Type("Array", 1);
            Value = new Type("Value", 2);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    static class UTF16Validator extends JSONValidator {
        private final String str;

        public UTF16Validator(String r1) {
            this.str = r1;
            next();
            skipWhiteSpace();
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        protected final void fieldName() {
            int r0 = this.pos;
        L3:
            r0 = r0 + 1;
            if (r0 >= this.str.length()) goto L11;
            char r1 = this.str.charAt(r0);
            if (r1 == '\\') goto L11;
            if (r1 != '\"') goto L3;
            int r2 = r0 + 1;
            this.ch = this.str.charAt(r2);
            this.pos = r2;
            return;
        L11:
            next();
            char r3 = this.ch;
            if (r3 == '\\') goto L13;
            if (r3 != '\"') goto L11;
            next();
            return;
        L13:
            next();
            if (this.ch != 'u') goto L11;
            next();
            next();
            next();
            next();
            goto L11
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        void next() {
            int r0 = this.pos + 1;
            this.pos = r0;
            if (r0 < this.str.length()) goto L5;
            this.ch = 0;
            this.eof = true;
            return;
        L5:
            this.ch = this.str.charAt(this.pos);
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        final void skipWhiteSpace() {
            if (this.ch <= '\r') goto L6;
            return;
        L6:
            if (JSONValidator.isWhiteSpace(this.ch) == false) goto L8;
            next();
            goto L6
        }
    }

    static class UTF8InputStreamValidator extends JSONValidator {
        private static final ThreadLocal<byte[]> bufLocal = null;
        private byte[] buf;
        private int end;
        private final InputStream is;
        private int readCount;

        static {
            bufLocal = new ThreadLocal();
        }

        public UTF8InputStreamValidator(InputStream r2) {
            this.end = -1;
            this.readCount = 0;
            this.is = r2;
            ThreadLocal<byte[]> r3 = bufLocal;
            byte[] r0 = r3.get();
            this.buf = r0;
            if (r0 == null) goto L5;
            r3.set(null);
        L6:
            next();
            skipWhiteSpace();
            return;
        L5:
            this.buf = new byte[Segment.SIZE];
            goto L6
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            bufLocal.set(this.buf);
            this.is.close();
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        void next() {
            int r1 = this.pos;
            if (r1 >= this.end) goto L6;
            byte[] r0 = this.buf;
            int r2 = r1 + 1;
            this.pos = r2;
            this.ch = (char) r0[r2];
            return;
        L6:
            if (this.eof == true) goto L20;
            InputStream r3 = this.is;     // Catch: IOException -> L15
            byte[] r4 = this.buf;     // Catch: IOException -> L15
            int r5 = r3.read(r4, 0, r4.length);     // Catch: IOException -> L15
            this.readCount++;     // Catch: IOException -> L15
            if (r5 <= 0) goto L10;
            this.ch = (char) this.buf[0];
            this.pos = 0;
            this.end = r5 - 1;
            return;
        L10:
            this.pos = 0;
            this.end = 0;
            this.buf = null;
            this.ch = 0;
            this.eof = true;
            if (r5 != (-1)) goto L14;
            return;
        L14:
            throw new JSONException("read error");
        L16:
            throw new JSONException("read error");
        }
    }

    static class UTF8Validator extends JSONValidator {
        private final byte[] bytes;

        public UTF8Validator(byte[] r1) {
            this.bytes = r1;
            next();
            skipWhiteSpace();
        }

        @Override // com.tradplus.ads.common.serialization.JSONValidator
        void next() {
            int r0 = this.pos + 1;
            this.pos = r0;
            byte[] r2 = this.bytes;
            if (r0 < r2.length) goto L5;
            this.ch = 0;
            this.eof = true;
            return;
        L5:
            this.ch = (char) r2[r0];
        }
    }

    public JSONValidator() {
        this.pos = -1;
        this.count = 0;
        this.supportMultiValue = true;
    }

    private boolean any() {
        char r0 = this.ch;
        if (r0 != '\"') goto L5;
    L147:
        next();
        if (this.eof == true) goto L149;
        char r1 = this.ch;
        if (r1 == '\\') goto L152;
        if (r1 != '\"') goto L147;
        next();
    L58:
        Type r2 = Type.Value;
    L25:
        this.type = r2;
        return true;
    L152:
        next();
        if (this.ch != 'u') goto L147;
        next();
        next();
        next();
        next();
        goto L147
    L149:
        return false;
    L5:
        if (r0 == '+') goto L111;
        if (r0 == '-') goto L111;
        if (r0 != '[') goto L10;
        next();
        skipWhiteSpace();
        if (this.ch != ']') goto L102;
    L100:
        next();
        r2 = Type.Array;
    L102:
        if (any() == false) goto L103;
        skipWhiteSpace();
        char r3 = this.ch;
        if (r3 != ',') goto L107;
        next();
        skipWhiteSpace();
        goto L102
    L107:
        if (r3 == ']') goto L100;
        return false;
    L103:
        return false;
    L10:
        if (r0 != 'f') goto L12;
        next();
        if (this.ch == 'a') goto L80;
        return false;
    L80:
        next();
        if (this.ch == 'l') goto L83;
        return false;
    L83:
        next();
        if (this.ch == 's') goto L86;
        return false;
    L86:
        next();
        if (this.ch == 'e') goto L89;
        return false;
    L89:
        next();
        if (isWhiteSpace(this.ch) == true) goto L58;
        char r4 = this.ch;
        if (r4 == ',') goto L58;
        if (r4 == ']') goto L58;
        if (r4 == '}') goto L58;
        if (r4 == 0) goto L58;
        return false;
    L12:
        if (r0 != 'n') goto L14;
        next();
        if (this.ch == 'u') goto L62;
        return false;
    L62:
        next();
        if (this.ch == 'l') goto L65;
        return false;
    L65:
        next();
        if (this.ch == 'l') goto L68;
        return false;
    L68:
        next();
        if (isWhiteSpace(this.ch) == true) goto L58;
        char r5 = this.ch;
        if (r5 == ',') goto L58;
        if (r5 == ']') goto L58;
        if (r5 == '}') goto L58;
        if (r5 == 0) goto L58;
        return false;
    L14:
        if (r0 != 't') goto L16;
        next();
        if (this.ch == 'r') goto L43;
        return false;
    L43:
        next();
        if (this.ch == 'u') goto L46;
        return false;
    L46:
        next();
        if (this.ch == 'e') goto L49;
        return false;
    L49:
        next();
        if (isWhiteSpace(this.ch) == true) goto L58;
        char r6 = this.ch;
        if (r6 == ',') goto L58;
        if (r6 == ']') goto L58;
        if (r6 == '}') goto L58;
        if (r6 == 0) goto L58;
        return false;
    L16:
        if (r0 == '{') goto L19;
        switch(r0) {
            case 48: goto L111;
            case 49: goto L111;
            case 50: goto L111;
            case 51: goto L111;
            case 52: goto L111;
            case 53: goto L111;
            case 54: goto L111;
            case 55: goto L111;
            case 56: goto L111;
            case 57: goto L111;
            default: goto L18;
        };
    L18:
        return false;
    L19:
        next();
        if (isWhiteSpace(this.ch) == true) goto L19;
        if (this.ch != '}') goto L28;
    L24:
        next();
        r2 = Type.Object;
    L28:
        if (this.ch != '\"') goto L39;
        fieldName();
        skipWhiteSpace();
        if (this.ch != ':') goto L39;
        next();
        skipWhiteSpace();
        if (any() == false) goto L33;
        skipWhiteSpace();
        char r7 = this.ch;
        if (r7 == ',') goto L36;
        if (r7 != '}') goto L28;
    L36:
        next();
        skipWhiteSpace();
        goto L28
    L33:
        return false;
    L39:
        return false;
    L111:
        if (r0 == '-') goto L113;
        if (r0 == '+') goto L113;
    L117:
        next();
        char r8 = this.ch;
        if (r8 < '0') goto L121;
        if (r8 <= '9') goto L117;
    L121:
        if (r8 != '.') goto L131;
        next();
        char r9 = this.ch;
        if (r9 < '0') goto L130;
        if (r9 > '9') goto L130;
    L126:
        char r10 = this.ch;
        if (r10 < '0') goto L131;
        if (r10 > '9') goto L131;
        next();
    L130:
        return false;
    L131:
        char r11 = this.ch;
        if (r11 != 'e') goto L134;
    L135:
        next();
        char r12 = this.ch;
        if (r12 == '-') goto L138;
        if (r12 == '+') goto L138;
    L139:
        char r13 = this.ch;
        if (r13 < '0') goto L146;
        if (r13 > '9') goto L146;
    L142:
        next();
        char r14 = this.ch;
        if (r14 < '0') goto L58;
        if (r14 > '9') goto L58;
    L146:
        return false;
    L138:
        next();
        goto L139
    L134:
        if (r11 != 'E') goto L58;
    L113:
        next();
        skipWhiteSpace();
        char r15 = this.ch;
        if (r15 < '0') goto L146;
        if (r15 <= '9') goto L117;
        goto L146
    }

    public static JSONValidator from(Reader r1) {
        return new ReaderValidator(r1);
    }

    public static JSONValidator from(String r1) {
        return new UTF16Validator(r1);
    }

    public static JSONValidator fromUtf8(InputStream r1) {
        return new UTF8InputStreamValidator(r1);
    }

    public static JSONValidator fromUtf8(byte[] r1) {
        return new UTF8Validator(r1);
    }

    static final boolean isWhiteSpace(char r1) {
        if (r1 != ' ') goto L5;
    L16:
        return true;
    L5:
        if (r1 == '\t') goto L16;
        if (r1 == '\r') goto L16;
        if (r1 == '\n') goto L16;
        if (r1 == '\f') goto L16;
        if (r1 == '\b') goto L16;
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    protected void fieldName() {
    L2:
        next();
        char r0 = this.ch;
        if (r0 == '\\') goto L4;
        if (r0 != '\"') goto L2;
        next();
        return;
    L4:
        next();
        if (this.ch != 'u') goto L2;
        next();
        next();
        next();
        next();
        goto L2
    }

    public Type getType() {
        if (this.type != null) goto L6;
        validate();
    L6:
        return this.type;
    }

    public boolean isSupportMultiValue() {
        return this.supportMultiValue;
    }

    abstract void next();

    public void setSupportMultiValue(boolean r1) {
        this.supportMultiValue = r1;
    }

    void skipWhiteSpace() {
    L3:
        if (isWhiteSpace(this.ch) == false) goto L5;
        next();
        goto L3
    }

    protected boolean string() {
    L2:
        next();
        if (this.eof == true) goto L13;
        char r0 = this.ch;
        if (r0 == '\\') goto L6;
        if (r0 != '\"') goto L2;
        next();
        return true;
    L6:
        next();
        if (this.ch != 'u') goto L2;
        next();
        next();
        next();
        next();
        goto L2
    L13:
        return false;
    }

    public boolean validate() {
    L3:
        if (any() == false) goto L4;
        this.count++;
        if (this.eof == true) goto L7;
        if (this.supportMultiValue == false) goto L13;
        skipWhiteSpace();
        if (this.eof == false) goto L3;
        return true;
    L13:
        return false;
    L7:
        return true;
    L4:
        return false;
    }
}
