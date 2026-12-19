package com.yy.hiyo.module.homepage.newmain.data;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.account.b;
import com.yy.appbase.d;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.network.g;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.room.api.rrec.ShowPartyFrameAtBottomReq;
import net.ihago.room.api.rrec.ShowPartyFrameAtBottomRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BottomChannelPresenter {

    @NotNull
    public static final BottomChannelPresenter a = null;
    private static boolean b;

    @NotNull
    private static final j c = null;

    public static final class a extends k<ShowPartyFrameAtBottomRes> {
        a() {
            super("BottomChannelPresenter");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ShowPartyFrameAtBottomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("BottomChannelPresenter", "onError " + r3 + ", " + r4, new Object[0]);
            BottomChannelPresenter.c(false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ShowPartyFrameAtBottomRes) r1, r2, r4);
        }

        public void x(@NotNull ShowPartyFrameAtBottomRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("BottomChannelPresenter", "onResponse " + r3.show + ", " + r4, new Object[0]);
            BottomChannelPresenter r7 = BottomChannelPresenter.a;
            BottomChannelPresenter.c(q(r4));
            if (q(r4) == true) goto L5;
            return;
        L5:
            if (com.yy.appbase.extension.a.a(r3.show) == false) goto L9;
            com.yy.hiyo.module.homepage.main.data.a.b.putBoolean(BottomChannelPresenter.b(BottomChannelPresenter.a), true);
            return;
        }
    }

    static {
        a = new BottomChannelPresenter();
        c = kotlin.k.b(BottomChannelPresenter$hasChannelTab$2.INSTANCE);
    }

    private BottomChannelPresenter() {
    }

    public static final /* synthetic */ boolean a(BottomChannelPresenter r0) {
        return r0.d();
    }

    public static final /* synthetic */ String b(BottomChannelPresenter r0) {
        return r0.f();
    }

    public static final /* synthetic */ void c(boolean r0) {
        b = r0;
    }

    private final boolean d() {
        if (g() == true) goto L7;
        com.yy.hiyo.module.homepage.main.data.a.b.putBoolean(f(), true);
        return true;
    L7:
        return com.yy.hiyo.module.homepage.main.data.a.b.getBoolean(f(), false);
    }

    private final String f() {
        return "home_has_channel_tab_" + b.n();
    }

    private final boolean g() {
        boolean r0 = d1.g(d.i, false);
        m.l("BottomChannelPresenter", "isHindi uid " + b.n() + ", " + SystemUtils.e() + ", " + e0.d() + ", forceCheck " + r0, new Object[0]);
        if (r0 == false) goto L5;
        return true;
    L5:
        String r1 = SystemUtils.e();
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        if (b.n() <= 0) goto L18;
        if (r1.length() <= 0) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == false) goto L18;
        return h.S(r1, "in", true);
    L13:
        r3 = false;
    L18:
        if (e0.d() == false) goto L20;
    L21:
        return true;
    L20:
        if (h.S(r1, "in", true) == true) goto L21;
        return false;
    }

    public final void e() {
        if (b.n() > 0) goto L6;
        return;
    L6:
        if (d() == false) goto L9;
        return;
    L9:
        if (g.N(com.yy.base.g.b) == true) goto L12;
        return;
    L12:
        if (g() == true) goto L15;
        return;
    L15:
        if (b == false) goto L17;
        return;
    L17:
        m.l("BottomChannelPresenter", "fetchConfig", new Object[0]);
        b = true;
        ShowPartyFrameAtBottomReq r0 = new ShowPartyFrameAtBottomReq.Builder().build();
        r.o().H(r0, new a());
    }
}
