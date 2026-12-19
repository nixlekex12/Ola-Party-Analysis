package com.joyy.hagorpc.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class p implements i, com.joyy.hagorpc.f {

    @NotNull
    public static final a e = null;

    @NotNull
    private final k a;

    @NotNull
    private final i b;

    @Nullable
    private Map<String, OneNotifyFrequencyHandler> c;

    @NotNull
    private final kotlinx.atomicfu.a d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public p(@NotNull k r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mFinalHandler");
        this.a = r2;
        this.b = r3;
        this.d = kotlinx.atomicfu.b.a(false);
        r2.x().a(this);
    }

    @Override // com.joyy.hagorpc.internal.i
    public void a(@NotNull com.joyy.hagorpc.z r13) {
        Intrinsics.checkNotNullParameter(r13, "bundle");
        com.joyy.hagorpc.h r0 = this.a.j();
        long r8 = r0.h(r13.c().a.a, r13.c().b);
        Map r1 = this.c;
        if (r1 == null) goto L10;
        Iterator r2 = r1.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        OneNotifyFrequencyHandler r3 = (OneNotifyFrequencyHandler) r1.get((String) r2.next());
        if (r3 == null) goto L6;
        r3.h(r8);
    L10:
        boolean r4 = false;
        if (this.d.a(true, false) == false) goto L23;
        if (r1 == null) goto L23;
        if (r1.size() <= 200) goto L23;
        Iterator r5 = r1.keySet().iterator();
    L17:
        if (r5.hasNext() == false) goto L23;
        String r6 = (String) r5.next();
        OneNotifyFrequencyHandler r7 = (OneNotifyFrequencyHandler) r1.get(r6);
        if (r7 == null) goto L17;
        if (r7.e() == true) goto L17;
        r1.remove(r6);
    L23:
        String r9 = r13.c().a.a;
        int r10 = r13.c().b;
        boolean r11 = r0.b(r9, r10);
        if (r11 == true) goto L26;
        r4 = r0.d(r9);
    L26:
        OneNotifyFrequencyHandler r12 = null;
        if (r1 == null) goto L32;
        if (r11 == false) goto L30;
        Object r14 = r1.get(r9 + "&&" + r10);
    L31:
        r12 = (OneNotifyFrequencyHandler) r14;
        goto L32
    L30:
        r14 = r1.get(r9);
    L32:
        if (r11 == true) goto L44;
        if (r4 == true) goto L44;
        if (r12 != null) goto L36;
    L38:
        if (r12 == null) goto L42;
        Map<String, OneNotifyFrequencyHandler> r15 = this.c;
        if (r15 == null) goto L42;
        OneNotifyFrequencyHandler r16 = r15.remove(r9);
    L42:
        this.b.a(r13);
        return;
    L36:
        if (r12.e() == false) goto L38;
        r12.a(r13);
        return;
    L44:
        if (r1 != null) goto L46;
        r1 = new HashMap();
        this.c = r1;
    L46:
        if (r12 != null) goto L52;
        k r17 = this.a;
        if (r11 == false) goto L50;
        r12 = new OneNotifyFrequencyHandler(r17, r9, r10, this.b, r8);
        r9 = r9 + "&&" + r10;
    L51:
        r1.put(r9, r12);
        goto L52
    L50:
        r12 = new OneNotifyFrequencyHandler(r17, r9, -1, this.b, r8);
    L52:
        r12.a(r13);
    }

    @Override // com.joyy.hagorpc.internal.i
    public void b(@NotNull List<com.joyy.hagorpc.z> r2) {
        Intrinsics.checkNotNullParameter(r2, "bundleList");
        Iterator<com.joyy.hagorpc.z> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        a(r3.next());
        goto L4
    }

    @Override // com.joyy.hagorpc.f
    public void onLowMemory() {
        this.d.d(true);
    }
}
