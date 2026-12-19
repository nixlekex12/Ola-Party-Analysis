package com.vungle.ads.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.util.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;

    @NotNull
    private final Rect clipRect;
    private boolean isVisibilityScheduled;

    @NotNull
    private final ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    private boolean setViewTreeObserverSucceed;

    @NotNull
    private final Map<View, c> trackedViews;

    @NotNull
    private final Handler visibilityHandler;

    @NotNull
    private final d visibilityRunnable;

    @NotNull
    private WeakReference<ViewTreeObserver> weakViewTreeObserver;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void onImpression(@Nullable View r1);
    }

    @Metadata
    @VisibleForTesting
    public static final class c {

        @Nullable
        private b impressionListener;
        private int minViewablePercent;

        public c() {
        }

        @Nullable
        public final b getImpressionListener() {
            return this.impressionListener;
        }

        public final int getMinViewablePercent() {
            return this.minViewablePercent;
        }

        public final void setImpressionListener(@Nullable b r1) {
            this.impressionListener = r1;
        }

        public final void setMinViewablePercent(int r1) {
            this.minViewablePercent = r1;
        }
    }

    @Metadata
    @VisibleForTesting
    public final class d implements Runnable {
        final /* synthetic */ e this$0;

        @NotNull
        private final ArrayList<View> visibleViews;

        public d(e r1) {
            this.this$0 = r1;
            this.visibleViews = new ArrayList();
        }

        @Override // java.lang.Runnable
        public void run() {
            e.access$setVisibilityScheduled$p(this.this$0, false);
            Iterator r0 = e.access$getTrackedViews$p(this.this$0).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            Map.Entry r1 = (Map.Entry) r0.next();
            View r2 = (View) r1.getKey();
            if (e.access$isVisible(this.this$0, r2, ((c) r1.getValue()).getMinViewablePercent()) == false) goto L4;
            this.visibleViews.add(r2);
            goto L4
        L8:
            Iterator<View> r3 = this.visibleViews.iterator();
        L10:
            if (r3.hasNext() == false) goto L17;
            View r4 = r3.next();
            c r5 = (c) e.access$getTrackedViews$p(this.this$0).get(r4);
            if (r5 == null) goto L16;
            b r6 = r5.getImpressionListener();
            if (r6 == null) goto L16;
            r6.onImpression(r4);
        L16:
            e r7 = this.this$0;
            Intrinsics.checkNotNullExpressionValue(r4, "view");
            r7.removeView(r4);
            goto L10
        L17:
            this.visibleViews.clear();
            if ((!e.access$getTrackedViews$p(this.this$0).isEmpty()) == true) goto L20;
            return;
        L20:
            if (e.access$getSetViewTreeObserverSucceed$p(this.this$0) == true) goto L33;
            e.access$scheduleVisibilityCheck(this.this$0);
            return;
        }
    }

    static {
        Companion = new a(null);
        TAG = e.class.getSimpleName();
    }

    public e(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, new WeakHashMap(10), new Handler());
    }

    @VisibleForTesting
    public e(@NotNull Context r2, @NotNull Map<View, c> r3, @NotNull Handler r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "trackedViews");
        Intrinsics.checkNotNullParameter(r4, "visibilityHandler");
        this.trackedViews = r3;
        this.visibilityHandler = r4;
        this.clipRect = new Rect();
        this.visibilityRunnable = new d(this);
        this.onPreDrawListener = new com.vungle.ads.internal.d(this);
        this.weakViewTreeObserver = new WeakReference(null);
        this.setViewTreeObserverSucceed = setViewTreeObserver(r2, null);
    }

    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    private static final boolean m104_init_$lambda0(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.scheduleVisibilityCheck();
        return true;
    }

    public static /* synthetic */ boolean a(e r0) {
        return m104_init_$lambda0(r0);
    }

    public static final /* synthetic */ boolean access$getSetViewTreeObserverSucceed$p(e r0) {
        return r0.setViewTreeObserverSucceed;
    }

    public static final /* synthetic */ Map access$getTrackedViews$p(e r0) {
        return r0.trackedViews;
    }

    public static final /* synthetic */ boolean access$isVisible(e r0, View r1, int r2) {
        return r0.isVisible(r1, r2);
    }

    public static final /* synthetic */ void access$scheduleVisibilityCheck(e r0) {
        r0.scheduleVisibilityCheck();
    }

    public static final /* synthetic */ void access$setVisibilityScheduled$p(e r0, boolean r1) {
        r0.isVisibilityScheduled = r1;
    }

    @VisibleForTesting
    public static /* synthetic */ void getOnPreDrawListener$annotations() {
    }

    private final View getTopView(Context r5, View r6) {
        if ((r5 instanceof Activity) == false) goto L5;
        View r7 = ((Activity) r5).getWindow().getDecorView().findViewById(R.id.content);
    L6:
        if (r7 != null) goto L17;
        if (r6 != null) goto L9;
        return r7;
    L9:
        if (ViewCompat.a0(r6) == true) goto L11;
        o.a r0 = o.Companion;
        String r2 = TAG;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.w(r2, "Trying to call View#rootView() on an unattached View.");
    L11:
        View r8 = r6.getRootView();
        if (r8 == null) goto L14;
        r7 = r8.findViewById(R.id.content);
    L14:
        if (r7 == null) goto L16;
        return r7;
    L16:
        return r8;
    L17:
        return r7;
    L5:
        r7 = null;
        goto L6
    }

    @VisibleForTesting
    public static /* synthetic */ void getWeakViewTreeObserver$annotations() {
    }

    private final boolean isVisible(View r8, int r9) {
        if (r8 != null) goto L5;
        return false;
    L5:
        if (r8.getVisibility() == 0) goto L7;
        return false;
    L7:
        if (r8.getParent() == null) goto L32;
        ViewParent r1 = r8.getParent();
    L11:
        if ((r1 instanceof ViewGroup) == false) goto L18;
        ViewGroup r2 = (ViewGroup) r1;
        if (r2.getVisibility() != 0) goto L14;
        r1 = r2.getParent();
        goto L11
    L14:
        o.Companion.w("ImpressionTracker", "Parent visibility is not visible: " + r1);
        return false;
    L18:
        if (r8.getGlobalVisibleRect(this.clipRect) == true) goto L20;
        return false;
    L20:
        long r3 = ((long) this.clipRect.height()) * ((long) this.clipRect.width());
        long r4 = ((long) r8.getHeight()) * ((long) r8.getWidth());
        if (r4 > 0) goto L24;
        return false;
    L24:
        if ((((long) 100) * r3) < (((long) r9) * r4)) goto L31;
        return true;
    L31:
        return false;
    L32:
        return false;
    }

    private final void scheduleVisibilityCheck() {
        if (this.isVisibilityScheduled == false) goto L5;
        return;
    L5:
        this.isVisibilityScheduled = true;
        this.visibilityHandler.postDelayed(this.visibilityRunnable, 100);
    }

    private final boolean setViewTreeObserver(Context r4, View r5) {
        ViewTreeObserver r0 = this.weakViewTreeObserver.get();
        if (r0 != null) goto L5;
    L7:
        View r6 = getTopView(r4, r5);
        if (r6 != null) goto L12;
        o.a r7 = o.Companion;
        String r1 = TAG;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        String r2 = "Unable to set ViewTreeObserver due to no available root view.";
    L10:
        r7.d(r1, r2);
        return false;
    L12:
        ViewTreeObserver r8 = r6.getViewTreeObserver();
        if (r8.isAlive() == true) goto L15;
        r7 = o.Companion;
        r1 = TAG;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r2 = "The root view tree observer was not alive";
        goto L10
    L15:
        this.weakViewTreeObserver = new WeakReference(r8);
        r8.addOnPreDrawListener(this.onPreDrawListener);
        return true;
    L5:
        if (r0.isAlive() == false) goto L7;
        return true;
    }

    public final void addView(@NotNull View r3, @Nullable b r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        this.setViewTreeObserverSucceed = setViewTreeObserver(r3.getContext(), r3);
        c r0 = this.trackedViews.get(r3);
        if (r0 != null) goto L5;
        r0 = new c();
        this.trackedViews.put(r3, r0);
        scheduleVisibilityCheck();
    L5:
        r0.setMinViewablePercent(1);
        r0.setImpressionListener(r4);
    }

    public final void clear() {
        this.trackedViews.clear();
        this.visibilityHandler.removeMessages(0);
        this.isVisibilityScheduled = false;
    }

    public final void destroy() {
        clear();
        ViewTreeObserver r0 = this.weakViewTreeObserver.get();
        if (r0 != null) goto L5;
    L7:
        this.weakViewTreeObserver.clear();
        return;
    L5:
        if (r0.isAlive() == false) goto L7;
        r0.removeOnPreDrawListener(this.onPreDrawListener);
        goto L7
    }

    @NotNull
    public final ViewTreeObserver.OnPreDrawListener getOnPreDrawListener() {
        return this.onPreDrawListener;
    }

    @NotNull
    public final WeakReference<ViewTreeObserver> getWeakViewTreeObserver() {
        return this.weakViewTreeObserver;
    }

    @VisibleForTesting
    public final void removeView(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.trackedViews.remove(r2);
    }

    public final void setWeakViewTreeObserver(@NotNull WeakReference<ViewTreeObserver> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.weakViewTreeObserver = r2;
    }
}
