package kotlin.jvm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.z;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
public final class a {
    @JvmName
    @NotNull
    public static final <T> Class<T> a(@NotNull c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Class<T> r2 = (Class<T>) ((o) r1).e();
        Intrinsics.f(r2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return r2;
    }

    @NotNull
    public static final <T> Class<T> b(@NotNull c<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Class<T> r4 = (Class<T>) ((o) r3).e();
        if (r4.isPrimitive() == true) goto L6;
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return r4;
    L6:
        String r0 = r4.getName();
        switch(r0.hashCode()) {
            case -1325958191: goto L42;
            case 104431: goto L38;
            case 3039496: goto L34;
            case 3052374: goto L30;
            case 3327612: goto L26;
            case 3625364: goto L22;
            case 64711720: goto L18;
            case 97526364: goto L14;
            case 109413500: goto L10;
            default: goto L45;
        };
    L45:
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return r4;
    L10:
        if (r0.equals("short") == false) goto L45;
        r4 = (Class<T>) Short.class;
        goto L45
    L14:
        if (r0.equals("float") == false) goto L45;
        r4 = (Class<T>) Float.class;
        goto L45
    L18:
        if (r0.equals("boolean") == false) goto L45;
        r4 = (Class<T>) Boolean.class;
        goto L45
    L22:
        if (r0.equals("void") == false) goto L45;
        r4 = (Class<T>) Void.class;
        goto L45
    L26:
        if (r0.equals("long") == false) goto L45;
        r4 = (Class<T>) Long.class;
        goto L45
    L30:
        if (r0.equals("char") == false) goto L45;
        r4 = (Class<T>) Character.class;
        goto L45
    L34:
        if (r0.equals("byte") == false) goto L45;
        r4 = (Class<T>) Byte.class;
        goto L45
    L38:
        if (r0.equals("int") == false) goto L45;
        r4 = (Class<T>) Integer.class;
        goto L45
    L42:
        if (r0.equals("double") == false) goto L45;
        r4 = (Class<T>) Double.class;
        goto L45
    }

    @JvmName
    @NotNull
    public static final <T> c<T> c(@NotNull Class<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return z.b(r1);
    }
}
