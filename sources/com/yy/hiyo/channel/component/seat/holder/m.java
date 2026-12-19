package com.yy.hiyo.channel.component.seat.holder;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class m extends YYFrameLayout {
    private com.yy.weight.bubble.g a;
    private View b;
    private SeatMenuPresenter c;

    public m(Context r2) {
        super(r2);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    private void Ac(List<SeatMenu> r3) {
        if (this.a == null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) getParent()).removeView(this);
    L7:
        View r4 = mc(r3);
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(this, (BubbleLinearLayout) r4.findViewById(R.id.seat_bubble));
        this.a = r1;
        r1.setOnDismissListener(new j(this));
        setVisibility(4);
        addView(r4, -2, -2);
        this.a.q(this.b, BubbleStyle.ArrowDirection.Up);     // Catch: Exception -> L10
    L12:
        postDelayed(new k(this), 100);
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.d("SeatMenuContainer", "showMenu error: " + Arrays.toString(e.getStackTrace()), new Object[0]);
        goto L12
    }

    public static /* synthetic */ void gc(m r0, androidx.core.util.d r1) {
        r0.uc(r1);
    }

    public static /* synthetic */ void hc(m r0) {
        r0.wc();
    }

    public static /* synthetic */ void jc(m r0, SeatMenu r1, View r2) {
        r0.qc(r1, r2);
    }

    public static /* synthetic */ void lc(m r0) {
        r0.pc();
    }

    @NotNull
    private View mc(List<SeatMenu> r6) {
        View r0 = View.inflate(getContext(), R.layout.seat_menu_new_channel, null);
        BubbleLinearLayout r1 = (BubbleLinearLayout) r0.findViewById(R.id.seat_bubble);
        r1.setFillColor(Color.parseColor("#e6272735"));
        r1.setCornerRadius(w0.d(10.0f));
        Iterator<SeatMenu> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        final SeatMenu r2 = r7.next();
        SeatMenuItemView r3 = new SeatMenuItemView(getContext());
        r3.setData(r2);
        r3.setOnClickListener(new l(this, r2));
        r1.addView(r3, -1, w0.d(40.0f));
        goto L4
    L6:
        return r0;
    }

    private void pc() {
        com.yy.weight.bubble.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.dismiss();
        this.a = null;
        this.c.lf().p(this.c.mo770getLifeCycleOwner());
        this.c.jf();
        return;
    }

    private /* synthetic */ void qc(SeatMenu r1, View r2) {
        this.c.mf(r1);
    }

    private /* synthetic */ void uc(androidx.core.util.d r3) {
        if (r3 != null) goto L4;
    L6:
        pc();
        return;
    L4:
        if (Boolean.TRUE.equals(r3.a) == false) goto L6;
        Ac((List) r3.b);
    }

    private /* synthetic */ void wc() {
        setVisibility(0);
        invalidate();
    }

    public void destroy() {
        pc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void xc(View r2, SeatMenuPresenter r3) {
        this.b = r2;
        this.c = r3;
        r3.lf().j(r3.mo770getLifeCycleOwner(), new i(this));
    }
}
