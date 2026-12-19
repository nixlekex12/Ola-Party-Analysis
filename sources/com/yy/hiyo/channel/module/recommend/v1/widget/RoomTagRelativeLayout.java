package com.yy.hiyo.channel.module.recommend.v1.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes7.dex */
public class RoomTagRelativeLayout extends YYRelativeLayout {
    private Paint a;
    private Path b;
    private int c;
    private int d;
    private int f;

    public RoomTagRelativeLayout(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RoomTagRelativeLayout(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        T(r1, r2);
    }

    private Bitmap S(GradientDrawable r5, int r6) {
        r5.setColor(r6);
        if (r5.getOpacity() == (-1)) goto L5;
        Bitmap.Config r7 = Bitmap.Config.ARGB_8888;
    L6:
        Bitmap r8 = b.a(this.d, this.f, r7);
        Canvas r0 = new Canvas(r8);
        r5.setBounds(0, 0, this.d, this.f);
        r5.draw(r0);
        return r8;
    L5:
        r7 = Bitmap.Config.RGB_565;
        goto L6
    }

    private void T(Context r2, AttributeSet r3) {
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.srb_backgroundColor, R.attr.srb_ratio});
        this.c = r4.getColor(0, -1);
        r4.recycle();
        this.a = new Paint(1);
        this.b = new Path();
        this.a.setColor(this.c);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r7) {
        r7.drawBitmap(S((GradientDrawable) getResources().getDrawable(R.drawable.shape_room_card_list_item), this.c), new Rect(0, 0, this.d, this.f), new Rect(0, 0, this.d, this.f), this.a);
        r7.drawPath(this.b, this.a);
        super.dispatchDraw(r7);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.d = r1;
        this.f = r2;
    }

    public void setmBackgroundColor(int r1) {
        this.c = r1;
    }
}
