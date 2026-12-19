package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.model.BidPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class t0 extends AdInternal implements com.vungle.ads.internal.presenter.n {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public t0(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.vungle.ads.internal.AdInternal
    @Nullable
    public b1 getAdSizeForAdRequest() {
        return null;
    }

    @Override // com.vungle.ads.internal.presenter.n
    @Nullable
    public List<String> getImpressionUrls() {
        BidPayload r0 = getBidPayload();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getImpression();
    }

    @Override // com.vungle.ads.internal.presenter.n
    @Nullable
    public String getPlacementRefId() {
        com.vungle.ads.internal.model.i r0 = getPlacement();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getReferenceId();
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdSize(@Nullable b1 r1) {
        return true;
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdTypeForPlacement(@NotNull com.vungle.ads.internal.model.i r2) {
        Intrinsics.checkNotNullParameter(r2, "placement");
        return r2.isNative();
    }
}
