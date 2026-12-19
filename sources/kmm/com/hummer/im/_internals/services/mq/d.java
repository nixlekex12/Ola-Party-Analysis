package kmm.com.hummer.im._internals.services.mq;

import java.util.List;
import kmm.com.hummer.im._internals.proto.ImProto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    private final List<ImProto.c> a;
    private final boolean b;

    @Nullable
    private final Long c;

    public d(@NotNull List<ImProto.c> r2, boolean r3, @Nullable Long r4) {
        Intrinsics.checkNotNullParameter(r2, "messages");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final boolean a() {
        return this.b;
    }

    @Nullable
    public final Long b() {
        return this.c;
    }

    @NotNull
    public final List<ImProto.c> c() {
        return this.a;
    }
}
