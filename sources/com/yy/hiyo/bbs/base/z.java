package com.yy.hiyo.bbs.base;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes6.dex */
public class z {

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ View c;

        a(View r1, int r2, View r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect r0 = new Rect();
            this.a.getHitRect(r0);
            int r1 = r0.top;
            int r2 = this.b;
            r0.top = r1 - r2;
            r0.bottom += r2;
            r0.left -= r2;
            r0.right += r2;
            this.c.setTouchDelegate(new TouchDelegate(r0, this.a));
        }
    }

    public static void a(boolean r4, TextView r5) {
        if (r4 == false) goto L4;
        int r0 = R.drawable.icon_reply_like_press;
    L5:
        Drawable r1 = x0.e(r0);
        r1.setBounds(0, 0, w0.d(20.0f), w0.d(20.0f));
        r5.setCompoundDrawables(r1, null, null, null);
        if (r4 == false) goto L8;
        String r6 = "#ffc102";
    L9:
        r5.setTextColor(Color.parseColor(r6));
        return;
    L8:
        r6 = "#999999";
        goto L9
    L4:
        r0 = R.drawable.icon_reply_normal;
        goto L5
    }

    public static void b(View r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        View r0 = (View) r2.getParent();
        if (r0 != null) goto L7;
        return;
    L7:
        r0.post(new a(r2, r3, r0));
    }
}
