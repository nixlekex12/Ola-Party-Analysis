package tv.athena.service.api.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.core.sly.c;
import tv.athena.service.api.ConnectStatus;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class SvcStateEvent implements c {

    @NotNull
    private final ConnectStatus status;

    public SvcStateEvent(@NotNull ConnectStatus r2) {
        Intrinsics.g(r2, "status");
        this.status = r2;
    }

    @NotNull
    public final ConnectStatus getStatus() {
        return this.status;
    }
}
