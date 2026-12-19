package com.yy.hiyo.channel.component.roompush;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class f extends YYConstraintLayout implements com.yy.hiyo.mvp.base.g, com.yy.hiyo.channel.component.roompush.callback.a {
    private int d;
    private Context f;
    private ChannelPushPresenter g;
    private ViewGroup h;
    private YYFrameLayout i;
    private ObjectAnimator j;
    private ObjectAnimator k;
    private g l;
    private String m;
    private String n;
    private int o;
    private int p;
    private Runnable q;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.component.roompush.bean.c b;
        final /* synthetic */ FrameLayout.LayoutParams c;
        final /* synthetic */ SVGAImageView d;
        final /* synthetic */ f e;

        a(f r1, String r2, com.yy.hiyo.channel.component.roompush.bean.c r3, FrameLayout.LayoutParams r4, SVGAImageView r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            f.v3(this.e);
            m.l("FTVoiceRoomPush", "load svga %s failed", new Object[]{this.a});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r21) {
            if (r21 != null) goto L9;
            m.d("RoomPushView", "showSvgaPush svgaUrl maybe is picture svgaUrl: %s, bean: %s", new Object[]{this.a, this.b});
            if (com.yy.base.utils.g.e() == true) goto L8;
            return;
        L8:
            throw new IllegalArgumentException("可能是配置错误，svga 配置成了图片");
        L9:
            SVGADynamicEntity r4 = new SVGADynamicEntity();
            com.yy.hiyo.channel.component.roompush.bean.c r5 = this.b;
            if (r5 != null) goto L12;
        L28:
            this.d.setImageDrawable(new com.opensource.svgaplayer.h(r21, r4));
            this.d.A();
            return;
        L12:
            if (r5.h() == null) goto L28;
            Iterator<com.yy.hiyo.channel.component.roompush.bean.c.C1343c> r6 = this.b.h().iterator();
        L15:
            if (r6.hasNext() == false) goto L28;
            com.yy.hiyo.channel.component.roompush.bean.c.C1343c r7 = r6.next();
            if (r7.c() == 1) goto L18;
            if (r7.c() != 2) goto L15;
            com.opensource.svgaplayer.utils.e r8 = r21.B();
            if (r8.b() > 0.0d) goto L24;
        L26:
            FrameLayout.LayoutParams r9 = this.c;
            int r10 = r9.width;
            int r11 = r9.height;
        L27:
            String r12 = x1.v(r10, r11, true);
            f.u3(this.e, r7.e() + r12, r7.b(), r4);
            goto L15
        L24:
            if (r8.a() <= 0.0d) goto L26;
            r10 = (int) r8.b();
            r11 = (int) r8.a();
            goto L27
        L18:
            r4.q(new StaticLayout(r7.e(), 0, r7.e().length(), f.t3(this.e, r7.d(), r7.a()), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), r7.b());
            goto L15
        }
    }

    class b extends com.yy.appbase.callback.g {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            this.a.H3(false);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            u.W(new com.yy.hiyo.channel.component.roompush.g(this));
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.channel.component.roompush.bean.b a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ f c;

        c(f r1, com.yy.hiyo.channel.component.roompush.bean.b r2, SVGAImageView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            f.v3(this.c);
            m.l("FTVoiceRoomPush", "load svga %s failed", new Object[]{this.a.B()});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r15) {
            if (this.a.b() != 6) goto L11;
            if (r15 != null) goto L10;
            m.d("RoomPushView", "showSvgaPush svgaUrl maybe is picture svgaUrl: %s, bean: %s", new Object[]{this.a.B(), this.a});
            if (com.yy.base.utils.g.e() == true) goto L9;
            return;
        L9:
            throw new IllegalArgumentException("可能是配置错误，svga 配置成了图片");
        L10:
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            TextPaint r1 = f.t3(this.c, this.a.D(), this.a.o());
            CharSequence r5 = TextUtils.ellipsize(this.a.w(), r1, w0.d(50.0f), TextUtils.TruncateAt.END);
            r0.q(new StaticLayout(r5, 0, r5.length(), r1, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "nickname");
            CharSequence r6 = TextUtils.ellipsize(this.a.p(), r1, w0.d(300.0f), TextUtils.TruncateAt.END);
            r0.q(new StaticLayout(r6, 0, r6.length(), r1, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "custom_copywriting");
            String r2 = x1.r();
            f.u3(this.c, this.a.e() + r2, "profile", r0);
            this.b.setImageDrawable(new com.opensource.svgaplayer.h(r15, r0));
        L11:
            this.b.A();
        }
    }

    class d extends com.yy.appbase.callback.g {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            this.a.H3(false);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            u.W(new h(this));
        }
    }

    class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;
        final /* synthetic */ f c;

        e(f r1, SVGADynamicEntity r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            this.a.n(r3, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.roompush.f$f, reason: collision with other inner class name */
    class C1344f extends AnimatorListenerAdapter {
        final /* synthetic */ f a;

        C1344f(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(C1344f r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            f.v3(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            com.yy.base.featurelog.d.b("FTVoiceRoomPush", "hided, Anim=true", new Object[0]);
            this.a.post(new i(this));
        }
    }

    public interface g {
        void L5(boolean r1);
    }

    public f(Context r2, ViewGroup r3) {
        super(r2);
        this.q = new com.yy.hiyo.channel.component.roompush.e(this);
        this.f = r2;
        this.h = r3;
        this.d = w0.j(r2);
        K3();
    }

    private void B3() {
        g r0 = this.l;
        if (r0 == null) goto L5;
        r0.L5(true);
    L5:
        this.h.addView(this);
        P3();
    }

    private void C3() {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "finishShow, getVisibility: %d", new Object[]{Integer.valueOf(getVisibility())});
        if (getVisibility() != 8) goto L5;
        return;
    L5:
        u.Z(this.q);
        setVisibility(8);
        YYFrameLayout r0 = this.i;
        if (r0 == null) goto L8;
        r0.removeAllViews();
    L8:
        ViewGroup r1 = this.h;
        if (r1 == null) goto L11;
        r1.removeView(this);
    L11:
        g r2 = this.l;
        if (r2 == null) goto L15;
        r2.L5(false);
        return;
    }

    private TextPaint D3(int r2, String r3) {
        TextPaint r0 = new TextPaint();
        if (r2 <= 0) goto L5;
        float r4 = r2;
    L6:
        r0.setTextSize(r4);
        if (TextUtils.isEmpty(r3) == true) goto L9;
        int r5 = com.yy.base.utils.i.e(r3);
    L10:
        r0.setColor(r5);
        return r0;
    L9:
        r5 = com.yy.base.utils.i.e("#ffffff");
        goto L10
    L5:
        r4 = 13.0f;
        goto L6
    }

    private void K3() {
        View.inflate(this.f, R.layout.layout_roompush_channel, this);
        this.o = w0.j(this.f);
        this.p = w0.g(this.f);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(21);
        r0.topMargin = w0.d(48.0f);
        setLayoutParams(r0);
        this.i = (YYFrameLayout) findViewById(R.id.layout_root);
    }

    private /* synthetic */ void L3() {
        C3();
    }

    private /* synthetic */ void M3(com.yy.hiyo.channel.component.roompush.bean.c r1, View r2) {
        ChannelPushPresenter r3 = this.g;
        if (r3 == null) goto L6;
        r3.sf(r1);
        return;
    }

    private void N3(String r3, String r4, SVGADynamicEntity r5) {
        com.yy.base.imageloader.g.H(getContext(), r3, new e(this, r5, r4));
    }

    private void Q3(com.yy.hiyo.channel.component.roompush.bean.b r9) {
        if (r9.b() != 1) goto L7;
        this.i.addView(new com.yy.hiyo.channel.component.roompush.itemview.b(this.f, r9, this));
        y3();
        RoomTrack r0 = RoomTrack.INSTANCE;
        String r1 = this.m;
        String r10 = r9.i();
        String r2 = this.n;
        String r3 = "1";
    L5:
        r0.reportBroadcastShow(r1, r3, r10, r2);
        return;
    L7:
        if (r9.b() != 2) goto L10;
        this.i.addView(new com.yy.hiyo.channel.component.roompush.itemview.c(this.f, r9, this));
        y3();
        r0 = RoomTrack.INSTANCE;
        r1 = this.m;
        r10 = r9.i();
        r2 = this.n;
        r3 = "2";
        goto L5
    L10:
        if (r9.b() != 7) goto L13;
        this.i.addView(new com.yy.hiyo.channel.component.roompush.itemview.d(this.f, r9, this));
        y3();
        r0 = RoomTrack.INSTANCE;
        r1 = this.m;
        r10 = r9.i();
        r2 = this.n;
        r3 = "5";
        goto L5
    L13:
        if (r9.b() != 3) goto L16;
        this.i.addView(new com.yy.hiyo.channel.component.roompush.itemview.e(this.f, r9, this));
        y3();
        r0 = RoomTrack.INSTANCE;
        r1 = this.m;
        r10 = r9.i();
        r2 = this.n;
        r3 = "3";
        goto L5
    L16:
        if (r9.b() != 4) goto L18;
    L24:
        RoomTrack.INSTANCE.reportBroadcastShow(this.m, "6", r9.i(), this.n);
        if (TextUtils.isEmpty(r9.B()) == true) goto L27;
        w3(r9);
        z3();
        return;
    L27:
        com.yy.base.featurelog.d.a("FTVoiceRoomPush", "bean.getType %s svga url is empty", new Object[]{Integer.valueOf(r9.b())});
    L28:
        C3();
        return;
    L18:
        if (r9.b() == 6) goto L24;
        if (r9.b() != 5) goto L23;
        RoomTrack.INSTANCE.reportBroadcastShow(this.m, "4", r9.i(), this.n);
        this.i.addView(new com.yy.hiyo.channel.component.roompush.itemview.f(this.f, r9, this));
        y3();
        return;
    L23:
        com.yy.base.featurelog.d.a("FTVoiceRoomPush", "no match type", new Object[0]);
        goto L28
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void R3(final com.yy.hiyo.channel.component.roompush.bean.c r10) {
        YYSvgaImageView r6 = new YYSvgaImageView(this.f);
        r6.setLoops(1);
        float r1 = 0.3f;
        if (r10 != null) goto L5;
    L9:
        if (r10 == null) goto L11;
        String r2 = r10.o();
    L12:
        String r7 = r2;
        if (p1.E(r7) == false) goto L19;
        m.d("RoomPushView", "showSvgaPush svgaUrl is empty, bean: %s", new Object[]{r10});
        if (com.yy.base.utils.g.e() == true) goto L18;
        return;
    L18:
        throw new IllegalArgumentException("配置错误，svga 是空");
    L19:
        int r0 = this.o;
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(r0, (int) (r0 * r1));
        r6.setLayoutParams(r4);
        com.yy.framework.core.ui.svga.i.l(r6, r7, new a(this, r7, r10, r4, r6));
        r6.setCallback(new b(this));
        r6.setOnClickListener(new com.yy.hiyo.channel.component.roompush.d(this, r10));
        this.i.addView(r6);
        z3();
        return;
    L11:
        r2 = "";
        goto L12
    L5:
        if (r10.f() == null) goto L9;
        if (r10.f().longValue() <= 0) goto L9;
        r1 = r10.f().longValue() / 100.0f;
        r2 = r10.e();
        goto L12
    }

    @NonNull
    private ObjectAnimator getExitAnim() {
        float r0 = -this.d;
        if (e0.i() == false) goto L5;
        r0 = this.d;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, r0})});
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(333);
        r1.addListener(new C1344f(this));
        return r1;
    }

    private ObjectAnimator getStartEnterAnim() {
        float r0 = this.d;
        if (e0.i() == false) goto L5;
        r0 = -this.d;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r0, 0.0f})});
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(400);
        return r1;
    }

    public static /* synthetic */ void r3(f r0) {
        r0.L3();
    }

    public static /* synthetic */ void s3(f r0, com.yy.hiyo.channel.component.roompush.bean.c r1, View r2) {
        r0.M3(r1, r2);
    }

    static /* synthetic */ TextPaint t3(f r0, int r1, String r2) {
        return r0.D3(r1, r2);
    }

    static /* synthetic */ void u3(f r0, String r1, String r2, SVGADynamicEntity r3) {
        r0.N3(r1, r2, r3);
    }

    static /* synthetic */ void v3(f r0) {
        r0.C3();
    }

    private void w3(com.yy.hiyo.channel.component.roompush.bean.b r4) {
        YYSvgaImageView r0 = new YYSvgaImageView(this.f);
        r0.setLoops(1);
        int r2 = this.o;
        r0.setLayoutParams(new FrameLayout.LayoutParams(r2, r2));
        com.yy.framework.core.ui.svga.i.l(r0, r4.B(), new c(this, r4, r0));
        r0.setCallback(new d(this));
        this.i.addView(r0);
    }

    private void y3() {
        B3();
    }

    private void z3() {
        g r0 = this.l;
        if (r0 == null) goto L5;
        r0.L5(true);
    L5:
        this.h.addView(this);
        setTranslationX(0.0f);
        setAlpha(1.0f);
    }

    public void H3(boolean r3) {
        if (r3 == false) goto L4;
        J3();
        u.X(this.q, 400);
        return;
    L4:
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "hided, Anim=false", new Object[0]);
        C3();
    }

    public void J3() {
        if (this.k != null) goto L5;
        this.k = getExitAnim();
    L5:
        this.k.start();
    }

    public void O3(com.yy.hiyo.channel.component.roompush.bean.a r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoomPush", "showing, type: %s", new Object[]{Integer.valueOf(r5.b())});
        setVisibility(0);
        if ((r5 instanceof com.yy.hiyo.channel.component.roompush.bean.b) == false) goto L6;
        Q3((com.yy.hiyo.channel.component.roompush.bean.b) r5);
        return;
    L6:
        if ((r5 instanceof com.yy.hiyo.channel.component.roompush.bean.c) == false) goto L10;
        R3((com.yy.hiyo.channel.component.roompush.bean.c) r5);
        return;
    }

    public void P3() {
        if (this.j != null) goto L5;
        this.j = getStartEnterAnim();
    L5:
        this.j.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.roompush.callback.a
    public void j2(com.yy.hiyo.channel.component.roompush.bean.b r2) {
        ChannelPushPresenter r0 = this.g;
        if (r0 == null) goto L6;
        r0.rf(r2);
        return;
    }

    public void setGameId(String r1) {
        this.n = r1;
    }

    public void setOnUIListener(g r1) {
        this.l = r1;
    }

    public void setPresenter(com.yy.hiyo.channel.component.roompush.b r1) {
        this.g = (ChannelPushPresenter) r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.roompush.b) r1);
    }

    public void setRoomId(String r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
