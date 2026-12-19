package kshark.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kshark.HeapObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    private final kshark.i a;

    public a(@NotNull kshark.i r2) {
        Intrinsics.checkNotNullParameter(r2, "graph");
        this.a = r2;
    }

    @NotNull
    public final Map<Long, Integer> a() {
        LinkedHashMap r0 = new LinkedHashMap();
        HeapObject.HeapClass r1 = this.a.b("sun.misc.Cleaner");
        if (r1 == null) goto L44;
        Iterator<HeapObject.HeapInstance> r2 = r1.m().iterator();
    L6:
        if (r2.hasNext() == false) goto L44;
        HeapObject.HeapInstance r3 = r2.next();
        kshark.h r4 = r3.l("sun.misc.Cleaner", "thunk");
        Long r5 = null;
        if (r4 == null) goto L12;
        kshark.j r6 = r4.c();
        if (r6 == null) goto L12;
        Long r7 = r6.d();
    L13:
        kshark.h r8 = r3.l("java.lang.ref.Reference", "referent");
        if (r8 == null) goto L18;
        kshark.j r9 = r8.c();
        if (r9 == null) goto L18;
        r5 = r9.d();
    L18:
        if (r7 == null) goto L6;
        if (r5 == null) goto L6;
        HeapObject r10 = r4.c().e();
        if ((r10 instanceof HeapObject.HeapInstance) == false) goto L6;
        HeapObject.HeapInstance r11 = (HeapObject.HeapInstance) r10;
        if (r11.t("libcore.util.NativeAllocationRegistry$CleanerThunk") == false) goto L6;
        kshark.h r12 = r11.l("libcore.util.NativeAllocationRegistry$CleanerThunk", "this$0");
        if (r12 == null) goto L6;
        if (r12.c().g() == false) goto L6;
        HeapObject r13 = r12.c().e();
        if ((r13 instanceof HeapObject.HeapInstance) == false) goto L6;
        HeapObject.HeapInstance r14 = (HeapObject.HeapInstance) r13;
        if (r14.t("libcore.util.NativeAllocationRegistry") == false) goto L6;
        Integer r15 = (Integer) r0.get(r5);
        int r16 = 0;
        if (r15 == null) goto L35;
        int r17 = r15.intValue();
    L36:
        kshark.h r18 = r14.l("libcore.util.NativeAllocationRegistry", "size");
        if (r18 == null) goto L43;
        kshark.j r19 = r18.c();
        if (r19 == null) goto L43;
        Long r20 = r19.c();
        if (r20 == null) goto L43;
        r16 = (int) r20.longValue();
    L43:
        r0.put(r5, Integer.valueOf(r17 + r16));
        goto L6
    L35:
        r17 = 0;
    L12:
        r7 = null;
    L44:
        return r0;
    }
}
