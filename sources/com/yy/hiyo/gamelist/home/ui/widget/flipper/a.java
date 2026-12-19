package com.yy.hiyo.gamelist.home.ui.widget.flipper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.ui.k;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class a extends BaseAdapter {
    private Random a;
    private boolean b;
    private boolean c;
    private int d;
    private int f;
    private int g;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.ui.widget.flipper.a$a, reason: collision with other inner class name */
    private static class C1931a {
        TextView a;

        C1931a(TextView r1) {
            this.a = r1;
        }

        void a(CharSequence r1, int r2, int r3) {
            b(r1, r2, r3);
        }

        void b(CharSequence r2, int r3, int r4) {
            this.a.setText(r2);
            this.a.setTextSize(0, r4);
            this.a.setTextColor(r3);
        }
    }

    public a() {
        this.f = k.c();
        this.g = k.b();
    }

    private TextView a(Context r4) {
        YYTextView r0 = new YYTextView(r4);
        r0.setTextColor(this.g);
        r0.setTextSize(0, this.f);
        r0.setSingleLine(true);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        r0.setGravity(16);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
        r1.gravity = 16;
        r1.rightMargin = w0.d(2.0f);
        r0.setLayoutParams(r1);
        return r0;
    }

    private String b(int r4) {
        if (this.b == false) goto L9;
        if (this.c == true) goto L9;
        return "0";
    L9:
        if (this.a != null) goto L12;
        this.a = new Random();
    L12:
        if (this.c == false) goto L18;
        int r5 = 50000;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L20;
        r2 r1 = ((q2) r0).a();
        if (r1 == null) goto L20;
        r5 = r1.a;
    L20:
        return s0.a.c(r5);
    L18:
        r5 = r4 + this.a.nextInt(10);
        goto L20
    }

    public void c(int r1) {
        this.g = r1;
    }

    public void d(int r1) {
        this.f = r1;
    }

    public void e(int r1) {
        this.d = r1;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int r1) {
        return Integer.valueOf(this.d);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        if (r4 != null) goto L4;
        TextView r6 = a(r5.getContext());
        C1931a r7 = new C1931a(r6);
        r6.setTag(r7);
        View r8 = r6;
    L5:
        String r9 = b(this.d);
        m.o();
        r7.a(r9, this.g, this.f);
        return r8;
    L4:
        r7 = (C1931a) r4.getTag();
        r8 = r4;
        goto L5
    }
}
