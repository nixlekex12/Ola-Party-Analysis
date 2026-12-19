package com.yy.hiyo.wallet.gold.goldpresent;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public class GoldPresentDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private Context a;
    private YYTextView b;
    private YYTextView c;
    private YYTextView d;
    private YYImageView f;
    private YYImageView g;
    private long h;
    private int i;
    private c j;
    private long k;
    private ConstraintLayout l;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PresentType {
    }

    class a implements View.OnClickListener {
        final /* synthetic */ GoldPresentDialog a;

        a(GoldPresentDialog r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            GoldPresentDialog.s(this.a).e(GoldPresentDialog.p(this.a), GoldPresentDialog.r(this.a));
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ GoldPresentDialog a;

        b(GoldPresentDialog r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            GoldPresentDialog.s(this.a).e(GoldPresentDialog.p(this.a), GoldPresentDialog.r(this.a));
        }
    }

    public GoldPresentDialog(@NonNull Context r2, int r3, com.yy.hiyo.wallet.gold.goldpresent.b r4) {
        super(r2, R.style.normal_yydialog);
        this.a = r2;
        this.i = r3;
        F(r4);
        B();
    }

    private void B() {
        createView();
        C();
    }

    private void C() {
        if (this.i != 1) goto L5;
        this.b.setText(R.string.title_give_coin_dialog);
        YYTextView r0 = this.c;
        int r1 = R.string.summary_give_coin_dialog;
    L6:
        r0.setText(r1);
        return;
    L5:
        this.b.setText(R.string.title_join_coin_dialog);
        r0 = this.c;
        r1 = R.string.summary_join_coin_dialog;
        goto L6
    }

    private void createView() {
        this.l = (ConstraintLayout) View.inflate(this.a, R.layout.dialog_gold_presentation_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-2, -2);
        setContentView(this.l, r0);
        this.b = (YYTextView) this.l.findViewById(R.id.tv_title);
        this.c = (YYTextView) this.l.findViewById(R.id.tv_description);
        this.d = (YYTextView) this.l.findViewById(R.id.tv_gold_count);
        this.f = (YYImageView) this.l.findViewById(R.id.iv_close);
        this.g = (YYImageView) this.l.findViewById(R.id.iv_star_box);
        ((YYButton) this.l.findViewById(R.id.btn_get)).setOnClickListener(new a(this));
        this.f.setOnClickListener(new b(this));
    }

    static /* synthetic */ int p(GoldPresentDialog r0) {
        return r0.i;
    }

    static /* synthetic */ long r(GoldPresentDialog r2) {
        return r2.k;
    }

    static /* synthetic */ c s(GoldPresentDialog r0) {
        return r0.j;
    }

    public void D(long r4) {
        this.h = r4;
        this.d.setText("+" + r4);
    }

    public void E(long r1) {
        this.k = r1;
    }

    public void F(com.yy.hiyo.wallet.gold.goldpresent.b r2) {
        if ((r2 instanceof c) == false) goto L6;
        this.j = (c) r2;
        return;
    }

    public void H(int r1) {
        this.i = r1;
        C();
    }

    public int[] v() {
        int[] r0 = new int[2];
        this.g.getLocationOnScreen(r0);
        return r0;
    }

    public long z() {
        return this.h;
    }
}
