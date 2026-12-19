package com.yy.game.gamemodule.teamgame.teammatch.ui.popview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.game.wight.a implements com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a.b {
    private RecyclerView g;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a h;
    private b i;

    class a implements Animation.AnimationListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r1) {
            c.g(this.a);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    public interface b {
        void a(GameModeInfo r1);
    }

    public c(Context r1) {
        super(r1);
    }

    static /* synthetic */ void g(c r0) {
        super.d();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a.b
    public void a(GameModeInfo r2) {
        b r0 = this.i;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        d();
    }

    @Override // com.yy.game.wight.a
    protected View c(FrameLayout r6) {
        View r0 = LayoutInflater.from(r6.getContext()).inflate(R.layout.view_mode_change_list, r6, false);
        RecyclerView r1 = (RecyclerView) r0.findViewById(R.id.list_mode);
        this.g = r1;
        r1.setLayoutManager(new GridLayoutManager(r6.getContext(), 2));
        com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a r2 = new com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a();
        this.h = r2;
        r2.u(this);
        this.g.setAdapter(this.h);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        r3.gravity = 80;
        r6.addView(r0, r3);
        return r0;
    }

    @Override // com.yy.game.wight.a
    public void d() {
        if (this.c == null) goto L6;
        TranslateAnimation r0 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 1, 1.0f);
        r0.setDuration(200);
        r0.setAnimationListener(new a(this));
        this.c.startAnimation(r0);
        return;
    }

    @Override // com.yy.game.wight.a
    public void f(AbstractWindow r10) {
        super.f(r10);
        if (this.c == null) goto L6;
        TranslateAnimation r11 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 1.0f, 1, 0.0f);
        r11.setDuration(250);
        r11.setInterpolator(new DecelerateInterpolator());
        this.c.startAnimation(r11);
        return;
    }

    public void h(List<GameModeInfo> r2, int r3) {
        com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.t(r3);
        this.h.setData(r2);
    }

    public void i(b r1) {
        this.i = r1;
    }
}
