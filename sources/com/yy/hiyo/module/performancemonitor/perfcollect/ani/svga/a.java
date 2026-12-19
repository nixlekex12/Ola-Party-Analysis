package com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.ui.widget.k;
import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.appbase.unifyconfig.config.opt.ani.AniOptConfigItem;
import com.yy.appbase.unifyconfig.config.opt.general.monitor.GeneralMonitorConfigData;
import com.yy.appbase.util.i;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiidostatis.api.StatisContent;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static h a;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a$a, reason: collision with other inner class name */
    class C2130a implements com.yy.appbase.unifyconfig.config.opt.ani.a.b {
        final /* synthetic */ int a;
        final /* synthetic */ YYSvgaImageView b;

        C2130a(int r1, YYSvgaImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public boolean a() {
            return this.b.P();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public int b() {
            return this.b.getId();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public /* synthetic */ String c() {
            return com.yy.appbase.unifyconfig.config.opt.ani.b.a(this);
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String d() {
            if (this.b.getCallback() != null) goto L7;
            return "";
        L7:
            return this.b.getCallback().getClass().getSimpleName();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getId() {
            if (p1.G(this.b.getIdName()) == true) goto L14;
            if (b() <= 0) goto L14;
            String r0 = this.b.getResources().getResourceEntryName(this.b.getId());     // Catch: Throwable -> L9
        L11:
            this.b.V(r0);
            return r0;
        L9:
            th = move-exception;
            m.e("SvgaAutoPause", th);
            r0 = "";
        L14:
            return this.b.getIdName();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getTag() {
            return this.b.getName();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public int getType() {
            return this.a;
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getWindowName() {
            return this.b.getWindowName();
        }
    }

    class b implements YYSvgaImageView.a {
        b() {
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public void a(YYSvgaImageView r3) {
            a.x(a.b(r3, -1), 2, "ani_autopause");
            i.a("SVGA_AutoStop");
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public int b(YYSvgaImageView r2) {
            if (r2 != null) goto L6;
            return 0;
        L6:
            return a.a(r2, 1);
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public boolean c(YYSvgaImageView r6) {
            if (r6 != null) goto L6;
            return false;
        L6:
            if (a.a(r6, 3) != 10) goto L8;
            boolean r1 = true;
        L9:
            if (r1 == false) goto L11;
        L15:
            return r1;
        L11:
            if (r6.P() == false) goto L15;
            if (com.yy.base.utils.g.e() == false) goto L15;
            m.l("SvgaAutoPause", "endless YYSvgaImageView not resume:%s %s", new Object[]{r6.getWindowName(), r6.getIdName()});
            goto L15
        L8:
            r1 = false;
            goto L9
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public int d(YYSvgaImageView r1, Animator r2, boolean r3) {
            if (r1 != null) goto L6;
            return 0;
        L6:
            return a.a(r1, 2);
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public void e(YYSvgaImageView r3) {
            a.x(a.b(r3, -1), 3, "ani_starthold");
            i.a("SVGA_StartHold");
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public void f(YYSvgaImageView r3) {
            a.x(a.b(r3, -1), 1, "ani_autopause");
            i.a("SVGA_AutoPause");
        }

        @Override // com.yy.framework.core.ui.svga.YYSvgaImageView.a
        public void g(YYSvgaImageView r3) {
            a.x(a.b(r3, -1), 4, "ani_notHandle");
        }
    }

    class c implements com.yy.framework.core.ui.svga.i.e {
        c() {
        }
    }

    class d implements Runnable {
        final /* synthetic */ ViewGroup a;

        d(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a);
        }
    }

    class e implements Runnable {
        final /* synthetic */ ViewGroup a;

        e(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ ViewGroup a;

        f(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.d(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ ViewGroup a;

        g(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.d(this.a);
        }
    }

    public interface h {
        View a(ViewGroup r1);
    }

    static /* synthetic */ int a(YYSvgaImageView r0, int r1) {
        return g(r0, r1);
    }

    static /* synthetic */ com.yy.appbase.unifyconfig.config.opt.ani.a.b b(YYSvgaImageView r0, int r1) {
        return h(r0, r1);
    }

    static /* synthetic */ void c(ViewGroup r0) {
        o(r0);
    }

    static /* synthetic */ void d(ViewGroup r0) {
        s(r0);
    }

    private static boolean e() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return false;
    L5:
        if (d1.l("image_auto_recycle", 0) != 2) goto L9;
        return true;
    L9:
        return false;
    }

    private static int f() {
        AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("svga");
        if (r0 == null) goto L17;
        OptStrategy r1 = r0.defaultActiveOpt;
        if (r1 == null) goto L17;
        if (r1.target <= 0) goto L17;
        int r2 = r1.type;
        if (r2 != 2) goto L11;
        return r2;
    L11:
        if (r2 != 4) goto L13;
        return r2;
    L13:
        if (r2 == 3) goto L20;
        return 0;
    L20:
        return r2;
    L17:
        return 2;
    }

    private static int g(YYSvgaImageView r5, int r6) {
        OptStrategy r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.c("svga", h(r5, r6));
        if (r0 == null) goto L23;
        int r7 = r0.target;
        if (r7 <= 0) goto L22;
        if (r7 == 2) goto L8;
    L10:
        int r8 = r0.type;
        if (r8 != 1) goto L13;
        return 1;
    L13:
        if (r8 != 2) goto L15;
        return 2;
    L15:
        if (r8 != 3) goto L18;
        return 3;
    L18:
        if (r8 != 4) goto L20;
        return 4;
    L20:
        if (r8 != 10) goto L22;
        return 10;
    L8:
        if (r5.P() == true) goto L10;
    L22:
        return -1;
    L23:
        if (r6 == 3) goto L25;
    L27:
        if (r6 == 2) goto L29;
    L31:
        return -1;
    L29:
        if (r5.P() == false) goto L31;
        return 2;
    L25:
        if (r5.P() == false) goto L27;
        return 10;
    }

    private static com.yy.appbase.unifyconfig.config.opt.ani.a.b h(YYSvgaImageView r1, int r2) {
        return new C2130a(r2, r1);
    }

    private static int i() {
        if (f() <= 0) goto L5;
        return 0;
    L5:
        return d1.l("svgaautopause", 1);
    }

    public static void j() {
        w();
    }

    private static boolean k(@NonNull Animation r4) {
        if (r4.getStartTime() != Long.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void l(ViewGroup r5, ArrayList<SVGAImageView> r6, ArrayList<View> r7, ArrayList<k> r8, boolean r9) {
        h r0 = a;
        if (r0 == null) goto L24;
        if (r9 == false) goto L24;
        View r1 = r0.a(r5);
        if (r1 == r5) goto L24;
        if ((r1 instanceof ViewGroup) == false) goto L11;
        l((ViewGroup) r1, r6, r7, r8, r9);
        return;
    L11:
        if ((r1 instanceof ImageView) == true) goto L13;
        return;
    L13:
        if ((r1 instanceof SVGAImageView) == false) goto L16;
        r6.add((SVGAImageView) r1);
        return;
    L16:
        if (r1.getAnimation() == null) goto L21;
        if (r1.getAnimation().getRepeatCount() != (-1)) goto L21;
        r7.add(r1);
    L21:
        if ((r1 instanceof k) == false) goto L52;
        r8.add((k) r1);
        return;
    L52:
        return;
    L24:
        int r2 = r5.getChildCount();
        int r3 = 0;
    L25:
        if (r3 >= r2) goto L44;
        View r4 = r5.getChildAt(r3);
        if (r4 == 0) goto L43;
        if ((r4 instanceof ViewGroup) == false) goto L33;
        l((ViewGroup) r4, r6, r7, r8, r9);
    L36:
        if (r4.getAnimation() == null) goto L41;
        if (r4.getAnimation().getRepeatCount() != (-1)) goto L41;
        r7.add(r4);
    L41:
        if ((r4 instanceof k) == false) goto L43;
        r8.add((k) r4);
        goto L43
    L33:
        if ((r4 instanceof SVGAImageView) == false) goto L36;
        r6.add((SVGAImageView) r4);
    L43:
        r3 = r3 + 1;
        goto L25
    }

    public static void m() {
        w();
    }

    public static void n(ViewGroup r5) {
        int r0 = i();
        if (r0 == 1) goto L8;
        if (r0 == 2) goto L8;
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L11;
        m.l("SvgaAutoPause", "pauseAllSvga:%s", new Object[]{r5});
    L11:
        if (u.O() == true) goto L14;
        Runnable r1 = new d(r5);
    L13:
        u.W(r1);
        return;
    L14:
        if (r0 != 1) goto L16;
        r1 = new e(r5);
        goto L13
    L16:
        o(r5);
    }

    private static void o(ViewGroup r8) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        int r3 = 0;
        l(r8, r0, r1, r2, false);
        if (r0.size() <= 0) goto L13;
        long r4 = SystemClock.uptimeMillis();
        Iterator r9 = r0.iterator();
        int r5 = 0;
    L6:
        if (r9.hasNext() == false) goto L10;
        if (q((SVGAImageView) r9.next()) == false) goto L6;
        r5 = r5 + 1;
        goto L6
    L10:
        if (r5 <= 0) goto L13;
        i.c("AutoPauseSvga", r5, SystemClock.uptimeMillis() - r4);
    L13:
        if (r1.size() <= 0) goto L19;
        int r10 = 0;
    L16:
        if (r10 >= r1.size()) goto L19;
        p((View) r1.get(r10));
        r10 = r10 + 1;
    L19:
        if (r2.size() > 0) goto L21;
        return;
    L21:
        if (r3 >= r2.size()) goto L31;
        ((k) r2.get(r3)).b();
        r3 = r3 + 1;
        goto L21
    }

    private static void p(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Animation r0 = r3.getAnimation();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getRepeatCount() == (-1)) goto L9;
        return;
    L9:
        if (r0.hasEnded() == true) goto L18;
        r0.cancel();
        r3.setTag(R.id.yy_animation_auto_pause_id, Boolean.TRUE);
        if (l.E() == false) goto L17;
        m.l("ImageAuto_SvgaAutoPause", "pauseAnimation: %s", new Object[]{r3.toString()});
        return;
    L17:
        return;
    }

    private static boolean q(SVGAImageView r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.m() == true) goto L8;
    L18:
        return false;
    L8:
        if (r4.getLoops() > 0) goto L18;
        Drawable r1 = r4.getDrawable();
        if ((r1 instanceof com.opensource.svgaplayer.h) == false) goto L18;
        if (((com.opensource.svgaplayer.h) r1).c() == true) goto L18;
        r4.v();
        if (l.E() == false) goto L16;
        m.l("ImageAuto_SvgaAutoPause", "pauseSvga:%s", new Object[]{r4.toString()});
    L16:
        r4.setTag(R.id.yy_svga_auto_pause_id, Boolean.TRUE);
        return true;
    }

    public static void r(ViewGroup r4) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        m.l("SvgaAutoPause", "restartAllSvga:%s", new Object[]{r4});
    L5:
        int r0 = i();
        if (u.O() == true) goto L9;
        Runnable r1 = new f(r4);
    L8:
        u.W(r1);
        return;
    L9:
        if (r0 != 1) goto L11;
        r1 = new g(r4);
        goto L8
    L11:
        s(r4);
    }

    private static void s(ViewGroup r4) {
        if (e() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        l(r4, r0, r1, r2, true);
        if (r0.size() <= 0) goto L11;
        Iterator r5 = r0.iterator();
    L9:
        if (r5.hasNext() == false) goto L11;
        u((SVGAImageView) r5.next());
    L11:
        int r3 = 0;
        if (r1.size() <= 0) goto L18;
        int r6 = 0;
    L15:
        if (r6 >= r1.size()) goto L18;
        t((View) r1.get(r6));
        r6 = r6 + 1;
    L18:
        if (r2.size() > 0) goto L20;
        return;
    L20:
        if (r3 >= r2.size()) goto L26;
        ((k) r2.get(r3)).a();
        r3 = r3 + 1;
        goto L20
    }

    private static void t(View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Object r1 = r4.getTag(R.id.yy_animation_auto_pause_id);
        if ((r1 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (((Boolean) r1).booleanValue() == false) goto L24;
        Animation r2 = r4.getAnimation();
        if (r2 != null) goto L11;
        return;
    L11:
        if (ViewCompat.a0(r4) == true) goto L14;
        return;
    L14:
        if (r4.getVisibility() == 0) goto L16;
        return;
    L16:
        if (r2.getRepeatCount() == (-1)) goto L18;
        return;
    L18:
        if (k(r2) == false) goto L28;
        r2.reset();
        r2.start();
        r4.setTag(R.id.yy_animation_auto_pause_id, Boolean.FALSE);
        if (l.E() == false) goto L29;
        m.l("ImageAuto_SvgaAutoPause", "resumeAnimation: %s", new Object[]{r4.toString()});
        return;
    L29:
        return;
    L28:
        return;
    }

    private static void u(SVGAImageView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Object r1 = r3.getTag(R.id.yy_svga_auto_pause_id);
        if ((r1 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (((Boolean) r1).booleanValue() == true) goto L9;
        return;
    L9:
        if (r3.getVisibility() == 0) goto L11;
        return;
    L11:
        if (r3.m() == false) goto L13;
        return;
    L13:
        if (r3.getLoops() <= 0) goto L15;
        return;
    L15:
        if (ViewCompat.a0(r3) == false) goto L34;
        Drawable r2 = r3.getDrawable();
        if ((r2 instanceof com.opensource.svgaplayer.h) == true) goto L19;
        return;
    L19:
        if (((com.opensource.svgaplayer.h) r2).c() == false) goto L21;
        return;
    L21:
        if (r2.isVisible() == true) goto L23;
    L25:
        r3.setTag(R.id.yy_svga_auto_pause_id, Boolean.FALSE);
        if (l.E() == false) goto L37;
        m.l("ImageAuto_SvgaAutoPause", "resumeSvga:%s", new Object[]{r3.toString()});
        return;
    L37:
        return;
    L23:
        if (ViewCompat.a0(r3) == false) goto L25;
        r3.A();
        goto L25
    }

    public static void v(h r0) {
        a = r0;
    }

    public static void w() {
        YYSvgaImageView.setSvgaOpt(new b());
        com.yy.framework.core.ui.svga.i.w(new c());
    }

    static void x(com.yy.appbase.unifyconfig.config.opt.ani.a.b r3, int r4, String r5) {
        AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("svga");
        if (r0 == null) goto L10;
        GeneralMonitorConfigData r1 = r0.stat;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.isPerfSwitchOn(r4, -1, r5, null) == false) goto L12;
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperfmonitor");
        r2.f("perftype", 6);
        r2.f("subtype", 1);
        r2.f("hyat", r4);
        r2.h("hyid", r5 + "_" + r3.getWindowName() + "_" + r3.b());
        r2.h("hyw", com.yy.base.g.u);
        r2.f("hyfg", com.yy.base.g.t ? 1 : 0);
        com.yy.yylite.commonbase.hiido.i.M(r2);
        return;
    L12:
        return;
    }
}
