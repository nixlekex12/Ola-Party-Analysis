package kotlin.jvm;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class KotlinReflectionNotSupportedError extends Error {
    public KotlinReflectionNotSupportedError() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public KotlinReflectionNotSupportedError(@Nullable String r1) {
        super(r1);
    }

    public KotlinReflectionNotSupportedError(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public KotlinReflectionNotSupportedError(@Nullable Throwable r1) {
        super(r1);
    }
}
