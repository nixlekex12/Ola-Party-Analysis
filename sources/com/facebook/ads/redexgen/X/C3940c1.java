package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\nJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fJ%\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0013J\u001d\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0017J%\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001b2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0000¢\u0006\u0002\b\u001dJ\u0019\u0010\u001e\u001a\u00020\u00042\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lkotlin/collections/AbstractList$Companion;", "", "()V", "maxArraySize", "", "checkBoundsIndexes", "", "startIndex", "endIndex", "size", "checkBoundsIndexes$kotlin_stdlib", "checkElementIndex", "index", "checkElementIndex$kotlin_stdlib", "checkPositionIndex", "checkPositionIndex$kotlin_stdlib", "checkRangeIndexes", "fromIndex", "toIndex", "checkRangeIndexes$kotlin_stdlib", "newCapacity", "oldCapacity", "minCapacity", "newCapacity$kotlin_stdlib", "orderedEquals", "", "c", "", "other", "orderedEquals$kotlin_stdlib", "orderedHashCode", "orderedHashCode$kotlin_stdlib", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3940c1 {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C3940c1(AbstractC3935bv r1) {
        this();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 70);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-105, -75, -105, -21, -26, -64, -27, -37, -36, -17, -79, -105, -113, -125, -42, -52, -35, -56, -99, -125, -120, 124, -48, -53, -91, -54, -64, -63, -44, -106, 124, 29, 3, 15, 12, 10, -26, 11, 1, 2, 21, -41, -67, -30, -25, -35, -34, -15, -77, -103, 37, 42, 30, 27, 40};
    }

    static {
        A01 = new String[]{"KuTCkc88m5Khn4CyGrhwL", "IxLDI0IPbZApfW", "JVK2BzSuCceVtUDdSj5I07", "lBsBUWPEcrP06ZbqPLvUU4J", "22gZmP1JxBFCsFHb94EDAJ1IphHRhPLW", "4VOii7FoXK5P7l8zZ6nforp6Ebd", "RjeQAgQKhl5JskIp4JuQN5iIalMDBvKB", "EBwOVG6Ugh4W3c0PQTNtiW44jE9"};
        A01();
    }

    public C3940c1() {
    }

    public final int A02(Collection<?> r7) {
        C3934bu.A07(r7, A00(31, 1, 116));
        int r3 = 1;
        Iterator<?> r5 = r7.iterator();
    L3:
        boolean r4 = r5.hasNext();
        String[] r2 = A01;
        String r1 = r2[3];
        String r0 = r2[2];
        int r6 = r1.length();
        int hashCode = r0.length();
        if (r6 == hashCode) goto L18;
        String[] r8 = A01;
        r8[6] = "SCwB4moZZna0suClCc4GjhLyaW7wqAtq";
        r8[4] = "mduzLj9uz3KnspGGdaJJ9nMm6LkrQb3g";
        if (r4 == false) goto L16;
        Object r9 = r5.next();
        int r10 = r3 * 31;
        String[] r11 = A01;
        String r12 = r11[3];
        String r13 = r11[2];
        int r14 = r12.length();
        int hashCode2 = r13.length();
        if (r14 == hashCode2) goto L13;
        String[] r15 = A01;
        r15[6] = "hMwjEsxw7wl5skWc3rQN1oqLejAug6sa";
        r15[4] = "wRbKU8F1FGogs5q469JLSPNenN0joauE";
        if (r9 == null) goto L15;
    L11:
        int hashCode3 = r9.hashCode();
    L12:
        r3 = r10 + hashCode3;
    L15:
        hashCode3 = 0;
        goto L12
    L13:
        if (r9 == null) goto L15;
    L16:
        return r3;
    L18:
        throw new RuntimeException();
    }

    public final void A03(int r5, int r6) {
        if (r5 < 0) goto L6;
        if (r5 >= r6) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(A00(43, 7, 51) + r5 + A00(12, 8, 29) + r6);
    }

    public final void A04(int r5, int r6) {
        if (r5 < 0) goto L6;
        if (r5 > r6) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(A00(43, 7, 51) + r5 + A00(12, 8, 29) + r6);
    }

    public final void A05(int r5, int r6, int r7) {
        String r1 = A00(32, 11, 87);
        if (r5 < 0) goto L10;
        if (r6 > r7) goto L10;
        if (r5 > r6) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r1 + r5 + A00(0, 12, 49) + r6);
    L10:
        throw new IndexOutOfBoundsException(r1 + r5 + A00(20, 11, 22) + r6 + A00(12, 8, 29) + r7);
    }

    public final boolean A06(Collection<?> r6, Collection<?> r7) {
        C3934bu.A07(r6, A00(31, 1, 116));
        C3934bu.A07(r7, A00(50, 5, 112));
        if (r6.size() == r7.size()) goto L5;
        return false;
    L5:
        Iterator<?> r3 = r7.iterator();
        Iterator<?> r2 = r6.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        if (C3934bu.A0A(r2.next(), r3.next()) == true) goto L7;
        return false;
    L11:
        return true;
    }
}
