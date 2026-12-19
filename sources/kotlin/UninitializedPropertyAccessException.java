package kotlin;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UninitializedPropertyAccessException extends RuntimeException {
    public UninitializedPropertyAccessException() {
    }

    public UninitializedPropertyAccessException(@Nullable String r1) {
        super(r1);
    }

    public UninitializedPropertyAccessException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public UninitializedPropertyAccessException(@Nullable Throwable r1) {
        super(r1);
    }
}
