package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata
public final class l {
    @RequiresApi
    @NotNull
    public static final <R, E extends Throwable> OutcomeReceiver a(@NotNull kotlin.coroutines.c<? super R> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new ContinuationOutcomeReceiver(r1);
    }
}
