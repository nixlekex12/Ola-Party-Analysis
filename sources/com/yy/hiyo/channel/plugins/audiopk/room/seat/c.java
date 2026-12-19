package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import com.yy.hiyo.channel.component.seat.bean.SeatItem;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.appbase.callback.g {
    final /* synthetic */ AudioPkSeatItemView a;

    c(AudioPkSeatItemView r1) {
        this.a = r1;
    }

    @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
    public void d() {
        SeatItem r1 = null;
        boolean r2 = true;
        if (AudioPkSeatItemView.W3(this.a, null, 1, null) == true) goto L7;
        AudioPkSeatItemView r0 = this.a;
        r2 = false;
    L5:
        r0.c4(r2, r1);
        return;
    L7:
        if (AudioPkSeatItemView.z3(this.a) == true) goto L10;
        r0 = this.a;
        r1 = AudioPkSeatItemView.y3(r0);
        goto L5
    }

    @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
    public void onFinished() {
    }
}
