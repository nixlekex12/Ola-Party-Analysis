package kshark.internal;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kshark.HeapObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m {

    @NotNull
    private final kshark.i a;

    public m(@NotNull kshark.i r2) {
        Intrinsics.checkNotNullParameter(r2, "graph");
        this.a = r2;
    }

    public final int a(long r12) {
        HeapObject r13 = this.a.j(r12);
        Long r0 = null;
        int r1 = 0;
        if ((r13 instanceof HeapObject.HeapInstance) == false) goto L17;
        HeapObject.HeapInstance r14 = (HeapObject.HeapInstance) r13;
        if (Intrinsics.c(r14.r(), "java.lang.String") == false) goto L58;
        kshark.h r15 = r14.l("java.lang.String", "value");
        if (r15 == null) goto L11;
        kshark.j r16 = r15.c();
        if (r16 == null) goto L11;
        r0 = r16.d();
    L11:
        int r17 = r14.n();
        if (r0 == null) goto L57;
        r1 = a(r0.longValue());
    L57:
        return r17 + r1;
    L58:
        return r14.n();
    L17:
        if ((r13 instanceof HeapObject.HeapObjectArray) == false) goto L44;
        HeapObject.HeapObjectArray r18 = (HeapObject.HeapObjectArray) r13;
        if (k.a(r18) == false) goto L61;
        long[] r19 = r18.o().a();
        int r110 = r19.length * this.a.e();
        int r2 = r19.length;
        int r3 = 0;
    L22:
        if (r3 >= r2) goto L30;
        long r7 = r19[r3];
        if (r7 == 0) goto L26;
        boolean r9 = true;
    L27:
        if (r9 == true) goto L28;
        r3 = r3 + 1;
        goto L22
    L28:
        r0 = Long.valueOf(r7);
        goto L30
    L26:
        r9 = false;
    L30:
        if (r0 == null) goto L60;
        int r4 = a(r0.longValue());
        int r5 = r19.length;
        int r6 = 0;
        int r8 = 0;
    L32:
        if (r6 >= r5) goto L59;
        if (r19[r6] == 0) goto L36;
        boolean r10 = true;
    L37:
        if (r10 == false) goto L39;
        r8 = r8 + 1;
    L39:
        r6 = r6 + 1;
        goto L32
    L36:
        r10 = false;
        goto L37
    L59:
        return r110 + (r4 * r8);
    L60:
        return r110;
    L61:
        return r18.m();
    L44:
        if ((r13 instanceof HeapObject.b) == false) goto L47;
        return ((HeapObject.b) r13).l();
    L47:
        if ((r13 instanceof HeapObject.HeapClass) == false) goto L51;
        return r13.h();
    L51:
        throw new NoWhenBranchMatchedException();
    }
}
