package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalPathApi
public interface m {
    void a(@NotNull Function2<? super Path, ? super IOException, ? extends FileVisitResult> r1);

    void b(@NotNull Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> r1);

    void c(@NotNull Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> r1);

    void d(@NotNull Function2<? super Path, ? super IOException, ? extends FileVisitResult> r1);
}
