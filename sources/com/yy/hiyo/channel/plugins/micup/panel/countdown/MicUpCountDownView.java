package com.yy.hiyo.channel.plugins.micup.panel.countdown;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.hiyo.dyres.api.DyResLoader;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpCountDownView extends YYFrameLayout implements f {
    private SVGAImageView a;

    class a extends g {
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.panel.countdown.a a;
        final /* synthetic */ MicUpCountDownView b;

        a(MicUpCountDownView r1, com.yy.hiyo.channel.plugins.micup.panel.countdown.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            com.yy.hiyo.channel.plugins.micup.panel.countdown.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.t();
            return;
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.panel.countdown.a a;
        final /* synthetic */ MicUpCountDownView b;

        b(MicUpCountDownView r1, com.yy.hiyo.channel.plugins.micup.panel.countdown.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(com.yy.hiyo.channel.plugins.micup.panel.countdown.a r0) {
            b(r0);
        }

        private static /* synthetic */ void b(com.yy.hiyo.channel.plugins.micup.panel.countdown.a r0) {
            if (r0 == null) goto L5;
            r0.t();
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            m.c("MicUpCountDownView", "load svga failed: %s", r4, new Object[0]);
            final com.yy.hiyo.channel.plugins.micup.panel.countdown.a r5 = this.a;
            u.X(new com.yy.hiyo.channel.plugins.micup.panel.countdown.b(r5), 3000);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            MicUpCountDownView.gc(this.b).A();
        }
    }

    public MicUpCountDownView(Context r1) {
        super(r1);
        createView(r1);
    }

    public MicUpCountDownView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public MicUpCountDownView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(Context r4) {
        YYSvgaImageView r0 = new YYSvgaImageView(r4);
        this.a = r0;
        r0.setLoops(1);
        this.a.setFillMode(SVGAImageView.FillMode.Forward);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(w0.d(140.0f), w0.d(122.0f), 17);
        addView(this.a, r5);
    }

    static /* synthetic */ SVGAImageView gc(MicUpCountDownView r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @UiThread
    public void hc(@Nullable com.yy.hiyo.channel.plugins.micup.panel.countdown.a r5) {
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setCallback(new a(this, r5));
        DyResLoader.a.k(this.a, com.yy.hiyo.channel.plugins.micup.a.d, new b(this, r5));
        return;
    }

    @UiThread
    public void jc() {
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }
}
