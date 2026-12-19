package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameMiddleEvaluationView extends YYConstraintLayout {
    private YYTextView d;
    private YYTextView f;

    public SingleGameMiddleEvaluationView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameMiddleEvaluationView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3();
    }

    private void r3() {
        View.inflate(getContext(), R.layout.layout_single_game_middle_evaluation_view, this);
        this.d = (YYTextView) findViewById(R.id.tv_evaluation_tip);
        this.f = (YYTextView) findViewById(R.id.tv_evaluation_number);
        YYTextView r0 = this.d;
        FontUtils.FontType r1 = FontUtils.FontType.WenYueXinQingNianTi;
        r0.setTypeface(FontUtils.b(r1));
        YYTextView r2 = this.d;
        if (r2 != null) goto L5;
    L7:
        this.f.setTypeface(FontUtils.b(r1));
        return;
    L5:
        if (r2.getPaint() == null) goto L7;
        this.d.getPaint().setStrokeWidth(w0.d(2.0f));
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
