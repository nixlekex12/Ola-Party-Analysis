package com.tradplus.ads.common;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.Views;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class VisibilityTracker {
    private long mAccessCounter;
    private boolean mIsVisibilityScheduled;
    final ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private final Map<View, TrackingInfo> mTrackedViews;
    private final ArrayList<View> mTrimmedViews;
    private final VisibilityChecker mVisibilityChecker;
    private final Handler mVisibilityHandler;
    private final VisibilityRunnable mVisibilityRunnable;
    private VisibilityTrackerListener mVisibilityTrackerListener;
    WeakReference<ViewTreeObserver> mWeakViewTreeObserver;

    static class TrackingInfo {
        long mAccessOrder;
        int mMaxInvisiblePercent;
        int mMinViewablePercent;
        Integer mMinVisiblePx;
        View mRootView;

        TrackingInfo() {
        }
    }

    public static class VisibilityChecker {
        private final Rect mClipRect;

        public VisibilityChecker() {
            this.mClipRect = new Rect();
        }

        public boolean hasRequiredTimeElapsed(long r3, int r5) {
            if ((SystemClock.uptimeMillis() - r3) < r5) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isVisible(View r8, View r9, int r10, Integer r11) {
            if (r9 != null) goto L5;
            return false;
        L5:
            if (r9.getVisibility() == 0) goto L7;
            return false;
        L7:
            if (r8.getParent() != null) goto L10;
            return false;
        L10:
            if (r9.getGlobalVisibleRect(this.mClipRect) == true) goto L12;
            return false;
        L12:
            long r1 = ((long) this.mClipRect.height()) * ((long) this.mClipRect.width());
            long r3 = ((long) r9.getHeight()) * ((long) r9.getWidth());
            if (r3 > 0) goto L16;
            return false;
        L16:
            if (r11 == null) goto L24;
            if (r11.intValue() <= 0) goto L24;
            if (r1 < r11.intValue()) goto L27;
            return true;
        L27:
            return false;
        L24:
            if ((r1 * 100) < (((long) r10) * r3)) goto L30;
            return true;
        L30:
            return false;
        }
    }

    class VisibilityRunnable implements Runnable {
        private final ArrayList<View> mInvisibleViews;
        private final ArrayList<View> mVisibleViews;
        final /* synthetic */ VisibilityTracker this$0;

        VisibilityRunnable(VisibilityTracker r1) {
            this.this$0 = r1;
            this.mInvisibleViews = new ArrayList();
            this.mVisibleViews = new ArrayList();
        }

        @Override // java.lang.Runnable
        public void run() {
            VisibilityTracker.access$002(this.this$0, false);
            Iterator r0 = VisibilityTracker.access$100(this.this$0).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L13;
            Map.Entry r1 = (Map.Entry) r0.next();
            View r2 = (View) r1.getKey();
            int r3 = ((TrackingInfo) r1.getValue()).mMinViewablePercent;
            int r4 = ((TrackingInfo) r1.getValue()).mMaxInvisiblePercent;
            Integer r5 = ((TrackingInfo) r1.getValue()).mMinVisiblePx;
            View r6 = ((TrackingInfo) r1.getValue()).mRootView;
            if (VisibilityTracker.access$200(this.this$0).isVisible(r6, r2, r3, r5) == true) goto L7;
            if (VisibilityTracker.access$200(this.this$0).isVisible(r6, r2, r4, null) == true) goto L4;
            ArrayList<View> r7 = this.mInvisibleViews;
        L8:
            r7.add(r2);
            goto L4
        L7:
            r7 = this.mVisibleViews;
            goto L8
        L13:
            if (VisibilityTracker.access$300(this.this$0) == null) goto L15;
            VisibilityTracker.access$300(this.this$0).onVisibilityChanged(this.mVisibleViews, this.mInvisibleViews);
        L15:
            this.mVisibleViews.clear();
            this.mInvisibleViews.clear();
        }
    }

    public interface VisibilityTrackerListener {
        void onVisibilityChanged(List<View> r1, List<View> r2);
    }

    public VisibilityTracker(Context r4) {
        this(r4, new WeakHashMap(10), new VisibilityChecker(), new Handler());
    }

    VisibilityTracker(Context r3, Map<View, TrackingInfo> r4, VisibilityChecker r5, Handler r6) {
        this.mAccessCounter = 0;
        this.mTrackedViews = r4;
        this.mVisibilityChecker = r5;
        this.mVisibilityHandler = r6;
        this.mVisibilityRunnable = new VisibilityRunnable(this);
        this.mTrimmedViews = new ArrayList(50);
        this.mOnPreDrawListener = new AnonymousClass1(this);
        this.mWeakViewTreeObserver = new WeakReference(null);
        setViewTreeObserver(r3, null);
    }

    static /* synthetic */ boolean access$002(VisibilityTracker r0, boolean r1) {
        r0.mIsVisibilityScheduled = r1;
        return r1;
    }

    static /* synthetic */ Map access$100(VisibilityTracker r0) {
        return r0.mTrackedViews;
    }

    static /* synthetic */ VisibilityChecker access$200(VisibilityTracker r0) {
        return r0.mVisibilityChecker;
    }

    static /* synthetic */ VisibilityTrackerListener access$300(VisibilityTracker r0) {
        return r0.mVisibilityTrackerListener;
    }

    private void setViewTreeObserver(Context r2, View r3) {
        ViewTreeObserver r0 = this.mWeakViewTreeObserver.get();
        if (r0 != null) goto L5;
    L7:
        View r4 = Views.getTopmostView(r2, r3);
        if (r4 != null) goto L11;
        LogUtil.show("Unable to set Visibility Tracker due to no available root view.");
        return;
    L11:
        ViewTreeObserver r5 = r4.getViewTreeObserver();
        if (r5.isAlive() == true) goto L15;
        LogUtil.show("Visibility Tracker was unable to track views because the root view tree observer was not alive");
        return;
    L15:
        this.mWeakViewTreeObserver = new WeakReference(r5);
        r5.addOnPreDrawListener(this.mOnPreDrawListener);
        return;
    L5:
        if (r0.isAlive() == false) goto L7;
    }

    private void trimTrackedViews(long r6) {
        Iterator<Map.Entry<View, TrackingInfo>> r0 = this.mTrackedViews.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<View, TrackingInfo> r1 = r0.next();
        if (r1.getValue().mAccessOrder >= r6) goto L4;
        this.mTrimmedViews.add(r1.getKey());
        goto L4
    L8:
        Iterator<View> r7 = this.mTrimmedViews.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        removeView(r7.next());
        goto L10
    L12:
        this.mTrimmedViews.clear();
    }

    public void addView(View r1, int r2, Integer r3) {
        addView(r1, r1, r2, r3);
    }

    public void addView(View r5, View r6, int r7, int r8, Integer r9) {
        setViewTreeObserver(r6.getContext(), r6);
        TrackingInfo r0 = this.mTrackedViews.get(r6);
        if (r0 != null) goto L5;
        r0 = new TrackingInfo();
        this.mTrackedViews.put(r6, r0);
        scheduleVisibilityCheck();
    L5:
        int r10 = Math.min(r8, r7);
        r0.mRootView = r5;
        r0.mMinViewablePercent = r7;
        r0.mMaxInvisiblePercent = r10;
        long r11 = this.mAccessCounter;
        r0.mAccessOrder = r11;
        r0.mMinVisiblePx = r9;
        long r12 = r11 + 1;
        this.mAccessCounter = r12;
        if ((r12 % 50) != 0) goto L9;
        trimTrackedViews(r12 - 50);
        return;
    }

    public void addView(View r7, View r8, int r9, Integer r10) {
        addView(r7, r8, r9, r9, r10);
    }

    public void clear() {
        this.mTrackedViews.clear();
        this.mVisibilityHandler.removeMessages(0);
        this.mIsVisibilityScheduled = false;
    }

    public void destroy() {
        clear();
        ViewTreeObserver r0 = this.mWeakViewTreeObserver.get();
        if (r0 != null) goto L5;
    L7:
        this.mWeakViewTreeObserver.clear();
        this.mVisibilityTrackerListener = null;
        return;
    L5:
        if (r0.isAlive() == false) goto L7;
        r0.removeOnPreDrawListener(this.mOnPreDrawListener);
        goto L7
    }

    public void removeView(View r2) {
        this.mTrackedViews.remove(r2);
    }

    public void scheduleVisibilityCheck() {
        if (this.mIsVisibilityScheduled == false) goto L5;
        return;
    L5:
        this.mIsVisibilityScheduled = true;
        this.mVisibilityHandler.postDelayed(this.mVisibilityRunnable, 100);
    }

    public void setVisibilityTrackerListener(VisibilityTrackerListener r1) {
        this.mVisibilityTrackerListener = r1;
    }
}
