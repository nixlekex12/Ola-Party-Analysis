package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.util.IOUtils;
import java.io.CharArrayReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.MathContext;

/* JADX INFO: loaded from: classes4.dex */
public final class JSONReaderScanner extends JSONLexerBase {
    private static final ThreadLocal<char[]> BUF_LOCAL = null;
    private char[] buf;
    private int bufLength;
    private Reader reader;

    static {
        BUF_LOCAL = new ThreadLocal();
    }

    public JSONReaderScanner(Reader r2) {
        this(r2, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONReaderScanner(Reader r2, int r3) {
        super(r3);
        this.reader = r2;
        ThreadLocal<char[]> r4 = BUF_LOCAL;
        char[] r0 = r4.get();
        this.buf = r0;
        if (r0 == null) goto L6;
        r4.set(null);
    L6:
        if (this.buf != null) goto L16;
        this.buf = new char[16384];
    L16:
        this.bufLength = r2.read(this.buf);     // Catch: IOException -> L13
        this.bp = -1;
        next();
        if (this.ch != 65279) goto L18;
        next();
        return;
    L18:
        return;
    L13:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public JSONReaderScanner(String r2) {
        this(r2, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONReaderScanner(String r2, int r3) {
        this(new StringReader(r2), r3);
    }

    public JSONReaderScanner(char[] r2, int r3) {
        this(r2, r3, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONReaderScanner(char[] r3, int r4, int r5) {
        this(new CharArrayReader(r3, 0, r4), r5);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final String addSymbol(int r2, int r3, int r4, SymbolTable r5) {
        return r5.addSymbol(this.buf, r2, r3, r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    protected final void arrayCopy(int r2, char[] r3, int r4, int r5) {
        System.arraycopy(this.buf, r2, r3, r4, r5);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) goto L7;
        return IOUtils.ddb(this.buf, this.np + 1, this.sp);
    L7:
        throw new JSONException("TODO");
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] r5) {
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L9;
        if (charAt(this.bp + r1) != r5[r1]) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final char charAt(int r8) {
        int r0 = this.bufLength;
        if (r8 < r0) goto L33;
        if (r0 == (-1)) goto L7;
        int r3 = this.bp;
        if (r3 != 0) goto L19;
        char[] r1 = this.buf;
        int r2 = (r1.length * 3) / 2;
        char[] r5 = new char[r2];
        System.arraycopy(r1, r3, r5, 0, r0);
        int r4 = this.bufLength;
        this.bufLength += this.reader.read(r5, r4, r2 - r4);     // Catch: IOException -> L16
        this.buf = r5;     // Catch: IOException -> L16
    L16:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    L19:
        int r6 = r0 - r3;
        if (r6 <= 0) goto L36;
        char[] r7 = this.buf;
        System.arraycopy(r7, r3, r7, 0, r6);
    L36:
        Reader r9 = this.reader;     // Catch: IOException -> L29
        char[] r10 = this.buf;     // Catch: IOException -> L29
        int r11 = r9.read(r10, r6, r10.length - r6);     // Catch: IOException -> L29
        this.bufLength = r11;     // Catch: IOException -> L29
        if (r11 == 0) goto L28;
        if (r11 != (-1)) goto L26;
        return 26;
    L26:
        this.bufLength = r11 + r6;
        int r12 = this.bp;
        r8 = r8 - r12;
        this.np -= r12;
        this.bp = 0;
        goto L33
    L28:
        throw new JSONException("illegal state, textLength is zero");
    L29:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    L7:
        if (r8 < this.sp) goto L9;
        return 26;
    L9:
        return this.buf[r8];
    L33:
        return this.buf[r8];
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        char[] r0 = this.buf;
        if (r0.length > 65536) goto L5;
        BUF_LOCAL.set(r0);
    L5:
        this.buf = null;
        IOUtils.close(this.reader);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    protected final void copyTo(int r3, int r4, char[] r5) {
        System.arraycopy(this.buf, r3, r5, 0, r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final BigDecimal decimalValue() {
        int r0 = this.np;
        if (r0 != (-1)) goto L5;
        r0 = 0;
    L5:
        char r1 = charAt((this.sp + r0) - 1);
        int r2 = this.sp;
        if (r1 != 'L') goto L8;
    L15:
        r2 = r2 - 1;
    L17:
        if (r2 > 65535) goto L21;
        return new BigDecimal(this.buf, r0, r2, MathContext.UNLIMITED);
    L21:
        throw new JSONException("decimal overflow");
    L8:
        if (r1 == 'S') goto L15;
        if (r1 == 'B') goto L15;
        if (r1 == 'F') goto L15;
        if (r1 != 'D') goto L17;
        goto L15
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final int indexOf(char r3, int r4) {
        int r5 = r4 - this.bp;
    L3:
        char r0 = charAt(this.bp + r5);
        if (r3 == r0) goto L6;
        if (r0 == 26) goto L9;
        r5 = r5 + 1;
        goto L3
    L9:
        return -1;
    L6:
        return r5 + this.bp;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final boolean isBlankInput() {
        int r1 = 0;
    L3:
        char r2 = this.buf[r1];
        if (r2 == 26) goto L5;
        if (JSONLexerBase.isWhitespace(r2) == false) goto L9;
        r1 = r1 + 1;
        goto L3
    L9:
        return false;
    L5:
        this.token = 20;
        return true;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public boolean isEOF() {
        if (this.bufLength == (-1)) goto L13;
        int r0 = this.bp;
        char[] r2 = this.buf;
        if (r0 != r2.length) goto L7;
        return true;
    L7:
        if (this.ch == 26) goto L9;
    L11:
        return false;
    L9:
        if ((r0 + 1) < r2.length) goto L11;
        return true;
    L13:
        return true;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final char next() {
        int r0 = this.bp + 1;
        this.bp = r0;
        int r1 = this.bufLength;
        if (r0 >= r1) goto L5;
    L29:
        char r2 = this.buf[r0];
        this.ch = r2;
        return r2;
    L5:
        if (r1 != (-1)) goto L7;
        return 26;
    L7:
        int r3 = this.sp;
        if (r3 <= 0) goto L14;
        int r4 = r1 - r3;
        if (this.ch != '\"') goto L13;
        if (r4 <= 0) goto L13;
        r4 = r4 - 1;
    L13:
        char[] r5 = this.buf;
        System.arraycopy(r5, r4, r5, 0, r3);
    L14:
        this.np = -1;
        int r6 = this.sp;
        this.bp = r6;
        char[] r7 = this.buf;     // Catch: IOException -> L26
        int r8 = r7.length - r6;     // Catch: IOException -> L26
        if (r8 != 0) goto L18;
        int r9 = r7.length * 2;     // Catch: IOException -> L26
        char[] r10 = new char[r9];     // Catch: IOException -> L26
        System.arraycopy(r7, 0, r10, 0, r7.length);     // Catch: IOException -> L26
        this.buf = r10;     // Catch: IOException -> L26
        r8 = r9 - r6;     // Catch: IOException -> L26
    L18:
        int r11 = this.reader.read(this.buf, this.bp, r8);     // Catch: IOException -> L26
        this.bufLength = r11;     // Catch: IOException -> L26
        if (r11 == 0) goto L25;
        if (r11 != (-1)) goto L23;
        this.ch = 26;
        return 26;
    L23:
        this.bufLength = r11 + this.bp;
        r0 = r6;
        goto L29
    L25:
        throw new JSONException("illegal stat, textLength is zero");
    L26:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String numberString() {
        int r0 = this.np;
        if (r0 != (-1)) goto L5;
        r0 = 0;
    L5:
        char r1 = charAt((this.sp + r0) - 1);
        int r2 = this.sp;
        if (r1 != 'L') goto L8;
    L15:
        r2 = r2 - 1;
    L17:
        return new String(this.buf, r0, r2);
    L8:
        if (r1 == 'S') goto L15;
        if (r1 == 'B') goto L15;
        if (r1 == 'F') goto L15;
        if (r1 != 'D') goto L17;
        goto L15
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String stringVal() {
        if (this.hasSpecial == true) goto L15;
        int r0 = this.np + 1;
        if (r0 < 0) goto L13;
        char[] r1 = this.buf;
        int r2 = r1.length;
        int r3 = this.sp;
        if (r0 > (r2 - r3)) goto L11;
        return new String(r1, r0, r3);
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    L15:
        return new String(this.sbuf, 0, this.sp);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final String subString(int r3, int r4) {
        if (r4 < 0) goto L6;
        return new String(this.buf, r3, r4);
    L6:
        throw new StringIndexOutOfBoundsException(r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final char[] sub_chars(int r4, int r5) {
        if (r5 < 0) goto L9;
        if (r4 == 0) goto L5;
        char[] r0 = new char[r5];
        System.arraycopy(this.buf, r4, r0, 0, r5);
        return r0;
    L5:
        return this.buf;
    L9:
        throw new StringIndexOutOfBoundsException(r5);
    }
}
