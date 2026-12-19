package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class TopProxyLayout extends View implements pvs<TopProxyLayout> {
    private pvs<TopProxyLayout> pvs;

    public TopProxyLayout(Context r2) {
        this(r2, null);
    }

    public TopProxyLayout(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TopProxyLayout(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void pvs(View r3, ViewGroup r4) {
        int r0 = r4.indexOfChild(this);
        r4.removeViewInLayout(this);
        ViewGroup.LayoutParams r1 = getLayoutParams();
        if (r1 == null) goto L5;
        r4.addView(r3, r0, r1);
    L6:
        if (r3 == null) goto L9;
        r3.setId(kj.pQ);
        return;
    L9:
        return;
    L5:
        r4.addView(r3, r0);
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void Jd() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.Jd();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void NB() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.NB();
        return;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas r1) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public View getCloseButton() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getCloseButton();
    }

    public View getITopLayout() {
        Object r0 = this.pvs;
        if ((r0 instanceof View) == true) goto L7;
        return null;
    L7:
        return (View) r0;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void icD() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        setMeasuredDimension(0, 0);
    }

    public TopProxyLayout pvs(@NonNull cR r3) {
        if (this.pvs == null) goto L5;
        return this;
    L5:
        TopLayoutDislike2 r4 = new TopLayoutDislike2(getContext()).pvs(r3);
        this.pvs = r4;
        ViewParent r0 = getParent();
        if (r0 != null) goto L8;
    L10:
        return this;
    L8:
        if ((r0 instanceof ViewGroup) == false) goto L10;
        pvs(r4, (ViewGroup) r0);
        goto L10
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void pvs() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void pvs(CharSequence r2, CharSequence r3) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void sUS() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setListener(icD r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setListener(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowDislike(boolean r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setShowDislike(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowSkip(boolean r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setShowSkip(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowSound(boolean r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setShowSound(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSkipEnable(boolean r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setSkipEnable(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSkipText(CharSequence r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setSkipText(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSoundMute(boolean r2) {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setSoundMute(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void vG() {
        pvs<TopProxyLayout> r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.vG();
        return;
    }
}
