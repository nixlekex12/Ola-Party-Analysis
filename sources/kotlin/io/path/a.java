package kotlin.io.path;

import java.nio.file.Path;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalPathApi
public interface a {
    @NotNull
    CopyActionResult a(@NotNull Path r1, @NotNull Path r2, boolean r3);
}
