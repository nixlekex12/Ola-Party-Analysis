package com.yy.hiyo.im.session.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.h;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class MutipleAvatarView extends YYRelativeLayout {
    public List<String> a;
    private int b;
    private int c;
    private int d;

    public MutipleAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
    }

    public MutipleAvatarView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
    }

    private CircleImageView S(int r3, int r4, String r5) {
        CircleImageView r0 = new CircleImageView(getContext());
        r0.setLayoutParams(new RelativeLayout.LayoutParams(r3, r4));
        if (this.d != 1) goto L6;
        g.P(r0, this.b);
    L9:
        return r0;
    L6:
        if (p1.E(r5) == true) goto L8;
        r5 = r5 + x1.s(75);
    L8:
        g.R(r0, r5, this.b);
        goto L9
    }

    @InverseBindingAdapter
    public static List<String> T(MutipleAvatarView r0) {
        return r0.a;
    }

    @InverseBindingAdapter
    public static int U(MutipleAvatarView r0) {
        return r0.getLocalResBg();
    }

    @BindingAdapter
    public static void V(MutipleAvatarView r0, h r1) {
        r1.a();
    }

    @BindingAdapter
    public static void W(MutipleAvatarView r0, h r1) {
        r1.a();
    }

    public void X(List<String> r9, int r10, int r11, int r12) {
        this.a = r9;
        this.b = r11;
        this.c = r10;
        this.d = r12;
        removeAllViews();
        int r13 = w0.d(50.0f);
        int r14 = w0.d(50.0f);
        String r0 = "";
        int r1 = 0;
        if (r12 != 0) goto L9;
        if (r.f(this.a) == true) goto L10;
        r0 = this.a.get(0);
    L10:
        addView(S(r13, r14, r0));
        return;
    L9:
        if (r12 == 1) goto L10;
        if (r12 != 2) goto L41;
        int r15 = w0.d(32.0f);
        if (this.a.size() <= 4) goto L16;
        ArrayList r16 = new ArrayList(r.w(r9, 0, 3));
    L18:
        if (r1 >= r16.size()) goto L42;
        CircleImageView r17 = S(r15, r15, (String) r16.get(r1));
        r17.setBorderWidth(w0.d(2.0f));
        r17.setBorderColor(x0.b(R.color.white));
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r15, r15);
        int r4 = 20;
        if (r1 != 0) goto L24;
        r2.addRule(10);
    L22:
        r2.addRule(r4);
    L35:
        addView(r17, r2);
        r1 = r1 + 1;
        goto L18
    L24:
        if (r1 == 1) goto L26;
        if (r1 != 2) goto L33;
        int r5 = r16.size();
        r2.addRule(12);
        if (r5 > 3) goto L22;
        r4 = 14;
    L33:
        r2.addRule(12);
    L34:
        r2.addRule(21);
        goto L35
    L26:
        if (r16.size() <= 2) goto L33;
        r2.addRule(10);
        goto L34
    L42:
        return;
    L16:
        r16 = new ArrayList(this.a);
        goto L18
    }

    public int getBgColor() {
        return this.c;
    }

    public int getLocalResBg() {
        return this.b;
    }

    public int getType() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setBgColor(int r4) {
        if (this.c == r4) goto L6;
        this.c = r4;
        X(this.a, r4, this.b, this.d);
        return;
    }

    public void setLocalResBg(int r4) {
        if (this.b == r4) goto L6;
        this.b = r4;
        X(this.a, this.c, r4, this.d);
        return;
    }

    public void setType(int r4) {
        if (this.d == r4) goto L6;
        this.d = r4;
        X(this.a, this.c, this.b, r4);
        return;
    }

    public void setmAvatars(List<String> r4) {
        this.a = r4;
        X(r4, this.c, this.b, this.d);
    }
}
