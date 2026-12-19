package com.yy.hiyo.channel.component.bigface;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class FaceGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private Map<Long, FacePoint> h;
    private ViewGroup i;

    class a implements androidx.lifecycle.u<Map<Long, FacePoint>> {
        final /* synthetic */ FaceGamePresenter a;

        a(FaceGamePresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, FacePoint> r10) {
            if (r10 == null) goto L11;
            FaceGamePresenter.jf(this.a).clear();
            Iterator<Long> r0 = r10.keySet().iterator();
        L5:
            if (r0.hasNext() == false) goto L16;
            long r1 = r0.next().longValue();
            FacePoint r3 = r10.get(Long.valueOf(r1));
            FacePoint r4 = new FacePoint();
            if (r3.getType() != 2) goto L9;
            r4.set(((Point) r3).x - (r3.getWidth() / 2), ((Point) r3).y - (r3.getHeight() / 2));
        L10:
            r4.setWidth(r3.getWidth());
            r4.setHeight(r3.getHeight());
            FaceGamePresenter.jf(this.a).put(Long.valueOf(r1), r4);
            goto L5
        L9:
            r4.set(((Point) r3).x, ((Point) r3).y);
            goto L10
        L16:
            return;
        L11:
            FaceGamePresenter.jf(this.a).clear();
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, FacePoint> r1) {
            a(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ Map b;
        final /* synthetic */ File c;
        final /* synthetic */ d d;
        final /* synthetic */ FaceGamePresenter f;

        b(FaceGamePresenter r1, SVGAImageView r2, Map r3, File r4, d r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            FaceGamePresenter.kf(this.f, this.a, this.b, this.c, this.d);
        }
    }

    class c implements SVGAParser.b {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ d b;
        final /* synthetic */ Map c;
        final /* synthetic */ FaceGamePresenter d;

        class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r3, double r4) {
                if (r4 != 1.0d) goto L24;
                Bitmap r5 = null;
                Map r6 = this.a.c;
                if (r6 == null) goto L13;
                if (r6.size() <= 0) goto L13;
                com.yy.base.logger.m.l("BigFace", "大表情 svga   get bitmap", new Object[0]);     // Catch: Exception -> L10
                r5 = com.yy.base.memoryrecycle.b.b(this.a.a.getDrawingCache());     // Catch: Exception -> L10
            L10:
                e = move-exception;
                e.printStackTrace();
            L13:
                if (this.a.b == null) goto L19;
                boolean r7 = true;
                Object[] r1 = new Object[1];
                if (r5 != null) goto L18;
                r7 = false;
            L18:
                r1[0] = Boolean.valueOf(r7);
                com.yy.base.logger.m.l("BigFace", "大表情 bitmap 回调, bitmap=%s", r1);
                this.a.b.c(r5);
            L20:
                this.a.a.setVisibility(8);
                return;
            L19:
                com.yy.base.logger.m.l("BigFace", "大表情 faceSvgaAnimCallBack  is null", new Object[0]);
                goto L20
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                com.yy.base.logger.m.l("BigFace", "大表情 svga   onFinish", new Object[0]);
                this.a.b.b();
                this.a.a.setVisibility(8);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        c(FaceGamePresenter r1, SVGAImageView r2, d r3, Map r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r6) {
            if (this.a.m() == false) goto L5;
            this.a.I();
        L5:
            this.a.setVisibility(0);
            this.a.setDrawingCacheEnabled(true);
            this.a.setCallback(new a(this));
            SVGADynamicEntity r0 = null;
            Map r2 = this.c;
            if (r2 == null) goto L16;
            if (r2.size() <= 0) goto L16;
            r0 = new SVGADynamicEntity();
            Iterator r3 = this.c.entrySet().iterator();
        L11:
            if (r3.hasNext() == false) goto L16;
            Map.Entry r4 = (Map.Entry) r3.next();
            String r5 = (String) r4.getKey();
            Bitmap r7 = (Bitmap) r4.getValue();
            if (r7 == null) goto L11;
            r0.n(r7, r5);
        L16:
            if (r0 == null) goto L18;
            com.opensource.svgaplayer.h r8 = new com.opensource.svgaplayer.h(r6, r0);
        L19:
            this.a.setImageDrawable(r8);
            this.a.setLoops(1);
            this.a.F();
            return;
        L18:
            r8 = new com.opensource.svgaplayer.h(r6);
            goto L19
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            com.yy.base.logger.m.d("BigFace", "大表情 svga parser fail", new Object[0]);
        }
    }

    public interface d {
        void a();

        void b();

        void c(Bitmap r1);
    }

    public FaceGamePresenter() {
        this.h = new HashMap();
    }

    static /* synthetic */ Map jf(FaceGamePresenter r0) {
        return r0.h;
    }

    static /* synthetic */ void kf(FaceGamePresenter r0, SVGAImageView r1, Map r2, File r3, d r4) {
        r0.sf(r1, r2, r3, r4);
    }

    private ViewGroup mf() {
        if (this.i != null) goto L6;
        this.i = (ViewGroup) bf().o().findViewById(R.id.gameContainerHolder);
    L6:
        return this.i;
    }

    private int nf() {
        int[] r0 = new int[2];
        if (mf() == null) goto L6;
        mf().getLocationOnScreen(r0);
        return r0[1];
    L6:
        return 0;
    }

    private void rf(SVGAImageView r8, Map<String, Bitmap> r9, File r10, d r11) {
        com.yy.base.taskexecutor.u.q(new b(this, r8, r9, r10, r11));
    }

    private void sf(SVGAImageView r12, Map<String, Bitmap> r13, File r14, d r15) {
        if (com.yy.base.logger.m.o() == true) goto L5;
        com.yy.base.logger.m.l("BigFace", "大表情 进入加载 svag 的方法", new Object[0]);
    L5:
        SVGAParser r4 = new SVGAParser(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        if (r14.exists() == true) goto L18;
        com.yy.base.logger.m.l("BigFace", "大表情 svga 文件不存在", new Object[0]);
    L12:
        FileInputStream r5 = null;
    L13:
        if (r5 != null) goto L16;
        com.yy.base.logger.m.l("BigFace", "大表情 svga  的 inputstream is null", new Object[0]);
        return;
    L16:
        r4.M(r12);
        r4.q(r5, r14.getName(), new c(this, r12, r15, r13), true, null, r14.getName());
        return;
    L18:
        r5 = new FileInputStream(r14);     // Catch: FileNotFoundException -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.l("BigFace", "大表情 svga 解析 inputStream 出错", new Object[0]);
        e.printStackTrace();
        goto L12
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
    }

    public void lf(long r3, boolean r5, Map<String, Bitmap> r6, File r7, d r8) {
        if (this.h.containsKey(Long.valueOf(r3)) == false) goto L5;
        tf(r3, r5, r6, r7, r8);
        return;
    L5:
        if (r8 == null) goto L9;
        r8.a();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i = null;
    }

    public void pf(com.yy.hiyo.channel.cbase.tools.h r3) {
        r3.e5().j(mo770getLifeCycleOwner(), new a(this));
    }

    public void qf(SVGAImageView r1, int r2, int r3) {
        r1.setTranslationX(r2);
        r1.setTranslationY(r3);
    }

    public void tf(long r6, boolean r8, Map<String, Bitmap> r9, File r10, d r11) {
        FacePoint r12 = this.h.get(Long.valueOf(r6));
        if (r12 != null) goto L6;
        com.yy.base.logger.m.d("BigFace", "point=null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.o();
        YYSvgaImageView r0 = new YYSvgaImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        int r1 = getChannel().R2().yf().getMode();
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).isPlaying() == true) goto L9;
    L24:
        RelativeLayout r2 = null;
        if (bf() == null) goto L27;
        r2 = (RelativeLayout) bf().o().findViewById(R.id.faceContainer);
    L27:
        if (r2 == null) goto L36;
        SVGAImageView r3 = (SVGAImageView) r2.findViewById((int) r6);
        if (r3 == null) goto L31;
        r3.I();
        r2.removeView(r3);
    L31:
        r0.setLayoutParams(new RelativeLayout.LayoutParams(r12.getWidth(), r12.getHeight()));
        r2.addView(r0);
        if (e0.i() == false) goto L34;
        float r4 = ((Point) r12).x + (r12.getWidth() / 2.0f);
    L35:
        r0.setX(r4);
        r0.setY(((Point) r12).y - (r12.getHeight() / 2.0f));
        goto L36
    L34:
        r4 = ((Point) r12).x - (r12.getWidth() / 2.0f);
    L36:
        r0.setId((int) r6);
        rf(r0, r9, r10, r11);
        return;
    L9:
        if (r1 == 100) goto L24;
        if (r1 == 300) goto L24;
        if (r1 == 102) goto L24;
        if (mf() == null) goto L36;
        SVGAImageView r5 = (SVGAImageView) mf().findViewById((int) r6);
        if (r5 == null) goto L19;
        r5.I();
        mf().removeView(r5);
    L19:
        r0.setLayoutParams(new FrameLayout.LayoutParams(r12.getWidth(), r12.getHeight()));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).n0();
        if (com.yy.framework.core.ui.t.u() == false) goto L22;
        int r7 = ((Point) r12).y;
        int r13 = nf() - SystemUtils.m(com.yy.base.g.b);
    L23:
        qf(r0, ((Point) r12).x - (r12.getWidth() / 2), (r7 - r13) - (r12.getHeight() / 2));
        mf().addView(r0);
        goto L36
    L22:
        r7 = ((Point) r12).y;
        r13 = nf();
        goto L23
    }
}
