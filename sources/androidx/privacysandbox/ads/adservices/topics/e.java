package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresExtension
@SuppressLint({"NewApi", "ClassVerificationFailure"})
@RestrictTo
public final class e extends TopicsManagerImplCommon {
    public e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Object r3 = j0.a(r2, TopicsManager.class);
        Intrinsics.checkNotNullExpressionValue(r3, "context.getSystemService…opicsManager::class.java)");
        super((TopicsManager) r3);
    }
}
