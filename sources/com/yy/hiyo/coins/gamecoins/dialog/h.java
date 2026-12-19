package com.yy.hiyo.coins.gamecoins.dialog;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public class h implements com.yy.framework.core.ui.dialog.frame.f {
    private int a;
    private String b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private SVGAImageView g;
    private l0 h;
    private com.yy.framework.core.ui.svga.a i;
    private com.opensource.svgaplayer.e j;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ h b;

        a(h r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (h.a(this.b) == null) goto L6;
            h.b(this.b).I();
            h.a(this.b).onOk();
            return;
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.featurelog.d.a("FTGameCoins", "GetAwardDialog play svga failed: %s", new Object[]{r3});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            com.yy.base.featurelog.d.b("FTGameCoins", "GetAwardDialog mISvgaLoadCallback onFinished %s %s %s %s", new Object[]{Double.valueOf(r4.B().a()), Double.valueOf(r4.B().b()), Double.valueOf(r4.B().c()), Double.valueOf(r4.B().d())});
            h.b(this.a).A();
        }
    }

    class c implements com.opensource.svgaplayer.e {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r3, double r4) {
            if (r4 < 0.5199999809265137d) goto L6;
            com.yy.base.featurelog.d.b("FTGameCoins", "GetAwardDialog onStep >= PLAY_RATIO", new Object[0]);
            h.b(this.a).I();
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public h(int r2, String r3, l0 r4) {
        this.i = new b(this);
        this.j = new c(this);
        this.a = r2;
        this.b = r3;
        this.h = r4;
    }

    static /* synthetic */ l0 a(h r0) {
        return r0.h;
    }

    static /* synthetic */ SVGAImageView b(h r0) {
        return r0.g;
    }

    private void c() {
        this.g.setCallback(this.j);
        com.yy.framework.core.ui.svga.i.l(this.g, "home_page_award_gold_coins.svga", this.i);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.I;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        Window r0 = r4.getWindow();
        r4.setCanceledOnTouchOutside(false);
        r4.setCancelable(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_coins_get_award_dialog);
        this.c = (YYTextView) r0.findViewById(R.id.tv_award_count);
        this.d = (YYTextView) r0.findViewById(R.id.tv_ratio);
        this.f = (YYTextView) r0.findViewById(R.id.tv_ok);
        this.g = (SVGAImageView) r0.findViewById(R.id.iv_award_svg);
        this.c.setText("+" + this.a);
        this.d.setText(this.b);
        this.f.setOnClickListener(new a(this, r4));
        c();
    }
}
