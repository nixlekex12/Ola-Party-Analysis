package com.android.volley.toolbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.android.volley.VolleyError;

/* JADX INFO: loaded from: classes.dex */
public class NetworkImageView extends ImageView {
    private String a;
    private int b;

    @Nullable
    private Drawable c;

    @Nullable
    private Bitmap d;
    private int f;

    @Nullable
    private Drawable g;

    @Nullable
    private Bitmap h;

    class a implements com.android.volley.i.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ NetworkImageView b;

        a(NetworkImageView r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.android.volley.i.a
        public void onErrorResponse(VolleyError r2) {
            if (NetworkImageView.a(this.b) == 0) goto L6;
            NetworkImageView r3 = this.b;
            r3.setImageResource(NetworkImageView.a(r3));
            return;
        L6:
            if (NetworkImageView.b(this.b) == null) goto L9;
            NetworkImageView r4 = this.b;
            r4.setImageDrawable(NetworkImageView.b(r4));
            return;
        L9:
            if (NetworkImageView.c(this.b) == null) goto L14;
            NetworkImageView r5 = this.b;
            r5.setImageBitmap(NetworkImageView.c(r5));
            return;
        }
    }

    public NetworkImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NetworkImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ int a(NetworkImageView r0) {
        return r0.f;
    }

    static /* synthetic */ Drawable b(NetworkImageView r0) {
        return r0.g;
    }

    static /* synthetic */ Bitmap c(NetworkImageView r0) {
        return r0.h;
    }

    private void e() {
        int r0 = this.b;
        if (r0 == 0) goto L5;
        setImageResource(r0);
        return;
    L5:
        Drawable r1 = this.c;
        if (r1 == null) goto L8;
        setImageDrawable(r1);
        return;
    L8:
        Bitmap r2 = this.d;
        if (r2 != null) goto L12;
        r2 = null;
    L12:
        setImageBitmap(r2);
    }

    void d(boolean r8) {
        int r0 = getWidth();
        int r1 = getHeight();
        getScaleType();
        boolean r3 = true;
        if (getLayoutParams() != null) goto L5;
        boolean r2 = false;
    L12:
        boolean r5 = false;
    L13:
        if (r2 == false) goto L16;
        if (r5 == false) goto L16;
    L17:
        if (r0 != 0) goto L22;
        if (r1 != 0) goto L22;
        if (r3 == true) goto L22;
        return;
    L22:
        if (TextUtils.isEmpty(this.a) == false) goto L25;
        e();
        return;
    L25:
        new a(this, r8);
        throw null;
    L16:
        r3 = false;
        goto L17
    L5:
        if (getLayoutParams().width != (-2)) goto L7;
        r2 = true;
    L9:
        if (getLayoutParams().height != (-2)) goto L12;
        r5 = true;
        goto L13
    L7:
        r2 = false;
        goto L9
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        d(true);
    }

    public void setDefaultImageBitmap(Bitmap r2) {
        this.b = 0;
        this.c = null;
        this.d = r2;
    }

    public void setDefaultImageDrawable(@Nullable Drawable r2) {
        this.b = 0;
        this.d = null;
        this.c = r2;
    }

    public void setDefaultImageResId(int r2) {
        this.d = null;
        this.c = null;
        this.b = r2;
    }

    public void setErrorImageBitmap(Bitmap r2) {
        this.f = 0;
        this.g = null;
        this.h = r2;
    }

    public void setErrorImageDrawable(@Nullable Drawable r2) {
        this.f = 0;
        this.h = null;
        this.g = r2;
    }

    public void setErrorImageResId(int r2) {
        this.h = null;
        this.g = null;
        this.f = r2;
    }
}
