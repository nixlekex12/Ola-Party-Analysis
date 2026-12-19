package kotlin.text;

import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface MatchResult {
    @NotNull
    e a();

    @NotNull
    List<String> b();

    @NotNull
    IntRange c();

    @NotNull
    String getValue();

    @Nullable
    MatchResult next();
}
