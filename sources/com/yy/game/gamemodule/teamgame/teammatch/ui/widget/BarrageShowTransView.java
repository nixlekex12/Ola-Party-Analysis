package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.widget.barrage.BarrageShowView;
import com.yy.appbase.widget.barrage.b;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class BarrageShowTransView extends BarrageShowView {
    private int n;

    public BarrageShowTransView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public BarrageShowTransView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.appbase.widget.barrage.BarrageShowView
    protected void Ac() {
        this.f = w0.d(10.0f);
        this.g = w0.d(35.0f);
    }

    @Override // com.yy.appbase.widget.barrage.BarrageShowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.widget.barrage.BarrageShowView
    protected void lc(b r3, com.yy.appbase.widget.barrage.a r4) {
        if (TextUtils.isEmpty(r4.e()) == true) goto L5;
        g.Q(r3.b, r4.e() + x1.s(75));
    L5:
        r3.c.setText(r4.g());
    }

    @Override // com.yy.appbase.widget.barrage.BarrageShowView
    protected b pc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.game_message_barrage_item, null);
        TextView r1 = (TextView) r0.findViewById(R.id.message);
        CircleImageView r2 = (CircleImageView) r0.findViewById(R.id.avatar);
        b r3 = new b();
        r3.a = r0;
        r3.b = r2;
        r3.c = r1;
        return r3;
    }

    @Override // com.yy.appbase.widget.barrage.BarrageShowView
    protected BarrageShowView.c uc() {
        int r0 = 0;
        BarrageShowView.c r1 = wc(0);
        if ((System.currentTimeMillis() - r1.a) <= 3000) goto L6;
    L4:
        this.n = r0;
        return wc(this.n);
    L6:
        if (this.n != 0) goto L4;
        r0 = 1;
        goto L4
    }
}
