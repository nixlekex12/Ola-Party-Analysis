package com.inmobi.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.ed;
import com.inmobi.media.kb;
import com.inmobi.media.l5;
import com.inmobi.media.n1;
import com.inmobi.media.o1;
import com.inmobi.media.p7;
import com.inmobi.media.r1;
import com.inmobi.media.s0;
import com.inmobi.media.s1;
import com.inmobi.media.vc;
import com.inmobi.media.w3;
import com.inmobi.media.wc;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiBanner extends RelativeLayout {

    @NotNull
    public static final b Companion = null;

    @Nullable
    public n1 a;

    @Nullable
    public AudioListener b;

    @NotNull
    public com.inmobi.ads.banner.a c;

    @Nullable
    public com.inmobi.ads.controllers.c d;

    @NotNull
    public final a e;
    public int f;
    public boolean g;

    @Nullable
    public s1 h;
    public int i;
    public int j;

    @NotNull
    public AnimationType k;
    public long l;

    @Nullable
    public WeakReference<Activity> m;

    @NotNull
    public final kb n;

    @NotNull
    public final PreloadManager o;

    @Metadata
    public static final enum AnimationType extends Enum<AnimationType> {
        private static final /* synthetic */ AnimationType[] $VALUES = null;
        public static final AnimationType ANIMATION_ALPHA = null;
        public static final AnimationType ANIMATION_OFF = null;
        public static final AnimationType ROTATE_HORIZONTAL_AXIS = null;
        public static final AnimationType ROTATE_VERTICAL_AXIS = null;

        private static final /* synthetic */ AnimationType[] $values() {
            return new AnimationType[]{ANIMATION_OFF, ROTATE_HORIZONTAL_AXIS, ANIMATION_ALPHA, ROTATE_VERTICAL_AXIS};
        }

        static {
            ANIMATION_OFF = new AnimationType("ANIMATION_OFF", 0);
            ROTATE_HORIZONTAL_AXIS = new AnimationType("ROTATE_HORIZONTAL_AXIS", 1);
            ANIMATION_ALPHA = new AnimationType("ANIMATION_ALPHA", 2);
            ROTATE_VERTICAL_AXIS = new AnimationType("ROTATE_VERTICAL_AXIS", 3);
            $VALUES = $values();
        }

        private AnimationType(String r1, int r2) {
            super(r1, r2);
        }

        public static AnimationType valueOf(String r1) {
            return (AnimationType) Enum.valueOf(AnimationType.class, r1);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class a extends r1 {
        public a(@NotNull InMobiBanner r2) {
            Intrinsics.checkNotNullParameter(r2, "banner");
            super(r2);
        }

        @Override // com.inmobi.media.r1, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return 0;
        }

        @Override // com.inmobi.media.r1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r3) {
            Intrinsics.checkNotNullParameter(r3, "status");
            InMobiBanner r0 = a().get();
            if (r0 != null) goto L5;
            return;
        L5:
            n1 r1 = r0.getMPubListener$media_release();
            if (r1 == null) goto L9;
            r1.onAdLoadFailed(r0, r3);
        L9:
            r0.scheduleRefresh$media_release();
        }

        @Override // com.inmobi.media.r1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(@NotNull AdMetaInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            super.onAdFetchSuccessful(r4);
            InMobiBanner r5 = a().get();
            if (r5 == null) goto L17;
            com.inmobi.ads.controllers.c r0 = r5.getMAdManager$media_release();     // Catch: IllegalStateException -> L9
            if (r0 == null) goto L18;
            r0.G();     // Catch: IllegalStateException -> L9
            return;
        L18:
            return;
        L9:
            e = move-exception;
            String r1 = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, e.getMessage());
            n1 r2 = r5.getMPubListener$media_release();
            if (r2 == null) goto L20;
            r2.onAdLoadFailed(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        L20:
            return;
        }
    }

    public static final class b {
        public b() {
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public final /* synthetic */ InMobiBanner a;
        public final /* synthetic */ byte[] b;

        public c(InMobiBanner r1, byte[] r2) {
            this.a = r1;
            this.b = r2;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            com.inmobi.ads.controllers.c r0 = this.a.getMAdManager$media_release();
            if (r0 == null) goto L9;
            l5 r1 = r0.p();
            if (r1 == null) goto L9;
            String r2 = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r1.a(r2, "load with response");
        L9:
            com.inmobi.ads.controllers.c r3 = this.a.getMAdManager$media_release();
            if (r3 == null) goto L14;
            r3.a(this.b, InMobiBanner.access$getCallbacks$p(this.a));
        L14:
            return Unit.a;
        }
    }

    public static final class d extends Lambda implements Function0<Unit> {
        public final /* synthetic */ InMobiBanner a;
        public final /* synthetic */ PublisherCallbacks b;
        public final /* synthetic */ boolean c;

        public d(InMobiBanner r1, PublisherCallbacks r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            InMobiBanner.access$cancelScheduledRefresh(this.a);
            if (InMobiBanner.access$checkForRefreshRate(this.a) == false) goto L9;
            com.inmobi.ads.controllers.c r0 = this.a.getMAdManager$media_release();
            if (r0 == null) goto L9;
            r0.a(this.b, InMobiBanner.access$getFrameSizeString(this.a), this.c);
        L9:
            return Unit.a;
        }
    }

    public static final class e implements PreloadManager {

        @NotNull
        public final r1 a;
        public final /* synthetic */ InMobiBanner b;

        public e(InMobiBanner r2) {
            this.b = r2;
            this.a = new r1(r2);
        }

        @Override // com.inmobi.ads.PreloadManager
        public void load() {
            com.inmobi.ads.controllers.c r0 = this.b.getMAdManager$media_release();     // Catch: IllegalStateException -> L7
            if (r0 == null) goto L15;
            r0.G();     // Catch: IllegalStateException -> L7
            return;
        L15:
            return;
        L7:
            e = move-exception;
            String r1 = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, e.getMessage());
            n1 r2 = this.b.getMPubListener$media_release();
            if (r2 == null) goto L17;
            r2.onAdLoadFailed(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }

        @Override // com.inmobi.ads.PreloadManager
        public void preload() {
            this.b.setEnableAutoRefresh(false);
            InMobiBanner.access$load(this.b, this.a, false, "Preload");
        }
    }

    public static final class f implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ InMobiBanner a;

        public f(InMobiBanner r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            InMobiBanner r0 = this.a;     // Catch: Exception -> L6
            InMobiBanner.access$setMBannerWidthInDp$p(r0, w3.b(r0.getMeasuredWidth()));     // Catch: Exception -> L6
            InMobiBanner r1 = this.a;     // Catch: Exception -> L6
            InMobiBanner.access$setMBannerHeightInDp$p(r1, w3.b(r1.getMeasuredHeight()));     // Catch: Exception -> L6
            if (InMobiBanner.access$hasValidSize(this.a) == false) goto L17;
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);     // Catch: Exception -> L6
            return;
        L17:
            return;
        L6:
            e = move-exception;
            com.inmobi.ads.controllers.c r2 = this.a.getMAdManager$media_release();
            if (r2 == null) goto L19;
            l5 r3 = r2.p();
            if (r3 == null) goto L20;
            String r4 = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");
            r3.a(r4, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e);
            return;
        L20:
            return;
        }
    }

    static {
        Companion = new b();
    }

    public InMobiBanner(@NotNull Context r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.c = com.inmobi.ads.banner.a.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        kb r0 = new kb();
        this.n = r0;
        this.o = new e(this);
        if (vc.q() == true) goto L5;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    L5:
        if ((r3 instanceof Activity) == false) goto L7;
        this.m = new WeakReference(r3);
    L7:
        this.d = new com.inmobi.ads.controllers.c();
        r0.a = r4;
        a(this, r3, null, 2);
        com.inmobi.ads.controllers.c r5 = this.d;
        if (r5 != null) goto L10;
        int r6 = 0;
    L11:
        this.f = r6;
        this.h = new s1(this);
        return;
    L10:
        r6 = r5.B();
        goto L11
    }

    public InMobiBanner(@NotNull Context r10, @NotNull AttributeSet r11) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "attributeSet");
        super(r10, r11);
        this.c = com.inmobi.ads.banner.a.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        kb r1 = new kb();
        this.n = r1;
        this.o = new e(this);
        if (vc.q() == true) goto L5;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    L5:
        if ((r10 instanceof Activity) == false) goto L7;
        this.m = new WeakReference(r10);
    L7:
        this.d = new com.inmobi.ads.controllers.c();
        String r2 = r11.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
        String r12 = r11.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "refreshInterval");
        if (r2 == null) goto L14;
        long r5 = a(r2);
        if (r5 == Long.MIN_VALUE) goto L13;
        r1.a = r5;
        goto L14
    L13:
        throw new InvalidPlacementIdException();
    L14:
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "getContext()");
        a(this, r13, null, 2);
        com.inmobi.ads.controllers.c r14 = this.d;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        this.f = r15;
        this.h = new s1(this);
        if (r12 == null) goto L54;
        int r16 = r12.length() - 1;     // Catch: NumberFormatException -> L38
        int r3 = 0;
        boolean r6 = false;
    L21:
        if (r3 > r16) goto L36;
        if (r6 == true) goto L24;
        int r7 = r3;
    L26:
        if (Intrinsics.h(r12.charAt(r7), 32) > 0) goto L28;
        boolean r8 = true;
    L29:
        if (r6 == false) goto L30;
        if (r8 == false) goto L36;
        r16 = r16 - 1;     // Catch: NumberFormatException -> L38
        goto L21
    L30:
        if (r8 == false) goto L31;
        r3 = r3 + 1;     // Catch: NumberFormatException -> L38
        goto L21
    L31:
        r6 = true;
        goto L21
    L28:
        r8 = false;
        goto L29
    L24:
        r7 = r16;
    L36:
        String r17 = r12.subSequence(r3, r16 + 1).toString();     // Catch: NumberFormatException -> L38
        Intrinsics.checkNotNullExpressionValue(r17, "refreshIntervalAttribute");     // Catch: NumberFormatException -> L38
        setRefreshInterval(Integer.parseInt(r17));     // Catch: NumberFormatException -> L38
        return;
    L38:
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        p7.a((byte) 1, "InMobiBanner", "Refresh interval value supplied in XML layout is not valid. Falling back to default value.");
        return;
    L54:
        return;
    L17:
        r15 = r14.B();
        goto L18
    }

    public static /* synthetic */ void a(InMobiBanner r0, Context r1, String r2, int r3) {
        if ((r3 & 2) == 0) goto L5;
        String r4 = "banner";
    L6:
        r0.a(r1, r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final void a(InMobiBanner r5, Function0 r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$onSuccess");
    L22:
        e = move-exception;
        com.inmobi.ads.controllers.c r2 = r5.getMAdManager$media_release();
        if (r2 == null) goto L27;
        r2.a(2172);
    L27:
        n1 r3 = r5.getMPubListener$media_release();
        if (r3 == null) goto L31;
        r3.onAdLoadFailed(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    L31:
        com.inmobi.ads.controllers.c r7 = r5.getMAdManager$media_release();
        if (r7 == null) goto L43;
        l5 r8 = r7.p();
        if (r8 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r8.a("InMobiBanner", "InMobiBanner$4.run() threw unexpected error: ", e);
        return;
    L44:
        return;
    L43:
        return;
    L4:
        if (r5.b() == false) goto L6;
        r6.invoke();     // Catch: Exception -> L22
        return;
    L6:
        com.inmobi.ads.controllers.c r9 = r5.getMAdManager$media_release();     // Catch: Exception -> L22
        if (r9 == null) goto L13;
        l5 r10 = r9.p();     // Catch: Exception -> L22
        if (r10 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: Exception -> L22
        r10.b("InMobiBanner", "The height or width of the banner can not be determined");     // Catch: Exception -> L22
    L13:
        com.inmobi.ads.controllers.c r11 = r5.getMAdManager$media_release();     // Catch: Exception -> L22
        if (r11 == null) goto L17;
        r11.a(2171);     // Catch: Exception -> L22
    L17:
        n1 r12 = r5.getMPubListener$media_release();     // Catch: Exception -> L22
        if (r12 == null) goto L41;
        r12.onAdLoadFailed(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));     // Catch: Exception -> L22
        return;
    }

    public static final /* synthetic */ void access$cancelScheduledRefresh(InMobiBanner r0) {
        r0.a();
    }

    public static final boolean access$checkForRefreshRate(InMobiBanner r7) {
        long r0 = r7.l;
        if (r0 == 0) goto L13;
        com.inmobi.ads.controllers.c r4 = r7.d;
        if (r4 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L13;
        return false;
    L8:
        if (r4.a(r0) == true) goto L10;
        r1 = true;
    L13:
        r7.l = SystemClock.elapsedRealtime();
        return true;
    }

    public static final /* synthetic */ a access$getCallbacks$p(InMobiBanner r0) {
        return r0.e;
    }

    public static final /* synthetic */ String access$getFrameSizeString(InMobiBanner r0) {
        return r0.getFrameSizeString();
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    public static final /* synthetic */ boolean access$hasValidSize(InMobiBanner r0) {
        return r0.b();
    }

    public static final /* synthetic */ void access$load(InMobiBanner r0, PublisherCallbacks r1, boolean r2, String r3) {
        r0.a(r1, r2, r3);
    }

    public static final /* synthetic */ void access$setMBannerHeightInDp$p(InMobiBanner r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void access$setMBannerWidthInDp$p(InMobiBanner r0, int r1) {
        r0.i = r1;
    }

    private final String getFrameSizeString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.i);
        r0.append('x');
        r0.append(this.j);
        return r0.toString();
    }

    public final long a(String r12) {
        int r3 = r12.length() - 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        int r6 = 0;
        boolean r7 = false;
    L5:
        if (r6 > r3) goto L20;
        if (r7 == true) goto L8;
        int r9 = r6;
    L10:
        if (Intrinsics.h(r12.charAt(r9), 32) > 0) goto L12;
        boolean r10 = true;
    L13:
        if (r7 == false) goto L14;
        if (r10 == false) goto L20;
        r3 = r3 - 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        goto L5
    L14:
        if (r10 == false) goto L15;
        r6 = r6 + 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        goto L5
    L15:
        r7 = true;
        goto L5
    L12:
        r10 = false;
        goto L13
    L8:
        r9 = r3;
    L20:
        StringBuilder r8 = new StringBuilder(r12.subSequence(r6, r3 + 1).toString());     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        if (h.z("plid-", r8.substring(0, 5), true) == false) goto L39;
        String r4 = r8.substring(5, r8.length());     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        Intrinsics.checkNotNullExpressionValue(r4, "plid");     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        int r11 = r4.length() - 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        int r13 = 0;
        boolean r14 = false;
    L23:
        if (r13 > r11) goto L83;
        if (r14 == true) goto L26;
        int r15 = r13;
    L28:
        if (Intrinsics.h(r4.charAt(r15), 32) > 0) goto L30;
        boolean r16 = true;
    L31:
        if (r14 == false) goto L32;
        if (r16 == false) goto L83;
        r11 = r11 - 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        goto L23
    L32:
        if (r16 == false) goto L33;
        r13 = r13 + 1;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        goto L23
    L33:
        r14 = true;
        goto L23
    L30:
        r16 = false;
        goto L31
    L26:
        r15 = r11;
    L83:
        return Long.parseLong(r4.subSequence(r13, r11 + 1).toString());
    L39:
        com.inmobi.ads.controllers.c r5 = this.d;     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        if (r5 == null) goto L60;
        l5 r17 = r5.p();     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        if (r17 == null) goto L60;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
        r17.b("InMobiBanner", Intrinsics.o("Invalid Placement id: ", r12));     // Catch: StringIndexOutOfBoundsException -> L47 NumberFormatException -> L53
    L60:
        return Long.MIN_VALUE;
    L53:
        com.inmobi.ads.controllers.c r18 = this.d;
        if (r18 == null) goto L60;
        l5 r19 = r18.p();
        if (r19 == null) goto L60;
    L59:
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r19.b("InMobiBanner", Intrinsics.o("Invalid Placement id: ", r12));
    L47:
        com.inmobi.ads.controllers.c r20 = this.d;
        if (r20 == null) goto L60;
        r19 = r20.p();
        if (r19 != null) goto L59;
        goto L59
    }

    public final void a() {
        s1 r0 = this.h;
        if (r0 == null) goto L7;
        r0.removeMessages(1);
        return;
    }

    public final void a(Context r4, String r5) {
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L6;
        r0.a(r4, this.n, getFrameSizeString(), r5);
    L6:
        com.inmobi.ads.controllers.c r6 = this.d;
        if (r6 != null) goto L9;
        int r7 = 0;
    L10:
        this.f = r7;
        return;
    L9:
        int r8 = this.f;
        r7 = r6.a(r8, r8);
        goto L10
    }

    public final void a(PublisherCallbacks r7, boolean r8, String r9) {
        this.n.e = r9;     // Catch: Exception -> L61
        com.inmobi.ads.controllers.c r2 = this.d;     // Catch: Exception -> L61
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L48;
        com.inmobi.ads.controllers.c r10 = this.d;     // Catch: Exception -> L61
        if (r10 == null) goto L16;
        r10.x();     // Catch: Exception -> L61
    L16:
        com.inmobi.ads.controllers.c r11 = this.d;     // Catch: Exception -> L61
        if (r11 == null) goto L23;
        l5 r12 = r11.p();     // Catch: Exception -> L61
        if (r12 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: Exception -> L61
        r12.c("InMobiBanner", "load called - placementType - " + r9 + ' ' + this);     // Catch: Exception -> L61
    L23:
        com.inmobi.ads.controllers.c r13 = this.d;     // Catch: Exception -> L61
        if (r13 == null) goto L30;
        l5 r14 = r13.p();     // Catch: Exception -> L61
        if (r14 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: Exception -> L61
        r14.b("InMobiBanner", "load already in progress");     // Catch: Exception -> L61
    L30:
        com.inmobi.ads.controllers.c r15 = this.d;     // Catch: Exception -> L61
        if (r15 == null) goto L34;
        r15.b(2169);     // Catch: Exception -> L61
    L34:
        n1 r16 = this.a;     // Catch: Exception -> L61
        if (r16 == null) goto L38;
        r16.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));     // Catch: Exception -> L61
    L38:
        com.inmobi.ads.controllers.c r17 = this.d;     // Catch: Exception -> L61
        if (r17 == null) goto L46;
        l5 r18 = r17.p();     // Catch: Exception -> L61
        if (r18 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: Exception -> L61
        r18.b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");     // Catch: Exception -> L61
    L46:
        p7.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");     // Catch: Exception -> L61
        return;
    L48:
        Context r4 = getContext();     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r4, "context");     // Catch: Exception -> L61
        a(r4, "banner");     // Catch: Exception -> L61
        com.inmobi.ads.controllers.c r5 = this.d;     // Catch: Exception -> L61
        if (r5 == null) goto L52;
        r5.x();     // Catch: Exception -> L61
    L52:
        com.inmobi.ads.controllers.c r6 = this.d;     // Catch: Exception -> L61
        if (r6 == null) goto L59;
        l5 r19 = r6.p();     // Catch: Exception -> L61
        if (r19 == null) goto L59;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");     // Catch: Exception -> L61
        r19.c("InMobiBanner", "load called - placementType - " + r9 + ' ' + this);     // Catch: Exception -> L61
    L59:
        a("load", new d(this, r7, r8));     // Catch: Exception -> L61
        return;
    L7:
        if (r2.C() != true) goto L9;
        r3 = true;
    L61:
        e = move-exception;
        com.inmobi.ads.controllers.c r20 = this.d;
        if (r20 == null) goto L66;
        r20.a(2172);
    L66:
        n1 r21 = this.a;
        if (r21 == null) goto L70;
        r21.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    L70:
        com.inmobi.ads.controllers.c r22 = this.d;
        if (r22 == null) goto L80;
        l5 r23 = r22.p();
        if (r23 == null) goto L81;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r23.a("InMobiBanner", "Load failed with unexpected error: ", e);
        return;
    L81:
        return;
    }

    public final void a(String r5, final Function0<Unit> r6) {
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L10;
        l5 r1 = r0.p();
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r1.a("InMobiBanner", "validateSizeAndLoad");
    L10:
        if (b(r5) == true) goto L28;
        com.inmobi.ads.controllers.c r7 = this.d;
        if (r7 == null) goto L18;
        l5 r8 = r7.p();
        if (r8 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r8.b("InMobiBanner", "invalid banner size. fail.");
    L18:
        com.inmobi.ads.controllers.c r9 = this.d;
        if (r9 == null) goto L22;
        r9.a(2170);
    L22:
        n1 r10 = this.a;
        if (r10 == null) goto L32;
        r10.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
        return;
    L32:
        return;
    L28:
        if (b() == true) goto L30;
        ed.a(new com.inmobi.ads.c(this, r6), 200);
        return;
    L30:
        r6.invoke();
    }

    public final boolean a(boolean r5) {
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L9;
        l5 r1 = r0.p();
        if (r1 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r1.a("InMobiBanner", "checkStateAndLogError");
    L9:
        if (r5 == true) goto L11;
    L20:
        return true;
    L11:
        if (this.a != null) goto L20;
        com.inmobi.ads.controllers.c r6 = this.d;
        if (r6 == null) goto L19;
        l5 r7 = r6.p();
        if (r7 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r7.b("InMobiBanner", "Listener supplied is null, Ignoring your call.");
    L19:
        return false;
    }

    public final boolean b() {
        if (this.i > 0) goto L5;
    L7:
        return false;
    L5:
        if (this.j <= 0) goto L7;
        return true;
    }

    public final boolean b(String r6) {
        if (b() == false) goto L5;
        return true;
    L5:
        if (getLayoutParams() != null) goto L15;
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L13;
        l5 r1 = r0.p();
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r1.b("InMobiBanner", "The layout params of the banner must be set before calling " + r6 + " or call setBannerSize(int widthInDp, int heightInDp) before " + r6);
    L13:
        return false;
    L15:
        if (getLayoutParams().width != (-2)) goto L17;
    L20:
        com.inmobi.ads.controllers.c r2 = this.d;
        if (r2 == null) goto L27;
        l5 r3 = r2.p();
        if (r3 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r3.b("InMobiBanner", Intrinsics.o("The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ", r6));
    L27:
        return false;
    L17:
        if (getLayoutParams().height == (-2)) goto L20;
        c();
        return true;
    }

    public final void c() {
        if (getLayoutParams() == null) goto L6;
        this.i = w3.b(getLayoutParams().width);
        this.j = w3.b(getLayoutParams().height);
        return;
    }

    @UiThread
    public final void destroy() {
        a();
        removeAllViews();
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L6;
        r0.A();
    L6:
        this.a = null;
    }

    public final void disableHardwareAcceleration() {
        this.n.d = true;
    }

    @NotNull
    public final com.inmobi.ads.banner.a getAudioStatusInternal$media_release() {
        return this.c;
    }

    @Nullable
    public final com.inmobi.ads.controllers.c getMAdManager$media_release() {
        return this.d;
    }

    @Nullable
    public final AudioListener getMAudioListener$media_release() {
        return this.b;
    }

    @Nullable
    public final n1 getMPubListener$media_release() {
        return this.a;
    }

    @NotNull
    public final kb getMPubSettings$media_release() {
        return this.n;
    }

    public final long getPlacementId() {
        return this.n.a;
    }

    @NotNull
    public final PreloadManager getPreloadManager() {
        return this.o;
    }

    public final void getSignals() {
        boolean r0 = true;
        if (a(true) == true) goto L5;
        return;
    L5:
        if (b("getSignals()") == false) goto L26;
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 != null) goto L10;
    L12:
        r0 = false;
    L13:
        if (r0 == true) goto L15;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        a(r2, "getToken");
    L15:
        com.inmobi.ads.controllers.c r3 = this.d;
        if (r3 == null) goto L22;
        l5 r4 = r3.p();
        if (r4 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r4.c("InMobiBanner", "getSignals");
    L22:
        setEnableAutoRefresh(false);
        com.inmobi.ads.controllers.c r5 = this.d;
        if (r5 == null) goto L30;
        r5.a(this.e);
        return;
    L30:
        return;
    L10:
        if (r1.u() != true) goto L12;
    L26:
        this.e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
    }

    public final boolean isAudioAd() {
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0.D();
    }

    @UiThread
    public final void load() {
        if (a(false) == false) goto L6;
        a(this.e, false, "NonAB");
        return;
    }

    @UiThread
    public final void load(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (a(false) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof Activity) == false) goto L7;
        WeakReference<Activity> r1 = new WeakReference(r3);
    L8:
        this.m = r1;
        a(this.e, false, "NonAB");
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void load(@Nullable byte[] r4) {
        boolean r0 = false;
        if (a(false) == false) goto L34;
        this.n.e = "AB";
        c();
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L27;
        com.inmobi.ads.controllers.c r3 = this.d;
        if (r3 != null) goto L16;
    L18:
        boolean r5 = false;
    L19:
        if (r5 == false) goto L28;
        com.inmobi.ads.controllers.c r6 = this.d;
        if (r6 != null) goto L24;
    L26:
        if (r0 == false) goto L28;
    L24:
        if (r6.q() != 0) goto L26;
        r0 = true;
    L28:
        com.inmobi.ads.controllers.c r7 = this.d;
        if (r7 == null) goto L32;
        r7.x();
    L32:
        a("load(byte[])", new c(this, r4));
        return;
    L16:
        if (r3.u() != true) goto L18;
        r5 = true;
    L27:
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        a(r8, "banner");
        goto L28
    L8:
        if (r1.u() != true) goto L10;
        r2 = true;
        goto L11
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();     // Catch: Exception -> L13
        com.inmobi.ads.controllers.c r0 = this.d;     // Catch: Exception -> L13
        if (r0 == null) goto L6;
        r0.F();     // Catch: Exception -> L13
    L6:
        c();     // Catch: Exception -> L13
        if (b() == true) goto L9;
        setupBannerSizeObserver();     // Catch: Exception -> L13
    L9:
        scheduleRefresh$media_release();     // Catch: Exception -> L13
        if (Build.VERSION.SDK_INT < 29) goto L24;
        w3 r1 = w3.a;     // Catch: Exception -> L13
        Context r2 = getContext();     // Catch: Exception -> L13
        WindowInsets r3 = com.inmobi.ads.a.a(this);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r3, "rootWindowInsets");     // Catch: Exception -> L13
        r1.a(r2, r3);     // Catch: Exception -> L13
        return;
    L24:
        return;
    L13:
        e = move-exception;
        com.inmobi.ads.controllers.c r4 = this.d;
        if (r4 == null) goto L26;
        l5 r5 = r4.p();
        if (r5 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r5.a("InMobiBanner", "InMobiBanner#onAttachedToWindow() handler threw unexpected error: ", e);
        return;
    L27:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: Exception -> L7
        a();     // Catch: Exception -> L7
        com.inmobi.ads.controllers.c r0 = this.d;     // Catch: Exception -> L7
        if (r0 == null) goto L18;
        r0.K();     // Catch: Exception -> L7
        return;
    L18:
        return;
    L7:
        e = move-exception;
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 == null) goto L20;
        l5 r2 = r1.p();
        if (r2 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r2.a("InMobiBanner", "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e);
        return;
    L21:
        return;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "changedView");
        super.onVisibilityChanged(r3, r4);     // Catch: Exception -> L8
        if (r4 != 0) goto L6;
        scheduleRefresh$media_release();     // Catch: Exception -> L8
    L17:
        return;
    L6:
        a();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.inmobi.ads.controllers.c r5 = this.d;
        if (r5 == null) goto L21;
        l5 r6 = r5.p();
        if (r6 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r6.a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e);
        return;
    L22:
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r4) {
        super.onWindowFocusChanged(r4);     // Catch: Exception -> L7
        if (r4 == false) goto L5;
        scheduleRefresh$media_release();     // Catch: Exception -> L7
    L16:
        return;
    L5:
        a();     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L20;
        l5 r1 = r0.p();
        if (r1 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r1.a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e);
        return;
    L21:
        return;
    }

    public final void pause() {
    L9:
        e = move-exception;
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 == null) goto L23;
        l5 r2 = r1.p();
        if (r2 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r2.a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e);
        return;
    L24:
        return;
    L23:
        return;
    L3:
        if (this.m != null) goto L20;
        com.inmobi.ads.controllers.c r0 = this.d;     // Catch: Exception -> L9
        if (r0 == null) goto L21;
        r0.E();     // Catch: Exception -> L9
        return;
    L21:
        return;
    }

    public final void refreshBanner$media_release() {
        a(this.e, true, "NonAB");
    }

    public final void resume() {
    L9:
        e = move-exception;
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 == null) goto L23;
        l5 r2 = r1.p();
        if (r2 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r2.a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e);
        return;
    L24:
        return;
    L23:
        return;
    L3:
        if (this.m != null) goto L20;
        com.inmobi.ads.controllers.c r0 = this.d;     // Catch: Exception -> L9
        if (r0 == null) goto L21;
        r0.H();     // Catch: Exception -> L9
        return;
    L21:
        return;
    }

    public final void scheduleRefresh$media_release() {
        if (isShown() == true) goto L5;
        return;
    L5:
        if (hasWindowFocus() == false) goto L29;
        s1 r0 = this.h;
        if (r0 == null) goto L11;
        r0.removeMessages(1);
    L11:
        com.inmobi.ads.controllers.c r1 = this.d;
        if (r1 != null) goto L15;
    L17:
        boolean r2 = false;
    L18:
        if (r2 == true) goto L20;
        return;
    L20:
        if (this.g == false) goto L28;
        s1 r3 = this.h;
        if (r3 == null) goto L30;
        r3.sendEmptyMessageDelayed(1, this.f * 1000);
        return;
    L30:
        return;
    L28:
        return;
    L15:
        if (r1.z() != true) goto L17;
        r2 = true;
        goto L18
    }

    public final void setAnimationType(@NotNull AnimationType r2) {
        Intrinsics.checkNotNullParameter(r2, "animationType");
        this.k = r2;
    }

    public final void setAudioListener(@NotNull AudioListener r3) {
        Intrinsics.checkNotNullParameter(r3, "audioListener");
        this.b = r3;
        com.inmobi.ads.banner.a r0 = this.c;
        if (r0 == com.inmobi.ads.banner.a.d) goto L8;
        if (r3 == null) goto L9;
        r3.onAudioStatusChanged(this, com.inmobi.ads.banner.a.b.a(r0));
        return;
    L9:
        return;
    }

    public final void setAudioStatusInternal$media_release(@NotNull com.inmobi.ads.banner.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setBannerSize(@IntRange int r1, @IntRange int r2) {
        this.i = r1;
        this.j = r2;
    }

    public final void setContentUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "contentUrl");
        this.n.f = r2;
    }

    public final void setEnableAutoRefresh(boolean r4) {
    L10:
        e = move-exception;
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L23;
        l5 r1 = r0.p();
        if (r1 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r1.a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e);
        return;
    L24:
        return;
    L23:
        return;
    L3:
        if (this.g != r4) goto L5;
        return;
    L5:
        this.g = r4;     // Catch: Exception -> L10
        if (r4 == false) goto L8;
        scheduleRefresh$media_release();     // Catch: Exception -> L10
    L19:
        return;
    L8:
        a();     // Catch: Exception -> L10
        goto L19
    }

    public final void setExtras(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L4;
        wc.a(r2.get("tp"));
        wc.b(r2.get("tp-v"));
    L4:
        this.n.c = r2;
    }

    public final void setKeywords(@Nullable String r2) {
        this.n.b = r2;
    }

    public final void setListener(@NotNull BannerAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = new o1(r2);
    }

    public final void setMAdManager$media_release(@Nullable com.inmobi.ads.controllers.c r1) {
        this.d = r1;
    }

    public final void setMAudioListener$media_release(@Nullable AudioListener r1) {
        this.b = r1;
    }

    public final void setMPubListener$media_release(@Nullable n1 r1) {
        this.a = r1;
    }

    public final void setRefreshInterval(int r4) {
        this.n.e = "NonAB";     // Catch: Exception -> L8
        Context r0 = getContext();     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r0, "context");     // Catch: Exception -> L8
        a(r0, "banner");     // Catch: Exception -> L8
        com.inmobi.ads.controllers.c r1 = this.d;     // Catch: Exception -> L8
        if (r1 != null) goto L5;
        int r5 = 0;
    L6:
        this.f = r5;     // Catch: Exception -> L8
        return;
    L5:
        r5 = r1.a(r4, this.f);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.inmobi.ads.controllers.c r2 = this.d;
        if (r2 == null) goto L20;
        l5 r3 = r2.p();
        if (r3 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r3.a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e);
        return;
    L21:
        return;
    }

    public final void setWatermarkData(@NotNull WatermarkData r2) {
        Intrinsics.checkNotNullParameter(r2, "watermarkData");
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    @TargetApi(16)
    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new f(this));
    }

    @UiThread
    public final void swapAdUnitsAndDisplayAd$media_release() {
        com.inmobi.ads.controllers.c r0 = this.d;
        if (r0 == null) goto L23;
        r0.J();
    L23:
        Animation r1 = s0.a(this.k, getWidth(), getHeight());     // Catch: Exception -> L14
        com.inmobi.ads.controllers.c r2 = this.d;     // Catch: Exception -> L14
        if (r2 == null) goto L10;
        r2.a(this);     // Catch: Exception -> L14
    L10:
        if (r1 == null) goto L25;
        startAnimation(r1);     // Catch: Exception -> L14
        return;
    L25:
        return;
    L14:
        e = move-exception;
        com.inmobi.ads.controllers.c r3 = this.d;
        if (r3 == null) goto L27;
        l5 r4 = r3.p();
        if (r4 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        r4.a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e);
        return;
    L28:
        return;
    }
}
