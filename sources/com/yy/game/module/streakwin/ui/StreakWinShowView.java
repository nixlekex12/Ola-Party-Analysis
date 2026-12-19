package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.module.streakwin.d;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import ikxd.gameresult.PKWinStreakPush;

/* JADX INFO: loaded from: classes5.dex */
public class StreakWinShowView extends YYLinearLayout {
    private boolean a;
    TextView b;
    CircleImageView c;
    RecycleImageView d;
    TextView f;
    View g;

    public StreakWinShowView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    public StreakWinShowView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initView();
    }

    private void initView() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        setOrientation(1);
        View.inflate(getContext(), R.layout.game_streakwin_show_layout, this);
        this.f = (TextView) findViewById(R.id.level);
        this.c = (CircleImageView) findViewById(R.id.share_head_icon);
        this.b = (TextView) findViewById(R.id.streak_count);
        this.d = (RecycleImageView) findViewById(R.id.ll_cup_bg);
        this.g = findViewById(R.id.ll_banner);
        Typeface r0 = FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi);
        this.f.setTypeface(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r(int r4) {
        this.f.setText(d.d(r4));
        DyResLoader.a.f(this.d, com.yy.game.a.P);
        this.g.setBackgroundResource(R.drawable.bg_newuser_win_3_banner);
        this.b.setText(StreakWinShareView.getSpanString(x0.k(R.string.title_won_3_crowns), r4, true));
        this.c.setVisibility(4);
    }

    public void updateUIMyselfInfo(UserInfoKS r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        g.Q(this.c, r3.avatar + x1.s(75));
    }

    public void updateUIWinStreak(PKWinStreakPush r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r6 = (int) (r5.win_streak_count.longValue() + 1);
        this.b.setText(StreakWinShareView.getSpanString(r6 + " " + x0.k(R.string.winning_streak), r6, false));
        this.f.setText(d.d(r6));
        DyResLoader.a.f(this.d, d.c(r6));
        this.g.setBackgroundResource(d.b(r6));
        this.c.setVisibility(0);
        this.c.setBorderColor(x0.b(d.a(r6)));
    }
}
