package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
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
public final class f extends TopicsManagerImplCommon {
    public f(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Object r3 = j0.a(r2, TopicsManager.class);
        Intrinsics.checkNotNullExpressionValue(r3, "context.getSystemService…opicsManager::class.java)");
        super((TopicsManager) r3);
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    @NotNull
    public GetTopicsRequest c(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        GetTopicsRequest r4 = new GetTopicsRequest.Builder().setAdsSdkName(r3.a()).setShouldRecordObservation(r3.b()).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder()\n            .s…ion)\n            .build()");
        return r4;
    }
}
