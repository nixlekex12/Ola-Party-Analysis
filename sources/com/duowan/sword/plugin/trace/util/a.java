package com.duowan.sword.plugin.trace.util;

import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.trace.core.AppMethodBeat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.util.a$a, reason: collision with other inner class name */
    class C0313a implements Comparator<com.duowan.sword.plugin.trace.items.a> {
        C0313a() {
        }

        public int a(com.duowan.sword.plugin.trace.items.a r2, com.duowan.sword.plugin.trace.items.a r3) {
            return Integer.compare((r3.c + 1) * r3.b, (r2.c + 1) * r2.b);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.duowan.sword.plugin.trace.items.a r1, com.duowan.sword.plugin.trace.items.a r2) {
            return a(r1, r2);
        }
    }

    public interface b {
        int a();

        boolean b(long r1, int r3);

        void c(List<com.duowan.sword.plugin.trace.items.a> r1, int r2);
    }

    public static final class c {
        com.duowan.sword.plugin.trace.items.a a;
        c b;
        LinkedList<c> c;

        c(com.duowan.sword.plugin.trace.items.a r2, c r3) {
            this.c = new LinkedList();
            this.a = r2;
            this.b = r3;
        }

        static /* bridge */ /* synthetic */ void a(c r0, c r1) {
            r0.c(r1);
        }

        static /* bridge */ /* synthetic */ int b(c r0) {
            return r0.d();
        }

        private void c(c r2) {
            this.c.addFirst(r2);
        }

        private int d() {
            com.duowan.sword.plugin.trace.items.a r0 = this.a;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.c;
        }
    }

    private static int a(LinkedList<com.duowan.sword.plugin.trace.items.a> r3, com.duowan.sword.plugin.trace.items.a r4) {
        boolean r0 = AppMethodBeat.isDev;
        com.duowan.sword.plugin.trace.items.a r1 = null;
        if (r3.isEmpty() == true) goto L5;
        r1 = r3.peek();
    L5:
        if (r1 != null) goto L7;
    L16:
        r3.push(r4);
        return r4.b;
    L7:
        if (r1.a != r4.a) goto L16;
        int r2 = r1.c;
        int r5 = r4.c;
        if (r2 != r5) goto L16;
        if (r5 == 0) goto L16;
        int r6 = r4.b;
        if (r6 != 5000) goto L14;
        r6 = r1.b;
    L14:
        r4.b = r6;
        r1.a(r6);
        return r1.b;
    }

    private static int b(long r2) {
        return (int) ((r2 >> 43) & 1048575);
    }

    private static long c(long r2) {
        return r2 & 8796093022207L;
    }

    public static String d(List<com.duowan.sword.plugin.trace.items.a> r7, long r8) {
        StringBuilder r0 = new StringBuilder();
        long r9 = (long) (r8 * 0.3f);
        LinkedList r1 = new LinkedList();
        Iterator<com.duowan.sword.plugin.trace.items.a> r2 = r7.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        com.duowan.sword.plugin.trace.items.a r3 = r2.next();
        if (r3.b < r9) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Collections.sort(r1, new C0313a());
        if (r1.isEmpty() == false) goto L14;
        if (r7.isEmpty() == true) goto L14;
        r1.add(r7.get(0));
    L18:
        Iterator r10 = r1.iterator();
        if (r10.hasNext() == false) goto L22;
        r0.append(((com.duowan.sword.plugin.trace.items.a) r10.next()).a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L22:
        return r0.toString();
    L14:
        if (r1.size() <= 1) goto L18;
        if (((com.duowan.sword.plugin.trace.items.a) r1.peek()).a != 1048574) goto L18;
        r1.removeFirst();
        goto L18
    }

    private static boolean e(long r3) {
        if (((r3 >> 63) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static long f(LinkedList<com.duowan.sword.plugin.trace.items.a> r6, StringBuilder r7, StringBuilder r8) {
        r8.append("|*\t\tTraceStack:");
        r8.append("\n");
        r8.append("|*\t\t[id count cost]");
        r8.append("\n");
        Iterator<com.duowan.sword.plugin.trace.items.a> r9 = r6.iterator();
        long r0 = 0;
    L4:
        if (r9.hasNext() == false) goto L8;
        com.duowan.sword.plugin.trace.items.a r2 = r9.next();
        r7.append(r2.toString());
        r7.append('\n');
        r8.append("|*\t\t");
        r8.append(r2.b());
        r8.append('\n');
        int r3 = r2.b;
        if (r0 >= r3) goto L4;
        r0 = r3;
        goto L4
    L8:
        return r0;
    }

    public static int g(LinkedList<com.duowan.sword.plugin.trace.items.a> r6, c r7) {
        ListIterator<com.duowan.sword.plugin.trace.items.a> r8 = r6.listIterator(0);
        c r1 = null;
        int r2 = 0;
    L4:
        if (r8.hasNext() == false) goto L28;
        c r3 = new c(r8.next(), r1);
        r2 = r2 + 1;
        if (r1 == null) goto L8;
    L11:
        int r4 = c.b(r3);
        if (r1 == null) goto L26;
        if (r4 == 0) goto L26;
        if (c.b(r1) < r4) goto L25;
    L17:
        if (r1 == null) goto L21;
        if (c.b(r1) <= r4) goto L21;
        r1 = r1.b;
    L21:
        if (r1 == null) goto L27;
        c r5 = r1.b;
        if (r5 == null) goto L27;
        r3.b = r5;
        r1 = r1.b;
    L27:
        r1 = r3;
    L25:
        c.a(r1, r3);
    L26:
        c.a(r7, r3);
        goto L27
    L8:
        if (c.b(r3) == 0) goto L11;
        s.b("Sword.TraceDataUtils", "[stackToTree] begin error! why the first node'depth is not 0!", new Object[0]);
        return 0;
    L28:
        return r2;
    }

    public static void h(long[] r20, LinkedList<com.duowan.sword.plugin.trace.items.a> r21, boolean r22, long r23) {
        LinkedList r2 = new LinkedList();
        boolean r3 = !r22;
        int r4 = r20.length;
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r6 >= r4) goto L43;
        long r11 = r20[r6];
        if (0 == r11) goto L41;
        if (r22 == false) goto L18;
        if (e(r11) == true) goto L13;
    L15:
        if (r3 == true) goto L18;
        s.a("Sword.TraceDataUtils", "never begin! pass this method[%s]", new Object[]{Integer.valueOf(b(r11))});
        goto L41
    L13:
        if (1048574 != b(r11)) goto L15;
        r3 = true;
    L18:
        if (e(r11) == true) goto L20;
        int r13 = b(r11);
        if (r2.isEmpty() == true) goto L40;
        long r17 = ((Long) r2.pop()).longValue();
        r7 = r7 - 1;
        LinkedList r14 = new LinkedList();
        r14.add(Long.valueOf(r17));
    L26:
        int r15 = b(r17);
        if (r15 == r13) goto L31;
        if (r2.isEmpty() == true) goto L31;
        s.i("Sword.TraceDataUtils", "pop inMethodId[%s] to continue match ouMethodId[%s]", new Object[]{Integer.valueOf(r15), Integer.valueOf(r13)});
        r17 = ((Long) r2.pop()).longValue();
        r7 = r7 - 1;
        r14.add(Long.valueOf(r17));
    L31:
        if (r15 != r13) goto L33;
    L35:
        long r10 = c(r11) - c(r17);
        if (r10 < 0) goto L37;
        a(r21, new com.duowan.sword.plugin.trace.items.a(r13, (int) r10, r7));
        goto L41
    L37:
        s.b("Sword.TraceDataUtils", "[structuredDataToStack] trace during invalid:%d", new Object[]{Long.valueOf(r10)});
        r2.clear();
        r21.clear();
        return;
    L33:
        if (r15 != 1048574) goto L35;
        s.b("Sword.TraceDataUtils", "inMethodId[%s] != outMethodId[%s] throw this outMethodId!", new Object[]{Integer.valueOf(r15), Integer.valueOf(r13)});
        r2.addAll(r14);
        r7 = r7 + r2.size();
        goto L41
    L40:
        s.i("Sword.TraceDataUtils", "[structuredDataToStack] method[%s] not found in! ", new Object[]{Integer.valueOf(r13)});
        goto L41
    L20:
        if (b(r11) != 1048574) goto L22;
        r7 = 0;
    L22:
        r7 = r7 + 1;
        r2.push(Long.valueOf(r11));
    L41:
        r6 = r6 + 1;
    L43:
        if (r2.isEmpty() == true) goto L49;
        if (r22 == false) goto L49;
        long r5 = ((Long) r2.pop()).longValue();
        int r0 = b(r5);
        boolean r8 = e(r5);
        long r9 = c(r5) + AppMethodBeat.getDiffTime();
        s.i("Sword.TraceDataUtils", "[structuredDataToStack] has never out method[%s], isIn:%s, inTime:%s, endTime:%s,rawData size:%s", new Object[]{Integer.valueOf(r0), Boolean.valueOf(r8), Long.valueOf(r9), Long.valueOf(r23), Integer.valueOf(r2.size())});
        if (r8 == false) goto L47;
        a(r21, new com.duowan.sword.plugin.trace.items.a(r0, (int) (r23 - r9), r2.size()));
        goto L43
    L47:
        s.b("Sword.TraceDataUtils", "[structuredDataToStack] why has out Method[%s]? is wrong! ", new Object[]{Integer.valueOf(r0)});
    L49:
        c r1 = new c(null, null);
        s.f("Sword.TraceDataUtils", "stackToTree: count=%s", new Object[]{Integer.valueOf(g(r21, r1))});
        r21.clear();
        i(r1, r21);
    }

    private static void i(c r3, LinkedList<com.duowan.sword.plugin.trace.items.a> r4) {
        int r0 = 0;
    L4:
        if (r0 >= r3.c.size()) goto L15;
        c r1 = r3.c.get(r0);
        if (r1 == null) goto L14;
        com.duowan.sword.plugin.trace.items.a r2 = r1.a;
        if (r2 == null) goto L12;
        r4.add(r2);
    L12:
        if (r1.c.isEmpty() == true) goto L14;
        i(r1, r4);
    L14:
        r0 = r0 + 1;
        goto L4
    }

    public static void j(List<com.duowan.sword.plugin.trace.items.a> r5, int r6, b r7) {
        if (r6 >= 0) goto L5;
        r5.clear();
        return;
    L5:
        int r0 = r5.size();
        int r1 = 1;
    L6:
        if (r0 <= r6) goto L17;
        ListIterator<com.duowan.sword.plugin.trace.items.a> r2 = r5.listIterator(r5.size());
    L9:
        if (r2.hasPrevious() == false) goto L15;
        if (r7.b(r2.previous().b, r1) == false) goto L9;
        r2.remove();
        r0 = r0 - 1;
        if (r0 > r6) goto L9;
        return;
    L15:
        r0 = r5.size();
        r1 = r1 + 1;
        if (r7.a() >= r1) goto L6;
    L17:
        int r3 = r5.size();
        if (r3 <= r6) goto L30;
        r7.c(r5, r3);
        return;
    }
}
