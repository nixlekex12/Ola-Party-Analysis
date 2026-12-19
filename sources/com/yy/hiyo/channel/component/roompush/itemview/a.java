package com.yy.hiyo.channel.component.roompush.itemview;

import android.content.Context;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.svga.i;

/* JADX INFO: loaded from: classes6.dex */
public class a extends YYLinearLayout {
    private RecycleImageView a;
    private SVGAImageView b;
    private com.yy.hiyo.channel.component.roompush.bean.b c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.roompush.itemview.a$a, reason: collision with other inner class name */
    class C1345a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        C1345a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            a.r(this.a).A();
            if (a.s(this.a) == null) goto L6;
            a.s(this.a).setVisibility(8);
            return;
        }
    }

    public a(Context r1, com.yy.hiyo.channel.component.roompush.bean.b r2) {
        super(r1);
        this.c = r2;
    }

    static /* synthetic */ SVGAImageView r(a r0) {
        return r0.b;
    }

    static /* synthetic */ RecycleImageView s(a r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void u() {
        this.a = (RecycleImageView) findViewById(R.id.iv_bg);
        this.b = (SVGAImageView) findViewById(R.id.svga_bg);
        if (this.c != null) goto L5;
        return;
    L5:
        this.a.setBackgroundResource(R.drawable.roompush_type1_bg);
        if (p1.E(this.c.f()) == true) goto L11;
        SVGAImageView r0 = this.b;
        if (r0 == null) goto L16;
        i.l(r0, this.c.f(), new C1345a(this));
        return;
    L16:
        return;
    L11:
        if (p1.E(this.c.g()) == true) goto L18;
        RecycleImageView r1 = this.a;
        if (r1 == null) goto L19;
        r1.setVisibility(0);
        g.Q(this.a, this.c.g());
        return;
    L19:
        return;
    }
}
