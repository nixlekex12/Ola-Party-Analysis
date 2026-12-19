package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonNames;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class JsonNamesMapKt {

    @NotNull
    private static final u.a<Map<String, Integer>> a = null;

    static {
        a = new u.a();
    }

    @NotNull
    public static final Map<String, Integer> a(@NotNull kotlinx.serialization.descriptors.f r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        int r0 = r8.f();
        Map<String, Integer> r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L21;
        List<Annotation> r4 = r8.h(r3);
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        Object r7 = r6.next();
        if ((r7 instanceof JsonNames) == false) goto L6;
        r5.add(r7);
        goto L6
    L10:
        JsonNames r9 = (JsonNames) kotlin.collections.r.G0(r5);
        if (r9 == null) goto L20;
        String[] r10 = r9.names();
        if (r10 == null) goto L20;
        int r11 = r10.length;
        int r12 = 0;
    L15:
        if (r12 >= r11) goto L20;
        String r13 = r10[r12];
        if (r2 != null) goto L19;
        r2 = t.a(r8.f());
    L19:
        Intrinsics.e(r2);
        b(r2, r8, r13, r3);
        r12 = r12 + 1;
    L20:
        r3 = r3 + 1;
        goto L3
    L21:
        if (r2 == null) goto L23;
        return r2;
    L23:
        return kotlin.collections.j0.h();
    }

    private static final void b(Map<String, Integer> r3, kotlinx.serialization.descriptors.f r4, String r5, int r6) {
        if (r3.containsKey(r5) == true) goto L7;
        r3.put(r5, Integer.valueOf(r6));
        return;
    L7:
        throw new JsonException("The suggested name '" + r5 + "' for property " + r4.g(r6) + " is already one of the names for property " + r4.g(((Number) kotlin.collections.j0.i(r3, r5)).intValue()) + " in " + r4);
    }

    @NotNull
    public static final u.a<Map<String, Integer>> c() {
        return a;
    }

    public static final int d(@NotNull kotlinx.serialization.descriptors.f r3, @NotNull kotlinx.serialization.json.a r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "json");
        Intrinsics.checkNotNullParameter(r5, "name");
        int r0 = r3.c(r5);
        if (r0 == (-3)) goto L6;
        return r0;
    L6:
        if (r4.g().j() == true) goto L8;
        return r0;
    L8:
        Integer r6 = (Integer) ((Map) kotlinx.serialization.json.u.a(r4).b(r3, a, new JsonNamesMapKt$getJsonNameIndex$alternativeNamesMap$1(r3))).get(r5);
        if (r6 != null) goto L11;
        return -3;
    L11:
        return r6.intValue();
    }

    public static final int e(@NotNull kotlinx.serialization.descriptors.f r1, @NotNull kotlinx.serialization.json.a r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "suffix");
        int r5 = d(r1, r2, r3);
        if (r5 == (-3)) goto L6;
        return r5;
    L6:
        throw new SerializationException(r1.i() + " does not contain element with name '" + r3 + '\'' + r4);
    }

    public static /* synthetic */ int f(kotlinx.serialization.descriptors.f r0, kotlinx.serialization.json.a r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = "";
    L6:
        return e(r0, r1, r2, r3);
    }
}
