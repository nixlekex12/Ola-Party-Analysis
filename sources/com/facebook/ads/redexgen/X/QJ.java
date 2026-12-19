package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class QJ extends RelativeLayout {
    public static String[] A03;
    public C7R A00;
    public WeakReference<QI> A01;
    public final R9 A02;

    static {
        A03 = new String[]{"Z7YDROQZDOzGgLZ6JRzm0VB6SZj4zDor", "PEDxZ1hmcJv2HtokqPZuboN03zqPqfuu", "ZN3aiXgGzfL", "UoQOzdqMFdmvRVk6jZTbQbhJ01APWmUd", "BWydKlRDXGFiivyHlYlBLR13h8bygoZy", "calSGpe10AH6YV6oPZJsWkhcYoOFDSm8", "CqyCvSup05V", "6oqVw1T1HmkJfSZKyFG8rr7XXeYSScI0"};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QJ(C3780Yn r4, R9 r5) {
        super(r4);
        this.A02 = r5;
        AbstractC3447Lo.A0J((View) r5);
        addView(r5.getView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void A00(QQ r3) {
        addView(r3, new RelativeLayout.LayoutParams(-1, -1));
        this.A00 = (C7R) r3;
    }

    public final void A01(QQ r2) {
        AbstractC3447Lo.A0J(r2);
        this.A00 = null;
    }

    public final boolean A02() {
        return this.A02.A8c();
    }

    public int getCurrentPosition() {
        return this.A02.getCurrentPosition();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        ((View) this.A02).layout(0, 0, getWidth(), getHeight());
        C7R r2 = this.A00;
        if (r2 == null) goto L6;
        r2.layout(0, 0, getWidth(), getHeight());
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r12, int r13) {
        boolean r10 = false;
        int heightSpecSize = this.A02.getVideoWidth();
        int heightSpecMode = this.A02.getVideoHeight();
        int height = getDefaultSize(heightSpecSize, r12);
        int widthSpecMode = getDefaultSize(heightSpecMode, r13);
        if (heightSpecSize <= 0) goto L13;
        if (heightSpecMode <= 0) goto L13;
        r10 = true;
        int widthSpecSize = View.MeasureSpec.getMode(r12);
        String[] r2 = A03;
        String r1 = r2[5];
        String r3 = r2[4];
        int mVideoWidth = r1.charAt(24);
        if (mVideoWidth == r3.charAt(24)) goto L55;
        A03[1] = "CDDJeYuNvDEJubiWpvjZnzRFdpaPIWUA";
        int width = View.MeasureSpec.getSize(r12);
        int mVideoHeight = View.MeasureSpec.getMode(r13);
        int mVideoWidth2 = View.MeasureSpec.getSize(r13);
        if (widthSpecSize != 1073741824) goto L33;
        if (mVideoHeight != 1073741824) goto L33;
        height = width;
        widthSpecMode = mVideoWidth2;
        int mVideoWidth3 = heightSpecSize * widthSpecMode;
        if (mVideoWidth3 >= (height * heightSpecMode)) goto L25;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
        goto L13
    L25:
        int r6 = heightSpecSize * widthSpecMode;
        int width2 = height * heightSpecMode;
        int mVideoWidth4 = A03[3].charAt(9);
        if (mVideoWidth4 == 104) goto L30;
        A03[3] = "fC7LLJ1Dm89Wzyv9Y7CU7RKyEHK0kUw2";
        if (r6 <= width2) goto L13;
    L29:
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        goto L13
    L30:
        if (r6 <= width2) goto L13;
    L33:
        if (widthSpecSize != 1073741824) goto L38;
        height = width;
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        if (mVideoHeight != Integer.MIN_VALUE) goto L13;
        if (widthSpecMode <= mVideoWidth2) goto L13;
        widthSpecMode = mVideoWidth2;
        goto L13
    L38:
        if (mVideoHeight != 1073741824) goto L47;
        widthSpecMode = mVideoWidth2;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
        String[] r4 = A03;
        String r5 = r4[7];
        String r7 = r4[0];
        int mVideoWidth5 = r5.charAt(1);
        if (mVideoWidth5 == r7.charAt(1)) goto L45;
        String[] r8 = A03;
        r8[7] = "6OY3VkVRTo9gTvB5T4EFQBtDC7FaIDf0";
        r8[0] = "lXHmnICBdoyL7DjWTMRRGmshSxtLnfI6";
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
    L43:
        if (height <= width) goto L13;
        height = width;
        goto L13
    L45:
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
    L47:
        height = heightSpecSize;
        widthSpecMode = heightSpecMode;
        if (mVideoHeight != Integer.MIN_VALUE) goto L51;
        if (widthSpecMode <= mVideoWidth2) goto L51;
        widthSpecMode = mVideoWidth2;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
    L51:
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
        if (height <= width) goto L13;
        height = width;
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        goto L13
    L55:
        throw new RuntimeException();
    L13:
        setMeasuredDimension(height, widthSpecMode);
        int mVideoWidth6 = A03[3].charAt(9);
        if (mVideoWidth6 == 104) goto L23;
        A03[1] = "jUvlMuc6V7f2FSIr4bukaecFyxTPY1HC";
        if (r10 == false) goto L56;
    L17:
        WeakReference<QI> r0 = this.A01;
        if (r0 != null) goto L20;
        return;
    L20:
        if (r0.get() == null) goto L58;
        this.A01.get().ADZ();
        return;
    L58:
        return;
    L56:
        return;
    L23:
        if (r10 == true) goto L17;
    }

    public void setViewImplInflationListener(QI r2) {
        this.A01 = new WeakReference(r2);
    }
}
