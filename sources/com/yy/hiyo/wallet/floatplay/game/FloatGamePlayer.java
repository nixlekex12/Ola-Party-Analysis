package com.yy.hiyo.wallet.floatplay.game;

import android.view.ViewGroup;
import androidx.lifecycle.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.wrapper.OpenGameWrapper;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.callback.r;
import com.yy.hiyo.game.service.callback.s;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FloatGamePlayer implements k {

    @NotNull
    public static final a g = null;

    @NotNull
    private final l a;

    @NotNull
    private final kotlin.j b;
    private boolean c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements s {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ FloatGamePlayer b;

        b(ViewGroup r1, FloatGamePlayer r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public /* synthetic */ t a() {
            return r.a(this);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public /* synthetic */ com.yy.hiyo.game.loading.a b() {
            return r.b(this);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public /* synthetic */ com.yy.hiyo.game.service.m c() {
            return r.c(this);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public boolean d() {
            return true;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @NotNull
        public ViewGroup getGameViewContainer() {
            return this.a;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @Nullable
        public com.yy.hiyo.game.service.callback.t getRoomGameBridge() {
            return FloatGamePlayer.g(this.b);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @Nullable
        public ISupportHandler getSupportHandler() {
            return FloatGamePlayer.e(this.b);
        }
    }

    static {
        g = new a(null);
    }

    public FloatGamePlayer(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
        this.b = kotlin.k.b(FloatGamePlayer$mOpenGameWrapper$2.INSTANCE);
        this.d = kotlin.k.b(new FloatGamePlayer$gameLife$2(this));
        this.e = kotlin.k.b(new FloatGamePlayer$roomGameBridgeWrap$2(this));
        this.f = kotlin.k.b(new FloatGamePlayer$floatGameSupport$2(this));
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.floatplay.game.a e(FloatGamePlayer r0) {
        return r0.k();
    }

    public static final /* synthetic */ l f(FloatGamePlayer r0) {
        return r0.a;
    }

    public static final /* synthetic */ o g(FloatGamePlayer r0) {
        return r0.n();
    }

    public static final /* synthetic */ void h(FloatGamePlayer r0, boolean r1) {
        r0.c = r1;
    }

    private final com.yy.hiyo.wallet.floatplay.game.a k() {
        return (com.yy.hiyo.wallet.floatplay.game.a) this.f.getValue();
    }

    private final FloatGamePlayer$gameLife$2.a l() {
        return (FloatGamePlayer$gameLife$2.a) this.d.getValue();
    }

    private final OpenGameWrapper m() {
        return (OpenGameWrapper) this.b.getValue();
    }

    private final o n() {
        return (o) this.e.getValue();
    }

    @Override // com.yy.hiyo.wallet.floatplay.game.k
    public void c() {
        this.a.c();
    }

    @Override // com.yy.hiyo.wallet.floatplay.game.k
    public void d(boolean r8, int r9, int r10, int r11, int r12, boolean r13) {
        this.a.d(r8, r9, r10, r11, r12, r13);
    }

    public final void i() {
        m().onDetach();
    }

    public final void j() {
        m().exitGame();
    }

    public final boolean o() {
        if (n().f() == false) goto L6;
        n().e();
        return true;
    L6:
        return false;
    }

    public final boolean p() {
        return this.c;
    }

    public final void q(@NotNull String r2, @NotNull AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, "res");
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        m().notifyGameWithOutRegister(r2, r3);
    }

    public final void r() {
        m().onHide();
    }

    public final void s() {
        m().onShow();
    }

    public final void t(@Nullable com.yy.hiyo.game.service.callback.t r3) {
        o r0 = n();
        if (r3 == null) goto L5;
        boolean r1 = true;
    L6:
        r0.j(r1);
        n().k(r3);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void u(@NotNull ViewGroup r3, @NotNull GameInfo r4, @NotNull com.yy.hiyo.wallet.base.floatplay.a r5) {
        Intrinsics.checkNotNullParameter(r3, "gameContainer");
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, "startParam");
        com.yy.hiyo.game.service.bean.n r0 = new com.yy.hiyo.game.service.bean.n(GameContextDef$JoinFrom.FROM_DEFAULT);
        r0.setTrans(false);
        r0.setZOrderOnTop(true);
        r0.c = true;
        r0.setGameInfo(r4);
        r0.setExtendFrom(r5.c());
        if (com.yy.base.utils.r.g(r5.b()) == true) goto L5;
        r0.addAllExtendValue(j0.v(r5.b()));
    L5:
        r0.b = new b(r3, this);
        m().startGame(l(), r0);
    }
}
