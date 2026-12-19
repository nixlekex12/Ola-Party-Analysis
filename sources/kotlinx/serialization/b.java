package kotlinx.serialization;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface b<T> {
    T deserialize(@NotNull kotlinx.serialization.encoding.e r1);

    @NotNull
    kotlinx.serialization.descriptors.f getDescriptor();
}
