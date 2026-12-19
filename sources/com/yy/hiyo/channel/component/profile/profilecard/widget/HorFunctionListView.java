package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class HorFunctionListView extends YYLinearLayout {
    private int a;
    private int b;
    private int c;

    static /* synthetic */ class a {
    }

    public static class b {
        private YYFrameLayout a;
        private View b;

        public static class a {
            private b a;

            private a(Context r3) {
                this.a = new b(r3, null);
            }

            /* synthetic */ a(Context r1, a r2) {
                this(r1);
            }

            public b a() {
                return this.a;
            }

            public a b(View r2, int r3, int r4) {
                FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r3, r4);
                b.a(this.a, r2, r0);
                return this;
            }

            public a c(View r2, FrameLayout.LayoutParams r3) {
                b.a(this.a, r2, r3);
                return this;
            }
        }

        private b(Context r2) {
            this.a = new YYFrameLayout(r2);
        }

        /* synthetic */ b(Context r1, a r2) {
            this(r1);
        }

        static /* synthetic */ void a(b r0, View r1, FrameLayout.LayoutParams r2) {
            r0.e(r1, r2);
        }

        public static a b(Context r2) {
            return new a(r2, null);
        }

        private void e(View r2, FrameLayout.LayoutParams r3) {
            this.b = r2;
            r3.gravity = 17;
            this.a.addView(r2, r3);
        }

        public View c() {
            return this.b;
        }

        public View d() {
            return this.a;
        }
    }

    public HorFunctionListView(Context r2, AttributeSet r3) {
        super(r2, r3);
        initView();
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.divider_color, R.attr.divider_height, R.attr.divider_width});
        this.a = r4.getColor(0, -16777216);
        this.b = r4.getDimensionPixelOffset(2, 0);
        this.c = r4.getDimensionPixelOffset(1, 0);
        r4.recycle();
    }

    private void initView() {
        setOrientation(0);
    }

    private void r() {
        View r0 = new YYView(getContext());
        r0.setBackgroundColor(this.a);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(this.b, this.c);
        r1.gravity = 16;
        addView(r0, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setData(List<b> r5) {
        removeAllViews();
        if (r5 == null) goto L10;
        int r0 = 0;
    L6:
        if (r0 >= r5.size()) goto L14;
        if (r0 <= 0) goto L9;
        r();
    L9:
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, -2);
        r1.weight = 1.0f;
        addView(r5.get(r0).d(), r1);
        r0 = r0 + 1;
        goto L6
    L14:
        return;
    }
}
