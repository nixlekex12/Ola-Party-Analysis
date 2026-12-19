package com.yy.game.gamemodule.pkgame.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.gamemodule.pkgame.tools.ui.PkGameToolAnimQueue;
import com.yy.game.gamemodule.pkgame.tools.ui.PkGameToolAnimView;
import com.yy.game.gamemodule.pkgame.tools.ui.PkGameToolEntryView;
import com.yy.game.gamemodule.pkgame.tools.ui.PkGameToolResultBar;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.extensions.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.sequences.Sequence;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolsUiService implements com.yy.game.gamemodule.pkgame.tools.b {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @NotNull
    private PkGameToolAnimQueue b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AvatarAlign.values().length];
            r0[AvatarAlign.Center.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[AvatarAlign.ContentLeft.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ AbsGameWindow a;
        final /* synthetic */ PkGameToolsUiService b;

        public b(AbsGameWindow r1, PkGameToolsUiService r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            m.l("PkGameToolsUiService", "showEntryIconAt parent:" + this.a, new Object[0]);
            RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
            Context r3 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r3, "parent.context");
            PkGameToolEntryView r2 = new PkGameToolEntryView(r3, null, 2, 0 == true ? 1 : 0);
            this.a.getBaseLayer().addView(r2, r1);
            PkGameToolsUiService.d(this.b, new PkGameToolAnimQueue());
            if (ViewCompat.a0(r2) == false) goto L8;
            PkGameToolsUiService.b(this.b).d(((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M());
            if (ViewCompat.a0(r2) == true) goto L7;
            PkGameToolsUiService.b(this.b).a();
            PkGameToolsUiService.d(this.b, new PkGameToolAnimQueue());
            ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).n4();
        L10:
            ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).Zx();
            return;
        L7:
            View.OnAttachStateChangeListener r4 = new d(r2, this.b);
        L9:
            r2.addOnAttachStateChangeListener(r4);
            goto L10
        L8:
            r4 = new c(r2, this.b, r2);
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ PkGameToolsUiService b;
        final /* synthetic */ PkGameToolEntryView c;

        public c(View r1, PkGameToolsUiService r2, PkGameToolEntryView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            PkGameToolsUiService.b(this.b).d(((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M());
            PkGameToolEntryView r4 = this.c;
            if (ViewCompat.a0(r4) == true) goto L5;
            PkGameToolsUiService.b(this.b).a();
            PkGameToolsUiService.d(this.b, new PkGameToolAnimQueue());
            ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).n4();
            return;
        L5:
            r4.addOnAttachStateChangeListener(new d(r4, this.b));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }
    }

    @SourceDebugExtension
    public static final class d implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ PkGameToolsUiService b;

        public d(View r1, PkGameToolsUiService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            PkGameToolsUiService.b(this.b).a();
            PkGameToolsUiService.d(this.b, new PkGameToolAnimQueue());
            ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).n4();
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function0 a;
        final /* synthetic */ YYPlaceHolderView b;

        public e(Function0 r1, YYPlaceHolderView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PkGameTools r0 = ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M();
            List<com.yy.game.gamemodule.pkgame.tools.g> r1 = r0.getReceiveList();
            LinkedHashMap r2 = new LinkedHashMap();
            Iterator<T> r3 = r1.iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            Object r4 = r3.next();
            String r5 = ((com.yy.game.gamemodule.pkgame.tools.g) r4).h();
            Object r6 = r2.get(r5);
            if (r6 != null) goto L8;
            r6 = new ArrayList();
            r2.put(r5, r6);
        L8:
            ((List) r6).add(r4);
            goto L4
        L9:
            ArrayList r7 = new ArrayList(r2.size());
            Iterator r8 = r2.entrySet().iterator();
        L11:
            if (r8.hasNext() == false) goto L13;
            Map.Entry r9 = (Map.Entry) r8.next();
            r7.add(o.a(r.h0((List) r9.getValue()), Integer.valueOf(((List) r9.getValue()).size())));
            goto L11
        L13:
            ArrayList r10 = new ArrayList();
            Iterator r11 = r7.iterator();
        L15:
            if (r11.hasNext() == false) goto L19;
            Object r12 = r11.next();
            if (r0.getResultIdOrder().contains("" + ((com.yy.game.gamemodule.pkgame.tools.g) ((Pair) r12).getFirst()).c()) == false) goto L15;
            r10.add(r12);
            goto L15
        L19:
            List<Pair<com.yy.game.gamemodule.pkgame.tools.g, Integer>> r13 = r.J0(r10, new h(r0));
            if (r13.isEmpty() == false) goto L22;
        L25:
            this.a.invoke();
            return;
        L22:
            if (a1.f().e() < w0.d(620)) goto L25;
            Context r14 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(r14, "holder.context");
            PkGameToolResultBar r15 = new PkGameToolResultBar(r14, null, 2, null);
            this.b.c(r15);
            r15.setData(r13);
            u.X(new g(r15, this.a), r0.getResultBarDuration());
        }
    }

    static final class f implements Runnable {
        final /* synthetic */ PkGameToolResultBar a;
        final /* synthetic */ Function0<Unit> b;

        f(PkGameToolResultBar r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.E(this.a);
            this.b.invoke();
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ PkGameToolResultBar a;
        final /* synthetic */ Function0 b;

        public g(PkGameToolResultBar r1, Function0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewCompat.e(this.a).b(0.0f).r(new f(this.a, this.b)).o();
        }
    }

    @SourceDebugExtension
    public static final class h<T> implements Comparator {
        final /* synthetic */ PkGameTools a;

        public h(PkGameTools r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r7, T r8) {
            int r9 = this.a.getResultIdOrder().indexOf("" + ((com.yy.game.gamemodule.pkgame.tools.g) ((Pair) r7).getFirst()).c());
            int r0 = 100;
            if (r9 >= 0) goto L6;
            r9 = 100;
        L6:
            Integer r10 = Integer.valueOf(r9);
            int r11 = this.a.getResultIdOrder().indexOf("" + ((com.yy.game.gamemodule.pkgame.tools.g) ((Pair) r8).getFirst()).c());
            if (r11 < 0) goto L10;
            r0 = r11;
        L10:
            return kotlin.comparisons.a.d(r10, Integer.valueOf(r0));
        }
    }

    public PkGameToolsUiService() {
        this.a = new com.yy.base.event.kvo.helper.a(this);
        this.b = new PkGameToolAnimQueue();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a b(PkGameToolsUiService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(PkGameToolsUiService r0, boolean r1, com.yy.game.gamemodule.pkgame.tools.g r2, Location r3, Function0 r4) {
        r0.l(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void d(PkGameToolsUiService r0, PkGameToolAnimQueue r1) {
        r0.b = r1;
    }

    private final Location e(ViewGroup r2, boolean r3, com.yy.game.gamemodule.pkgame.tools.g r4, Location r5) {
        if (r4.k() != GamePropType.EGPT_SPOOF) goto L6;
        if (r3 == true) goto L6;
        return f(r2);
    L6:
        h(r5, CommonExtensionsKt.q(Integer.valueOf(Math.min(w0.i(), w0.f()))).intValue(), CommonExtensionsKt.q(Integer.valueOf(Math.max(w0.i(), w0.f()))).intValue());
        r5.setWidth(100);
        r5.setHeight(100);
        return r5;
    }

    private final Location f(ViewGroup r17) {
        int r5 = CommonExtensionsKt.q(Integer.valueOf(Math.min(r17.getMeasuredWidth(), r17.getMeasuredHeight()))).intValue();
        PkGameTools r0 = ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M();
        GidLocation r1 = r0.getBoss().getAvatarLocationMap().get(r0.getPkInfo().a());
        if (r1 == null) goto L6;
        Offset r2 = r1.getCenterAnimOffset();
        if (r2 == null) goto L6;
    L7:
        int r3 = CommonExtensionsKt.q(Integer.valueOf(r17.getMeasuredWidth() / 2)).intValue();
        return new Location(r2.getX() + r3, CommonExtensionsKt.q(Integer.valueOf(r17.getMeasuredHeight() / 2)).intValue() + r2.getY(), r5, r5, 0.0f, null, 0, null, 0, 0.0f, false, 2032, null);
    L6:
        r2 = new Offset(0, 0);
        goto L7
    }

    private final void h(Location r18, int r19, int r20) {
        Location.copy$default(r18, 0, 0, 0, 0, 0.0f, null, 0, null, 0, 0.0f, false, 2047, null);
        ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M().getPkInfo().a();
        float r0 = r20;
        float r2 = r19;
        float r1 = ((1.0f * r0) / r2) / 2.0f;
        AvatarAlign r4 = r18.getAlignY();
        AvatarAlign r5 = AvatarAlign.NONE;
        if (r4 != r5) goto L5;
        Location r6 = r18;
        int r7 = r20;
    L18:
        if (r18.getAlignX() != r5) goto L20;
    L34:
        m.l("PkGameToolsUiService", "modifyAvatarLocation dpRatio " + r1 + ", screenWidth " + r19 + ", screenHeight " + r7 + ", centerX " + r18.getCenterX() + ", centerY " + r18.getCenterY() + ", location " + r6, new Object[0]);
        return;
    L20:
        if (r18.getAlignX().isContentAlign() == false) goto L31;
        float r3 = r18.getHorizonBarRatio() * r2;
        int r8 = a.a[r18.getAlignX().ordinal()];
        if (r8 == 1) goto L27;
        float r9 = r2 / 2.0f;
        float r10 = r3 / 2.0f;
        if (r8 == 2) goto L26;
        float r11 = r9 + r10;
    L28:
        int r12 = (int) (r11 + (r18.getXOffset() * r1));
    L29:
        r6.setCenterX(r12);
        goto L34
    L26:
        r11 = r9 - r10;
        goto L28
    L27:
        r11 = r2 / 2.0f;
        goto L28
    L31:
        if (r18.getAlignX() != AvatarAlign.ContainerLeft) goto L33;
        r12 = (int) (r18.getXOffset() * r1);
        goto L29
    L33:
        r12 = ((int) (r18.getXOffset() * r1)) + r19;
        goto L29
    L5:
        if (r18.getAlignY().isContentAlign() == false) goto L11;
        float r13 = r18.getContentRatio() * r2;
        if (r18.getAlignY() != AvatarAlign.ContentTop) goto L9;
        float r14 = r0 - r13;
    L10:
        int r15 = (int) ((r14 / 2.0f) + (r18.getYOffset() * r1));
        r6 = r18;
        r7 = r20;
    L15:
        r6.setCenterY(r15);
        goto L18
    L9:
        r14 = r0 + r13;
        goto L10
    L11:
        r6 = r18;
        r7 = r20;
        if (r18.getAlignY() != AvatarAlign.ContainerTop) goto L14;
        r15 = (int) (r18.getYOffset() * r1);
        goto L15
    L14:
        r15 = ((int) (r18.getYOffset() * r1)) + r7;
        goto L15
    }

    private final void l(boolean r12, com.yy.game.gamemodule.pkgame.tools.g r13, Location r14, Function0<Unit> r15) {
        m.l("PkGameToolsUiService", "playAnimAtLocation item:" + r13 + ", location:" + r14, new Object[0]);
        AbstractWindow r0 = getEnv().k2().f();
        RelativeLayout r4 = null;
        if ((r0 instanceof AbsGameWindow) == false) goto L5;
        AbsGameWindow r1 = (AbsGameWindow) r0;
    L6:
        if (r1 == null) goto L8;
        r4 = r1.getExtLayer();
    L8:
        RelativeLayout r6 = r4;
        if (r6 != null) goto L12;
        m.d("PkGameToolsUiService", "playAnimAtLocation parent is null", new Object[0]);
        return;
    L12:
        GamePropType r2 = r13.k();
        GamePropType r3 = GamePropType.EGPT_SPOOF;
        if (r2 != r3) goto L17;
        if (r12 == false) goto L17;
        String r8 = r13.b();
    L21:
        n(r6, r13, r8, r14, r15);
        return;
    L17:
        if (r13.k() != r3) goto L20;
        if (r12 == true) goto L20;
        p(r6, r13, r14, r15);
        return;
    L20:
        r8 = r13.a();
        goto L21
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n(ViewGroup r5, com.yy.game.gamemodule.pkgame.tools.g r6, String r7, Location r8, Function0<Unit> r9) {
        m.l("PkGameToolsUiService", "playAvatar " + r6 + ", " + r8, new Object[0]);
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
        PkGameToolAnimView r0 = new PkGameToolAnimView(r1, null, 2, 0 == true ? 1 : 0);
        r5.addView(r0);
        r0.setOnEnd(r9);
        r0.h(r6, r7, r8);
    }

    @KvoMethodAnnotation(name = "onReceiveItemEvent", sourceClass = PkGameTools.class, thread = 1)
    private final void onReceiveAnimEvent(com.yy.base.event.kvo.b r5) {
        com.yy.game.gamemodule.pkgame.tools.a r6 = (com.yy.game.gamemodule.pkgame.tools.a) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        m.l("PkGameToolsUiService", "onReceiveAnimEvent animEvent:" + r6, new Object[0]);
        PkGameTools r0 = ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M();
        GidLocation r1 = r0.getBoss().getAvatarLocationMap().get(r0.getPkInfo().a());
        if (r1 != null) goto L8;
        return;
    L8:
        i(false, r6.a(), r1.getMyAvatar());
    }

    @KvoMethodAnnotation(name = "onSendItemEvent", sourceClass = PkGameTools.class, thread = 1)
    private final void onSendAnimEvent(com.yy.base.event.kvo.b r5) {
        com.yy.game.gamemodule.pkgame.tools.a r6 = (com.yy.game.gamemodule.pkgame.tools.a) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        m.l("PkGameToolsUiService", "onSendAnimEvent animEvent:" + r6, new Object[0]);
        PkGameTools r0 = ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M();
        GidLocation r1 = r0.getBoss().getAvatarLocationMap().get(r0.getPkInfo().a());
        if (r1 != null) goto L9;
        m.d("PkGameToolsUiService", "onSendAnimEvent location is null", new Object[0]);
        return;
    L9:
        i(true, r6.a(), r1.getOtherAvatar());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p(ViewGroup r5, com.yy.game.gamemodule.pkgame.tools.g r6, Location r7, Function0<Unit> r8) {
        m.l("PkGameToolsUiService", "playSpoofAtCenter " + r6 + ", " + r7, new Object[0]);
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
        PkGameToolAnimView r0 = new PkGameToolAnimView(r1, null, 2, 0 == true ? 1 : 0);
        r0.setOnEnd(r8);
        r5.addView(r0);
        r0.h(r6, r6.a(), r7);
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.b
    public void AH(@NotNull YYPlaceHolderView r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        Intrinsics.checkNotNullParameter(r3, "onDelayHide");
        u.X(new e(r3, r2), 500);
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.b
    public void Gw(@Nullable AbsGameWindow r6) {
        m.l("PkGameToolsUiService", "destroyEntry", new Object[0]);
        PkGameToolEntryView r1 = null;
        if (r6 == null) goto L16;
        ViewGroup r7 = r6.getBaseLayer();
        if (r7 == null) goto L16;
        Sequence<View> r8 = l.b(r7);
        if (r8 == null) goto L16;
        Iterator<View> r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L14;
        View r3 = r9.next();
        if ((r3 instanceof PkGameToolEntryView) == false) goto L10;
    L15:
        View r4 = r3;
    L18:
        if ((r4 instanceof PkGameToolEntryView) == false) goto L20;
        r1 = (PkGameToolEntryView) r4;
    L20:
        if (r1 != null) goto L24;
        m.w("PkGameToolsUiService", "destroyEntry entryView is null", new Object[0]);
        return;
    L24:
        if (r1.getParent() != null) goto L26;
        return;
    L26:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L40;
        ViewParent r10 = r1.getParent();     // Catch: Exception -> L29
        Intrinsics.f(r10, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L29
        ((ViewGroup) r10).removeView(r1);     // Catch: Exception -> L29
        return;
    L29:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L42;
        throw e;
    L42:
        return;
    L40:
        return;
    L14:
        r3 = null;
    L16:
        r4 = null;
        goto L18
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.b
    public void cF(@NotNull AbsGameWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        u.X(new b(r4, this), 2000);
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return com.yy.game.gamemodule.pkgame.tools.b.a.a(this);
    }

    public void i(final boolean r6, @NotNull final com.yy.game.gamemodule.pkgame.tools.g r7, @NotNull Location r8) {
        Intrinsics.checkNotNullParameter(r7, "item");
        Intrinsics.checkNotNullParameter(r8, "location");
        AbstractWindow r0 = getEnv().k2().f();
        RelativeLayout r2 = null;
        if ((r0 instanceof AbsGameWindow) == false) goto L5;
        AbsGameWindow r1 = (AbsGameWindow) r0;
    L6:
        if (r1 == null) goto L9;
        r2 = r1.getExtLayer();
    L9:
        if (r2 != null) goto L12;
        m.d("PkGameToolsUiService", "playAnimAtLocation parent is null", new Object[0]);
        return;
    L12:
        final Location r3 = e(r2, r6, r7, r8);
        m.l("PkGameToolsUiService", "playAnimAtLocation item:" + r7 + ", location:" + r8 + ", targetLocation:" + r3, new Object[0]);
        this.b.b(r6, r7, r3, new PkGameToolsUiService$playAnimAtLocation$1(this, r6, r7, r3));
        return;
    L5:
        r1 = null;
        goto L6
    }
}
