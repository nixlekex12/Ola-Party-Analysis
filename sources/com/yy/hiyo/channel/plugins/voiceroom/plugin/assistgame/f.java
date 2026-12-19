package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame;

import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.yy.hiyo.channel.cbase.module.f {

    @NotNull
    private final String a;

    public static final class a implements com.yy.base.callback.a<Boolean> {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r4) {
            m.l(f.c(this.a), "changeSeat to first seat : %s", new Object[]{r4});
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Boolean r1) {
            a(r1);
        }
    }

    public static final class b implements com.yy.base.callback.a<w1> {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        public void a(@Nullable w1 r4) {
            m.l(f.c(this.a), "sitDown to first seat : %s", new Object[]{r4});
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(w1 r1) {
            a(r1);
        }
    }

    public f() {
        this.a = "AssistGameSelector";
    }

    public static final /* synthetic */ String c(f r0) {
        return r0.a;
    }

    private final void d(j r10) {
        if (r10 == null) goto L4;
        h1 r11 = r10.T2();
    L6:
        if (r11 != null) goto L9;
        m.l(this.a, "onSitDownFirst service is null", new Object[0]);
        return;
    L9:
        List<m1> r1 = r11.E();
        if (r.f(r1) == true) goto L21;
        Iterator<m1> r2 = r1.iterator();
    L13:
        if (r2.hasNext() == false) goto L21;
        m1 r3 = r2.next();
        long r4 = r3.b;
        if (r4 <= 0) goto L13;
        if (r3.a != 1) goto L13;
        m.l(this.a, "SEAT_INDEX_BEGIN has user uid: %s", new Object[]{Long.valueOf(r4)});
        return;
    L21:
        if (r11.W8() == false) goto L23;
        r11.B4(1, new a(this));
        return;
    L23:
        r11.zc(1, new b(this));
        return;
    L4:
        r11 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public boolean a(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        return r2.isRoomAssistGame();
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public void b(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull GameInfo r3, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "callback");
        e0 r5 = r2.getMvpContext().getChannel();
        Intrinsics.checkNotNullExpressionValue(r5, "presenter.mvpContext.channel");
        d(r5);
        r4.invoke(Boolean.TRUE);
    }
}
