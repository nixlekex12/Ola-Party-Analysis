package com.vungle.ads.internal;

import android.content.Context;
import com.tradplus.ads.vungle.BuildConfig;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.bidding.BidTokenEncoder;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleInternal {
    public VungleInternal() {
    }

    public static /* synthetic */ String a(kotlin.j r0) {
        return m100getAvailableBidTokens$lambda3(r0);
    }

    /* JADX INFO: renamed from: getAvailableBidTokens$lambda-0, reason: not valid java name */
    private static final com.vungle.ads.internal.util.d m97getAvailableBidTokens$lambda0(kotlin.j<com.vungle.ads.internal.util.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: getAvailableBidTokens$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m98getAvailableBidTokens$lambda1(kotlin.j<com.vungle.ads.internal.executor.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: getAvailableBidTokens$lambda-2, reason: not valid java name */
    private static final BidTokenEncoder m99getAvailableBidTokens$lambda2(kotlin.j<BidTokenEncoder> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: getAvailableBidTokens$lambda-3, reason: not valid java name */
    private static final String m100getAvailableBidTokens$lambda3(kotlin.j r1) {
        Intrinsics.checkNotNullParameter(r1, "$bidTokenEncoder$delegate");
        return m99getAvailableBidTokens$lambda2(r1).encode();
    }

    @Nullable
    public final String getAvailableBidTokens(@NotNull final Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        if (VungleAds.Companion.isInitialized() == true) goto L5;
        com.vungle.ads.internal.privacy.a r0 = com.vungle.ads.internal.privacy.a.INSTANCE;
        Context r1 = r5.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context.applicationContext");
        r0.init(r1);
    L5:
        ServiceLocator.Companion r2 = ServiceLocator.Companion;
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r4 = k.a(r3, new VungleInternal$getAvailableBidTokens$$inlined$inject$1(r5));
        kotlin.j r6 = k.a(r3, new VungleInternal$getAvailableBidTokens$$inlined$inject$2(r5));
        final kotlin.j r7 = k.a(r3, new VungleInternal$getAvailableBidTokens$$inlined$inject$3(r5));
        return (String) new com.vungle.ads.internal.executor.b(m98getAvailableBidTokens$lambda1(r6).getApiExecutor().submit(new j(r7))).get(m97getAvailableBidTokens$lambda0(r4).getTimeout(), TimeUnit.MILLISECONDS);
    }

    @NotNull
    public final String getSdkVersion() {
        return BuildConfig.NETWORK_VERSION;
    }
}
