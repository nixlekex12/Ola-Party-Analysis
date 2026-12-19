package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.ui.widget.l;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.modecenter.model.a;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.widget.GameTagView;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g<T extends com.yy.game.gamemodule.teamgame.modecenter.model.a> extends b<T> {
    private static final com.yy.hiyo.dyres.inner.d f = null;
    private GameTagView c;
    private SVGAImageView d;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (g.v(this.a) == null) goto L6;
            g.v(this.a).A();
            return;
        }
    }

    static {
        f = com.yy.game.a.Q;
    }

    protected g(View r2) {
        super(r2);
        this.c = (GameTagView) r2.findViewById(R.id.mode_tag);
        this.d = (SVGAImageView) r2.findViewById(R.id.svga_guide);
    }

    static /* synthetic */ SVGAImageView v(g r0) {
        return r0.d;
    }

    protected void w(boolean r4) {
        SVGAImageView r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 == false) goto L7;
        r0.setVisibility(0);
        DyResLoader.a.k(this.d, com.yy.game.a.M, new a(this));
        return;
    L7:
        r0.setVisibility(8);
    }

    protected void x(int r6, String r7) {
        GameTagView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setSize(-2, -2);
        this.c.setBackgroundResource(R.drawable.game_tag_top_right_big);
        this.c.setTextSize(13.0f);
        this.c.setPadding(w0.d(7.0f), w0.d(2.0f), w0.d(4.0f), w0.d(5.0f));
        if (r6 != 0) goto L9;
        this.c.setVisibility(8);
        return;
    L9:
        if (r6 != 3) goto L12;
        this.c.setVisibility(0);
        this.c.setText(R.string.home_game_new_tag);
        this.c.setContentBgColor(x0.b(R.color.mode_tag_new));
        new l(this.itemView, R.id.game_new_tag_anim_stub, f).e(true);
        return;
    L12:
        if (r6 != 2) goto L14;
        this.c.setVisibility(0);
        this.c.setContentBgColor(x0.b(R.color.mode_tag_fix));
        this.c.setText(R.string.btn_full);
        return;
    L14:
        if (r6 != 1) goto L16;
        this.c.setVisibility(0);
        this.c.setText(R.string.home_game_fix_tag);
        this.c.setContentBgColor(x0.b(R.color.mode_tag_fix));
        return;
    L16:
        this.c.setVisibility(0);
        this.c.setText(null);
        this.c.setSize(w0.d(37.0f), w0.d(21.0f));
        this.c.setBgUrl(r7);
        this.c.setPadding(0, 0, 0, 0);
    }
}
