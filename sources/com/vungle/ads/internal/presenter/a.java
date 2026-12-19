package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class a {

    @NotNull
    public static final C0696a Companion = null;
    private boolean adRewarded;

    @Nullable
    private com.vungle.ads.internal.model.i placement;

    @Nullable
    private final b playAdCallback;

    /* JADX INFO: renamed from: com.vungle.ads.internal.presenter.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0696a {
        private C0696a() {
        }

        public /* synthetic */ C0696a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new C0696a(null);
    }

    public a(@Nullable b r1, @Nullable com.vungle.ads.internal.model.i r2) {
        this.playAdCallback = r1;
        this.placement = r2;
    }

    public final void onError(@NotNull VungleError r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "error");
        b r0 = this.playAdCallback;
        if (r0 == null) goto L6;
        r0.onFailure(r4);
        com.vungle.ads.internal.util.o.Companion.e("AdEventListener", "AdEventListener#PlayAdCallback " + r5, r4);
        return;
    }

    public final void onNext(@NotNull String r4, @Nullable String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "s");
        com.vungle.ads.internal.util.o.Companion.d("AdEventListener", "s=" + r4 + ", value=" + r5 + ", id=" + r6);
        switch(r4.hashCode()) {
            case -1912374177: goto L37;
            case -1627831289: goto L31;
            case 100571: goto L25;
            case 3417674: goto L12;
            case 109757538: goto L6;
            default: goto L65;
        };
    L65:
        return;
    L6:
        if (r4.equals("start") == false) goto L66;
        b r7 = this.playAdCallback;
        if (r7 == null) goto L51;
        r7.onAdStart(r6);
        return;
    L51:
        return;
    L66:
        return;
    L12:
        if (r4.equals("open") == true) goto L15;
        return;
    L15:
        if (Intrinsics.c(r5, "adClick") == false) goto L20;
        b r8 = this.playAdCallback;
        if (r8 == null) goto L53;
        r8.onAdClick(r6);
        return;
    L53:
        return;
    L20:
        if (Intrinsics.c(r5, "adLeftApplication") == false) goto L55;
        b r9 = this.playAdCallback;
        if (r9 == null) goto L56;
        r9.onAdLeftApplication(r6);
        return;
    L56:
        return;
    L55:
        return;
    L25:
        if (r4.equals("end") == false) goto L68;
        b r10 = this.playAdCallback;
        if (r10 == null) goto L58;
        r10.onAdEnd(r6);
        return;
    L58:
        return;
    L68:
        return;
    L31:
        if (r4.equals("adViewed") == false) goto L69;
        b r11 = this.playAdCallback;
        if (r11 == null) goto L60;
        r11.onAdImpression(r6);
        return;
    L60:
        return;
    L69:
        return;
    L37:
        if (r4.equals("successfulView") == false) goto L70;
        com.vungle.ads.internal.model.i r12 = this.placement;
        boolean r13 = false;
        if (r12 != null) goto L42;
    L44:
        if (r13 == true) goto L46;
        return;
    L46:
        if (this.adRewarded == true) goto L63;
        this.adRewarded = true;
        b r14 = this.playAdCallback;
        if (r14 == null) goto L64;
        r14.onAdRewarded(r6);
        return;
    L64:
        return;
    L63:
        return;
    L42:
        if (r12.isRewardedVideo() != true) goto L44;
        r13 = true;
        goto L44
    }
}
