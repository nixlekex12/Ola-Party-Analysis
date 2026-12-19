package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jsoup.SerializationException;

/* JADX INFO: loaded from: classes12.dex */
public class b implements Iterable<org.jsoup.nodes.a>, Cloneable {
    private static final String[] d = null;
    private int a;
    String[] b;
    String[] c;

    class a implements Iterator<org.jsoup.nodes.a> {
        int a;
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
        }

        public org.jsoup.nodes.a a() {
            b r1 = this.b;
            String[] r2 = r1.b;
            int r3 = this.a;
            org.jsoup.nodes.a r0 = new org.jsoup.nodes.a(r2[r3], r1.c[r3], r1);
            this.a++;
            return r0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
        L3:
            if (this.a >= b.b(this.b)) goto L8;
            b r0 = this.b;
            if (b.c(r0, r0.b[this.a]) == false) goto L8;
            this.a++;
        L8:
            if (this.a < b.b(this.b)) goto L14;
            return false;
        L14:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ org.jsoup.nodes.a next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            b r0 = this.b;
            int r1 = this.a - 1;
            this.a = r1;
            b.e(r0, r1);
        }
    }

    static {
        d = new String[0];
    }

    public b() {
        String[] r0 = d;
        this.b = r0;
        this.c = r0;
    }

    private void B(int r5) {
        if (r5 < this.a) goto L5;
        boolean r0 = true;
    L6:
        org.jsoup.helper.a.b(r0);
        int r1 = (this.a - r5) - 1;
        if (r1 <= 0) goto L9;
        String[] r2 = this.b;
        int r3 = r5 + 1;
        System.arraycopy(r2, r3, r2, r5, r1);
        String[] r4 = this.c;
        System.arraycopy(r4, r3, r4, r5, r1);
    L9:
        int r6 = this.a - 1;
        this.a = r6;
        this.b[r6] = null;
        this.c[r6] = null;
        return;
    L5:
        r0 = false;
        goto L6
    }

    static /* synthetic */ int b(b r0) {
        return r0.a;
    }

    static /* synthetic */ boolean c(b r0, String r1) {
        return r0.w(r1);
    }

    static /* synthetic */ void e(b r0, int r1) {
        r0.B(r1);
    }

    private void i(int r4) {
        if (r4 < this.a) goto L5;
        boolean r0 = true;
    L6:
        org.jsoup.helper.a.c(r0);
        String[] r1 = this.b;
        int r2 = r1.length;
        if (r2 < r4) goto L9;
        return;
    L9:
        int r3 = 2;
        if (r2 < 2) goto L12;
        r3 = this.a * 2;
    L12:
        if (r4 > r3) goto L15;
        r4 = r3;
    L15:
        this.b = l(r1, r4);
        this.c = l(this.c, r4);
        return;
    L5:
        r0 = false;
        goto L6
    }

    static String j(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    private static String[] l(String[] r2, int r3) {
        String[] r0 = new String[r3];
        System.arraycopy(r2, 0, r0, 0, Math.min(r2.length, r3));
        return r0;
    }

    private int u(String r3) {
        org.jsoup.helper.a.i(r3);
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L9;
        if (r3.equalsIgnoreCase(this.b[r0]) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    static String v(String r2) {
        return '/' + r2;
    }

    private boolean w(String r4) {
        if (r4 != null) goto L5;
    L9:
        return false;
    L5:
        if (r4.length() <= 1) goto L9;
        if (r4.charAt(0) != '/') goto L9;
        return true;
    }

    void A(String r3, String r4) {
        int r0 = u(r3);
        if (r0 == (-1)) goto L7;
        this.c[r0] = r4;
        if (this.b[r0].equals(r3) == true) goto L9;
        this.b[r0] = r3;
        return;
    L9:
        return;
    L7:
        f(r3, r4);
    }

    public void C(String r2) {
        int r3 = t(r2);
        if (r3 == (-1)) goto L6;
        B(r3);
        return;
    }

    public void D(String r2) {
        int r3 = u(r2);
        if (r3 == (-1)) goto L6;
        B(r3);
        return;
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return k();
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L18;
        b r5 = (b) r4;
        if (this.a == r5.a) goto L14;
        return false;
    L14:
        if (Arrays.equals(this.b, r5.b) == true) goto L17;
        return false;
    L17:
        return Arrays.equals(this.c, r5.c);
    }

    public b f(String r3, String r4) {
        i(this.a + 1);
        String[] r0 = this.b;
        int r1 = this.a;
        r0[r1] = r3;
        this.c[r1] = r4;
        this.a = r1 + 1;
        return this;
    }

    public void g(b r3) {
        if (r3.size() != 0) goto L5;
        return;
    L5:
        i(this.a + r3.a);
        Iterator<org.jsoup.nodes.a> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        z(r4.next());
        goto L7
    }

    public List<org.jsoup.nodes.a> h() {
        ArrayList r0 = new ArrayList(this.a);
        int r1 = 0;
    L4:
        if (r1 >= this.a) goto L11;
        if (w(this.b[r1]) == true) goto L9;
        r0.add(new org.jsoup.nodes.a(this.b[r1], this.c[r1], this));
    L9:
        r1 = r1 + 1;
        goto L4
    L11:
        return Collections.unmodifiableList(r0);
    }

    public int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public boolean isEmpty() {
        if (this.a != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<org.jsoup.nodes.a> iterator() {
        return new a(this);
    }

    public b k() {
        b r0 = (b) super.clone();     // Catch: CloneNotSupportedException -> L5
        r0.a = this.a;
        this.b = l(this.b, this.a);
        this.c = l(this.c, this.a);
        return r0;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public int m(org.jsoup.parser.d r7) {
        int r1 = 0;
        if (isEmpty() == false) goto L5;
        return 0;
    L5:
        boolean r8 = r7.d();
        int r0 = 0;
    L7:
        if (r1 >= this.b.length) goto L23;
        int r2 = r1 + 1;
        int r3 = r2;
    L9:
        String[] r4 = this.b;
        if (r3 >= r4.length) goto L22;
        String r5 = r4[r3];
        if (r5 == null) goto L22;
        if (r8 == true) goto L16;
    L17:
        if (r8 == true) goto L21;
        String[] r6 = this.b;
        if (r6[r1].equalsIgnoreCase(r6[r3]) == false) goto L21;
    L20:
        r0 = r0 + 1;
        B(r3);
        r3 = r3 - 1;
    L21:
        r3 = r3 + 1;
        goto L9
    L16:
        if (r4[r1].equals(r5) == true) goto L20;
    L22:
        r1 = r2;
        goto L7
    L23:
        return r0;
    }

    public String n(String r2) {
        int r3 = t(r2);
        if (r3 != (-1)) goto L6;
        return "";
    L6:
        return j(this.c[r3]);
    }

    public String o(String r2) {
        int r3 = u(r2);
        if (r3 != (-1)) goto L6;
        return "";
    L6:
        return j(this.c[r3]);
    }

    public boolean p(String r2) {
        if (t(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean q(String r2) {
        if (u(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public String r() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        s(r0, new Document("").o1());     // Catch: IOException -> L6
        return org.jsoup.internal.b.m(r0);
    L6:
        e = move-exception;
        throw new SerializationException(e);
    }

    final void s(Appendable r11, Document.OutputSettings r12) throws IOException {
        int r0 = this.a;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        if (w(this.b[r1]) == true) goto L13;
        String r2 = this.b[r1];
        String r3 = this.c[r1];
        r11.append(' ').append(r2);
        if (org.jsoup.nodes.a.k(r2, r3, r12) == true) goto L13;
        r11.append("=\"");
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        Entities.e(r11, r3, r12, true, false, false);
        r11.append('\"');
    L13:
        r1 = r1 + 1;
        goto L3
    }

    public int size() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.a) goto L9;
        if (w(this.b[r0]) == true) goto L8;
        r1 = r1 + 1;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    int t(String r3) {
        org.jsoup.helper.a.i(r3);
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L9;
        if (r3.equals(this.b[r0]) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    public String toString() {
        return r();
    }

    public void x() {
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L6;
        String[] r1 = this.b;
        r1[r0] = org.jsoup.internal.a.a(r1[r0]);
        r0 = r0 + 1;
        goto L4
    }

    public b y(String r3, String r4) {
        org.jsoup.helper.a.i(r3);
        int r0 = t(r3);
        if (r0 == (-1)) goto L5;
        this.c[r0] = r4;
    L6:
        return this;
    L5:
        f(r3, r4);
        goto L6
    }

    public b z(org.jsoup.nodes.a r3) {
        org.jsoup.helper.a.i(r3);
        y(r3.c(), r3.e());
        r3.c = this;
        return this;
    }
}
