package com.yy.hiyo.channel.component.bottombar.quickanswer.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.base.widget.MaxHeightScrollView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class e extends YYConstraintLayout {
    private com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a d;
    private c f;

    class a extends com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a<String> {
        final /* synthetic */ Context e;
        final /* synthetic */ List f;
        final /* synthetic */ e g;

        a(e r1, List r2, Context r3, List r4) {
            this.g = r1;
            this.e = r3;
            this.f = r4;
            super(r2);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a
        public /* bridge */ /* synthetic */ View e(FlowLayout r1, int r2, String r3) {
            return i(r1, r2, r3);
        }

        public View i(FlowLayout r4, int r5, String r6) {
            YYTextView r7 = new YYTextView(this.e);
            r7.setTextColor(Color.parseColor("#000000"));
            r7.setTextSize(13.0f);
            r7.setBackgroundResource(R.drawable.shape_quick_msg_panel_item);
            r7.setGravity(17);
            r7.setPadding(w0.d(12.0f), w0.d(9.0f), w0.d(12.0f), w0.d(9.0f));
            r7.setText((CharSequence) this.f.get(r5));
            LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
            r8.topMargin = w0.d(15.0f);
            r8.leftMargin = w0.d(10.0f);
            r7.setLayoutParams(r8);
            com.yy.weight.e.e(r8);
            return r7;
        }
    }

    class b implements LabelFlowLayout.b {
        final /* synthetic */ List a;
        final /* synthetic */ e b;

        b(e r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.LabelFlowLayout.b
        public boolean a(View r1, int r2, boolean r3, FlowLayout r4) {
            if (e.s3(this.b) != null) goto L5;
            return false;
        L5:
            if (this.a == null) goto L10;
            e.s3(this.b).a((String) this.a.get(r2));
            return false;
        L10:
            return false;
        }
    }

    public interface c {
        void a(String r1);

        void b();
    }

    public e(Context r1, List<String> r2, c r3) {
        super(r1);
        u3(r1, r2);
        this.f = r3;
    }

    public static /* synthetic */ void r3(e r0, View r1) {
        r0.v3(r1);
    }

    static /* synthetic */ c s3(e r0) {
        return r0.f;
    }

    private void u3(Context r8, List<String> r9) {
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(-1, -1);
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = w0.d(24.0f);
        setLayoutParams(r0);
        setBackgroundResource(R.drawable.bg_quick_answer_panel);
        YYTextView r1 = new YYTextView(r8);
        r1.setTextColor(-16777216);
        r1.setTextSize(18.0f);
        r1.setTypeface(Typeface.defaultFromStyle(1));
        r1.setText(x0.k(R.string.title_quick_reply));
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) r3).topMargin = w0.d(20.0f);
        r1.setId(R.id.id_quick_answer_title);
        r1.setLayoutParams(r3);
        r3.q = 0;
        r3.s = 0;
        r3.h = 0;
        com.yy.weight.e.e(r3);
        addView(r1);
        t3(r8);
        this.d = new a(this, r9, r8, r9);
        MaxHeightScrollView r2 = new MaxHeightScrollView(r8);
        r2.setMaxHeight(w0.d(270.0f));
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(-1, -2);
        r4.i = R.id.id_quick_answer_title;
        addView(r2, r4);
        LabelFlowLayout r5 = new LabelFlowLayout(r8);
        r5.setOnLabelClickListener(new b(this, r9));
        r5.setAdapter(this.d);
        r5.setPadding(0, w0.d(15.0f), 0, w0.d(24.0f));
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-1, -2);
        r10.leftMargin = w0.d(5.0f);
        com.yy.weight.e.e(r10);
        r2.addView(r5, r10);
    }

    private /* synthetic */ void v3(View r1) {
        c r2 = this.f;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void t3(Context r3) {
        RecycleImageView r0 = new RecycleImageView(r3);
        int r4 = w0.d(35.0f);
        ConstraintLayout.LayoutParams r1 = new ConstraintLayout.LayoutParams(r4, r4);
        r1.s = 0;
        r1.h = 0;
        r0.setLayoutParams(r1);
        r0.setImageResource(R.drawable.icon_quick_answer_panel_close);
        addView(r0);
        r0.setOnClickListener(new d(this));
    }
}
