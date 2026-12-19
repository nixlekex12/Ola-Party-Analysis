package com.facebook.appevents.cloudbridge;

import com.facebook.internal.z0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
final class AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1 extends Lambda implements Function2<String, Integer, Unit> {
    final /* synthetic */ List<Map<String, Object>> $processedEvents;

    /* JADX WARN: Multi-variable type inference failed */
    AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(List<? extends Map<String, ? extends Object>> r1) {
        this.$processedEvents = r1;
        super(2);
    }

    public static /* synthetic */ void a(Integer r0, List r1) {
        m14invoke$lambda0(r0, r1);
    }

    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    private static final void m14invoke$lambda0(Integer r2, List r3) {
        Intrinsics.checkNotNullParameter(r3, "$processedEvents");
        if (r.Y(AppEventsConversionsAPITransformerWebRequests.b(), r2) == true) goto L6;
        AppEventsConversionsAPITransformerWebRequests.a.g(r2, r3, 5);
        return;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String r1, Integer r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable String r2, @Nullable final Integer r3) {
        z0 r4 = z0.a;
        final List<Map<String, Object>> r5 = this.$processedEvents;
        z0.E0(new d(r3, r5));
    }
}
