package kotlin.reflect;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b<R> extends a {
    R call(@NotNull Object... r1);

    R callBy(@NotNull Map<KParameter, ? extends Object> r1);

    @NotNull
    List<KParameter> getParameters();

    @NotNull
    p getReturnType();

    @NotNull
    List<Object> getTypeParameters();

    @Nullable
    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
