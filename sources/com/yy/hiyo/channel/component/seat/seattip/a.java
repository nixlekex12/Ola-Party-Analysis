package com.yy.hiyo.channel.component.seat.seattip;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements e {

    @NonNull
    private SeatTipsPresenter a;

    public a(@NonNull SeatTipsPresenter r1) {
        this.a = r1;
    }

    @NonNull
    public SeatTipsPresenter b() {
        return this.a;
    }

    public boolean c(int r2, String r3) {
        return this.a.pf(r2, r3);
    }

    public boolean d(long r2, String r4) {
        return this.a.rf(r2, r4);
    }
}
