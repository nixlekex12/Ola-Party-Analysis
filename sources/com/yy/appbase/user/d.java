package com.yy.appbase.user;

import android.graphics.Color;
import android.view.View;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.g;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dismiss();
        }
    }

    class b implements Runnable {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dismiss();
        }
    }

    public static void a(View r4) {
        View r0 = View.inflate(r4.getContext(), R.layout.dialog_medal_pop_tips, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(x0.k(R.string.title_medal_info_tips));
        r1.setFillColor(Color.parseColor("#000000"));
        r1.setCornerRadius(w0.d(3.0f));
        g r3 = new g(r0, r1);
        r3.r(r4, BubbleStyle.ArrowDirection.Up, w0.d(3.0f));
        u.X(new a(r3), 5000);
    }

    public static void b(View r4) {
        View r0 = View.inflate(r4.getContext(), R.layout.dialog_medal_pop_tips, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(x0.k(R.string.title_hago_official_tips));
        r1.setFillColor(Color.parseColor("#000000"));
        r1.setCornerRadius(w0.d(3.0f));
        g r3 = new g(r0, r1);
        r3.r(r4, BubbleStyle.ArrowDirection.Up, w0.d(3.0f));
        u.X(new b(r3), 5000);
    }
}
