package com.xiaomi.push;

import com.inmobi.ads.controllers.PublisherCallbacks;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class eg {
    private static final Comparator a = null;

    private static class a implements Comparator {
        private a() {
        }

        /* synthetic */ a(eh r1) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(Object r2, Object r3) {
            if (r2 != null) goto L6;
            if (r3 != null) goto L6;
            return 0;
        L6:
            if (r2 != null) goto L9;
            return -1;
        L9:
            if (r3 != null) goto L13;
            return 1;
        L13:
            if ((r2 instanceof List) == false) goto L17;
            return eg.a((List) r2, (List) r3);
        L17:
            if ((r2 instanceof Set) == false) goto L21;
            return eg.a((Set) r2, (Set) r3);
        L21:
            if ((r2 instanceof Map) == false) goto L25;
            return eg.a((Map) r2, (Map) r3);
        L25:
            if ((r2 instanceof byte[]) == false) goto L29;
            return eg.a((byte[]) r2, (byte[]) r3);
        L29:
            return eg.a((Comparable) r2, (Comparable) r3);
        }
    }

    static {
        a = new a(null);
    }

    public static int a(byte r0, byte r1) {
        if (r0 >= r1) goto L5;
        return -1;
    L5:
        if (r1 >= r0) goto L8;
        return 1;
    L8:
        return 0;
    }

    public static int a(int r0, int r1) {
        if (r0 >= r1) goto L5;
        return -1;
    L5:
        if (r1 >= r0) goto L8;
        return 1;
    L8:
        return 0;
    }

    public static int a(long r1, long r3) {
        if (r1 >= r3) goto L7;
        return -1;
    L7:
        if (r3 >= r1) goto L10;
        return 1;
    L10:
        return 0;
    }

    public static int a(Comparable r0, Comparable r1) {
        return r0.compareTo(r1);
    }

    public static int a(String r0, String r1) {
        return r0.compareTo(r1);
    }

    public static int a(ByteBuffer r3, byte[] r4, int r5) {
        int r0 = r3.remaining();
        System.arraycopy(r3.array(), r3.arrayOffset() + r3.position(), r4, r5, r0);
        return r0;
    }

    public static int a(List r5, List r6) {
        int r0 = a(r5.size(), r6.size());
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r5.size()) goto L12;
        int r2 = a.compare(r5.get(r1), r6.get(r1));
        if (r2 != 0) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return r2;
    L12:
        return 0;
    }

    public static int a(Map r5, Map r6) {
        int r0 = a(r5.size(), r6.size());
        if (r0 == 0) goto L5;
        return r0;
    L5:
        Comparator r1 = a;
        TreeMap r2 = new TreeMap(r1);
        r2.putAll(r5);
        Iterator r7 = r2.entrySet().iterator();
        TreeMap r3 = new TreeMap(r1);
        r3.putAll(r6);
        Iterator r8 = r3.entrySet().iterator();
    L7:
        if (r7.hasNext() == false) goto L16;
        if (r8.hasNext() == false) goto L23;
        Map.Entry r4 = (Map.Entry) r7.next();
        Map.Entry r9 = (Map.Entry) r8.next();
        Comparator r10 = a;
        int r11 = r10.compare(r4.getKey(), r9.getKey());
        if (r11 != 0) goto L12;
        int r12 = r10.compare(r4.getValue(), r9.getValue());
        if (r12 == 0) goto L7;
        return r12;
    L12:
        return r11;
    L23:
        return 0;
    L16:
        return 0;
    }

    public static int a(Set r3, Set r4) {
        int r0 = a(r3.size(), r4.size());
        if (r0 == 0) goto L5;
        return r0;
    L5:
        Comparator r1 = a;
        TreeSet r2 = new TreeSet(r1);
        r2.addAll(r3);
        TreeSet r5 = new TreeSet(r1);
        r5.addAll(r4);
        Iterator r6 = r2.iterator();
        Iterator r7 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L13;
        if (r7.hasNext() == false) goto L19;
        int r8 = a.compare(r6.next(), r7.next());
        if (r8 == 0) goto L7;
        return r8;
    L19:
        return 0;
    L13:
        return 0;
    }

    public static int a(short r0, short r1) {
        if (r0 >= r1) goto L5;
        return -1;
    L5:
        if (r1 >= r0) goto L8;
        return 1;
    L8:
        return 0;
    }

    public static int a(boolean r0, boolean r1) {
        return Boolean.valueOf(r0).compareTo(Boolean.valueOf(r1));
    }

    public static int a(byte[] r4, byte[] r5) {
        int r0 = a(r4.length, r5.length);
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r4.length) goto L12;
        int r2 = a(r4[r1], r5[r1]);
        if (r2 != 0) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return r2;
    L12:
        return 0;
    }

    public static String a(byte r1) {
        return Integer.toHexString((r1 | PublisherCallbacks.NORMAL_FLOW) & 511).toUpperCase().substring(1);
    }

    public static ByteBuffer a(ByteBuffer r1) {
        if (m562a(r1) == false) goto L6;
        return r1;
    L6:
        return ByteBuffer.wrap(m563a(r1));
    }

    public static void a(ByteBuffer r5, StringBuilder r6) {
        byte[] r0 = r5.array();
        int r1 = r5.arrayOffset();
        int r7 = r5.limit();
        if ((r7 - r1) <= 128) goto L5;
        int r2 = r1 + TJ.FLAG_FORCESSE3;
    L6:
        int r3 = r1;
    L7:
        if (r3 >= r2) goto L11;
        if (r3 <= r1) goto L10;
        r6.append(" ");
    L10:
        r6.append(a(r0[r3]));
        r3 = r3 + 1;
        goto L7
    L11:
        if (r7 == r2) goto L17;
        r6.append("...");
        return;
    L17:
        return;
    L5:
        r2 = r7;
        goto L6
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m562a(ByteBuffer r1) {
        if (r1.hasArray() == true) goto L5;
    L11:
        return false;
    L5:
        if (r1.position() != 0) goto L11;
        if (r1.arrayOffset() != 0) goto L11;
        if (r1.remaining() != r1.capacity()) goto L11;
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m563a(ByteBuffer r2) {
        if (m562a(r2) == true) goto L5;
        byte[] r0 = new byte[r2.remaining()];
        a(r2, r0, 0);
        return r0;
    L5:
        return r2.array();
    }
}
