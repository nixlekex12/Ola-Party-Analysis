package com.yy.game.gamemodule.simplegame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.module.common.f;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class SimpleGameWindow extends AbsGameWindow {
    private View n;
    private final com.yy.game.gamemodule.simplegame.a o;
    private View.OnClickListener p;

    class a implements View.OnClickListener {
        final /* synthetic */ SimpleGameWindow a;

        a(SimpleGameWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (SimpleGameWindow.Mc(this.a) == null) goto L6;
            SimpleGameWindow.Mc(this.a).O();
            return;
        }
    }

    public SimpleGameWindow(Context r1, g0 r2, com.yy.game.gamemodule.simplegame.a r3, AbstractWindow.WindowLayerType r4, int r5, com.yy.hiyo.game.framework.container.window.b r6) {
        super(r1, r2, r4, r6);
        this.p = new a(this);
        setWindowType(r5);
        this.o = r3;
    }

    static /* synthetic */ com.yy.game.gamemodule.simplegame.a Mc(SimpleGameWindow r0) {
        return r0.o;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow, com.yy.hiyo.game.framework.core.gameview.b
    public void A0() {
        super.A0();
        View r0 = this.n;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void Jc(RecycleImageView r3) {
        if (r3 == null) goto L9;
        com.yy.game.gamemodule.simplegame.a r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (p1.G(r0.getGameId()) == false) goto L11;
        f.e().g(r3, this.o.getGameId());
        return;
    L11:
        return;
    }

    public void Nc() {
        View r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        this.n.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void wc(RelativeLayout r1) {
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void xc(j r4, com.yy.hiyo.game.service.protocol.c r5) {
        com.yy.game.gamemodule.simplegame.a r0 = this.o;
        if (r0 != null) goto L5;
    L9:
        super.xc(r4, r5);
        return;
    L5:
        if (r0.P() == null) goto L9;
        if (this.o.P() == SimpleGameType.INDIE) goto L9;
        this.n = View.inflate(getContext(), R.layout.simplegame_exit, null);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(w0.d(30.0f), w0.d(30.0f));
        r1.topMargin = w0.d(15.0f);
        r1.leftMargin = w0.d(15.0f);
        getExtLayer().addView(this.n, r1);
        this.n.setOnClickListener(this.p);
        this.n.setVisibility(8);
        goto L9
    }
}
