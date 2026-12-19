package com.yy.framework.core.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class r extends AbstractWindow {
    protected static final CopyOnWriteArrayList<a0> sGlobalMonitors = null;
    private final String TAG;
    private FrameLayout.LayoutParams frameLayoutParams;
    private boolean isfirst;
    private int mCurSoftInputMode;
    protected boolean mCurWindowShow;
    private boolean mDetached;
    private com.yy.framework.core.ui.dialog.frame.h mDialogLinkManager;
    private boolean mIsAssisted;
    protected boolean mIsWindowInForeground;
    private int mLastSoftInputMode;
    private ViewTreeObserver.OnGlobalLayoutListener mListener;
    private final d mMonitor;
    private e0 mPanelLayer;
    private int navigatorBarHeight;
    private int statusBarHeight;
    private int usableHeightPrevious;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ r g;

        a(r r1, int r2, boolean r3, int r4, int r5, int r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a1.f().e() <= this.a) goto L5;
            return;
        L5:
            if (r.hc(this.g) != null) goto L7;
        L9:
            Iterator<a0> r0 = r.sGlobalMonitors.iterator();
        L11:
            if (r0.hasNext() == false) goto L15;
            r0.next().d(this.b, this.c, this.d, this.f, this.a);
            goto L11
        L15:
            return;
        L7:
            if (r.hc(this.g).m() == false) goto L9;
        }
    }

    public interface b {
        long a();
    }

    private static class c implements ViewTreeObserver.OnGlobalLayoutListener {
        private WeakReference<r> a;

        public c(r r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            WeakReference<r> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.get() == null) goto L12;
            r r1 = this.a.get();
            if (r.gc(r1) == false) goto L9;
            r.mc(r1, StatusBarManager.INSTANCE.getStatusBarHeight(r1.getContext()));
            r.lc(r1, com.yy.base.utils.SystemUtils.j(r1.getContext()));
            r.pc(r1, r.qc(r1));
            r.jc(r1, false);
        L9:
            r1.possiblyResizeChildOfContent();
            return;
        }
    }

    private static class d implements b {
        private long a;
        private long b;

        private d() {
        }

        /* synthetic */ d(s r1) {
            this();
        }

        @Override // com.yy.framework.core.ui.r.b
        public long a() {
            return this.a;
        }

        void b() {
            this.b = SystemClock.uptimeMillis() - this.a;
        }

        void c() {
            this.a = SystemClock.uptimeMillis();
        }
    }

    static {
        sGlobalMonitors = new CopyOnWriteArrayList();
    }

    public r() {
        this.TAG = "DefaultWindow";
        this.mLastSoftInputMode = 32;
        this.mCurSoftInputMode = -1;
        this.mMonitor = new d(null);
        this.mCurWindowShow = false;
        this.isfirst = true;
        this.mIsAssisted = false;
        this.mListener = new c(this);
        onMonitorCreate();
    }

    public r(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.TAG = "DefaultWindow";
        this.mLastSoftInputMode = 32;
        this.mCurSoftInputMode = -1;
        this.mMonitor = new d(null);
        this.mCurWindowShow = false;
        this.isfirst = true;
        this.mIsAssisted = false;
        this.mListener = new c(this);
        onMonitorCreate();
        if (com.yy.base.utils.SystemUtils.w() == true) goto L5;
        return;
    L5:
        if (p1.E(r4) == true) goto L8;
        return;
    L8:
        throw new RuntimeException("Why window name is empty!");
    }

    public r(Context r2, g0 r3, String r4) {
        this(r2, r3, AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER, r4);
    }

    public static void addGlobalMonitor(a0 r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        CopyOnWriteArrayList<a0> r0 = sGlobalMonitors;
        if (r0.contains(r2) == true) goto L8;
        r0.add(r2);
        return;
    }

    private int computeOriginalHeight(int r2, int r3) {
        if (r3 == (r2 + this.navigatorBarHeight)) goto L5;
        return r3;
    L5:
        if (isNeedHideNavigationBar() == false) goto L8;
        return r3;
    L8:
        return r3 - this.navigatorBarHeight;
    }

    private int computeUsableHeight() {
        Rect r0 = new Rect();
        getWindowVisibleDisplayFrame(r0);
        return (r0.bottom - r0.top) + this.statusBarHeight;
    }

    static /* bridge */ /* synthetic */ boolean gc(r r0) {
        return r0.isfirst;
    }

    public static AbstractWindow getHisWidow(View r1) {
        if ((r1 instanceof AbstractWindow) == true) goto L5;
        ViewParent r2 = r1.getParent();
    L8:
        if ((r2 instanceof AbstractWindow) == true) goto L10;
        if (r2 == null) goto L13;
        r2 = r2.getParent();
    L13:
        if (r2 != null) goto L8;
        return null;
    L10:
        return (AbstractWindow) r2;
    L5:
        return (AbstractWindow) r1;
    }

    static /* bridge */ /* synthetic */ com.yy.framework.core.ui.dialog.frame.h hc(r r0) {
        return r0.mDialogLinkManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.base.memoryrecycle.views.g] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static boolean isHisWindowRealVisble(com.yy.base.memoryrecycle.views.g r1) {
        if ((r1 instanceof r) == false) goto L7;
    L5:
        return ((r) r1).mIsWindowInForeground;
    L7:
        if ((r1 instanceof View) == false) goto L15;
        r1 = ((View) r1).getParent();
    L10:
        if ((r1 instanceof r) == true) goto L5;
        if (r1 == 0) goto L14;
        r1 = r1.getParent();
    L14:
        if (r1 != 0) goto L10;
        return false;
    L15:
        return false;
    }

    static /* bridge */ /* synthetic */ void jc(r r0, boolean r1) {
        r0.isfirst = r1;
    }

    static /* bridge */ /* synthetic */ void lc(r r0, int r1) {
        r0.navigatorBarHeight = r1;
    }

    static /* bridge */ /* synthetic */ void mc(r r0, int r1) {
        r0.statusBarHeight = r1;
    }

    private void onMonitorCreate() {
        Iterator<a0> r0 = sGlobalMonitors.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().q(this);
        goto L4
    }

    static /* bridge */ /* synthetic */ void pc(r r0, int r1) {
        r0.usableHeightPrevious = r1;
    }

    static /* bridge */ /* synthetic */ int qc(r r0) {
        return r0.computeUsableHeight();
    }

    public static void removeGlobalMonitor(a0 r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        sGlobalMonitors.remove(r1);
    }

    private void resetAssist() {
        this.mIsAssisted = false;
        getViewTreeObserver().removeOnGlobalLayoutListener(this.mListener);
    }

    private void resetSoftInputMode() {
        int r0 = getSoftInputMode();
        if (r0 == this.mCurSoftInputMode) goto L5;
        return;
    L5:
        if (r0 != this.mLastSoftInputMode) goto L7;
        return;
    L7:
        if ((getContext() instanceof Activity) == false) goto L12;
        ((Activity) getContext()).getWindow().setSoftInputMode(this.mLastSoftInputMode);
        return;
    }

    private void storeLastSoftInputMode() {
        if ((getContext() instanceof Activity) == false) goto L6;
        this.mLastSoftInputMode = getSoftInputMode();
        return;
    }

    public void assistWindow(View r2) {
        if (this.mIsAssisted == false) goto L5;
        return;
    L5:
        this.mIsAssisted = true;
        getViewTreeObserver().addOnGlobalLayoutListener(this.mListener);
        this.frameLayoutParams = (FrameLayout.LayoutParams) getLayoutParams();
    }

    public void beforeHide() {
        g0 r0 = this.mCallBacks;
        if (r0 == null) goto L6;
        r0.beforeWindowHide(this);
    L6:
        if (StatusBarManager.INSTANCE.isTranslucent(this) == false) goto L9;
        resetAssist();
        return;
    }

    public void beforeShow() {
        g0 r0 = this.mCallBacks;
        if (r0 == null) goto L5;
        r0.beforeWindowShow(this);
    L5:
        Iterator<a0> r1 = sGlobalMonitors.iterator();
    L7:
        if (r1.hasNext() == false) goto L10;
        r1.next().c(this);
        goto L7
    L10:
        if (StatusBarManager.INSTANCE.isTranslucent(this) == false) goto L14;
        assistWindow(this);
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r3) {
        if (r3 == null) goto L4;
        e0 r0 = this.mPanelLayer;
        if (r0 == null) goto L12;
        if (r0.wc(r3) == false) goto L12;
        com.yy.base.logger.m.l("DefaultWindow", "dispatchKeyEvent:true, by PanelLayer", new Object[0]);
        return true;
    L12:
        return super.dispatchKeyEvent(r3);
    L4:
        return super.dispatchKeyEvent(r3);
    }

    public boolean getCurWindowShow() {
        return this.mCurWindowShow;
    }

    public com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        if (this.mDialogLinkManager != null) goto L6;
        this.mDialogLinkManager = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L6:
        return this.mDialogLinkManager;
    }

    public e0 getPanelLayer() {
        if (this.mPanelLayer != null) goto L6;
        this.mPanelLayer = new e0(getContext());
        getBarLayer().addView(this.mPanelLayer, new ViewGroup.LayoutParams(-1, -1));
    L6:
        return this.mPanelLayer;
    }

    public int getSoftInputMode() {
        if ((getContext() instanceof Activity) == true) goto L5;
        return 32;
    L5:
        return ((Activity) getContext()).getWindow().getAttributes().softInputMode;
    }

    public b getWindowMonitor() {
        return this.mMonitor;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public String getWindowName() {
        return getName();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return "BbsChannelMix".equals(getName());
    }

    public boolean isDetached() {
        return this.mDetached;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return "BbsChannelMix".equals(getName());
    }

    public void onAttach() {
        com.yy.base.logger.m.l("DefaultWindow", getName() + ":onAttach", new Object[0]);
        g0 r0 = this.mCallBacks;
        if (r0 == null) goto L5;
        r0.onWindowAttach(this);
    L5:
        this.mDetached = false;
        storeLastSoftInputMode();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.logger.m.l(getName(), "onAttachedToWindow", new Object[0]);
    }

    public void onDetached() {
        com.yy.base.logger.m.l("DefaultWindow", getName() + ":onDetached", new Object[0]);
        g0 r0 = this.mCallBacks;
        if (r0 == null) goto L5;
        r0.onWindowDetach(this);
    L5:
        resetSoftInputMode();
        this.mDetached = true;
        Iterator<a0> r1 = sGlobalMonitors.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next().b(this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.logger.m.l(getName(), "onDetachedFromWindow", new Object[0]);
    }

    public void onHidden() {
        this.mCurWindowShow = false;
        com.yy.base.logger.m.l("DefaultWindow", getName() + ":onHidden", new Object[0]);
        g0 r0 = this.mCallBacks;
        if (r0 == null) goto L6;
        r0.onWindowHidden(this);
    L6:
        if (StatusBarManager.INSTANCE.isTranslucent(this) == false) goto L9;
        resetAssist();
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        super.onLayout(r9, r10, r11, r12, r13);
        com.yy.base.taskexecutor.u.W(new a(this, r13, r9, r10, r11, r12));
    }

    protected void onMonitorHidden() {
        Iterator<a0> r0 = sGlobalMonitors.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().h(this);
        goto L4
    }

    protected void onMonitorShown() {
        Iterator<a0> r0 = sGlobalMonitors.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().i(this);
        goto L4
    }

    public void onShown() {
        setFocusableInTouchMode(true);     // Catch: Exception -> L5
        requestFocus();     // Catch: Exception -> L5
    L7:
        this.mCurWindowShow = true;
        com.yy.base.logger.m.l("DefaultWindow", "onShown", new Object[0]);
        g0 r2 = this.mCallBacks;
        if (r2 == null) goto L10;
        r2.onWindowShown(this);
    L10:
        com.yy.base.g.v = com.yy.base.g.u;
        com.yy.base.g.u = getName();
        int r3 = this.mCurSoftInputMode;
        if (r3 <= 0) goto L14;
        setSoftInputMode(r3);
    L14:
        if (StatusBarManager.INSTANCE.isTranslucent(this) == false) goto L16;
        assistWindow(this);
    L16:
        com.yy.base.logger.m.l("DefaultWindow", "cwin = " + com.yy.base.g.u + " , lwin = " + com.yy.base.g.v, new Object[0]);
        com.yy.base.imageloader.a.b(this);
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("DefaultWindow", e);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        com.yy.base.logger.m.l(getName(), "onWindowInvisble oldFlag:%d", new Object[]{Integer.valueOf(this.mIsWindowInForeground ? 1 : 0)});
        this.mIsWindowInForeground = false;
        super.onWindowInvisible();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        com.yy.base.logger.m.l(getName(), "onWindowRealVisible oldFlag:%d", new Object[]{Integer.valueOf(this.mIsWindowInForeground ? 1 : 0)});
        this.mIsWindowInForeground = true;
        super.onWindowRealVisible();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    protected void onWindowStateChange(byte r1) {
        super.onWindowStateChange(r1);
        switch(r1) {
            case 0: goto L10;
            case 1: goto L9;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L7;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L17;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L17;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L17;
        };
    L5:
        onDetached();
        return;
    L6:
        onAttach();
        return;
    L7:
        this.mMonitor.b();
        onMonitorHidden();
        onHidden();
        return;
    L8:
        beforeHide();
        return;
    L9:
        this.mMonitor.c();
        onMonitorShown();
        onShown();
        return;
    L10:
        beforeShow();
        return;
    }

    public void possiblyResizeChildOfContent() {
        if (this.frameLayoutParams != null) goto L6;
        return;
    L6:
        if ("RoomCreateWindow".equals(getWindowName()) == false) goto L9;
        return;
    L9:
        if ("ChannelCreateWindow".equals(getWindowName()) == false) goto L12;
        return;
    L12:
        if (resizeKeyboardOut() == true) goto L14;
        return;
    L14:
        int r0 = computeUsableHeight();
        if (r0 == this.usableHeightPrevious) goto L25;
        int r1 = getRootView().getHeight();
        if ((r1 - r0) <= (r1 / 4)) goto L19;
        this.frameLayoutParams.height = r0;
    L23:
        setLayoutParams(this.frameLayoutParams);
        this.usableHeightPrevious = r0;
        return;
    L19:
        int r2 = computeOriginalHeight(r0, r1);
        if (StatusBarManager.INSTANCE.isTranslucent(this) == true) goto L22;
        r2 = r2 - this.statusBarHeight;
    L22:
        this.frameLayoutParams.height = r2;
        goto L23
    }

    public boolean resizeKeyboardOut() {
        return true;
    }

    public void setSoftInputMode(int r2) {
        this.mCurSoftInputMode = r2;
        if (isAnimating() == false) goto L5;
        return;
    L5:
        if (getSoftInputMode() != r2) goto L7;
        return;
    L7:
        if ((getContext() instanceof Activity) == false) goto L12;
        ((Activity) getContext()).getWindow().setSoftInputMode(r2);
        return;
    }
}
