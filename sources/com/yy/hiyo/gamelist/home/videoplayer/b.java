package com.yy.hiyo.gamelist.home.videoplayer;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.e;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;

/* JADX INFO: loaded from: classes8.dex */
public class b extends YYRelativeLayout implements View.OnClickListener {
    private RecycleImageView a;
    private SVGAImageView b;
    private RecycleImageView c;
    private YYTextView d;
    private SingleItemData f;
    private com.yy.hiyo.gamelist.home.videoplayer.c g;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (b.S(this.a) == null) goto L6;
            b.S(this.a).close();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.videoplayer.b$b, reason: collision with other inner class name */
    class C1934b implements e {
        final /* synthetic */ b a;

        C1934b(b r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            b.T(this.a).G(1, false);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            m.l("GameReservationView", "onFailed Exception=%s", new Object[]{r3});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            m.l("GameReservationView", "onFinished", new Object[0]);
            b.T(this.a).A();
        }
    }

    public b(Context r1, com.yy.hiyo.gamelist.home.videoplayer.c r2) {
        super(r1);
        initView();
        U();
        this.g = r2;
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.videoplayer.c S(b r0) {
        return r0.g;
    }

    static /* synthetic */ SVGAImageView T(b r0) {
        return r0.b;
    }

    private void U() {
        this.a.setOnClickListener(this);
        this.d.setOnClickListener(this);
    }

    private void V(String r2) {
        g.Q(this.c, r2);
    }

    private void W(String r3) {
        i.l(this.b, r3, new c(this));
    }

    private void initView() {
        View.inflate(getContext(), R.layout.new_home_video_play_layout, this);
        this.a = (RecycleImageView) findViewById(R.id.close_icon);
        this.b = (SVGAImageView) findViewById(R.id.svga_player);
        this.c = (RecycleImageView) findViewById(R.id.img_player);
        this.d = (YYTextView) findViewById(R.id.reservation_tv);
        this.a.setOnClickListener(new a(this));
        this.b.setCallback(new C1934b(this));
    }

    public void X(SingleItemData r2) {
        if (r2.reserved == false) goto L5;
        this.d.setText(x0.k(R.string.short_tips_reserved));
        YYTextView r3 = this.d;
        int r0 = R.drawable.bg_clolor_cccccc_3dp;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.d.setText(x0.k(R.string.short_tips_reservation));
        r3 = this.d;
        r0 = R.drawable.bg_clolor_ffb500_3dp;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.close_icon) goto L8;
        com.yy.hiyo.gamelist.home.videoplayer.c r4 = this.g;
        if (r4 == null) goto L13;
        r4.close();
        return;
    L13:
        return;
    L8:
        if (r3 != R.id.reservation_tv) goto L15;
        com.yy.hiyo.gamelist.home.videoplayer.c r5 = this.g;
        if (r5 == null) goto L16;
        r5.jn();
        return;
    L16:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SVGAImageView r0 = this.b;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    public void setSingleItemData(SingleItemData r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.f = r5;
        X(r5);
        int r0 = r5.type;
        if (r0 != 1) goto L7;
    L13:
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        V(r5.videoUrl);
        return;
    L7:
        if (r0 == 4) goto L13;
        if (r0 != 2) goto L12;
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        W(r5.videoUrl);
        return;
    L12:
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }
}
