package com.tradplus.ads.common.serialization.serializer;

import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.RyuDouble;
import com.tradplus.ads.common.serialization.util.RyuFloat;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class SerializeWriter extends Writer {
    private static int BUFFER_THRESHOLD;
    private static final char[] VALUE_FALSE = null;
    private static final char[] VALUE_TRUE = null;
    private static final ThreadLocal<char[]> bufLocal = null;
    private static final ThreadLocal<byte[]> bytesBufLocal = null;
    static final int nonDirectFeatures = 0;
    protected boolean beanToArray;
    protected boolean browserSecure;
    protected char[] buf;
    protected int count;
    protected boolean disableCircularReferenceDetect;
    protected int features;
    protected char keySeperator;
    protected int maxBufSize;
    protected boolean notWriteDefaultValue;
    protected boolean quoteFieldNames;
    protected long sepcialBits;
    protected boolean sortField;
    protected boolean useSingleQuotes;
    protected boolean writeDirect;
    protected boolean writeEnumUsingName;
    protected boolean writeEnumUsingToString;
    protected boolean writeNonStringValueAsString;
    private final Writer writer;

    static {
        bufLocal = new ThreadLocal();
        bytesBufLocal = new ThreadLocal();
        VALUE_TRUE = ":true".toCharArray();
        VALUE_FALSE = ":false".toCharArray();
        BUFFER_THRESHOLD = 131072;
        String r0 = IOUtils.getStringProperty("fastjson.serializer_buffer_threshold");     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
    L15:
        nonDirectFeatures = ((((((((SerializerFeature.UseSingleQuotes.mask | 0) | SerializerFeature.BrowserCompatible.mask) | SerializerFeature.PrettyFormat.mask) | SerializerFeature.WriteEnumUsingToString.mask) | SerializerFeature.WriteNonStringValueAsString.mask) | SerializerFeature.WriteSlashAsSpecial.mask) | SerializerFeature.IgnoreErrorGetter.mask) | SerializerFeature.WriteClassName.mask) | SerializerFeature.NotWriteDefaultValue.mask;
        return;
    L6:
        if (r0.length() <= 0) goto L15;
        int r1 = Integer.parseInt(r0);     // Catch: Throwable -> L13
        if (r1 < 64) goto L15;
        if (r1 > 65536) goto L15;
        BUFFER_THRESHOLD = r1 * Segment.SHARE_MINIMUM;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.printStackTrace();
        goto L15
    }

    public SerializeWriter() {
        this(null);
    }

    public SerializeWriter(int r2) {
        this(null, r2);
    }

    public SerializeWriter(Writer r3) {
        this(r3, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
    }

    public SerializeWriter(Writer r3, int r4) {
        this.maxBufSize = -1;
        this.writer = r3;
        if (r4 <= 0) goto L7;
        this.buf = new char[r4];
        computeFeatures();
        return;
    L7:
        throw new IllegalArgumentException("Negative initial size: " + r4);
    }

    public SerializeWriter(Writer r3, int r4, SerializerFeature... r5) {
        this.maxBufSize = -1;
        this.writer = r3;
        ThreadLocal<char[]> r6 = bufLocal;
        char[] r0 = r6.get();
        this.buf = r0;
        if (r0 == null) goto L5;
        r6.set(null);
    L6:
        int r7 = r5.length;
        int r1 = 0;
    L7:
        if (r1 >= r7) goto L9;
        r4 = r4 | r5[r1].getMask();
        r1 = r1 + 1;
        goto L7
    L9:
        this.features = r4;
        computeFeatures();
        return;
    L5:
        this.buf = new char[2048];
        goto L6
    }

    public SerializeWriter(Writer r2, SerializerFeature... r3) {
        this(r2, 0, r3);
    }

    public SerializeWriter(SerializerFeature... r2) {
        this(null, r2);
    }

    private int encodeToUTF8(OutputStream r7) {
        int r0 = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> r1 = bytesBufLocal;
        byte[] r2 = r1.get();
        if (r2 != null) goto L6;
        r2 = new byte[Segment.SIZE];
        r1.set(r2);
    L6:
        if (r2.length >= r0) goto L8;
        byte[] r3 = new byte[r0];
    L9:
        int r4 = IOUtils.edu(this.buf, 0, this.count, r3);
        r7.write(r3, 0, r4);
        if (r3 != r2) goto L12;
    L14:
        return r4;
    L12:
        if (r3.length > BUFFER_THRESHOLD) goto L14;
        r1.set(r3);
        goto L14
    L8:
        r3 = r2;
        goto L9
    }

    private byte[] encodeToUTF8Bytes() {
        int r0 = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> r1 = bytesBufLocal;
        byte[] r2 = r1.get();
        if (r2 != null) goto L6;
        r2 = new byte[Segment.SIZE];
        r1.set(r2);
    L6:
        if (r2.length >= r0) goto L8;
        byte[] r3 = new byte[r0];
    L9:
        int r4 = IOUtils.edu(this.buf, 0, this.count, r3);
        byte[] r5 = new byte[r4];
        System.arraycopy(r3, 0, r5, 0, r4);
        if (r3 != r2) goto L12;
    L14:
        return r5;
    L12:
        if (r3.length > BUFFER_THRESHOLD) goto L14;
        r1.set(r3);
        goto L14
    L8:
        r3 = r2;
        goto L9
    }

    private void writeEnumFieldValue(char r2, String r3, String r4) {
        if (this.useSingleQuotes == false) goto L5;
        writeFieldValue(r2, r3, r4);
        return;
    L5:
        writeFieldValueStringWithDoubleQuote(r2, r3, r4);
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String r17) {
        byte[] r2 = IOUtils.specicalFlags_singleQuotes;
        int r3 = r17.length();
        boolean r5 = true;
        int r4 = (this.count + r3) + 1;
        int r9 = 0;
        if (r4 > this.buf.length) goto L5;
    L32:
        if (r3 != 0) goto L38;
        int r1 = this.count + 3;
        if (r1 <= this.buf.length) goto L36;
        expandCapacity(r1);
    L36:
        char[] r6 = this.buf;
        int r7 = this.count;
        int r8 = r7 + 1;
        r6[r7] = '\'';
        int r10 = r8 + 1;
        r6[r8] = '\'';
        this.count = r10 + 1;
        r6[r10] = ':';
        return;
    L38:
        int r11 = this.count;
        int r12 = r11 + r3;
        r17.getChars(0, r3, this.buf, r11);
        this.count = r4;
        int r13 = r11;
        boolean r14 = false;
    L39:
        if (r13 >= r12) goto L54;
        char[] r15 = this.buf;
        char r16 = r15[r13];
        if (r16 >= r2.length) goto L53;
        if (r2[r16] == 0) goto L53;
        if (r14 == true) goto L49;
        r4 = r4 + 3;
        if (r4 <= r15.length) goto L48;
        expandCapacity(r4);
    L48:
        this.count = r4;
        char[] r18 = this.buf;
        int r19 = r13 + 1;
        System.arraycopy(r18, r19, r18, r13 + 3, (r12 - r13) - 1);
        char[] r20 = this.buf;
        System.arraycopy(r20, r9, r20, 1, r13);
        char[] r21 = this.buf;
        r21[r11] = '\'';
        r21[r19] = '\\';
        int r22 = r19 + 1;
        r21[r22] = IOUtils.replaceChars[r16];
        r12 = r12 + 2;
        r21[this.count - 2] = '\'';
        r13 = r22;
        r14 = true;
        goto L53
    L49:
        r4 = r4 + 1;
        if (r4 <= r15.length) goto L52;
        expandCapacity(r4);
    L52:
        this.count = r4;
        char[] r110 = this.buf;
        int r111 = r13 + 1;
        System.arraycopy(r110, r111, r110, r13 + 2, r12 - r13);
        char[] r23 = this.buf;
        r23[r13] = '\\';
        r23[r111] = IOUtils.replaceChars[r16];
        r12 = r12 + 1;
        r13 = r111;
    L53:
        r13 = r13 + 1;
        r9 = 0;
        goto L39
    L54:
        this.buf[r4 - 1] = ':';
        return;
    L5:
        if (this.writer == null) goto L31;
        if (r3 != 0) goto L9;
        write(39);
        write(39);
        write(58);
        return;
    L9:
        int r24 = 0;
    L10:
        if (r24 >= r3) goto L17;
        char r25 = r17.charAt(r24);
        if (r25 >= r2.length) goto L16;
        if (r2[r25] == 0) goto L16;
    L18:
        if (r5 == false) goto L20;
        write(39);
    L20:
        if (r9 >= r3) goto L27;
        char r26 = r17.charAt(r9);
        if (r26 >= r2.length) goto L26;
        if (r2[r26] == 0) goto L26;
        write(92);
        r26 = IOUtils.replaceChars[r26];
    L26:
        write(r26);
        r9 = r9 + 1;
        goto L20
    L27:
        if (r5 == false) goto L29;
        write(39);
    L29:
        write(58);
        return;
    L16:
        r24 = r24 + 1;
        goto L10
    L17:
        r5 = false;
        goto L18
    L31:
        expandCapacity(r4);
        goto L32
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char r1) {
        write(r1);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence r3) {
        if (r3 != null) goto L4;
        String r4 = "null";
    L5:
        write(r4, 0, r4.length());
        return this;
    L4:
        r4 = r3.toString();
        goto L5
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence r1, int r2, int r3) {
        if (r1 != null) goto L4;
        r1 = "null";
    L4:
        String r4 = r1.subSequence(r2, r3).toString();
        write(r4, 0, r4.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Writer append(char r1) {
        return append(r1);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Writer append(CharSequence r1) {
        return append(r1);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Writer append(CharSequence r1, int r2, int r3) {
        return append(r1, r2, r3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r1) {
        return append(r1);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r1) {
        return append(r1);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r1, int r2, int r3) {
        return append(r1, r2, r3);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null) goto L5;
    L7:
        char[] r0 = this.buf;
        if (r0.length > BUFFER_THRESHOLD) goto L10;
        bufLocal.set(r0);
    L10:
        this.buf = null;
        return;
    L5:
        if (this.count <= 0) goto L7;
        flush();
        goto L7
    }

    protected void computeFeatures() {
        int r0 = this.features;
        boolean r2 = true;
        if ((SerializerFeature.QuoteFieldNames.mask & r0) == 0) goto L5;
        boolean r1 = true;
    L6:
        this.quoteFieldNames = r1;
        if ((SerializerFeature.UseSingleQuotes.mask & r0) == 0) goto L9;
        boolean r4 = true;
    L10:
        this.useSingleQuotes = r4;
        if ((SerializerFeature.SortField.mask & r0) == 0) goto L13;
        boolean r5 = true;
    L14:
        this.sortField = r5;
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & r0) == 0) goto L17;
        boolean r6 = true;
    L18:
        this.disableCircularReferenceDetect = r6;
        if ((SerializerFeature.BeanToArray.mask & r0) == 0) goto L21;
        boolean r7 = true;
    L22:
        this.beanToArray = r7;
        if ((SerializerFeature.WriteNonStringValueAsString.mask & r0) == 0) goto L25;
        boolean r8 = true;
    L26:
        this.writeNonStringValueAsString = r8;
        if ((SerializerFeature.NotWriteDefaultValue.mask & r0) == 0) goto L29;
        boolean r9 = true;
    L30:
        this.notWriteDefaultValue = r9;
        if ((SerializerFeature.WriteEnumUsingName.mask & r0) == 0) goto L33;
        boolean r10 = true;
    L34:
        this.writeEnumUsingName = r10;
        if ((SerializerFeature.WriteEnumUsingToString.mask & r0) == 0) goto L37;
        boolean r11 = true;
    L38:
        this.writeEnumUsingToString = r11;
        if (r1 == true) goto L41;
    L45:
        boolean r3 = false;
    L46:
        this.writeDirect = r3;
        if (r4 == false) goto L49;
        char r12 = '\'';
    L50:
        this.keySeperator = r12;
        if ((SerializerFeature.BrowserSecure.mask & r0) != 0) goto L54;
        r2 = false;
    L54:
        this.browserSecure = r2;
        if (r2 == false) goto L58;
        long r13 = 5764610843043954687L;
    L61:
        this.sepcialBits = r13;
        return;
    L58:
        if ((r0 & SerializerFeature.WriteSlashAsSpecial.mask) == 0) goto L60;
        r13 = 140758963191807L;
        goto L61
    L60:
        r13 = 21474836479L;
        goto L61
    L49:
        r12 = '\"';
        goto L50
    L41:
        if ((nonDirectFeatures & r0) != 0) goto L45;
        if (r7 == true) goto L44;
        if (r10 == false) goto L45;
    L44:
        r3 = true;
        goto L46
    L37:
        r11 = false;
        goto L38
    L33:
        r10 = false;
        goto L34
    L29:
        r9 = false;
        goto L30
    L25:
        r8 = false;
        goto L26
    L21:
        r7 = false;
        goto L22
    L17:
        r6 = false;
        goto L18
    L13:
        r5 = false;
        goto L14
    L9:
        r4 = false;
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public void expandCapacity(int r4) {
        int r0 = this.maxBufSize;
        if (r0 == (-1)) goto L8;
        if (r4 < r0) goto L8;
        throw new JSONException("serialize exceeded MAX_OUTPUT_LENGTH=" + this.maxBufSize + ", minimumCapacity=" + r4);
    L8:
        char[] r1 = this.buf;
        int r2 = (r1.length + (r1.length >> 1)) + 1;
        if (r2 < r4) goto L12;
        r4 = r2;
    L12:
        char[] r5 = new char[r4];
        System.arraycopy(r1, 0, r5, 0, this.count);
        if (this.buf.length >= BUFFER_THRESHOLD) goto L19;
        ThreadLocal<char[]> r3 = bufLocal;
        char[] r6 = r3.get();
        if (r6 != null) goto L17;
    L18:
        r3.set(this.buf);
        goto L19
    L17:
        if (r6.length < this.buf.length) goto L18;
    L19:
        this.buf = r5;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer r0 = this.writer;
        if (r0 != null) goto L11;
        return;
    L11:
        r0.write(this.buf, 0, this.count);     // Catch: IOException -> L8
        this.writer.flush();     // Catch: IOException -> L8
        this.count = 0;
        return;
    L8:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public int getBufferLength() {
        return this.buf.length;
    }

    public int getMaxBufSize() {
        return this.maxBufSize;
    }

    public boolean isEnabled(int r2) {
        if ((r2 & this.features) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isEnabled(SerializerFeature r2) {
        int r0 = this.features;
        if ((r2.mask & r0) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isNotWriteDefaultValue() {
        return this.notWriteDefaultValue;
    }

    public boolean isSortField() {
        return this.sortField;
    }

    public void jsonCfg(SerializerFeature r3, boolean r4) {
        if (r4 == false) goto L9;
        int r5 = this.features | r3.getMask();
        this.features = r5;
        SerializerFeature r0 = SerializerFeature.WriteEnumUsingToString;
        if (r3 != r0) goto L7;
        r3 = SerializerFeature.WriteEnumUsingName;
    L10:
        int r6 = r3.getMask();
    L11:
        this.features = (~r6) & r5;
    L12:
        computeFeatures();
        return;
    L7:
        if (r3 != SerializerFeature.WriteEnumUsingName) goto L12;
        r6 = r0.getMask();
        goto L11
    L9:
        r5 = this.features;
        goto L10
    }

    public void reset() {
        this.count = 0;
    }

    public void setMaxBufSize(int r3) {
        if (r3 < this.buf.length) goto L7;
        this.maxBufSize = r3;
        return;
    L7:
        throw new JSONException("must > " + this.buf.length);
    }

    public int size() {
        return this.count;
    }

    public byte[] toBytes(String r2) {
        if (r2 != null) goto L4;
    L7:
        Charset r3 = IOUtils.UTF8;
    L9:
        return toBytes(r3);
    L4:
        if ("UTF-8".equals(r2) == true) goto L7;
        r3 = Charset.forName(r2);
        goto L9
    }

    public byte[] toBytes(Charset r5) {
        if (this.writer != null) goto L11;
        if (r5 != IOUtils.UTF8) goto L9;
        return encodeToUTF8Bytes();
    L9:
        return new String(this.buf, 0, this.count).getBytes(r5);
    L11:
        throw new UnsupportedOperationException("writer not null");
    }

    public char[] toCharArray() {
        if (this.writer != null) goto L7;
        int r0 = this.count;
        char[] r1 = new char[r0];
        System.arraycopy(this.buf, 0, r1, 0, r0);
        return r1;
    L7:
        throw new UnsupportedOperationException("writer not null");
    }

    public char[] toCharArrayForSpringWebSocket() {
        if (this.writer != null) goto L7;
        int r0 = this.count - 2;
        char[] r1 = new char[r0];
        System.arraycopy(this.buf, 1, r1, 0, r0);
        return r1;
    L7:
        throw new UnsupportedOperationException("writer not null");
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer
    public void write(int r4) {
        int r1 = 1;
        int r0 = this.count + 1;
        if (r0 > this.buf.length) goto L5;
    L8:
        r1 = r0;
    L9:
        this.buf[this.count] = (char) r4;
        this.count = r1;
        return;
    L5:
        if (this.writer != null) goto L7;
        expandCapacity(r0);
        goto L8
    L7:
        flush();
        goto L9
    }

    @Override // java.io.Writer
    public void write(String r3) {
        if (r3 != null) goto L5;
        writeNull();
        return;
    L5:
        write(r3, 0, r3.length());
    }

    @Override // java.io.Writer
    public void write(String r5, int r6, int r7) {
        int r0 = this.count + r7;
        if (r0 > this.buf.length) goto L5;
    L11:
        r5.getChars(r6, r7 + r6, this.buf, this.count);
        this.count = r0;
        return;
    L5:
        if (this.writer != null) goto L7;
        expandCapacity(r0);
    L7:
        char[] r1 = this.buf;
        int r2 = r1.length;
        int r3 = this.count;
        int r4 = r2 - r3;
        int r8 = r6 + r4;
        r5.getChars(r6, r8, r1, r3);
        this.count = this.buf.length;
        flush();
        r7 = r7 - r4;
        if (r7 <= this.buf.length) goto L9;
        r6 = r8;
        goto L7
    L9:
        r0 = r7;
        r6 = r8;
        goto L11
    }

    public void write(List<String> r14) {
        if (r14.isEmpty() == false) goto L6;
        write("[]");
        return;
    L6:
        int r0 = this.count;
        int r1 = r14.size();
        int r4 = r0;
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L52;
        String r6 = r14.get(r3);
        if (r6 != null) goto L12;
        boolean r11 = true;
    L28:
        if (r11 == true) goto L29;
        int r5 = (r6.length() + r4) + 3;
        if (r3 != (r14.size() - 1)) goto L45;
        r5 = r5 + 1;
    L45:
        if (r5 <= this.buf.length) goto L47;
        this.count = r4;
        expandCapacity(r5);
    L47:
        char[] r7 = this.buf;
        int r8 = r4 + 1;
        if (r3 != 0) goto L50;
        r7[r4] = '[';
    L51:
        int r9 = r8 + 1;
        this.buf[r8] = '\"';
        r6.getChars(0, r6.length(), this.buf, r9);
        int r10 = r9 + r6.length();
        this.buf[r10] = '\"';
        r3 = r3 + 1;
        r4 = r10 + 1;
        goto L8
    L50:
        r7[r4] = ',';
        goto L51
    L29:
        this.count = r0;
        write(91);
        int r2 = 0;
    L31:
        if (r2 >= r14.size()) goto L39;
        String r12 = r14.get(r2);
        if (r2 == 0) goto L35;
        write(44);
    L35:
        if (r12 != null) goto L37;
        write("null");
    L38:
        r2 = r2 + 1;
        goto L31
    L37:
        writeStringWithDoubleQuote(r12, 0);
        goto L38
    L39:
        write(93);
        return;
    L12:
        int r13 = r6.length();
        int r15 = 0;
        r11 = false;
    L13:
        if (r15 >= r13) goto L28;
        char r16 = r6.charAt(r15);
        if (r16 >= ' ') goto L17;
    L23:
        r11 = true;
    L24:
        if (r11 == true) goto L28;
        r15 = r15 + 1;
        goto L13
    L17:
        if (r16 > '~') goto L23;
        if (r16 == '\"') goto L23;
        if (r16 == '\\') goto L23;
        r11 = false;
        goto L24
    L52:
        this.buf[r4] = ']';
        this.count = r4 + 1;
    }

    public void write(boolean r1) {
        if (r1 == false) goto L4;
        String r2 = "true";
    L5:
        write(r2);
        return;
    L4:
        r2 = "false";
        goto L5
    }

    @Override // java.io.Writer
    public void write(char[] r4, int r5, int r6) {
        if (r5 < 0) goto L22;
        if (r5 > r4.length) goto L22;
        if (r6 < 0) goto L22;
        int r0 = r5 + r6;
        if (r0 > r4.length) goto L22;
        if (r0 < 0) goto L22;
        if (r6 != 0) goto L11;
        return;
    L11:
        int r1 = this.count + r6;
        if (r1 > this.buf.length) goto L14;
    L19:
        System.arraycopy(r4, r5, this.buf, this.count, r6);
        this.count = r1;
        return;
    L14:
        if (this.writer != null) goto L16;
        expandCapacity(r1);
    L16:
        char[] r2 = this.buf;
        int r3 = r2.length;
        int r7 = this.count;
        int r8 = r3 - r7;
        System.arraycopy(r4, r5, r2, r7, r8);
        this.count = this.buf.length;
        flush();
        r6 = r6 - r8;
        r5 = r5 + r8;
        if (r6 > this.buf.length) goto L16;
        r1 = r6;
    L22:
        throw new IndexOutOfBoundsException();
    }

    public void writeByteArray(byte[] r18) {
        if (isEnabled(SerializerFeature.WriteClassName.mask) == false) goto L6;
        writeHex(r18);
        return;
    L6:
        int r2 = r18.length;
        boolean r3 = this.useSingleQuotes;
        if (r3 == false) goto L9;
        char r4 = '\'';
    L10:
        if (r2 != 0) goto L16;
        if (r3 == false) goto L13;
        String r1 = "''";
    L14:
        write(r1);
        return;
    L13:
        r1 = "\"\"";
        goto L14
    L16:
        char[] r5 = IOUtils.CA;
        int r6 = (r2 / 3) * 3;
        int r7 = r2 - 1;
        int r9 = this.count;
        int r8 = ((((r7 / 3) + 1) << 2) + r9) + 2;
        int r12 = 0;
        if (r8 > this.buf.length) goto L19;
    L36:
        this.count = r8;
        int r13 = r9 + 1;
        this.buf[r9] = r4;
        int r10 = 0;
    L37:
        if (r10 >= r6) goto L39;
        int r11 = r10 + 1;
        int r14 = r11 + 1;
        int r15 = ((r18[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r18[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r16 = r14 + 1;
        int r17 = r15 | (r18[r14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        char[] r19 = this.buf;
        int r110 = r13 + 1;
        r19[r13] = r5[(r17 >>> 18) & 63];
        int r111 = r110 + 1;
        r19[r110] = r5[(r17 >>> 12) & 63];
        int r112 = r111 + 1;
        r19[r111] = r5[(r17 >>> 6) & 63];
        r13 = r112 + 1;
        r19[r112] = r5[r17 & 63];
        r10 = r16;
        goto L37
    L39:
        int r20 = r2 - r6;
        if (r20 <= 0) goto L49;
        int r21 = (r18[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
        if (r20 != 2) goto L44;
        r12 = (r18[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2;
    L44:
        int r22 = r21 | r12;
        char[] r23 = this.buf;
        r23[r8 - 5] = r5[r22 >> 12];
        r23[r8 - 4] = r5[(r22 >>> 6) & 63];
        int r24 = r8 - 3;
        if (r20 != 2) goto L47;
        char r25 = r5[r22 & 63];
    L48:
        r23[r24] = r25;
        r23[r8 - 2] = '=';
        goto L49
    L47:
        r25 = '=';
    L49:
        this.buf[r8 - 1] = r4;
        return;
    L19:
        if (this.writer == null) goto L35;
        write(r4);
        int r26 = 0;
    L21:
        if (r26 >= r6) goto L23;
        int r27 = r26 + 1;
        int r113 = r27 + 1;
        int r28 = ((r18[r26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r18[r27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r29 = r28 | (r18[r113] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        write(r5[(r29 >>> 18) & 63]);
        write(r5[(r29 >>> 12) & 63]);
        write(r5[(r29 >>> 6) & 63]);
        write(r5[r29 & 63]);
        r26 = r113 + 1;
        goto L21
    L23:
        int r30 = r2 - r6;
        if (r30 <= 0) goto L33;
        int r31 = (r18[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
        if (r30 != 2) goto L28;
        r12 = (r18[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2;
    L28:
        int r32 = r31 | r12;
        write(r5[r32 >> 12]);
        write(r5[(r32 >>> 6) & 63]);
        if (r30 != 2) goto L31;
        char r33 = r5[r32 & 63];
    L32:
        write(r33);
        write(61);
        goto L33
    L31:
        r33 = '=';
    L33:
        write(r4);
        return;
    L35:
        expandCapacity(r8);
        goto L36
    L9:
        r4 = '\"';
        goto L10
    }

    public void writeDouble(double r4, boolean r6) {
        if (Double.isNaN(r4) == false) goto L5;
    L24:
        writeNull();
        return;
    L5:
        if (Double.isInfinite(r4) == true) goto L24;
        int r0 = this.count + 24;
        if (r0 > this.buf.length) goto L10;
    L18:
        this.count += RyuDouble.toString(r4, this.buf, this.count);
        if (r6 == true) goto L21;
        return;
    L21:
        if (isEnabled(SerializerFeature.WriteClassName) == false) goto L29;
        write(68);
        return;
    L29:
        return;
    L10:
        if (this.writer != null) goto L12;
        expandCapacity(r0);
        goto L18
    L12:
        String r5 = RyuDouble.toString(r4);
        write(r5, 0, r5.length());
        if (r6 == true) goto L15;
        return;
    L15:
        if (isEnabled(SerializerFeature.WriteClassName) == false) goto L27;
        write(68);
        return;
    }

    public void writeEnum(Enum<?> r3) {
        if (r3 != null) goto L5;
        writeNull();
        return;
    L5:
        String r0 = null;
        if (this.writeEnumUsingName == false) goto L11;
        if (this.writeEnumUsingToString == true) goto L11;
        r0 = r3.name();
    L13:
        if (r0 != null) goto L15;
        writeInt(r3.ordinal());
        return;
    L15:
        if (isEnabled(SerializerFeature.UseSingleQuotes) == false) goto L17;
        int r4 = 39;
    L18:
        write(r4);
        write(r0);
        write(r4);
        return;
    L17:
        r4 = 34;
    L11:
        if (this.writeEnumUsingToString == false) goto L13;
        r0 = r3.toString();
        goto L13
    }

    public void writeFieldName(String r2) {
        writeFieldName(r2, false);
    }

    public void writeFieldName(String r11, boolean r12) {
        if (r11 != null) goto L6;
        write("null:");
        return;
    L6:
        if (this.useSingleQuotes == false) goto L13;
        if (this.quoteFieldNames == false) goto L11;
        writeStringWithSingleQuote(r11);
    L10:
        write(58);
        return;
    L11:
        writeKeyWithSingleQuoteIfHasSpecial(r11);
        return;
    L13:
        if (this.quoteFieldNames == true) goto L35;
        boolean r2 = true;
        if (r11.length() != 0) goto L18;
        boolean r13 = true;
    L19:
        int r3 = 0;
    L21:
        if (r3 >= r11.length()) goto L33;
        char r4 = r11.charAt(r3);
        if (r4 >= '@') goto L27;
        if ((this.sepcialBits & (1 << r4)) == 0) goto L27;
    L28:
        boolean r5 = true;
    L30:
        if (r5 == true) goto L34;
        r3 = r3 + 1;
    L34:
        if (r2 == true) goto L35;
        write(r11);
    L27:
        if (r4 == '\\') goto L28;
        r5 = false;
        goto L30
    L33:
        r2 = r13;
        goto L34
    L18:
        r13 = false;
    L35:
        writeStringWithDoubleQuote(r11, ':');
    }

    public void writeFieldNameDirect(String r7) {
        int r0 = r7.length();
        int r1 = (this.count + r0) + 3;
        if (r1 <= this.buf.length) goto L5;
        expandCapacity(r1);
    L5:
        int r2 = this.count;
        char[] r4 = this.buf;
        r4[r2] = '\"';
        r7.getChars(0, r0, r4, r2 + 1);
        this.count = r1;
        char[] r8 = this.buf;
        r8[r1 - 2] = '\"';
        r8[r1 - 1] = ':';
    }

    public void writeFieldValue(char r1, String r2, char r3) {
        write(r1);
        writeFieldName(r2);
        if (r3 != 0) goto L5;
        String r4 = "\u0000";
    L6:
        writeString(r4);
        return;
    L5:
        r4 = Character.toString(r3);
        goto L6
    }

    public void writeFieldValue(char r1, String r2, double r3) {
        write(r1);
        writeFieldName(r2);
        writeDouble(r3, false);
    }

    public void writeFieldValue(char r1, String r2, float r3) {
        write(r1);
        writeFieldName(r2);
        writeFloat(r3, false);
    }

    public void writeFieldValue(char r6, String r7, int r8) {
        if (r8 != Integer.MIN_VALUE) goto L5;
    L19:
        write(r6);
        writeFieldName(r7);
        writeInt(r8);
        return;
    L5:
        if (this.quoteFieldNames == false) goto L19;
        if (r8 >= 0) goto L9;
        int r0 = IOUtils.stringSize(-r8) + 1;
    L10:
        int r1 = r7.length();
        int r2 = ((this.count + r1) + 4) + r0;
        if (r2 > this.buf.length) goto L13;
    L17:
        int r3 = this.count;
        this.count = r2;
        char[] r4 = this.buf;
        r4[r3] = r6;
        int r9 = (r3 + r1) + 1;
        r4[r3 + 1] = this.keySeperator;
        r7.getChars(0, r1, r4, r3 + 2);
        char[] r10 = this.buf;
        r10[r9 + 1] = this.keySeperator;
        r10[r9 + 2] = ':';
        IOUtils.getChars(r8, this.count, r10);
        return;
    L13:
        if (this.writer == null) goto L16;
        write(r6);
        writeFieldName(r7);
        writeInt(r8);
        return;
    L16:
        expandCapacity(r2);
        goto L17
    L9:
        r0 = IOUtils.stringSize(r8);
        goto L10
    }

    public void writeFieldValue(char r6, String r7, long r8) {
        if (r8 != Long.MIN_VALUE) goto L5;
    L22:
        write(r6);
        writeFieldName(r7);
        writeLong(r8);
        return;
    L5:
        if (this.quoteFieldNames == false) goto L22;
        if (isEnabled(SerializerFeature.BrowserCompatible.mask) == true) goto L22;
        if (r8 >= 0) goto L12;
        int r0 = IOUtils.stringSize(-r8) + 1;
    L13:
        int r1 = r7.length();
        int r2 = ((this.count + r1) + 4) + r0;
        if (r2 > this.buf.length) goto L16;
    L20:
        int r3 = this.count;
        this.count = r2;
        char[] r4 = this.buf;
        r4[r3] = r6;
        int r9 = (r3 + r1) + 1;
        r4[r3 + 1] = this.keySeperator;
        r7.getChars(0, r1, r4, r3 + 2);
        char[] r10 = this.buf;
        r10[r9 + 1] = this.keySeperator;
        r10[r9 + 2] = ':';
        IOUtils.getChars(r8, this.count, r10);
        return;
    L16:
        if (this.writer == null) goto L19;
        write(r6);
        writeFieldName(r7);
        writeLong(r8);
        return;
    L19:
        expandCapacity(r2);
        goto L20
    L12:
        r0 = IOUtils.stringSize(r8);
        goto L13
    }

    public void writeFieldValue(char r2, String r3, Enum<?> r4) {
        if (r4 != null) goto L6;
        write(r2);
        writeFieldName(r3);
        writeNull();
        return;
    L6:
        if (this.writeEnumUsingName == false) goto L11;
        if (this.writeEnumUsingToString == true) goto L11;
        String r5 = r4.name();
    L13:
        writeEnumFieldValue(r2, r3, r5);
        return;
    L11:
        if (this.writeEnumUsingToString == false) goto L14;
        r5 = r4.toString();
        goto L13
    L14:
        writeFieldValue(r2, r3, r4.ordinal());
    }

    public void writeFieldValue(char r2, String r3, String r4) {
        if (this.quoteFieldNames == true) goto L5;
        write(r2);
        writeFieldName(r3);
        if (r4 != null) goto L16;
    L15:
        writeNull();
        return;
    L16:
        writeString(r4);
        return;
    L5:
        if (this.useSingleQuotes == false) goto L10;
        write(r2);
        writeFieldName(r3);
        if (r4 != null) goto L16;
    L10:
        if (isEnabled(SerializerFeature.BrowserCompatible) == false) goto L12;
        write(r2);
        writeStringWithDoubleQuote(r3, ':');
        writeStringWithDoubleQuote(r4, 0);
        return;
    L12:
        writeFieldValueStringWithDoubleQuoteCheck(r2, r3, r4);
    }

    public void writeFieldValue(char r1, String r2, BigDecimal r3) {
        write(r1);
        writeFieldName(r2);
        if (r3 != null) goto L5;
        writeNull();
        return;
    L5:
        int r4 = r3.scale();
        if (isEnabled(SerializerFeature.WriteBigDecimalAsPlain) == true) goto L8;
    L12:
        String r5 = r3.toString();
    L13:
        write(r5);
        return;
    L8:
        if (r4 < (-100)) goto L12;
        if (r4 >= 100) goto L12;
        r5 = r3.toPlainString();
        goto L13
    }

    public void writeFieldValue(char r7, String r8, boolean r9) {
        if (this.quoteFieldNames == true) goto L8;
        write(r7);
        writeFieldName(r8);
    L5:
        write(r9);
        return;
    L8:
        if (r9 == false) goto L10;
        int r2 = 4;
    L11:
        int r3 = r8.length();
        int r4 = ((this.count + r3) + 4) + r2;
        if (r4 > this.buf.length) goto L14;
    L17:
        int r0 = this.count;
        this.count = r4;
        char[] r5 = this.buf;
        r5[r0] = r7;
        int r10 = (r0 + r3) + 1;
        r5[r0 + 1] = this.keySeperator;
        r8.getChars(0, r3, r5, r0 + 2);
        char[] r11 = this.buf;
        r11[r10 + 1] = this.keySeperator;
        if (r9 == false) goto L20;
        System.arraycopy(VALUE_TRUE, 0, r11, r10 + 2, 5);
        return;
    L20:
        System.arraycopy(VALUE_FALSE, 0, r11, r10 + 2, 6);
        return;
    L14:
        if (this.writer == null) goto L16;
        write(r7);
        writeString(r8);
        write(58);
        goto L5
    L16:
        expandCapacity(r4);
        goto L17
    L10:
        r2 = 5;
        goto L11
    }

    public void writeFieldValueStringWithDoubleQuote(char r10, String r11, String r12) {
        int r0 = r11.length();
        int r1 = this.count;
        int r2 = r12.length();
        int r3 = r1 + ((r0 + r2) + 6);
        if (r3 > this.buf.length) goto L5;
    L9:
        char[] r4 = this.buf;
        int r6 = this.count;
        r4[r6] = r10;
        int r13 = r6 + 2;
        int r7 = r13 + r0;
        r4[r6 + 1] = '\"';
        r11.getChars(0, r0, r4, r13);
        this.count = r3;
        char[] r14 = this.buf;
        r14[r7] = '\"';
        int r8 = r7 + 1;
        int r15 = r8 + 1;
        r14[r8] = ':';
        r14[r15] = '\"';
        r12.getChars(0, r2, r14, r15 + 1);
        this.buf[this.count - 1] = '\"';
        return;
    L5:
        if (this.writer == null) goto L8;
        write(r10);
        writeStringWithDoubleQuote(r11, ':');
        writeStringWithDoubleQuote(r12, 0);
        return;
    L8:
        expandCapacity(r3);
        goto L9
    }

    public void writeFieldValueStringWithDoubleQuoteCheck(char r21, String r22, String r23) {
        int r3 = r22.length();
        int r4 = this.count;
        if (r23 != null) goto L5;
        int r5 = r4 + (r3 + 8);
        int r6 = 4;
    L7:
        if (r5 > this.buf.length) goto L9;
    L13:
        char[] r7 = this.buf;
        int r10 = this.count;
        r7[r10] = r21;
        int r11 = r10 + 2;
        int r12 = r11 + r3;
        r7[r10 + 1] = '\"';
        r22.getChars(0, r3, r7, r11);
        this.count = r5;
        char[] r1 = this.buf;
        r1[r12] = '\"';
        int r13 = r12 + 1;
        int r8 = r13 + 1;
        r1[r13] = ':';
        if (r23 != null) goto L17;
        int r2 = r8 + 1;
        r1[r8] = 'n';
        int r9 = r2 + 1;
        r1[r2] = 'u';
        r1[r9] = 'l';
        r1[r9 + 1] = 'l';
        return;
    L17:
        int r14 = r8 + 1;
        r1[r8] = '\"';
        int r15 = r14 + r6;
        r23.getChars(0, r6, r1, r14);
        int r16 = -1;
        int r17 = r14;
        int r18 = 0;
        char r19 = 0;
        int r110 = -1;
        int r111 = -1;
    L19:
        if (r17 >= r15) goto L59;
        char r20 = this.buf[r17];
        if (r20 < ']') goto L34;
        if (r20 < 127) goto L58;
        if (r20 == 8232) goto L28;
        if (r20 == 8233) goto L28;
        if (r20 >= 160) goto L58;
    L28:
        if (r110 != r16) goto L30;
        r110 = r17;
    L30:
        r18 = r18 + 1;
        r5 = r5 + 4;
    L31:
        r111 = r17;
    L32:
        r19 = r20;
    L58:
        r17 = r17 + 1;
        goto L19
    L34:
        if (r20 < '@') goto L36;
    L37:
        if (r20 != '\\') goto L39;
    L38:
        boolean r24 = true;
    L40:
        if (r24 == false) goto L57;
        r18 = r18 + 1;
        if (r20 != '(') goto L44;
    L53:
        r5 = r5 + 4;
    L54:
        r16 = -1;
        if (r110 != (-1)) goto L31;
        r110 = r17;
        r111 = r110;
        goto L32
    L44:
        if (r20 == ')') goto L53;
        if (r20 == '<') goto L53;
        if (r20 == '>') goto L53;
        byte[] r25 = IOUtils.specicalFlags_doubleQuotes;
        if (r20 >= r25.length) goto L54;
        if (r25[r20] != 4) goto L54;
    L57:
        r16 = -1;
        goto L58
    L39:
        r24 = false;
        goto L40
    L36:
        if ((this.sepcialBits & (1 << r20)) != 0) goto L38;
    L59:
        if (r18 <= 0) goto L123;
        int r26 = r5 + r18;
        if (r26 <= this.buf.length) goto L63;
        expandCapacity(r26);
    L63:
        this.count = r26;
        if (r18 == 1) goto L66;
        if (r18 <= 1) goto L123;
        int r27 = r110 - r14;
    L89:
        if (r27 >= r23.length()) goto L123;
        char r28 = r23.charAt(r27);
        if (this.browserSecure == false) goto L102;
        if (r28 == '(') goto L100;
        if (r28 == ')') goto L100;
        if (r28 == '<') goto L100;
        if (r28 != '>') goto L102;
    L100:
        char[] r112 = this.buf;
        int r113 = r110 + 1;
        r112[r110] = '\\';
        int r114 = r113 + 1;
        r112[r113] = 'u';
        int r115 = r114 + 1;
        char[] r116 = IOUtils.DIGITS;
        r112[r114] = r116[(r28 >>> '\f') & 15];
        int r117 = r115 + 1;
        r112[r115] = r116[(r28 >>> '\b') & 15];
        int r118 = r117 + 1;
        r112[r117] = r116[(r28 >>> 4) & 15];
        r110 = r118 + 1;
        r112[r118] = r116[r28 & 15];
    L122:
        r27 = r27 + 1;
    L102:
        byte[] r119 = IOUtils.specicalFlags_doubleQuotes;
        if (r28 >= r119.length) goto L107;
        if (r119[r28] == 0) goto L107;
    L110:
        char[] r120 = this.buf;
        int r121 = r110 + 1;
        r120[r110] = '\\';
        if (r119[r28] != 4) goto L113;
        int r122 = r121 + 1;
        r120[r121] = 'u';
        int r123 = r122 + 1;
        char[] r124 = IOUtils.DIGITS;
        r120[r122] = r124[(r28 >>> '\f') & 15];
        int r125 = r123 + 1;
        r120[r123] = r124[(r28 >>> '\b') & 15];
        int r126 = r125 + 1;
        r120[r125] = r124[(r28 >>> 4) & 15];
        int r127 = r126 + 1;
        r120[r126] = r124[r28 & 15];
    L114:
        r110 = r127;
        goto L122
    L113:
        r127 = r121 + 1;
        r120[r121] = IOUtils.replaceChars[r28];
    L107:
        if (r28 != '/') goto L117;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L110;
    L117:
        if (r28 == 8232) goto L121;
        if (r28 == 8233) goto L121;
        this.buf[r110] = r28;
        r110 = r110 + 1;
    L121:
        char[] r128 = this.buf;
        int r129 = r110 + 1;
        r128[r110] = '\\';
        int r130 = r129 + 1;
        r128[r129] = 'u';
        int r131 = r130 + 1;
        char[] r132 = IOUtils.DIGITS;
        r128[r130] = r132[(r28 >>> '\f') & 15];
        int r133 = r131 + 1;
        r128[r131] = r132[(r28 >>> '\b') & 15];
        int r134 = r133 + 1;
        r128[r133] = r132[(r28 >>> 4) & 15];
        r110 = r134 + 1;
        r128[r134] = r132[r28 & 15];
        goto L122
    L66:
        if (r19 != 8232) goto L68;
        int r29 = r111 + 1;
        char[] r30 = this.buf;
        System.arraycopy(r30, r29, r30, r111 + 6, (r15 - r111) - 1);
        char[] r31 = this.buf;
        r31[r111] = '\\';
        r31[r29] = 'u';
        int r32 = r29 + 1;
        r31[r32] = '2';
        int r33 = r32 + 1;
        r31[r33] = '0';
        int r34 = r33 + 1;
        r31[r34] = '2';
        r31[r34 + 1] = '8';
        goto L123
    L68:
        if (r19 != 8233) goto L71;
        int r35 = r111 + 1;
        char[] r36 = this.buf;
        System.arraycopy(r36, r35, r36, r111 + 6, (r15 - r111) - 1);
        char[] r37 = this.buf;
        r37[r111] = '\\';
        r37[r35] = 'u';
        int r38 = r35 + 1;
        r37[r38] = '2';
        int r39 = r38 + 1;
        r37[r39] = '0';
        int r40 = r39 + 1;
        r37[r40] = '2';
        r37[r40 + 1] = '9';
        goto L123
    L71:
        if (r19 != '(') goto L73;
    L85:
        int r41 = r111 + 1;
        char[] r42 = this.buf;
        System.arraycopy(r42, r41, r42, r111 + 6, (r15 - r111) - 1);
        char[] r43 = this.buf;
        r43[r111] = '\\';
        int r44 = r41 + 1;
        r43[r41] = 'u';
        int r45 = r44 + 1;
        char[] r46 = IOUtils.DIGITS;
        r43[r44] = r46[(r19 >>> '\f') & 15];
        int r47 = r45 + 1;
        r43[r45] = r46[(r19 >>> '\b') & 15];
        r43[r47] = r46[(r19 >>> 4) & 15];
        r43[r47 + 1] = r46[r19 & 15];
        goto L123
    L73:
        if (r19 == ')') goto L85;
        if (r19 == '<') goto L85;
        if (r19 == '>') goto L85;
        byte[] r48 = IOUtils.specicalFlags_doubleQuotes;
        if (r19 < r48.length) goto L82;
    L84:
        int r49 = r111 + 1;
        char[] r50 = this.buf;
        System.arraycopy(r50, r49, r50, r111 + 2, (r15 - r111) - 1);
        char[] r51 = this.buf;
        r51[r111] = '\\';
        r51[r49] = IOUtils.replaceChars[r19];
        goto L123
    L82:
        if (r48[r19] != 4) goto L84;
        int r52 = r111 + 1;
        char[] r53 = this.buf;
        System.arraycopy(r53, r52, r53, r111 + 6, (r15 - r111) - 1);
        char[] r54 = this.buf;
        r54[r111] = '\\';
        int r55 = r52 + 1;
        r54[r52] = 'u';
        int r56 = r55 + 1;
        char[] r57 = IOUtils.DIGITS;
        r54[r55] = r57[(r19 >>> '\f') & 15];
        int r58 = r56 + 1;
        r54[r56] = r57[(r19 >>> '\b') & 15];
        r54[r58] = r57[(r19 >>> 4) & 15];
        r54[r58 + 1] = r57[r19 & 15];
    L123:
        this.buf[this.count - 1] = '\"';
        return;
    L9:
        if (this.writer == null) goto L12;
        write(r21);
        writeStringWithDoubleQuote(r22, ':');
        writeStringWithDoubleQuote(r23, 0);
        return;
    L12:
        expandCapacity(r5);
        goto L13
    L5:
        r6 = r23.length();
        r5 = r4 + ((r3 + r6) + 6);
        goto L7
    }

    public void writeFloat(float r4, boolean r5) {
        if (r4 == r4) goto L5;
    L25:
        writeNull();
        return;
    L5:
        if (r4 == Float.POSITIVE_INFINITY) goto L25;
        if (r4 == Float.NEGATIVE_INFINITY) goto L25;
        int r0 = this.count + 15;
        if (r0 > this.buf.length) goto L12;
    L20:
        this.count += RyuFloat.toString(r4, this.buf, this.count);
        if (r5 == true) goto L23;
        return;
    L23:
        if (isEnabled(SerializerFeature.WriteClassName) == false) goto L30;
        write(70);
        return;
    L30:
        return;
    L12:
        if (this.writer != null) goto L14;
        expandCapacity(r0);
        goto L20
    L14:
        String r6 = RyuFloat.toString(r4);
        write(r6, 0, r6.length());
        if (r5 == true) goto L17;
        return;
    L17:
        if (isEnabled(SerializerFeature.WriteClassName) == false) goto L28;
        write(70);
        return;
    }

    public void writeHex(byte[] r12) {
        int r0 = (this.count + (r12.length * 2)) + 3;
        if (r0 <= this.buf.length) goto L5;
        expandCapacity(r0);
    L5:
        char[] r1 = this.buf;
        int r2 = this.count;
        int r3 = r2 + 1;
        r1[r2] = 'x';
        this.count = r3 + 1;
        r1[r3] = '\'';
        int r4 = 0;
    L7:
        if (r4 >= r12.length) goto L17;
        int r5 = r12[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r5 >> 4;
        int r7 = r5 & 15;
        char[] r8 = this.buf;
        int r9 = this.count;
        int r10 = r9 + 1;
        this.count = r10;
        int r11 = 48;
        if (r6 >= 10) goto L11;
        int r13 = 48;
    L12:
        r8[r9] = (char) (r6 + r13);
        this.count = r10 + 1;
        if (r7 < 10) goto L16;
        r11 = 55;
    L16:
        r8[r10] = (char) (r7 + r11);
        r4 = r4 + 1;
        goto L7
    L11:
        r13 = 55;
        goto L12
    L17:
        char[] r14 = this.buf;
        int r15 = this.count;
        this.count = r15 + 1;
        r14[r15] = '\'';
    }

    public void writeInt(int r4) {
        if (r4 != Integer.MIN_VALUE) goto L6;
        write("-2147483648");
        return;
    L6:
        if (r4 >= 0) goto L8;
        int r0 = IOUtils.stringSize(-r4) + 1;
    L9:
        int r1 = this.count + r0;
        if (r1 > this.buf.length) goto L12;
    L16:
        IOUtils.getChars(r4, r1, this.buf);
        this.count = r1;
        return;
    L12:
        if (this.writer != null) goto L14;
        expandCapacity(r1);
        goto L16
    L14:
        char[] r2 = new char[r0];
        IOUtils.getChars(r4, r0, r2);
        write(r2, 0, r0);
        return;
    L8:
        r0 = IOUtils.stringSize(r4);
        goto L9
    }

    public void writeLong(long r7) {
        if (isEnabled(SerializerFeature.BrowserCompatible) == true) goto L5;
    L11:
        boolean r0 = false;
    L13:
        if (r7 != Long.MIN_VALUE) goto L20;
        if (r0 == false) goto L16;
        String r8 = "\"-9223372036854775808\"";
    L17:
        write(r8);
        return;
    L16:
        r8 = "-9223372036854775808";
        goto L17
    L20:
        if (r7 >= 0) goto L22;
        int r3 = IOUtils.stringSize(-r7) + 1;
    L23:
        int r1 = this.count + r3;
        if (r0 == false) goto L27;
        r1 = r1 + 2;
    L27:
        if (r1 > this.buf.length) goto L29;
    L36:
        if (r0 == false) goto L38;
        char[] r2 = this.buf;
        r2[this.count] = '\"';
        int r4 = r1 - 1;
        IOUtils.getChars(r7, r4, r2);
        this.buf[r4] = '\"';
    L39:
        this.count = r1;
        return;
    L38:
        IOUtils.getChars(r7, r1, this.buf);
        goto L39
    L29:
        if (this.writer != null) goto L31;
        expandCapacity(r1);
        goto L36
    L31:
        char[] r5 = new char[r3];
        IOUtils.getChars(r7, r3, r5);
        if (r0 == false) goto L34;
        write(34);
        write(r5, 0, r3);
        write(34);
        return;
    L34:
        write(r5, 0, r3);
        return;
    L22:
        r3 = IOUtils.stringSize(r7);
        goto L23
    L5:
        if (isEnabled(SerializerFeature.WriteClassName) == true) goto L11;
        if (r7 <= 9007199254740991L) goto L9;
    L10:
        r0 = true;
        goto L13
    L9:
        if (r7 >= (-9007199254740991L)) goto L11;
        goto L10
    }

    public void writeLongAndChar(long r1, char r3) {
        writeLong(r1);
        write(r3);
    }

    public void writeNull() {
        write("null");
    }

    public void writeNull(int r3, int r4) {
        if ((r3 & r4) == 0) goto L5;
    L8:
        int r0 = SerializerFeature.WriteMapNullValue.mask;
        if ((r3 & r0) == 0) goto L15;
        if (((r3 & (~r0)) & SerializerFeature.WRITE_MAP_NULL_FEATURES) != 0) goto L15;
        writeNull();
        return;
    L15:
        if (r4 != SerializerFeature.WriteNullListAsEmpty.mask) goto L19;
        String r5 = "[]";
    L17:
        write(r5);
        return;
    L19:
        if (r4 != SerializerFeature.WriteNullStringAsEmpty.mask) goto L22;
        writeString("");
        return;
    L22:
        if (r4 != SerializerFeature.WriteNullBooleanAsFalse.mask) goto L25;
        r5 = "false";
        goto L17
    L25:
        if (r4 != SerializerFeature.WriteNullNumberAsZero.mask) goto L27;
        write(48);
        return;
    L27:
        writeNull();
        return;
    L5:
        if ((this.features & r4) != 0) goto L8;
        writeNull();
    }

    public void writeNull(SerializerFeature r2) {
        writeNull(0, r2.mask);
    }

    public void writeString(String r2) {
        if (this.useSingleQuotes == false) goto L5;
        writeStringWithSingleQuote(r2);
        return;
    L5:
        writeStringWithDoubleQuote(r2, 0);
    }

    public void writeString(String r2, char r3) {
        if (this.useSingleQuotes == false) goto L5;
        writeStringWithSingleQuote(r2);
        write(r3);
        return;
    L5:
        writeStringWithDoubleQuote(r2, r3);
    }

    public void writeString(char[] r2) {
        if (this.useSingleQuotes == false) goto L5;
        writeStringWithSingleQuote(r2);
        return;
    L5:
        writeStringWithDoubleQuote(new String(r2), 0);
    }

    public void writeStringWithDoubleQuote(String r23, char r24) {
        if (r23 != null) goto L8;
        writeNull();
        if (r24 == 0) goto L261;
        write(r24);
        return;
    L261:
        return;
    L8:
        int r3 = r23.length();
        int r4 = (this.count + r3) + 2;
        if (r24 == 0) goto L11;
        r4 = r4 + 1;
    L11:
        char r6 = '>';
        if (r4 > this.buf.length) goto L14;
    L66:
        int r5 = this.count;
        int r7 = r5 + 1;
        int r8 = r7 + r3;
        char[] r9 = this.buf;
        r9[r5] = '\"';
        r23.getChars(0, r3, r9, r7);
        this.count = r4;
        int r10 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible) == false) goto L130;
        int r1 = r7;
    L69:
        if (r1 >= r8) goto L95;
        char r11 = this.buf[r1];
        if (r11 != '\"') goto L73;
    L91:
        r4 = r4 + 1;
    L92:
        r10 = r1;
    L93:
        r1 = r1 + 1;
        goto L69
    L73:
        if (r11 == '/') goto L91;
        if (r11 == '\\') goto L91;
        if (r11 == '\b') goto L91;
        if (r11 == '\f') goto L91;
        if (r11 == '\n') goto L91;
        if (r11 == '\r') goto L91;
        if (r11 == '\t') goto L91;
        if (r11 >= ' ') goto L89;
    L90:
        r4 = r4 + 5;
        goto L92
    L89:
        if (r11 < 127) goto L93;
    L95:
        if (r4 <= this.buf.length) goto L97;
        expandCapacity(r4);
    L97:
        this.count = r4;
    L98:
        char[] r2 = this.buf;
        if (r10 < r7) goto L126;
        char r12 = r2[r10];
        if (r12 == '\b') goto L123;
        if (r12 == '\f') goto L123;
        if (r12 == '\n') goto L123;
        if (r12 == '\r') goto L123;
        if (r12 == '\t') goto L123;
        if (r12 != '\"') goto L112;
    L122:
        int r13 = r10 + 1;
        System.arraycopy(r2, r13, r2, r10 + 2, (r8 - r10) - 1);
        char[] r14 = this.buf;
        r14[r10] = '\\';
        r14[r13] = r12;
    L124:
        r8 = r8 + 1;
    L125:
        r10 = r10 - 1;
        goto L98
    L112:
        if (r12 == '/') goto L122;
        if (r12 == '\\') goto L122;
        if (r12 >= ' ') goto L120;
        int r15 = r10 + 1;
        System.arraycopy(r2, r15, r2, r10 + 6, (r8 - r10) - 1);
        char[] r16 = this.buf;
        r16[r10] = '\\';
        r16[r15] = 'u';
        r16[r10 + 2] = '0';
        r16[r10 + 3] = '0';
        char[] r17 = IOUtils.ASCII_CHARS;
        int r18 = r12 * 2;
        r16[r10 + 4] = r17[r18];
        r16[r10 + 5] = r17[r18 + 1];
    L118:
        r8 = r8 + 5;
        goto L125
    L120:
        if (r12 < 127) goto L125;
        int r19 = r10 + 1;
        System.arraycopy(r2, r19, r2, r10 + 6, (r8 - r10) - 1);
        char[] r20 = this.buf;
        r20[r10] = '\\';
        r20[r19] = 'u';
        char[] r21 = IOUtils.DIGITS;
        r20[r10 + 2] = r21[(r12 >>> '\f') & 15];
        r20[r10 + 3] = r21[(r12 >>> '\b') & 15];
        r20[r10 + 4] = r21[(r12 >>> 4) & 15];
        r20[r10 + 5] = r21[r12 & 15];
    L123:
        int r22 = r10 + 1;
        System.arraycopy(r2, r22, r2, r10 + 2, (r8 - r10) - 1);
        char[] r25 = this.buf;
        r25[r10] = '\\';
        r25[r22] = IOUtils.replaceChars[r12];
        goto L124
    L126:
        if (r24 == 0) goto L128;
        int r26 = this.count;
        r2[r26 - 2] = '\"';
        r2[r26 - 1] = r24;
        return;
    L128:
        r2[this.count - 1] = '\"';
        return;
    L130:
        int r27 = r7;
        int r28 = -1;
        int r110 = 0;
        char r111 = 0;
        int r112 = -1;
    L132:
        if (r27 >= r8) goto L173;
        char r113 = this.buf[r27];
        if (r113 < ']') goto L148;
        if (r113 < 127) goto L172;
        if (r113 != 8232) goto L139;
    L142:
        if (r28 != r10) goto L144;
        r28 = r27;
    L144:
        r110 = r110 + 1;
        r4 = r4 + 4;
    L145:
        r112 = r27;
    L146:
        r111 = r113;
        goto L172
    L139:
        if (r113 == 8233) goto L142;
        if (r113 < 160) goto L142;
    L172:
        r27 = r27 + 1;
        goto L132
    L148:
        if (r113 < '@') goto L150;
    L151:
        if (r113 != '\\') goto L153;
    L152:
        boolean r29 = true;
    L154:
        if (r29 == false) goto L171;
        r110 = r110 + 1;
        if (r113 != '(') goto L158;
    L167:
        r4 = r4 + 4;
    L168:
        r10 = -1;
        if (r28 != (-1)) goto L145;
        r28 = r27;
        r112 = r28;
        goto L146
    L158:
        if (r113 == ')') goto L167;
        if (r113 == '<') goto L167;
        if (r113 == '>') goto L167;
        byte[] r30 = IOUtils.specicalFlags_doubleQuotes;
        if (r113 >= r30.length) goto L168;
        if (r30[r113] != 4) goto L168;
    L171:
        r10 = -1;
        goto L172
    L153:
        r29 = false;
        goto L154
    L150:
        if ((this.sepcialBits & (1 << r113)) != 0) goto L152;
    L173:
        if (r110 <= 0) goto L241;
        int r31 = r4 + r110;
        if (r31 <= this.buf.length) goto L177;
        expandCapacity(r31);
    L177:
        this.count = r31;
        if (r110 != 1) goto L202;
        if (r111 != 8232) goto L183;
        int r32 = r112 + 1;
        char[] r33 = this.buf;
        System.arraycopy(r33, r32, r33, r112 + 6, (r8 - r112) - 1);
        char[] r34 = this.buf;
        r34[r112] = '\\';
        r34[r32] = 'u';
        int r35 = r32 + 1;
        r34[r35] = '2';
        int r36 = r35 + 1;
        r34[r36] = '0';
        int r37 = r36 + 1;
        r34[r37] = '2';
        r34[r37 + 1] = '8';
        goto L241
    L183:
        if (r111 != 8233) goto L186;
        int r38 = r112 + 1;
        char[] r39 = this.buf;
        System.arraycopy(r39, r38, r39, r112 + 6, (r8 - r112) - 1);
        char[] r40 = this.buf;
        r40[r112] = '\\';
        r40[r38] = 'u';
        int r41 = r38 + 1;
        r40[r41] = '2';
        int r42 = r41 + 1;
        r40[r42] = '0';
        int r43 = r42 + 1;
        r40[r43] = '2';
        r40[r43 + 1] = '9';
        goto L241
    L186:
        if (r111 != '(') goto L188;
    L200:
        int r44 = r112 + 1;
        char[] r45 = this.buf;
        System.arraycopy(r45, r44, r45, r112 + 6, (r8 - r112) - 1);
        char[] r46 = this.buf;
        r46[r112] = '\\';
        r46[r44] = 'u';
        int r47 = r44 + 1;
        char[] r48 = IOUtils.DIGITS;
        r46[r47] = r48[(r111 >>> '\f') & 15];
        int r49 = r47 + 1;
        r46[r49] = r48[(r111 >>> '\b') & 15];
        int r50 = r49 + 1;
        r46[r50] = r48[(r111 >>> 4) & 15];
        r46[r50 + 1] = r48[r111 & 15];
        goto L241
    L188:
        if (r111 == ')') goto L200;
        if (r111 == '<') goto L200;
        if (r111 == '>') goto L200;
        byte[] r51 = IOUtils.specicalFlags_doubleQuotes;
        if (r111 < r51.length) goto L197;
    L199:
        int r52 = r112 + 1;
        char[] r53 = this.buf;
        System.arraycopy(r53, r52, r53, r112 + 2, (r8 - r112) - 1);
        char[] r54 = this.buf;
        r54[r112] = '\\';
        r54[r52] = IOUtils.replaceChars[r111];
        goto L241
    L197:
        if (r51[r111] != 4) goto L199;
        int r55 = r112 + 1;
        char[] r56 = this.buf;
        System.arraycopy(r56, r55, r56, r112 + 6, (r8 - r112) - 1);
        char[] r57 = this.buf;
        r57[r112] = '\\';
        int r58 = r55 + 1;
        r57[r55] = 'u';
        int r59 = r58 + 1;
        char[] r60 = IOUtils.DIGITS;
        r57[r58] = r60[(r111 >>> '\f') & 15];
        int r61 = r59 + 1;
        r57[r59] = r60[(r111 >>> '\b') & 15];
        r57[r61] = r60[(r111 >>> 4) & 15];
        r57[r61 + 1] = r60[r111 & 15];
        goto L241
    L202:
        if (r110 <= 1) goto L241;
        int r62 = r28 - r7;
    L205:
        if (r62 >= r23.length()) goto L241;
        char r63 = r23.charAt(r62);
        if (this.browserSecure == false) goto L219;
        if (r63 == '(') goto L216;
        if (r63 == ')') goto L216;
        if (r63 == '<') goto L216;
        if (r63 != '>') goto L219;
    L216:
        char[] r114 = this.buf;
        int r115 = r28 + 1;
        r114[r28] = '\\';
        int r64 = r115 + 1;
        r114[r115] = 'u';
        int r116 = r64 + 1;
        char[] r117 = IOUtils.DIGITS;
        r114[r64] = r117[(r63 >>> '\f') & 15];
        int r65 = r116 + 1;
        r114[r116] = r117[(r63 >>> '\b') & 15];
        int r118 = r65 + 1;
        r114[r65] = r117[(r63 >>> 4) & 15];
        r28 = r118 + 1;
        r114[r118] = r117[r63 & 15];
    L240:
        r62 = r62 + 1;
    L219:
        byte[] r119 = IOUtils.specicalFlags_doubleQuotes;
        if (r63 >= r119.length) goto L226;
        if (r119[r63] == 0) goto L226;
    L229:
        char[] r120 = this.buf;
        int r121 = r28 + 1;
        r120[r28] = '\\';
        if (r119[r63] != 4) goto L232;
        int r66 = r121 + 1;
        r120[r121] = 'u';
        int r122 = r66 + 1;
        char[] r123 = IOUtils.DIGITS;
        r120[r66] = r123[(r63 >>> '\f') & 15];
        int r67 = r122 + 1;
        r120[r122] = r123[(r63 >>> '\b') & 15];
        int r124 = r67 + 1;
        r120[r67] = r123[(r63 >>> 4) & 15];
        r28 = r124 + 1;
        r120[r124] = r123[r63 & 15];
        goto L240
    L232:
        r28 = r121 + 1;
        r120[r121] = IOUtils.replaceChars[r63];
    L226:
        if (r63 != '/') goto L234;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L229;
    L234:
        if (r63 != 8232) goto L236;
    L239:
        char[] r125 = this.buf;
        int r126 = r28 + 1;
        r125[r28] = '\\';
        int r68 = r126 + 1;
        r125[r126] = 'u';
        int r127 = r68 + 1;
        char[] r128 = IOUtils.DIGITS;
        r125[r68] = r128[(r63 >>> '\f') & 15];
        int r69 = r127 + 1;
        r125[r127] = r128[(r63 >>> '\b') & 15];
        int r129 = r69 + 1;
        r125[r69] = r128[(r63 >>> 4) & 15];
        r28 = r129 + 1;
        r125[r129] = r128[r63 & 15];
        goto L240
    L236:
        if (r63 == 8233) goto L239;
        this.buf[r28] = r63;
        r28 = r28 + 1;
    L241:
        if (r24 == 0) goto L243;
        char[] r70 = this.buf;
        int r71 = this.count;
        r70[r71 - 2] = '\"';
        r70[r71 - 1] = r24;
        return;
    L243:
        this.buf[this.count - 1] = '\"';
        return;
    L14:
        if (this.writer == null) goto L65;
        write(34);
        int r72 = 0;
    L17:
        if (r72 >= r23.length()) goto L61;
        char r73 = r23.charAt(r72);
        if (isEnabled(SerializerFeature.BrowserSecure) == false) goto L27;
        if (r73 == '(') goto L24;
        if (r73 == ')') goto L24;
        if (r73 == '<') goto L24;
        if (r73 != r6) goto L27;
    L24:
        write(92);
        write(117);
        char[] r74 = IOUtils.DIGITS;
        write(r74[(r73 >>> '\f') & 15]);
        write(r74[(r73 >>> '\b') & 15]);
        write(r74[(r73 >>> 4) & 15]);
        r73 = r74[r73 & 15];
    L25:
        write(r73);
        r72 = r72 + 1;
        r6 = '>';
    L27:
        if (isEnabled(SerializerFeature.BrowserCompatible) == false) goto L48;
        if (r73 == '\b') goto L47;
        if (r73 == '\f') goto L47;
        if (r73 == '\n') goto L47;
        if (r73 == '\r') goto L47;
        if (r73 == '\t') goto L47;
        if (r73 == '\"') goto L47;
        if (r73 == '/') goto L47;
        if (r73 == '\\') goto L47;
        if (r73 >= ' ') goto L45;
        write(92);
        write(117);
        write(48);
        write(48);
        char[] r75 = IOUtils.ASCII_CHARS;
        int r76 = r73 * 2;
        write(r75[r76]);
        r73 = r75[r76 + 1];
        goto L25
    L45:
        if (r73 < 127) goto L25;
        write(92);
        write(117);
        char[] r77 = IOUtils.DIGITS;
        write(r77[(r73 >>> '\f') & 15]);
        write(r77[(r73 >>> '\b') & 15]);
        write(r77[(r73 >>> 4) & 15]);
        r73 = r77[r73 & 15];
    L47:
        write(92);
        r73 = IOUtils.replaceChars[r73];
        goto L25
    L48:
        byte[] r78 = IOUtils.specicalFlags_doubleQuotes;
        if (r73 >= r78.length) goto L53;
        if (r78[r73] == 0) goto L53;
    L56:
        write(92);
        if (r78[r73] != 4) goto L59;
        write(117);
        char[] r79 = IOUtils.DIGITS;
        write(r79[(r73 >>> '\f') & 15]);
        write(r79[(r73 >>> '\b') & 15]);
        write(r79[(r73 >>> 4) & 15]);
        r73 = r79[r73 & 15];
        goto L25
    L59:
        r73 = IOUtils.replaceChars[r73];
    L53:
        if (r73 != '/') goto L25;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == false) goto L25;
    L61:
        write(34);
        if (r24 == 0) goto L262;
        write(r24);
        return;
    L262:
        return;
    L65:
        expandCapacity(r4);
        goto L66
    }

    public void writeStringWithDoubleQuote(char[] r24, char r25) {
        if (r24 != null) goto L8;
        writeNull();
        if (r25 == 0) goto L261;
        write(r25);
        return;
    L261:
        return;
    L8:
        int r3 = r24.length;
        int r4 = (this.count + r3) + 2;
        if (r25 == 0) goto L11;
        r4 = r4 + 1;
    L11:
        char r6 = '>';
        if (r4 > this.buf.length) goto L14;
    L66:
        int r5 = this.count;
        int r7 = r5 + 1;
        int r8 = r3 + r7;
        char[] r9 = this.buf;
        r9[r5] = '\"';
        System.arraycopy(r24, 0, r9, r7, r24.length);
        this.count = r4;
        int r10 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible) == false) goto L130;
        int r1 = r7;
    L69:
        if (r1 >= r8) goto L95;
        char r11 = this.buf[r1];
        if (r11 != '\"') goto L73;
    L91:
        r4 = r4 + 1;
    L92:
        r10 = r1;
    L93:
        r1 = r1 + 1;
        goto L69
    L73:
        if (r11 == '/') goto L91;
        if (r11 == '\\') goto L91;
        if (r11 == '\b') goto L91;
        if (r11 == '\f') goto L91;
        if (r11 == '\n') goto L91;
        if (r11 == '\r') goto L91;
        if (r11 == '\t') goto L91;
        if (r11 >= ' ') goto L89;
    L90:
        r4 = r4 + 5;
        goto L92
    L89:
        if (r11 < 127) goto L93;
    L95:
        if (r4 <= this.buf.length) goto L97;
        expandCapacity(r4);
    L97:
        this.count = r4;
    L98:
        char[] r2 = this.buf;
        if (r10 < r7) goto L126;
        char r12 = r2[r10];
        if (r12 == '\b') goto L123;
        if (r12 == '\f') goto L123;
        if (r12 == '\n') goto L123;
        if (r12 == '\r') goto L123;
        if (r12 == '\t') goto L123;
        if (r12 != '\"') goto L112;
    L122:
        int r13 = r10 + 1;
        System.arraycopy(r2, r13, r2, r10 + 2, (r8 - r10) - 1);
        char[] r14 = this.buf;
        r14[r10] = '\\';
        r14[r13] = r12;
    L124:
        r8 = r8 + 1;
    L125:
        r10 = r10 - 1;
        goto L98
    L112:
        if (r12 == '/') goto L122;
        if (r12 == '\\') goto L122;
        if (r12 >= ' ') goto L120;
        int r15 = r10 + 1;
        System.arraycopy(r2, r15, r2, r10 + 6, (r8 - r10) - 1);
        char[] r16 = this.buf;
        r16[r10] = '\\';
        r16[r15] = 'u';
        r16[r10 + 2] = '0';
        r16[r10 + 3] = '0';
        char[] r17 = IOUtils.ASCII_CHARS;
        int r18 = r12 * 2;
        r16[r10 + 4] = r17[r18];
        r16[r10 + 5] = r17[r18 + 1];
    L118:
        r8 = r8 + 5;
        goto L125
    L120:
        if (r12 < 127) goto L125;
        int r19 = r10 + 1;
        System.arraycopy(r2, r19, r2, r10 + 6, (r8 - r10) - 1);
        char[] r20 = this.buf;
        r20[r10] = '\\';
        r20[r19] = 'u';
        char[] r21 = IOUtils.DIGITS;
        r20[r10 + 2] = r21[(r12 >>> '\f') & 15];
        r20[r10 + 3] = r21[(r12 >>> '\b') & 15];
        r20[r10 + 4] = r21[(r12 >>> 4) & 15];
        r20[r10 + 5] = r21[r12 & 15];
    L123:
        int r22 = r10 + 1;
        System.arraycopy(r2, r22, r2, r10 + 2, (r8 - r10) - 1);
        char[] r23 = this.buf;
        r23[r10] = '\\';
        r23[r22] = IOUtils.replaceChars[r12];
        goto L124
    L126:
        if (r25 == 0) goto L128;
        int r26 = this.count;
        r2[r26 - 2] = '\"';
        r2[r26 - 1] = r25;
        return;
    L128:
        r2[this.count - 1] = '\"';
        return;
    L130:
        int r27 = r7;
        int r28 = -1;
        int r110 = 0;
        char r111 = 0;
        int r112 = -1;
    L132:
        if (r27 >= r8) goto L175;
        char r113 = this.buf[r27];
        if (r113 >= ']') goto L136;
        int r29 = r28;
        if (r113 < '@') goto L150;
    L151:
        if (r113 != '\\') goto L153;
    L152:
        boolean r30 = true;
    L154:
        if (r30 == false) goto L173;
        r110 = r110 + 1;
        if (r113 != '(') goto L158;
    L167:
        r4 = r4 + 4;
    L168:
        int r31 = r29;
        if (r31 != (-1)) goto L171;
        r31 = r27;
        r112 = r31;
    L172:
        r111 = r113;
    L174:
        r27 = r27 + 1;
        r28 = r31;
        r10 = -1;
        goto L132
    L171:
        r112 = r27;
        goto L172
    L158:
        if (r113 == ')') goto L167;
        if (r113 == '<') goto L167;
        if (r113 == '>') goto L167;
        byte[] r32 = IOUtils.specicalFlags_doubleQuotes;
        if (r113 >= r32.length) goto L168;
        if (r32[r113] != 4) goto L168;
    L173:
        r31 = r29;
        goto L174
    L153:
        r30 = false;
        goto L154
    L150:
        if ((this.sepcialBits & (1 << r113)) != 0) goto L152;
    L136:
        if (r113 < 127) goto L146;
        if (r113 != 8232) goto L139;
    L142:
        if (r28 != r10) goto L144;
        r28 = r27;
    L144:
        r110 = r110 + 1;
        r4 = r4 + 4;
        r112 = r27;
        r31 = r28;
        r111 = r113;
        goto L174
    L139:
        if (r113 == 8233) goto L142;
        if (r113 < 160) goto L142;
    L146:
        r31 = r28;
        goto L174
    L175:
        int r33 = r28;
        if (r110 <= 0) goto L243;
        int r34 = r4 + r110;
        if (r34 <= this.buf.length) goto L180;
        expandCapacity(r34);
    L180:
        this.count = r34;
        if (r110 != 1) goto L204;
        if (r111 != 8232) goto L186;
        int r35 = r112 + 1;
        char[] r36 = this.buf;
        System.arraycopy(r36, r35, r36, r112 + 6, (r8 - r112) - 1);
        char[] r37 = this.buf;
        r37[r112] = '\\';
        r37[r35] = 'u';
        int r38 = r35 + 1;
        r37[r38] = '2';
        int r39 = r38 + 1;
        r37[r39] = '0';
        int r40 = r39 + 1;
        r37[r40] = '2';
        r37[r40 + 1] = '8';
        goto L243
    L186:
        if (r111 != 8233) goto L188;
        int r41 = r112 + 1;
        char[] r42 = this.buf;
        System.arraycopy(r42, r41, r42, r112 + 6, (r8 - r112) - 1);
        char[] r43 = this.buf;
        r43[r112] = '\\';
        r43[r41] = 'u';
        int r44 = r41 + 1;
        r43[r44] = '2';
        int r45 = r44 + 1;
        r43[r45] = '0';
        int r46 = r45 + 1;
        r43[r46] = '2';
        r43[r46 + 1] = '9';
        goto L243
    L188:
        if (r111 != '(') goto L190;
    L202:
        int r47 = r112 + 1;
        char[] r48 = this.buf;
        System.arraycopy(r48, r47, r48, r112 + 6, (r8 - r112) - 1);
        char[] r49 = this.buf;
        r49[r112] = '\\';
        r49[r47] = 'u';
        int r50 = r47 + 1;
        char[] r51 = IOUtils.DIGITS;
        r49[r50] = r51[(r111 >>> '\f') & 15];
        int r52 = r50 + 1;
        r49[r52] = r51[(r111 >>> '\b') & 15];
        int r53 = r52 + 1;
        r49[r53] = r51[(r111 >>> 4) & 15];
        r49[r53 + 1] = r51[r111 & 15];
        goto L243
    L190:
        if (r111 == ')') goto L202;
        if (r111 == '<') goto L202;
        if (r111 == '>') goto L202;
        byte[] r54 = IOUtils.specicalFlags_doubleQuotes;
        if (r111 < r54.length) goto L199;
    L201:
        int r55 = r112 + 1;
        char[] r56 = this.buf;
        System.arraycopy(r56, r55, r56, r112 + 2, (r8 - r112) - 1);
        char[] r57 = this.buf;
        r57[r112] = '\\';
        r57[r55] = IOUtils.replaceChars[r111];
        goto L243
    L199:
        if (r54[r111] != 4) goto L201;
        int r58 = r112 + 1;
        char[] r59 = this.buf;
        System.arraycopy(r59, r58, r59, r112 + 6, (r8 - r112) - 1);
        char[] r60 = this.buf;
        r60[r112] = '\\';
        int r61 = r58 + 1;
        r60[r58] = 'u';
        int r62 = r61 + 1;
        char[] r63 = IOUtils.DIGITS;
        r60[r61] = r63[(r111 >>> '\f') & 15];
        int r64 = r62 + 1;
        r60[r62] = r63[(r111 >>> '\b') & 15];
        r60[r64] = r63[(r111 >>> 4) & 15];
        r60[r64 + 1] = r63[r111 & 15];
        goto L243
    L204:
        if (r110 <= 1) goto L243;
        int r65 = r33 - r7;
    L207:
        if (r65 >= r24.length) goto L243;
        char r66 = r24[r65];
        if (this.browserSecure == false) goto L221;
        if (r66 == '(') goto L218;
        if (r66 == ')') goto L218;
        if (r66 == '<') goto L218;
        if (r66 != '>') goto L221;
    L218:
        char[] r114 = this.buf;
        int r115 = r33 + 1;
        r114[r33] = '\\';
        int r67 = r115 + 1;
        r114[r115] = 'u';
        int r116 = r67 + 1;
        char[] r117 = IOUtils.DIGITS;
        r114[r67] = r117[(r66 >>> '\f') & 15];
        int r68 = r116 + 1;
        r114[r116] = r117[(r66 >>> '\b') & 15];
        int r118 = r68 + 1;
        r114[r68] = r117[(r66 >>> 4) & 15];
        r33 = r118 + 1;
        r114[r118] = r117[r66 & 15];
    L242:
        r65 = r65 + 1;
    L221:
        byte[] r119 = IOUtils.specicalFlags_doubleQuotes;
        if (r66 >= r119.length) goto L228;
        if (r119[r66] == 0) goto L228;
    L231:
        char[] r120 = this.buf;
        int r121 = r33 + 1;
        r120[r33] = '\\';
        if (r119[r66] != 4) goto L234;
        int r69 = r121 + 1;
        r120[r121] = 'u';
        int r122 = r69 + 1;
        char[] r123 = IOUtils.DIGITS;
        r120[r69] = r123[(r66 >>> '\f') & 15];
        int r70 = r122 + 1;
        r120[r122] = r123[(r66 >>> '\b') & 15];
        int r124 = r70 + 1;
        r120[r70] = r123[(r66 >>> 4) & 15];
        r33 = r124 + 1;
        r120[r124] = r123[r66 & 15];
        goto L242
    L234:
        r33 = r121 + 1;
        r120[r121] = IOUtils.replaceChars[r66];
    L228:
        if (r66 != '/') goto L236;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L231;
    L236:
        if (r66 != 8232) goto L238;
    L241:
        char[] r125 = this.buf;
        int r126 = r33 + 1;
        r125[r33] = '\\';
        int r71 = r126 + 1;
        r125[r126] = 'u';
        int r127 = r71 + 1;
        char[] r128 = IOUtils.DIGITS;
        r125[r71] = r128[(r66 >>> '\f') & 15];
        int r72 = r127 + 1;
        r125[r127] = r128[(r66 >>> '\b') & 15];
        int r129 = r72 + 1;
        r125[r72] = r128[(r66 >>> 4) & 15];
        r33 = r129 + 1;
        r125[r129] = r128[r66 & 15];
        goto L242
    L238:
        if (r66 == 8233) goto L241;
        this.buf[r33] = r66;
        r33 = r33 + 1;
    L243:
        if (r25 == 0) goto L245;
        char[] r73 = this.buf;
        int r74 = this.count;
        r73[r74 - 2] = '\"';
        r73[r74 - 1] = r25;
        return;
    L245:
        this.buf[this.count - 1] = '\"';
        return;
    L14:
        if (this.writer == null) goto L65;
        write(34);
        int r75 = 0;
    L17:
        if (r75 >= r24.length) goto L61;
        char r76 = r24[r75];
        if (isEnabled(SerializerFeature.BrowserSecure) == false) goto L27;
        if (r76 == '(') goto L24;
        if (r76 == ')') goto L24;
        if (r76 == '<') goto L24;
        if (r76 != r6) goto L27;
    L24:
        write(92);
        write(117);
        char[] r77 = IOUtils.DIGITS;
        write(r77[(r76 >>> '\f') & 15]);
        write(r77[(r76 >>> '\b') & 15]);
        write(r77[(r76 >>> 4) & 15]);
        r76 = r77[r76 & 15];
    L25:
        write(r76);
        r75 = r75 + 1;
        r6 = '>';
    L27:
        if (isEnabled(SerializerFeature.BrowserCompatible) == false) goto L48;
        if (r76 == '\b') goto L47;
        if (r76 == '\f') goto L47;
        if (r76 == '\n') goto L47;
        if (r76 == '\r') goto L47;
        if (r76 == '\t') goto L47;
        if (r76 == '\"') goto L47;
        if (r76 == '/') goto L47;
        if (r76 == '\\') goto L47;
        if (r76 >= ' ') goto L45;
        write(92);
        write(117);
        write(48);
        write(48);
        char[] r78 = IOUtils.ASCII_CHARS;
        int r79 = r76 * 2;
        write(r78[r79]);
        r76 = r78[r79 + 1];
        goto L25
    L45:
        if (r76 < 127) goto L25;
        write(92);
        write(117);
        char[] r80 = IOUtils.DIGITS;
        write(r80[(r76 >>> '\f') & 15]);
        write(r80[(r76 >>> '\b') & 15]);
        write(r80[(r76 >>> 4) & 15]);
        r76 = r80[r76 & 15];
    L47:
        write(92);
        r76 = IOUtils.replaceChars[r76];
        goto L25
    L48:
        byte[] r81 = IOUtils.specicalFlags_doubleQuotes;
        if (r76 >= r81.length) goto L53;
        if (r81[r76] == 0) goto L53;
    L56:
        write(92);
        if (r81[r76] != 4) goto L59;
        write(117);
        char[] r82 = IOUtils.DIGITS;
        write(r82[(r76 >>> '\f') & 15]);
        write(r82[(r76 >>> '\b') & 15]);
        write(r82[(r76 >>> 4) & 15]);
        r76 = r82[r76 & 15];
        goto L25
    L59:
        r76 = IOUtils.replaceChars[r76];
    L53:
        if (r76 != '/') goto L25;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == false) goto L25;
    L61:
        write(34);
        if (r25 == 0) goto L262;
        write(r25);
        return;
    L262:
        return;
    L65:
        expandCapacity(r4);
        goto L66
    }

    protected void writeStringWithSingleQuote(String r13) {
        int r0 = 0;
        if (r13 != null) goto L9;
        int r14 = this.count + 4;
        if (r14 <= this.buf.length) goto L7;
        expandCapacity(r14);
    L7:
        "null".getChars(0, 4, this.buf, this.count);
        this.count = r14;
        return;
    L9:
        int r1 = r13.length();
        int r2 = (this.count + r1) + 2;
        if (r2 > this.buf.length) goto L12;
    L28:
        int r3 = this.count;
        int r8 = r3 + 1;
        int r9 = r8 + r1;
        char[] r10 = this.buf;
        r10[r3] = '\'';
        r13.getChars(0, r1, r10, r8);
        this.count = r2;
        int r15 = -1;
        int r4 = r8;
        char r5 = 0;
    L29:
        if (r4 >= r9) goto L39;
        char r11 = this.buf[r4];
        if (r11 <= '\r') goto L37;
        if (r11 == '\\') goto L37;
        if (r11 == '\'') goto L37;
        if (r11 != '/') goto L38;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L37;
    L38:
        r4 = r4 + 1;
    L37:
        r0 = r0 + 1;
        r15 = r4;
        r5 = r11;
        goto L38
    L39:
        int r6 = r2 + r0;
        if (r6 <= this.buf.length) goto L42;
        expandCapacity(r6);
    L42:
        this.count = r6;
        if (r0 != 1) goto L45;
        char[] r7 = this.buf;
        int r12 = r15 + 1;
        System.arraycopy(r7, r12, r7, r15 + 2, (r9 - r15) - 1);
        char[] r16 = this.buf;
        r16[r15] = '\\';
        r16[r12] = IOUtils.replaceChars[r5];
    L57:
        this.buf[this.count - 1] = '\'';
        return;
    L45:
        if (r0 <= 1) goto L57;
        char[] r17 = this.buf;
        int r18 = r15 + 1;
        System.arraycopy(r17, r18, r17, r15 + 2, (r9 - r15) - 1);
        char[] r19 = this.buf;
        r19[r15] = '\\';
        r19[r18] = IOUtils.replaceChars[r5];
        int r20 = r9 + 1;
        int r21 = r18 - 2;
    L47:
        if (r21 < r8) goto L57;
        char r110 = this.buf[r21];
        if (r110 <= '\r') goto L55;
        if (r110 == '\\') goto L55;
        if (r110 == '\'') goto L55;
        if (r110 != '/') goto L56;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L55;
    L56:
        r21 = r21 - 1;
    L55:
        char[] r22 = this.buf;
        int r23 = r21 + 1;
        System.arraycopy(r22, r23, r22, r21 + 2, (r20 - r21) - 1);
        char[] r24 = this.buf;
        r24[r21] = '\\';
        r24[r23] = IOUtils.replaceChars[r110];
        r20 = r20 + 1;
        goto L56
    L12:
        if (this.writer == null) goto L27;
        write(39);
    L15:
        if (r0 >= r13.length()) goto L25;
        char r25 = r13.charAt(r0);
        if (r25 <= '\r') goto L23;
        if (r25 == '\\') goto L23;
        if (r25 == '\'') goto L23;
        if (r25 != '/') goto L24;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L23;
    L24:
        write(r25);
        r0 = r0 + 1;
    L23:
        write(92);
        r25 = IOUtils.replaceChars[r25];
        goto L24
    L25:
        write(39);
        return;
    L27:
        expandCapacity(r2);
        goto L28
    }

    protected void writeStringWithSingleQuote(char[] r13) {
        int r0 = 0;
        if (r13 != null) goto L9;
        int r14 = this.count + 4;
        if (r14 <= this.buf.length) goto L7;
        expandCapacity(r14);
    L7:
        "null".getChars(0, 4, this.buf, this.count);
        this.count = r14;
        return;
    L9:
        int r1 = r13.length;
        int r2 = (this.count + r1) + 2;
        if (r2 > this.buf.length) goto L12;
    L28:
        int r3 = this.count;
        int r8 = r3 + 1;
        int r4 = r1 + r8;
        char[] r9 = this.buf;
        r9[r3] = '\'';
        System.arraycopy(r13, 0, r9, r8, r13.length);
        this.count = r2;
        int r15 = -1;
        int r10 = r8;
        char r5 = 0;
    L29:
        if (r10 >= r4) goto L39;
        char r11 = this.buf[r10];
        if (r11 <= '\r') goto L37;
        if (r11 == '\\') goto L37;
        if (r11 == '\'') goto L37;
        if (r11 != '/') goto L38;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L37;
    L38:
        r10 = r10 + 1;
    L37:
        r0 = r0 + 1;
        r15 = r10;
        r5 = r11;
        goto L38
    L39:
        int r6 = r2 + r0;
        if (r6 <= this.buf.length) goto L42;
        expandCapacity(r6);
    L42:
        this.count = r6;
        if (r0 != 1) goto L45;
        char[] r7 = this.buf;
        int r12 = r15 + 1;
        System.arraycopy(r7, r12, r7, r15 + 2, (r4 - r15) - 1);
        char[] r16 = this.buf;
        r16[r15] = '\\';
        r16[r12] = IOUtils.replaceChars[r5];
    L57:
        this.buf[this.count - 1] = '\'';
        return;
    L45:
        if (r0 <= 1) goto L57;
        char[] r17 = this.buf;
        int r18 = r15 + 1;
        System.arraycopy(r17, r18, r17, r15 + 2, (r4 - r15) - 1);
        char[] r19 = this.buf;
        r19[r15] = '\\';
        r19[r18] = IOUtils.replaceChars[r5];
        int r20 = r4 + 1;
        int r21 = r18 - 2;
    L47:
        if (r21 < r8) goto L57;
        char r110 = this.buf[r21];
        if (r110 <= '\r') goto L55;
        if (r110 == '\\') goto L55;
        if (r110 == '\'') goto L55;
        if (r110 != '/') goto L56;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L55;
    L56:
        r21 = r21 - 1;
    L55:
        char[] r22 = this.buf;
        int r23 = r21 + 1;
        System.arraycopy(r22, r23, r22, r21 + 2, (r20 - r21) - 1);
        char[] r24 = this.buf;
        r24[r21] = '\\';
        r24[r23] = IOUtils.replaceChars[r110];
        r20 = r20 + 1;
        goto L56
    L12:
        if (this.writer == null) goto L27;
        write(39);
    L15:
        if (r0 >= r13.length) goto L25;
        char r25 = r13[r0];
        if (r25 <= '\r') goto L23;
        if (r25 == '\\') goto L23;
        if (r25 == '\'') goto L23;
        if (r25 != '/') goto L24;
        if (isEnabled(SerializerFeature.WriteSlashAsSpecial) == true) goto L23;
    L24:
        write(r25);
        r0 = r0 + 1;
    L23:
        write(92);
        r25 = IOUtils.replaceChars[r25];
        goto L24
    L25:
        write(39);
        return;
    L27:
        expandCapacity(r2);
        goto L28
    }

    public void writeTo(OutputStream r1, String r2) {
        writeTo(r1, Charset.forName(r2));
    }

    public void writeTo(OutputStream r1, Charset r2) {
        writeToEx(r1, r2);
    }

    public void writeTo(Writer r4) {
        if (this.writer != null) goto L7;
        r4.write(this.buf, 0, this.count);
        return;
    L7:
        throw new UnsupportedOperationException("writer not null");
    }

    public int writeToEx(OutputStream r5, Charset r6) {
        if (this.writer != null) goto L11;
        if (r6 == IOUtils.UTF8) goto L7;
        byte[] r7 = new String(this.buf, 0, this.count).getBytes(r6);
        r5.write(r7);
        return r7.length;
    L7:
        return encodeToUTF8(r5);
    L11:
        throw new UnsupportedOperationException("writer not null");
    }
}
