package com.vungle.ads.internal.load;

import com.vungle.ads.internal.network.VungleApiClient;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class l {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final VungleApiClient apiClient;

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

    public l(@NotNull VungleApiClient r2) {
        Intrinsics.checkNotNullParameter(r2, "apiClient");
        this.apiClient = r2;
    }

    public final void reportAdMarkup(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "adm");
        this.apiClient.sendAdMarkup(r3, "https://events.ads.vungle.com/rtadebugging");
    }
}
