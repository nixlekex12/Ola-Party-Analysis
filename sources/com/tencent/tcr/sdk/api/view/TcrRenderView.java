package com.tencent.tcr.sdk.api.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.hide.l;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TcrRenderView extends FrameLayout {
    private boolean isMouseInputFirst;
    private View mCursor;
    private float mCursorCoordinateX;
    private float mCursorCoordinateY;
    private boolean mEnableInputDeviceEventHandler;

    @NonNull
    private final InputDeviceEventHandler mInputDeviceEventHandler;
    public Observer mObserver;
    private View.OnTouchListener mOnTouchListener;
    public final View mRenderView;
    public final TcrRenderViewType mTcrRenderViewType;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.view.TcrRenderView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$InputDeviceType = null;

        static {
            int[] r0 = new int[InputDeviceType.values().length];
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$InputDeviceType = r0;
            r0[InputDeviceType.MOUSE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$InputDeviceType[InputDeviceType.KEYBOARD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$InputDeviceType[InputDeviceType.GAMEPAD.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum InputDeviceType extends Enum<InputDeviceType> {
        private static final /* synthetic */ InputDeviceType[] $VALUES = null;
        public static final InputDeviceType GAMEPAD = null;
        public static final InputDeviceType KEYBOARD = null;
        public static final InputDeviceType MOUSE = null;

        static {
            InputDeviceType r0 = new InputDeviceType("MOUSE", 0);
            MOUSE = r0;
            InputDeviceType r1 = new InputDeviceType("KEYBOARD", 1);
            KEYBOARD = r1;
            InputDeviceType r3 = new InputDeviceType("GAMEPAD", 2);
            GAMEPAD = r3;
            $VALUES = new InputDeviceType[]{r0, r1, r3};
        }

        private InputDeviceType(String r1, int r2) {
            super(r1, r2);
        }

        public static InputDeviceType valueOf(String r1) {
            return (InputDeviceType) Enum.valueOf(InputDeviceType.class, r1);
        }

        public static InputDeviceType[] values() {
            return (InputDeviceType[]) $VALUES.clone();
        }
    }

    public interface Observer {
        void onFirstFrameRendered();

        void onFrame(Bitmap r1);
    }

    public static final enum ScaleType extends Enum<ScaleType> {
        private static final /* synthetic */ ScaleType[] $VALUES = null;
        public static final ScaleType SCALE_ASPECT_CROP = null;
        public static final ScaleType SCALE_ASPECT_FILL = null;
        public static final ScaleType SCALE_ASPECT_FIT = null;

        static {
            ScaleType r0 = new ScaleType("SCALE_ASPECT_FIT", 0);
            SCALE_ASPECT_FIT = r0;
            ScaleType r1 = new ScaleType("SCALE_ASPECT_CROP", 1);
            SCALE_ASPECT_CROP = r1;
            ScaleType r3 = new ScaleType("SCALE_ASPECT_FILL", 2);
            SCALE_ASPECT_FILL = r3;
            $VALUES = new ScaleType[]{r0, r1, r3};
        }

        private ScaleType(String r1, int r2) {
            super(r1, r2);
        }

        public static ScaleType valueOf(String r1) {
            return (ScaleType) Enum.valueOf(ScaleType.class, r1);
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }
    }

    public static final enum TcrRenderViewType extends Enum<TcrRenderViewType> {
        private static final /* synthetic */ TcrRenderViewType[] $VALUES = null;
        public static final TcrRenderViewType SURFACE = null;
        public static final TcrRenderViewType TEXTURE = null;

        static {
            TcrRenderViewType r0 = new TcrRenderViewType("SURFACE", 0);
            SURFACE = r0;
            TcrRenderViewType r1 = new TcrRenderViewType("TEXTURE", 1);
            TEXTURE = r1;
            $VALUES = new TcrRenderViewType[]{r0, r1};
        }

        private TcrRenderViewType(String r1, int r2) {
            super(r1, r2);
        }

        public static TcrRenderViewType valueOf(String r1) {
            return (TcrRenderViewType) Enum.valueOf(TcrRenderViewType.class, r1);
        }

        public static TcrRenderViewType[] values() {
            return (TcrRenderViewType[]) $VALUES.clone();
        }
    }

    public static final enum VideoRotation extends Enum<VideoRotation> {
        private static final /* synthetic */ VideoRotation[] $VALUES = null;
        public static final VideoRotation ROTATION_0 = null;
        public static final VideoRotation ROTATION_180 = null;
        public static final VideoRotation ROTATION_270 = null;
        public static final VideoRotation ROTATION_90 = null;
        private final int value;

        static {
            VideoRotation r0 = new VideoRotation("ROTATION_0", 0, 0);
            ROTATION_0 = r0;
            VideoRotation r1 = new VideoRotation("ROTATION_90", 1, 90);
            ROTATION_90 = r1;
            VideoRotation r3 = new VideoRotation("ROTATION_180", 2, 180);
            ROTATION_180 = r3;
            VideoRotation r5 = new VideoRotation("ROTATION_270", 3, 270);
            ROTATION_270 = r5;
            $VALUES = new VideoRotation[]{r0, r1, r3, r5};
        }

        private VideoRotation(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static VideoRotation valueOf(String r1) {
            return (VideoRotation) Enum.valueOf(VideoRotation.class, r1);
        }

        public static VideoRotation[] values() {
            return (VideoRotation[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return Integer.toString(this.value);
        }
    }

    public TcrRenderView(@NonNull Context r3, TcrRenderViewType r4, @NonNull TcrSession r5) {
        super(r3);
        this.mEnableInputDeviceEventHandler = true;
        this.isMouseInputFirst = true;
        this.mCursorCoordinateX = 0.0f;
        this.mCursorCoordinateY = 0.0f;
        this.mTcrRenderViewType = r4;
        View r6 = createRenderView(r4);
        this.mRenderView = r6;
        r6.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r6.setFocusable(false);
        addView(r6);
        setFocusable(true);
        this.mInputDeviceEventHandler = new InputDeviceEventHandler(r5);
    }

    public abstract View createRenderView(TcrRenderViewType r1);

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent r2) {
        if (this.mEnableInputDeviceEventHandler == false) goto L7;
        return this.mInputDeviceEventHandler.handleGenericMotionEvent(r2);
    L7:
        return super.dispatchGenericMotionEvent(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r2) {
        if (this.mEnableInputDeviceEventHandler == false) goto L7;
        return this.mInputDeviceEventHandler.handleKeyEvent(r2);
    L7:
        return super.dispatchKeyEvent(r2);
    }

    public Map getKeyCodeMapping(InputDeviceType r2) {
        int r3 = AnonymousClass1.$SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$InputDeviceType[r2.ordinal()];
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L13;
        if (r3 != 3) goto L11;
        return InputDeviceEventHandler.GAMEPAD_MAP;
    L11:
        throw new RuntimeException("getKeyCodeMapping() error inputDeviceType");
    L13:
        return InputDeviceEventHandler.KEYBOARD_MAP;
    L15:
        return InputDeviceEventHandler.MOUSE_MAP;
    }

    public void handleMotion(MotionEvent r3) {
        if (this.mOnTouchListener != null) goto L5;
        return;
    L5:
        MotionEvent r4 = MotionEvent.obtain(r3);
        Matrix r0 = new Matrix();
        getMatrix().invert(r0);
        r4.transform(r0);
        this.mOnTouchListener.onTouch(this, r4);
        r4.recycle();
    }

    @Override // android.view.View
    public boolean onCapturedPointerEvent(MotionEvent r4) {
        View r0 = this.mCursor;
        if (r0 == null) goto L8;
        if (this.isMouseInputFirst == false) goto L8;
        this.mCursorCoordinateX = r0.getX();
        this.mCursorCoordinateY = this.mCursor.getY();
        this.isMouseInputFirst = false;
    L8:
        if (this.mEnableInputDeviceEventHandler == false) goto L15;
        if (r4.getAction() != 2) goto L13;
        this.mCursorCoordinateX += r4.getX(0);
        float r1 = this.mCursorCoordinateY + r4.getY(0);
        this.mCursorCoordinateY = r1;
        r4.setLocation(this.mCursorCoordinateX, r1);
    L13:
        return this.mInputDeviceEventHandler.handleMouseInputEvent(r4);
    L15:
        return super.onCapturedPointerEvent(r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        if (r2 == false) goto L11;
        d.k("TcrRenderView", "onLayout");
        int r7 = l.h;
        l r8 = l.b.a;
        int r9 = getWidth();
        int r10 = getHeight();
        if (r8.c == r9) goto L7;
    L9:
        r8.c = r9;
        r8.d = r10;
        d.a("ViewPort", String.format(Locale.ENGLISH, "setViewSize[%d,%d]", new Object[]{Integer.valueOf(r9), Integer.valueOf(r10)}));
        r8.d();
        return;
    L7:
        if (r8.d != r10) goto L9;
        return;
    }

    public abstract void release();

    public void setCursorImage(Bitmap r3, int r4) {
        View r0 = this.mCursor;
        if (r0 != null) goto L5;
        d.a("TcrRenderView", "add Cursor to GameView[" + r4 + "]");
        View r1 = new View(getContext());
        this.mCursor = r1;
        r1.setLayoutParams(new FrameLayout.LayoutParams(r4, r4));
        addView(this.mCursor);
    L6:
        this.mCursor.setBackgroundDrawable(new BitmapDrawable(r3));
        return;
    L5:
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        r2.width = r4;
        r2.height = r4;
        this.mCursor.setLayoutParams(r2);
        goto L6
    }

    public void setCursorPos(int r3, int r4) {
        int r5 = Math.min(Math.max(0, r3), getWidth());
        int r6 = Math.min(Math.max(0, r4), getHeight());
        View r0 = this.mCursor;
        if (r0 == null) goto L6;
        ((FrameLayout.LayoutParams) r0.getLayoutParams()).leftMargin = r5;
        ((FrameLayout.LayoutParams) this.mCursor.getLayoutParams()).topMargin = r6;
        View r7 = this.mCursor;
        r7.setLayoutParams(r7.getLayoutParams());
        return;
    }

    public void setCursorVisibility(boolean r2) {
        View r0 = this.mCursor;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public abstract void setDisplayDebugView(boolean r1);

    public abstract void setEnableFrameCallback(float r1);

    public void setEnableInputDeviceHandle(boolean r1) {
        this.mEnableInputDeviceEventHandler = r1;
    }

    public abstract void setEnableSuperResolution(boolean r1);

    public void setObserver(Observer r1) {
        this.mObserver = r1;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener r2) {
        super.setOnTouchListener(r2);
        this.mOnTouchListener = r2;
        if ((r2 instanceof PcTouchListener) == false) goto L6;
        this.mInputDeviceEventHandler.setPcTouchListener((PcTouchListener) r2);
        return;
    }

    public abstract void setVideoRotation(VideoRotation r1);

    public abstract void setVideoScaleType(@NonNull ScaleType r1);
}
