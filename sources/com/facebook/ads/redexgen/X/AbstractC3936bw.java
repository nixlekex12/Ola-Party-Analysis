package com.facebook.ads.redexgen.X;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\t\u0010\f\u001a~\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u000f2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00112(\u0010\u0012\u001a$\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0013H\u0082\b¢\u0006\u0002\u0010\u0014\"\u0018\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"EMPTY", "", "", "[Ljava/lang/Object;", "MAX_SIZE", "", "collectionToArray", "collection", "", "toArray", "(Ljava/util/Collection;)[Ljava/lang/Object;", "a", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "toArrayImpl", "empty", "Lkotlin/Function0;", "alloc", "Lkotlin/Function1;", "trim", "Lkotlin/Function2;", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)[Ljava/lang/Object;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public abstract class AbstractC3936bw {
    public static byte[] A00;
    public static String[] A01;
    public static final Object[] A02 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 76);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{31, 43, 40, 40, 33, 31, 48, 37, 43, 42, -22, -10, -9, 0, -42, -19, -81, -75, -75, -75, -80, -17, -10, -19, -19, -95, -28, -30, -17, -17, -16, -11, -95, -29, -26, -95, -28, -30, -12, -11, -95, -11, -16, -95, -17, -16, -17, -82, -17, -10, -19, -19, -95, -11, -6, -15, -26, -95, -20, -16, -11, -19, -22, -17, -81, -62, -13, -13, -30, -6, -67, -20, -16, -11, -19, -22, -17, -81, -62, -17, -6, -64, -65};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Deprecated(message = "This function will be made internal in a future release")
    @DeprecatedSinceKotlin(warningSince = "1.9")
    public static final Object[] A02(Collection<?> r7) {
        C3934bu.A07(r7, A00(0, 10, 112));
        int r1 = r7.size();
        if (r1 == 0) goto L5;
        Iterator<?> r8 = r7.iterator();
        if (r8.hasNext() == false) goto L44;
        Object[] r3 = new Object[r1];
        String[] r2 = A01;
        String r4 = r2[4];
        String r0 = r2[1];
        if (r4.length() == r0.length()) goto L34;
        A01[7] = "RBKivIY57JQgqBCnQiuvt7rg8FSSFcvN";
        int r5 = 0;
    L12:
        r5 = r5 + 1;
        r3[r5] = r8.next();
        int r6 = r3.length;
        String r9 = A00(10, 11, 59);
        if (r5 >= r6) goto L14;
        if (r8.hasNext() == true) goto L12;
        Object[] r10 = Arrays.copyOf(r3, r5);
        C3934bu.A06(r10, r9);
        return r10;
    L14:
        boolean r11 = r8.hasNext();
        String[] r12 = A01;
        String r13 = r12[5];
        String r14 = r12[0];
        if (r13.charAt(0) == r14.charAt(0)) goto L32;
        A01[7] = "EivW1tnkzbwqNWBtsoIUxwnFoAaiYxH4";
        if (r11 == false) goto L46;
        int r15 = ((r5 * 3) + 1) >>> 1;
        if (r15 <= r5) goto L22;
    L24:
        r3 = Arrays.copyOf(r3, r15);
        C3934bu.A06(r3, r9);
        goto L12
    L22:
        if (r5 >= 2147483645) goto L30;
        r15 = 2147483645;
        goto L24
    L30:
        throw new OutOfMemoryError();
    L46:
        return r3;
    L32:
        throw new RuntimeException();
    L34:
        throw new RuntimeException();
    L44:
        return A02;
    L5:
        return A02;
    }

    static {
        A01 = new String[]{"Xi67YWaXLJZWqhRsB8SvZdkDn2uXCi1T", "X8XRpgZpu4J2FMNY2R0Im54Lc", "uAp3FxCXIvTUkclpRHbafTdd", "yWg", "kCaq3ZceSZ4xKH", "0ytorNMA8n21LRZOAZR41tORWa47tSnO", "V8IBWi2DfHR6SVI", "jzlGtxrHiOgIbEefJzDEiDs4vGk2Cgvb"};
        A01();
        A02 = new Object[0];
    }

    @Deprecated(message = "This function will be made internal in a future release")
    @DeprecatedSinceKotlin(warningSince = "1.9")
    public static final Object[] A03(Collection<?> r8, Object[] r9) {
        C3934bu.A07(r8, A00(0, 10, 112));
        if (r9 == null) goto L50;
        int r3 = r8.size();
        if (r3 != 0) goto L11;
        int $i$f$toArrayImpl = r9.length;
        if ($i$f$toArrayImpl <= 0) goto L10;
        r9[0] = null;
    L10:
        return r9;
    L11:
        Iterator<?> r6 = r8.iterator();
        boolean r4 = r6.hasNext();
        if (A01[3].length() != 3) goto L14;
        String[] r2 = A01;
        r2[2] = "YhRYCedHt9dN7q9AqXu4tWwm";
        r2[6] = "Pu6AKl3cuGA7cYl";
        if (r4 == false) goto L18;
        int $i$f$toArrayImpl2 = r9.length;
        if (r3 > $i$f$toArrayImpl2) goto L44;
        Object[] r5 = r9;
    L23:
        int size$iv = 0;
    L24:
        size$iv = size$iv + 1;
        r5[size$iv] = r6.next();
        int r7 = r5.length;
        String r1 = A00(10, 11, 59);
        if (size$iv >= r7) goto L27;
        if (r6.hasNext() == true) goto L24;
        if (r5 != r9) goto L42;
        r9[size$iv] = null;
    L60:
        return r9;
    L42:
        r9 = Arrays.copyOf(r5, size$iv);
        C3934bu.A06(r9, r1);
        goto L60
    L27:
        if (r6.hasNext() == false) goto L61;
        int $i$f$toArrayImpl3 = size$iv * 3;
        int $i$f$toArrayImpl4 = ($i$f$toArrayImpl3 + 1) >>> 1;
        if ($i$f$toArrayImpl4 <= size$iv) goto L32;
    L34:
        r5 = Arrays.copyOf(r5, $i$f$toArrayImpl4);
        C3934bu.A06(r5, r1);
        String[] r10 = A01;
        String r11 = r10[4];
        String r0 = r10[1];
        int size$iv2 = r11.length();
        int $i$f$toArrayImpl5 = r0.length();
        if (size$iv2 == $i$f$toArrayImpl5) goto L46;
        Object[] result$iv = A01;
        result$iv[7] = "t75y3a9XWSg9UWVOHsHEmPOwlRRgWpfZ";
        goto L24
    L46:
        throw new RuntimeException();
    L32:
        if (size$iv >= 2147483645) goto L48;
        $i$f$toArrayImpl4 = 2147483645;
        goto L34
    L48:
        throw new OutOfMemoryError();
    L61:
        return r5;
    L44:
        Object r12 = Array.newInstance(r9.getClass().getComponentType(), r3);
        C3934bu.A05(r12, A00(21, 62, 53));
        r5 = (Object[]) r12;
        goto L23
    L18:
        if (r9.length <= 0) goto L10;
        r9[0] = null;
        goto L10
    L14:
        throw new RuntimeException();
    L50:
        throw new NullPointerException();
    }
}
