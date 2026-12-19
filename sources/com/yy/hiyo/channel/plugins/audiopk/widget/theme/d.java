package com.yy.hiyo.channel.plugins.audiopk.widget.theme;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.base.audio.bean.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements a {
    private int a;
    private int b;
    private int c;
    private boolean d;
    private boolean e;

    @Nullable
    private f f;
    private boolean g;

    public d() {
        this.a = TeamTheme.TEAM_THEME_NONE.getValue();
        this.d = true;
    }

    public static /* synthetic */ void c(d r0, n r1) {
        k(r0, r1);
    }

    private final void d(boolean r5) {
        int r0 = this.c;
        boolean r2 = false;
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L8;
        return;
    L8:
        if (this.e == false) goto L15;
        com.yy.hiyo.dyres.inner.d r6 = g();
        if (r6 == null) goto L33;
        f r1 = this.f;
        if (r1 == null) goto L34;
        int r3 = this.a;
        r2 = i();
    L14:
        r1.a(r3, r2, r6, null);
        return;
    L34:
        return;
    L33:
        return;
    L15:
        r6 = e(r5);
        if (r6 == null) goto L36;
        r1 = this.f;
        if (r1 == null) goto L37;
        r3 = this.a;
        goto L14
    L37:
        return;
    L36:
        return;
    L21:
        if (this.e == false) goto L28;
        Integer r7 = h();
        if (r7 == null) goto L38;
        int r8 = r7.intValue();
        f r4 = this.f;
        if (r4 == null) goto L39;
        int r9 = this.a;
        r2 = i();
    L27:
        r4.a(r9, r2, null, Integer.valueOf(r8));
        return;
    L39:
        return;
    L38:
        return;
    L28:
        Integer r10 = f(r5);
        if (r10 == null) goto L41;
        r8 = r10.intValue();
        r4 = this.f;
        if (r4 == null) goto L42;
        r9 = this.a;
        goto L27
    L42:
        return;
    }

    private final com.yy.hiyo.dyres.inner.d e(boolean r3) {
        if (this.b <= 0) goto L5;
        if (r3 == false) goto L15;
        if (this.d == true) goto L17;
    L16:
        SparseArray<com.yy.hiyo.dyres.inner.d> r4 = b.a.H();
    L19:
        return r4.get(this.b);
    L17:
        r4 = b.a.J();
        goto L19
    L15:
        if (this.d == false) goto L17;
    L5:
        if (g.f == true) goto L9;
        m.d("FTAPk_Data", "FTAPk_Data, 请先绑定对应的主题Key", new Object[0]);
        return null;
    L9:
        throw new RuntimeException("FTAPk_Data, 请先绑定对应的主题Key");
    }

    private final Integer f(boolean r3) {
        if (this.b <= 0) goto L5;
        if (r3 == false) goto L16;
        if (this.d == false) goto L14;
        SparseIntArray r4 = b.a.I();
    L20:
        return Integer.valueOf(r4.get(this.b));
    L14:
        r4 = b.a.G();
        goto L20
    L16:
        if (this.d == false) goto L18;
        r4 = b.a.G();
        goto L20
    L18:
        r4 = b.a.I();
        goto L20
    L5:
        if (g.f == true) goto L9;
        m.d("FTAPk_Data", "FTAPk_Data, 请先绑定对应的主题Key", new Object[0]);
        return null;
    L9:
        throw new RuntimeException("FTAPk_Data, 请先绑定对应的主题Key");
    }

    private final com.yy.hiyo.dyres.inner.d g() {
        return b.a.L().get(this.b);
    }

    private final Integer h() {
        return Integer.valueOf(b.a.K().get(this.b));
    }

    private final boolean i() {
        if (this.d == true) goto L5;
    L8:
        return true;
    L5:
        if (this.a != TeamTheme.TEAM_THEME_ICE.getValue()) goto L8;
        return false;
    }

    private static final void k(d r2, n r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L6;
        return;
    L6:
        if (r2.d == false) goto L11;
        if (r2.a == r3.b()) goto L15;
        int r4 = r3.b();
    L13:
        r2.p(r4);
        return;
    L15:
        return;
    L11:
        if (r2.a == r3.a()) goto L16;
        r4 = r3.a();
        goto L13
    }

    private final void o() {
        if (this.f != null) goto L5;
        return;
    L5:
        if (this.b <= 0) goto L17;
        int r0 = this.a;
        if (r0 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L12;
        boolean r1 = true;
    L10:
        d(r1);
        return;
    L12:
        if (r0 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L16;
        r1 = false;
        goto L10
    L16:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.a
    public void a(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
        if (this.a <= 0) goto L6;
        o();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.a
    public boolean b() {
        return this.g;
    }

    public void j(@NotNull androidx.lifecycle.n r3) {
        Intrinsics.checkNotNullParameter(r3, "owner");
        b.a.M().j(r3, new c(this));
    }

    public void l(boolean r1) {
        this.d = r1;
    }

    public void m(boolean r1) {
        this.g = r1;
    }

    public void n(boolean r1) {
        this.e = r1;
        if (this.a <= 0) goto L6;
        o();
        return;
    }

    public void p(int r3) {
        if (r3 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L12;
        r3 = ((r3 / 100) * 100) + 1;
    L12:
        this.a = r3;
        o();
        return;
    L6:
        if (r3 == TeamTheme.TEAM_THEME_FIRE.getValue()) goto L4;
        r0 = false;
        goto L9
    }

    public void q(int r1) {
        this.b = r1;
        if (this.a <= 0) goto L6;
        o();
        return;
    }

    public void r(int r1) {
        this.c = r1;
    }
}
