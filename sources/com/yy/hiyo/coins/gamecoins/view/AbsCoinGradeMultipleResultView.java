package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import net.ihago.act.api.goldcoingame.ProcessOverCode;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsCoinGradeMultipleResultView extends YYConstraintLayout implements com.yy.hiyo.coins.gamecoins.interfaces.b {

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private TextView k;

    @Nullable
    private YYTextView l;

    @Nullable
    private com.yy.hiyo.coins.base.a m;
    private int n;

    public AbsCoinGradeMultipleResultView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        View.inflate(r1, getLayoutId(), this);
        this.d = (YYTextView) findViewById(R.id.tv_amount);
        this.f = (YYTextView) findViewById(R.id.tv_win_title);
        this.g = (YYTextView) findViewById(R.id.tv_win);
        this.h = (YYTextView) findViewById(R.id.tv_lose_title);
        this.i = (YYTextView) findViewById(R.id.tv_lose);
        this.l = (YYTextView) findViewById(R.id.tv_coin_worth);
        YYTextView r3 = this.d;
        if (r3 == null) goto L5;
        com.yy.weight.extensions.k.H(r3);
    L5:
        YYTextView r4 = this.g;
        if (r4 == null) goto L8;
        com.yy.weight.extensions.k.H(r4);
    L8:
        YYTextView r5 = this.l;
        if (r5 == null) goto L11;
        com.yy.weight.extensions.k.H(r5);
    L11:
        YYTextView r6 = this.i;
        if (r6 == null) goto L14;
        com.yy.weight.extensions.k.H(r6);
    L14:
        this.j = (YYTextView) findViewById(R.id.tv_countdown);
        this.k = (TextView) findViewById(R.id.tv_guide_double_finish_tip);
    }

    private final String r3() {
        float r0 = this.n;
        com.yy.hiyo.coins.base.a r1 = this.m;
        if (r1 == null) goto L5;
        float r2 = r1.b();
    L6:
        float r3 = r0 * r2;
        com.yy.hiyo.coins.base.a r4 = this.m;
        if (r4 == null) goto L10;
        String r5 = r4.c();
        if (r5 == null) goto L10;
    L12:
        return "≈ " + r5 + ' ' + r3;
    L10:
        r5 = "";
        goto L12
    L5:
        r2 = 0.0f;
        goto L6
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void K9(int r2, int r3, int r4) {
        this.n = r2;
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(String.valueOf(r4));
    L6:
        YYTextView r5 = this.g;
        if (r5 == null) goto L10;
        r5.setText(String.valueOf(r2));
    L10:
        YYTextView r6 = this.i;
        if (r6 == null) goto L14;
        StringBuilder r7 = new StringBuilder();
        r7.append('-');
        r7.append(r3);
        r6.setText(r7.toString());
    L14:
        YYTextView r8 = this.l;
        if (r8 == null) goto L19;
        r8.setText(r3());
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
        YYTextView r0 = this.j;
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

    public abstract int getLayoutId();

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3() {
        YYTextView r0 = this.l;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        YYTextView r1 = this.g;
        ConstraintLayout.LayoutParams r2 = null;
        if (r1 == null) goto L8;
        ViewGroup.LayoutParams r3 = r1.getLayoutParams();
    L10:
        if ((r3 instanceof ConstraintLayout.LayoutParams) == false) goto L12;
        r2 = (ConstraintLayout.LayoutParams) r3;
    L12:
        if (r2 == null) goto L18;
        r2.k = R.id.view_win_bg;
        YYTextView r4 = this.g;
        if (r4 == null) goto L19;
        r4.setLayoutParams(r2);
        return;
    L19:
        return;
    L18:
        return;
    L8:
        r3 = null;
        goto L10
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.b
    public void setDoubleFinishTipVisibility(int r2) {
        TextView r0 = this.k;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    public final void t3(@Nullable com.yy.hiyo.coins.base.a r3) {
        this.m = r3;
        YYTextView r4 = this.l;
        if (r4 == null) goto L6;
        r4.setText(r3());
    L6:
        YYTextView r5 = this.l;
        if (r5 == null) goto L9;
        com.yy.weight.extensions.k.Y(r5);
    L9:
        YYTextView r6 = this.g;
        ConstraintLayout.LayoutParams r0 = null;
        if (r6 == null) goto L12;
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
    L14:
        if ((r7 instanceof ConstraintLayout.LayoutParams) == false) goto L16;
        r0 = (ConstraintLayout.LayoutParams) r7;
    L16:
        if (r0 == null) goto L22;
        r0.k = -1;
        YYTextView r8 = this.g;
        if (r8 == null) goto L23;
        r8.setLayoutParams(r0);
        return;
    L23:
        return;
    L22:
        return;
    L12:
        r7 = null;
        goto L14
    }
}
