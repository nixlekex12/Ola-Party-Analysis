package com.yy.hiyo.tools.revenue.point;

import android.view.View;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PkPointModule implements com.yy.hiyo.channel.pk.point.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final YYPlaceHolderView a;

    @NotNull
    private final Function0<View> b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final com.yy.hiyo.channel.pk.point.b f;

    @NotNull
    private final Function0<Unit> g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            if (g.e() == true) goto L5;
            return false;
        L5:
            if (d1.g(com.yy.appbase.d.j, false) == false) goto L9;
            return true;
        L9:
            return false;
        }
    }

    static {
        i = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PkPointModule(@NotNull YYPlaceHolderView r2, @NotNull Function0<? extends View> r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull com.yy.hiyo.channel.pk.point.b r8, @NotNull Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r2, "pkPointHolder");
        Intrinsics.checkNotNullParameter(r3, "giftIcon");
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "pkId");
        Intrinsics.checkNotNullParameter(r8, "proxyViewModel");
        Intrinsics.checkNotNullParameter(r9, "onEnd");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = k.b(new PkPointModule$mvpContext$2(this));
    }

    public static final /* synthetic */ String b(PkPointModule r0) {
        return r0.c;
    }

    public static final /* synthetic */ Function0 c(PkPointModule r0) {
        return r0.b;
    }

    public static final /* synthetic */ Function0 d(PkPointModule r0) {
        return r0.g;
    }

    public static final /* synthetic */ long e(PkPointModule r2) {
        return r2.e;
    }

    public static final /* synthetic */ YYPlaceHolderView f(PkPointModule r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.pk.point.b g(PkPointModule r0) {
        return r0.f;
    }

    private final PkPointContext h() {
        return (PkPointContext) this.h.getValue();
    }

    @Override // com.yy.hiyo.channel.pk.point.a
    public void a(@NotNull com.yy.hiyo.channel.pk.point.c r5) {
        Intrinsics.checkNotNullParameter(r5, "pkBar");
        PkPointContext r0 = h();
        m.l("PkPointModule", "start cid " + this.c + ", pkId " + this.d + ", owner " + this.e, new Object[0]);
        ((PkPointViewModel) r0.getViewModel(PkPointViewModel.class)).gf(r5);
    }

    @NotNull
    public final String i() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.pk.point.a
    public void onDestroy() {
        m.l("PkPointModule", "onDestroy cid " + this.c + ", pkId " + this.d + ", owner " + this.e, new Object[0]);
        h().i().onDestroy();
        h().onDestroy();
    }

    @Override // com.yy.hiyo.channel.pk.point.a
    @NotNull
    public String x() {
        return this.c;
    }
}
