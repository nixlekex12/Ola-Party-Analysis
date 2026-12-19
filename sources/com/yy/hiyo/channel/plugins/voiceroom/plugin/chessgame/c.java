package com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame;

import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;

/* JADX INFO: loaded from: classes7.dex */
public class c extends h<SeatItem> {
    private static final int N = 0;
    private static final int O = 0;
    private static final int P = 0;
    private static final int Q = 0;
    private int M;

    static {
        N = w0.d(120.0f);
        O = w0.d(130.0f);
        P = w0.d(70.0f);
        Q = w0.d(78.0f);
    }

    public c(View r1, int r2, com.yy.hiyo.channel.cbase.context.c r3) {
        super(r1, r3);
        this.M = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected int J(SeatItem r3) {
        if (r3 == null) goto L19;
        int r1 = r3.index;
        if (1 == r1) goto L6;
        boolean r4 = r3.mCalculatorData.k();
        if (r1 >= 5) goto L13;
        if (r4 == false) goto L17;
        return Q;
    L17:
        return P;
    L13:
        return w0.d(85.0f);
    L6:
        if (r3.mCalculatorData.k() == false) goto L9;
        return O;
    L9:
        return N;
    L19:
        return P;
    }

    public void z0(int r5, int r6) {
        this.l.getWaveView().setInitialRadius(r5 / 2);
        HeadFrameImageView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setFrameWidthAndHeight(r5);
        ((ViewGroup.MarginLayoutParams) this.g.getLayoutParams()).topMargin = r6;
    L5:
        YYTextView r7 = this.f;
        if (r7 == null) goto L9;
        r7.getLayoutParams().width = w0.d(12.0f);
        this.f.getLayoutParams().height = w0.d(12.0f);
        this.f.setTextSize(2, 10.0f);
    L9:
        if (this.M == 0) goto L13;
        StrokeTextView r8 = this.d;
        if (r8 == null) goto L19;
        r8.setTextSize(2, 10.0f);
        this.d.setMaxWidth((r5 * 9) / 10);
    L19:
        com.yy.hiyo.channel.cbase.tools.c r9 = this.r;
        if (r9 == null) goto L23;
        r9.C0();
        return;
    L23:
        return;
    L13:
        int r10 = w0.d(12.0f);
        RecycleImageView r11 = this.c;
        if (r11 == null) goto L16;
        ViewGroup.MarginLayoutParams r12 = (ViewGroup.MarginLayoutParams) r11.getLayoutParams();
        r12.rightMargin = r10;
        r12.bottomMargin = r10;
    L16:
        RecycleImageView r13 = this.i;
        if (r13 == null) goto L19;
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r13.getLayoutParams();
        r14.rightMargin = r10;
        r14.bottomMargin = r10;
        goto L19
    }
}
