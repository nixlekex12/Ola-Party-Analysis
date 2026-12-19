package com.yy.im.chatim;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.hiyo.im.base.data.a;
import com.yy.hiyo.im.base.data.b;
import com.yy.hiyo.im.base.data.g;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a<CONTENT extends com.yy.hiyo.im.base.data.a, PUSH extends com.yy.hiyo.im.base.data.b, T extends com.yy.hiyo.im.base.data.g<CONTENT, PUSH>> {
    public a() {
    }

    private final Type[] b(Class<?> r5) {
        Type[] r0 = r5.getGenericInterfaces();
        Intrinsics.checkNotNullExpressionValue(r0, "types");
        if (r0.length != 0) goto L5;
        boolean r1 = true;
    L7:
        if ((!r1) == false) goto L11;
        Type r6 = r0[0];
        if ((r6 instanceof ParameterizedType) == true) goto L13;
    L14:
        ParameterizedType r7 = null;
    L15:
        if (r7 != null) goto L17;
        return null;
    L17:
        return r7.getActualTypeArguments();
    L13:
        r7 = (ParameterizedType) r6;
        goto L15
    L11:
        r6 = r5.getGenericSuperclass();
        if ((r6 instanceof ParameterizedType) == false) goto L14;
    L5:
        r1 = false;
        goto L7
    }

    @NotNull
    public abstract T a();

    @Nullable
    public T c(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "msgItem");
        T r0 = (T) a();
        r0.d(r2);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public T d(@NotNull com.yy.hiyo.im.base.o r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        com.yy.hiyo.im.base.data.f r0 = (T) a();
        Type[] r1 = b(getClass());
        if (r1 == null) goto L5;
        String r2 = r5.d();
        if (r2 == null) goto L13;
        r0.c((com.yy.hiyo.im.base.data.a) com.yy.base.utils.json.a.k(r2, r1[0]));
    L13:
        String r3 = r5.h();
        if (r3 == null) goto L16;
        r0.e((com.yy.hiyo.im.base.data.b) com.yy.base.utils.json.a.k(r3, r1[1]));
    L16:
        r0.b(r5);
        return r0;
    L5:
        if (com.yy.base.g.f == true) goto L9;
        return null;
    L9:
        throw new IllegalArgumentException("检查 parseMsg 类型");
    }
}
