package com.yy.game.module.gameroom.expressionbar;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.game.module.gameroom.expressionbar.a {
    private List<RecycleImageView> c;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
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

    public c(e r2) {
        super(r2);
        this.c = new ArrayList(4);
    }

    @Override // com.yy.game.module.gameroom.expressionbar.a
    @NotNull
    public View a(Context r9) {
        if (this.a != null) goto L12;
        YYLinearLayout r0 = new YYLinearLayout(r9);
        this.a = r0;
        r0.setOrientation(1);
        this.a.setGravity(16);
        int r2 = 0;
    L5:
        List<Integer> r3 = com.yy.appbase.util.f.a;
        if (r2 >= r3.size()) goto L12;
        RecycleImageView r4 = new RecycleImageView(r9);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(x0.d(R.dimen.game_express_size), x0.d(R.dimen.game_express_size));
        r5.setMargins(0, 0, 0, x0.d(R.dimen.game_express_margin));
        if (r3.indexOf(Integer.valueOf(r2)) != (r3.size() - 1)) goto L10;
        r5.setMargins(0, 0, 0, 0);
    L10:
        r4.setLayoutParams(r5);
        r4.setStateListAnimator(x0.j(R.animator.emojiselector));
        EmojiBean r6 = EmojiBean.newBuilder().i(r2).h();
        r4.setTag(r6);
        m.l("HorExpressionBar", r6.getId() + ", " + r2, new Object[0]);
        r4.setOnClickListener(new a(this));
        this.c.add(r4);
        g.P(r4, r3.get(r2).intValue());
        this.a.addView(r4);
        r2 = r2 + 1;
    L12:
        return this.a;
    }
}
