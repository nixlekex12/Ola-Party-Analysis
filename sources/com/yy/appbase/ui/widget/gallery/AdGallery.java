package com.yy.appbase.ui.widget.gallery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Gallery;
import com.huawei.hms.android.HwBuildEx;
import com.yy.base.logger.m;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class AdGallery extends Gallery implements View.OnTouchListener {
    private int a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean f;
    private boolean g;
    private final BroadcastReceiver h;
    private final Handler i;

    class a extends BroadcastReceiver {
        final /* synthetic */ AdGallery a;

        a(AdGallery r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            String r4 = r3.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(r4) == false) goto L6;
            AdGallery.a(this.a, false);
            AdGallery.b(this.a);
            return;
        L6:
            if ("android.intent.action.USER_PRESENT".equals(r4) == false) goto L10;
            AdGallery.a(this.a, true);
            AdGallery.c(this.a, false);
            return;
        }
    }

    private static class b extends Handler {
        WeakReference<AdGallery> a;

        b(AdGallery r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            AdGallery r0 = this.a.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r5.what == 1) goto L8;
            return;
        L8:
            if (AdGallery.d(r0) == true) goto L10;
            return;
        L10:
            if (r0.getSelectedItemPosition() < (r0.getCount() - 1)) goto L12;
            r0.setSelection(0, true);
            int r6 = 21;
        L13:
            r0.onKeyDown(r6, null);
            sendMessageDelayed(obtainMessage(1), AdGallery.e(r0));
            return;
        L12:
            r0.onScroll(null, null, 1.0f, 0.0f);
            r6 = 22;
            goto L13
        }
    }

    public AdGallery(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.g = true;
        this.h = new a(this);
        this.i = new b(this);
        f();
    }

    public AdGallery(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.g = true;
        this.h = new a(this);
        this.i = new b(this);
        f();
    }

    static /* synthetic */ boolean a(AdGallery r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void b(AdGallery r0) {
        r0.j();
    }

    static /* synthetic */ void c(AdGallery r0, boolean r1) {
        r0.k(r1);
    }

    static /* synthetic */ boolean d(AdGallery r0) {
        return r0.c;
    }

    static /* synthetic */ int e(AdGallery r0) {
        return r0.a;
    }

    private boolean g(MotionEvent r2, MotionEvent r3) {
        if (r3.getX() <= (r2.getX() + 50.0f)) goto L5;
        return true;
    L5:
        return false;
    }

    private void j() {
        k(true);
    }

    private void k(boolean r5) {
        if (this.f == true) goto L5;
    L9:
        boolean r0 = false;
    L11:
        if (r0 == this.c) goto L16;
        if (r0 == false) goto L14;
        setSelection(getSelectedItemPosition(), r5);
        this.i.sendMessageDelayed(this.i.obtainMessage(1), this.a);
    L15:
        this.c = r0;
        goto L16
    L14:
        this.i.removeMessages(1);
    L16:
        m.o();
        return;
    L5:
        if (this.d == false) goto L9;
        if (this.g == false) goto L9;
        r0 = true;
        goto L11
    }

    public void f() {
        setOnTouchListener(this);
        setSoundEffectsEnabled(false);
        setFocusableInTouchMode(true);
    }

    public void h() {
        this.d = true;
        j();
    }

    public void i() {
        this.d = false;
        j();
    }

    @Override // android.widget.Gallery, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.SCREEN_OFF");
        r0.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.h, r0, null, this.i);
        if (this.b == false) goto L6;
        h();
        return;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
        getContext().unregisterReceiver(this.h);
        j();
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent r1, MotionEvent r2, float r3, float r4) {
        if (g(r1, r2) == false) goto L5;
        int r5 = 21;
    L6:
        onKeyDown(r5, null);
        return true;
    L5:
        r5 = 22;
        goto L6
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent r1, MotionEvent r2, float r3, float r4) {
        return super.onScroll(r1, r2, r3, r4);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r2, MotionEvent r3) {
        if (1 != r3.getAction()) goto L5;
    L8:
        h();
        return false;
    L5:
        if (3 == r3.getAction()) goto L8;
        i();
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        if (r2 != 0) goto L5;
        boolean r3 = true;
    L6:
        this.f = r3;
        k(false);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public void setAutoStart(boolean r1) {
        this.b = r1;
    }

    public void setFlipInterval(int r1) {
        this.a = r1;
    }
}
