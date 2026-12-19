package com.yy.hiyo.translate.base;

import com.hgrouter.service.b;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.translate.base.data.bean.JTransTextData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends b {

    /* JADX INFO: renamed from: com.yy.hiyo.translate.base.a$a, reason: collision with other inner class name */
    public static final class C2386a {
        public static /* synthetic */ JTransTextData a(a r0, String r1, String r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L7;
            r2 = SystemUtils.f();
            Intrinsics.checkNotNullExpressionValue(r2, "getLang()");
        L7:
            return r0.W9(r1, r2);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transTextData");
        }

        public static /* synthetic */ void b(a r0, String r1, String r2, com.yy.hiyo.translate.base.callback.a r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = SystemUtils.f();
            Intrinsics.checkNotNullExpressionValue(r2, "getLang()");
        L6:
            r0.wo(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
    }

    @NotNull
    JTransTextData W9(@NotNull String r1, @NotNull String r2);

    void wo(@NotNull String r1, @NotNull String r2, @Nullable com.yy.hiyo.translate.base.callback.a r3);
}
