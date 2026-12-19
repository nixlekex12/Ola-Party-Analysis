package com.yy.base.coroutine;

import androidx.annotation.Keep;
import kotlin.j;
import kotlin.k;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class YYTaskDispatchers {

    @NotNull
    public static final YYTaskDispatchers INSTANCE = null;

    @NotNull
    private static final CoroutineDispatcher MAIN = null;

    @NotNull
    private static final j getSwitch$delegate = null;

    static {
        INSTANCE = new YYTaskDispatchers();
        MAIN = i.f;
        getSwitch$delegate = k.b(YYTaskDispatchers$getSwitch$2.INSTANCE);
    }

    private YYTaskDispatchers() {
    }

    private final boolean getGetSwitch() {
        return ((Boolean) getSwitch$delegate.getValue()).booleanValue();
    }

    @NotNull
    public final CoroutineDispatcher getCPU() {
        if (getGetSwitch() == false) goto L6;
        return g.f;
    L6:
        return s0.a();
    }

    @NotNull
    public final CoroutineDispatcher getIO() {
        if (getGetSwitch() == false) goto L6;
        return g.f;
    L6:
        return s0.b();
    }

    @NotNull
    public final CoroutineDispatcher getMAIN() {
        return MAIN;
    }
}
