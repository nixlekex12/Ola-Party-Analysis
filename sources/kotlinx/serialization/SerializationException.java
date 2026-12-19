package kotlinx.serialization;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class SerializationException extends IllegalArgumentException {
    public SerializationException() {
    }

    public SerializationException(@Nullable String r1) {
        super(r1);
    }

    public SerializationException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    public SerializationException(@Nullable Throwable r1) {
        super(r1);
    }
}
