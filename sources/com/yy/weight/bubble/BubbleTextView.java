package com.yy.weight.bubble;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes10.dex */
public class BubbleTextView extends YYTextView implements BubbleStyle, a {
    private f a;

    public BubbleTextView(Context r2) {
        super(r2);
        this.a = new f();
        b(r2, null);
    }

    public BubbleTextView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new f();
        b(r2, r3);
    }

    public BubbleTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new f();
        b(r1, r2);
    }

    private void b(Context r2, AttributeSet r3) {
        this.a.x(this, r2, r3);
    }

    public void d() {
        this.a.A();
    }

    public BubbleStyle.ArrowDirection getArrowDirection() {
        return this.a.e();
    }

    public float getArrowHeight() {
        return this.a.f();
    }

    public float getArrowPosDelta() {
        return this.a.g();
    }

    public BubbleStyle.ArrowPosPolicy getArrowPosPolicy() {
        return this.a.h();
    }

    public View getArrowTo() {
        return this.a.i();
    }

    public float getArrowWidth() {
        return this.a.j();
    }

    public int getBorderColor() {
        return this.a.l();
    }

    public float getBorderWidth() {
        return this.a.m();
    }

    public float getCornerBottomLeftRadius() {
        return this.a.n();
    }

    public float getCornerBottomRightRadius() {
        return this.a.o();
    }

    public float getCornerTopLeftRadius() {
        return this.a.p();
    }

    public float getCornerTopRightRadius() {
        return this.a.q();
    }

    public int getFillColor() {
        return this.a.r();
    }

    public float getFillPadding() {
        return this.a.s();
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return this.a.t();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return this.a.u();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return this.a.v();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return this.a.w();
    }

    @Override // com.yy.weight.bubble.a
    public int getSuperPaddingBottom() {
        return super.getPaddingBottom();
    }

    @Override // com.yy.weight.bubble.a
    public int getSuperPaddingLeft() {
        return super.getPaddingLeft();
    }

    @Override // com.yy.weight.bubble.a
    public int getSuperPaddingRight() {
        return super.getPaddingRight();
    }

    @Override // com.yy.weight.bubble.a
    public int getSuperPaddingTop() {
        return super.getPaddingTop();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.a.K(r4 - r2, r5 - r3, true);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowDirection(BubbleStyle.ArrowDirection r2) {
        this.a.setArrowDirection(r2);
    }

    public void setArrowHeight(float r2) {
        this.a.B(r2);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowPosDelta(float r2) {
        this.a.setArrowPosDelta(r2);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowPosPolicy(BubbleStyle.ArrowPosPolicy r2) {
        this.a.setArrowPosPolicy(r2);
    }

    public void setArrowTo(int r2) {
        this.a.C(r2);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowTo(View r2) {
        this.a.setArrowTo(r2);
    }

    public void setArrowWidth(float r2) {
        this.a.E(r2);
    }

    public void setBorderColor(int r2) {
        this.a.F(r2);
    }

    public void setBorderWidth(float r2) {
        this.a.G(r2);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setCornerRadius(float r2) {
        this.a.setCornerRadius(r2);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setFillColor(int r2) {
        this.a.setFillColor(r2);
    }

    public void setFillPadding(float r2) {
        this.a.I(r2);
    }

    public void setInterceptDrawable(boolean r2) {
        this.a.J(r2);
    }

    @Override // android.widget.TextView, android.view.View, com.yy.weight.bubble.BubbleStyle
    public void setPadding(int r2, int r3, int r4, int r5) {
        f r0 = this.a;
        if (r0 != null) goto L6;
        x6(r2, r3, r4, r5);
        return;
    L6:
        r0.setPadding(r2, r3, r4, r5);
    }

    @Override // com.yy.weight.bubble.a
    public void x6(int r1, int r2, int r3, int r4) {
        super.setPadding(r1, r2, r3, r4);
    }
}
