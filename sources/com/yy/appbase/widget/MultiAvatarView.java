package com.yy.appbase.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MultiAvatarView extends YYRelativeLayout {
    private static int[] g;
    private int a;
    private int b;
    private int c;
    private List<CircleImageView> d;
    private List<String> f;

    static {
        g = new int[]{R.id.multi_avatar_1, R.id.multi_avatar_2, R.id.multi_avatar_3, R.id.multi_avatar_4, R.id.multi_avatar_5};
    }

    public MultiAvatarView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MultiAvatarView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        TypedArray r4 = r1.obtainStyledAttributes(r2, new int[]{R.attr.avatarBorderWidth, R.attr.avatarSize, R.attr.avatarSpace});
        this.a = r4.getDimensionPixelSize(1, w0.d(50.0f));
        this.b = r4.getDimensionPixelSize(2, -w0.d(10.0f));
        this.c = r4.getDimensionPixelSize(0, w0.d(3.0f));
        r4.recycle();
        initView();
    }

    private void S() {
        int r0 = 0;
    L4:
        if (r0 >= 4) goto L10;
        View r1 = (CircleImageView) this.d.get(r0);
        r1.setId(g[r0]);
        int r3 = this.a;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r3, r3);
        if (r0 != 0) goto L8;
        r2.addRule(9);
        r2.addRule(20);
    L9:
        addView(r1, r2);
        r0 = r0 + 1;
        goto L4
    L8:
        int r4 = g[r0 - 1];
        r2.addRule(1, r4);
        int r5 = this.b;
        r2.leftMargin = r5;
        r2.addRule(17, r4);
        r2.setMarginStart(r5);
        goto L9
    }

    private List<CircleImageView> T() {
        ArrayList r0 = new ArrayList(5);
        int r1 = 0;
    L4:
        if (r1 >= 4) goto L6;
        CircleImageView r2 = new CircleImageView(getContext());
        r2.setBorderColor(-1);
        r2.setBorderWidth(this.c);
        r2.setVisibility(8);
        r0.add(r2);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private void initView() {
        this.d = T();
        S();
    }

    private void setUrlsNew(List<String> r6) {
        this.f = r6;
        if (r.f(this.d) == false) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r1 >= 4) goto L13;
        CircleImageView r2 = this.d.get(r1);
        if (r1 > (r6.size() - 1)) goto L11;
        String r3 = r6.get(r1) + x1.s(75);
        r2.setVisibility(0);
        g.S(r2, r3, 0, com.yy.appbase.ui.utils.b.a(0));
    L12:
        r1 = r1 + 1;
        goto L7
    L11:
        r2.setVisibility(8);
        goto L12
    L13:
        int r7 = r6.size();
        if (r7 == 0) goto L17;
        r0 = (this.a * r7) + (this.b * (r7 - 1));
    L17:
        ViewGroup.LayoutParams r8 = getLayoutParams();
        if (r8 == null) goto L24;
        r8.width = r0;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setAvatarBorderSize(int r1) {
        this.c = r1;
        invalidate();
    }

    public void setAvatarSize(int r1) {
        this.a = r1;
        invalidate();
    }

    public void setAvatarSpace(int r1) {
        this.b = r1;
        invalidate();
    }

    public void setUrls(List<String> r1) {
        setUrlsNew(r1);
    }
}
