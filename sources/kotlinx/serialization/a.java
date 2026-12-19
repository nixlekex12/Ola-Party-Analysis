package kotlinx.serialization;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface a extends f {
    @NotNull
    <T> byte[] b(@NotNull g<? super T> r1, T r2);

    <T> T e(@NotNull b<T> r1, @NotNull byte[] r2);
}
