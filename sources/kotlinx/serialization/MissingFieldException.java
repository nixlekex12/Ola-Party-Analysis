package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public final class MissingFieldException extends SerializationException {

    @NotNull
    private final List<String> missingFields;

    @PublishedApi
    public MissingFieldException(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "missingField");
        this(r.e(r4), "Field '" + r4 + "' is required, but it was missing", null);
    }

    public MissingFieldException(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "missingField");
        Intrinsics.checkNotNullParameter(r5, "serialName");
        this(r.e(r4), "Field '" + r4 + "' is required for type with serial name '" + r5 + "', but it was missing", null);
    }

    public MissingFieldException(@NotNull List<String> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "missingFields");
        Intrinsics.checkNotNullParameter(r4, "serialName");
        if (r3.size() != 1) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("Field '");
        r0.append(r3.get(0));
        r0.append("' is required for type with serial name '");
        r0.append(r4);
        String r5 = "', but it was missing";
    L6:
        r0.append(r5);
        this(r3, r0.toString(), null);
        return;
    L5:
        r0 = new StringBuilder();
        r0.append("Fields ");
        r0.append(r3);
        r0.append(" are required for type with serial name '");
        r0.append(r4);
        r5 = "', but they were missing";
        goto L6
    }

    public MissingFieldException(@NotNull List<String> r2, @Nullable String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, "missingFields");
        super(r3, r4);
        this.missingFields = r2;
    }

    @NotNull
    public final List<String> getMissingFields() {
        return this.missingFields;
    }
}
