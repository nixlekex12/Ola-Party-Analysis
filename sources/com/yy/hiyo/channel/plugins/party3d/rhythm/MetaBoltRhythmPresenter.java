package com.yy.hiyo.channel.plugins.party3d.rhythm;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.MateBoltPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualActionAssemblePresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.g;
import com.yy.hiyo.virtualmetaboltbase.f;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MetaBoltRhythmPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a o = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @Nullable
    private com.yy.hiyo.virtualmetaboltbase.c i;
    private boolean j;
    private boolean k;

    @NotNull
    private String l;

    @NotNull
    private final b m;

    @NotNull
    private final e n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f {
        final /* synthetic */ MetaBoltRhythmPresenter a;

        b(MetaBoltRhythmPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.f
        public void a(@NotNull com.yy.hiyo.virtualmetaboltbase.bean.b r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            byte[] r3 = r2.a();
            if (r3 == null) goto L6;
            MetaBoltRhythmPresenter.lf(this.a, r3);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.virtualmetaboltbase.b {
        final /* synthetic */ MetaBoltRhythmPresenter a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.appbase.common.c {
            final /* synthetic */ MetaBoltRhythmPresenter a;
            final /* synthetic */ String b;

            a(MetaBoltRhythmPresenter r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                com.yy.hiyo.virtualmetaboltbase.c r0 = this.a.mf();
                if (r0 == null) goto L5;
                r0.h(MetaBoltRhythmPresenter.jf(this.a));
            L5:
                com.yy.hiyo.virtualmetaboltbase.c r1 = this.a.mf();
                if (r1 == null) goto L9;
                String r2 = this.b;
                Intrinsics.e(r2);
                r1.f(r2);
                return;
            }
        }

        c(MetaBoltRhythmPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.b
        public void a(@Nullable com.yy.hiyo.virtualmetaboltbase.c r4) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.uf(r4);
            this.a.sf(true);
            com.yy.hiyo.virtualmetaboltbase.c r5 = this.a.mf();
            if (r5 == null) goto L9;
            r5.k(new a(this.a, this.b));
            return;
        }
    }

    public static final class d implements com.yy.hiyo.virtualmetaboltbase.b {
        final /* synthetic */ MetaBoltRhythmPresenter a;

        d(MetaBoltRhythmPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.b
        public void a(@Nullable com.yy.hiyo.virtualmetaboltbase.c r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.uf(r2);
            this.a.sf(true);
            this.a.tf(false);
        }
    }

    public static final class e implements com.yy.hiyo.channel.plugins.party3d.rhythm.c {
        private int a;
        final /* synthetic */ MetaBoltRhythmPresenter b;

        e(MetaBoltRhythmPresenter r1) {
            this.b = r1;
            this.a = 1;
        }

        public final void a(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.plugins.party3d.rhythm.c.a.a(this);
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            Integer r1 = ((KTV3dPresenter) this.b.getPresenter(KTV3dPresenter.class)).jf();
            if (r1 == null) goto L14;
            int r2 = r1.intValue();
            Integer r0 = ((KTV3dPresenter) this.b.getPresenter(KTV3dPresenter.class)).lf();
            if (r0 == null) goto L15;
            int r3 = r0.intValue();
            com.yy.hiyo.virtualmetaboltbase.c r4 = this.b.mf();
            if (r4 == null) goto L12;
            r4.b(r2, r3);
        L12:
            MetaBoltRhythmPresenter.kf(this.b);
            return;
        L15:
            return;
        }
    }

    static {
        o = new a(null);
    }

    public MetaBoltRhythmPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.l = "";
        this.m = new b(this);
        this.n = new e(this);
    }

    public static final /* synthetic */ b jf(MetaBoltRhythmPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void kf(MetaBoltRhythmPresenter r0) {
        r0.nf();
    }

    public static final /* synthetic */ void lf(MetaBoltRhythmPresenter r0, byte[] r1) {
        r0.rf(r1);
    }

    private final void nf() {
        u.Z(this.n);
        u.X(this.n, fd.b.h().d());
    }

    private final void pf() {
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).vf();
    }

    private final void rf(byte[] r3) {
        byte[] r4 = com.yy.hiyo.channel.plugins.party3d.virtualaction.e.a.d(4, r3);
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L6;
        r0.k(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).iI(cf()) == true) goto L5;
        return;
    L5:
        if (r3 == true) goto L8;
        this.h.d(getChannel().M2().a());
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).zf(true);
        pf();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L6;
        m.l("MetaBoltRhythmPresenter", "loadGameCompleted", new Object[0]);
        this.j = false;
        this.i = null;
        return;
    L6:
        if (TextUtils.isEmpty(this.l) == true) goto L10;
        qf(this.l);
        return;
    }

    @Nullable
    public final com.yy.hiyo.virtualmetaboltbase.c mf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        m.l("MetaBoltRhythmPresenter", "onDestroy", new Object[0]);
        com.yy.hiyo.virtualmetaboltbase.c r0 = this.i;
        if (r0 == null) goto L5;
        r0.h(null);
    L5:
        this.i = null;
        this.h.a();
    }

    public final void qf(@Nullable String r5) {
        if (((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).iI(cf()) == true) goto L6;
        m.l("MetaBoltRhythmPresenter", "enableRhythm false", new Object[0]);
        return;
    L6:
        m.l("MetaBoltRhythmPresenter", "rhythmChange:path:" + r5, new Object[0]);
        if (r5 != null) goto L9;
        String r0 = "";
    L10:
        this.l = r0;
        if (TextUtils.isEmpty(r5) == false) goto L16;
        u.Z(this.n);
        com.yy.hiyo.virtualmetaboltbase.c r6 = this.i;
        if (r6 == null) goto L18;
        r6.i();
        return;
    L18:
        return;
    L16:
        ((MateBoltPresenter) getPresenter(MateBoltPresenter.class)).rf(new c(this, r5));
        u.Z(this.n);
        this.n.a(0);
        u.X(this.n, 0);
        return;
    L9:
        r0 = r5;
        goto L10
    }

    public final void sf(boolean r1) {
        this.j = r1;
    }

    public final void tf(boolean r1) {
        this.k = r1;
    }

    public final void uf(@Nullable com.yy.hiyo.virtualmetaboltbase.c r1) {
        this.i = r1;
    }

    public final void vf(@NotNull g r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "parseData");
        Intrinsics.checkNotNullParameter(r7, "uid");
        if (r6.b() == 4) goto L5;
        return;
    L5:
        if (r6.a() == null) goto L30;
        byte[] r0 = r6.a();
        Intrinsics.e(r0);
        if (r0.length != 0) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == true) goto L32;
        com.yy.hiyo.virtualmetaboltbase.c r2 = this.i;     // Catch: Exception -> L24
        if (r2 == null) goto L15;
        if (r2 == null) goto L31;
        r2.j(r6.a(), Long.parseLong(r7));     // Catch: Exception -> L24
        return;
    L31:
        return;
    L15:
        if (this.j == false) goto L17;
        return;
    L17:
        if (this.k == true) goto L28;
        this.k = true;     // Catch: Exception -> L24
        ((MateBoltPresenter) getPresenter(MateBoltPresenter.class)).rf(new d(this));     // Catch: Exception -> L24
        return;
    L28:
        return;
    L24:
        m.d("MetaBoltRhythmPresenter", "setParseRhythmResult exception", new Object[0]);
        return;
    L32:
        return;
    L9:
        r1 = false;
        goto L10
    }
}
