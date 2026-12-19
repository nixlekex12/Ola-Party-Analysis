package com.yy.hiyo.channel.component.gameroom;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.channel.databinding.w;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GameRoomConfirmDialog extends b<w> {

    @Nullable
    private Function0<Unit> n;

    @Nullable
    private Function0<Unit> o;

    @Nullable
    private Function1<? super Boolean, Unit> p;

    @SourceDebugExtension
    public static final class a extends b.a<GameRoomConfirmDialog, w> {

        @NotNull
        private final Context l;

        @Nullable
        private Function0<Unit> m;

        @Nullable
        private Function0<Unit> n;

        @Nullable
        private Function1<? super Boolean, Unit> o;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ GameRoomConfirmDialog a() {
            return l();
        }

        @NotNull
        public GameRoomConfirmDialog l() {
            GameRoomConfirmDialog r0 = new GameRoomConfirmDialog();
            c(false);
            j(R.style.normal_yydialog);
            f(w0.d(310));
            d(17);
            w r1 = w.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull GameRoomConfirmDialog r2, @NotNull w r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.A(this.m);
            r2.B(this.n);
            r2.z(this.o);
        }

        @NotNull
        public final a n(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "agreeListener");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "disagreeListener");
            this.n = r2;
            return this;
        }

        @NotNull
        public final a p(@NotNull Function1<? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "notShowAgainListener");
            this.o = r2;
            return this;
        }
    }

    public GameRoomConfirmDialog() {
        super(g.W1);
    }

    public final void A(@Nullable Function0<Unit> r1) {
        this.n = r1;
    }

    public final void B(@Nullable Function0<Unit> r1) {
        this.o = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r14) {
        super.init(r14);
        if (r14 != null) goto L5;
        return;
    L5:
        w r0 = h();
        if (r0 == null) goto L9;
        k.k(r0.c, 0, new GameRoomConfirmDialog$init$1$1(this), 1, null);
        k.k(r0.d, 0, new GameRoomConfirmDialog$init$1$2(this, r14), 1, null);
        k.k(r0.b, 0, new GameRoomConfirmDialog$init$1$3(this, r14), 1, null);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }

    @Nullable
    public final Function1<Boolean, Unit> w() {
        return this.p;
    }

    @Nullable
    public final Function0<Unit> x() {
        return this.n;
    }

    @Nullable
    public final Function0<Unit> y() {
        return this.o;
    }

    public final void z(@Nullable Function1<? super Boolean, Unit> r1) {
        this.p = r1;
    }
}
