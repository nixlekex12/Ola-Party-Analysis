package com.yy.hiyo.mixmodule.discover.ui.viewholder;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;

/* JADX INFO: loaded from: classes8.dex */
public class e extends b {
    public View d;
    public FrameLayout f;
    public RecycleImageView g;
    public TextView h;
    public TextView i;
    public YYTextView j;
    public com.yy.hiyo.mixmodule.discover.bean.a k;
    private com.yy.hiyo.mixmodule.discover.f l;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (e.w(this.a) == null) goto L6;
            e.w(this.a).a(this.a.k);
            return;
        }
    }

    public e(View r2) {
        super(r2);
        this.d = r2;
        this.f = (FrameLayout) r2.findViewById(R.id.discover_head_ll);
        this.g = (RecycleImageView) r2.findViewById(R.id.discover_head);
        this.h = (TextView) r2.findViewById(R.id.discover_name);
        this.i = (TextView) r2.findViewById(R.id.discover_distance);
        this.j = (YYTextView) r2.findViewById(R.id.discover_tag);
        r2.setOnClickListener(new a(this));
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.discover.f w(e r0) {
        return r0.l;
    }

    private String y(float r8) {
        if (r8 < 1.0f) goto L7;
        return p1.p("%.2f km", new Object[]{Float.valueOf(r8)});
    L7:
        if (r8 >= 0.01d) goto L11;
        return "<10m";
    L11:
        return p1.p("%d m", new Object[]{Integer.valueOf((int) (r8 * 1000.0f))});
    }

    @Override // com.yy.hiyo.mixmodule.discover.ui.viewholder.b
    public void s(com.yy.hiyo.mixmodule.discover.bean.a r1) {
        super.s(r1);
        x((com.yy.hiyo.mixmodule.discover.bean.e) r1);
    }

    @Override // com.yy.hiyo.mixmodule.discover.ui.viewholder.b
    public void v(com.yy.hiyo.mixmodule.discover.f r1) {
        super.v(r1);
        this.l = r1;
    }

    public void x(com.yy.hiyo.mixmodule.discover.bean.e r6) {
        this.k = r6;
        com.yy.base.imageloader.g.R(this.g, r6.d() + x1.s(75), com.yy.appbase.ui.utils.b.a(r6.f()));
        this.h.setText(r6.e());
        if (r6.g() != 1) goto L7;
        this.j.setVisibility(0);
        this.j.setText(x0.k(R.string.friend));
        this.j.setBackgroundResource(R.drawable.tag_facebook);
    L5:
        this.i.setVisibility(4);
        return;
    L7:
        if (r6.g() != 2) goto L10;
        this.i.setVisibility(0);
        this.i.setText(y(r6.c()));
        this.j.setVisibility(8);
        return;
    L10:
        if (r6.g() != 4) goto L12;
        this.j.setVisibility(8);
        goto L5
    L12:
        this.j.setVisibility(0);
        this.j.setBackgroundResource(R.drawable.tag_game_master);
        this.j.setText(x0.k(R.string.game_master));
        goto L5
    }
}
