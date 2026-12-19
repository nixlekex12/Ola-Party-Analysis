package tv.athena.live.api;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IAthDnsHostResolve {
    void onPreResolveHost(@NotNull ArrayList<String> r1);

    @NotNull
    AthDnsHostInfo onResolveHost(@NotNull String r1);
}
