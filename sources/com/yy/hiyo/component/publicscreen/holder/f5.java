package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.component.bigface.FaceGamePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.model.NewUserTagData;
import com.yy.hiyo.component.publicscreen.widge.EmojiTagText;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class f5 extends com.yy.hiyo.component.publicscreen.holder.e<BigFaceMsg> {
    private static final e B = null;

    @Nullable
    private EmojiTagText A;
    private SVGAImageView s;
    private RecycleImageView t;
    private YYTextView u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private View[] z;

    class a implements com.yy.hiyo.channel.base.callback.bigface.b {
        final /* synthetic */ BigFaceMsg a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ Map c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean e;
        final /* synthetic */ f5 f;

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.f5$a$a, reason: collision with other inner class name */
        class RunnableC1789a implements Runnable {
            final /* synthetic */ HashMap a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.f5$a$a$a, reason: collision with other inner class name */
            class RunnableC1790a implements Runnable {
                final /* synthetic */ Map a;
                final /* synthetic */ File b;
                final /* synthetic */ RunnableC1789a c;

                /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.f5$a$a$a$a, reason: collision with other inner class name */
                class C1791a implements FaceGamePresenter.d {
                    final /* synthetic */ RunnableC1790a a;

                    C1791a(RunnableC1790a r1) {
                        this.a = r1;
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void a() {
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void b() {
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void c(Bitmap r4) {
                        Object[] r0 = new Object[2];
                        boolean r2 = false;
                        r0[0] = this.a.c.b.a.getFaceId();
                        if (r4 == null) goto L5;
                        r2 = true;
                    L5:
                        r0[1] = Boolean.valueOf(r2);
                        com.yy.base.logger.m.l("RandomEmojiHolder", "onSvgaAnimFinish id:%s, bm:%b", r0);
                        e.a(f5.o0(), this.a.c.b.a.getCseq()).b = r4;
                    }
                }

                RunnableC1790a(RunnableC1789a r1, Map r2, File r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    f5 r1 = this.c.b.f;
                    SVGAImageView r2 = f5.n0(r1);
                    Map r3 = this.a;
                    File r4 = this.b;
                    a r0 = this.c.b;
                    BigFaceMsg r5 = r0.a;
                    Map r6 = r0.c;
                    if (r0.d == true) goto L5;
                L8:
                    boolean r7 = true;
                L9:
                    f5.r0(r1, r2, r3, r4, r5, r6, r7, new C1791a(this));
                    return;
                L5:
                    if (r0.e == false) goto L8;
                    r7 = false;
                    goto L9
                }
            }

            RunnableC1789a(a r1, HashMap r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap r0 = new HashMap();
                File r1 = null;
                int r2 = 0;
            L4:
                if (r2 >= this.b.b.size()) goto L12;
                String r3 = (String) this.b.b.get(r2);
                String r4 = (String) this.a.get(r3);
                if (r3.endsWith(".svga") == true) goto L9;
                r0.put(r3, com.yy.base.utils.x1.d(r4));
            L11:
                r2 = r2 + 1;
                goto L4
            L9:
                if (com.yy.base.utils.p1.G(r4) == false) goto L11;
                r1 = new File(r4);
                goto L11
            L12:
                com.yy.base.taskexecutor.u.W(new RunnableC1790a(this, r0, r1));
            }
        }

        a(f5 r1, BigFaceMsg r2, ArrayList r3, Map r4, boolean r5, boolean r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void b(HashMap<String, String> r6) {
            if (f5.l0(this.f) == false) goto L6;
            com.yy.base.logger.m.d("RandomEmojiHolder", "parseResultAndShow destroyed id:%s", new Object[]{this.a.getFaceId()});
            return;
        L6:
            BigFaceMsg r0 = (BigFaceMsg) this.f.E();
            BigFaceMsg r4 = this.a;
            if (r0 == r4) goto L10;
            com.yy.base.logger.m.d("RandomEmojiHolder", "msg change!!! id:%s", new Object[]{r4.getFaceId()});
            return;
        L10:
            com.yy.base.taskexecutor.u.q(new RunnableC1789a(this, r6));
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void onError(int r3, String r4) {
            com.yy.base.logger.m.d("RandomEmojiHolder", "getResPath error!!! type:%d, info:%s", new Object[]{Integer.valueOf(r3), r4});
        }
    }

    class b implements Runnable {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ Map b;
        final /* synthetic */ File c;
        final /* synthetic */ BigFaceMsg d;
        final /* synthetic */ Map f;
        final /* synthetic */ boolean g;
        final /* synthetic */ FaceGamePresenter.d h;
        final /* synthetic */ f5 i;

        b(f5 r1, SVGAImageView r2, Map r3, File r4, BigFaceMsg r5, Map r6, boolean r7, FaceGamePresenter.d r8) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            f5.s0(this.i, this.a, this.b, this.c, this.d, this.f, this.g, this.h);
        }
    }

    class c implements SVGAParser.b {
        final /* synthetic */ BigFaceMsg a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ FaceGamePresenter.d c;
        final /* synthetic */ boolean d;
        final /* synthetic */ Map e;
        final /* synthetic */ Map f;
        final /* synthetic */ f5 g;

        class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r3, double r4) {
                if (r4 == 1.0d) goto L5;
                return;
            L5:
                if (this.a.d == false) goto L8;
                com.yy.base.logger.m.l("RandomEmojiHolder", "animationNotStop", new Object[0]);
                return;
            L8:
                com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga onStep", new Object[0]);
                Bitmap r5 = null;
                Map r0 = this.a.e;
                if (r0 == null) goto L17;
                if (r0.size() <= 0) goto L17;
                com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga get bitmap", new Object[0]);     // Catch: Exception -> L14
                r5 = com.yy.base.memoryrecycle.b.b(this.a.b.getDrawingCache());     // Catch: Exception -> L14
            L14:
                e = move-exception;
                e.printStackTrace();
            L17:
                if (this.a.c == null) goto L23;
                boolean r1 = true;
                Object[] r2 = new Object[1];
                if (r5 != null) goto L22;
                r1 = false;
            L22:
                r2[0] = Boolean.valueOf(r1);
                com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 bitmap  回调, bitmap=%s", r2);
                this.a.c.c(r5);
                com.yy.base.imageloader.g.U(f5.t0(this.a.g), "", new BitmapDrawable(f5.t0(this.a.g).getResources(), r5));
                f5.t0(this.a.g).setVisibility(0);
            L24:
                this.a.b.setVisibility(8);
                return;
            L23:
                com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 faceSvgaAnimCallBack  is null", new Object[0]);
                goto L24
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga   onFinish", new Object[0]);
                this.a.c.b();
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        c(f5 r1, BigFaceMsg r2, SVGAImageView r3, FaceGamePresenter.d r4, boolean r5, Map r6, Map r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@org.jetbrains.annotations.Nullable Throwable r1, @NotNull String r2) {
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull com.opensource.svgaplayer.z r10) {
            if (this.a == this.g.E()) goto L7;
            com.yy.base.logger.m.d("RandomEmojiHolder", "onComplete when msg not equal!!!", new Object[0]);
            return;
        L7:
            if (this.b.m() == false) goto L9;
            this.b.I();
        L9:
            this.b.setVisibility(0);
            int r1 = 1;
            this.b.setDrawingCacheEnabled(true);
            this.b.setCallback(new a(this));
            SVGADynamicEntity r0 = null;
            Map r4 = this.f;
            if (r4 == null) goto L25;
            if (r4.size() <= 0) goto L25;
            r0 = new SVGADynamicEntity();
            Iterator r5 = this.f.entrySet().iterator();
        L15:
            if (r5.hasNext() == false) goto L25;
            Map.Entry r6 = (Map.Entry) r5.next();
            String r7 = (String) r6.getKey();
            String r8 = (String) r6.getValue();
            Bitmap r9 = (Bitmap) this.e.get(r8);
            if (r9 == null) goto L19;
            r0.n(r9, r7);
        L19:
            Object[] r11 = new Object[3];
            r11[0] = r7;
            r11[1] = r8;
            if (r9 == null) goto L22;
            boolean r12 = true;
        L23:
            r11[2] = Boolean.valueOf(r12);
            com.yy.base.logger.m.l("RandomEmojiHolder", "set setDynamicImage svgaKey:%s, key:%s, value:%s", r11);
            goto L15
        L22:
            r12 = false;
        L25:
            if (r0 == null) goto L27;
            com.opensource.svgaplayer.h r2 = new com.opensource.svgaplayer.h(r10, r0);
        L28:
            this.b.setImageDrawable(r2);
            SVGAImageView r13 = this.b;
            if (this.d == false) goto L31;
            r1 = -1;
        L31:
            r13.setLoops(r1);
            this.b.F();
            e.a(f5.o0(), this.a.getCseq()).d = r2;
            return;
        L27:
            r2 = new com.opensource.svgaplayer.h(r10);
            goto L28
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            com.yy.base.logger.m.d("RandomEmojiHolder", "大表情 svga parser fail", new Object[0]);
        }
    }

    class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ com.yy.hiyo.component.publicscreen.model.b a;
        final /* synthetic */ f5 b;

        d(f5 r1, com.yy.hiyo.component.publicscreen.model.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r6) {
            f5.m0(this.b).setBackground(new BitmapDrawable(this.b.itemView.getResources(), com.yy.base.memoryrecycle.b.f(r6, Math.max(com.yy.base.utils.w0.d(32.0f), (int) (f5.m0(this.b).getPaint().measureText(this.a.c()) + com.yy.base.utils.w0.d(8.0f))), com.yy.base.utils.w0.d(10.0f), false)));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    private static class e {
        private final Map<String, f> a;
        private final Object b;
        private boolean c;
        private final com.yy.framework.core.t d;

        class a implements com.yy.framework.core.t {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.t
            public void notify(com.yy.framework.core.y r3) {
                if (r3.a != com.yy.framework.core.e.o) goto L6;
                com.yy.base.logger.m.d("RandomEmojiHolder", "N_ON_TRIM_MEMORY ", new Object[0]);
                e.c(this.a, 10);
                return;
            }
        }

        private e() {
            this.a = new LinkedHashMap();
            this.b = new Object();
            this.c = false;
            this.d = new a(this);
        }

        /* synthetic */ e(a r1) {
            this();
        }

        static /* synthetic */ f a(e r0, String r1) {
            return r0.i(r1);
        }

        static /* synthetic */ void b(e r0) {
            r0.h();
        }

        static /* synthetic */ void c(e r0, int r1) {
            r0.g(r1);
        }

        private void f() {
            g(50);
        }

        private void g(int r5) {
            if (this.a.size() > r5) goto L5;
            return;
        L5:
            Iterator<f> r0 = this.a.values().iterator();
            ArrayList r1 = new ArrayList();
        L7:
            if (r0.hasNext() == false) goto L14;
            f r2 = r0.next();
            if (r2.b != null) goto L12;
            if (r2.d == null) goto L7;
        L12:
            r1.add(r2.a);
            goto L7
        L14:
            if (r1.size() <= r5) goto L22;
            int r3 = r1.size() - r5;
            int r6 = r3 + 5;
            if (r6 > r1.size()) goto L19;
            r3 = r6;
        L19:
            int r7 = 0;
        L20:
            if (r7 >= r3) goto L30;
            this.a.remove(r1.get(r7));
            r7 = r7 + 1;
            goto L20
        L30:
            return;
        }

        private void h() {
            Object r0 = this.b;
            monitor-enter(r0);
            this.a.clear();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        private f i(String r4) {
            Object r0 = this.b;
            monitor-enter(r0);
            f r1 = this.a.get(r4);     // Catch: Throwable -> L9
            if (r1 != null) goto L7;
            r1 = new f(null);     // Catch: Throwable -> L9
            r1.a = r4;     // Catch: Throwable -> L9
            this.a.put(r4, r1);     // Catch: Throwable -> L9
            f();     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
            return r1;
        L9:
            th = move-exception;
            throw th;
        }

        public void d(String r3, Bitmap r4, String r5) {
            Object r0 = this.b;
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (com.yy.base.utils.p1.G(r3) == false) goto L7;
            f r6 = i(r3);     // Catch: Throwable -> L9
            r6.b = r4;     // Catch: Throwable -> L9
            r6.c = r5;     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }

        public void e() {
            if (this.c == true) goto L6;
            com.yy.base.logger.m.l("RandomEmojiHolder", "bindNotify ", new Object[0]);
            this.c = true;
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.o, this.d);
            return;
        }

        public void j() {
            if (this.c == false) goto L6;
            com.yy.base.logger.m.l("RandomEmojiHolder", "unbindNotify ", new Object[0]);
            this.c = false;
            com.yy.framework.core.z.i().t(com.yy.framework.core.e.o, this.d);
            return;
        }
    }

    private static class f {
        String a;
        Bitmap b;
        String c;
        com.opensource.svgaplayer.h d;

        private f() {
        }

        /* synthetic */ f(a r1) {
            this();
        }
    }

    static {
        B = new e(null);
    }

    public f5(@NotNull View r3, boolean r4) {
        super(r3, r4);
        this.z = new View[1];
        this.s = (SVGAImageView) this.itemView.findViewById(R.id.sv_c_msg);
        this.t = (RecycleImageView) this.itemView.findViewById(R.id.iv_c_img);
        this.A = (EmojiTagText) r3.findViewById(R.id.emojiTagText);
        this.u = (YYTextView) this.itemView.findViewById(R.id.tvTag);
        this.z[0] = this.itemView;
        r3.setOnClickListener(new e5(this));
    }

    private void A0() {
        if (this.x == false) goto L10;
        SVGAImageView r0 = this.s;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getVisibility() != 0) goto L12;
        this.s.F();
        return;
    L12:
        return;
    }

    private void B0(SVGAImageView r11, Map<String, Bitmap> r12, File r13, BigFaceMsg r14, Map<String, String> r15, boolean r16, FaceGamePresenter.d r17) {
        com.yy.base.taskexecutor.u.q(new b(this, r11, r12, r13, r14, r15, r16, r17));
    }

    private void C0(SVGAImageView r16, Map<String, Bitmap> r17, File r18, BigFaceMsg r19, Map<String, String> r20, boolean r21, FaceGamePresenter.d r22) {
        com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 进入加载 svag 的方法, map:%d, animationNotStop:%b", new Object[]{Integer.valueOf(r17.size()), Boolean.valueOf(r21)});
        SVGAParser r4 = new SVGAParser(this.itemView.getContext());
        if (r18 != null) goto L5;
    L10:
        com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga 文件不存在", new Object[0]);
    L11:
        FileInputStream r0 = null;
    L12:
        if (r0 != null) goto L15;
        com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga  的 inputstream is null", new Object[0]);
        return;
    L15:
        r4.M(r16);
        r4.q(r0, r18.getName(), new c(this, r19, r16, r22, r21, r17, r20), true, null, r18.getName());
        return;
    L5:
        if (r18.exists() == false) goto L10;
        r0 = new FileInputStream(r18);     // Catch: FileNotFoundException -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.l("RandomEmojiHolder", "大表情 svga 解析 inputStream 出错", new Object[0]);
        e.printStackTrace();
        goto L11
    }

    private void D0() {
        if (this.s == null) goto L6;
        com.yy.base.logger.m.l("RandomEmojiHolder", "stopAnimation", new Object[0]);
        this.x = this.s.m();
        this.s.I();
        return;
    }

    private void E0() {
        D0();
    }

    private void F0(BigFaceMsg r13) {
        e r0 = B;
        r0.e();
        if (r13.getFaceDbBean() != null) goto L11;
        com.yy.hiyo.component.publicscreen.callback.e r1 = this.d;
        if (r1 == null) goto L11;
        Object r2 = r1.c("FaceDbBean", new Object[]{r13.getFaceId()});
        if ((r2 instanceof FaceDbBean) == false) goto L9;
        r13.setFaceDbBean((FaceDbBean) r2);
        goto L11
    L9:
        com.yy.base.logger.m.d("RandomEmojiHolder", "getFaceDbBean null", new Object[0]);
        this.y = true;
        return;
    L11:
        this.y = false;
        EmojiTagText r3 = this.A;
        if (r3 == null) goto L14;
        r3.setTabType(r13.getFaceDbBean().getTabType());
    L14:
        f r4 = e.a(r0, r13.getCseq());
        if (r13.showAnimate == false) goto L17;
    L28:
        com.yy.base.logger.m.l("RandomEmojiHolder", "start load bitmap id:%s", new Object[]{r13.getFaceId()});
        this.s.I();
        this.s.setVisibility(0);
        this.t.setVisibility(4);
        ArrayList<String> r8 = new ArrayList();
        r8.add(r13.getFaceId() + ".svga");
        HashMap r9 = new HashMap();
        if (r13.getFaceDbBean() != null) goto L31;
    L40:
        boolean r10 = false;
    L41:
        boolean r11 = false;
    L42:
        com.opensource.svgaplayer.h r5 = e.a(B, r13.getCseq()).d;
        if (r10 == true) goto L47;
        if (r5 == null) goto L47;
        com.yy.base.logger.m.l("RandomEmojiHolder", "do not need result, show drawable id:%s", new Object[]{r13.getFaceId()});
        this.s.I();
        this.s.setImageDrawable(r5);
        this.s.setLoops(-1);
        this.s.F();
        return;
    L47:
        z0(r13, r8, r9, r10, r11);
    L48:
        G0();
        return;
    L31:
        if (com.yy.base.utils.r.f(r13.getFaceDbBean().getRandoms()) == true) goto L40;
        ArrayList<FaceDbBean.b> r6 = r13.getResult();
        if (com.yy.base.utils.r.f(r6) == true) goto L39;
        Iterator<FaceDbBean.b> r7 = r6.iterator();
    L36:
        if (r7.hasNext() == false) goto L38;
        FaceDbBean.b r12 = r7.next();
        String r14 = "result_" + r12.b + ".png";
        r8.add(r14);
        r9.put(r12.a, r14);
        goto L36
    L38:
        r10 = true;
        r11 = true;
        goto L42
    L39:
        r10 = true;
        goto L41
    L17:
        if (r4.b == null) goto L19;
    L20:
        Object[] r15 = new Object[3];
        r15[0] = r13.getFaceId();
        if (r4.b == null) goto L23;
        boolean r16 = true;
    L24:
        r15[1] = Boolean.valueOf(r16);
        r15[2] = r4.c;
        com.yy.base.logger.m.l("RandomEmojiHolder", "show static result id:%s, bitMap:%b, path:%s", r15);
        this.s.I();
        this.s.setVisibility(4);
        this.t.setVisibility(0);
        if (com.yy.base.utils.p1.G(r4.c) == false) goto L27;
        com.yy.base.imageloader.g.R(this.t, r4.c, R.drawable.icon_default_big_face);
        goto L48
    L27:
        com.yy.base.imageloader.g.U(this.t, "", new BitmapDrawable(this.t.getResources(), r4.b));
        goto L48
    L23:
        r16 = false;
        goto L24
    L19:
        if (com.yy.base.utils.p1.G(r4.c) == false) goto L28;
        goto L20
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G0() {
        if (this.u != null) goto L5;
        return;
    L5:
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L10;
        Object r1 = r0.c("isNewComer", new Object[]{new Object()});
        if ((r1 instanceof Boolean) == false) goto L10;
        boolean r2 = ((Boolean) r1).booleanValue();
    L11:
        NewUserTagData r3 = ((com.yy.hiyo.component.publicscreen.model.a) ServiceManagerProxy.getService(com.yy.hiyo.component.publicscreen.model.a.class)).getData();
        if (((BigFaceMsg) E()).isNewComer() == false) goto L21;
        if (((BigFaceMsg) E()).getUpgradeLabelId() <= 0) goto L21;
        if (r3.isMeInWhiteList() == false) goto L21;
        this.u.setVisibility(0);
        final com.yy.hiyo.component.publicscreen.model.b r4 = r3.findLabel(((BigFaceMsg) E()).getUpgradeLabelId());
        if (r4 == null) goto L29;
        H0(r4);
        this.u.setOnClickListener(new c5(this, r4));
        return;
    L29:
        return;
    L21:
        if (((BigFaceMsg) E()).isFirstCharge() == false) goto L24;
        this.u.setVisibility(0);
        this.u.setBackgroundResource(R.drawable.ic_lable_first_charge);
        this.u.setText("");
        return;
    L24:
        if (((BigFaceMsg) E()).isNewComer() == false) goto L27;
        if (r2 == true) goto L27;
        this.u.setVisibility(0);
        this.u.setBackgroundResource(R.drawable.shape_bg_new_user_tag);
        this.u.setText(R.string.tip_public_screen_new_user_tag);
        this.u.setTextColor(-1);
        this.u.setOnClickListener(new d5(this));
        return;
    L27:
        this.u.setVisibility(8);
        return;
    L10:
        r2 = false;
        goto L11
    }

    private void H0(com.yy.hiyo.component.publicscreen.model.b r4) {
        this.u.setText(r4.c());
        this.u.setTextColor(r4.d());
        com.yy.base.imageloader.g.I(this.itemView.getContext(), r4.a(), new d(this, r4), CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    public static /* synthetic */ void i0(f5 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void j0(f5 r0, com.yy.hiyo.component.publicscreen.model.b r1, View r2) {
        r0.w0(r1, r2);
    }

    public static /* synthetic */ void k0(f5 r0, View r1) {
        r0.x0(r1);
    }

    static /* synthetic */ boolean l0(f5 r0) {
        return r0.v;
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        Message r3 = Message.obtain();
        r3.obj = E();
        this.d.b(r3);
    }

    static /* synthetic */ YYTextView m0(f5 r0) {
        return r0.u;
    }

    static /* synthetic */ SVGAImageView n0(f5 r0) {
        return r0.s;
    }

    static /* synthetic */ e o0() {
        return B;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg] */
    @KvoMethodAnnotation(name = "labels", sourceClass = NewUserTagData.class, thread = 1)
    private void onNewUseLabelsChange(@NotNull com.yy.base.event.kvo.b r5) {
        ?? r0 = E();
        if (r0 != 0) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(((NewUserTagData) r5.t()).getLabels()) == false) goto L7;
        return;
    L7:
        if (r0.isNewComer() == true) goto L9;
        return;
    L9:
        if (r0.getUpgradeLabelId() <= 0) goto L15;
        G0();
        return;
    }

    static /* synthetic */ void r0(f5 r0, SVGAImageView r1, Map r2, File r3, BigFaceMsg r4, Map r5, boolean r6, FaceGamePresenter.d r7) {
        r0.B0(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ void s0(f5 r0, SVGAImageView r1, Map r2, File r3, BigFaceMsg r4, Map r5, boolean r6, FaceGamePresenter.d r7) {
        r0.C0(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ RecycleImageView t0(f5 r0) {
        return r0.t;
    }

    public static void u0(String r1, Bitmap r2, String r3) {
        B.d(r1, r2, r3);
    }

    private /* synthetic */ void w0(com.yy.hiyo.component.publicscreen.model.b r1, View r2) {
        ToastUtils.n(this.u.getContext(), r1.e());
    }

    private /* synthetic */ void x0(View r2) {
        ToastUtils.l(this.u.getContext(), R.string.tip_new_user_tag_click);
    }

    private void z0(BigFaceMsg r11, ArrayList<String> r12, Map<String, String> r13, boolean r14, boolean r15) {
        com.yy.base.logger.m.l("RandomEmojiHolder", "parseResultAndShow id:%s arrayList:%d, keyPngs:%s, finalEmojiNeedRandomResult:%b, finalEmojiResultExist:%b", new Object[]{r11.getFaceId(), Integer.valueOf(r12.size()), r13, Boolean.valueOf(r14), Boolean.valueOf(r15)});
        com.yy.hiyo.channel.component.bigface.o.l().o(r11.getFaceDbBean(), r12, new a(this, r11, r12, r13, r14, r15));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        v0((BigFaceMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.z;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        if (this.w == false) goto L6;
        A0();
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        this.w = true;
        E0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void O() {
        super.O();
        E0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.v = true;
        E0();
        e r0 = B;
        e.b(r0);
        r0.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "resultBack", sourceClass = BigFaceMsg.class, thread = 1)
    public void onResultBack(com.yy.base.event.kvo.b r3) {
        if ("finish".equals(((BigFaceMsg) E()).getResultBack()) == false) goto L6;
        com.yy.base.logger.m.l("RandomEmojiHolder", "onResultBack !!!，id:%s, result length:%d", new Object[]{((BigFaceMsg) E()).getFaceId(), Integer.valueOf(((BigFaceMsg) E()).getResult().size())});
        F0((BigFaceMsg) E());
        return;
    }

    public void v0(@NotNull BigFaceMsg r1, int r2) {
        super.A(r1, r2);
        this.v = false;
        this.x = false;
        F0(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void y0() {
        com.yy.base.logger.m.l("RandomEmojiHolder", "onBigfaceBeanBack isFaceBeanNullError:%b", new Object[]{Boolean.valueOf(this.y)});
        if (this.y == false) goto L6;
        F0((BigFaceMsg) E());
        return;
    }
}
