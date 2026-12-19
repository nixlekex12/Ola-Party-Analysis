package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.module.streakwin.d;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class StreakWinDialogView extends YYRelativeLayout {
    private TextView a;
    private CircleImageView b;
    private View c;

    public StreakWinDialogView(Context r1, AttributeSet r2) {
        super(r1, r2);
        S();
    }

    public StreakWinDialogView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        S();
    }

    private void S() {
        View.inflate(getContext(), R.layout.game_streakwin_dialog_view, this);
        this.a = (TextView) findViewById(R.id.streak_count);
        this.b = (CircleImageView) findViewById(R.id.share_head_icon);
        this.c = findViewById(R.id.ll_banner);
        setBackgroundResource(R.drawable.streak_win_1_share);
    }

    public void T(UserInfoKS r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.ver <= 0) goto L9;
        g.Q(this.b, r6.avatar + x1.s(75));
        return;
    }

    public void U(StreakWinData r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.getCount();
        this.a.setText(String.valueOf(r4));
        this.c.setBackgroundResource(d.b(r4));
        setBackgroundResource(d.e(r4));
        this.b.setBorderColor(x0.b(d.a(r4)));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
