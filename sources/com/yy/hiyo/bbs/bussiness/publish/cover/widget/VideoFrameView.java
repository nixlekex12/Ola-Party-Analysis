package com.yy.hiyo.bbs.bussiness.publish.cover.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VideoFrameView extends LinearLayout {
    private List<String> a;
    private float b;

    public VideoFrameView(Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.a = new ArrayList();
        this.b = 1.5f;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.frame_hw_ratio});
        this.b = r7.getFloat(0, 1.5f);
        r7.recycle();
        setOrientation(0);
    }

    private void a() {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L9;
        String r1 = this.a.get(r0);
        if (TextUtils.isEmpty(r1) == true) goto L8;
        c(r1, (RecycleImageView) getChildAt(r0));
    L8:
        r0 = r0 + 1;
        goto L4
    }

    private void b() {
        int r0 = getMeasuredHeight();
        if (r0 != 0) goto L5;
        r0 = getResources().getDimensionPixelOffset(R.dimen.bbs_snapshot_video_cover_size);
    L5:
        int r1 = getChildCount();
    L7:
        if (r1 >= this.a.size()) goto L9;
        DynamicHeightImageView r2 = new DynamicHeightImageView(getContext());
        r2.setHeightRatio(this.b);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(r0, r0);
        r3.gravity = 16;
        addView(r2, r3);
        r1 = r1 + 1;
        goto L7
    L9:
        int r4 = getChildCount();
    L11:
        if (r4 <= this.a.size()) goto L13;
        removeViewAt(r4 - 1);
        r4 = r4 - 1;
        goto L11
    }

    public static void c(String r0, RecycleImageView r1) {
        g.s0(r1, r0).E(true).F(true).m();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
    }

    public void setFrameFiles(List<String> r2) {
        if (this.a.equals(r2) == false) goto L5;
        return;
    L5:
        this.a.clear();
        this.a.addAll(r2);
        b();
        a();
    }
}
