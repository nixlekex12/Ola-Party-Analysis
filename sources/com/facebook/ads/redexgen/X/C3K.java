package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\b\u0003\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00060\u0005j\u0002`\u0006B\u0013\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\fH\u0096\u0002¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lkotlin/enums/EnumEntriesList;", "T", "", "Lkotlin/enums/EnumEntries;", "Lkotlin/collections/AbstractList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "entries", "", "([Ljava/lang/Enum;)V", "[Ljava/lang/Enum;", "size", "", "getSize", "()I", "contains", "", "element", "(Ljava/lang/Enum;)Z", "get", "index", "(I)Ljava/lang/Enum;", "indexOf", "(Ljava/lang/Enum;)I", "lastIndexOf", "writeReplace", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3K<T extends Enum<T>> extends AbstractC30986u<T> implements InterfaceC3312Ga<T>, Serializable {
    public static byte[] A01;
    public static String[] A02;
    public final T[] A00;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 27);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A01 = new byte[]{15, 6, 15, 7, 15, 4, 30, 66, 73, 83, 85, 78, 66, 84};
    }

    static {
        A02 = new String[]{"g51k1HhHpYkj9VHfWZ", "EWWj4NKKEIgPKrjUtv88K0X8SPv0XOKR", "MYYix4VerB0hQ5oDwMWCCvMrCMkMejVr", "KXmmOsGIW251fyBFhdS6O0hRIquxh5d4", "FqRmXM6RsSdQrEmx7rTZy8IkaG5JdbxF", "xb9XSYIqlsKB21aN6AlwK9AyDPFMpn92", "G5eIpQ2zAIls9BeUM771c0Xq", "UoGRLNIkpvi"};
        A04();
    }

    public C3K(T[] r4) {
        C3934bu.A07(r4, A03(7, 7, 60));
        this.A00 = r4;
    }

    private final int A00(T r4) {
        C3934bu.A07(r4, A03(0, 7, 113));
        int r1 = r4.ordinal();
        if (((Enum) C3M.A01(this.A00, r1)) != r4) goto L5;
        return r1;
    L5:
        return -1;
    }

    private final int A01(T r4) {
        C3934bu.A07(r4, A03(0, 7, 113));
        return indexOf(r4);
    }

    private final T A02(int r3) {
        AbstractC30986u.A02.A03(r3, this.A00.length);
        return this.A00[r3];
    }

    private final boolean A05(T r4) {
        C3934bu.A07(r4, A03(0, 7, 113));
        Enum target = (Enum) C3M.A01(this.A00, r4.ordinal());
        if (target != r4) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.H0
    public final int A0A() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.H0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof Enum) == true) goto L7;
        return false;
    L7:
        return A05((Enum) r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30986u, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r2) {
        return A02(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30986u, java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if ((r2 instanceof Enum) == true) goto L7;
        return -1;
    L7:
        return A00((Enum) r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30986u, java.util.List
    public final /* bridge */ int lastIndexOf(Object r4) {
        if ((r4 instanceof Enum) == true) goto L6;
        return -1;
    L6:
        Enum r5 = (Enum) r4;
        if (A02[1].charAt(21) != '0') goto L9;
        String[] r2 = A02;
        r2[4] = "ilUmfbZBv6Y2f9PUf49wlGdNYrlD4EkR";
        r2[3] = "0YjmfpCo2P8nf50lJrNZDFbnB4C9VoXf";
        return A01(r5);
    L9:
        throw new RuntimeException();
    }
}
