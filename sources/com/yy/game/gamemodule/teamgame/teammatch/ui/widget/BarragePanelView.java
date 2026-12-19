package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BarragePanelView extends YYRelativeLayout implements View.OnClickListener {
    private b a;
    private int[] b;
    private FlexboxLayout c;
    private ImageView d;
    private int f;
    private int g;

    class a implements View.OnClickListener {
        final /* synthetic */ BarragePanelView a;

        a(BarragePanelView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (BarragePanelView.S(this.a) == null) goto L6;
            BarragePanelView.S(this.a).a();
            return;
        }
    }

    public interface b {
        void a();

        void b(String r1, int r2);
    }

    public BarragePanelView(Context r2) {
        this(r2, null);
    }

    public BarragePanelView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BarragePanelView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = x0.g(R.array.barrage_bg_colors);
        this.f = w0.d(20.0f);
        this.g = w0.d(12.0f);
        init();
    }

    static /* synthetic */ b S(BarragePanelView r0) {
        return r0.a;
    }

    private void T() {
        FlexboxLayout r0 = new FlexboxLayout(getContext());
        this.c = r0;
        r0.setFlexWrap(1);
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(0);
        r1.setColor(-1);
        r1.setCornerRadius(w0.d(5.0f));
        X(this.c, r1);
        int r2 = w0.d(5.5f);
        this.c.setPadding(r2, r2, r2, r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.leftMargin = w0.d(8.0f);
        r3.rightMargin = w0.d(8.0f);
        addView(this.c, r3);
    }

    private void U() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setText(R.string.team_game_chat_type_something);
        r0.setGravity(16);
        r0.setTextColor(-5723992);
        r0.setTextSize(12.0f);
        int r1 = w0.d(16.0f);
        r0.setPadding(r1, 0, r1, 0);
        GradientDrawable r2 = new GradientDrawable();
        r2.setShape(0);
        r2.setColor(-1710619);
        r2.setCornerRadius(w0.d(3.0f));
        r2.setStroke(w0.d(0.5f), -2302756);
        X(r0, r2);
        r0.setOnClickListener(new a(this));
        FlexboxLayout.LayoutParams r3 = new FlexboxLayout.LayoutParams(-1, w0.d(30.0f));
        int r4 = w0.d(2.5f);
        r3.setMargins(r4, r4, r4, r4);
        this.c.addView(r0, r3);
    }

    private void V(int r3, String r4) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        YYTextView r0 = new YYTextView(getContext());
        r0.setText(r4);
        r0.setTextColor(-1);
        r0.setTextSize(12.0f);
        r0.getPaint().setFakeBoldText(true);
        r0.setGravity(17);
        r0.setClickable(true);
        int r5 = w0.d(8.0f);
        r0.setPadding(r5, 0, r5, 0);
        int[] r6 = this.b;
        int r7 = r6[r3 % r6.length];
        X(r0, W(r7));
        r0.setTag(Integer.valueOf(r7));
        FlexboxLayout.LayoutParams r8 = new FlexboxLayout.LayoutParams(-2, w0.d(28.0f));
        r8.setFlexGrow(1.0f);
        int r9 = w0.d(2.5f);
        r8.setMargins(r9, r9, r9, r9);
        this.c.addView(r0, r8);
        r0.setOnClickListener(this);
    }

    private Drawable W(int r7) {
        StateListDrawable r0 = new StateListDrawable();
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(0);
        r1.setCornerRadius(w0.d(3.0f));
        r1.setColor((16777215 & r7) | (-1308622848));
        r0.addState(new int[]{android.R.attr.state_pressed}, r1);
        GradientDrawable r2 = new GradientDrawable();
        r2.setShape(0);
        r2.setCornerRadius(w0.d(3.0f));
        r2.setColor(r7);
        r0.addState(new int[0], r2);
        return r0;
    }

    private void X(View r1, Drawable r2) {
        r1.setBackground(r2);
    }

    private void init() {
        YYImageView r0 = new YYImageView(getContext());
        this.d = r0;
        r0.setImageResource(R.drawable.ic_white_right_arrow);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(w0.d(10.0f), this.g);
        if (e0.f() == false) goto L5;
        r1.addRule(11);
    L6:
        r1.topMargin = this.f;
        addView(this.d, r1);
        T();
        setClickable(true);
        return;
    L5:
        r1.addRule(9);
        this.d.setRotationY(-180.0f);
        goto L6
    }

    public int getArrowCenterTop() {
        return this.f + (this.g / 2);
    }

    public int getArrowHeight() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3 instanceof TextView) == false) goto L11;
        TextView r4 = (TextView) r3;
        String r0 = r4.getText().toString();
        Integer r5 = (Integer) r4.getTag();
        if (r5 != null) goto L7;
        r5 = -16126;
    L7:
        b r1 = this.a;
        if (r1 == null) goto L12;
        r1.b(r0, r5.intValue());
        return;
    L12:
        return;
    }

    public void setArrowTop(int r3) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        r0.topMargin = r3;
        this.d.setLayoutParams(r0);
        this.f = r3;
    }

    public void setQuickMsgs(List<String> r3) {
        this.c.removeAllViews();
        if (r3 == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= r3.size()) goto L8;
        V(r0, r3.get(r0));
        r0 = r0 + 1;
    L8:
        U();
    }

    public void setUiCallback(b r1) {
        this.a = r1;
    }
}
