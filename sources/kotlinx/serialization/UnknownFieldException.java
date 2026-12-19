package kotlinx.serialization;

import kotlin.Metadata;
import kotlin.PublishedApi;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class UnknownFieldException extends SerializationException {
    public UnknownFieldException(int r3) {
        this("An unknown field for index " + r3);
    }

    public UnknownFieldException(@Nullable String r1) {
        super(r1);
    }
}
