package com.yy.hiyo.channel.component.seat.holder;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public class SeatMenuItemView extends YYFrameLayout {
    private YYTextView a;
    private SeatMenu b;

    public SeatMenuItemView(Context r1) {
        super(r1);
        gc(null);
    }

    public SeatMenuItemView(Context r1, AttributeSet r2) {
        super(r1, r2);
        gc(r2);
    }

    public SeatMenuItemView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        gc(r2);
    }

    public void gc(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.seat_menu_item_channel, this);
        this.a = (YYTextView) findViewById(R.id.menu);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setData(SeatMenu r3) {
        this.b = r3;
        this.a.setText(r3.b);
        com.yy.weight.e.a(this.a, r3.c, 0, 0, 0);
    }
}
