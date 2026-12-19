package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public class ModeSwitcher extends TextSwitcher {
    private TextView[] a;
    private boolean b;

    public ModeSwitcher(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new TextView[2];
        this.b = true;
        b();
        c();
    }

    private TextView a() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setTextColor(-1);
        r0.setTextSize(15.0f);
        r0.getPaint().setFakeBoldText(true);
        return r0;
    }

    private void b() {
        int r0 = 0;
    L3:
        TextView[] r1 = this.a;
        if (r0 >= r1.length) goto L6;
        r1[r0] = a();
        addView(this.a[r0], r0, new ViewGroup.LayoutParams(-2, -2));
        r0 = r0 + 1;
        goto L3
    }

    private void c() {
        setInAnimation(getContext(), R.anim.text_flip_in);
        setOutAnimation(getContext(), R.anim.text_flip_out);
    }

    public void setCanAnim(boolean r1) {
        this.b = r1;
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence r2) {
        if (this.b == false) goto L5;
        super.setText(r2);
        return;
    L5:
        setCurrentText(r2);
    }

    public void setTextColor(@ColorInt int r4) {
        int r0 = 0;
    L3:
        TextView[] r1 = this.a;
        if (r0 >= r1.length) goto L6;
        r1[r0].setTextColor(r4);
        r0 = r0 + 1;
        goto L3
    }

    public void setTextSize(float r4) {
        int r0 = 0;
    L3:
        TextView[] r1 = this.a;
        if (r0 >= r1.length) goto L6;
        r1[r0].setTextSize(r4);
        r0 = r0 + 1;
        goto L3
    }
}
