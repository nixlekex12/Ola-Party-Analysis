package com.tencent.tcr.sdk.api.view;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.data.RemoteDesktopInfo;
import com.tencent.tcr.sdk.hide.h;
import com.tencent.tcr.sdk.hide.i;
import com.tencent.tcr.sdk.hide.l;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes4.dex */
public class PcTouchListener implements View.OnTouchListener, Observer {
    private float mAccumulatedX;
    private float mAccumulatedY;
    private float mClickingPosX;
    private float mClickingPosY;
    private Bitmap mCursorBitmap;
    private boolean mCursorVisibility;
    private boolean mDoubleClickFinished;
    private OnDoubleClickListener mDoubleClickListener;
    public final Handler mHandler;
    private int mHotSpotX;
    private int mHotSpotY;
    private int mInitMovementX;
    private int mInitMovementY;
    private boolean mIsClicking;
    private boolean mIsCursorShown;
    private boolean mIsLongPressed;
    private boolean mIsMoving;
    private boolean mIsRelativeMove;
    private TouchEvent mLastTouch;
    private OnClickListener mLongClickListener;
    private float mMoveSensitivity;
    private PcZoomHandler mPcZoomHandler;
    private i mSession;
    private final TcrSession.Observer mSessionObserver;
    private OnClickListener mShortClickListener;
    private float mTouchDownX;
    private float mTouchDownY;
    private int mViewPortHeight;
    private int mViewPortWidth;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.view.PcTouchListener$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$tcr$sdk$api$TcrSession$Event = null;

