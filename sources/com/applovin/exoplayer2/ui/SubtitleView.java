package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.applovin.impl.go;
import com.applovin.impl.kh;
import com.applovin.impl.mh;
import com.applovin.impl.nh;
import com.applovin.impl.od;
import com.applovin.impl.p6;
import com.applovin.impl.qd;
import com.applovin.impl.qo;
import com.applovin.impl.t00;
import com.applovin.impl.u00;
import com.applovin.impl.uo;
import com.applovin.impl.v2;
import com.applovin.impl.we;
import com.applovin.impl.yp;
import com.applovin.impl.yq;
import com.applovin.impl.z4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements nh.e {
    private List a;
    private v2 b;
    private int c;
    private float d;
    private float f;
    private boolean g;
    private boolean h;
    private int i;
    private a j;
    private View k;

    interface a {
        void a(List r1, v2 r2, float r3, int r4, float r5);
    }

    public SubtitleView(Context r2) {
        this(r2, null);
    }

    public SubtitleView(Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.a = Collections.emptyList();
        this.b = v2.g;
        this.c = 0;
        this.d = 0.0533f;
        this.f = 0.08f;
        this.g = true;
        this.h = true;
        com.applovin.exoplayer2.ui.a r0 = new com.applovin.exoplayer2.ui.a(r2);
        this.j = r0;
        this.k = r0;
        addView(r0);
        this.i = 1;
    }

    private z4 a(z4 r2) {
        z4.b r3 = r2.a();
        if (this.g == true) goto L6;
        h.a(r3);
    L9:
        return r3.a();
    L6:
        if (this.h == true) goto L9;
        h.b(r3);
        goto L9
    }

    private void a(int r1, float r2) {
        this.c = r1;
        this.d = r2;
        e();
    }

    private void e() {
        this.j.a(getCuesWithStylingPreferencesApplied(), this.b, this.d, this.c, this.f);
    }

    private List<z4> getCuesWithStylingPreferencesApplied() {
        if (this.g == true) goto L5;
    L8:
        ArrayList r0 = new ArrayList(this.a.size());
        int r1 = 0;
    L10:
        if (r1 >= this.a.size()) goto L12;
        r0.add(a((z4) this.a.get(r1)));
        r1 = r1 + 1;
        goto L10
    L12:
        return r0;
    L5:
        if (this.h == false) goto L8;
        return this.a;
    }

    private float getUserCaptionFontScale() {
        if (yp.a >= 19) goto L5;
        return 1.0f;
    L5:
        if (isInEditMode() == true) goto L16;
        CaptioningManager r0 = (CaptioningManager) getContext().getSystemService("captioning");
        if (r0 != null) goto L10;
        return 1.0f;
    L10:
        if (r0.isEnabled() == true) goto L12;
        return 1.0f;
    L12:
        return r0.getFontScale();
    L16:
        return 1.0f;
    }

    private v2 getUserCaptionStyle() {
        if (yp.a < 19) goto L15;
        if (isInEditMode() == true) goto L15;
        CaptioningManager r0 = (CaptioningManager) getContext().getSystemService("captioning");
        if (r0 == null) goto L13;
        if (r0.isEnabled() == false) goto L13;
        return v2.a(r0.getUserStyle());
    L13:
        return v2.g;
    L15:
        return v2.g;
    }

    private <T extends View & a> void setView(T r3) {
        removeView(this.k);
        View r0 = this.k;
        if ((r0 instanceof j) == false) goto L5;
        ((j) r0).a();
    L5:
        this.k = r3;
        this.j = r3;
        addView(r3);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a() {
        u00.a(this);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(float r1) {
        u00.b(this, r1);
    }

    public void a(float r1, boolean r2) {
        a(r2 ? 1 : 0, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(int r1) {
        u00.c(this, r1);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(int r1, int r2) {
        u00.d(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(go r1, int r2) {
        u00.e(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(kh r1) {
        u00.f(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(mh r1) {
        u00.g(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(nh.b r1) {
        u00.h(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(nh.f r1, nh.f r2, int r3) {
        u00.i(this, r1, r2, r3);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(nh r1, nh.d r2) {
        u00.j(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(od r1, int r2) {
        u00.k(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(p6 r1) {
        u00.l(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(qd r1) {
        u00.m(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(qo r1, uo r2) {
        u00.n(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(we r1) {
        u00.o(this, r1);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(yq r1) {
        u00.p(this, r1);
    }

    @Override // com.applovin.impl.nh.e
    public void a(List r1) {
        setCues(r1);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(boolean r1) {
        u00.r(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(boolean r1, int r2) {
        u00.s(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void b() {
        t00.l(this);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void b(int r1) {
        u00.t(this, r1);
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void b(int r1, boolean r2) {
        u00.u(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void b(kh r1) {
        u00.v(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void b(boolean r1) {
        u00.w(this, r1);
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void b(boolean r1, int r2) {
        t00.o(this, r1, r2);
    }

    public void c() {
        setStyle(getUserCaptionStyle());
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void c(int r1) {
        u00.x(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void c(boolean r1) {
        u00.y(this, r1);
    }

    public void d() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void d(boolean r1) {
        u00.z(this, r1);
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void e(int r1) {
        t00.s(this, r1);
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void e(boolean r1) {
        t00.t(this, r1);
    }

    public void setApplyEmbeddedFontSizes(boolean r1) {
        this.h = r1;
        e();
    }

    public void setApplyEmbeddedStyles(boolean r1) {
        this.g = r1;
        e();
    }

    public void setBottomPaddingFraction(float r1) {
        this.f = r1;
        e();
    }

    public void setCues(@Nullable List<z4> r1) {
        if (r1 != null) goto L5;
        r1 = Collections.emptyList();
    L5:
        this.a = r1;
        e();
    }

    public void setFractionalTextSize(float r2) {
        a(r2, false);
    }

    public void setStyle(v2 r1) {
        this.b = r1;
        e();
    }

    public void setViewType(int r3) {
        if (this.i != r3) goto L6;
        return;
    L6:
        if (r3 != 1) goto L8;
        KeyEvent.Callback r0 = new com.applovin.exoplayer2.ui.a(getContext());
    L13:
        setView(r0);
        this.i = r3;
        return;
    L8:
        if (r3 != 2) goto L11;
        r0 = new j(getContext());
        goto L13
    L11:
        throw new IllegalArgumentException();
    }
}
