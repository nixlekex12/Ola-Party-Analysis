package com.yy.game.gamemodule.teamgame.teammatch.ui.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.widget.IMatchSuccessView;
import com.yy.hiyo.game.base.widget.MatchSuccessAvatarView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MatchSuccessView extends YYRelativeLayout implements IMatchSuccessView {
    private TextView a;
    private MatchSuccessAvatarView b;
    private TextView c;
    private int d;

    public MatchSuccessView(Context r4, AttributeSet r5) {
        super(r4, r5);
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.title_avatar_space});
        this.d = r6.getDimensionPixelSize(0, w0.d(30.0f));
        r6.recycle();
        S();
    }

    private void S() {
        View.inflate(getContext(), R.layout.layout_match_success_view, this);
        TextView r0 = (TextView) findViewById(R.id.tv_title);
        this.a = r0;
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        MatchSuccessAvatarView r1 = (MatchSuccessAvatarView) findViewById(R.id.view_avatars);
        this.b = r1;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        r2.topMargin = this.d;
        this.c = (TextView) findViewById(R.id.tv_desc);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.game.base.widget.IMatchSuccessView
    public void setData(List<UserInfoKS> r5) {
        if (r.f(r5) == false) goto L5;
        return;
    L5:
        this.b.setData(r5);
        this.c.setText(x0.l(R.string.short_tips_matched_other_users, new Object[]{Integer.valueOf(r5.size())}));
    }

    @Override // com.yy.hiyo.game.base.widget.IMatchSuccessView
    public void setStringData(List<String> r1) {
    }
}
