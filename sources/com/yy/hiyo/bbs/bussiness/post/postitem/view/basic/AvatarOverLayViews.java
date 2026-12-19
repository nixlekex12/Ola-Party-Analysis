package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AvatarOverLayViews extends YYRelativeLayout {
    private static final float f = 0.0f;
    private static final float g = 0.0f;
    private static final int h = 0;
    private float a;
    private float b;
    private float c;
    private int d;

    static {
        f = w0.d(20.0f);
        g = w0.d(1.0f);
        h = x0.b(R.color.color_ffffffff);
    }

    public AvatarOverLayViews(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AvatarOverLayViews(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = 0.2f;
        this.b = f;
        this.c = g;
        this.d = h;
        T(r1, r2);
    }

    private CircleImageView S(String r3) {
        CircleImageView r0 = new CircleImageView(getContext());
        r0.setBorderWidth((int) this.c);
        r0.setBorderColor(this.d);
        if (p1.E(r3) == true) goto L5;
        r3 = r3 + x1.s(75);
    L5:
        com.yy.base.imageloader.g.Q(r0, r3);
        return r0;
    }

    private void T(Context r2, AttributeSet r3) {
        if (r3 == null) goto L5;
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.avatarSize, R.attr.borderColor, R.attr.borderWidth, R.attr.offsetPercent});
        this.b = r4.getDimension(0, f);
        this.a = r4.getFloat(3, 0.2f);
        this.c = r4.getDimension(2, g);
        this.d = r4.getColor(1, h);
        r4.recycle();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setAvatarUrls(List<String> r9) {
        removeAllViews();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.isEmpty() == true) goto L23;
        int r0 = (int) this.b;
        int r1 = 0;
    L9:
        if (r1 >= r9.size()) goto L24;
        if (r9.size() <= r1) goto L13;
        String r2 = r9.get(r1);
    L14:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r0, r0);
        CircleImageView r4 = S(r2);
        if (com.yy.base.utils.e0.f() == false) goto L17;
        r3.leftMargin = (int) (r1 * (r0 * (1.0f - this.a)));
        int r5 = 20;
    L18:
        r3.addRule(r5);
        addView(r4, r3);
        r1 = r1 + 1;
        goto L9
    L17:
        r3.rightMargin = (int) (r1 * (r0 * (1.0f - this.a)));
        r5 = 21;
        goto L18
    L13:
        r2 = "";
        goto L14
    L24:
        return;
    }
}
