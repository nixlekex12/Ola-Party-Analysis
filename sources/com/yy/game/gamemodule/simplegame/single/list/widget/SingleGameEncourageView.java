package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.StringRes;
import com.bytedance.adsdk.ugeno.component.text.a;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameEncourageView extends YYConstraintLayout {
    private YYImageView d;
    private YYTextView f;

    public SingleGameEncourageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameEncourageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3();
    }

    private void r3() {
        View.inflate(getContext(), R.layout.layout_single_game_middle_encourage_view, this);
        this.d = (YYImageView) findViewById(R.id.single_game_middle_icon);
        this.f = (YYTextView) findViewById(R.id.single_game_middle_text);
    }

    private int s3(int r3) {
        if (r3 != 0) goto L6;
    L15:
        return x0.b(R.color.single_game_middle_ranked_bg);
    L6:
        if (r3 != 1) goto L10;
        int r4 = R.color.single_game_middle_will_in_rank_bg;
    L16:
        return x0.b(r4);
    L10:
        if (r3 != 2) goto L13;
        r4 = R.color.single_game_middle_surpass_bg;
        goto L16
    L13:
        if (r3 != 3) goto L15;
        r4 = R.color.single_game_middle_encourage_bg;
        goto L16
    }

    private void setBackgroud(int r3) {
        if (this.f != null) goto L5;
        return;
    L5:
        Drawable r0 = x0.e(R.drawable.single_game_middle_bg);
        if (r0 == null) goto L9;
        r0.setColorFilter(s3(r3), PorterDuff.Mode.SRC_IN);
        this.f.setBackgroundDrawable(r0);
        return;
    }

    private String t3(int r4) {
        return s0.a.c(r4);
    }

    private Spanned u3(@StringRes int r5, String r6) {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return a.a(x0.l(r5, new Object[]{r6}), 0);
    L6:
        return Html.fromHtml(x0.l(r5, new Object[]{r6}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void v3(SingleGameMiddleInfo r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        setBackgroud(r4);
        if (r4 != 0) goto L10;
        this.d.setBackgroundResource(R.drawable.single_game_middle_have_encourage_icon);
        String r5 = t3(r3.rank);
        int r6 = R.string.single_game_middle_page_evaluation_ranked_tip;
    L7:
        CharSequence r7 = u3(r6, r5);
        YYTextView r8 = this.f;
    L8:
        r8.setText(r7);
        return;
    L10:
        if (r4 != 1) goto L13;
        this.d.setBackgroundResource(R.drawable.single_game_middle_have_encourage_icon);
        r5 = t3(Math.abs(r3.rank - 500));
        r6 = R.string.single_game_middle_page_evaluation_will_in_rank_tip;
        goto L7
    L13:
        if (r4 != 2) goto L16;
        this.d.setBackgroundResource(R.drawable.single_game_middle_have_encourage_icon);
        r5 = t3(r3.overPeople);
        r6 = R.string.single_game_middle_page_evaluation_surpassed_tip;
        goto L7
    L16:
        if (r4 != 3) goto L19;
        this.d.setBackgroundResource(R.drawable.single_game_middle_no_encourage_icon);
        r8 = this.f;
        r7 = r3.encouragementText;
        goto L8
    }
}
