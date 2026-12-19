package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class EmptyView extends View implements com.bytedance.sdk.component.utils.dyT.pvs {
    private View Jd;
    private final Runnable Ju;
    private final Handler Mxy;
    private List<View> NB;
    private final AtomicBoolean Wyp;
    private boolean icD;
    private boolean kj;
    private boolean pvs;
    private ViewTreeObserver.OnGlobalLayoutListener qh;

    @Nullable
    private List<View> sUS;
    private int so;
    private pvs vG;
    private boolean yiw;

    public interface pvs {
        void icD();

        void pvs();

        void pvs(View r1);

        void pvs(boolean r1);
    }

    public EmptyView(Context r2, View r3) {
        super(mnm.pvs());
        this.Mxy = new com.bytedance.sdk.component.utils.dyT(Ju.icD().getLooper(), this);
        this.Wyp = new AtomicBoolean(true);
        this.kj = false;
        this.Ju = new AnonymousClass3(this);
        this.Jd = r3;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.qh = new AnonymousClass1(this);
    }

    static /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener Jd(EmptyView r0) {
        return r0.qh;
    }

    private void Jd() {
        if (this.icD == true) goto L5;
        return;
    L5:
        if (this.pvs == true) goto L10;
        this.pvs = true;
        this.Mxy.sendEmptyMessage(1);
        return;
    }

    static /* synthetic */ pvs NB(EmptyView r0) {
        return r0.vG;
    }

    private void NB() {
        if (this.pvs == true) goto L5;
        return;
    L5:
        this.Mxy.removeCallbacksAndMessages(null);
        this.pvs = false;
    }

    private void icD() {
        if (this.Wyp.getAndSet(false) == false) goto L8;
        pvs r0 = this.vG;
        if (r0 == null) goto L9;
        r0.pvs();
        return;
    L9:
        return;
    }

    static /* synthetic */ void icD(EmptyView r0) {
        r0.NB();
    }

    static /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener pvs(EmptyView r0, ViewTreeObserver.OnGlobalLayoutListener r1) {
        r0.qh = r1;
        return r1;
    }

    private void pvs(final boolean r4) {
        final ViewTreeObserver r0 = getViewTreeObserver();
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass2(this, r0, r4));
    }

    static /* synthetic */ boolean pvs(EmptyView r0) {
        return r0.kj;
    }

    static /* synthetic */ View sUS(EmptyView r0) {
        return r0.Jd;
    }

    private boolean sUS() {
        View r0 = this.Jd;
        if ((r0 instanceof NativeExpressView) == true) goto L5;
        return true;
    L5:
        return ((NativeExpressView) r0).bNS();
    }

    private void vG() {
        if (this.Wyp.getAndSet(true) == true) goto L8;
        pvs r0 = this.vG;
        if (r0 == null) goto L9;
        r0.icD();
        return;
    L9:
        return;
    }

    static /* synthetic */ void vG(EmptyView r0) {
        r0.Jd();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.yiw = false;
        icD();
        if (this.qh == null) goto L6;
        getViewTreeObserver().addOnGlobalLayoutListener(this.qh);
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NB();
        this.yiw = true;
        vG();
        pvs(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        icD();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        vG();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs() {
        pvs(this.NB, null);
        pvs(this.sUS, null);
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r4) {
        if (r4.what == 1) goto L5;
        return;
    L5:
        if (this.pvs == true) goto L7;
        return;
    L7:
        if (sUS() == true) goto L9;
    L12:
        this.Mxy.sendEmptyMessageDelayed(1, 1000);
        return;
    L9:
        if (Gp.pvs(this.Jd, 20, this.so) == false) goto L12;
        NB();
        this.kj = true;
        Ju.vG().post(this.Ju);
        pvs(true);
    }

    public void pvs(List<View> r2, com.bytedance.sdk.openadsdk.core.icD.vG r3) {
        if (com.bytedance.sdk.component.utils.qh.icD(r2) == false) goto L10;
        Iterator<View> r4 = r2.iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        View r0 = r4.next();
        if (r0 == null) goto L6;
        r0.setOnClickListener(r3);
        r0.setOnTouchListener(r3);
        goto L6
    L16:
        return;
    }

    public void setAdType(int r1) {
        this.so = r1;
    }

    public void setCallback(pvs r1) {
        this.vG = r1;
    }

    public void setNeedCheckingShow(boolean r2) {
        this.icD = r2;
        if (r2 == false) goto L5;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        if (this.pvs == true) goto L14;
        Jd();
        return;
    L14:
        return;
    L5:
        if (this.pvs == false) goto L8;
        NB();
    }

    public void setRefClickViews(List<View> r1) {
        this.NB = r1;
    }

    public void setRefCreativeViews(@Nullable List<View> r1) {
        this.sUS = r1;
    }
}
