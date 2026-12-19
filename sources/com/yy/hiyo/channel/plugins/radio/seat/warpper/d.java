package com.yy.hiyo.channel.plugins.radio.seat.warpper;

import android.graphics.Point;
import android.view.View;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class d extends com.yy.hiyo.channel.plugins.radio.seat.warpper.a {
    Map<Long, Point> c;
    a d;
    private View f;

    public interface a {
        int[] a(boolean r1);

        void setOnLayoutChangeListener(View.OnLayoutChangeListener r1);
    }

    public d(a r1, e0 r2, RadioSeatPresenter.e r3, View r4) {
        super(r3, r2);
        this.c = new HashMap();
        this.d = r1;
        this.f = r4;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r6) {
        long r0 = this.b.x().U5(null).baseInfo.ownerUid;
        a r2 = this.d;
        if (r2 == null) goto L10;
        int[] r7 = r2.a(r6);
        if (r7 == null) goto L10;
        if (r7.length != 2) goto L10;
        this.c.clear();
        this.c.put(Long.valueOf(r0), new Point(r7[0], r7[1]));
    L10:
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        super.destroy();
        this.d = null;
        this.f = null;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(18.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(View.OnLayoutChangeListener r2) {
        a r0 = this.d;
        if (r0 == null) goto L6;
        r0.setOnLayoutChangeListener(r2);
        return;
    }
}
