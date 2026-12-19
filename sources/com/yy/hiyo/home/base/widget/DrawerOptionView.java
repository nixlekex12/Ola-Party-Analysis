package com.yy.hiyo.home.base.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.common.c;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes8.dex */
public class DrawerOptionView extends YYConstraintLayout {
    private static final String u = null;
    private RecycleImageView d;
    private TextView f;
    private View g;
    private YYImageView h;
    private YYTextView i;
    private YYImageView j;
    private YYTextView k;
    private YYImageView l;
    protected TextSwitcher m;
    private OptionActivityLayout n;
    protected ViewStub o;
    private View p;
    public int q;
    private ViewSwitcher.ViewFactory r;
    private View s;
    private View t;

    class a implements Runnable {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ DrawerOptionView b;

        a(DrawerOptionView r1, CharSequence r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView r0 = (TextView) this.b.m.getCurrentView();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getText().equals(this.a) == true) goto L9;
            this.b.m.setText(this.a);
            return;
        }
    }

    class b implements ViewSwitcher.ViewFactory {
        final /* synthetic */ int a;
        final /* synthetic */ DrawerOptionView b;

        b(DrawerOptionView r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            YYTextView r0 = new YYTextView(this.b.getContext());
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -1);
            r1.gravity = 8388613;
            int r2 = this.a;
            if (r2 <= 0) goto L5;
            r0.setCompoundDrawablesWithIntrinsicBounds(r2, 0, 0, 0);
            r0.setCompoundDrawablePadding(w0.d(2.0f));
        L5:
            r0.setTextColor(x0.b(R.color.color_1b1b1b));
            r0.setTextSize(2, 14.0f);
            r0.setEllipsize(TextUtils.TruncateAt.END);
            r0.setGravity(17);
            r0.setMaxLines(1);
            r0.setTextDirection(5);
            r0.setLayoutParams(r1);
            return r0;
        }
    }

    static {
        u = x1.v(w0.d(24.0f), w0.d(24.0f), true);
    }

    public DrawerOptionView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.o = (ViewStub) findViewById(R.id.vs_switcher);
        this.q = -1;
        t3(r1, false);
    }

    public DrawerOptionView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.o = (ViewStub) findViewById(R.id.vs_switcher);
        this.q = -1;
        t3(r1, false);
    }

    public DrawerOptionView(Context r2, boolean r3) {
        super(r2);
        this.o = (ViewStub) findViewById(R.id.vs_switcher);
        this.q = -1;
        t3(r2, r3);
    }

    private void s3(int r3) {
        if (this.r != null) goto L5;
        b r0 = new b(this, r3);
        this.r = r0;
        this.m.setFactory(r0);
        return;
    L5:
        TextView r1 = (TextView) this.m.getNextView();
        if (r1 == null) goto L10;
        r1.setCompoundDrawablesWithIntrinsicBounds(r3, 0, 0, 0);
        return;
    }

    private void v3() {
        if (this.m != null) goto L6;
        this.m = (TextSwitcher) this.o.inflate();
        return;
    }

    public void B3(int r2, c r3) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.B(r2, r3);
        return;
    }

    public void C3() {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.D();
        return;
    }

    public void D3(int r2, String r3, int r4, int r5) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.E(r2, r3, r4, r5);
        return;
    }

    public void H3(String r2, @DrawableRes int r3) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.F(r2, r3);
        return;
    }

    public void J3(String r2, @EntranceActStyle$Style int r3) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.H(r2, r3);
        return;
    }

    public void K3(@NonNull CharSequence r4, CharSequence r5, int r6) {
        v3();
        TextSwitcher r0 = this.m;
        if (r0 == null) goto L26;
        r0.setVisibility(0);
        YYTextView r1 = this.k;
        if (r1 == null) goto L7;
        r1.setVisibility(8);
    L7:
        YYImageView r2 = this.l;
        if (r2 == null) goto L10;
        r2.setVisibility(8);
    L10:
        s3(r6);
        TextSwitcher r7 = this.m;
        Animation r3 = null;
        if (TextUtils.isEmpty(r5) == true) goto L13;
        Animation r8 = AnimationUtils.loadAnimation(getContext(), R.anim.slide_in_bottom);
    L14:
        r7.setInAnimation(r8);
        TextSwitcher r9 = this.m;
        if (TextUtils.isEmpty(r5) == true) goto L17;
        r3 = AnimationUtils.loadAnimation(getContext(), R.anim.slide_out_top);
    L17:
        r9.setOutAnimation(r3);
        TextView r10 = (TextView) this.m.getCurrentView();
        if (r10 == null) goto L23;
        if (r10.getText().equals(r4) == true) goto L23;
        this.m.setText(r4);
    L23:
        if (TextUtils.isEmpty(r5) == true) goto L27;
        u.X(new a(this, r5), 1600);
        return;
    L27:
        return;
    L13:
        r8 = null;
        goto L14
    }

    public void L3() {
        View r0 = this.p;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    public View getRedPointView() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r3() {
        this.s.setVisibility(0);
    }

    public void setDesc(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.f.setText(r2);
        return;
    }

    public void setGiftBagVisible(int r2) {
        YYImageView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }

    public void setLeftIcon(@DrawableRes int r2) {
        this.d.setImageResource(r2);
    }

    public void setLeftIcon(String r3) {
        g.Q(this.d, r3 + u);
    }

    public void setRedPointVisible(int r2) {
        View r0 = this.g;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }

    public void setRightActPic(String r2) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.setRightActPic(r2);
        return;
    }

    public void setRightActivityIcon(@DrawableRes int r2) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.setRightActivityIcon(r2);
        return;
    }

    public void setRightClickListener(View.OnClickListener r2) {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    public void setRightIcon(@DrawableRes int r1) {
    }

    public void t3(Context r2, boolean r3) {
        if (r3 == true) goto L5;
        View.inflate(getContext(), R.layout.layout_drawer_item, this);
        int r4 = x0.d(R.dimen.drawer_setting_padding);
        setBackgroundResource(R.drawable.bg_item_transparent_selector);
        setPadding(0, r4, 0, r4);
    L6:
        this.d = (RecycleImageView) findViewById(R.id.drawer_option_left);
        this.f = (TextView) findViewById(R.id.drawer_option_desc);
        this.s = findViewById(R.id.view_top_divder);
        this.g = findViewById(R.id.drawer_tip_red_point);
        this.h = (YYImageView) findViewById(R.id.drawer_tip_gift_bag);
        this.i = (YYTextView) findViewById(R.id.tv_right);
        this.j = (YYImageView) findViewById(R.id.tv_right_bg);
        this.o = (ViewStub) findViewById(R.id.vs_switcher);
        this.t = findViewById(R.id.rightContainer);
        this.i.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        if (a1.f().g() != 1) goto L9;
        this.f.setTextSize(w0.d(10.0f));
    L9:
        setBackgroundResource(R.drawable.bg_item_transparent_selector);
        return;
    L5:
        View.inflate(getContext(), R.layout.layout_minepage_item, this);
        this.k = (YYTextView) findViewById(R.id.tv_right_new);
        this.l = (YYImageView) findViewById(R.id.tv_right_bg_new);
        this.p = findViewById(R.id.viewLine);
        this.n = (OptionActivityLayout) findViewById(R.id.activity_layout);
        goto L6
    }

    public void u3(View r3) {
        View r0 = this.t;
        if ((r0 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        if (((YYPlaceHolderView) r0).f() == true) goto L9;
        ((YYPlaceHolderView) this.t).c(r3);
        return;
    }

    public boolean w3() {
        View r0 = this.g;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public void y3() {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.z();
        return;
    }

    public void z3() {
        OptionActivityLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }
}
