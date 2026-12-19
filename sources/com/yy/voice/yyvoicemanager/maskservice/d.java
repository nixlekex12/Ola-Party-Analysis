package com.yy.voice.yyvoicemanager.maskservice;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.mediaservice.VideoEffectWrapper;
import java.io.File;
import kotlin.collections.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d {

    @Nullable
    private com.yy.hiyo.voice.base.bean.c a;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ d a;
        final /* synthetic */ com.yy.appbase.callback.b<String> b;

        a(d r1, com.yy.appbase.callback.b<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("MaskService", "userArGiftMask getUnZipPath onFail " + r2, new Object[0]);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            d.e(this.a, r2, this.b);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            d.d(this.a, "");
            m.l("MaskService", "userMaskInner false msg" + r2, new Object[0]);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            d.d(this.a, r2);
            return;
        }
    }

    public d() {
    }

    public static /* synthetic */ void a(com.yy.appbase.callback.b r0) {
        m(r0);
    }

    public static /* synthetic */ void b(String r0, String r1, com.yy.appbase.callback.b r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void c(com.yy.appbase.callback.b r0, d r1, com.yy.hiyo.voice.base.bean.c r2) {
        n(r0, r1, r2);
    }

    public static final /* synthetic */ void d(d r0, String r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void e(d r0, String r1, com.yy.appbase.callback.b r2) {
        r0.j(r1, r2);
    }

    private final void f(String r3) {
        tv.athena.live.component.videoeffect.render.a r4 = new tv.athena.live.component.videoeffect.render.a.b().n(r3).j();
        VideoEffectWrapper r0 = VideoEffectWrapper.a;
        Intrinsics.checkNotNullExpressionValue(r4, "config");
        r0.g(r4);
    }

    private final void g(final String r11, final com.yy.appbase.callback.b<String> r12, String r13) {
        m.l("MaskService", "getUnZipPath zip path:" + r11, new Object[0]);
        File r14 = com.yy.base.utils.filestorage.b.l().g(r13, true, true, false, 1);
        String r0 = n0.g(r11);
        final String r2 = r14.getAbsolutePath() + File.separator + r0;
        String[] r15 = r14.list();
        Intrinsics.checkNotNullExpressionValue(r15, "dir.list()");
        if (j.B(r15, r0) == false) goto L7;
        m.l("MaskService", "user cache path:" + r2, new Object[0]);
        if (r12 == null) goto L9;
        r12.O1(r2, new Object[0]);
        return;
    L9:
        return;
    L7:
        u.q(new com.yy.voice.yyvoicemanager.maskservice.a(r11, r2, r12));
    }

    static /* synthetic */ void h(d r0, String r1, com.yy.appbase.callback.b r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "maskPath";
    L5:
        r0.g(r1, r2, r3);
    }

    private static final void i(String r4, String r5, com.yy.appbase.callback.b r6) {
        Intrinsics.checkNotNullParameter(r4, "$zipPath");
        Intrinsics.checkNotNullParameter(r5, "$path");
        boolean r0 = w1.J0(r4, r5);
        m.l("MaskService", "unzip success:" + r0 + ", zip:" + r4 + ", to dir:" + r5, new Object[0]);
        if (r0 == false) goto L6;
        if (r6 == null) goto L9;
        r6.O1(r5, new Object[0]);
        return;
    L9:
        return;
    L6:
        if (r6 == null) goto L11;
        r6.W8(1, "unZip fail!", new Object[0]);
        return;
    }

    private final void j(String r2, com.yy.appbase.callback.b<String> r3) {
        VideoEffectWrapper.a.e(r2, r3);
    }

    private static final void m(com.yy.appbase.callback.b r2) {
        if (r2 == null) goto L5;
        r2.O1(Boolean.TRUE, new Object[0]);
        return;
    }

    private static final void n(com.yy.appbase.callback.b r3, d r4, com.yy.hiyo.voice.base.bean.c r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$mask");
        if (r3 == null) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append("不能设置面具 lastLevel: ");
        com.yy.hiyo.voice.base.bean.c r6 = r4.a;
        if (r6 == null) goto L7;
        Integer r7 = Integer.valueOf(r6.b());
    L8:
        r1.append(r7);
        r1.append(", level: ");
        r1.append(r5.b());
        r3.W8(-1, r1.toString(), new Object[0]);
        return;
    L7:
        r7 = null;
        goto L8
    }

    private final void p(com.yy.hiyo.voice.base.bean.c r8) {
        m.l("MaskService", "input mask:" + r8 + ", last:" + this.a, new Object[0]);
        if (p1.G(r8.c()) == false) goto L7;
        String r9 = r8.c();
        Intrinsics.e(r9);
    L5:
        f(r9);
        return;
    L7:
        if (p1.G(r8.e()) == false) goto L10;
        h(this, r8.e(), new b(this), null, 4, null);
        return;
    L10:
        if (p1.E(r8.e()) == false) goto L14;
        r9 = "";
        goto L5
    }

    public final void k() {
        this.a = null;
    }

    public final void l(@NotNull final com.yy.hiyo.voice.base.bean.c r6, @Nullable final com.yy.appbase.callback.b<Boolean> r7) {
        Intrinsics.checkNotNullParameter(r6, "mask");
        String r3 = null;
        if (this.a == null) goto L24;
        int r0 = r6.b();
        com.yy.hiyo.voice.base.bean.c r4 = this.a;
        Intrinsics.e(r4);
        if (r0 >= r4.b()) goto L24;
        StringBuilder r1 = new StringBuilder();
        r1.append("useMask 不能设置面具 lastLevel: ");
        com.yy.hiyo.voice.base.bean.c r5 = this.a;
        if (r5 == null) goto L10;
        Integer r8 = Integer.valueOf(r5.b());
    L11:
        r1.append(r8);
        r1.append(", level: ");
        r1.append(r6.b());
        m.l("MaskService", r1.toString(), new Object[0]);
        com.yy.hiyo.voice.base.bean.c r2 = this.a;
        if (r2 == null) goto L23;
        String r9 = r2.d();
        if (r9 == null) goto L23;
        if (r9.length() <= 0) goto L18;
        boolean r10 = true;
    L19:
        if (r10 == false) goto L21;
        r3 = r9;
    L21:
        if (r3 == null) goto L23;
        tv.athena.util.toast.b.f(r3, 0);
        goto L23
    L18:
        r10 = false;
    L23:
        u.W(new c(r7, this, r6));
        return;
    L10:
        r8 = null;
    L24:
        this.a = r6;
        p(r6);
        com.yy.hiyo.voice.base.bean.c r11 = this.a;
        if (r11 == null) goto L27;
        String r12 = r11.a();
    L29:
        if (Intrinsics.c(r12, r6.a()) == true) goto L31;
    L33:
        u.W(new com.yy.voice.yyvoicemanager.maskservice.b(r7));
        return;
    L31:
        if (r6.f() == false) goto L33;
        m.l("MaskService", "remove " + r6.a(), new Object[0]);
        this.a = null;
        goto L33
    L27:
        r12 = null;
        goto L29
    }

    public final void o(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "effectFile");
        if (TextUtils.isEmpty(r4) == false) goto L7;
        if (r5 == null) goto L9;
        r5.W8(-1, "error! effectFile is empty", new Object[0]);
        return;
    L9:
        return;
    L7:
        m.l("MaskService", "userArGiftMask zip path:" + r4, new Object[0]);
        g(r4, new a(this, r5), "myeffect");
    }
}
