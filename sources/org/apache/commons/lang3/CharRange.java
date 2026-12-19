package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
final class CharRange implements Iterable<Character>, Serializable {
    private static final long serialVersionUID = 8270183163158333422L;
    private final char end;
    private transient String iToString;
    private final boolean negated;
    private final char start;

    static /* synthetic */ class a {
    }

    private static class b implements Iterator<Character> {
        private char a;
        private final CharRange b;
        private boolean c;

        private b(CharRange r5) {
            this.b = r5;
            this.c = true;
            if (CharRange.access$100(r5) == true) goto L5;
            char r6 = CharRange.access$200(r5);
        L12:
            this.a = r6;
            return;
        L5:
            if (CharRange.access$200(r5) == 0) goto L7;
            this.a = 0;
            return;
        L7:
            if (CharRange.access$300(r5) != 65535) goto L9;
            this.c = false;
            return;
        L9:
            r6 = (char) (CharRange.access$300(r5) + 1);
            goto L12
        }

        /* synthetic */ b(CharRange r1, a r2) {
            this(r1);
        }

        private void b() {
            if (CharRange.access$100(this.b) == false) goto L14;
            char r0 = this.a;
            if (r0 != 65535) goto L8;
        L17:
            this.c = false;
            return;
        L8:
            if ((r0 + 1) == CharRange.access$200(this.b)) goto L10;
        L15:
            char r1 = this.a;
        L16:
            this.a = (char) (r1 + 1);
            return;
        L10:
            if (CharRange.access$300(this.b) == 65535) goto L17;
            r1 = CharRange.access$300(this.b);
            goto L16
        L14:
            if (this.a >= CharRange.access$300(this.b)) goto L17;
            goto L15
        }

        public Character a() {
            if (this.c == false) goto L7;
            char r0 = this.a;
            b();
            return Character.valueOf(r0);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Character next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private CharRange(char r2, char r3, boolean r4) {
        if (r2 <= r3) goto L5;
        r3 = r2;
        r2 = r3;
    L5:
        this.start = r2;
        this.end = r3;
        this.negated = r4;
    }

    static /* synthetic */ boolean access$100(CharRange r0) {
        return r0.negated;
    }

    static /* synthetic */ char access$200(CharRange r0) {
        return r0.start;
    }

    static /* synthetic */ char access$300(CharRange r0) {
        return r0.end;
    }

    public static CharRange is(char r2) {
        return new CharRange(r2, r2, false);
    }

    public static CharRange isIn(char r2, char r3) {
        return new CharRange(r2, r3, false);
    }

    public static CharRange isNot(char r2) {
        return new CharRange(r2, r2, true);
    }

    public static CharRange isNotIn(char r2, char r3) {
        return new CharRange(r2, r3, true);
    }

    public boolean contains(char r4) {
        if (r4 >= this.start) goto L5;
    L7:
        boolean r5 = false;
    L9:
        if (r5 != this.negated) goto L13;
        return false;
    L13:
        return true;
    L5:
        if (r4 > this.end) goto L7;
        r5 = true;
        goto L9
    }

    public boolean contains(CharRange r5) {
        if (r5 == null) goto L38;
        if (this.negated == false) goto L22;
        if (r5.negated == false) goto L15;
        if (this.start >= r5.start) goto L10;
    L12:
        return false;
    L10:
        if (this.end > r5.end) goto L12;
        return true;
    L15:
        if (r5.end >= this.start) goto L17;
        return true;
    L17:
        if (r5.start > this.end) goto L41;
        return false;
    L41:
        return true;
    L22:
        if (r5.negated == false) goto L31;
        if (this.start == 0) goto L26;
    L28:
        return false;
    L26:
        if (this.end != 65535) goto L28;
        return true;
    L31:
        if (this.start <= r5.start) goto L33;
    L35:
        return false;
    L33:
        if (this.end < r5.end) goto L35;
        return true;
    L38:
        throw new IllegalArgumentException("The Range must not be null");
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CharRange) == true) goto L8;
        return false;
    L8:
        CharRange r6 = (CharRange) r5;
        if (this.start == r6.start) goto L11;
    L15:
        return false;
    L11:
        if (this.end != r6.end) goto L15;
        if (this.negated != r6.negated) goto L15;
        return true;
    }

    public char getEnd() {
        return this.end;
    }

    public char getStart() {
        return this.start;
    }

    public int hashCode() {
        return ((this.start + 'S') + (this.end * 7)) + (this.negated ? 1 : 0);
    }

    public boolean isNegated() {
        return this.negated;
    }

    @Override // java.lang.Iterable
    public Iterator<Character> iterator() {
        return new b(this, null);
    }

    public String toString() {
        if (this.iToString != null) goto L12;
        StringBuilder r0 = new StringBuilder(4);
        if (isNegated() == false) goto L7;
        r0.append('^');
    L7:
        r0.append(this.start);
        if (this.start == this.end) goto L10;
        r0.append('-');
        r0.append(this.end);
    L10:
        this.iToString = r0.toString();
    L12:
        return this.iToString;
    }
}