        static {
            int[] r0 = new int[TcrSession.Event.values().length];
            $SwitchMap$com$tencent$tcr$sdk$api$TcrSession$Event = r0;
            r0[TcrSession.Event.CURSOR_IMAGE_INFO.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    public interface OnClickListener {
        void onClickDown();

        void onClickUp();
    }

    public interface OnDoubleClickListener {
        void onDoubleClick();
    }

    public static final class TouchEvent {
        public int actionType;
        public long eventTime;
        public float movementX;
        public float movementY;
        public float x;
        public float y;

        public TouchEvent(int r1, float r2, float r3, float r4, float r5, long r6) {
            this.actionType = r1;
            this.x = r2;
            this.y = r3;
            this.movementX = r4;
            this.movementY = r5;
            this.eventTime = r6;
        }
    }

    public PcTouchListener(@NonNull TcrSession r4) {
        this.mIsClicking = false;
        this.mIsLongPressed = false;
        this.mIsMoving = false;
        this.mInitMovementX = -1;
        this.mInitMovementY = -1;
        this.mIsCursorShown = false;
        this.mIsRelativeMove = false;
        this.mMoveSensitivity = 1.0f;
        this.mCursorVisibility = true;
        TcrSession.Observer r0 = new AnonymousClass1(this);
        this.mSessionObserver = r0;
        this.mHandler = new Handler(new AnonymousClass2(this));
        this.mPcZoomHandler = new PcZoomHandler(this);
        this.mShortClickListener = new PcClickListener(r4);
        this.mLongClickListener = new PcClickListener(r4);
        i r5 = (i) r4;
        this.mSession = r5;
        r5.b(r0);
        l.a().addObserver(this);
    }

    public static /* synthetic */ int access$002(PcTouchListener r0, int r1) {
        r0.mHotSpotX = r1;
        return r1;
    }

    public static /* synthetic */ int access$102(PcTouchListener r0, int r1) {
        r0.mHotSpotY = r1;
        return r1;
    }

    public static /* synthetic */ Bitmap access$202(PcTouchListener r0, Bitmap r1) {
        r0.mCursorBitmap = r1;
        return r1;
    }

    public static /* synthetic */ void access$300(PcTouchListener r0) {
        r0.updateCursor();
    }

    public static /* synthetic */ boolean access$402(PcTouchListener r0, boolean r1) {
        r0.mIsLongPressed = r1;
        return r1;
    }

    public static /* synthetic */ void access$500(PcTouchListener r0) {
        r0.longClickDown();
    }

    public static /* synthetic */ boolean access$602(PcTouchListener r0, boolean r1) {
        r0.mIsClicking = r1;
        return r1;
    }

    public static /* synthetic */ void access$700(PcTouchListener r0) {
        r0.clickDown();
    }

    public static /* synthetic */ void access$800(PcTouchListener r0) {
        r0.clickUp();
    }

    private int actionType(MotionEvent r3) {
        if (r3.getActionMasked() != 0) goto L5;
        int r0 = 0;
    L7:
        if (r3.getActionMasked() != 2) goto L10;
        return 2;
    L10:
        return r0;
    L5:
        r0 = 1;
        goto L7
    }

    private void clickDown() {
        d.a("PcTouchListener", "click down.");
        OnClickListener r0 = this.mShortClickListener;
        if (r0 == null) goto L6;
        r0.onClickDown();
        return;
    }

    private void clickUp() {
        d.a("PcTouchListener", "click up.");
        OnClickListener r0 = this.mShortClickListener;
        if (r0 == null) goto L6;
        r0.onClickUp();
        return;
    }

    private void determineClickEvents(MotionEvent r6) {
        int r0 = r6.getActionMasked();
        if (r0 != 0) goto L5;
        this.mIsMoving = false;
        if (this.mLongClickListener != null) goto L37;
        if (this.mDoubleClickListener != null) goto L37;
        clickDown();
        return;
    L37:
        if (this.mIsClicking == false) goto L39;
        this.mHandler.removeMessages(2);
        doubleClick();
        this.mIsClicking = false;
        this.mDoubleClickFinished = true;
        return;
    L39:
        this.mClickingPosX = r6.getX(0);
        this.mClickingPosY = r6.getY(0);
        pendingLongClickDown();
        this.mIsClicking = true;
        return;
    L5:
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L9;
        return;
    L9:
        if (isMoved(this.mTouchDownX, this.mTouchDownY, r6) == false) goto L41;
        this.mHandler.removeMessages(1);
        d.k("PcTouchListener", "determineClickEvents() move");
        if (this.mIsMoving == false) goto L13;
        return;
    L13:
        if (this.mIsClicking == false) goto L15;
        clickDown();
    L15:
        this.mIsMoving = true;
        this.mIsClicking = false;
        return;
    L41:
        return;
    L16:
        this.mHandler.removeMessages(1);
        d.k("PcTouchListener", "determineClickEvents() up");
        OnClickListener r7 = this.mLongClickListener;
        if (r7 == null) goto L22;
        if (this.mIsLongPressed == false) goto L22;
        longClickUp();
        return;
    L22:
        if (this.mDoubleClickListener != null) goto L24;
        if (r7 != null) goto L29;
        clickUp();
        return;
    L29:
        this.mHandler.sendEmptyMessage(2);
        return;
    L24:
        if (this.mDoubleClickFinished == false) goto L26;
        this.mDoubleClickFinished = false;
        return;
    L26:
        this.mHandler.sendEmptyMessageDelayed(2, ViewConfiguration.getTapTimeout());
    }

    private void doubleClick() {
        d.a("PcTouchListener", "double click.");
        if (this.mDoubleClickListener == null) goto L6;
        this.mSession.getMouse().onMouseMoveTo((int) this.mClickingPosX, (int) this.mClickingPosY);
        this.mDoubleClickListener.onDoubleClick();
        return;
    }

    private int getRenderViewHeight() {
        TcrRenderView r0 = this.mSession.c();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getHeight();
    }

    private int getRenderViewWidth() {
        TcrRenderView r0 = this.mSession.c();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getWidth();
    }

    private static boolean isMoved(float r3, float r4, @NonNull MotionEvent r5) {
        if (r5.getActionMasked() == 2) goto L5;
        return false;
    L5:
        int r0 = ViewConfiguration.get(h.a).getScaledTouchSlop();
        int r1 = r0 * r0;
        int r6 = (int) (r3 - r5.getX(0));     // Catch: Exception -> L11
        int r7 = (int) (r4 - r5.getY(0));
        if (((r6 * r6) + (r7 * r7)) <= r1) goto L14;
        return true;
    L14:
        return false;
    L15:
        return false;
    }

    private void longClickDown() {
        d.a("PcTouchListener", "long click down.");
        OnClickListener r0 = this.mLongClickListener;
        if (r0 == null) goto L6;
        r0.onClickDown();
        return;
    }

    private void longClickUp() {
        d.a("PcTouchListener", "long click up.");
        OnClickListener r0 = this.mLongClickListener;
        if (r0 == null) goto L5;
        r0.onClickUp();
    L5:
        this.mIsLongPressed = false;
    }

    private void markTouchDown(MotionEvent r3) {
        if (r3.getActionMasked() != 0) goto L6;
        this.mTouchDownX = r3.getX(0);
        this.mTouchDownY = r3.getY(0);
        return;
    }

    private void moveDeltaToRemoteSystem(float r5, float r6) {
        int r0 = this.mViewPortWidth;
        if (r0 == 0) goto L9;
        int r1 = this.mViewPortHeight;
        if (r1 == 0) goto L9;
        float r2 = this.mMoveSensitivity;
        this.mSession.getMouse().onMouseDeltaMove((int) (((r5 * r2) * 8192.0f) / r0), (int) (((r6 * r2) * 8192.0f) / r1));
        return;
    L9:
        d.b("PcTouchListener", String.format(Locale.ENGLISH, "Cannot calculate remote pos, viewport:[%d,%d]", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mViewPortHeight)}));
    }

