package com.yy.hiyo.channel.plugins.radio.audioeffect;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public class c extends YYRelativeLayout {
    private YYTextView a;
    private SVGAImageView b;
    private CircleImageView c;
    private View d;
    private boolean f;
    private com.yy.hiyo.channel.plugins.radio.audioeffect.a g;
    private RadioSoundRawPlayer h;
    private String i;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            if (c.T(this.a) == false) goto L9;
            c.U(this.a).A();
            return;
        }
    }

    public c(Context r1, com.yy.hiyo.channel.plugins.radio.audioeffect.a r2, RadioSoundRawPlayer r3, String r4) {
        super(r1);
        this.i = r4;
        this.g = r2;
        this.h = r3;
        init();
    }

    public static /* synthetic */ void S(c r0, View r1) {
        r0.V(r1);
    }

    static /* synthetic */ boolean T(c r0) {
        return r0.f;
    }

    static /* synthetic */ SVGAImageView U(c r0) {
        return r0.b;
    }

    private /* synthetic */ void V(View r1) {
        if (this.f == false) goto L5;
        this.h.m();
        W();
        return;
    L5:
        X();
    }

    private void X() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        RadioSoundRawPlayer r0 = this.h;
        com.yy.hiyo.channel.plugins.radio.audioeffect.a r1 = this.g;
        r0.l(r1.c, r1.d);
        this.d.setVisibility(0);
        this.b.setVisibility(0);
        if (this.b.m() == true) goto L8;
        DyResLoader.a.k(this.b, com.yy.hiyo.channel.plugins.radio.a.b, new a(this));
    L8:
        m.l("RadioSoundItem", "sound click channelId " + this.i + "---soundId : " + this.g.c, new Object[0]);
        f.a.Z(this.i, this.g.c);
    }

    private void init() {
        this.f = false;
        View.inflate(getContext(), R.layout.layout_channel_radio_sound_item, this);
        this.c = (CircleImageView) findViewById(R.id.lcrsi_image);
        this.a = (YYTextView) findViewById(R.id.lcrsi_name);
        this.b = (SVGAImageView) findViewById(R.id.lcrsi_anim);
        this.d = findViewById(R.id.lcrsi_cover);
        this.a.setText(this.g.a);
        this.c.setImageResource(this.g.b);
        setOnClickListener(new b(this));
    }

    public void W() {
        if (this.f == true) goto L5;
        return;
    L5:
        this.f = false;
        this.b.I();
        this.b.setVisibility(8);
        this.d.setVisibility(8);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        W();
    }

    public void setIamgeSize(int r2) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        r0.width = r2;
        r0.height = r2;
        this.c.setLayoutParams(r0);
    }

    public void setTextColor(int r2) {
        this.a.setTextColor(r2);
    }
}
