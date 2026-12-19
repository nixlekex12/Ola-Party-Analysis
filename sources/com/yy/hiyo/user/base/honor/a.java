package com.yy.hiyo.user.base.honor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.bubble.g;

/* JADX INFO: loaded from: classes9.dex */
public class a extends PopupWindow implements PopupWindow.OnDismissListener {
    private g a;
    private Context b;

    /* JADX INFO: renamed from: com.yy.hiyo.user.base.honor.a$a, reason: collision with other inner class name */
    class ViewOnTouchListenerC2389a implements View.OnTouchListener {
        final /* synthetic */ a a;

        ViewOnTouchListenerC2389a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r4, MotionEvent r5) {
            if (r5.getY() >= 0.0f) goto L5;
        L7:
            a.a(this.a).dismiss();
            return false;
        L5:
            if (r5.getY() > r4.getMeasuredHeight()) goto L7;
            return false;
        }
    }

    public a(Context r1) {
        this.b = r1;
    }

    static /* synthetic */ g a(a r0) {
        return r0.a;
    }

    private void b() {
        this.a.setTouchInterceptor(new ViewOnTouchListenerC2389a(this));
    }

    public void c(View r2, String r3, String r4) {
        d(r2, r3, r4, false);
    }

    public void d(View r6, String r7, String r8, boolean r9) {
        View r0 = LayoutInflater.from(this.b).inflate(R.layout.popup_honor_intro, null, false);
        BubbleLinearLayout r1 = (BubbleLinearLayout) r0.findViewById(R.id.ll_honor);
        r1.setFillColor(this.b.getResources().getColor(R.color.honor_pop_color));
        r1.setCornerRadius(w0.d(3.0f));
        this.a = new g(r0, r1);
        TextView r2 = (TextView) r0.findViewById(R.id.tv_intro);
        TextView r3 = (TextView) r0.findViewById(R.id.tv_honor_desc);
        FontUtils.FontType r4 = FontUtils.FontType.DINMittelschriftAlternate;
        r2.setTypeface(FontUtils.b(r4));
        r3.setTypeface(FontUtils.b(r4));
        setOnDismissListener(this);
        r2.setText(r7);
        r3.setText(r8);
        RelativePos r10 = new RelativePos(0, 0);
        this.a.k(PkNationPresenter.MAX_OVER_TIME);
        int[] r5 = new int[2];
        r6.getLocationOnScreen(r5);
        if ((a1.f().e() - r5[1]) >= 300) goto L5;
        r10.i(1);
        this.a.s(r6, r10, 0, 0);
    L6:
        if (r9 == false) goto L9;
        b();
        return;
    L9:
        return;
    L5:
        r10.i(2);
        this.a.s(r6, r10, 0, 10);
        goto L6
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
    }

    @Override // android.widget.PopupWindow
    public void setTouchInterceptor(View.OnTouchListener r1) {
        super.setTouchInterceptor(r1);
    }
}
