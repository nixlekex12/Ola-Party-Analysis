package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends p1 {

    @NotNull
    public final k1 R;

    public i1(@NotNull Context r2, @NotNull x r3, @Nullable com.inmobi.ads.controllers.a.AbstractC0556a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placement");
        super(r2, r3, r4);
        this.R = new k1();
    }

    @Override // com.inmobi.media.p1
    public boolean F0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "canProceedToLoad");
    L7:
        if (l0() == false) goto L15;
        l5 r1 = this.j;
        if (r1 == null) goto L12;
        String r4 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.b(r4, "Some of the dependency libraries for Banner not found");
    L12:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
        return false;
    L15:
        if (1 != V()) goto L17;
    L57:
        String r3 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        p7.a((byte) 1, r3, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
        l5 r5 = this.j;
        if (r5 == null) goto L61;
        String r6 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.b(r6, "ad load in progress. ignore load");
    L61:
        a(53);
        return false;
    L17:
        if (2 == V()) goto L57;
        if (7 != V()) goto L27;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 15);
        p7.a((byte) 1, "InMobi", Intrinsics.o("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ", Long.valueOf(Q().l())));
        l5 r7 = this.j;
        if (r7 == null) goto L25;
        String r8 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Ad is active. ignore load");
    L25:
        return false;
    L27:
        if (V() == 4) goto L29;
    L55:
        k0();
        return true;
    L29:
        if (b0() == false) goto L35;
        l5 r9 = this.j;
        if (r9 == null) goto L34;
        String r10 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "ad is expired, clearing");
    L34:
        m();
        goto L55
    L35:
        l5 r11 = this.j;
        if (r11 == null) goto L39;
        String r12 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.a(r12, "signalCanShowForStateReady");
    L39:
        l5 r13 = this.j;
        if (r13 == null) goto L43;
        String r14 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.c(r14, "An ad is ready with the ad unit. Signaling ad load success ...");
    L43:
        com.inmobi.ads.controllers.a.AbstractC0556a r15 = y();
        if (r15 != null) goto L49;
        p7.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
        l5 r16 = this.j;
        if (r16 == null) goto L54;
        String r17 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.b(r17, "listener is null. load show callback missed");
    L54:
        return false;
    L49:
        l5 r18 = this.j;
        if (r18 == null) goto L53;
        String r19 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");
        r18.c(r19, "callback - onLoadSuccess");
    L53:
        f(r15);
        goto L54
    }

    @Override // com.inmobi.media.p1, com.inmobi.media.wb
    public void a(@NotNull com.inmobi.ads.banner.a r4) {
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        if (r1 == null) goto L6;
        r1.a(r4);
    L6:
        k1 r2 = this.R;
        r2.getClass();
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        if (r2.a == false) goto L10;
        return;
    L10:
        if (r4 != com.inmobi.ads.banner.a.e) goto L13;
        r2.a = true;
        j5 r0 = j5.c;
        r0.a = System.currentTimeMillis();
        r0.b++;
        return;
    }

    @Override // com.inmobi.media.p1, com.inmobi.media.wb
    public void a(boolean r5) {
        Context r0 = vc.d();
        if (r0 == null) goto L11;
        t6 r1 = t6.b.a(r0, "audio_pref_file");
        int r3 = r1.a("user_mute_count", 0);
        if (r5 == false) goto L8;
        int r6 = Math.max(0, r3 - 1);
    L9:
        r1.b("user_mute_count", r6);
        return;
    L8:
        r6 = r3 + 1;
        goto L9
    }

    public final void d(short r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "onShowFailure");
    L6:
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        if (r1 != null) goto L12;
        p7.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
        l5 r3 = this.j;
        if (r3 == null) goto L17;
        String r4 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.b(r4, "listener is null. show fail callback missed. ");
    L17:
        if (r6 == 0) goto L24;
        l5 r5 = this.j;
        if (r5 == null) goto L22;
        String r7 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r5.b(r7, Intrinsics.o("show failed - ", Short.valueOf(r6)));
    L22:
        c(r6);
        return;
    L24:
        return;
    L12:
        l5 r8 = this.j;
        if (r8 == null) goto L16;
        String r9 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, "callback - onAdShowFailed");
    L16:
        r1.d();
        goto L17
    }

    @Override // com.inmobi.media.p1, com.inmobi.ads.controllers.a, com.inmobi.media.wb
    public void j(@NotNull ub r5) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "onRenderViewVisible");
    L7:
        if (V() != 4) goto L16;
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = y();
        if (r1 == null) goto L16;
        l5 r3 = this.j;
        if (r3 == null) goto L15;
        String r4 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, "callback - onAdDisplayed");
    L15:
        d(r1);
    L16:
        super.j(r5);
    }

    @Override // com.inmobi.media.p1, com.inmobi.ads.controllers.a
    @NotNull
    public String x() {
        return "audio";
    }
}
