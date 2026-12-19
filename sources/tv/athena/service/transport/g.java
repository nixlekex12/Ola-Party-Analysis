package tv.athena.service.transport;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface g {
    void a(@NotNull c r1, @Nullable Function2<? super Long, ? super d, Unit> r2, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3);

    void b(@NotNull h r1);

    void c(@NotNull Set<String> r1, @Nullable Function2<? super Long, ? super f, Unit> r2, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3);

    void d(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super e, Unit> r3, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4);

    void e(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super f, Unit> r3, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4);

    void f(@NotNull h r1);

    void g(@NotNull Set<String> r1, @Nullable Function2<? super Long, ? super e, Unit> r2, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3);
}
