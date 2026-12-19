package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cRf {

    public interface icD {
        void icD();

        void pvs();

        void pvs(View r1, boolean r2);

        void pvs(boolean r1);
    }

    class pvs implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewGroup icD;
        View pvs;

        pvs(ViewGroup r1) {
            this.icD = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            icD r1 = (icD) this.icD.getTag(520093765);     // Catch: Exception -> L17
            if (this.pvs == null) goto L15;
            Rect r2 = new Rect();     // Catch: Exception -> L17
            this.pvs.getGlobalVisibleRect(r2);     // Catch: Exception -> L17
            Rect r3 = new Rect();     // Catch: Exception -> L17
            this.icD.getGlobalVisibleRect(r3);     // Catch: Exception -> L17
            if (r2.contains(r3) == false) goto L11;
            if (r1 == null) goto L9;
            r1.pvs(this.icD, false);     // Catch: Exception -> L17
        L9:
            this.icD.setTag(520093763, Boolean.FALSE);     // Catch: Exception -> L17
            return;
        L11:
            if (r1 == null) goto L13;
            r1.pvs(this.icD, true);     // Catch: Exception -> L17
        L13:
            this.icD.setTag(520093763, Boolean.TRUE);     // Catch: Exception -> L17
            return;
        L15:
            ViewGroup r4 = this.icD;     // Catch: Exception -> L17
            cRf.pvs(r4, r1, (Integer) r4.getTag(520093766));     // Catch: Exception -> L17
            return;
        L17:
            e = move-exception;
            ApmHelper.reportCustomError("onGlobalLayout exception " + this.icD.getTag(520093765), "ViewUtils", e);
        }
    }

    private static void icD(View r0, icD r1, Integer r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 != null) goto L7;
        r2 = 0;
    L7:
        if (pvs(r0, r2.intValue()) == false) goto L10;
        r1.pvs(r0, true);
        return;
    }

    static /* synthetic */ void pvs(View r0, icD r1, Integer r2) {
        icD(r0, r1, r2);
    }

    public static void pvs(final ViewGroup r3, boolean r4, int r5, icD r6, List<ViewGroup> r7) {
        r3.setTag(520093765, r6);
        r3.setTag(520093766, Integer.valueOf(r5));
        if (r3.getTag(520093764) != Boolean.TRUE) goto L5;
        return;
    L5:
        final pvs r8 = new pvs(r3);
        if (r7 != null) goto L8;
    L13:
        r3.getViewTreeObserver().addOnGlobalLayoutListener(r8);
        if (r4 == false) goto L16;
        ViewTreeObserver.OnScrollChangedListener r9 = new AnonymousClass2(r3);
        r3.getViewTreeObserver().addOnScrollChangedListener(r9);
    L16:
        ViewTreeObserver.OnWindowFocusChangeListener r10 = new AnonymousClass3(r3);
        r3.getViewTreeObserver().addOnWindowFocusChangeListener(r10);
        r3.addOnAttachStateChangeListener(new AnonymousClass4(r3));
        r3.setTag(520093764, Boolean.TRUE);
        return;
    L8:
        if (r7.size() <= 0) goto L13;
        int r0 = 0;
    L11:
        if (r0 >= r7.size()) goto L13;
        r7.get(r0).setOnHierarchyChangeListener(new AnonymousClass1(r8));
        r0 = r0 + 1;
        goto L11
    }

    private static boolean pvs(View r1, int r2) {
        return com.bytedance.sdk.openadsdk.core.Gp.pvs(r1, 20, r2);
    }
}
