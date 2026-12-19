package com.vungle.ads.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.internal.util.t;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ClickCoordinateTracker {

    @NotNull
    public static final b Companion = null;
    private static final String MACRO_DOWN_X = null;
    private static final String MACRO_DOWN_Y = null;
    private static final String MACRO_HEIGHT = null;
    private static final String MACRO_REQ_HEIGHT = null;
    private static final String MACRO_REQ_WIDTH = null;
    private static final String MACRO_UP_X = null;
    private static final String MACRO_UP_Y = null;
    private static final String MACRO_WIDTH = null;

    @NotNull
    private final com.vungle.ads.internal.model.a advertisement;

    @NotNull
    private final Context context;

    @NotNull
    private final a currentClick;

    @NotNull
    private final Executor executor;

    @NotNull
    private final kotlin.j executors$delegate;

    @NotNull
    private final kotlin.j vungleApiClient$delegate;

    @Metadata
    public static final class a {

        @NotNull
        private c downCoordinate;

        @NotNull
        private c upCoordinate;

        public a(@NotNull c r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "downCoordinate");
            Intrinsics.checkNotNullParameter(r3, "upCoordinate");
            this.downCoordinate = r2;
            this.upCoordinate = r3;
        }

        public static /* synthetic */ a copy$default(a r0, c r1, c r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.downCoordinate;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.upCoordinate;
        L9:
            return r0.copy(r1, r2);
        }

        @NotNull
        public final c component1() {
            return this.downCoordinate;
        }

        @NotNull
        public final c component2() {
            return this.upCoordinate;
        }

        @NotNull
        public final a copy(@NotNull c r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "downCoordinate");
            Intrinsics.checkNotNullParameter(r3, "upCoordinate");
            return new a(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.downCoordinate, r6.downCoordinate) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.upCoordinate, r6.upCoordinate) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final c getDownCoordinate() {
            return this.downCoordinate;
        }

        @NotNull
        public final c getUpCoordinate() {
            return this.upCoordinate;
        }

        public int hashCode() {
            return (this.downCoordinate.hashCode() * 31) + this.upCoordinate.hashCode();
        }

        public final boolean ready() {
            if (this.downCoordinate.getX() != Integer.MIN_VALUE) goto L5;
        L11:
            return false;
        L5:
            if (this.downCoordinate.getY() == Integer.MIN_VALUE) goto L11;
            if (this.upCoordinate.getX() == Integer.MIN_VALUE) goto L11;
            if (this.upCoordinate.getY() == Integer.MIN_VALUE) goto L11;
            return true;
        }

        public final void setDownCoordinate(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.downCoordinate = r2;
        }

        public final void setUpCoordinate(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.upCoordinate = r2;
        }

        @NotNull
        public String toString() {
            return "ClickCoordinate(downCoordinate=" + this.downCoordinate + ", upCoordinate=" + this.upCoordinate + ')';
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class c {
        private final int x;
        private final int y;

        public c(int r1, int r2) {
            this.x = r1;
            this.y = r2;
        }

        public static /* synthetic */ c copy$default(c r0, int r1, int r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.x;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.y;
        L9:
            return r0.copy(r1, r2);
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.y;
        }

        @NotNull
        public final c copy(int r2, int r3) {
            return new c(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (this.x == r6.x) goto L12;
            return false;
        L12:
            if (this.y == r6.y) goto L14;
            return false;
        L14:
            return true;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public int hashCode() {
            return (this.x * 31) + this.y;
        }

        @NotNull
        public String toString() {
            return "Coordinate(x=" + this.x + ", y=" + this.y + ')';
        }
    }

    @Metadata
    public static final class d {

        @NotNull
        private final Context context;

        @NotNull
        private final DisplayMetrics dm;

        public d(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            this.context = r3;
            DisplayMetrics r0 = new DisplayMetrics();
            this.dm = r0;
            Object r4 = r3.getSystemService("window");
            Intrinsics.f(r4, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) r4).getDefaultDisplay().getMetrics(r0);
        }

        public static /* synthetic */ d copy$default(d r0, Context r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.context;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final Context component1() {
            return this.context;
        }

        @NotNull
        public final d copy(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new d(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof d) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.context, ((d) r4).context) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final int getDeviceHeight() {
            return this.dm.heightPixels;
        }

        public final int getDeviceWidth() {
            return this.dm.widthPixels;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeviceScreenInfo(context=" + this.context + ')';
        }
    }

    static {
        Companion = new b(null);
        MACRO_REQ_WIDTH = Pattern.quote("{{{req_width}}}");
        MACRO_REQ_HEIGHT = Pattern.quote("{{{req_height}}}");
        MACRO_WIDTH = Pattern.quote("{{{width}}}");
        MACRO_HEIGHT = Pattern.quote("{{{height}}}");
        MACRO_DOWN_X = Pattern.quote("{{{down_x}}}");
        MACRO_DOWN_Y = Pattern.quote("{{{down_y}}}");
        MACRO_UP_X = Pattern.quote("{{{up_x}}}");
        MACRO_UP_Y = Pattern.quote("{{{up_y}}}");
    }

    public ClickCoordinateTracker(@NotNull final Context r2, @NotNull com.vungle.ads.internal.model.a r3, @NotNull Executor r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "advertisement");
        Intrinsics.checkNotNullParameter(r4, "executor");
        this.context = r2;
        this.advertisement = r3;
        this.executor = r4;
        ServiceLocator.Companion r5 = ServiceLocator.Companion;
        LazyThreadSafetyMode r6 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = k.a(r6, new ClickCoordinateTracker$special$$inlined$inject$1(r2));
        this.executors$delegate = k.a(r6, new ClickCoordinateTracker$special$$inlined$inject$2(r2));
        this.currentClick = new a(new c(Integer.MIN_VALUE, Integer.MIN_VALUE), new c(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentClick$vungle_ads_release$annotations() {
    }

    private final int getDeviceHeight() {
        return new d(this.context).getDeviceHeight();
    }

    private final int getDeviceWidth() {
        return new d(this.context).getDeviceWidth();
    }

    private final com.vungle.ads.internal.executor.a getExecutors() {
        return (com.vungle.ads.internal.executor.a) this.executors$delegate.getValue();
    }

    private final int getRequestedHeight() {
        int r0 = this.advertisement.adHeight();
        if (r0 != 0) goto L6;
        return getDeviceHeight();
    L6:
        return t.INSTANCE.dpToPixels(this.context, r0);
    }

    private final int getRequestedWidth() {
        int r0 = this.advertisement.adWidth();
        if (r0 != 0) goto L6;
        return getDeviceWidth();
    L6:
        return t.INSTANCE.dpToPixels(this.context, r0);
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    private final void sendClickCoordinates() {
        List r1 = com.vungle.ads.internal.model.a.getTpatUrls$default(this.advertisement, "video.clickCoordinates", null, null, 6, null);
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(129, "Empty urls for tpat: video.clickCoordinates", this.advertisement.placementId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        return;
    L12:
        int r3 = getRequestedWidth();
        int r4 = getRequestedHeight();
        int r5 = getRequestedWidth();
        int r6 = getRequestedHeight();
        ServiceLocator.Companion r7 = ServiceLocator.Companion;
        final Context r8 = this.context;
        LazyThreadSafetyMode r9 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r10 = k.a(r9, new ClickCoordinateTracker$sendClickCoordinates$$inlined$inject$1(r8));
        final Context r11 = this.context;
        kotlin.j r12 = k.a(r9, new ClickCoordinateTracker$sendClickCoordinates$$inlined$inject$2(r11));
        com.vungle.ads.internal.network.g r15 = new com.vungle.ads.internal.network.g(getVungleApiClient(), this.advertisement.placementId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), getExecutors().getIoExecutor(), m73sendClickCoordinates$lambda0(r10), m74sendClickCoordinates$lambda1(r12));
        Iterator r13 = r1.iterator();
    L14:
        if (r13.hasNext() == false) goto L16;
        String r14 = (String) r13.next();
        String r16 = MACRO_REQ_WIDTH;
        Intrinsics.checkNotNullExpressionValue(r16, "MACRO_REQ_WIDTH");
        String r17 = new Regex(r16).replace(r14, String.valueOf(r3));
        String r18 = MACRO_REQ_HEIGHT;
        Intrinsics.checkNotNullExpressionValue(r18, "MACRO_REQ_HEIGHT");
        String r19 = new Regex(r18).replace(r17, String.valueOf(r4));
        String r20 = MACRO_WIDTH;
        Intrinsics.checkNotNullExpressionValue(r20, "MACRO_WIDTH");
        String r21 = new Regex(r20).replace(r19, String.valueOf(r5));
        String r22 = MACRO_HEIGHT;
        Intrinsics.checkNotNullExpressionValue(r22, "MACRO_HEIGHT");
        String r23 = new Regex(r22).replace(r21, String.valueOf(r6));
        String r24 = MACRO_DOWN_X;
        Intrinsics.checkNotNullExpressionValue(r24, "MACRO_DOWN_X");
        String r25 = new Regex(r24).replace(r23, String.valueOf(this.currentClick.getDownCoordinate().getX()));
        String r26 = MACRO_DOWN_Y;
        Intrinsics.checkNotNullExpressionValue(r26, "MACRO_DOWN_Y");
        String r27 = new Regex(r26).replace(r25, String.valueOf(this.currentClick.getDownCoordinate().getY()));
        String r28 = MACRO_UP_X;
        Intrinsics.checkNotNullExpressionValue(r28, "MACRO_UP_X");
        String r29 = new Regex(r28).replace(r27, String.valueOf(this.currentClick.getUpCoordinate().getX()));
        String r30 = MACRO_UP_Y;
        Intrinsics.checkNotNullExpressionValue(r30, "MACRO_UP_Y");
        r15.sendTpat(new Regex(r30).replace(r29, String.valueOf(this.currentClick.getUpCoordinate().getY())), this.executor);
        goto L14
    L16:
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    /* JADX INFO: renamed from: sendClickCoordinates$lambda-0, reason: not valid java name */
    private static final p m73sendClickCoordinates$lambda0(kotlin.j<p> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: sendClickCoordinates$lambda-1, reason: not valid java name */
    private static final SignalManager m74sendClickCoordinates$lambda1(kotlin.j<SignalManager> r0) {
        return r0.getValue();
    }

    @NotNull
    public final a getCurrentClick$vungle_ads_release() {
        return this.currentClick;
    }

    public final void trackCoordinate(@NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (this.advertisement.isClickCoordinatesTrackingEnabled() == true) goto L5;
        return;
    L5:
        int r0 = r4.getAction();
        if (r0 != 0) goto L8;
        this.currentClick.setDownCoordinate(new c((int) r4.getX(), (int) r4.getY()));
        return;
    L8:
        if (r0 != 1) goto L17;
        this.currentClick.setUpCoordinate(new c((int) r4.getX(), (int) r4.getY()));
        if (this.currentClick.ready() == false) goto L15;
        sendClickCoordinates();
        return;
    L15:
        return;
    }
}
