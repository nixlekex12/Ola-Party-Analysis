package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class a extends ImageView {
    private Animation.AnimationListener a;
    int b;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    private class C0090a extends OvalShape {
        private RadialGradient a;
        private Paint b;
        final /* synthetic */ a c;

        C0090a(a r2, int r3) {
            this.c = r2;
            this.b = new Paint();
            r2.b = r3;
            b((int) rect().width());
        }

        private void b(int r9) {
            float r2 = r9 / 2;
            RadialGradient r7 = new RadialGradient(r2, r2, this.c.b, new int[]{1023410176, 0}, null, Shader.TileMode.CLAMP);
            this.a = r7;
            this.b.setShader(r7);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas r5, Paint r6) {
            int r0 = this.c.getWidth() / 2;
            float r2 = r0;
            float r1 = this.c.getHeight() / 2;
            r5.drawCircle(r2, r1, r2, this.b);
            r5.drawCircle(r2, r1, r0 - this.c.b, r6);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float r1, float r2) {
            super.onResize(r1, r2);
            b((int) r1);
        }
    }

    a(Context r6, int r7) {
        super(r6);
        float r8 = getContext().getResources().getDisplayMetrics().density;
        int r0 = (int) (1.75f * r8);
        int r1 = (int) (0.0f * r8);
        this.b = (int) (3.5f * r8);
        if (a() == false) goto L5;
        ShapeDrawable r2 = new ShapeDrawable(new OvalShape());
        ViewCompat.G0(this, r8 * 4.0f);
    L6:
        r2.getPaint().setColor(r7);
        ViewCompat.C0(this, r2);
        return;
    L5:
        ShapeDrawable r3 = new ShapeDrawable(new C0090a(this, this.b));
        setLayerType(1, r3.getPaint());
        r3.getPaint().setShadowLayer(this.b, r1, r0, 503316480);
        int r9 = this.b;
        setPadding(r9, r9, r9, r9);
        r2 = r3;
        goto L6
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener r1) {
        this.a = r1;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAnimationEnd(getAnimation());
        return;
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAnimationStart(getAnimation());
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        if (a() == true) goto L6;
        setMeasuredDimension(getMeasuredWidth() + (this.b * 2), getMeasuredHeight() + (this.b * 2));
        return;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        if ((getBackground() instanceof ShapeDrawable) == false) goto L6;
        ((ShapeDrawable) getBackground()).getPaint().setColor(r2);
        return;
    }
}
