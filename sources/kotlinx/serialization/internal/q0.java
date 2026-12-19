package kotlinx.serialization.internal;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class q0 {
    @Deprecated
    @InternalSerializationApi
    @NotNull
    public static final Set<String> a(@NotNull kotlinx.serialization.descriptors.f r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return j1.a(r1);
    }
}
