package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.MissingFieldException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k1 {
    @InternalSerializationApi
    public static final void a(int r2, int r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        ArrayList r0 = new ArrayList();
        int r5 = (~r2) & r3;
        int r6 = 0;
    L4:
        if (r6 >= 32) goto L10;
        if ((r5 & 1) == 0) goto L8;
        r0.add(r4.g(r6));
    L8:
        r5 = r5 >>> 1;
        r6 = r6 + 1;
        goto L4
    L10:
        throw new MissingFieldException(r0, r4.i());
    }
}
