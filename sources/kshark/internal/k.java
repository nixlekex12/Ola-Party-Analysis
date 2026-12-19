package kshark.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kshark.HeapObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k {

    @NotNull
    private static final List<String> a = null;

    static {
        Set r0 = s0.h(new kotlin.reflect.c[]{z.b(Boolean.TYPE), z.b(Character.TYPE), z.b(Float.TYPE), z.b(Double.TYPE), z.b(Byte.TYPE), z.b(Short.TYPE), z.b(Integer.TYPE), z.b(Long.TYPE)});
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(kotlin.jvm.a.b((kotlin.reflect.c) r2.next()).getName() + "[]");
        goto L4
    L6:
        a = r1;
    }

    public static final boolean a(@NotNull HeapObject.HeapObjectArray r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return a.contains(r1.k());
    }
}
