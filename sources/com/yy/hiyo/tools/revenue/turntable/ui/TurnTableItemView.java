package com.yy.hiyo.tools.revenue.turntable.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class TurnTableItemView extends YYRelativeLayout {
    private RecycleImageView a;
    private RecycleImageView b;
    private RecycleImageView c;

    public TurnTableItemView(Context r1, AttributeSet r2) {
        super(r1, r2);
        S(r1);
    }

    private void S(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.view_turntable_gift_channel, this);
        this.a = (RecycleImageView) findViewById(R.id.iv_turntable_gift_count);
        this.b = (RecycleImageView) findViewById(R.id.rv_turntable_gift);
        this.c = (RecycleImageView) findViewById(R.id.rv_turntable_x);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setCount(int r3) {
        this.a.setVisibility(0);
        this.c.setVisibility(0);
        if (r3 != 1) goto L7;
        RecycleImageView r4 = this.a;
        int r0 = R.drawable.turntable_one;
    L5:
        g.P(r4, r0);
        return;
    L7:
        if (r3 != 2) goto L10;
        r4 = this.a;
        r0 = R.drawable.turntable_two;
        goto L5
    L10:
        if (r3 != 3) goto L13;
        r4 = this.a;
        r0 = R.drawable.turntable_three;
        goto L5
    L13:
        if (r3 != 4) goto L16;
        r4 = this.a;
        r0 = R.drawable.turntable_four;
        goto L5
    L16:
        if (r3 != 5) goto L19;
        r4 = this.a;
        r0 = R.drawable.turntable_five;
        goto L5
    L19:
        if (r3 != 6) goto L22;
        r4 = this.a;
        r0 = R.drawable.turntable_six;
        goto L5
    L22:
        if (r3 != 7) goto L25;
        r4 = this.a;
        r0 = R.drawable.turntable_seven;
        goto L5
    L25:
        if (r3 != 8) goto L28;
        r4 = this.a;
        r0 = R.drawable.turntable_eight;
        goto L5
    L28:
        if (r3 != 9) goto L31;
        r4 = this.a;
        r0 = R.drawable.turntable_night;
        goto L5
    L31:
        if (r3 != 10) goto L33;
        r4 = this.a;
        r0 = R.drawable.turntable_ten;
        goto L5
    L33:
        if (r3 != 0) goto L37;
        this.c.setVisibility(8);
        this.a.setVisibility(8);
        return;
    }

    public void setGift(String r3) {
        g.R(this.b, r3, R.drawable.turntable_default);
    }
}
