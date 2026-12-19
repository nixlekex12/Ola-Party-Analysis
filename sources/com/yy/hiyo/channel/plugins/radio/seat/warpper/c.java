package com.yy.hiyo.channel.plugins.radio.seat.warpper;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.CollectionUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioSeatView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class c extends com.yy.hiyo.channel.plugins.radio.seat.warpper.a {
    private RadioSeatView c;
    private RadioSeatPresenter.f d;
    private a f;
    private boolean g;

    public interface a {
        @Nullable
        List<com.yy.hiyo.channel.plugins.radio.audioeffect.a> a();
    }

    public c(RadioSeatPresenter.f r1, e0 r2, RadioSeatPresenter.e r3, a r4, boolean r5) {
        super(r3, r2);
        this.f = r4;
        this.d = r1;
        this.g = r5;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r6) {
        HashMap r0 = new HashMap();
        int[] r1 = new int[2];
        RadioSeatView r2 = this.c;
        if (r2 == null) goto L5;
        com.yy.weight.f.a.a(r2.getLogoView(), r6, r1);
    L5:
        r0.put(Long.valueOf(c()), new Point(r1[0], r1[1]));
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void Q4(int r1) {
        RadioSeatView r2 = this.c;
        if (r2 == null) goto L6;
        r2.G0();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, SeatItem r2) {
        super.W7(r1, r2);
        if (r1 != 0) goto L8;
        RadioSeatView r3 = this.c;
        if (r3 == null) goto L9;
        r3.I0(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    @NotNull
    public List<com.yy.hiyo.channel.plugins.radio.audioeffect.a> a() {
        a r0 = this.f;
        if (r0 == null) goto L9;
        if (r0.a() == null) goto L9;
        return this.f.a();
    L9:
        return super.a();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void a1(int r1) {
        RadioSeatView r2 = this.c;
        if (r2 == null) goto L6;
        r2.H0();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void createView(Context r4, ViewGroup r5) {
        RadioSeatView r0 = this.c;
        if (r0 != null) goto L6;
        this.c = new RadioSeatView(r4, this, this.d, this.b);
    L9:
        r5.addView(this.c);
        return;
    L6:
        if (r0.getParent() == null) goto L8;
        ((ViewGroup) this.c.getParent()).removeView(this.c);
    L8:
        this.c.setVisibility(0);
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        super.destroy();
        if (this.g == false) goto L7;
        RadioSeatView r0 = this.c;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        this.c = null;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a
    protected void j(UserInfoKS r5) {
        super.j(r5);
        RadioSeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.B0(r5.avatar, r5.uid, r5.sex);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a
    protected void k(String r2) {
        super.k(r2);
        RadioSeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAvatarFrame(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r3) {
        super.la(r3);
        if (this.c != null) goto L5;
        return;
    L5:
        if (CollectionUtils.isEmpty(r3) == true) goto L7;
        this.c.I0(r3.get(0));
        return;
    L7:
        this.c.I0(null);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        if (r1 == 0) goto L4;
        return null;
    L4:
        return this.c;
    }
}
