package org.cocos2dx.lib.js.debugHelper;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.cocos2dx.lib.common.Utils;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public class DebugView extends LinearLayout implements Cocos2dxHelper.OnGameInfoUpdatedListener, FpsCallback {
    private final int[] TEXT_COLORS;
    private boolean canExecuteJob;
    private TextView fdCountView;
    private int index;
    private TextView mFPSTextView;
    private TextView mGLOptModeTextView;
    private final SparseArray<TextView> mGameInfoViewMap;
    private TextView mJSBInvocationTextView;
    private final Runnable runnable;
    private TextView threadCountView;

    /* JADX INFO: renamed from: org.cocos2dx.lib.js.debugHelper.DebugView$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ DebugView this$0;

        public AnonymousClass1(DebugView r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(AnonymousClass1 r0, int r1, int r2, int r3) {
            r0.lambda$run$0(r1, r2, r3);
        }

        public static /* synthetic */ void b(AnonymousClass1 r0) {
            r0.lambda$run$1();
        }

        private /* synthetic */ void lambda$run$0(int r4, int r5, int r6) {
            DebugView.access$200(this.this$0).setText("Thread: " + r4);
            DebugView.access$300(this.this$0).setText("FD: " + r5 + ", max: " + r6);
        }

        private /* synthetic */ void lambda$run$1() {
            DebugView.access$100(this.this$0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DebugView.access$000(this.this$0) == false) goto L6;
            final int r0 = Utils.getUsedFDCount();
            final int r1 = Utils.getMaxFDCount();
            final int r2 = Utils.getUsedThreadCount();
            this.this$0.post(new e(this, r2, r0, r1));
            this.this$0.postDelayed(new f(this), 1000);
            return;
        }
    }

    public DebugView(Context r2) {
        this(r2, null);
    }

    public DebugView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public DebugView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.TEXT_COLORS = new int[]{-65536, -16711936, -1, -65281, -256, -16711681};
        this.index = 1;
        this.canExecuteJob = false;
        this.mGameInfoViewMap = new SparseArray();
        this.runnable = new AnonymousClass1(this);
        init();
    }

    public static /* synthetic */ void a(DebugView r0, int r1, String r2) {
        r0.lambda$onGameInfoUpdated$3(r1, r2);
    }

    public static /* synthetic */ boolean access$000(DebugView r0) {
        return r0.canExecuteJob;
    }

    public static /* synthetic */ void access$100(DebugView r0) {
        r0.startPerfInfo();
    }

    public static /* synthetic */ TextView access$200(DebugView r0) {
        return r0.threadCountView;
    }

    public static /* synthetic */ TextView access$300(DebugView r0) {
        return r0.fdCountView;
    }

    public static /* synthetic */ void b(DebugView r0) {
        r0.lambda$onDisableBatchGLCommandsToNative$2();
    }

    public static /* synthetic */ void c(DebugView r0, int r1) {
        r0.lambda$onJSBInvocationCountUpdated$1(r1);
    }

    private TextView createTextView() {
        TextView r0 = new TextView(getContext());
        int[] r1 = this.TEXT_COLORS;
        r0.setTextColor(r1[this.index % r1.length]);
        r0.setTextSize(2, 8.0f);
        this.index++;
        return r0;
    }

    public static /* synthetic */ void d(DebugView r0, float r1) {
        r0.lambda$onFPSUpdated$0(r1);
    }

    private TextView getGameInfoTextView(int r3) {
        TextView r0 = this.mGameInfoViewMap.get(r3);
        if (r0 != null) goto L6;
        TextView r1 = createTextView();
        this.mGameInfoViewMap.put(r3, r1);
        addView(r1);
        return r1;
    L6:
        return r0;
    }

    private void init() {
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(-2, -2);
        r0.topMargin = Utils.getNavHeight(getContext());
        setLayoutParams(r0);
        setBackgroundColor(Color.argb(TJ.FLAG_FORCESSE3, 0, 0, 0));
        setOrientation(1);
        setPadding(30, 30, 30, 30);
        ViewGroup.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2);
        TextView r2 = createTextView();
        this.mFPSTextView = r2;
        addView(r2, r1);
        TextView r3 = createTextView();
        this.mJSBInvocationTextView = r3;
        addView(r3, r1);
        TextView r4 = createTextView();
        this.mGLOptModeTextView = r4;
        r4.setText("GL Opt: Enabled");
        addView(this.mGLOptModeTextView, r1);
        TextView r5 = createTextView();
        this.fdCountView = r5;
        addView(r5, r1);
        TextView r6 = createTextView();
        this.threadCountView = r6;
        addView(r6, r1);
    }

    private /* synthetic */ void lambda$onDisableBatchGLCommandsToNative$2() {
        this.mGLOptModeTextView.setText("GL Opt: Disabled");
    }

    private /* synthetic */ void lambda$onFPSUpdated$0(float r4) {
        int r5 = (int) Math.ceil(r4);
        this.mFPSTextView.setText("FPS: " + r5);
    }

    private /* synthetic */ void lambda$onGameInfoUpdated$3(int r1, String r2) {
        getGameInfoTextView(r1).setText(r2);
    }

    private /* synthetic */ void lambda$onJSBInvocationCountUpdated$1(int r4) {
        this.mJSBInvocationTextView.setText("JSB: " + r4);
    }

    private void startPerfInfo() {
        YYRtExecutor.postToWorkThread(this.runnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.canExecuteJob = true;
        startPerfInfo();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.canExecuteJob = false;
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
    public void onDisableBatchGLCommandsToNative() {
        post(new a(this));
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
    public void onFPSUpdated(final float r2) {
        post(new c(this, r2));
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
    public void onGameInfoUpdated(final int r2, final String r3) {
        post(new d(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
    public void onJSBInvocationCountUpdated(final int r2) {
        post(new b(this, r2));
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
    public void onOpenDebugView() {
    }
}
