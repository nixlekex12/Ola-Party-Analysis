package com.yy.hiyo.gamelist.home.adapter.item;

import android.animation.Animator;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class BaseGameHolder<T extends AGameItemData> extends com.yy.hiyo.gamelist.home.adapter.item.c<T> {
    private final int g;
    private String h;

    @Nullable
    private final YYPlaceHolderView i;

    @NotNull
    private final RoundImageView j;

    @NotNull
    private final YYTextView k;

    @Nullable
    private SVGAImageView l;

    @Nullable
    private final YYPlaceHolderView m;

    @Nullable
    private final com.yy.hiyo.gamelist.home.adapter.item.base.b n;

    @Nullable
    private Animator o;

    @NotNull
    private m p;

    public static final class a implements m {
        final /* synthetic */ BaseGameHolder<T> a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder$a$a, reason: collision with other inner class name */
        public static final class C1876a implements Animator.AnimatorListener {
            final /* synthetic */ BaseGameHolder<T> a;

            C1876a(BaseGameHolder<T> r1) {
                this.a = r1;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                T r3 = this.a.w();
                if (r3 == null) goto L6;
                r3.animating = false;
            L6:
                BaseGameHolder.L(this.a, null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                T r3 = this.a.w();
                if (r3 == null) goto L6;
                r3.animating = false;
            L6:
                BaseGameHolder.L(this.a, null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
            }
        }

        a(BaseGameHolder<T> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r4) {
            if ((r4 instanceof com.yy.hiyo.coins.base.growth.a) == false) goto L17;
            View r5 = ((com.yy.hiyo.coins.base.growth.a) r4).a();
            if (r5 != null) goto L7;
            return;
        L7:
            Object r6 = v.r().m(l.t, r5);
            if ((r6 instanceof Animator) == false) goto L18;
            BaseGameHolder<T> r0 = this.a;
            Animator r7 = (Animator) r6;
            BaseGameHolder.L(r0, r7);
            r7.addListener(new C1876a(r0));
            T r1 = r0.w();
            if (r1 == null) goto L13;
            r1.animating = true;
        L13:
            r7.start();
            com.yy.hiyo.gamelist.home.statistics.h.f.C(r0);
            com.yy.hiyo.gamelist.home.adapter.item.base.b r8 = BaseGameHolder.K(this.a);
            if (r8 == null) goto L19;
            r8.d(5, 1000);
            return;
        L19:
            return;
        L18:
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ BaseGameHolder a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean f;

        public b(BaseGameHolder r1, boolean r2, boolean r3, boolean r4, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = BaseGameHolder.K(this.a);
            if (r0 == null) goto L6;
            r0.l(this.b, this.c, this.d, this.f);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ BaseGameHolder a;
        final /* synthetic */ int b;

        public c(BaseGameHolder r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = BaseGameHolder.K(this.a);
            if (r0 == null) goto L6;
            r0.k(this.b);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ BaseGameHolder a;
        final /* synthetic */ GameDownloadingView.IDownloadViewListener b;

        public d(BaseGameHolder r1, GameDownloadingView.IDownloadViewListener r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = BaseGameHolder.K(this.a);
            if (r0 == null) goto L6;
            r0.n(this.b);
            return;
        }
    }

    public BaseGameHolder(@NotNull View r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        this.g = r9;
        this.h = x1.s(150);
        YYPlaceHolderView r10 = (YYPlaceHolderView) r8.findViewById(R.id.tagHolder);
        this.i = r10;
        View r0 = r8.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.icon_card_bg)");
        this.j = (RoundImageView) r0;
        View r1 = r8.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.k = (YYTextView) r1;
        this.l = (SVGAImageView) r8.findViewById(R.id.svga_collect_guide);
        YYPlaceHolderView r2 = (YYPlaceHolderView) r8.findViewById(R.id.game_download_view_holder);
        this.m = r2;
        if (r2 != null) goto L5;
        com.yy.hiyo.gamelist.home.adapter.item.base.b r3 = null;
    L6:
        this.n = r3;
        this.p = new a(this);
        if (r10 == null) goto L9;
        r10.setViewCreator(BaseGameHolder$1$1.INSTANCE);
    L9:
        com.yy.weight.press.d.c(r8);
        return;
    L5:
        r3 = new com.yy.hiyo.gamelist.home.adapter.item.base.b(r2, false, false, 6, null);
        goto L6
    }

    public /* synthetic */ BaseGameHolder(View r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = CommonExtensionsKt.d(Float.valueOf(50.0f)).intValue();
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.base.b K(BaseGameHolder r0) {
        return r0.n;
    }

    public static final /* synthetic */ void L(BaseGameHolder r0, Animator r1) {
        r0.o = r1;
    }

    private final void W(AGameItemData r6) {
        if (this.i != null) goto L5;
        return;
    L5:
        if (r6.isEnableTagIcon() == false) goto L36;
        com.yy.hiyo.gamelist.home.data.c r0 = r6.getFlagIcon();
        if (r0 == null) goto L9;
        long r3 = r0.b();
    L11:
        if (r3 > 0) goto L36;
        YYPlaceHolderView r1 = this.i;
        String r2 = null;
        if (r1.f() == true) goto L15;
        YYPlaceHolderView.e(r1, false, 1, null);
    L15:
        Map<String, com.yy.hiyo.gamelist.home.tag.m> r7 = r6.tag;
        if (r7 != null) goto L18;
        r7 = j0.h();
    L18:
        com.yy.hiyo.gamelist.home.tag.m r8 = (com.yy.hiyo.gamelist.home.tag.m) r.i0(r7.values());
        View r4 = r1.getContentView();
        if ((r4 instanceof TextView) == false) goto L21;
        TextView r5 = (TextView) r4;
    L22:
        if (r8 == null) goto L24;
        String r9 = r8.b();
    L26:
        if (CommonExtensionsKt.k(r9) == false) goto L34;
        if (r5 == null) goto L32;
        if (r8 == null) goto L31;
        r2 = r8.b();
    L31:
        r5.setText(r2);
    L32:
        if (r5 == null) goto L41;
        k.Y(r5);
        return;
    L41:
        return;
    L34:
        if (r5 == null) goto L43;
        k.E(r5);
        return;
    L43:
        return;
    L24:
        r9 = null;
        goto L26
    L21:
        r5 = null;
        goto L22
    L9:
        r3 = 0;
    L36:
        View r10 = this.i.getContentView();
        if (r10 == null) goto L45;
        k.E(r10);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((AGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.c, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = this.n;
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r2) {
        super.G(r2);
        if (r2 != 1) goto L6;
        N();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void H() {
        super.H();
        com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = this.n;
        if (r0 == null) goto L5;
        r0.r();
    L5:
        Animator r1 = this.o;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }

    @NotNull
    protected final m M() {
        return this.p;
    }

    public final void N() {
        SVGAImageView r0 = this.l;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        SVGAImageView r1 = this.l;
        if (r1 == null) goto L9;
        k.E(r1);
        return;
    }

    public final boolean O() {
        SVGAImageView r0 = this.l;
        if (r0 != null) goto L5;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L20;
        SVGAImageView r2 = this.l;
        if (r2 != null) goto L15;
    L17:
        boolean r3 = false;
    L18:
        if (r3 == false) goto L20;
        return true;
    L15:
        if (r2.m() != true) goto L17;
        r3 = true;
    L20:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 != true) goto L10;
        r1 = true;
        goto L11
    L7:
        r4 = false;
        goto L8
    }

    protected abstract void P(@NotNull RoundImageView r1, @NotNull T r2);

    protected void Q(@NotNull T r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        W(r6);
        int r0 = i.c(r6.bgColor);
        this.j.setLoadingColor(r0);
        P(this.j, r6);
        YYTextView r1 = this.k;
        String r2 = r6.title;
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1.setText(r2);
        com.yy.hiyo.gamelist.home.adapter.item.base.b r3 = this.n;
        if (r3 == null) goto L9;
        r3.p(this.g);
    L9:
        com.yy.hiyo.gamelist.home.adapter.item.base.b r4 = this.n;
        if (r4 == null) goto L13;
        r4.i(r6);
    L13:
        if (Intrinsics.c(r6.getGid(), "danzhu") == false) goto L18;
        String r7 = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r7, "javaClass.name");
        if (kotlin.text.h.U(r7, "MyGameItemHolder", false, 2, null) == true) goto L19;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("game_id", "danzhu").p("exposure_position", "3").p("exposure_click", "2"));
        return;
    L19:
        return;
    }

    public final void R(int r4) {
        u.X(new c(this, r4), 0);
    }

    public final void S(boolean r8, boolean r9, boolean r10, boolean r11) {
        u.X(new b(this, r8, r9, r10, r11), 0);
    }

    public final void T(@NotNull GameDownloadingView.IDownloadViewListener r4) {
        Intrinsics.checkNotNullParameter(r4, "stateListener");
        u.X(new d(this, r4), 0);
    }

    public final void U() {
        SVGAImageView r0 = this.l;
        if (r0 == null) goto L6;
        k.Y(r0);
        DyResLoader r1 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.gamelist.a.l;
        Intrinsics.checkNotNullExpressionValue(r2, "svga_game_collect_guide");
        r1.m(r0, r2, true);
        return;
    }

    public final boolean V() {
        if (this.l == null) goto L5;
        return true;
    L5:
        return false;
    }
}
