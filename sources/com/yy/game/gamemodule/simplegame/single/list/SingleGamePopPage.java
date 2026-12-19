package com.yy.game.gamemodule.simplegame.single.list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGamePopPage extends YYConstraintLayout implements View.OnClickListener {
    private YYImageView d;
    private YYTextView f;
    private com.yy.game.gamemodule.simplegame.single.list.callback.c g;

    public SingleGamePopPage(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGamePopPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.single_game_pop_page_close) goto L8;
        com.yy.game.gamemodule.simplegame.single.list.callback.c r4 = this.g;
        if (r4 == null) goto L13;
        r4.a();
        return;
    L13:
        return;
    L8:
        if (r3 != R.id.single_game_pop_page_create_shortcut) goto L15;
        com.yy.game.gamemodule.simplegame.single.list.callback.c r5 = this.g;
        if (r5 == null) goto L16;
        r5.b();
        return;
    L16:
        return;
    }

    public void r3(Context r3) {
        View.inflate(r3, R.layout.layout_single_game_pop_page, this);
        setLayoutParams(new ConstraintLayout.LayoutParams(w0.d(276.0f), w0.d(306.0f)));
        setBackground(x0.e(R.drawable.shape_single_game_pop_page_bg));
        YYImageView r4 = (YYImageView) findViewById(R.id.single_game_pop_page_close);
        this.d = r4;
        r4.setOnClickListener(this);
        YYTextView r5 = (YYTextView) findViewById(R.id.single_game_pop_page_create_shortcut);
        this.f = r5;
        r5.setOnClickListener(this);
    }

    public void setUICallback(com.yy.game.gamemodule.simplegame.single.list.callback.c r1) {
        this.g = r1;
    }
}
