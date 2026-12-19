package com.yy.game.module.gameroom.expressionbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class f extends com.yy.game.module.gameroom.expressionbar.a {
    private LinearLayout c;

    class a implements View.OnClickListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            e r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.A3((EmojiBean) r2.getTag());
            return;
        }
    }

    public f(e r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.expressionbar.a
    @SuppressLint({"LoopUsage"})
    @NotNull
    public View a(Context r8) {
        if (this.c != null) goto L21;
        YYLinearLayout r0 = new YYLinearLayout(r8);
        this.c = r0;
        r0.setOrientation(0);
        this.c.setGravity(17);
        int r1 = 0;
    L5:
        List<Integer> r2 = com.yy.appbase.util.f.a;
        if (r1 >= r2.size()) goto L21;
        RecycleImageView r3 = new RecycleImageView(r8);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(x0.d(R.dimen.game_express_size), x0.d(R.dimen.game_express_size));
        if (e0.i() == false) goto L10;
        r4.setMargins(x0.d(R.dimen.game_express_margin), 0, 0, 0);
    L12:
        if (r2.indexOf(r2.get(r1)) != (r2.size() - 1)) goto L14;
        r4.setMargins(0, 0, 0, 0);
    L14:
        r3.setLayoutParams(r4);
        EmojiBean r5 = EmojiBean.newBuilder().i(r1).h();
        r3.setTag(r5);
        m.l("VerExpressionBar", r5.getId() + ", " + r1, new Object[0]);
        r3.setStateListAnimator(x0.j(R.animator.emojiselector));     // Catch: Resources.NotFoundException -> L17
    L19:
        r3.setOnClickListener(new a(this));
        g.P(r3, com.yy.appbase.util.f.a.get(r1).intValue());
        this.c.addView(r3);
        r1 = r1 + 1;
    L17:
        e = move-exception;
        m.e("VerExpressionBar", e);
        goto L19
    L10:
        r4.setMargins(0, 0, x0.d(R.dimen.game_express_margin), 0);
    L21:
        return this.c;
    }
}
