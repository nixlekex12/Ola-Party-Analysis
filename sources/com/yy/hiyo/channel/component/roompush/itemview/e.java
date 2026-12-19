package com.yy.hiyo.channel.component.roompush.itemview;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class e extends YYLinearLayout implements View.OnClickListener {
    private Context a;
    private RecycleImageView b;
    private SVGAImageView c;
    private CircleImageView d;
    private YYTextView f;
    private YYTextView g;
    private RecycleImageView h;
    private YYTextView i;
    private com.yy.hiyo.channel.component.roompush.bean.b j;
    private CircleImageView k;
    private CircleImageView l;
    private CircleImageView m;
    private com.yy.hiyo.channel.component.roompush.callback.a n;
    private List<CircleImageView> o;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            e.r(this.a).A();
            if (e.s(this.a) == null) goto L6;
            e.s(this.a).setVisibility(8);
            return;
        }
    }

    class b implements t {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ e b;

        b(e r1, RecycleImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r4) {
            if (r.f(r4) == false) goto L5;
            return;
        L5:
            UserInfoKS r5 = r4.get(0);
            g.R(this.a, r5.avatar + x1.s(20), com.yy.appbase.ui.utils.b.a(r5.sex));
        }
    }

    public e(Context r2, com.yy.hiyo.channel.component.roompush.bean.b r3, com.yy.hiyo.channel.component.roompush.callback.a r4) {
        super(r2);
        this.o = new ArrayList();
        this.a = r2;
        this.j = r3;
        this.n = r4;
        u();
    }

    static /* synthetic */ SVGAImageView r(e r0) {
        return r0.c;
    }

    static /* synthetic */ RecycleImageView s(e r0) {
        return r0.b;
    }

    private void u() {
        View.inflate(this.a, R.layout.layout_roompush_type_gift_channel, this);
        this.d = (CircleImageView) findViewById(R.id.iv_sender);
        this.f = (YYTextView) findViewById(R.id.tv_sender);
        this.k = (CircleImageView) findViewById(R.id.header_receiver);
        this.l = (CircleImageView) findViewById(R.id.header_receiver2);
        this.m = (CircleImageView) findViewById(R.id.header_receiver3);
        this.g = (YYTextView) findViewById(R.id.tv_receiver);
        this.h = (RecycleImageView) findViewById(R.id.iv_gift);
        this.i = (YYTextView) findViewById(R.id.tv_count);
        this.o.add(this.k);
        this.o.add(this.l);
        this.o.add(this.m);
        findViewById(R.id.root).setOnClickListener(this);
        A();
    }

    private void z(long r5, RecycleImageView r7) {
        if (r5 > 0) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d() != null) goto L7;
        return;
    L7:
        if (ServiceManagerProxy.d().U(g0.class) == null) goto L13;
        ((g0) ServiceManagerProxy.d().U(g0.class)).EB(r5, new b(this, r7));
        return;
    }

    public void A() {
        this.b = (RecycleImageView) findViewById(R.id.iv_bg);
        this.c = (SVGAImageView) findViewById(R.id.svga_bg);
        com.yy.hiyo.channel.component.roompush.bean.b r0 = this.j;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.h() != 2) goto L10;
        SVGAImageView r1 = this.c;
        if (r1 == null) goto L13;
        i.l(r1, this.j.g(), new a(this));
    L13:
        z(this.j.A().longValue(), this.d);
        g.Q(this.h, this.j.r() + x1.s(30));
        if (this.j.z() != null) goto L16;
    L23:
        this.f.setText(this.j.w());
        String r2 = this.j.y();
        if (this.j.z() != null) goto L26;
    L28:
        this.g.setText(r2);
        this.i.setText("x" + String.valueOf(this.j.q()));
        return;
    L26:
        if (this.j.z().size() <= 1) goto L28;
        r2 = x0.k(R.string.tips_recv_all);
        goto L28
    L16:
        if (this.j.z().size() <= 0) goto L23;
        int r3 = 0;
    L19:
        if (r3 >= this.j.z().size()) goto L23;
        long r4 = this.j.z().get(r3).longValue();
        if (r3 >= this.o.size()) goto L23;
        z(r4, this.o.get(r3));
        this.o.get(r3).setVisibility(0);
        r3 = r3 + 1;
        goto L19
    L10:
        RecycleImageView r5 = this.b;
        if (r5 == null) goto L13;
        r5.setVisibility(0);
        g.Q(this.b, this.j.g() + x1.s(320));
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.root) goto L8;
        com.yy.hiyo.channel.component.roompush.callback.a r3 = this.n;
        if (r3 == null) goto L9;
        r3.j2(this.j);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = null;
    }
}
