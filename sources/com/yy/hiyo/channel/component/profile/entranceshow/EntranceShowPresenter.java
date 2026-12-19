package com.yy.hiyo.channel.component.profile.entranceshow;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ChannelNotifyInterceptorConfig;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.appbase.util.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.data.EntranceShowConfigBean;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import net.ihago.money.api.family.CallEffectStyle;
import net.ihago.money.api.family.FamilyCallNotify;
import net.ihago.money.api.inshow.InShowResourceUrl;
import net.ihago.money.api.inshow.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class EntranceShowPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.profile.entranceshow.listener.b {
    private static Comparator<com.yy.hiyo.channel.component.profile.entranceshow.data.a> K;
    private boolean A;
    private x B;
    private final ArrayList<Runnable> C;
    private ChannelNotifyInterceptorConfig D;
    private int E;
    private boolean F;
    private com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.profile.entranceshow.data.a> G;
    private com.yy.appbase.degrade.d<com.yy.hiyo.channel.component.profile.entranceshow.data.a> H;
    private final Runnable I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final com.yy.hiyo.channel.component.profile.entranceshow.listener.a f937J;
    private final LinkedList<com.yy.hiyo.channel.component.profile.entranceshow.data.a> h;
    private EntranceShowView i;
    private VideoFlashView j;
    private ViewGroup k;
    private boolean l;
    private com.yy.hiyo.channel.cbase.publicscreen.callback.k m;
    private volatile int[] n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    protected boolean u;
    private EntranceShow3DView v;
    private YYFrameLayout w;
    private AlphaVideoPlayer x;
    private boolean y;
    private ResDownloadUtils z;

    class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ SVGADynamicEntity b;
        final /* synthetic */ String c;
        final /* synthetic */ EntranceShowPresenter d;

        a(EntranceShowPresenter r1, String r2, SVGADynamicEntity r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "loadImage onLoadFailed url :" + this.a, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            this.b.n(r3, this.c);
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

    class b implements Runnable {
        final /* synthetic */ EntranceShowPresenter a;

        b(EntranceShowPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            EntranceShowPresenter.Ef(this.a).pc();
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[ResourceType.values().length];
            b = r0;
            r0[ResourceType.ResourceTypeMP4.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L29:
            b[ResourceType.ResourceTypeSVGA.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L35:
            b[ResourceType.ResourceTypeWebp.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L8:
            int[] r3 = new int[EntranceShowConfigBean.ShowType.values().length];
            a = r3;
            r3[EntranceShowConfigBean.ShowType.ShowTypeSide.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L45:
            a[EntranceShowConfigBean.ShowType.ShowTypeBigArea.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L27:
            a[EntranceShowConfigBean.ShowType.ShowTypeMount.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L33:
            a[EntranceShowConfigBean.ShowType.ShowTypeBigMount.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
        L43:
            a[EntranceShowConfigBean.ShowType.ShowTypeFullScreenMount.ordinal()] = 5;     // Catch: NoSuchFieldError -> L24
        L31:
            a[EntranceShowConfigBean.ShowType.ShowTypeDynamicInShow.ordinal()] = 6;     // Catch: NoSuchFieldError -> L25
        L37:
            a[EntranceShowConfigBean.ShowType.ShowTypeStaticInShow.ordinal()] = 7;     // Catch: NoSuchFieldError -> L26
            return;
        }
    }

    class d extends com.yy.appbase.degrade.d<com.yy.hiyo.channel.component.profile.entranceshow.data.a> {
        final /* synthetic */ EntranceShowPresenter a;

        d(EntranceShowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            EntranceShowPresenter.Ff(this.a, true);
            this.a.qg();
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            EntranceShowPresenter.Ff(this.a, false);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((com.yy.hiyo.channel.component.profile.entranceshow.data.a) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.channel.component.profile.entranceshow.data.a> d(@NotNull List<? extends com.yy.hiyo.channel.component.profile.entranceshow.data.a> r8, float r9, int r10, int r11) {
            return ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nF(r8, r9, r10, r11, EntranceShowPresenter.vf());
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((com.yy.hiyo.channel.component.profile.entranceshow.data.a) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((com.yy.hiyo.channel.component.profile.entranceshow.data.a) r1);
        }

        public boolean h(com.yy.hiyo.channel.component.profile.entranceshow.data.a r5) {
            if (r5.a != com.yy.appbase.account.b.n()) goto L5;
            return true;
        L5:
            return false;
        }

        public void i(com.yy.hiyo.channel.component.profile.entranceshow.data.a r6) {
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onAppendItem %s", new Object[]{r6});
            long r0 = r6.a;
            long r2 = com.yy.appbase.account.b.n();
            LinkedList r1 = EntranceShowPresenter.uf(this.a);
            if (r0 != r2) goto L5;
            r1.addFirst(r6);
        L6:
            this.a.qg();
            return;
        L5:
            r1.offer(r6);
            goto L6
        }

        @NotNull
        public DiscardResult j(com.yy.hiyo.channel.component.profile.entranceshow.data.a r8, float r9, int r10, int r11) {
            List r12 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nF(EntranceShowPresenter.uf(this.a), r9, r10, r11, EntranceShowPresenter.vf());
            if (r12 == null) goto L6;
            EntranceShowPresenter.uf(this.a).removeAll(r12);
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onDiscard item %s, size %s", new Object[]{r8, Integer.valueOf(r12.size())});
        L6:
            return DiscardResult.DISCARD_ALSO_NEW;
        }
    }

    class e implements com.yy.hiyo.channel.cbase.publicscreen.callback.k {
        final /* synthetic */ EntranceShowPresenter a;

        e(EntranceShowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.k
        public void a(int[] r7) {
            if (r7 != null) goto L5;
        L17:
            EntranceShowPresenter.Hf(this.a, new int[]{-1, -1});
            boolean r3 = true;
        L18:
            if (r3 == false) goto L24;
            if (r7 == null) goto L24;
            if (r7.length != 2) goto L24;
            EntranceShowPresenter r8 = this.a;
            EntranceShowPresenter.If(r8, EntranceShowPresenter.Gf(r8)[1]);
        L24:
            if (EntranceShowPresenter.Jf(this.a) == true) goto L29;
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onChatViewLocationChange, setEntranceShowAddListener", new Object[0]);
            EntranceShowPresenter.Kf(this.a, true);
            EntranceShowPresenter.Lf(this.a);
            return;
        L29:
            return;
        L5:
            if (r7.length != 2) goto L17;
            int r4 = 0;
        L9:
            if (r4 >= r7.length) goto L14;
            if (r7[r4] != EntranceShowPresenter.Gf(this.a)[r4]) goto L12;
            r4 = r4 + 1;
            goto L9
        L12:
            r3 = true;
        L15:
            if (r3 == false) goto L18;
            EntranceShowPresenter.Hf(this.a, r7);
            goto L18
        L14:
            r3 = false;
            goto L15
        }
    }

    class f implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ EntranceShowPresenter c;

        f(EntranceShowPresenter r1, SVGAImageView r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            EntranceShowPresenter.Mf(this.c, this.b, this.a);
        }

        public void a(String r2, Object... r3) {
            EntranceShowPresenter.Mf(this.c, r2, this.a);
        }
    }

    class g extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ EntranceShowPresenter d;

        g(EntranceShowPresenter r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, String r3, boolean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void k(g r0) {
            r0.l();
        }

        private /* synthetic */ void l() {
            EntranceShowPresenter.zf(this.d);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r3) {
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onPlayComplete ", new Object[0]);
            if (EntranceShowPresenter.xf(this.d) == null) goto L5;
            EntranceShowPresenter.xf(this.d).gc();
        L5:
            EntranceShowPresenter.yf(this.d, null);
            com.yy.base.taskexecutor.u.X(new v(this), 500);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            EntranceShowPresenter.zf(this.d);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r5, int r6, int r7, int r8) {
            boolean r9 = false;
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onPlayFirstFrameShow ", new Object[0]);
            EntranceShowPresenter r10 = this.d;
            EntranceShowPresenter.Of(r10, EntranceShowPresenter.Nf(r10), this.a, this.b);
            EntranceShowPresenter r11 = this.d;
            boolean r12 = this.c;
            if (this.a.a != com.yy.appbase.account.b.n()) goto L5;
            r9 = true;
        L5:
            EntranceShowPresenter.wf(r11, r12, r9);
        }
    }

    class h implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ EntranceShowPresenter f;

        h(EntranceShowPresenter r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, SVGAImageView r3, boolean r4, String r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, String r4, Object... r5) {
            EntranceShowPresenter.Af(this.f, this.a, this.d, this.b, this.c);
        }

        public void a(String r4, Object... r5) {
            EntranceShowPresenter.Af(this.f, this.a, r4, this.b, this.c);
        }
    }

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ EntranceShowPresenter c;

        i(EntranceShowPresenter r1, SVGAImageView r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.c("FTEntranceShow_EntranceShowPresenter", "loadSvga onFailed", r4, new Object[0]);
            EntranceShowPresenter.Cf(this.c, this.b, this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            EntranceShowPresenter.Bf(this.c, this.a, false, false);
        }
    }

    class j extends com.yy.appbase.callback.g {
        final /* synthetic */ EntranceShowPresenter a;

        j(EntranceShowPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(j r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            this.a.x5();
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("entrance_show");
            com.yy.base.taskexecutor.u.W(new w(this));
        }
    }

    class k implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ EntranceShowPresenter e;

        k(EntranceShowPresenter r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, SVGAImageView r3, boolean r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.c("FTEntranceShow_EntranceShowPresenter", "loadSvga onFailed", r4, new Object[0]);
            EntranceShowPresenter.Cf(this.e, this.d, this.b);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            EntranceShowPresenter.Df(this.e, r5, this.a, this.b, this.c);
        }
    }

    class l implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ EntranceShowPresenter b;

        l(EntranceShowPresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.B(new File(this.a));
        }
    }

    private static class m implements com.yy.hiyo.channel.component.profile.entranceshow.listener.a {
        private final WeakReference<com.yy.hiyo.channel.component.profile.entranceshow.listener.a> a;

        public m(com.yy.hiyo.channel.component.profile.entranceshow.listener.a r2) {
            this.a = new WeakReference(r2);
        }

        @Override // com.yy.hiyo.channel.component.profile.entranceshow.listener.a
        public void a(com.yy.hiyo.channel.component.profile.entranceshow.data.a r2) {
            com.yy.hiyo.channel.component.profile.entranceshow.listener.a r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    static {
        K = new q();
    }

    public EntranceShowPresenter() {
        this.h = new LinkedList();
        this.l = false;
        this.n = new int[2];
        this.o = false;
        this.y = false;
        this.A = true;
        this.C = new ArrayList();
        this.E = 0;
        this.F = false;
        this.G = null;
        this.H = new d(this);
        this.I = new b(this);
        this.f937J = new n(this);
    }

    static /* synthetic */ void Af(EntranceShowPresenter r0, com.yy.hiyo.channel.component.profile.entranceshow.data.a r1, String r2, SVGAImageView r3, boolean r4) {
        r0.og(r1, r2, r3, r4);
    }

    private void Ag(com.yy.hiyo.channel.component.profile.entranceshow.data.a r16, @NonNull EntranceShowConfigBean r17) {
        this.u = true;
        if (com.yy.base.g.a() != 1) goto L5;
        SparseArray<InShowResourceUrl> r1 = r17.c();
        ResourceType r2 = ResourceType.ResourceTypeWebp;
    L6:
        InShowResourceUrl r3 = r1.get(r2.getValue());
        if (r3 != null) goto L9;
    L10:
        r3 = r17.c().get(ResourceType.ResourceTypeSVGA.getValue());
    L11:
        if (r3 != null) goto L13;
    L15:
        x5();
        return;
    L13:
        if (com.yy.base.utils.r.e(r3.url) == true) goto L15;
        vg(true, r16.c, r16.b, r3.url, Wf(r16.e), null, false, 0, ag(r16), r16.a, r17.f());
        return;
    L9:
        if (com.yy.base.utils.r.e(r3.url) == false) goto L11;
    L5:
        r1 = r17.c();
        r2 = ResourceType.ResourceTypeSVGA;
        goto L6
    }

    static /* synthetic */ void Bf(EntranceShowPresenter r0, SVGAImageView r1, boolean r2, boolean r3) {
        r0.Ng(r1, r2, r3);
    }

    static /* synthetic */ void Cf(EntranceShowPresenter r0, String r1, SVGAImageView r2) {
        r0.Og(r1, r2);
    }

    private void Cg(FamilyCallNotify r4) {
        if (this.k == null) goto L6;
        Pf(com.yy.hiyo.channel.component.profile.entranceshow.data.a.b(r4));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "call_special_effects_show").p("level", "" + r4.family_lv));
        return;
    }

    static /* synthetic */ void Df(EntranceShowPresenter r0, com.opensource.svgaplayer.z r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, SVGAImageView r3, boolean r4) {
        r0.tg(r1, r2, r3, r4);
    }

    private void Dg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r14) {
        int r1 = r14.i;
        if (r1 != CallEffectStyle.CALL_EFFECT_STYLE_MIDDLE.getValue()) goto L7;
        float r2 = 0.4722222f;
    L5:
        Jg(r14, r2, r14.g, false);
        return;
    L7:
        if (r1 != CallEffectStyle.CALL_EFFECT_STYLE_BIG.getValue()) goto L9;
        r2 = 0.6111111f;
        goto L5
    L9:
        vg(true, r14.c, r14.b, r14.g, null, x0.k(R.string.tips_family_call_content), true, w0.d(307.0f), ag(r14), r14.a, false);
    }

    static /* synthetic */ EntranceShowView Ef(EntranceShowPresenter r0) {
        return r0.i;
    }

    private void Eg(final com.yy.hiyo.channel.component.profile.entranceshow.data.a r4, @NonNull final EntranceShowConfigBean r5) {
        this.u = true;
        FullScreenEntranceShowView r0 = new FullScreenEntranceShowView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        r0.setOnFinished(new r(this));
        r0.setOnStart(new s(this, r5, r4));
        this.k.addView(r0, -1, -1);
        r0.t3(r4, r5);
    }

    static /* synthetic */ boolean Ff(EntranceShowPresenter r0, boolean r1) {
        r0.A = r1;
        return r1;
    }

    private void Fg(ViewGroup r3, com.yy.hiyo.channel.component.profile.entranceshow.data.a r4, String r5) {
        VideoFlashView r0 = new VideoFlashView(r3.getContext());
        this.j = r0;
        r0.lc(r4, r5);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(w0.d(280.0f), w0.d(34.0f));
        r6.gravity = 81;
        r6.bottomMargin = w0.d(13.0f);
        this.j.setAlpha(0.0f);
        r3.addView(this.j, r6);
        this.j.startAnim();
    }

    static /* synthetic */ int[] Gf(EntranceShowPresenter r0) {
        return r0.n;
    }

    private void Gg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, EntranceShowConfigBean r3) {
        zg(r2, r3, 0.4722222f);
    }

    static /* synthetic */ int[] Hf(EntranceShowPresenter r0, int[] r1) {
        r0.n = r1;
        return r1;
    }

    private void Hg() {
        if (this.F == true) goto L8;
        int r0 = this.E;
        if (r0 >= 5) goto L9;
        this.F = true;
        this.E = r0 + 1;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).kf(new com.yy.hiyo.channel.anchorfansclub.floatmsg.e());
        d1.w("key_solo_show_setting_guide" + com.yy.appbase.account.b.n(), this.E);
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showSoloSettingGuide soloSwitchGuideTime %s", new Object[]{Integer.valueOf(this.E)});
        return;
    L9:
        return;
    }

    static /* synthetic */ int If(EntranceShowPresenter r0, int r1) {
        r0.t = r1;
        return r1;
    }

    private void Ig(com.yy.hiyo.channel.component.profile.entranceshow.data.a r17, @NonNull EntranceShowConfigBean r18) {
        InShowResourceUrl r1 = r18.c().get(ResourceType.ResourceTypePng.getValue());
        if (r1 != null) goto L5;
    L7:
        x5();
        return;
    L5:
        if (com.yy.base.utils.r.e(r1.url) == true) goto L7;
        vg(true, r17.c, r17.b, r1.url, Wf(r17.e), null, false, 0, ag(r17), r17.a, r18.f());
    }

    static /* synthetic */ boolean Jf(EntranceShowPresenter r0) {
        return r0.o;
    }

    private void Jg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r8, float r9, String r10, boolean r11) {
        Tf(r9, r8.f);
        YYSvgaImageView r4 = new YYSvgaImageView(this.k.getContext());
        r4.setLoops(1);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        this.w.addView(r4, r0);
        this.u = true;
        Yf().v(r10, new h(this, r8, r4, r11, r10));
    }

    static /* synthetic */ boolean Kf(EntranceShowPresenter r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    private void Kg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r4) {
        String r5 = r4.g;
        Sf(1.0f, 0);
        this.u = true;
        YYSvgaImageView r1 = new YYSvgaImageView(this.k.getContext());
        r1.setLoops(1);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        this.w.addView(r1, r0);
        Yf().v(r5, new f(this, r1, r5));
    }

    static /* synthetic */ void Lf(EntranceShowPresenter r0) {
        r0.ug();
    }

    private void Lg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r8, float r9, String r10, String r11, boolean r12) {
        Tf(r9, false);
        this.u = true;
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("entrance_show");
        if (this.x == null) goto L6;
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "showVideo last play is not finish?", new Object[0]);
        this.x.destroy();
    L6:
        if (ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class) != null) goto L8;
    L10:
        boolean r0 = false;
    L11:
        AlphaVideoPlayer r2 = new AlphaVideoPlayer();
        this.x = r2;
        r2.O(true);
        if (r8.a != com.yy.appbase.account.b.n()) goto L14;
        r0 = true;
    L14:
        this.x.P(true ^ r0);
        this.x.G(this.w, r10, false, new g(this, r8, r11, r12));
        return;
    L8:
        if (((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D_VOICE) == false) goto L10;
        r0 = true;
        goto L11
    }

    static /* synthetic */ void Mf(EntranceShowPresenter r0, String r1, SVGAImageView r2) {
        r0.pg(r1, r2);
    }

    private void Mg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r5, EntranceShowConfigBean r6, float r7) {
        Tf(r7, r5.f);
        boolean r8 = true;
        this.u = true;
        WebpMountView r0 = new WebpMountView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        r0.setOnFinished(new o(this));
        this.w.addView(r0, -1, -1);
        r0.r3(r5, r6);
        boolean r9 = r6.f();
        if (r5.a == com.yy.appbase.account.b.n()) goto L6;
        r8 = false;
    L6:
        Rf(r9, r8);
    }

    static /* synthetic */ YYFrameLayout Nf(EntranceShowPresenter r0) {
        return r0.w;
    }

    private void Ng(SVGAImageView r1, boolean r2, boolean r3) {
        Rf(r2, r3);
        r1.A();
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("entrance_show");
        r1.setCallback(new j(this));
    }

    static /* synthetic */ void Of(EntranceShowPresenter r0, ViewGroup r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, String r3) {
        r0.Fg(r1, r2, r3);
    }

    private void Og(String r3, SVGAImageView r4) {
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("entrance_show");
        rg(r3);
        r4.I();
        x5();
    }

    private void Pf(com.yy.hiyo.channel.component.profile.entranceshow.data.a r5) {
        if (bf().t() == true) goto L7;
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "addEntranceShow page is not visible", new Object[0]);
        return;
    L7:
        if (dg() == false) goto L10;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "addEntranceShow 配置屏蔽 %d", new Object[]{Integer.valueOf(r5.k)});
        return;
    L10:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "addEntranceShow %s", new Object[]{r5});
        Zf().a(r5, this.h.size());
    }

    private int Pg(int r2) {
        int r3 = r2 + this.p;
        int r0 = this.r;
        if (r3 > r0) goto L5;
        return r3;
    L5:
        return r0;
    }

    private void Rf(boolean r3, boolean r4) {
        if (ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class) != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r4 == true) goto L10;
        if (r0 == true) goto L10;
        return;
    L10:
        if (r3 == false) goto L14;
        c0.a.a(1000);
        Hg();
        return;
    L14:
        return;
    L5:
        if (((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D_VIBRATE) == false) goto L7;
        r0 = true;
        goto L8
    }

    private void Sf(float r3, int r4) {
        ViewGroup r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        YYFrameLayout r1 = this.w;
        if (r1 == null) goto L8;
        r0.removeView(r1);
        this.w = null;
    L8:
        this.w = new YYFrameLayout(this.k.getContext());
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, (int) (a1.f().m() * r3));
        if (r4 != 1) goto L12;
        r2.addRule(15);
    L14:
        this.k.addView(this.w, r2);
        return;
    L12:
        if (r4 != 2) goto L14;
        r2.topMargin = com.yy.appbase.f.k;
        goto L14
    }

    private void Tf(float r1, boolean r2) {
        if (r2 == false) goto L4;
        int r3 = 1;
    L5:
        Sf(r1, r3);
        return;
    L4:
        r3 = 2;
        goto L5
    }

    private void Uf() {
        VideoFlashView r0 = this.j;
        if (r0 == null) goto L5;
        r0.gc();
    L5:
        this.j = null;
        AlphaVideoPlayer r1 = this.x;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        this.x = null;
        x5();
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("entrance_show");
    }

    @Nullable
    private ChannelNotifyInterceptorConfig Vf() {
        ChannelNotifyInterceptorConfig r0 = this.D;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_NOTIFY_INTERCEPTOR);
        if ((r1 instanceof ChannelNotifyInterceptorConfig) == true) goto L8;
        return null;
    L8:
        return (ChannelNotifyInterceptorConfig) r1;
    }

    private h0 Wf(int r2) {
        com.yy.hiyo.channel.base.service.l r0 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Si(r2);
    }

    private ResDownloadUtils Yf() {
        if (this.z != null) goto L6;
        this.z = ResDownloadUtils.p(com.yy.base.utils.filestorage.b.l().m("svga-gift").getAbsolutePath());
    L6:
        return this.z;
    }

    private com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.profile.entranceshow.data.a> Zf() {
        if (this.G != null) goto L6;
        this.G = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("entrance_show", this.H);
    L6:
        return this.G;
    }

    private List<e2> ag(com.yy.hiyo.channel.component.profile.entranceshow.data.a r3) {
        if (ServiceManagerProxy.d() != null) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.service.l.class)).OE(r3.h);
    }

    private boolean cg(@Nullable EntranceShowConfigBean r3) {
        if (r3 != null) goto L4;
    L8:
        return false;
    L4:
        if (r3.d() != EntranceShowConfigBean.ShowType.ShowTypeFullScreenMount) goto L6;
    L7:
        return true;
    L6:
        if (r3.d() != EntranceShowConfigBean.ShowType.ShowTypeBigMount) goto L8;
        goto L7
    }

    private boolean dg() {
        ChannelNotifyInterceptorConfig r0 = Vf();
        if (r0 == null) goto L12;
        ChannelNotifyInterceptorConfig.Config r1 = r0.a("net.ihago.money.api.inshow");
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.getBlackPluginType().contains(Integer.valueOf(B())) == true) goto L9;
        return false;
    L9:
        if (r1.getRemoveUi() == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    private boolean eg() {
        return getChannel().U2().a(new com.yy.hiyo.channel.component.profile.entranceshow.l());
    }

    private static /* synthetic */ Boolean fg(com.yy.hiyo.channel.base.service.v r0) {
        return Boolean.valueOf(r0 instanceof com.yy.hiyo.channel.component.profile.entranceshow.d);
    }

    private /* synthetic */ Unit gg(FamilyCallNotify r2) {
        if (isDestroyed() == true) goto L9;
        if (r2 == null) goto L9;
        Cg(r2);
        return Unit.a;
    L9:
        return Unit.a;
    }

    private /* synthetic */ Unit hg() {
        x5();
        return null;
    }

    private /* synthetic */ void ig(com.yy.hiyo.channel.component.profile.entranceshow.data.a r8, Long r9) {
        boolean r0 = com.yy.appbase.extensions.f.i(((g0) ServiceManagerProxy.getService(g0.class)).u3(r8.a));
        if (r9.longValue() == 0) goto L10;
        if (r0 == false) goto L10;
        this.u = true;
        EntranceShow3DView r1 = new EntranceShow3DView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.v = r1;
        this.k.addView(r1, -1, -1);
        this.v.L3(r8, new u(this));
        String r2 = "1";
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_expose").p("other_uid", String.valueOf(r8.a)).p("if_soloshow", "1").p("room_id", e()).p("soloshow_page_source", "5");
        if (com.yy.appbase.account.b.n() == r8.a) goto L9;
        r2 = "2";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("subject_object", r2).p("soloshow_id", "" + r9));
        return;
    L10:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "show3dShow uid = %s, personal close", new Object[]{Long.valueOf(r8.a)});
        x5();
    }

    public static /* synthetic */ Unit jf(EntranceShowPresenter r0) {
        return r0.lg();
    }

    private /* synthetic */ Unit jg() {
        x5();
        return null;
    }

    public static /* synthetic */ int kf(com.yy.hiyo.channel.component.profile.entranceshow.data.a r0, com.yy.hiyo.channel.component.profile.entranceshow.data.a r1) {
        return mg(r0, r1);
    }

    private /* synthetic */ Unit kg(EntranceShowConfigBean r4, com.yy.hiyo.channel.component.profile.entranceshow.data.a r5, Boolean r6) {
        boolean r7 = r4.f();
        if (r5.a != com.yy.appbase.account.b.n()) goto L5;
        boolean r8 = true;
    L6:
        Rf(r7, r8);
        return null;
    L5:
        r8 = false;
        goto L6
    }

    public static /* synthetic */ void lf(EntranceShowPresenter r0) {
        r0.removeView();
    }

    private /* synthetic */ Unit lg() {
        x5();
        return null;
    }

    public static /* synthetic */ void mf(EntranceShowPresenter r0, com.yy.hiyo.channel.component.profile.entranceshow.data.a r1) {
        r0.Pf(r1);
    }

    private static /* synthetic */ int mg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r0, com.yy.hiyo.channel.component.profile.entranceshow.data.a r1) {
        return r0.e() - r1.e();
    }

    public static /* synthetic */ Unit nf(EntranceShowPresenter r0, FamilyCallNotify r1) {
        return r0.gg(r1);
    }

    private void ng(String r3, String r4, SVGADynamicEntity r5) {
        com.yy.base.imageloader.g.H(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r3, new a(this, r3, r5, r4));
    }

    private void og(com.yy.hiyo.channel.component.profile.entranceshow.data.a r8, String r9, SVGAImageView r10, boolean r11) {
        com.yy.framework.core.ui.svga.i.l(r10, r9, new k(this, r8, r10, r11, r9));
    }

    public static /* synthetic */ Unit pf(EntranceShowPresenter r0, EntranceShowConfigBean r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, Boolean r3) {
        return r0.kg(r1, r2, r3);
    }

    private void pg(String r2, SVGAImageView r3) {
        com.yy.framework.core.ui.svga.i.l(r3, r2, new i(this, r3, r2));
    }

    public static /* synthetic */ void qf(EntranceShowPresenter r0, com.yy.hiyo.channel.component.profile.entranceshow.data.a r1, Long r2) {
        r0.ig(r1, r2);
    }

    private void removeView() {
        ViewGroup r0 = this.k;     // Catch: Exception -> L18
        if (r0 == null) goto L7;
        EntranceShowView r1 = this.i;     // Catch: Exception -> L18
        if (r1 == null) goto L7;
        r0.removeView(r1);     // Catch: Exception -> L18
    L7:
        ViewGroup r2 = this.k;     // Catch: Exception -> L18
        if (r2 == null) goto L13;
        YYFrameLayout r3 = this.w;     // Catch: Exception -> L18
        if (r3 == null) goto L13;
        r2.removeView(r3);     // Catch: Exception -> L18
    L13:
        if (this.k == null) goto L21;
        EntranceShow3DView r4 = this.v;     // Catch: Exception -> L18
        if (r4 == null) goto L25;
        r4.setOnFinishCallback(null);     // Catch: Exception -> L18
        this.k.removeView(this.v);     // Catch: Exception -> L18
        this.v = null;     // Catch: Exception -> L18
        return;
    L25:
        return;
    L21:
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.c("FTEntranceShow_EntranceShowPresenter", "removeView", e, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L26;
        throw e;
    }

    public static /* synthetic */ Unit rf(EntranceShowPresenter r0) {
        return r0.hg();
    }

    private void rg(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (r4.startsWith("http") == true) goto L9;
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "removeBadCache maybe file bad delete cache file %s", new Object[]{r4});
        com.yy.base.taskexecutor.u.q(new l(this, r4));
        return;
    }

    public static /* synthetic */ Boolean sf(com.yy.hiyo.channel.base.service.v r0) {
        return fg(r0);
    }

    public static /* synthetic */ Unit tf(EntranceShowPresenter r0) {
        return r0.jg();
    }

    private void tg(com.opensource.svgaplayer.z r19, com.yy.hiyo.channel.component.profile.entranceshow.data.a r20, SVGAImageView r21, boolean r22) {
        SVGADynamicEntity r3 = new SVGADynamicEntity();
        String r4 = r20.b;
        String r5 = r20.c;
        if (r20.f == false) goto L5;
        r4 = com.yy.appbase.util.x.b(r20.b, 6) + " " + x0.k(R.string.tips_family_call_content);
        String r6 = "cover";
        String r7 = "title";
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L9;
        ng(r5 + x1.s(75), r6, r3);
    L9:
        h0 r8 = Wf(r20.e);
        if (r8 != null) goto L12;
    L14:
        TextPaint r12 = new TextPaint();
        r12.setColor(-1);
        r12.setTextSize(w0.d(9.0f));
        float r9 = w0.d(60.0f);
        if (r20.f == false) goto L17;
        r9 = w0.d(150.0f);
    L17:
        String r10 = (String) TextUtils.ellipsize(r4, r12, r9, TextUtils.TruncateAt.END);
        r3.q(new StaticLayout(r10, 0, r10.length(), r12, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), r7);
        r21.setImageDrawable(new com.opensource.svgaplayer.h(r19, r3));
        if (r20.a != com.yy.appbase.account.b.n()) goto L20;
        boolean r1 = true;
    L21:
        Ng(r21, r22, r1);
        return;
    L20:
        r1 = false;
        goto L21
    L12:
        if (p1.G(r8.g()) == false) goto L14;
        ng(r8.g(), "medal", r3);
        goto L14
    L5:
        r6 = "head";
        r7 = "nickname";
        goto L7
    }

    static /* synthetic */ LinkedList uf(EntranceShowPresenter r0) {
        return r0.h;
    }

    private void ug() {
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "setEntranceShowAddListener, hadChatViewLocation %s, cid %s, mIsSettingListener %s", new Object[]{Boolean.valueOf(this.o), e(), Boolean.valueOf(this.y)});
        if (this.y == false) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        if (this.o == false) goto L12;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "setEntranceShowAddListener setEntranceShowAddListener, %s", new Object[]{e()});
        EntranceShowManager.INSTANCE.setEntranceShowAddListener(e(), new m(this.f937J));
        this.y = true;
        return;
    }

    static /* synthetic */ Comparator vf() {
        return K;
    }

    private void vg(boolean r15, String r16, String r17, String r18, h0 r19, String r20, boolean r21, int r22, List<e2> r23, long r24, boolean r26) {
        int r1 = r22;
        if (this.k != null) goto L6;
        return;
    L6:
        if (this.i != null) goto L8;
        EntranceShowView r2 = new EntranceShowView(this.k.getContext());
        this.i = r2;
        r2.setEntranceShowViewCallback(this);
    L8:
        EntranceShowView r3 = this.i;
        if (r1 > 0) goto L12;
        r1 = this.t;
    L12:
        boolean r4 = false;
        r3.qc(Pg(r1), 0, r15, r21);
        this.i.setAlpha(0.0f);
        this.u = true;
        this.k.removeView(this.i);
        this.k.addView(this.i);
        this.i.uc(r16, r17, r18, r19, r20, r23, r24);
        if (r24 != com.yy.appbase.account.b.n()) goto L15;
        r4 = true;
    L15:
        Rf(r26, r4);
    }

    static /* synthetic */ void wf(EntranceShowPresenter r0, boolean r1, boolean r2) {
        r0.Rf(r1, r2);
    }

    private void wg() {
        if (ServiceManagerProxy.d() == null) goto L6;
        ((f0) ServiceManagerProxy.d().U(f0.class)).np().j(mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new com.yy.hiyo.channel.component.profile.entranceshow.m(this)));
        return;
    }

    static /* synthetic */ VideoFlashView xf(EntranceShowPresenter r0) {
        return r0.j;
    }

    static /* synthetic */ VideoFlashView yf(EntranceShowPresenter r0, VideoFlashView r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void zf(EntranceShowPresenter r0) {
        r0.Uf();
    }

    private void zg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r13, @NonNull EntranceShowConfigBean r14, float r15) {
        this.u = true;
        if (com.yy.base.g.a() != 3) goto L8;
        if (AlphaVideoPlayer.F() == false) goto L8;
        SparseArray<InShowResourceUrl> r1 = r14.c();
        ResourceType r4 = ResourceType.ResourceTypeMP4;
    L10:
        InShowResourceUrl r2 = r1.get(r4.getValue());
        if (r2 != null) goto L15;
    L16:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showBigMountNew not match and get svga", new Object[0]);
        r2 = r14.c().get(ResourceType.ResourceTypeSVGA.getValue());
    L17:
        if (r2 != null) goto L19;
    L20:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showBigMountNew not match and get webp", new Object[0]);
        r2 = r14.c().get(ResourceType.ResourceTypeWebp.getValue());
    L21:
        if (r2 == null) goto L25;
        if (com.yy.base.utils.r.e(r2.url) == true) goto L25;
    L27:
        if (r2 != null) goto L29;
    L39:
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "config illegal %s", new Object[]{r13});
        x5();
        return;
    L29:
        if (com.yy.base.utils.r.e(r2.url) == true) goto L39;
        int r6 = c.b[ResourceType.fromValue(r2.resource_type.intValue()).ordinal()];
        if (r6 == 1) goto L37;
        if (r6 == 2) goto L36;
        if (r6 != 3) goto L38;
        Mg(r13, r14, r15);
    L38:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showBigMountNew type %s, url %s", new Object[]{r2.resource_type, r2.url});
        return;
    L36:
        Jg(r13, r15, r2.url, r14.f());
        goto L38
    L37:
        Lg(r13, r15, r2.url, r14.a(), r14.f());
    L25:
        if (r14.c().size() <= 0) goto L27;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showBigMountNew not match and get first", new Object[0]);
        r2 = r14.c().valueAt(0);
        goto L27
    L19:
        if (com.yy.base.utils.r.e(r2.url) == false) goto L21;
    L15:
        if (com.yy.base.utils.r.e(r2.url) == false) goto L17;
    L8:
        if (com.yy.base.g.a() != 2) goto L11;
        r1 = r14.c();
        r4 = ResourceType.ResourceTypeSVGA;
        goto L10
    L11:
        com.yy.base.g.a();
        r1 = r14.c();
        r4 = ResourceType.ResourceTypeWebp;
        goto L10
    }

    public void Bg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r16) {
        if (this.k != null) goto L5;
        return;
    L5:
        if (this.l == true) goto L53;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showEntranceView %s", new Object[]{r16});
        if (r16.f == false) goto L10;
        Dg(r16);
        return;
    L10:
        int r3 = r16.k;
        if (r3 != 2) goto L14;
        Kg(r16);
        return;
    L14:
        if (r3 != 3) goto L16;
        yg(r16);
        return;
    L16:
        EntranceShowConfigBean r4 = EntranceShowManager.INSTANCE.getEntranceShowConfigById(r16.d);
        if (ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class) != null) goto L19;
    L21:
        boolean r1 = false;
    L22:
        if (r4 == null) goto L41;
        if (r1 == false) goto L25;
    L27:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "showEntranceView showBean type: %s, phoneType: %d", new Object[]{r4.d(), Integer.valueOf(com.yy.base.g.a())});
        switch(c.a[r4.d().ordinal()]) {
            case 1: goto L36;
            case 2: goto L36;
            case 3: goto L34;
            case 4: goto L33;
            case 5: goto L32;
            case 6: goto L31;
            case 7: goto L30;
            default: goto L51;
        };
    L30:
        Ig(r16, r4);
        return;
    L31:
        Ag(r16, r4);
        return;
    L32:
        Eg(r16, r4);
        return;
    L33:
        zg(r16, r4, 0.6111111f);
        return;
    L34:
        Gg(r16, r4);
        return;
    L51:
        return;
    L36:
        if (r4.d() != EntranceShowConfigBean.ShowType.ShowTypeBigArea) goto L38;
        boolean r2 = true;
    L39:
        vg(r2, r16.c, r16.b, r4.e(), Wf(r16.e), null, false, 0, ag(r16), r16.a, r4.f());
        return;
    L38:
        r2 = false;
        goto L39
    L25:
        if (r16.a == com.yy.appbase.account.b.n()) goto L27;
    L41:
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "config is null, notify %s soloShowOpen %s", new Object[]{r16, Boolean.valueOf(r1)});
        this.u = false;
        qg();
        return;
    L19:
        if (((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D) == false) goto L21;
        r1 = true;
        goto L22
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L10;
        xg(ef().getExtLayer());
        ug();
        wg();
        if (ra.a("entrance_show") == true) goto L7;
        return;
    L7:
        if (this.B != null) goto L12;
        x r3 = new x(this.f937J);
        this.B = r3;
        r3.e();
        return;
    L12:
        return;
    }

    public void Qf(boolean r4) {
        com.yy.base.logger.m.d("FTEntranceShow_EntranceShowPresenter", "changeLandBlockShow b:%s", new Object[]{Boolean.valueOf(r4)});
        this.l = r4;
    }

    public com.yy.hiyo.channel.cbase.publicscreen.callback.k Xf() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.component.profile.entranceshow.listener.b
    public void Z2() {
        com.yy.base.taskexecutor.u.X(this.I, 1670);
    }

    public void bg(String r1) {
        sg(r1);
        this.m = new e(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r5) {
        super.mo751if(r5);
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "onInit %s", new Object[]{e()});
        bg(getChannel().e());
        ((IPublicScreenModulePresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IPublicScreenModulePresenter.class)).pf().j9(Xf());
        this.p = w0.d(50.0f);
        this.q = w0.g(com.yy.base.g.b);
        int r6 = w0.d(80.0f);
        this.s = r6;
        this.r = (this.q - r6) - this.p;
        this.E = d1.l("key_solo_show_setting_guide" + com.yy.appbase.account.b.n(), 0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        x r0 = this.B;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        Zf().destroy();
        AlphaVideoPlayer r1 = this.x;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        this.x = null;
        com.yy.base.taskexecutor.u.W(new p(this));
        EntranceShowManager.INSTANCE.setEntranceShowAddListener(e(), null);
        com.yy.base.taskexecutor.u.Z(this.I);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    protected void qg() {
        com.yy.base.featurelog.d.b("FTEntranceShow_EntranceShowPresenter", "next size %s, isDestroyed() %s, mEntranceShow %s, canAnimate %s", new Object[]{Integer.valueOf(this.h.size()), Boolean.valueOf(isDestroyed()), Boolean.valueOf(this.u), Boolean.valueOf(this.A)});
        if (isDestroyed() == false) goto L7;
        this.h.clear();
        return;
    L7:
        if (this.u == false) goto L11;
        com.yy.base.featurelog.d.b("FTEntranceShow_EntranceShowPresenter", "mEntranceShow is true ,return", new Object[0]);
        return;
    L11:
        if (this.A == true) goto L14;
        com.yy.base.featurelog.d.b("FTEntranceShow_EntranceShowPresenter", "mEntranceShow canAnimate is false ,return %d", new Object[]{Integer.valueOf(this.h.size())});
        return;
    L14:
        com.yy.hiyo.channel.component.profile.entranceshow.data.a r8 = this.h.peek();
        if (r8 != null) goto L17;
        return;
    L17:
        if (cg(EntranceShowManager.INSTANCE.getEntranceShowConfigById(r8.d)) == false) goto L24;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "next ComposeQueue", new Object[0]);
        this.u = true;
        com.yy.hiyo.channel.base.service.u r0 = getChannel().U2();
        WeakReference r5 = new WeakReference(this);
        WeakReference r6 = new WeakReference(this.C);
        WeakReference r7 = new WeakReference(this.h);
        if (r8.a != com.yy.appbase.account.b.n()) goto L21;
        int r9 = -128;
    L22:
        r0.b(new com.yy.hiyo.channel.component.profile.entranceshow.d(r5, r6, r7, r8, r9));
        return;
    L21:
        r9 = 0;
        goto L22
    L24:
        if (eg() == true) goto L26;
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "next normal", new Object[0]);
        this.h.remove(r8);
        Bg(r8);
        return;
    L26:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "next waiting ComposeQueue", new Object[0]);
    }

    public void sg(String r2) {
        EntranceShowManager.INSTANCE.requestEntranceShowConfig(r2);
    }

    @Override // com.yy.hiyo.channel.component.profile.entranceshow.listener.b
    public void x5() {
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "removeShowView %s", new Object[]{e()});
        com.yy.base.taskexecutor.u.Z(this.I);
        removeView();
        ArrayList<Runnable> r0 = this.C;
        if (r0 == null) goto L9;
        Iterator<Runnable> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().run();
        goto L6
    L8:
        this.C.clear();
    L9:
        this.u = false;
        qg();
    }

    public void xg(ViewGroup r1) {
        this.k = r1;
    }

    protected void yg(final com.yy.hiyo.channel.component.profile.entranceshow.data.a r9) {
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "show3dShow uid = " + r9.a, new Object[0]);
        if (r9.a == com.yy.appbase.account.b.n()) goto L6;
        x5();
        return;
    L6:
        com.duowan.hiyo.virtualscene.base.d r0 = (com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class);
        if (r0 == null) goto L13;
        if (r0.SM() == true) goto L13;
        x5();
        return;
    L13:
        if (hf() == true) goto L16;
        x5();
        return;
    L16:
        com.duowan.hiyo.soloshow.base.e r1 = (com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class);
        boolean r2 = r1.QL(SoloSceneType.PARTY_2D);
        lb.a r4 = lb.b;
        if (r4.b(cf()) == false) goto L19;
    L24:
        boolean r5 = true;
    L25:
        if (r2 == false) goto L30;
        if (r5 == true) goto L30;
        r1.UN(r9.a, new t(this, r9));
        return;
    L30:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowPresenter", "show3dShow uid = %s, scene close", new Object[]{Long.valueOf(r9.a)});
        x5();
        return;
    L19:
        if (B() == 102) goto L24;
        if (r4.c(B()) == true) goto L24;
        r5 = false;
        goto L25
    }
}
