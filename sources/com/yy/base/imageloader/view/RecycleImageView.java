package com.yy.base.imageloader.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.g;
import com.yy.base.imageloader.b;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.d1;
import com.yy.base.utils.r1;

/* JADX INFO: loaded from: classes5.dex */
public class RecycleImageView extends YYImageView {
    private static boolean k;
    private static a l;
    private String d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    public interface a {
        boolean a(RecycleImageView r1);
    }

    static {
    }

    public RecycleImageView(Context r1) {
        super(r1);
        this.d = "";
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = true;
    }

    public RecycleImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.d = "";
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = true;
    }

    public RecycleImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = "";
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = true;
    }

    private boolean i() {
        if (isInEditMode() == false) goto L6;
        return false;
    L6:
        if (g.f == true) goto L8;
        return false;
    L8:
        if (d1.l("image_auto_recycle", 0) != 2) goto L12;
        return true;
    L12:
        return false;
    }

    public static void m(boolean r0, a r1) {
        k = r0;
        l = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    public String getFrom() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public boolean h() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r3) {
        super.invalidateDrawable(r3);     // Catch: Exception -> L4
    L8:
        b.c(this, r3);
        return;
    L4:
        e = move-exception;
        if (g.f == false) goto L8;
        r1.c(e);
        goto L8
    }

    public void j(boolean r1) {
        this.j = r1;
        if (r1 == false) goto L5;
        return;
    L5:
        if (this.i == true) goto L7;
        return;
    L7:
        if (this.a == true) goto L9;
        return;
    L9:
        if (i() == true) goto L15;
        com.yy.base.imageloader.g.j0(this);
        return;
    }

    protected boolean k() {
        if (d1.q() == true) goto L5;
    L7:
        return false;
    L5:
        if (d1.l("imageshaderopt", 1) != 1) goto L7;
        return true;
    }

    public boolean l(boolean r1) {
        this.h = r1;
        return r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i == true) goto L9;
        if (k == false) goto L9;
        if (l == null) goto L9;
        return;
    L9:
        if (i() == false) goto L11;
        return;
    L11:
        if (isInEditMode() == true) goto L16;
        com.yy.base.imageloader.g.j0(this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (this.f == false) goto L5;
        com.yy.base.imageloader.g.l0(this);
    L5:
        super.onDetachedFromWindow();
        this.i = true;
        this.j = false;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r4) {
        if (isInEditMode() == false) goto L6;
        super.onDraw(r4);
        return;
    L6:
        boolean r0 = g.f;
        if (r0 == false) goto L25;
        if (r0 == false) goto L20;
        boolean r1 = d1.g("pageautoswitch", false);
        boolean r2 = d1.g("pageautovoiceswitch", false);
        if (r1 == true) goto L23;
        if (r2 == false) goto L20;
    L23:
        super.onDraw(r4);     // Catch: Throwable -> L18
    L21:
        b.e(this, getImageDrawableInner());
        return;
    L18:
        th = th;
    L11:
        m.e(this, th);
    L20:
        super.onDraw(r4);
        goto L21
    L25:
        super.onDraw(r4);     // Catch: Exception -> L10
    L10:
        th = e;
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        if (this.i == true) goto L5;
        return;
    L5:
        this.i = false;
        if (this.g == true) goto L8;
        return;
    L8:
        if (k == false) goto L16;
        a r0 = l;
        if (r0 != null) goto L12;
        return;
    L12:
        if (r0.a(this) == false) goto L18;
        com.yy.base.imageloader.g.l0(this);
        b.f(this, getDrawable());
        return;
    L18:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        if (this.i == false) goto L5;
        return;
    L5:
        this.i = true;
        if (this.a == true) goto L8;
        return;
    L8:
        if (this.j == false) goto L10;
    L12:
        boolean r0 = g.a;
    L13:
        b.f(this, getDrawable());
        return;
    L10:
        if (i() == true) goto L12;
        com.yy.base.imageloader.g.j0(this);
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean recycleRes() {
        if (this.i == false) goto L6;
        return false;
    L6:
        if (this.g == true) goto L8;
        return false;
    L8:
        return com.yy.base.imageloader.g.l0(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.view.View
    public void setBackgroundDrawable(Drawable r1) {
        super.setBackgroundDrawable(r1);
    }

    public void setCanRecycleWhenWindowInvisible(boolean r1) {
        this.g = r1;
    }

    public void setFrom(String r1) {
        this.d = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        super.setImageDrawable(r2);
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.b0(this, r2);
    }

    public void setRecycleWhenDetach(boolean r1) {
        this.f = r1;
    }
}
