package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.VungleAds;
import com.vungle.ads.e0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @JvmField
    @NotNull
    public static com.google.ads.mediation.vungle.a b;

    public static final class a implements com.google.ads.mediation.vungle.a {
        a() {
        }

        @Override // com.google.ads.mediation.vungle.a
        @Nullable
        public String a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return VungleAds.Companion.getBiddingToken(r2);
        }

        @Override // com.google.ads.mediation.vungle.a
        public void b(@NotNull Context r2, @NotNull String r3, @NotNull e0 r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "appId");
            Intrinsics.checkNotNullParameter(r4, "initializationListener");
            VungleAds.Companion.init(r2, r3, r4);
        }

        @Override // com.google.ads.mediation.vungle.a
        @NotNull
        public String getSdkVersion() {
            return VungleAds.Companion.getSdkVersion();
        }

        @Override // com.google.ads.mediation.vungle.a
        public boolean isInitialized() {
            return VungleAds.Companion.isInitialized();
        }
    }

    static {
        a = new d();
        b = new a();
    }

    private d() {
    }
}
