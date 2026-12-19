package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class ViewGroupKt {
    @NotNull
    public static final Sequence<View> a(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.sequences.k.b(new ViewGroupKt$descendants$1(r2, null));
    }
}
