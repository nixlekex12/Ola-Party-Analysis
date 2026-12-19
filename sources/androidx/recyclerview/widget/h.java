package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static final Comparator<d> a = null;

    class a implements Comparator<d> {
        a() {
        }

        public int a(d r1, d r2) {
            return r1.a - r2.a;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(d r1, d r2) {
            return a(r1, r2);
        }
    }

    public static abstract class b {
        public b() {
        }

        public abstract boolean areContentsTheSame(int r1, int r2);

        public abstract boolean areItemsTheSame(int r1, int r2);

        @Nullable
        public Object getChangePayload(int r1, int r2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class c {
        private final int[] a;
        private final int b;

        c(int r1) {
            int[] r2 = new int[r1];
            this.a = r2;
            this.b = r2.length / 2;
        }

        int[] a() {
            return this.a;
        }

        int b(int r3) {
            return this.a[r3 + this.b];
        }

        void c(int r3, int r4) {
            this.a[r3 + this.b] = r4;
        }
    }

    static class d {
        public final int a;
        public final int b;
        public final int c;

        d(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        int a() {
            return this.a + this.c;
        }

        int b() {
            return this.b + this.c;
        }
    }

    public static class e {
        private final List<d> a;
        private final int[] b;
        private final int[] c;
        private final b d;
        private final int e;
        private final int f;
        private final boolean g;

        e(b r1, List<d> r2, int[] r3, int[] r4, boolean r5) {
            this.a = r2;
            this.b = r3;
            this.c = r4;
            Arrays.fill(r3, 0);
            Arrays.fill(r4, 0);
            this.d = r1;
            this.e = r1.getOldListSize();
            this.f = r1.getNewListSize();
            this.g = r5;
            a();
            e();
        }

        private void a() {
            if (this.a.isEmpty() == false) goto L5;
            d r0 = null;
        L6:
            if (r0 != null) goto L8;
        L11:
            this.a.add(0, new d(0, 0, 0));
        L12:
            this.a.add(new d(this.e, this.f, 0));
            return;
        L8:
            if (r0.a != 0) goto L11;
            if (r0.b == 0) goto L12;
        L5:
            r0 = this.a.get(0);
            goto L6
        }

        private void d(int r6) {
            int r0 = this.a.size();
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r1 >= r0) goto L19;
            d r3 = this.a.get(r1);
        L6:
            if (r2 >= r3.b) goto L18;
            if (this.c[r2] != 0) goto L17;
            if (this.d.areItemsTheSame(r6, r2) == false) goto L17;
            if (this.d.areContentsTheSame(r6, r2) == false) goto L14;
            int r4 = 8;
        L15:
            this.b[r6] = (r2 << 4) | r4;
            this.c[r2] = (r6 << 4) | r4;
            return;
        L14:
            r4 = 4;
        L17:
            r2 = r2 + 1;
            goto L6
        L18:
            r2 = r3.b();
            r1 = r1 + 1;
            goto L3
        }

        private void e() {
            Iterator<d> r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L14;
            d r1 = r0.next();
            int r2 = 0;
        L7:
            if (r2 >= r1.c) goto L4;
            int r3 = r1.a + r2;
            int r4 = r1.b + r2;
            if (this.d.areContentsTheSame(r3, r4) == false) goto L11;
            int r5 = 1;
        L12:
            this.b[r3] = (r4 << 4) | r5;
            this.c[r4] = (r3 << 4) | r5;
            r2 = r2 + 1;
            goto L7
        L11:
            r5 = 2;
            goto L12
        L14:
            if (this.g == false) goto L21;
            f();
            return;
        }

        private void f() {
            Iterator<d> r0 = this.a.iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L13;
            d r2 = r0.next();
        L7:
            if (r1 >= r2.a) goto L12;
            if (this.b[r1] != 0) goto L11;
            d(r1);
        L11:
            r1 = r1 + 1;
            goto L7
        L12:
            r1 = r2.a();
            goto L4
        }

        @Nullable
        private static g g(Collection<g> r2, int r3, boolean r4) {
            Iterator<g> r5 = r2.iterator();
        L4:
            if (r5.hasNext() == false) goto L10;
            g r0 = r5.next();
            if (r0.a != r3) goto L4;
            if (r0.c != r4) goto L4;
            r5.remove();
        L12:
            if (r5.hasNext() == false) goto L18;
            g r6 = r5.next();
            int r1 = r6.b;
            if (r4 == false) goto L16;
            int r7 = r1 - 1;
        L17:
            r6.b = r7;
            goto L12
        L16:
            r7 = r1 + 1;
            goto L17
        L18:
            return r0;
        L10:
            r0 = null;
            goto L12
        }

        public void b(@NonNull s r13) {
            if ((r13 instanceof androidx.recyclerview.widget.e) == false) goto L5;
            androidx.recyclerview.widget.e r14 = (androidx.recyclerview.widget.e) r13;
        L6:
            int r0 = this.e;
            ArrayDeque r1 = new ArrayDeque();
            int r2 = this.e;
            int r3 = this.f;
            int r4 = this.a.size() - 1;
        L7:
            if (r4 < 0) goto L38;
            d r6 = this.a.get(r4);
            int r7 = r6.a();
            int r8 = r6.b();
        L9:
            int r9 = 0;
            if (r2 <= r7) goto L20;
            r2 = r2 - 1;
            int r10 = this.b[r2];
            if ((r10 & 12) != 0) goto L13;
            r14.onRemoved(r2, 1);
            r0 = r0 - 1;
            goto L9
        L13:
            int r11 = r10 >> 4;
            g r12 = g(r1, r11, false);
            if (r12 != null) goto L15;
            r1.add(new g(r2, (r0 - r2) - 1, true));
            goto L9
        L15:
            int r15 = (r0 - r12.b) - 1;
            r14.onMoved(r2, r15);
            if ((r10 & 4) == 0) goto L9;
            r14.onChanged(r15, 1, this.d.getChangePayload(r2, r11));
        L20:
            if (r3 <= r8) goto L30;
            r3 = r3 - 1;
            int r16 = this.c[r3];
            if ((r16 & 12) != 0) goto L23;
            r14.onInserted(r2, 1);
            r0 = r0 + 1;
            goto L20
        L23:
            int r17 = r16 >> 4;
            g r18 = g(r1, r17, true);
            if (r18 == null) goto L25;
            r14.onMoved((r0 - r18.b) - 1, r2);
            if ((r16 & 4) == 0) goto L20;
            r14.onChanged(r2, 1, this.d.getChangePayload(r17, r3));
            goto L20
        L25:
            r1.add(new g(r3, r0 - r2, false));
            goto L20
        L30:
            int r5 = r6.a;
            int r19 = r6.b;
        L32:
            if (r9 >= r6.c) goto L37;
            if ((this.b[r5] & 15) != 2) goto L36;
            r14.onChanged(r5, 1, this.d.getChangePayload(r5, r19));
        L36:
            r5 = r5 + 1;
            r19 = r19 + 1;
            r9 = r9 + 1;
            goto L32
        L37:
            r2 = r6.a;
            r3 = r6.b;
            r4 = r4 - 1;
            goto L7
        L38:
            r14.a();
            return;
        L5:
            r14 = new androidx.recyclerview.widget.e(r13);
            goto L6
        }

        public void c(@NonNull RecyclerView.Adapter r2) {
            b(new androidx.recyclerview.widget.b(r2));
        }
    }

    public static abstract class f<T> {
        public f() {
        }

        public abstract boolean areContentsTheSame(@NonNull T r1, @NonNull T r2);

        public abstract boolean areItemsTheSame(@NonNull T r1, @NonNull T r2);

        @Nullable
        public Object getChangePayload(@NonNull T r1, @NonNull T r2) {
            return null;
        }
    }

    private static class g {
        int a;
        int b;
        boolean c;

        g(int r1, int r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    static class C0083h {
        int a;
        int b;
        int c;
        int d;

        public C0083h() {
        }

        public C0083h(int r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        int a() {
            return this.d - this.c;
        }

        int b() {
            return this.b - this.a;
        }
    }

    static class i {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        i() {
        }

        int a() {
            return Math.min(this.c - this.a, this.d - this.b);
        }

        boolean b() {
            if ((this.d - this.b) == (this.c - this.a)) goto L5;
            return true;
        L5:
            return false;
        }

        boolean c() {
            if ((this.d - this.b) <= (this.c - this.a)) goto L5;
            return true;
        L5:
            return false;
        }

        @NonNull
        d d() {
            if (b() == true) goto L5;
            int r1 = this.a;
            return new d(r1, this.b, this.c - r1);
        L5:
            if (this.e == false) goto L9;
            return new d(this.a, this.b, a());
        L9:
            if (c() == false) goto L13;
            return new d(this.a, this.b + 1, a());
        L13:
            return new d(this.a + 1, this.b, a());
        }
    }

    static {
        a = new a();
    }

    @Nullable
    private static i a(C0083h r11, b r12, c r13, c r14, int r15) {
        if (((r11.b() - r11.a()) % 2) != 0) goto L5;
        boolean r0 = true;
    L6:
        int r2 = r11.b() - r11.a();
        int r3 = -r15;
        int r4 = r3;
    L7:
        if (r4 > r15) goto L38;
        if (r4 == r3) goto L14;
        if (r4 != r15) goto L11;
    L13:
        int r5 = r14.b(r4 - 1);
        int r6 = r5 - 1;
    L15:
        int r7 = r11.d - ((r11.b - r6) - r4);
        if (r15 == 0) goto L20;
        if (r6 != r5) goto L20;
        int r8 = r7 + 1;
    L22:
        if (r6 <= r11.a) goto L28;
        if (r7 <= r11.c) goto L28;
        if (r12.areItemsTheSame(r6 - 1, r7 - 1) == false) goto L28;
        r6 = r6 - 1;
        r7 = r7 - 1;
    L28:
        r14.c(r4, r6);
        if (r0 == false) goto L37;
        int r9 = r2 - r4;
        if (r9 < r3) goto L37;
        if (r9 > r15) goto L37;
        if (r13.b(r9) < r6) goto L37;
        i r16 = new i();
        r16.a = r6;
        r16.b = r7;
        r16.c = r5;
        r16.d = r8;
        r16.e = true;
        return r16;
    L37:
        r4 = r4 + 2;
    L20:
        r8 = r7;
        goto L22
    L11:
        if (r14.b(r4 + 1) >= r14.b(r4 - 1)) goto L13;
    L14:
        r5 = r14.b(r4 + 1);
        r6 = r5;
        goto L15
    L38:
        return null;
    L5:
        r0 = false;
        goto L6
    }

    @NonNull
    public static e b(@NonNull b r1) {
        return c(r1, true);
    }

    @NonNull
    public static e c(@NonNull b r9, boolean r10) {
        int r0 = r9.getOldListSize();
        int r1 = r9.getNewListSize();
        ArrayList r4 = new ArrayList();
        ArrayList r2 = new ArrayList();
        r2.add(new C0083h(0, r0, 0, r1));
        int r3 = ((((r0 + r1) + 1) / 2) * 2) + 1;
        c r5 = new c(r3);
        c r6 = new c(r3);
        ArrayList r7 = new ArrayList();
    L4:
        if (r2.isEmpty() == true) goto L16;
        C0083h r8 = (C0083h) r2.remove(r2.size() - 1);
        i r11 = e(r8, r9, r5, r6);
        if (r11 != null) goto L8;
        r7.add(r8);
        goto L4
    L8:
        if (r11.a() <= 0) goto L11;
        r4.add(r11.d());
    L11:
        if (r7.isEmpty() == false) goto L13;
        C0083h r12 = new C0083h();
    L14:
        r12.a = r8.a;
        r12.c = r8.c;
        r12.b = r11.a;
        r12.d = r11.b;
        r2.add(r12);
        r8.b = r8.b;
        r8.d = r8.d;
        r8.a = r11.c;
        r8.c = r11.d;
        r2.add(r8);
        goto L4
    L13:
        r12 = (C0083h) r7.remove(r7.size() - 1);
        goto L14
    L16:
        Collections.sort(r4, a);
        return new e(r9, r4, r5.a(), r6.a(), r10);
    }

    @Nullable
    private static i d(C0083h r11, b r12, c r13, c r14, int r15) {
        boolean r2 = true;
        if ((Math.abs(r11.b() - r11.a()) % 2) == 1) goto L6;
        r2 = false;
    L6:
        int r0 = r11.b() - r11.a();
        int r3 = -r15;
        int r4 = r3;
    L7:
        if (r4 > r15) goto L39;
        if (r4 == r3) goto L14;
        if (r4 != r15) goto L11;
    L13:
        int r5 = r13.b(r4 - 1);
        int r6 = r5 + 1;
    L15:
        int r7 = (r11.c + (r6 - r11.a)) - r4;
        if (r15 == 0) goto L20;
        if (r6 != r5) goto L20;
        int r8 = r7 - 1;
    L22:
        if (r6 >= r11.b) goto L28;
        if (r7 >= r11.d) goto L28;
        if (r12.areItemsTheSame(r6, r7) == false) goto L28;
        r6 = r6 + 1;
        r7 = r7 + 1;
    L28:
        r13.c(r4, r6);
        if (r2 == false) goto L38;
        int r9 = r0 - r4;
        if (r9 < (r3 + 1)) goto L38;
        if (r9 > (r15 - 1)) goto L38;
        if (r14.b(r9) > r6) goto L38;
        i r16 = new i();
        r16.a = r5;
        r16.b = r8;
        r16.c = r6;
        r16.d = r7;
        r16.e = false;
        return r16;
    L38:
        r4 = r4 + 2;
    L20:
        r8 = r7;
        goto L22
    L11:
        if (r13.b(r4 + 1) <= r13.b(r4 - 1)) goto L13;
    L14:
        r5 = r13.b(r4 + 1);
        r6 = r5;
        goto L15
    L39:
        return null;
    }

    @Nullable
    private static i e(C0083h r4, b r5, c r6, c r7) {
        if (r4.b() >= 1) goto L5;
    L16:
        return null;
    L5:
        if (r4.a() < 1) goto L16;
        int r0 = ((r4.b() + r4.a()) + 1) / 2;
        r6.c(1, r4.a);
        r7.c(1, r4.b);
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L16;
        i r3 = d(r4, r5, r6, r7, r2);
        if (r3 != null) goto L11;
        i r8 = a(r4, r5, r6, r7, r2);
        if (r8 != null) goto L14;
        r2 = r2 + 1;
        goto L8
    L14:
        return r8;
    L11:
        return r3;
    }
}
