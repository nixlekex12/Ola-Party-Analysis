package com.inmobi.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.AudioAdEventListener;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.ed;
import com.inmobi.media.i1;
import com.inmobi.media.j1;
import com.inmobi.media.kb;
import com.inmobi.media.l1;
import com.inmobi.media.l5;
import com.inmobi.media.p7;
import com.inmobi.media.sb;
import com.inmobi.media.u2;
import com.inmobi.media.u3;
import com.inmobi.media.vc;
import com.inmobi.media.w3;
import com.inmobi.media.wc;
import com.inmobi.media.x;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiAudio extends RelativeLayout {

    @Nullable
    public AudioAdEventListener a;

    @Nullable
    public com.inmobi.ads.controllers.b b;

    @Nullable
    public WeakReference<Activity> c;

    @NotNull
    public final kb d;
    public long e;
    public int f;
    public int g;

    @Metadata
    public static final class a extends j1 {
        public a(@NotNull InMobiAudio r2) {
            Intrinsics.checkNotNullParameter(r2, "audio");
            super(r2);
        }

        @Override // com.inmobi.media.j1, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return 0;
        }

        @Override // com.inmobi.media.j1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r3) {
            Intrinsics.checkNotNullParameter(r3, "status");
            InMobiAudio r0 = a().get();
            if (r0 != null) goto L5;
            return;
        L5:
            AudioAdEventListener r1 = r0.getMPubListener$media_release();
            if (r1 == null) goto L10;
            r1.onAdLoadFailed(r0, r3);
            return;
        }

        @Override // com.inmobi.media.j1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(@NotNull AdMetaInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            super.onAdFetchSuccessful(r4);
            InMobiAudio r5 = a().get();
            if (r5 != null) goto L16;
            return;
        L16:
            com.inmobi.ads.controllers.b r0 = r5.getMAdManager$media_release();     // Catch: IllegalStateException -> L10
            if (r0 == null) goto L18;
            r0.y();     // Catch: IllegalStateException -> L10
            return;
        L18:
            return;
        L10:
            e = move-exception;
            p7.a((byte) 1, "InMobiAudio", e.getMessage());
            AudioAdEventListener r1 = r5.getMPubListener$media_release();
            if (r1 == null) goto L20;
            r1.onAdLoadFailed(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ InMobiAudio a;

        public b(InMobiAudio r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            InMobiAudio r0 = this.a;     // Catch: Exception -> L6
            InMobiAudio.access$setMViewWidthInDp$p(r0, w3.b(r0.getMeasuredWidth()));     // Catch: Exception -> L6
            InMobiAudio r1 = this.a;     // Catch: Exception -> L6
            InMobiAudio.access$setMViewHeightInDp$p(r1, w3.b(r1.getMeasuredHeight()));     // Catch: Exception -> L6
            if (InMobiAudio.access$hasValidSize(this.a) == false) goto L11;
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);     // Catch: Exception -> L6
            return;
        L11:
            return;
        L6:
            e = move-exception;
            p7.a((byte) 1, "InMobiAudio", "InMobiAudio$1.onGlobalLayout() handler threw unexpected error");
            Intrinsics.o("InMobiAudio$1.onGlobalLayout() handler threw unexpected error: ", e.getMessage());
        }
    }

    public InMobiAudio(@NotNull Context r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        a r0 = new a(this);
        kb r1 = new kb();
        this.d = r1;
        if (vc.q() == false) goto L10;
        if ((r4 instanceof Activity) == false) goto L7;
        this.c = new WeakReference(r4);
    L7:
        this.b = new com.inmobi.ads.controllers.b(r0);
        r1.a = r5;
        a(r4);
        return;
    L10:
        throw new SdkNotInitializedException("InMobiAudio");
    }

    public InMobiAudio(@NotNull Context r5, @NotNull AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "attributeSet");
        super(r5, r6);
        a r0 = new a(this);
        kb r1 = new kb();
        this.d = r1;
        if (vc.q() == false) goto L17;
        if ((r5 instanceof Activity) == false) goto L7;
        this.c = new WeakReference(r5);
    L7:
        this.b = new com.inmobi.ads.controllers.b(r0);
        String r7 = r6.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
        if (r7 == null) goto L14;
        long r8 = a(r7);
        if (r8 == Long.MIN_VALUE) goto L13;
        r1.a = r8;
        goto L14
    L13:
        throw new InvalidPlacementIdException();
    L14:
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "getContext()");
        a(r9);
        return;
    L17:
        throw new SdkNotInitializedException("InMobiAudio");
    }

    public static final void a(InMobiAudio r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
    L24:
        e = move-exception;
        com.inmobi.ads.controllers.b r7 = r6.getMAdManager$media_release();
        if (r7 == null) goto L29;
        r7.a(105);
    L29:
        p7.a((byte) 1, "InMobiAudio", "SDK encountered unexpected error while loading an ad");
        Intrinsics.o("InMobiAudio$4.run() threw unexpected error: ", e.getMessage());
        return;
    L4:
        if (r6.b() == true) goto L6;
        p7.a((byte) 1, "InMobiAudio", "The height or width of the audio ad can not be determined");     // Catch: Exception -> L24
        com.inmobi.ads.controllers.b r2 = r6.getMAdManager$media_release();     // Catch: Exception -> L24
        if (r2 == null) goto L15;
        r2.a(108);     // Catch: Exception -> L24
    L15:
        com.inmobi.ads.controllers.b r3 = r6.getMAdManager$media_release();     // Catch: Exception -> L24
        if (r3 == null) goto L35;
        com.inmobi.ads.controllers.b r4 = r6.getMAdManager$media_release();     // Catch: Exception -> L24
        if (r4 != null) goto L21;
        com.inmobi.ads.controllers.a r5 = null;
    L22:
        r3.a(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));     // Catch: Exception -> L24
        return;
    L21:
        r5 = r4.j();     // Catch: Exception -> L24
        goto L22
    L35:
        return;
    L6:
        if (r6.a() == false) goto L32;
        com.inmobi.ads.controllers.b r8 = r6.getMAdManager$media_release();     // Catch: Exception -> L24
        if (r8 == null) goto L33;
        r8.b(r6.getFrameSizeString());     // Catch: Exception -> L24
        return;
    L33:
        return;
    }

    public static final /* synthetic */ boolean access$hasValidSize(InMobiAudio r0) {
        return r0.b();
    }

    public static final /* synthetic */ void access$setMViewHeightInDp$p(InMobiAudio r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void access$setMViewWidthInDp$p(InMobiAudio r0, int r1) {
        r0.f = r1;
    }

    private final String getFrameSizeString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.f);
        r0.append('x');
        r0.append(this.g);
        return r0.toString();
    }

    public final long a(String r12) {
        String r0 = "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.";
        int r4 = r12.length() - 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        int r6 = 0;
        boolean r7 = false;
    L5:
        if (r6 > r4) goto L20;
        if (r7 == true) goto L8;
        int r9 = r6;
    L10:
        if (Intrinsics.h(r12.charAt(r9), 32) > 0) goto L12;
        boolean r10 = true;
    L13:
        if (r7 == false) goto L14;
        if (r10 == false) goto L20;
        r4 = r4 - 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        goto L5
    L14:
        if (r10 == false) goto L15;
        r6 = r6 + 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        goto L5
    L15:
        r7 = true;
        goto L5
    L12:
        r10 = false;
        goto L13
    L8:
        r9 = r4;
    L20:
        StringBuilder r8 = new StringBuilder(r12.subSequence(r6, r4 + 1).toString());     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        if (h.z("plid-", r8.substring(0, 5), true) == false) goto L39;
        String r5 = r8.substring(5, r8.length());     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        Intrinsics.checkNotNullExpressionValue(r5, "plid");     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        int r11 = r5.length() - 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        int r13 = 0;
        boolean r14 = false;
    L23:
        if (r13 > r11) goto L67;
        if (r14 == true) goto L26;
        int r15 = r13;
    L28:
        if (Intrinsics.h(r5.charAt(r15), 32) > 0) goto L30;
        boolean r16 = true;
    L31:
        if (r14 == false) goto L32;
        if (r16 == false) goto L67;
        r11 = r11 - 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        goto L23
    L32:
        if (r16 == false) goto L33;
        r13 = r13 + 1;     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        goto L23
    L33:
        r14 = true;
        goto L23
    L30:
        r16 = false;
        goto L31
    L26:
        r15 = r11;
    L67:
        return Long.parseLong(r5.subSequence(r13, r11 + 1).toString());
    L39:
        p7.a((byte) 1, "InMobiAudio", "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.");     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
        p7.a((byte) 1, "InMobiAudio", Intrinsics.o("Invalid Placement id: ", r12));     // Catch: NumberFormatException -> L41 StringIndexOutOfBoundsException -> L45
    L43:
        return Long.MIN_VALUE;
    L41:
        r0 = "Placement id value supplied in XML layout is not valid. Audio creation failed.";
    L42:
        p7.a((byte) 1, "InMobiAudio", r0);
        p7.a((byte) 1, "InMobiAudio", Intrinsics.o("Invalid Placement id: ", r12));
        goto L43
    }

    public final void a(Context r11) {
        com.inmobi.ads.controllers.b r0 = this.b;
        if (r0 == null) goto L36;
        kb r1 = this.d;
        String r2 = getFrameSizeString();
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r1, "pubSettings");
        Intrinsics.checkNotNullParameter(r2, "adSize");
        String r4 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        Intrinsics.o("initialize ", r0);
        x.a r6 = new x.a("audio");
        Intrinsics.checkNotNullParameter(r11, "context");
        if ((r11 instanceof Activity) == false) goto L8;
        String r3 = "activity";
    L9:
        x r5 = r6.d(r3).a(r1.a).c(r1.b).a(r1.c).a(r2).a(r1.d).e(r1.e).b(r1.f).a();
        i1 r7 = r0.o;
        if (r7 != null) goto L12;
    L18:
        r0.o = new i1(r11, r5, r0);
        r0.p = new i1(r11, r5, r0);
        r0.r = r0.o;
    L19:
        String r12 = r1.e;
        if (r12 == null) goto L37;
        l5 r8 = r0.p();
        if (r8 == null) goto L26;
        r8.a();
    L26:
        sb r9 = sb.a;
        r0.a(r9.a("audio", r12, false));
        l5 r13 = r0.p();
        if (r13 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r13.c(r4, "adding audioAdUnit1 to reference tracker");
    L30:
        i1 r14 = r0.o;
        Intrinsics.e(r14);
        r9.a(r14, r0.p());
        l5 r15 = r0.p();
        if (r15 == null) goto L34;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r15.c(r4, "adding audioAdUnit2 to reference tracker");
    L34:
        i1 r16 = r0.p;
        Intrinsics.e(r16);
        r9.a(r16, r0.p());
        return;
    L37:
        return;
    L12:
        if (r0.p == null) goto L18;
        r7.a(r11, r5, r0);
        i1 r10 = r0.p;
        if (r10 == null) goto L19;
        r10.a(r11, r5, r0);
        goto L19
    L8:
        r3 = "others";
        goto L9
    }

    public final boolean a() {
        long r0 = this.e;
        if (r0 == 0) goto L35;
        com.inmobi.ads.controllers.b r3 = this.b;
        if (r3 == null) goto L32;
        l5 r5 = r3.p();
        if (r5 == null) goto L12;
        String r7 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r5.a(r7, Intrinsics.o("checkForRefreshRate ", r3));
    L12:
        if (r3.r == null) goto L28;
        x r9 = null;
        int r6 = ((AdConfig) u2.a.a("ads", vc.b(), null)).getAudio().getMinRefreshInterval();
        if ((SystemClock.elapsedRealtime() - r0) >= (r6 * 1000)) goto L29;
        r3.a(2175);
        r3.b(r3.r, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + r6 + " seconds"));
        String r1 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        StringBuilder r2 = new StringBuilder();
        r2.append("Ad cannot be refreshed before ");
        r2.append(r6);
        r2.append(" seconds (AdPlacement Id = ");
        i1 r10 = r3.r;
        if (r10 != null) goto L19;
        x r11 = null;
    L20:
        r2.append(r11);
        r2.append(')');
        p7.a((byte) 1, r1, r2.toString());
        l5 r4 = r3.p();
        if (r4 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        StringBuilder r8 = new StringBuilder();
        r8.append("Ad cannot be refreshed before ");
        r8.append(r6);
        r8.append(" seconds (AdPlacement Id = ");
        i1 r12 = r3.r;
        if (r12 == null) goto L27;
        r9 = r12.Q();
    L27:
        r8.append(r9);
        r8.append(')');
        r4.b(r1, r8.toString());
        goto L28
    L19:
        r11 = r10.Q();
        goto L20
    L29:
        boolean r13 = true;
    L30:
        if (r13 == true) goto L32;
        boolean r14 = true;
    L33:
        if (r14 == false) goto L35;
        return false;
    L28:
        r13 = false;
    L32:
        r14 = false;
    L35:
        this.e = SystemClock.elapsedRealtime();
        return true;
    }

    public final boolean a(boolean r3) {
        if (r3 == true) goto L5;
        return true;
    L5:
        if (this.a != null) goto L9;
        p7.a((byte) 1, "InMobiAudio", "Listener supplied is null, Ignoring your call.");
        return false;
    L9:
        return true;
    }

    public final boolean b() {
        if (this.f > 0) goto L5;
    L7:
        return false;
    L5:
        if (this.g <= 0) goto L7;
        return true;
    }

    public final boolean b(String r6) {
        if (b() == false) goto L5;
    L16:
        return true;
    L5:
        if (getLayoutParams() != null) goto L10;
        String r7 = "The layout params of the audio ad view must be set before calling " + r6 + " or call setAudioSize(int widthInDp, int heightInDp) before " + r6;
    L7:
        p7.a((byte) 1, "InMobiAudio", r7);
        return false;
    L10:
        if (getLayoutParams().width != (-2)) goto L12;
    L15:
        r7 = Intrinsics.o("The height or width of a Audio ad can't be WRAP_CONTENT or call setAudioSize(int widthInDp, int heightInDp) before ", r6);
        goto L7
    L12:
        if (getLayoutParams().height == (-2)) goto L15;
        d();
        goto L16
    }

    public final void c() {
        u2.b r3 = u2.a;     // Catch: Exception -> L77
        if ((!((AdConfig) r3.a("ads", vc.b(), null)).getAudio().isAudioEnabled()) == false) goto L15;
        com.inmobi.ads.controllers.b r1 = this.b;     // Catch: Exception -> L77
        if (r1 == null) goto L9;
        r1.a(107);     // Catch: Exception -> L77
    L9:
        com.inmobi.ads.controllers.b r2 = this.b;     // Catch: Exception -> L77
        if (r2 == null) goto L13;
        r2.a(r2.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED));     // Catch: Exception -> L77
    L13:
        p7.a((byte) 1, "InMobi", "");     // Catch: Exception -> L77
        return;
    L15:
        this.d.e = "NonAB";     // Catch: Exception -> L77
        Context r4 = getContext();     // Catch: Exception -> L77
        Intrinsics.checkNotNullExpressionValue(r4, "context");     // Catch: Exception -> L77
        a(r4);     // Catch: Exception -> L77
        com.inmobi.ads.controllers.b r5 = this.b;     // Catch: Exception -> L77
        boolean r6 = false;
        if (r5 == null) goto L24;
        i1 r7 = r5.q;     // Catch: Exception -> L77
        if (r7 != null) goto L21;
        boolean r8 = false;
    L22:
        if (r8 != true) goto L24;
        boolean r9 = true;
    L25:
        if (r9 == false) goto L44;
        com.inmobi.ads.controllers.b r10 = this.b;     // Catch: Exception -> L77
        if (r10 == null) goto L37;
        l5 r11 = r10.p();     // Catch: Exception -> L77
        if (r11 == null) goto L33;
        String r12 = l1.a;     // Catch: Exception -> L77
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");     // Catch: Exception -> L77
        r11.b(r12, Intrinsics.o("submitAdLoadFailed ", r10));     // Catch: Exception -> L77
    L33:
        i1 r13 = r10.r;     // Catch: Exception -> L77
        if (r13 == null) goto L37;
        r13.b(15);     // Catch: Exception -> L77
    L37:
        AudioAdEventListener r14 = this.a;     // Catch: Exception -> L77
        if (r14 == null) goto L41;
        r14.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));     // Catch: Exception -> L77
    L41:
        p7.a((byte) 1, "InMobiAudio", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");     // Catch: Exception -> L77
        return;
    L44:
        if (b("load") == true) goto L54;
        com.inmobi.ads.controllers.b r15 = this.b;     // Catch: Exception -> L77
        if (r15 == null) goto L49;
        r15.a(108);     // Catch: Exception -> L77
    L49:
        com.inmobi.ads.controllers.b r16 = this.b;     // Catch: Exception -> L77
        if (r16 == null) goto L85;
        r16.a(r16.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));     // Catch: Exception -> L77
        return;
    L85:
        return;
    L54:
        AdConfig r17 = (AdConfig) r3.a("ads", vc.b(), null);     // Catch: Exception -> L77
        if (r17.getAudio().getMinDeviceVolume() <= u3.a.a(vc.d(), vc.o())) goto L57;
        r6 = true;
    L57:
        if (r6 == false) goto L68;
        com.inmobi.ads.controllers.b r18 = this.b;     // Catch: Exception -> L77
        if (r18 == null) goto L62;
        r18.a(106);     // Catch: Exception -> L77
    L62:
        com.inmobi.ads.controllers.b r19 = this.b;     // Catch: Exception -> L77
        if (r19 == null) goto L86;
        r19.a(r19.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW));     // Catch: Exception -> L77
        return;
    L86:
        return;
    L68:
        if (b() == true) goto L71;
        ed.a(new com.inmobi.ads.b(this), 200);     // Catch: Exception -> L77
        return;
    L71:
        if (a() == false) goto L88;
        com.inmobi.ads.controllers.b r20 = this.b;     // Catch: Exception -> L77
        if (r20 == null) goto L89;
        r20.b(getFrameSizeString());     // Catch: Exception -> L77
        return;
    L89:
        return;
    L88:
        return;
    L21:
        r8 = r7.G0();     // Catch: Exception -> L77
    L24:
        r9 = false;
    L77:
        e = move-exception;
        com.inmobi.ads.controllers.b r21 = this.b;
        if (r21 == null) goto L82;
        r21.a(105);
    L82:
        p7.a((byte) 1, "InMobiAudio", "Unable to load ad; SDK encountered an unexpected error");
        Intrinsics.o("Load failed with unexpected error: ", e.getMessage());
    }

    public final void d() {
        if (getLayoutParams() == null) goto L6;
        this.f = w3.b(getLayoutParams().width);
        this.g = w3.b(getLayoutParams().height);
        return;
    }

    @UiThread
    public final void destroy() {
        removeAllViews();
        com.inmobi.ads.controllers.b r0 = this.b;
        if (r0 == null) goto L18;
        l5 r2 = r0.p();
        if (r2 == null) goto L9;
        String r3 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("clear ", r0));
    L9:
        r0.z();
        i1 r4 = r0.o;
        if (r4 == null) goto L13;
        r4.m();
    L13:
        r0.o = null;
        i1 r5 = r0.p;
        if (r5 == null) goto L17;
        r5.m();
    L17:
        r0.p = null;
        r0.q = null;
        r0.r = null;
        r0.a(null);
    L18:
        this.a = null;
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    @Nullable
    public final com.inmobi.ads.controllers.b getMAdManager$media_release() {
        return this.b;
    }

    @Nullable
    public final AudioAdEventListener getMPubListener$media_release() {
        return this.a;
    }

    @UiThread
    public final void load() {
        if (a(false) == false) goto L10;
        com.inmobi.ads.controllers.b r0 = this.b;
        if (r0 == null) goto L8;
        r0.x();
    L8:
        c();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();     // Catch: Exception -> L24
        com.inmobi.ads.controllers.b r0 = this.b;     // Catch: Exception -> L24
        if (r0 == null) goto L17;
        l5 r1 = r0.p();     // Catch: Exception -> L24
        if (r1 == null) goto L9;
        String r2 = l1.a;     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L24
        r1.a(r2, Intrinsics.o("registerLifeCycleCallbacks ", r0));     // Catch: Exception -> L24
    L9:
        i1 r3 = r0.o;     // Catch: Exception -> L24
        if (r3 == null) goto L13;
        r3.J0();     // Catch: Exception -> L24
    L13:
        i1 r4 = r0.p;     // Catch: Exception -> L24
        if (r4 == null) goto L17;
        r4.J0();     // Catch: Exception -> L24
    L17:
        d();     // Catch: Exception -> L24
        if (b() == true) goto L21;
        setupViewSizeObserver();     // Catch: Exception -> L24
    L21:
        if (Build.VERSION.SDK_INT < 29) goto L29;
        w3 r5 = w3.a;     // Catch: Exception -> L24
        Context r6 = getContext();     // Catch: Exception -> L24
        WindowInsets r7 = com.inmobi.ads.a.a(this);     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r7, "rootWindowInsets");     // Catch: Exception -> L24
        r5.a(r6, r7);     // Catch: Exception -> L24
        return;
    L29:
        return;
    L24:
        e = move-exception;
        p7.a((byte) 1, "InMobiAudio", "InMobiAudio#onAttachedToWindow() handler threw unexpected error");
        Intrinsics.o("InMobiAudio#onAttachedToWindow() handler threw unexpected error: ", e.getMessage());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: Exception -> L7
        com.inmobi.ads.controllers.b r0 = this.b;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.z();     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        p7.a((byte) 1, "InMobiAudio", "InMobiAudio.onDetachedFromWindow() handler threw unexpected error");
        Intrinsics.o("InMobiAudio.onDetachedFromWindow() handler threw unexpected error: ", e.getMessage());
    }

    public final void pause() {
    L16:
        e = move-exception;
        p7.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        Intrinsics.o("SDK encountered unexpected error in pausing ad; ", e.getMessage());
        return;
    L3:
        if (this.c != null) goto L21;
        com.inmobi.ads.controllers.b r0 = this.b;     // Catch: Exception -> L16
        if (r0 == null) goto L22;
        l5 r1 = r0.p();     // Catch: Exception -> L16
        if (r1 == null) goto L11;
        String r2 = l1.a;     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L16
        r1.c(r2, Intrinsics.o("pause ", r0));     // Catch: Exception -> L16
    L11:
        i1 r3 = r0.q;     // Catch: Exception -> L16
        if (r3 == null) goto L23;
        r3.H0();     // Catch: Exception -> L16
        return;
    L23:
        return;
    L22:
        return;
    }

    public final void resume() {
    L16:
        e = move-exception;
        p7.a((byte) 1, "InMobi", "Could not resume ad; SDK encountered an unexpected error");
        Intrinsics.o("SDK encountered unexpected error in resuming ad; ", e.getMessage());
        return;
    L3:
        if (this.c != null) goto L21;
        com.inmobi.ads.controllers.b r0 = this.b;     // Catch: Exception -> L16
        if (r0 == null) goto L22;
        l5 r1 = r0.p();     // Catch: Exception -> L16
        if (r1 == null) goto L11;
        String r2 = l1.a;     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L16
        r1.c(r2, Intrinsics.o("resume ", r0));     // Catch: Exception -> L16
    L11:
        i1 r3 = r0.q;     // Catch: Exception -> L16
        if (r3 == null) goto L23;
        r3.I0();     // Catch: Exception -> L16
        return;
    L23:
        return;
    L22:
        return;
    }

    public final void setAudioSize(@IntRange int r1, @IntRange int r2) {
        this.f = r1;
        this.g = r2;
    }

    public final void setContentUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "contentUrl");
        this.d.f = r2;
    }

    public final void setExtras(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L11;
        String r0 = r2.get("tp");
        if (r0 == null) goto L7;
        wc.a(r0);
    L7:
        String r1 = r2.get("tp-v");
        if (r1 == null) goto L11;
        wc.b(r1);
    L11:
        this.d.c = r2;
    }

    public final void setKeywords(@Nullable String r2) {
        this.d.b = r2;
    }

    public final void setListener(@NotNull AudioAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    public final void setMAdManager$media_release(@Nullable com.inmobi.ads.controllers.b r1) {
        this.b = r1;
    }

    public final void setMPubListener$media_release(@Nullable AudioAdEventListener r1) {
        this.a = r1;
    }

    @TargetApi(16)
    public final void setupViewSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new b(this));
    }

    @UiThread
    public final void show() {
        if (a(false) == false) goto L20;
        com.inmobi.ads.controllers.b r0 = this.b;
        if (r0 == null) goto L15;
        l5 r1 = r0.p();
        if (r1 == null) goto L11;
        String r2 = l1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, Intrinsics.o("submitAdShowCalled ", r0));
    L11:
        i1 r3 = r0.r;
        if (r3 == null) goto L15;
        r3.A0();
    L15:
        com.inmobi.ads.controllers.b r4 = this.b;
        if (r4 == null) goto L21;
        r4.a(this);
        return;
    L21:
        return;
    }
}
