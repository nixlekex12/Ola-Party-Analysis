package kotlinx.serialization;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface j extends f {
    @NotNull
    <T> String c(@NotNull g<? super T> r1, T r2);

    <T> T d(@NotNull b<T> r1, @NotNull String r2);
}
