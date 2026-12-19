package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import net.ihago.act.api.goldcoingame.ProcessOverCode;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DoubleResultView extends YYFrameLayout implements com.yy.hiyo.coins.gamecoins.interfaces.b {

    @Nullable
    private YYTextView a;

    @Nullable
    private YYTextView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private TextView h;

    public DoubleResultView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        View.inflate(r2, R.layout.layout_game_coin_double_result, this);
        this.a = (YYTextView) findViewById(R.id.tv_amount);
        this.b = (YYTextView) findViewById(R.id.tv_win_title);
        this.c = (YYTextView) findViewById(R.id.tv_win);
        this.d = (YYTextView) findViewById(R.id.tv_lose_title);
        this.f = (YYTextView) findViewById(R.id.tv_lose);
        YYTextView r4 = this.a;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
        FontUtils.d(r4, FontUtils.b(r5));
        FontUtils.d(this.b, FontUtils.b(r5));
        FontUtils.d(this.c, FontUtils.b(r5));
        FontUtils.d(this.d, FontUtils.b(r5));
        FontUtils.d(this.f, FontUtils.b(r5));
        this.g = (YYTextView) findViewById(R.id.tv_countdown);
        this.h = (TextView) findViewById(R.id.tv_guide_double_finish_tip);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void K9(int r2, int r3, int r4) {
        YYTextView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setText(String.valueOf(r4));
    L6:
        YYTextView r5 = this.c;
        if (r5 == null) goto L10;
        r5.setText(String.valueOf(r2));
    L10:
        YYTextView r6 = this.f;
        if (r6 == null) goto L15;
        StringBuilder r7 = new StringBuilder();
        r7.append('-');
        r7.append(r3);
        r6.setText(r7.toString());
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void N0() {
        setVisibility(4);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void ca() {
        setVisibility(0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void g4(int r4, int r5) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L16;
        int r1 = ProcessOverCode.kOverNormal.getValue();
        int r2 = R.string.tips_enter_game_count_down;
        if (r4 != r1) goto L9;
    L14:
        r0.setText(x0.l(r2, new Object[]{Integer.valueOf(r5)}));
        return;
    L9:
        if (r4 != ProcessOverCode.kOverSomeOneNotDouble.getValue()) goto L12;
        r2 = R.string.tips_enter_game_count_down_has_no_double;
        goto L14
    L12:
        if (r4 != ProcessOverCode.kOverSomeOneNotEnough.getValue()) goto L14;
        r2 = R.string.tips_some_not_enough_enter_game;
        goto L14
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void setDoubleFinishTipVisibility(int r2) {
        TextView r0 = this.h;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }
}