    private void moveRemotePosTo(float r9, float r10) {
        int r0 = this.mViewPortWidth;
        if (r0 != 0) goto L5;
    L9:
        d.b("PcTouchListener", String.format(Locale.ENGLISH, "Cannot calculate remote pos, viewport:[%d,%d]", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mViewPortHeight)}));
        return;
    L5:
        if (this.mViewPortHeight == 0) goto L9;
        int r1 = (r0 - getRenderViewWidth()) / 2;
        int r3 = (this.mViewPortHeight - getRenderViewHeight()) / 2;
        float r2 = Math.min(Math.max(0.0f, r1 + r9), this.mViewPortWidth);
        float r4 = Math.min(Math.max(0.0f, r3 + r10), this.mViewPortHeight);
        float r5 = (r2 * 8192.0f) / this.mViewPortWidth;
        float r6 = (r4 * 8192.0f) / this.mViewPortHeight;
        StringBuilder r7 = new StringBuilder();
        r7.append("move to calculated (");
        int r8 = (int) r5;
        r7.append(r8);
        r7.append(",");
        int r11 = (int) r6;
        r7.append(r11);
        r7.append("),origin:[");
        r7.append(r9);
        r7.append(",");
        r7.append(r10);
        r7.append("]offset:[");
        r7.append(r1);
        r7.append(",");
        r7.append(r3);
        r7.append("]");
        d.k("PcTouchListener", r7.toString());
        this.mSession.getMouse().onMouseMoveTo(r8, r11);
    }

    private TouchEvent obtainTouchEvent(MotionEvent r11) {
        if (this.mInitMovementX != (-1)) goto L5;
    L6:
        this.mInitMovementX = getRenderViewWidth() / 2;
        this.mInitMovementY = getRenderViewHeight() / 2;
    L7:
        TouchEvent r0 = new TouchEvent(actionType(r11), r11.getX(0), r11.getY(0), this.mInitMovementX, this.mInitMovementY, System.currentTimeMillis());
        this.mInitMovementX = 0;
        this.mInitMovementY = 0;
        TouchEvent r12 = this.mLastTouch;
        if (r12 == null) goto L10;
        r0.movementX = r0.x - r12.x;
        r0.movementY = r0.y - r12.y;
    L10:
        this.mLastTouch = r0;
        return r0;
    L5:
        if (this.mInitMovementY != (-1)) goto L7;
        goto L6
    }

    private void onMoveTo(float r1, float r2) {
        updateCursorPos(r1, r2);
        moveRemotePosTo(r1, r2);
    }

    private void pendingLongClickDown() {
        this.mIsLongPressed = false;
        this.mHandler.sendEmptyMessageDelayed(1, ViewConfiguration.getLongPressTimeout());
        d.k("PcTouchListener", "pendingLongClickDown()");
    }

    private boolean processMultipleFinger(View r2, MotionEvent r3) {
        PcZoomHandler r0 = this.mPcZoomHandler;
        if (r0 == null) goto L7;
        if (r0.onTouch(r2, r3) == false) goto L7;
    L12:
        return true;
    L7:
        if (r3.getActionMasked() == 5) goto L12;
        if (r3.getActionMasked() == 6) goto L12;
        return false;
    }

    private void processSingleFinger(MotionEvent r1) {
        markTouchDown(r1);
        processTouchEvent(r1);
        determineClickEvents(r1);
    }

    private void processTouchEvent(MotionEvent r3) {
        if (r3.getActionMasked() != 2) goto L5;
    L11:
        processMoveEvent(r3);
        return;
    L5:
        if (r3.getActionMasked() == 0) goto L11;
        if (r3.getActionMasked() != 1) goto L13;
        this.mLastTouch = null;
        return;
    }

    private void updateCursor() {
        if (this.mViewPortWidth != 0) goto L6;
        d.a("PcTouchListener", "updateCursor() mViewPortWidth=0");
        return;
    L6:
        RemoteDesktopInfo r0 = this.mSession.a();
        if (r0 != null) goto L11;
        d.a("PcTouchListener", "updateCursor() remoteDesktopInfo=null");
        return;
    L11:
        if (r0.mScreenHeight != 0) goto L15;
        d.a("PcTouchListener", "updateCursor() mRemoteHeight=0");
        return;
    L15:
        if (this.mCursorBitmap != null) goto L18;
        d.a("PcTouchListener", "updateCursor() mCursorBitmap=null");
        return;
    L18:
        TcrRenderView r2 = this.mSession.c();
        if (r2 != null) goto L22;
        d.a("PcTouchListener", "updateCursor() renderView=null");
        return;
    L22:
        int r1 = (int) (((((double) this.mCursorBitmap.getHeight()) * 1.0d) / ((double) r0.mScreenHeight)) * ((double) this.mViewPortWidth));
        r2.setCursorImage(this.mCursorBitmap, r1);
        if (this.mCursorVisibility == false) goto L25;
        boolean r3 = r0.mCursorShowing;
    L26:
        r2.setCursorVisibility(r3);
        if (this.mIsCursorShown == true) goto L29;
        updateCursorPos((float) (((double) getRenderViewWidth()) / 2.0d), (float) (((double) getRenderViewHeight()) / 2.0d));
    L29:
        this.mIsCursorShown = true;
        return;
    L25:
        r3 = false;
        goto L26
    }

    private void updateCursorPos(float r3, float r4) {
        TcrRenderView r0 = this.mSession.c();
        if (r0 != null) goto L6;
        d.a("PcTouchListener", "updateCursorPos() renderView=null");
        return;
    L6:
        r0.setCursorPos((int) (r3 - this.mHotSpotX), (int) (r4 - this.mHotSpotY));
    }

    public PcZoomHandler getZoomHandler() {
        return this.mPcZoomHandler;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r2, MotionEvent r3) {
        if (processMultipleFinger(r2, r3) == false) goto L5;
        return true;
    L5:
        processSingleFinger(r3);
        return true;
    }

    public void processMoveEvent(MotionEvent r4) {
        TouchEvent r5 = obtainTouchEvent(r4);
        RemoteDesktopInfo r0 = this.mSession.a();
        if (r0 != null) goto L7;
        d.a("PcTouchListener", "processMoveEvent(event) failed, remoteDesktopInfo=null");
        return;
    L7:
        if (r0.mCursorShowing == true) goto L9;
        moveDeltaToRemoteSystem(r5.movementX, r5.movementY);
        return;
    L9:
        if (this.mIsRelativeMove == false) goto L12;
        float r1 = this.mAccumulatedX;
        float r2 = r5.movementX;
        float r3 = this.mMoveSensitivity;
        float r6 = r1 + (r2 * r3);
        this.mAccumulatedX = r6;
        float r7 = this.mAccumulatedY + (r5.movementY * r3);
        this.mAccumulatedY = r7;
        onMoveTo(r6, r7);
        return;
    L12:
        float r8 = r5.x;
        this.mAccumulatedX = r8;
        float r9 = r5.y;
        this.mAccumulatedY = r9;
        onMoveTo(r8, r9);
    }

    public void release() {
        this.mSession.a(this.mSessionObserver);
        this.mSession = null;
        int r0 = l.h;
        l.b.a.deleteObserver(this);
    }

    public void resetTouch() {
        d.a("PcTouchListener", "reset Touch");
        this.mTouchDownX = 0.0f;
        this.mTouchDownY = 0.0f;
        this.mHandler.removeMessages(1);
        this.mHandler.removeMessages(2);
    }

    public void setDoubleClickListener(@Nullable OnDoubleClickListener r1) {
        this.mDoubleClickListener = r1;
    }

    public void setLongClickListener(@Nullable OnClickListener r1) {
        this.mLongClickListener = r1;
    }

    public void setMouseConfig(boolean r5, float r6, boolean r7) {
        this.mIsRelativeMove = r5;
        this.mCursorVisibility = r7;
        if (r6 >= 0.01d) goto L5;
    L7:
        d.l("PcTouchListener", "setMouseConfig moveSensitivity failed,moveSensitivity needs to be in the range [0.01,10.0]. Now moveSensitivity=" + this.mMoveSensitivity);
    L8:
        i r8 = this.mSession;
        if (r8 == null) goto L14;
        TcrRenderView r9 = r8.c();
        if (r9 == null) goto L15;
        r9.setCursorVisibility(this.mCursorVisibility);
        return;
    L15:
        return;
    L14:
        return;
    L5:
        if (r6 > 10.0f) goto L7;
        this.mMoveSensitivity = r6;
        goto L8
    }

    public void setShortClickListener(@Nullable OnClickListener r1) {
        this.mShortClickListener = r1;
    }

    public void setZoomHandler(@Nullable PcZoomHandler r1) {
        this.mPcZoomHandler = r1;
    }

    @Override // java.util.Observer
    public void update(Observable r1, Object r2) {
        if ((r1 instanceof l) == false) goto L6;
        Rect r3 = (Rect) r2;
        this.mViewPortWidth = r3.right;
        this.mViewPortHeight = r3.bottom;
        updateCursor();
        return;
    }
}
