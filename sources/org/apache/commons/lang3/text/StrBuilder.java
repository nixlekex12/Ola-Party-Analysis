package org.apache.commons.lang3.text;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.d;

/* JADX INFO: loaded from: classes10.dex */
public class StrBuilder implements CharSequence, Appendable, Serializable {
    private static final long serialVersionUID = 7628716375283629643L;
    protected char[] buffer;
    private String newLine;
    private String nullText;
    protected int size;

    class a extends Reader {
        private int a;
        private int b;
        final /* synthetic */ StrBuilder c;

        a(StrBuilder r1) {
            this.c = r1;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Reader
        public void mark(int r1) {
            this.b = this.a;
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.Reader
        public int read() {
            if (ready() == true) goto L6;
            return -1;
        L6:
            StrBuilder r0 = this.c;
            int r1 = this.a;
            this.a = r1 + 1;
            return r0.charAt(r1);
        }

        @Override // java.io.Reader
        public int read(char[] r4, int r5, int r6) {
            if (r5 < 0) goto L22;
            if (r6 < 0) goto L22;
            if (r5 > r4.length) goto L22;
            int r0 = r5 + r6;
            if (r0 > r4.length) goto L22;
            if (r0 < 0) goto L22;
            if (r6 != 0) goto L13;
            return 0;
        L13:
            if (this.a < this.c.size()) goto L17;
            return -1;
        L17:
            if ((this.a + r6) <= this.c.size()) goto L19;
            r6 = this.c.size() - this.a;
        L19:
            StrBuilder r1 = this.c;
            int r2 = this.a;
            r1.getChars(r2, r2 + r6, r4, r5);
            this.a += r6;
            return r6;
        L22:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.Reader
        public boolean ready() {
            if (this.a >= this.c.size()) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.io.Reader
        public void reset() {
            this.a = this.b;
        }

        @Override // java.io.Reader
        public long skip(long r6) {
            if ((((long) this.a) + r6) <= this.c.size()) goto L6;
            r6 = this.c.size() - this.a;
        L6:
            if (r6 >= 0) goto L8;
            return 0;
        L8:
            this.a = (int) (((long) this.a) + r6);
            return r6;
        }
    }

    class b extends org.apache.commons.lang3.text.c {
        final /* synthetic */ StrBuilder m;

        b(StrBuilder r1) {
            this.m = r1;
        }

        @Override // org.apache.commons.lang3.text.c
        protected List<String> A(char[] r1, int r2, int r3) {
            if (r1 != null) goto L6;
            StrBuilder r4 = this.m;
            return super.A(r4.buffer, 0, r4.size());
        L6:
            return super.A(r1, r2, r3);
        }
    }

    class c extends Writer {
        final /* synthetic */ StrBuilder a;

        c(StrBuilder r1) {
            this.a = r1;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int r2) {
            this.a.append((char) r2);
        }

        @Override // java.io.Writer
        public void write(String r2) {
            this.a.append(r2);
        }

        @Override // java.io.Writer
        public void write(String r2, int r3, int r4) {
            this.a.append(r2, r3, r4);
        }

        @Override // java.io.Writer
        public void write(char[] r2) {
            this.a.append(r2);
        }

        @Override // java.io.Writer
        public void write(char[] r2, int r3, int r4) {
            this.a.append(r2, r3, r4);
        }
    }

    public StrBuilder() {
        this(32);
    }

    public StrBuilder(int r1) {
        if (r1 > 0) goto L5;
        r1 = 32;
    L5:
        this.buffer = new char[r1];
    }

    public StrBuilder(String r3) {
        if (r3 != null) goto L5;
        this.buffer = new char[32];
        return;
    L5:
        this.buffer = new char[r3.length() + 32];
        append(r3);
    }

    private void deleteImpl(int r3, int r4, int r5) {
        char[] r0 = this.buffer;
        System.arraycopy(r0, r4, r0, r3, this.size - r4);
        this.size -= r5;
    }

    private StrBuilder replaceImpl(org.apache.commons.lang3.text.b r11, String r12, int r13, int r14, int r15) {
        if (r11 != null) goto L4;
    L18:
        return this;
    L4:
        if (this.size == 0) goto L18;
        if (r12 != null) goto L8;
        int r0 = 0;
    L9:
        char[] r7 = this.buffer;
        int r8 = r13;
    L10:
        if (r8 >= r14) goto L18;
        if (r15 == 0) goto L18;
        int r9 = r11.d(r7, r8, r13, r14);
        if (r9 <= 0) goto L17;
        replaceImpl(r8, r8 + r9, r9, r12, r0);
        r14 = (r14 - r9) + r0;
        r8 = (r8 + r0) - 1;
        if (r15 <= 0) goto L17;
        r15 = r15 - 1;
    L17:
        r8 = r8 + 1;
        goto L10
    L8:
        r0 = r12.length();
        goto L9
    }

    private void replaceImpl(int r4, int r5, int r6, String r7, int r8) {
        int r0 = (this.size - r6) + r8;
        if (r8 == r6) goto L5;
        ensureCapacity(r0);
        char[] r9 = this.buffer;
        System.arraycopy(r9, r5, r9, r4 + r8, this.size - r5);
        this.size = r0;
    L5:
        if (r8 <= 0) goto L8;
        r7.getChars(0, r8, this.buffer, r4);
        return;
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r1) throws IOException {
        return append(r1);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r1) throws IOException {
        return append(r1);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r1, int r2, int r3) throws IOException {
        return append(r1, r2, r3);
    }

    @Override // java.lang.Appendable
    public StrBuilder append(char r4) {
        ensureCapacity(length() + 1);
        char[] r0 = this.buffer;
        int r1 = this.size;
        this.size = r1 + 1;
        r0[r1] = r4;
        return this;
    }

    public StrBuilder append(double r1) {
        return append(String.valueOf(r1));
    }

    public StrBuilder append(float r1) {
        return append(String.valueOf(r1));
    }

    public StrBuilder append(int r1) {
        return append(String.valueOf(r1));
    }

    public StrBuilder append(long r1) {
        return append(String.valueOf(r1));
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence r1) {
        if (r1 != null) goto L6;
        return appendNull();
    L6:
        return append(r1.toString());
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence r1, int r2, int r3) {
        if (r1 != null) goto L6;
        return appendNull();
    L6:
        return append(r1.toString(), r2, r3);
    }

    public StrBuilder append(Object r1) {
        if (r1 != null) goto L6;
        return appendNull();
    L6:
        return append(r1.toString());
    }

    public StrBuilder append(String r5) {
        if (r5 == null) goto L4;
        int r0 = r5.length();
        if (r0 <= 0) goto L8;
        int r1 = length();
        ensureCapacity(r1 + r0);
        r5.getChars(0, r0, this.buffer, r1);
        this.size += r0;
    L8:
        return this;
    L4:
        return appendNull();
    }

    public StrBuilder append(String r4, int r5, int r6) {
        if (r4 == null) goto L4;
        if (r5 < 0) goto L17;
        if (r5 > r4.length()) goto L17;
        if (r6 < 0) goto L15;
        int r0 = r5 + r6;
        if (r0 > r4.length()) goto L15;
        if (r6 <= 0) goto L13;
        int r1 = length();
        ensureCapacity(r1 + r6);
        r4.getChars(r5, r0, this.buffer, r1);
        this.size += r6;
    L13:
        return this;
    L15:
        throw new StringIndexOutOfBoundsException("length must be valid");
    L17:
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    L4:
        return appendNull();
    }

    public StrBuilder append(String r1, Object... r2) {
        return append(String.format(r1, r2));
    }

    public StrBuilder append(StringBuffer r5) {
        if (r5 == null) goto L4;
        int r0 = r5.length();
        if (r0 <= 0) goto L8;
        int r1 = length();
        ensureCapacity(r1 + r0);
        r5.getChars(0, r0, this.buffer, r1);
        this.size += r0;
    L8:
        return this;
    L4:
        return appendNull();
    }

    public StrBuilder append(StringBuffer r4, int r5, int r6) {
        if (r4 == null) goto L4;
        if (r5 < 0) goto L17;
        if (r5 > r4.length()) goto L17;
        if (r6 < 0) goto L15;
        int r0 = r5 + r6;
        if (r0 > r4.length()) goto L15;
        if (r6 <= 0) goto L13;
        int r1 = length();
        ensureCapacity(r1 + r6);
        r4.getChars(r5, r0, this.buffer, r1);
        this.size += r6;
    L13:
        return this;
    L15:
        throw new StringIndexOutOfBoundsException("length must be valid");
    L17:
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    L4:
        return appendNull();
    }

    public StrBuilder append(StringBuilder r5) {
        if (r5 == null) goto L4;
        int r0 = r5.length();
        if (r0 <= 0) goto L8;
        int r1 = length();
        ensureCapacity(r1 + r0);
        r5.getChars(0, r0, this.buffer, r1);
        this.size += r0;
    L8:
        return this;
    L4:
        return appendNull();
    }

    public StrBuilder append(StringBuilder r4, int r5, int r6) {
        if (r4 == null) goto L4;
        if (r5 < 0) goto L17;
        if (r5 > r4.length()) goto L17;
        if (r6 < 0) goto L15;
        int r0 = r5 + r6;
        if (r0 > r4.length()) goto L15;
        if (r6 <= 0) goto L13;
        int r1 = length();
        ensureCapacity(r1 + r6);
        r4.getChars(r5, r0, this.buffer, r1);
        this.size += r6;
    L13:
        return this;
    L15:
        throw new StringIndexOutOfBoundsException("length must be valid");
    L17:
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    L4:
        return appendNull();
    }

    public StrBuilder append(StrBuilder r5) {
        if (r5 == null) goto L4;
        int r0 = r5.length();
        if (r0 <= 0) goto L8;
        int r1 = length();
        ensureCapacity(r1 + r0);
        System.arraycopy(r5.buffer, 0, this.buffer, r1, r0);
        this.size += r0;
    L8:
        return this;
    L4:
        return appendNull();
    }

    public StrBuilder append(StrBuilder r4, int r5, int r6) {
        if (r4 == null) goto L4;
        if (r5 < 0) goto L17;
        if (r5 > r4.length()) goto L17;
        if (r6 < 0) goto L15;
        int r0 = r5 + r6;
        if (r0 > r4.length()) goto L15;
        if (r6 <= 0) goto L13;
        int r1 = length();
        ensureCapacity(r1 + r6);
        r4.getChars(r5, r0, this.buffer, r1);
        this.size += r6;
    L13:
        return this;
    L15:
        throw new StringIndexOutOfBoundsException("length must be valid");
    L17:
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    L4:
        return appendNull();
    }

    public StrBuilder append(boolean r5) {
        if (r5 == false) goto L5;
        ensureCapacity(this.size + 4);
        char[] r6 = this.buffer;
        int r1 = this.size;
        int r2 = r1 + 1;
        r6[r1] = 't';
        int r3 = r2 + 1;
        r6[r2] = 'r';
        int r4 = r3 + 1;
        r6[r3] = 'u';
        this.size = r4 + 1;
        r6[r4] = 'e';
    L6:
        return this;
    L5:
        ensureCapacity(this.size + 5);
        char[] r7 = this.buffer;
        int r8 = this.size;
        int r9 = r8 + 1;
        r7[r8] = 'f';
        int r10 = r9 + 1;
        r7[r9] = 'a';
        int r11 = r10 + 1;
        r7[r10] = 'l';
        int r12 = r11 + 1;
        r7[r11] = 's';
        this.size = r12 + 1;
        r7[r12] = 'e';
        goto L6
    }

    public StrBuilder append(char[] r5) {
        if (r5 == null) goto L4;
        int r0 = r5.length;
        if (r0 <= 0) goto L8;
        int r1 = length();
        ensureCapacity(r1 + r0);
        System.arraycopy(r5, 0, this.buffer, r1, r0);
        this.size += r0;
    L8:
        return this;
    L4:
        return appendNull();
    }

    public StrBuilder append(char[] r3, int r4, int r5) {
        if (r3 == null) goto L4;
        if (r4 < 0) goto L17;
        if (r4 > r3.length) goto L17;
        if (r5 < 0) goto L15;
        if ((r4 + r5) > r3.length) goto L15;
        if (r5 <= 0) goto L13;
        int r0 = length();
        ensureCapacity(r0 + r5);
        System.arraycopy(r3, r4, this.buffer, r0, r5);
        this.size += r5;
    L13:
        return this;
    L15:
        throw new StringIndexOutOfBoundsException("Invalid length: " + r5);
    L17:
        throw new StringIndexOutOfBoundsException("Invalid startIndex: " + r5);
    L4:
        return appendNull();
    }

    public StrBuilder appendAll(Iterable<?> r2) {
        if (r2 == null) goto L7;
        Iterator<?> r3 = r2.iterator();
    L5:
        if (r3.hasNext() == false) goto L7;
        append(r3.next());
    L7:
        return this;
    }

    public StrBuilder appendAll(Iterator<?> r2) {
        if (r2 != null) goto L4;
    L6:
        return this;
    L4:
        if (r2.hasNext() == false) goto L6;
        append(r2.next());
        goto L4
    }

    public <T> StrBuilder appendAll(T... r4) {
        if (r4 != null) goto L4;
    L8:
        return this;
    L4:
        if (r4.length <= 0) goto L8;
        int r0 = r4.length;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        append(r4[r1]);
        r1 = r1 + 1;
        goto L6
    }

    public StrBuilder appendFixedWidthPadLeft(int r1, int r2, char r3) {
        return appendFixedWidthPadLeft(String.valueOf(r1), r2, r3);
    }

    public StrBuilder appendFixedWidthPadLeft(Object r7, int r8, char r9) {
        if (r8 <= 0) goto L17;
        ensureCapacity(this.size + r8);
        if (r7 != null) goto L6;
        String r10 = getNullText();
    L7:
        if (r10 != null) goto L9;
        r10 = "";
    L9:
        int r0 = r10.length();
        if (r0 < r8) goto L12;
        r10.getChars(r0 - r8, r0, this.buffer, this.size);
    L16:
        this.size += r8;
        goto L17
    L12:
        int r1 = r8 - r0;
        int r3 = 0;
    L13:
        if (r3 >= r1) goto L15;
        this.buffer[this.size + r3] = r9;
        r3 = r3 + 1;
        goto L13
    L15:
        r10.getChars(0, r0, this.buffer, this.size + r1);
        goto L16
    L6:
        r10 = r7.toString();
    L17:
        return this;
    }

    public StrBuilder appendFixedWidthPadRight(int r1, int r2, char r3) {
        return appendFixedWidthPadRight(String.valueOf(r1), r2, r3);
    }

    public StrBuilder appendFixedWidthPadRight(Object r6, int r7, char r8) {
        if (r7 <= 0) goto L16;
        ensureCapacity(this.size + r7);
        if (r6 != null) goto L6;
        String r9 = getNullText();
    L7:
        if (r9 != null) goto L9;
        r9 = "";
    L9:
        int r0 = r9.length();
        int r1 = 0;
        if (r0 < r7) goto L12;
        r9.getChars(0, r7, this.buffer, this.size);
    L15:
        this.size += r7;
        goto L16
    L12:
        int r2 = r7 - r0;
        r9.getChars(0, r0, this.buffer, this.size);
    L13:
        if (r1 >= r2) goto L15;
        this.buffer[(this.size + r0) + r1] = r8;
        r1 = r1 + 1;
        goto L13
    L6:
        r9 = r6.toString();
    L16:
        return this;
    }

    public StrBuilder appendNewLine() {
        String r0 = this.newLine;
        if (r0 != null) goto L7;
        append(d.G);
        return this;
    L7:
        return append(r0);
    }

    public StrBuilder appendNull() {
        String r0 = this.nullText;
        if (r0 != null) goto L6;
        return this;
    L6:
        return append(r0);
    }

    public StrBuilder appendPadding(int r5, char r6) {
        if (r5 < 0) goto L6;
        ensureCapacity(this.size + r5);
        int r0 = 0;
    L4:
        if (r0 >= r5) goto L6;
        char[] r1 = this.buffer;
        int r2 = this.size;
        this.size = r2 + 1;
        r1[r2] = r6;
        r0 = r0 + 1;
    L6:
        return this;
    }

    public StrBuilder appendSeparator(char r2) {
        if (size() <= 0) goto L5;
        append(r2);
    L5:
        return this;
    }

    public StrBuilder appendSeparator(char r2, char r3) {
        if (size() <= 0) goto L5;
        append(r2);
    L6:
        return this;
    L5:
        append(r3);
        goto L6
    }

    public StrBuilder appendSeparator(char r1, int r2) {
        if (r2 <= 0) goto L4;
        append(r1);
    L4:
        return this;
    }

    public StrBuilder appendSeparator(String r2) {
        return appendSeparator(r2, null);
    }

    public StrBuilder appendSeparator(String r1, int r2) {
        if (r1 == null) goto L5;
        if (r2 <= 0) goto L5;
        append(r1);
    L5:
        return this;
    }

    public StrBuilder appendSeparator(String r2, String r3) {
        if (isEmpty() == false) goto L5;
        r2 = r3;
    L5:
        if (r2 == null) goto L7;
        append(r2);
    L7:
        return this;
    }

    public StrBuilder appendWithSeparators(Iterable<?> r2, String r3) {
        if (r2 == null) goto L9;
        String r4 = ObjectUtils.h(r3);
        Iterator<?> r5 = r2.iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        append(r5.next());
        if (r5.hasNext() == false) goto L5;
        append(r4);
    L9:
        return this;
    }

    public StrBuilder appendWithSeparators(Iterator<?> r2, String r3) {
        if (r2 == null) goto L9;
        String r4 = ObjectUtils.h(r3);
    L5:
        if (r2.hasNext() == false) goto L9;
        append(r2.next());
        if (r2.hasNext() == false) goto L5;
        append(r4);
    L9:
        return this;
    }

    public StrBuilder appendWithSeparators(Object[] r3, String r4) {
        if (r3 != null) goto L4;
    L9:
        return this;
    L4:
        if (r3.length <= 0) goto L9;
        String r5 = ObjectUtils.h(r4);
        append(r3[0]);
        int r0 = 1;
    L7:
        if (r0 >= r3.length) goto L9;
        append(r5);
        append(r3[r0]);
        r0 = r0 + 1;
        goto L7
    }

    public StrBuilder appendln(char r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(double r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(float r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(int r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(long r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(Object r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(String r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(String r1, int r2, int r3) {
        return append(r1, r2, r3).appendNewLine();
    }

    public StrBuilder appendln(String r1, Object... r2) {
        return append(r1, r2).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer r1, int r2, int r3) {
        return append(r1, r2, r3).appendNewLine();
    }

    public StrBuilder appendln(StringBuilder r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(StringBuilder r1, int r2, int r3) {
        return append(r1, r2, r3).appendNewLine();
    }

    public StrBuilder appendln(StrBuilder r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(StrBuilder r1, int r2, int r3) {
        return append(r1, r2, r3).appendNewLine();
    }

    public StrBuilder appendln(boolean r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(char[] r1) {
        return append(r1).appendNewLine();
    }

    public StrBuilder appendln(char[] r1, int r2, int r3) {
        return append(r1, r2, r3).appendNewLine();
    }

    public Reader asReader() {
        return new a(this);
    }

    public org.apache.commons.lang3.text.c asTokenizer() {
        return new b(this);
    }

    public Writer asWriter() {
        return new c(this);
    }

    public /* bridge */ /* synthetic */ Object build() {
        return m1008build();
    }

    /* JADX INFO: renamed from: build, reason: collision with other method in class */
    public String m1008build() {
        return toString();
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int r2) {
        if (r2 < 0) goto L8;
        if (r2 >= length()) goto L8;
        return this.buffer[r2];
    L8:
        throw new StringIndexOutOfBoundsException(r2);
    }

    public StrBuilder clear() {
        this.size = 0;
        return this;
    }

    public boolean contains(char r5) {
        char[] r0 = this.buffer;
        int r2 = 0;
    L4:
        if (r2 >= this.size) goto L10;
        if (r0[r2] == r5) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public boolean contains(String r2) {
        if (indexOf(r2, 0) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean contains(org.apache.commons.lang3.text.b r2) {
        if (indexOf(r2, 0) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public StrBuilder delete(int r2, int r3) {
        int r4 = validateRange(r2, r3);
        int r0 = r4 - r2;
        if (r0 <= 0) goto L5;
        deleteImpl(r2, r4, r0);
    L5:
        return this;
    }

    public StrBuilder deleteAll(char r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.size) goto L14;
        if (this.buffer[r0] != r4) goto L13;
        int r1 = r0;
    L8:
        r1 = r1 + 1;
        if (r1 >= this.size) goto L12;
        if (this.buffer[r1] == r4) goto L8;
    L12:
        int r2 = r1 - r0;
        deleteImpl(r0, r1, r2);
        r0 = r1 - r2;
    L13:
        r0 = r0 + 1;
        goto L4
    L14:
        return this;
    }

    public StrBuilder deleteAll(String r4) {
        int r0 = 0;
        if (r4 != null) goto L5;
        int r1 = 0;
    L6:
        if (r1 <= 0) goto L10;
    L7:
        r0 = indexOf(r4, r0);
        if (r0 < 0) goto L10;
        deleteImpl(r0, r0 + r1, r1);
    L10:
        return this;
    L5:
        r1 = r4.length();
        goto L6
    }

    public StrBuilder deleteAll(org.apache.commons.lang3.text.b r7) {
        return replace(r7, null, 0, this.size, -1);
    }

    public StrBuilder deleteCharAt(int r3) {
        if (r3 < 0) goto L8;
        if (r3 >= this.size) goto L8;
        deleteImpl(r3, r3 + 1, 1);
        return this;
    L8:
        throw new StringIndexOutOfBoundsException(r3);
    }

    public StrBuilder deleteFirst(char r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.size) goto L9;
        if (this.buffer[r0] == r3) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        deleteImpl(r0, r0 + 1, 1);
    L9:
        return this;
    }

    public StrBuilder deleteFirst(String r3) {
        if (r3 != null) goto L5;
        int r1 = 0;
    L6:
        if (r1 <= 0) goto L10;
        int r4 = indexOf(r3, 0);
        if (r4 < 0) goto L10;
        deleteImpl(r4, r4 + r1, r1);
    L10:
        return this;
    L5:
        r1 = r3.length();
        goto L6
    }

    public StrBuilder deleteFirst(org.apache.commons.lang3.text.b r7) {
        return replace(r7, null, 0, this.size, 1);
    }

    public boolean endsWith(String r8) {
        if (r8 != null) goto L5;
        return false;
    L5:
        int r1 = r8.length();
        if (r1 != 0) goto L8;
        return true;
    L8:
        int r3 = this.size;
        if (r1 <= r3) goto L11;
        return false;
    L11:
        int r4 = r3 - r1;
        int r5 = 0;
    L12:
        if (r5 >= r1) goto L17;
        if (this.buffer[r4] != r8.charAt(r5)) goto L15;
        r5 = r5 + 1;
        r4 = r4 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    }

    public StrBuilder ensureCapacity(int r4) {
        char[] r0 = this.buffer;
        if (r4 <= r0.length) goto L5;
        char[] r5 = new char[r4 * 2];
        this.buffer = r5;
        System.arraycopy(r0, 0, r5, 0, this.size);
    L5:
        return this;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof StrBuilder) == true) goto L5;
        return false;
    L5:
        return equals((StrBuilder) r2);
    }

    public boolean equals(StrBuilder r7) {
        if (this != r7) goto L5;
        return true;
    L5:
        int r1 = this.size;
        if (r1 == r7.size) goto L8;
        return false;
    L8:
        char[] r2 = this.buffer;
        char[] r8 = r7.buffer;
        int r3 = r1 - 1;
    L9:
        if (r3 < 0) goto L14;
        if (r2[r3] != r8[r3]) goto L12;
        r3 = r3 - 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    public boolean equalsIgnoreCase(StrBuilder r7) {
        if (this != r7) goto L5;
        return true;
    L5:
        int r1 = this.size;
        if (r1 == r7.size) goto L8;
        return false;
    L8:
        char[] r2 = this.buffer;
        char[] r8 = r7.buffer;
        int r3 = r1 - 1;
    L9:
        if (r3 < 0) goto L16;
        char r4 = r2[r3];
        char r5 = r8[r3];
        if (r4 == r5) goto L15;
        if (Character.toUpperCase(r4) == Character.toUpperCase(r5)) goto L15;
        return false;
    L15:
        r3 = r3 - 1;
        goto L9
    L16:
        return true;
    }

    public void getChars(int r2, int r3, char[] r4, int r5) {
        if (r2 < 0) goto L14;
        if (r3 < 0) goto L12;
        if (r3 > length()) goto L12;
        if (r2 > r3) goto L10;
        System.arraycopy(this.buffer, r2, r4, r5, r3 - r2);
        return;
    L10:
        throw new StringIndexOutOfBoundsException("end < start");
    L12:
        throw new StringIndexOutOfBoundsException(r3);
    L14:
        throw new StringIndexOutOfBoundsException(r2);
    }

    public char[] getChars(char[] r4) {
        int r0 = length();
        if (r4 != null) goto L5;
    L6:
        r4 = new char[r0];
    L7:
        System.arraycopy(this.buffer, 0, r4, 0, r0);
        return r4;
    L5:
        if (r4.length >= r0) goto L7;
        goto L6
    }

    public String getNewLineText() {
        return this.newLine;
    }

    public String getNullText() {
        return this.nullText;
    }

    public int hashCode() {
        char[] r0 = this.buffer;
        int r1 = this.size - 1;
        int r2 = 0;
    L3:
        if (r1 < 0) goto L5;
        r2 = (r2 * 31) + r0[r1];
        r1 = r1 - 1;
        goto L3
    L5:
        return r2;
    }

    public int indexOf(char r2) {
        return indexOf(r2, 0);
    }

    public int indexOf(char r4, int r5) {
        if (r5 >= 0) goto L5;
        r5 = 0;
    L5:
        if (r5 < this.size) goto L7;
        return -1;
    L7:
        char[] r0 = this.buffer;
    L9:
        if (r5 >= this.size) goto L14;
        if (r0[r5] == r4) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        return r5;
    L14:
        return -1;
    }

    public int indexOf(String r2) {
        return indexOf(r2, 0);
    }

    public int indexOf(String r9, int r10) {
        if (r10 >= 0) goto L6;
        r10 = 0;
    L6:
        if (r9 != null) goto L8;
    L28:
        return -1;
    L8:
        if (r10 >= this.size) goto L28;
        int r2 = r9.length();
        if (r2 == 1) goto L13;
        if (r2 != 0) goto L16;
        return r10;
    L16:
        int r4 = this.size;
        if (r2 <= r4) goto L19;
        return -1;
    L19:
        char[] r5 = this.buffer;
        int r6 = (r4 - r2) + 1;
    L20:
        if (r10 >= r6) goto L28;
        int r3 = 0;
    L22:
        if (r3 >= r2) goto L27;
        if (r9.charAt(r3) != r5[r10 + r3]) goto L25;
        r3 = r3 + 1;
        goto L22
    L25:
        r10 = r10 + 1;
        goto L20
    L27:
        return r10;
    L13:
        return indexOf(r9.charAt(0), r10);
    }

    public int indexOf(org.apache.commons.lang3.text.b r2) {
        return indexOf(r2, 0);
    }

    public int indexOf(org.apache.commons.lang3.text.b r6, int r7) {
        if (r7 >= 0) goto L5;
        r7 = 0;
    L5:
        if (r6 == null) goto L15;
        int r1 = this.size;
        if (r7 >= r1) goto L15;
        char[] r2 = this.buffer;
        int r3 = r7;
    L10:
        if (r3 >= r1) goto L15;
        if (r6.d(r2, r3, r7, r1) > 0) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        return r3;
    L15:
        return -1;
    }

    public StrBuilder insert(int r4, char r5) {
        validateIndex(r4);
        ensureCapacity(this.size + 1);
        char[] r0 = this.buffer;
        System.arraycopy(r0, r4, r0, r4 + 1, this.size - r4);
        this.buffer[r4] = r5;
        this.size++;
        return this;
    }

    public StrBuilder insert(int r1, double r2) {
        return insert(r1, String.valueOf(r2));
    }

    public StrBuilder insert(int r1, float r2) {
        return insert(r1, String.valueOf(r2));
    }

    public StrBuilder insert(int r1, int r2) {
        return insert(r1, String.valueOf(r2));
    }

    public StrBuilder insert(int r1, long r2) {
        return insert(r1, String.valueOf(r2));
    }

    public StrBuilder insert(int r1, Object r2) {
        if (r2 != null) goto L6;
        String r3 = this.nullText;
    L5:
        return insert(r1, r3);
    L6:
        r3 = r2.toString();
        goto L5
    }

    public StrBuilder insert(int r6, String r7) {
        validateIndex(r6);
        if (r7 != null) goto L5;
        r7 = this.nullText;
    L5:
        if (r7 == null) goto L9;
        int r0 = r7.length();
        if (r0 <= 0) goto L9;
        int r1 = this.size + r0;
        ensureCapacity(r1);
        char[] r2 = this.buffer;
        System.arraycopy(r2, r6, r2, r6 + r0, this.size - r6);
        this.size = r1;
        r7.getChars(0, r0, this.buffer, r6);
    L9:
        return this;
    }

    public StrBuilder insert(int r4, boolean r5) {
        validateIndex(r4);
        if (r5 == false) goto L5;
        ensureCapacity(this.size + 4);
        char[] r6 = this.buffer;
        System.arraycopy(r6, r4, r6, r4 + 4, this.size - r4);
        char[] r7 = this.buffer;
        int r1 = r4 + 1;
        r7[r4] = 't';
        int r8 = r1 + 1;
        r7[r1] = 'r';
        r7[r8] = 'u';
        r7[r8 + 1] = 'e';
        int r9 = this.size + 4;
    L6:
        this.size = r9;
        return this;
    L5:
        ensureCapacity(this.size + 5);
        char[] r10 = this.buffer;
        System.arraycopy(r10, r4, r10, r4 + 5, this.size - r4);
        char[] r11 = this.buffer;
        int r2 = r4 + 1;
        r11[r4] = 'f';
        int r12 = r2 + 1;
        r11[r2] = 'a';
        int r3 = r12 + 1;
        r11[r12] = 'l';
        r11[r3] = 's';
        r11[r3 + 1] = 'e';
        r9 = this.size + 5;
        goto L6
    }

    public StrBuilder insert(int r5, char[] r6) {
        validateIndex(r5);
        if (r6 == null) goto L5;
        int r0 = r6.length;
        if (r0 <= 0) goto L9;
        ensureCapacity(this.size + r0);
        char[] r1 = this.buffer;
        System.arraycopy(r1, r5, r1, r5 + r0, this.size - r5);
        System.arraycopy(r6, 0, this.buffer, r5, r0);
        this.size += r0;
    L9:
        return this;
    L5:
        return insert(r5, this.nullText);
    }

    public StrBuilder insert(int r4, char[] r5, int r6, int r7) {
        validateIndex(r4);
        if (r5 == null) goto L5;
        if (r6 < 0) goto L18;
        if (r6 > r5.length) goto L18;
        if (r7 < 0) goto L16;
        if ((r6 + r7) > r5.length) goto L16;
        if (r7 <= 0) goto L14;
        ensureCapacity(this.size + r7);
        char[] r0 = this.buffer;
        System.arraycopy(r0, r4, r0, r4 + r7, this.size - r4);
        System.arraycopy(r5, r6, this.buffer, r4, r7);
        this.size += r7;
    L14:
        return this;
    L16:
        throw new StringIndexOutOfBoundsException("Invalid length: " + r7);
    L18:
        throw new StringIndexOutOfBoundsException("Invalid offset: " + r6);
    L5:
        return insert(r4, this.nullText);
    }

    public boolean isEmpty() {
        if (this.size != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int lastIndexOf(char r2) {
        return lastIndexOf(r2, this.size - 1);
    }

    public int lastIndexOf(char r3, int r4) {
        int r0 = this.size;
        if (r4 < r0) goto L6;
        r4 = r0 - 1;
    L6:
        if (r4 >= 0) goto L8;
        return -1;
    L8:
        if (r4 < 0) goto L13;
        if (this.buffer[r4] == r3) goto L11;
        r4 = r4 - 1;
        goto L8
    L11:
        return r4;
    L13:
        return -1;
    }

    public int lastIndexOf(String r2) {
        return lastIndexOf(r2, this.size - 1);
    }

    public int lastIndexOf(String r8, int r9) {
        int r0 = this.size;
        if (r9 < r0) goto L6;
        r9 = r0 - 1;
    L6:
        if (r8 == null) goto L28;
        if (r9 < 0) goto L28;
        int r2 = r8.length();
        if (r2 > 0) goto L12;
    L26:
        if (r2 != 0) goto L28;
        return r9;
    L12:
        if (r2 > this.size) goto L26;
        if (r2 == 1) goto L16;
        int r10 = (r9 - r2) + 1;
    L18:
        if (r10 < 0) goto L28;
        int r1 = 0;
    L20:
        if (r1 >= r2) goto L25;
        if (r8.charAt(r1) != this.buffer[r10 + r1]) goto L23;
        r1 = r1 + 1;
        goto L20
    L23:
        r10 = r10 - 1;
        goto L18
    L25:
        return r10;
    L16:
        return lastIndexOf(r8.charAt(0), r9);
    L28:
        return -1;
    }

    public int lastIndexOf(org.apache.commons.lang3.text.b r2) {
        return lastIndexOf(r2, this.size);
    }

    public int lastIndexOf(org.apache.commons.lang3.text.b r5, int r6) {
        int r0 = this.size;
        if (r6 < r0) goto L6;
        r6 = r0 - 1;
    L6:
        if (r5 == null) goto L15;
        if (r6 < 0) goto L15;
        char[] r1 = this.buffer;
        int r2 = r6 + 1;
    L10:
        if (r6 < 0) goto L15;
        if (r5.d(r1, r6, 0, r2) > 0) goto L13;
        r6 = r6 - 1;
        goto L10
    L13:
        return r6;
    L15:
        return -1;
    }

    public String leftString(int r4) {
        if (r4 > 0) goto L5;
        return "";
    L5:
        int r0 = this.size;
        if (r4 < r0) goto L10;
        return new String(this.buffer, 0, r0);
    L10:
        return new String(this.buffer, 0, r4);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.size;
    }

    public String midString(int r3, int r4) {
        if (r3 >= 0) goto L4;
        r3 = 0;
    L4:
        if (r4 <= 0) goto L14;
        int r0 = this.size;
        if (r3 < r0) goto L9;
        return "";
    L9:
        if (r0 > (r3 + r4)) goto L13;
        return new String(this.buffer, r3, r0 - r3);
    L13:
        return new String(this.buffer, r3, r4);
    L14:
        return "";
    }

    public StrBuilder minimizeCapacity() {
        if (this.buffer.length <= length()) goto L5;
        char[] r0 = this.buffer;
        char[] r1 = new char[length()];
        this.buffer = r1;
        System.arraycopy(r0, 0, r1, 0, this.size);
    L5:
        return this;
    }

    public StrBuilder replace(int r7, int r8, String r9) {
        int r2 = validateRange(r7, r8);
        if (r9 != null) goto L5;
        int r5 = 0;
    L6:
        replaceImpl(r7, r2, r2 - r7, r9, r5);
        return this;
    L5:
        r5 = r9.length();
        goto L6
    }

    public StrBuilder replace(org.apache.commons.lang3.text.b r7, String r8, int r9, int r10, int r11) {
        return replaceImpl(r7, r8, r9, validateRange(r9, r10), r11);
    }

    public StrBuilder replaceAll(char r4, char r5) {
        if (r4 == r5) goto L10;
        int r0 = 0;
    L5:
        if (r0 >= this.size) goto L10;
        char[] r1 = this.buffer;
        if (r1[r0] != r4) goto L9;
        r1[r0] = r5;
    L9:
        r0 = r0 + 1;
    L10:
        return this;
    }

    public StrBuilder replaceAll(String r10, String r11) {
        int r0 = 0;
        if (r10 != null) goto L5;
        int r1 = 0;
    L6:
        if (r1 <= 0) goto L13;
        if (r11 != null) goto L9;
        int r8 = 0;
    L10:
        int r2 = indexOf(r10, r0);
        if (r2 < 0) goto L13;
        replaceImpl(r2, r2 + r1, r1, r11, r8);
        r0 = r2 + r8;
        goto L10
    L9:
        r8 = r11.length();
    L13:
        return this;
    L5:
        r1 = r10.length();
        goto L6
    }

    public StrBuilder replaceAll(org.apache.commons.lang3.text.b r7, String r8) {
        return replace(r7, r8, 0, this.size, -1);
    }

    public StrBuilder replaceFirst(char r4, char r5) {
        if (r4 == r5) goto L10;
        int r0 = 0;
    L5:
        if (r0 >= this.size) goto L10;
        char[] r1 = this.buffer;
        if (r1[r0] == r4) goto L8;
        r0 = r0 + 1;
        goto L5
    L8:
        r1[r0] = r5;
    L10:
        return this;
    }

    public StrBuilder replaceFirst(String r9, String r10) {
        if (r9 != null) goto L5;
        int r5 = 0;
    L6:
        if (r5 <= 0) goto L13;
        int r3 = indexOf(r9, 0);
        if (r3 < 0) goto L13;
        if (r10 != null) goto L11;
        int r7 = 0;
    L12:
        replaceImpl(r3, r3 + r5, r5, r10, r7);
        goto L13
    L11:
        r7 = r10.length();
    L13:
        return this;
    L5:
        r5 = r9.length();
        goto L6
    }

    public StrBuilder replaceFirst(org.apache.commons.lang3.text.b r7, String r8) {
        return replace(r7, r8, 0, this.size, 1);
    }

    public StrBuilder reverse() {
        int r0 = this.size;
        if (r0 != 0) goto L5;
        return this;
    L5:
        int r1 = r0 / 2;
        char[] r2 = this.buffer;
        int r3 = 0;
        int r4 = r0 - 1;
    L6:
        if (r3 >= r1) goto L8;
        char r5 = r2[r3];
        r2[r3] = r2[r4];
        r2[r4] = r5;
        r3 = r3 + 1;
        r4 = r4 - 1;
        goto L6
    L8:
        return this;
    }

    public String rightString(int r4) {
        if (r4 > 0) goto L5;
        return "";
    L5:
        int r0 = this.size;
        if (r4 < r0) goto L10;
        return new String(this.buffer, 0, r0);
    L10:
        return new String(this.buffer, r0 - r4, r4);
    }

    public StrBuilder setCharAt(int r2, char r3) {
        if (r2 < 0) goto L8;
        if (r2 >= length()) goto L8;
        this.buffer[r2] = r3;
        return this;
    L8:
        throw new StringIndexOutOfBoundsException(r2);
    }

    public StrBuilder setLength(int r4) {
        if (r4 < 0) goto L12;
        int r0 = this.size;
        if (r4 >= r0) goto L6;
        this.size = r4;
    L10:
        return this;
    L6:
        if (r4 <= r0) goto L10;
        ensureCapacity(r4);
        int r1 = this.size;
        this.size = r4;
    L8:
        if (r1 >= r4) goto L10;
        this.buffer[r1] = 0;
        r1 = r1 + 1;
        goto L8
    L12:
        throw new StringIndexOutOfBoundsException(r4);
    }

    public StrBuilder setNewLineText(String r1) {
        this.newLine = r1;
        return this;
    }

    public StrBuilder setNullText(String r2) {
        if (r2 != null) goto L4;
    L6:
        this.nullText = r2;
        return this;
    L4:
        if (r2.isEmpty() == false) goto L6;
        r2 = null;
        goto L6
    }

    public int size() {
        return this.size;
    }

    public boolean startsWith(String r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        int r1 = r7.length();
        if (r1 != 0) goto L9;
        return true;
    L9:
        if (r1 <= this.size) goto L11;
        return false;
    L11:
        int r3 = 0;
    L12:
        if (r3 >= r1) goto L17;
        if (this.buffer[r3] != r7.charAt(r3)) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int r2, int r3) {
        if (r2 < 0) goto L13;
        if (r3 > this.size) goto L11;
        if (r2 > r3) goto L9;
        return substring(r2, r3);
    L9:
        throw new StringIndexOutOfBoundsException(r3 - r2);
    L11:
        throw new StringIndexOutOfBoundsException(r3);
    L13:
        throw new StringIndexOutOfBoundsException(r2);
    }

    public String substring(int r2) {
        return substring(r2, this.size);
    }

    public String substring(int r3, int r4) {
        int r5 = validateRange(r3, r4);
        return new String(this.buffer, r3, r5 - r3);
    }

    public char[] toCharArray() {
        int r0 = this.size;
        if (r0 == 0) goto L5;
        char[] r1 = new char[r0];
        System.arraycopy(this.buffer, 0, r1, 0, r0);
        return r1;
    L5:
        return org.apache.commons.lang3.a.r;
    }

    public char[] toCharArray(int r4, int r5) {
        int r6 = validateRange(r4, r5) - r4;
        if (r6 == 0) goto L5;
        char[] r0 = new char[r6];
        System.arraycopy(this.buffer, r4, r0, 0, r6);
        return r0;
    L5:
        return org.apache.commons.lang3.a.r;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.buffer, 0, this.size);
    }

    public StringBuffer toStringBuffer() {
        StringBuffer r0 = new StringBuffer(this.size);
        r0.append(this.buffer, 0, this.size);
        return r0;
    }

    public StringBuilder toStringBuilder() {
        StringBuilder r0 = new StringBuilder(this.size);
        r0.append(this.buffer, 0, this.size);
        return r0;
    }

    public StrBuilder trim() {
        int r0 = this.size;
        if (r0 != 0) goto L5;
        return this;
    L5:
        char[] r1 = this.buffer;
        int r3 = 0;
    L7:
        if (r3 >= r0) goto L11;
        if (r1[r3] > ' ') goto L11;
        r3 = r3 + 1;
    L11:
        if (r3 >= r0) goto L15;
        if (r1[r0 - 1] > ' ') goto L15;
        r0 = r0 - 1;
    L15:
        int r2 = this.size;
        if (r0 >= r2) goto L18;
        delete(r0, r2);
    L18:
        if (r3 <= 0) goto L20;
        delete(0, r3);
    L20:
        return this;
    }

    protected void validateIndex(int r2) {
        if (r2 < 0) goto L7;
        if (r2 > this.size) goto L7;
        return;
    L7:
        throw new StringIndexOutOfBoundsException(r2);
    }

    protected int validateRange(int r2, int r3) {
        if (r2 < 0) goto L11;
        int r0 = this.size;
        if (r3 <= r0) goto L6;
        r3 = r0;
    L6:
        if (r2 > r3) goto L9;
        return r3;
    L9:
        throw new StringIndexOutOfBoundsException("end < start");
    L11:
        throw new StringIndexOutOfBoundsException(r2);
    }
}
