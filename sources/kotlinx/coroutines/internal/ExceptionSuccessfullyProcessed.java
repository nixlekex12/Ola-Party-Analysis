package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ExceptionSuccessfullyProcessed extends Exception {

    @NotNull
    public static final ExceptionSuccessfullyProcessed INSTANCE = null;

    static {
        INSTANCE = new ExceptionSuccessfullyProcessed();
    }

    private ExceptionSuccessfullyProcessed() {
    }
}
