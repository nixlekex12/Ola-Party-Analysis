package com.squareup.wire;

import com.squareup.wire.WireEnum;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RuntimeEnumAdapter<E extends WireEnum> extends EnumAdapter<E> {
    private Method fromValueMethod;
    private final Class<E> javaType;

    public RuntimeEnumAdapter(@NotNull Class<E> r2) {
        Intrinsics.g(r2, "javaType");
        super(a.c(r2));
        this.javaType = r2;
    }

    private final Method getFromValueMethod() {
        Method r0 = this.fromValueMethod;
        if (r0 != null) goto L7;
        Method r1 = this.javaType.getMethod("fromValue", new Class[]{Integer.TYPE});
        this.fromValueMethod = r1;
        Intrinsics.d(r1, "javaType.getMethod(\"from…romValueMethod = it\n    }");
        return r1;
    L7:
        return r0;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof RuntimeEnumAdapter) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((RuntimeEnumAdapter) r2).getType(), getType()) == false) goto L7;
        return true;
    }

    @Override // com.squareup.wire.EnumAdapter
    @Nullable
    protected E fromValue(int r4) {
        Object r5 = getFromValueMethod().invoke(null, new Object[]{Integer.valueOf(r4)});
        if (r5 == null) goto L7;
        return (E) r5;
    L7:
        throw new TypeCastException("null cannot be cast to non-null type E");
    }

    public int hashCode() {
        c<?> r0 = getType();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }
}
