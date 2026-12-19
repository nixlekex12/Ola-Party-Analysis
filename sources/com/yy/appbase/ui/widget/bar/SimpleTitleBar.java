package com.yy.appbase.ui.widget.bar;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleTitleBar extends TitleBar {
    private TextView m;
    private ImageView n;
    private TextView o;
    private ImageView p;

    public SimpleTitleBar(Context r2) {
        this(r2, null);
    }

    public SimpleTitleBar(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SimpleTitleBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        v3();
        B3();
        y3(r1, r2, r3);
    }

    private void B3() {
        if (this.f <= 0) goto L5;
        Resources r0 = getResources();
        int r1 = this.f;
    L6:
        setBackgroundColor(r0.getColor(r1));
        return;
    L5:
        r0 = getResources();
        r1 = R.color.simple_title_bg_default_color;
        goto L6
    }

    public static /* synthetic */ void u3(View r0) {
        z3(r0);
    }

    private void v3() {
        setLeftLayout(R.layout.layout_simple_title_left1);
        setCenterLayout(R.layout.layout_simple_title_center1);
        setRightLayout(R.layout.layout_simple_title_right1);
        setBottomLayout(R.layout.layout_simple_title_bottom1);
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.m = (TextView) this.c.findViewById(R.id.simple_title_center_text);
        this.n = (ImageView) this.c.findViewById(R.id.simple_title_center_image);
        this.o = (TextView) this.a.findViewById(R.id.simple_title_left_text);
        ImageView r0 = (ImageView) this.a.findViewById(R.id.simple_title_left_image);
        this.p = r0;
        r0.setBackgroundResource(R.drawable.select_1a000000_bg);
    }

    private void y3(Context r5, AttributeSet r6, int r7) {
        if (r5 == null) goto L17;
        if (r6 == null) goto L18;
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.leftTitle, R.attr.navBackPress, R.attr.navIcon, R.attr.titleColor, R.attr.titleSize});
        int r9 = r8.getResourceId(2, R.drawable.icon_nav_back);
        String r0 = r8.getString(0);
        ColorStateList r1 = r8.getColorStateList(3);
        float r2 = r8.getDimension(4, -1.0f);
        setLeftBtn(r9);
        if (r.e(r0) == true) goto L7;
        setLeftTitle(r0);
    L7:
        if (r1 == null) goto L10;
        this.o.setTextColor(r1);
    L10:
        if (r2 == (-1.0f)) goto L13;
        this.o.setTextSize(0, r2);
    L13:
        if (r8.getBoolean(1, true) == false) goto L15;
        setNavOnClickListener(new a());
    L15:
        r8.recycle();
        return;
    L18:
        return;
    }

    private static /* synthetic */ void z3(View r4) {
        if ((r4.getContext() instanceof Activity) == false) goto L6;
        ((Activity) r4.getContext()).dispatchKeyEvent(new KeyEvent(0, 4));
        ((Activity) r4.getContext()).dispatchKeyEvent(new KeyEvent(1, 4));
        return;
    }

    public void C3(int r3, View.OnClickListener r4) {
        this.a.setVisibility(0);
        this.p.setVisibility(0);
        this.p.setImageResource(r3);
        this.p.setOnClickListener(r4);
    }

    public void D3(int r3, View.OnClickListener r4) {
        if ((this.b instanceof ImageView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right1);
    L5:
        this.b.setVisibility(0);
        ((ImageView) this.b.findViewById(R.id.simple_title_right)).setImageResource(r3);
        this.b.setOnClickListener(r4);
    }

    public void H3(CharSequence r3, View.OnClickListener r4) {
        if ((this.b instanceof TextView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right_txt1);
    L5:
        this.b.setVisibility(0);
        ((TextView) this.b.findViewById(R.id.simple_title_right_txt)).setText(r3);
        this.b.setOnClickListener(r4);
    }

    public void J3(int[] r7, View.OnClickListener r8) {
        if ((this.b instanceof LinearLayout) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightView(new YYLinearLayout(getContext()));
    L5:
        LinearLayout r0 = (LinearLayout) this.b;
        r0.removeAllViews();
        LayoutInflater r1 = LayoutInflater.from(getContext());
        int r3 = 0;
    L7:
        if (r3 >= r7.length) goto L11;
        if (r3 >= 2) goto L11;
        ImageView r4 = (ImageView) r1.inflate(R.layout.layout_simple_title_bar_icon, r0, false);
        r4.setTag(Integer.valueOf(r3));
        r4.setOnClickListener(r8);
        r4.setImageResource(r7[r3]);
        r0.addView(r4);
        r3 = r3 + 1;
    L11:
        this.b.setVisibility(0);
    }

    public TextView getCenterTitleTextView() {
        return this.m;
    }

    public TextView getLeftTextView() {
        return this.o;
    }

    @Override // com.yy.appbase.ui.widget.bar.TitleBar
    public void setBg(int r1) {
        this.f = r1;
        B3();
    }

    public void setBottomLineVisibility(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.d;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.d;
        r0 = 8;
        goto L5
    }

    public void setLeftBtn(int r3) {
        this.a.setVisibility(0);
        this.p.setVisibility(0);
        this.p.setImageResource(r3);
    }

    public void setLeftTitle(String r3) {
        this.a.setVisibility(0);
        this.o.setVisibility(0);
        this.o.setText(r3);
    }

    public void setNavOnClickListener(View.OnClickListener r2) {
        this.p.setOnClickListener(r2);
    }

    public void setRightBtn(int r3) {
        if ((this.b instanceof ImageView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right1);
    L5:
        this.b.setVisibility(0);
        ((ImageView) this.b.findViewById(R.id.simple_title_right)).setImageResource(r3);
    }

    public void setRightBtn(CharSequence r3) {
        if ((this.b instanceof TextView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right_txt1);
    L5:
        this.b.setVisibility(0);
        ((TextView) this.b.findViewById(R.id.simple_title_right_txt)).setText(r3);
    }

    public void setRightBtnClickable(boolean r3) {
        if ((this.b instanceof TextView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right_txt1);
    L5:
        this.b.setVisibility(0);
        this.b.setClickable(r3);
    }

    public void setRightBtnColor(int r3) {
        if ((this.b instanceof TextView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right_txt1);
    L5:
        this.b.setVisibility(0);
        ((TextView) this.b.findViewById(R.id.simple_title_right_txt)).setTextColor(r3);
    }

    public void setRightBtnPadding(int r3) {
        if ((this.b instanceof TextView) == true) goto L5;
        ((ViewGroup) findViewById(R.id.title_right)).removeAllViews();
        setRightLayout(R.layout.layout_simple_title_right_txt1);
    L5:
        this.b.setVisibility(0);
        ((RelativeLayout.LayoutParams) ((TextView) this.b.findViewById(R.id.simple_title_right_txt)).getLayoutParams()).rightMargin = r3;
    }

    public void setTitleImage(int r3) {
        this.c.setVisibility(0);
        this.n.setVisibility(0);
        this.m.setVisibility(8);
        this.n.setImageResource(r3);
    }

    public void setTitlte(String r4) {
        this.c.setVisibility(0);
        this.m.setVisibility(0);
        this.n.setVisibility(8);
        this.m.setTextColor(getResources().getColor(R.color.common_title_color));
        this.m.setText(r4);
    }

    public void setVoiceRoomListLeftTitle(String r3) {
        this.a.setVisibility(0);
        this.o.setVisibility(0);
        this.o.setText(r3);
        this.o.setTypeface(Typeface.defaultFromStyle(1));
    }

    public void setWeMeetLeftTitle(String r3) {
        this.a.setVisibility(0);
        this.o.setVisibility(0);
        this.o.setText(r3);
        this.o.setTypeface(Typeface.defaultFromStyle(1));
    }

    public void w3() {
        this.p.setVisibility(8);
    }
}
