package com.applovin.impl.mediation.debugger.ui.testmode;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.o;
import com.applovin.impl.r3;
import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: loaded from: classes.dex */
public class AdControlButton extends RelativeLayout implements View.OnClickListener {
    private final GradientDrawable a;
    private final Button b;
    private final o c;
    private b d;
    private MaxAdFormat f;
    private a g;

    public interface a {
        void onClick(AdControlButton r1);
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        private static final /* synthetic */ b[] d = null;

        static {
            a = new b("LOAD", 0);
            b = new b("LOADING", 1);
            c = new b("SHOW", 2);
            d = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    public AdControlButton(Context r3) {
        this(r3, null, 0);
    }

    public AdControlButton(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AdControlButton(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        GradientDrawable r9 = new GradientDrawable();
        this.a = r9;
        Button r10 = new Button(getContext());
        this.b = r10;
        o r0 = new o(getContext(), 20, R.attr.progressBarStyleSmall);
        this.c = r0;
        b r1 = b.a;
        this.d = r1;
        setBackgroundColor(0);
        FrameLayout r2 = new FrameLayout(r6);
        addView(r2, new FrameLayout.LayoutParams(-1, -1, 17));
        r10.setOnClickListener(this);
        r2.addView(r10, new FrameLayout.LayoutParams(-1, -1, 17));
        r9.setCornerRadius(20.0f);
        r10.setBackground(r9);
        a();
        r0.setColor(-1);
        addView(r0, new FrameLayout.LayoutParams(-1, -1, 17));
        c(r1);
    }

    private int a(b r3) {
        if (b.a != r3) goto L7;
        return r3.a(com.live.party.R.color.applovin_sdk_brand_color, getContext());
    L7:
        if (b.b != r3) goto L11;
        return r3.a(com.live.party.R.color.applovin_sdk_brand_color, getContext());
    L11:
        return r3.a(com.live.party.R.color.applovin_sdk_adControlbutton_brightBlueColor, getContext());
    }

    private void a() {
        this.b.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{r3.a(com.live.party.R.color.applovin_sdk_highlightTextColor, getContext()), -1}));
    }

    private String b(b r2) {
        if (b.a != r2) goto L7;
        return "Load";
    L7:
        if (b.b != r2) goto L10;
        return "";
    L10:
        return "Show";
    }

    private void c(b r3) {
        if (b.b != r3) goto L5;
        setEnabled(false);
        this.c.a();
    L6:
        this.b.setText(b(r3));
        this.a.setColor(a(r3));
        return;
    L5:
        setEnabled(true);
        this.c.b();
        goto L6
    }

    public b getControlState() {
        return this.d;
    }

    public MaxAdFormat getFormat() {
        return this.f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
        a r2 = this.g;
        if (r2 == null) goto L6;
        r2.onClick(this);
        return;
    }

    public void setControlState(b r2) {
        if (this.d == r2) goto L5;
        c(r2);
    L5:
        this.d = r2;
    }

    public void setFormat(MaxAdFormat r1) {
        this.f = r1;
    }

    public void setOnClickListener(a r1) {
        this.g = r1;
    }
}
