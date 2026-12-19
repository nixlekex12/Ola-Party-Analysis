package com.yy.base.utils.xml;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import okio.Segment;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes5.dex */
public class b implements XmlSerializer {
    private static final String[] h = null;
    private final char[] a;
    private int b;
    private Writer c;
    private OutputStream d;
    private CharsetEncoder e;
    private ByteBuffer f;
    private boolean g;

    static {
        h = new String[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};
    }

    public b() {
        this.a = new char[Segment.SIZE];
        this.f = ByteBuffer.allocate(Segment.SIZE);
    }

    private void a(char r3) throws IOException {
        int r0 = this.b;
        if (r0 < 8191) goto L5;
        flush();
        r0 = this.b;
    L5:
        this.a[r0] = r3;
        this.b = r0 + 1;
    }

    private void b(String r3) throws IOException {
        c(r3, 0, r3.length());
    }

    private void c(String r4, int r5, int r6) throws IOException {
        if (r6 <= 8192) goto L12;
        int r7 = r6 + r5;
    L5:
        if (r5 >= r7) goto L11;
        int r1 = r5 + Segment.SIZE;
        if (r1 >= r7) goto L9;
        int r2 = Segment.SIZE;
    L10:
        c(r4, r5, r2);
        r5 = r1;
        goto L5
    L9:
        r2 = r7 - r5;
        goto L10
    L11:
        return;
    L12:
        int r3 = this.b;
        if ((r3 + r6) <= 8192) goto L15;
        flush();
        r3 = this.b;
    L15:
        r4.getChars(r5, r5 + r6, this.a, r3);
        this.b = r3 + r6;
    }

    private void d(char[] r4, int r5, int r6) throws IOException {
        if (r6 <= 8192) goto L12;
        int r7 = r6 + r5;
    L5:
        if (r5 >= r7) goto L11;
        int r1 = r5 + Segment.SIZE;
        if (r1 >= r7) goto L9;
        int r2 = Segment.SIZE;
    L10:
        d(r4, r5, r2);
        r5 = r1;
        goto L5
    L9:
        r2 = r7 - r5;
        goto L10
    L11:
        return;
    L12:
        int r3 = this.b;
        if ((r3 + r6) <= 8192) goto L15;
        flush();
        r3 = this.b;
    L15:
        System.arraycopy(r4, r5, this.a, r3, r6);
        this.b = r3 + r6;
    }

    private void e(String r8) throws IOException {
        int r0 = r8.length();
        String[] r1 = h;
        char r2 = (char) r1.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r0) goto L14;
        char r5 = r8.charAt(r3);
        if (r5 >= r2) goto L13;
        String r6 = r1[r5];
        if (r6 == null) goto L13;
        if (r4 >= r3) goto L12;
        c(r8, r4, r3 - r4);
    L12:
        r4 = r3 + 1;
        b(r6);
    L13:
        r3 = r3 + 1;
        goto L3
    L14:
        if (r4 >= r3) goto L21;
        c(r8, r4, r3 - r4);
        return;
    }

    private void f(char[] r6, int r7, int r8) throws IOException {
        String[] r0 = h;
        char r1 = (char) r0.length;
        int r9 = r8 + r7;
        int r2 = r7;
    L3:
        if (r7 >= r9) goto L14;
        char r3 = r6[r7];
        if (r3 >= r1) goto L13;
        String r4 = r0[r3];
        if (r4 == null) goto L13;
        if (r2 >= r7) goto L12;
        d(r6, r2, r7 - r2);
    L12:
        r2 = r7 + 1;
        b(r4);
    L13:
        r7 = r7 + 1;
        goto L3
    L14:
        if (r2 >= r7) goto L21;
        d(r6, r2, r7 - r2);
        return;
    }

    private void g() throws IOException {
        int r0 = this.f.position();
        if (r0 <= 0) goto L6;
        this.f.flip();
        this.d.write(this.f.array(), 0, r0);
        this.f.clear();
        return;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String r2, String r3, String r4) throws IOException, IllegalArgumentException, IllegalStateException {
        a(' ');
        if (r2 == null) goto L5;
        b(r2);
        a(':');
    L5:
        b(r3);
        b("=\"");
        e(r4);
        a('\"');
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws IOException, IllegalArgumentException, IllegalStateException {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String r2, String r3) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.g == false) goto L6;
        String r4 = " />\n";
    L5:
        b(r4);
        this.g = false;
        return this;
    L6:
        b("</");
        if (r2 == null) goto L9;
        b(r2);
        a(':');
    L9:
        b(r3);
        r4 = ">\n";
        goto L5
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws IOException {
        int r0 = this.b;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (this.d == null) goto L15;
        CharBuffer r1 = CharBuffer.wrap(this.a, 0, r0);
        CharsetEncoder r2 = this.e;
        ByteBuffer r3 = this.f;
    L7:
        CoderResult r4 = r2.encode(r1, r3, true);
        if (r4.isError() == true) goto L14;
        boolean r5 = r4.isOverflow();
        g();
        if (r5 == false) goto L12;
        r2 = this.e;
        r3 = this.f;
        goto L7
    L12:
        this.d.flush();
    L16:
        this.b = 0;
        return;
    L14:
        throw new IOException(r4.toString());
    L15:
        this.c.write(this.a, 0, r0);
        this.c.flush();
        goto L16
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(String r1) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getName() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getNamespace() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getPrefix(String r1, boolean r2) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String r1) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String r1) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String r1, boolean r2) throws IllegalArgumentException, IllegalStateException {
        if (r1.equals("http://xmlpull.org/v1/doc/features.html#indent-output") == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream r2, String r3) throws IOException, IllegalArgumentException, IllegalStateException {
        if (r2 == null) goto L13;
        this.e = Charset.forName(r3).newEncoder();     // Catch: UnsupportedCharsetException -> L6 IllegalCharsetNameException -> L9
        this.d = r2;
        return;
    L9:
        e = move-exception;
        throw ((UnsupportedEncodingException) new UnsupportedEncodingException(r3).initCause(e));
    L6:
        e = move-exception;
        throw ((UnsupportedEncodingException) new UnsupportedEncodingException(r3).initCause(e));
    L13:
        throw new IllegalArgumentException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer r1) throws IOException, IllegalArgumentException, IllegalStateException {
        this.c = r1;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String r1, String r2) throws IOException, IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String r1, Object r2) throws IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String r2, Boolean r3) throws IOException, IllegalArgumentException, IllegalStateException {
        StringBuilder r4 = new StringBuilder();
        r4.append("<?xml version='1.0' encoding='utf-8' standalone='");
        if (r3.booleanValue() == false) goto L5;
        String r5 = "yes";
    L6:
        r4.append(r5);
        r4.append("' ?>\n");
        b(r4.toString());
        return;
    L5:
        r5 = "no";
        goto L6
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String r2, String r3) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.g == false) goto L5;
        b(">\n");
    L5:
        a('<');
        if (r2 == null) goto L8;
        b(r2);
        a(':');
    L8:
        b(r3);
        this.g = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String r2) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.g == false) goto L5;
        b(">");
        this.g = false;
    L5:
        e(r2);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] r2, int r3, int r4) throws IOException, IllegalArgumentException, IllegalStateException {
        if (this.g == false) goto L5;
        b(">");
        this.g = false;
    L5:
        f(r2, r3, r4);
        return this;
    }
}
