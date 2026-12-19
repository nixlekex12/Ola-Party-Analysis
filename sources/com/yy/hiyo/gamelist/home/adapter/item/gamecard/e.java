package com.yy.hiyo.gamelist.home.adapter.item.gamecard;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface e {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean a(e r0, Function0 r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = null;
        L7:
            if ((r3 & 2) == 0) goto L10;
            r2 = false;
        L10:
            return r0.g(r1, r2);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startUserTagAnim");
        }
    }

    boolean g(@Nullable Function0<Unit> r1, boolean r2);

    void i();

    void q();

    boolean r();
}
