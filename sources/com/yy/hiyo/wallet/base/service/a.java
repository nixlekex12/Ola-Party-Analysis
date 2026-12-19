package com.yy.hiyo.wallet.base.service;

import com.yy.hiyo.wallet.base.service.guide.PropGuideData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.service.a$a, reason: collision with other inner class name */
    public static final class C2469a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, Function2 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.b(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickItemEntryWithCallback");
        }
    }

    @NotNull
    PropGuideData a();

    void b(@Nullable Function2<? super Long, ? super String, Unit> r1);

    void c();

    void d();
}
