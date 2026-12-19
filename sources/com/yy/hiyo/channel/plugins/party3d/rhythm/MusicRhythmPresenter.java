package com.yy.hiyo.channel.plugins.party3d.rhythm;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.base.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualActionAssemblePresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualRhythmBean;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.e;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.g;
import com.yy.mediaservice.x;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MusicRhythmPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a m = null;
    private long h;

    @NotNull
    private List<Long> i;
    private int j;

    @NotNull
    private final VirtualRhythmBean k;

    @NotNull
    private final b l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements c {
        private int a;
        final /* synthetic */ MusicRhythmPresenter b;

        b(MusicRhythmPresenter r1) {
            this.b = r1;
            this.a = 1;
        }

        public final void a(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a.a(this);
            if (this.b.isDestroyed() == false) goto L6;
            return;
        L6:
            if (MusicRhythmPresenter.jf(this.b) != null) goto L8;
        L20:
            MusicRhythmPresenter.nf(this.b);
            return;
        L8:
            if ((!MusicRhythmPresenter.jf(this.b).isEmpty()) == false) goto L20;
            Integer r0 = ((KTV3dPresenter) this.b.getPresenter(KTV3dPresenter.class)).jf();
            if (r0 == null) goto L19;
            int r1 = r0.intValue();
            MusicRhythmPresenter r2 = this.b;
            long r3 = MusicRhythmPresenter.kf(r2, MusicRhythmPresenter.jf(r2), r1);
            if (r3 == (-1)) goto L20;
            if (MusicRhythmPresenter.lf(this.b) == r3) goto L20;
            MusicRhythmPresenter.pf(this.b, this.a, r3);
            if (this.b.hf() == false) goto L18;
            MusicRhythmPresenter.mf(this.b, this.a, r3, com.yy.appbase.account.b.n());
            this.a = 1;
        L18:
            MusicRhythmPresenter.qf(this.b, r3);
            goto L20
        }
    }

    static {
        m = new a(null);
    }

    public MusicRhythmPresenter() {
        this.h = -1;
        this.i = new ArrayList();
        this.j = 1;
        this.k = new VirtualRhythmBean();
        this.l = new b(this);
    }

    public static final /* synthetic */ List jf(MusicRhythmPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ long kf(MusicRhythmPresenter r0, List r1, long r2) {
        return r0.rf(r1, r2);
    }

    public static final /* synthetic */ long lf(MusicRhythmPresenter r2) {
        return r2.h;
    }

    public static final /* synthetic */ void mf(MusicRhythmPresenter r0, int r1, long r2, long r4) {
        r0.sf(r1, r2, r4);
    }

    public static final /* synthetic */ void nf(MusicRhythmPresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ void pf(MusicRhythmPresenter r0, int r1, long r2) {
        r0.xf(r1, r2);
    }

    public static final /* synthetic */ void qf(MusicRhythmPresenter r0, long r1) {
        r0.h = r1;
    }

    private final long rf(List<Long> r9, long r10) {
        if ((!r9.isEmpty()) == false) goto L15;
        int r0 = 0;
        int r1 = r9.size();
    L5:
        if (r0 >= r1) goto L22;
        long r2 = r9.get(r0).longValue();
        if (r10 < r2) goto L14;
        int r4 = r0 + 1;
        if (r4 >= r9.size()) goto L14;
        if (r10 >= r9.get(r4).longValue()) goto L14;
        return r9.get(r4).longValue() - r2;
    L14:
        r0 = r0 + 1;
        goto L5
    L22:
        return -1;
    L15:
        return -1;
    }

    private final void sf(int r2, long r3, long r5) {
        this.k.setUid(r5);
        this.k.setDuration(r3);
        this.k.setStatus(r2);
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).mf(this.k);
    }

    private final void uf() {
        u.Z(this.l);
        u.X(this.l, fd.b.h().d());
    }

    private final void vf() {
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).vf();
    }

    private final void xf(int r3, long r4) {
        ByteBuffer r0 = ByteBuffer.allocate(7);
        r0.put((byte) this.j);
        r0.put((byte) 5);
        r0.put((byte) r3);
        r0.put(com.yy.hiyo.channel.plugins.party3d.rhythm.a.a(r4));
        e r5 = e.a;
        byte[] r6 = r0.array();
        Intrinsics.checkNotNullExpressionValue(r6, "byteBuffer.array()");
        byte[] r7 = r5.d(4, r6);
        com.yy.mediaservice.room.a r8 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r8 == null) goto L6;
        r8.k(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (((d) ServiceManagerProxy.getService(d.class)).iI(cf()) == true) goto L5;
        return;
    L5:
        if (r3 == true) goto L7;
        VirtualRhythmBean r4 = this.k;
        fd.a r5 = fd.b;
        r4.setMin(r5.h().b());
        r4.setMax(r5.h().a());
        r4.setRatio(r5.h().c());
        r4.setType(2);
        ((VirtualActionAssemblePresenter) getPresenter(VirtualActionAssemblePresenter.class)).zf(true);
        vf();
    L7:
        this.h = -1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.l);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.party3d.rhythm.b tf(@Nullable byte[] r7) {
        if (r7 != null) goto L5;
    L18:
        return null;
    L5:
        if (r7.length != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L18;
        if (r7.length != 7) goto L18;
        if (r7[0] != 1) goto L18;
        com.yy.hiyo.channel.plugins.party3d.rhythm.b r2 = new com.yy.hiyo.channel.plugins.party3d.rhythm.b();
        if (com.yy.hiyo.channel.plugins.party3d.rhythm.a.e(r7, 1, 1)[0] != 5) goto L18;
        byte r0 = com.yy.hiyo.channel.plugins.party3d.rhythm.a.e(r7, 2, 1)[0];
        byte[] r8 = com.yy.hiyo.channel.plugins.party3d.rhythm.a.e(r7, 3, 4);
        r2.d(r0);
        r2.c((long) com.yy.hiyo.channel.plugins.party3d.rhythm.a.b(r8, 0));
        return r2;
    L7:
        r1 = false;
        goto L8
    }

    public final void wf(@Nullable String r5) {
        if (((d) ServiceManagerProxy.getService(d.class)).iI(cf()) == true) goto L6;
        m.l("MusicRhythmPresenter", "enableRhythm false", new Object[0]);
        return;
    L6:
        m.l("MusicRhythmPresenter", "rhythmChange:path:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L10;
        this.i.clear();
        u.Z(this.l);
        return;
    L10:
        com.yy.hiyo.channel.plugins.party3d.rhythm.a.C1612a r6 = com.yy.hiyo.channel.plugins.party3d.rhythm.a.d(r5);
        if (r6 != null) goto L13;
        return;
    L13:
        this.i.clear();
        List<Long> r0 = this.i;
        List<Long> r1 = r6.b;
        Intrinsics.checkNotNullExpressionValue(r1, "packBean.durations");
        r0.addAll(r1);
        int r7 = r6.a;
        this.j = r7;
        if (r7 == 1) goto L16;
        return;
    L16:
        u.Z(this.l);
        this.l.a(0);
        u.X(this.l, 0);
    }

    public final void yf(@NotNull g r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "parseData");
        Intrinsics.checkNotNullParameter(r8, "uid");
        if (r7.b() == 4) goto L5;
        return;
    L5:
        if (r7.a() == null) goto L17;
        byte[] r0 = r7.a();
        Intrinsics.e(r0);
        if (r0.length != 0) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == true) goto L19;
        com.yy.hiyo.channel.plugins.party3d.rhythm.b r9 = tf(r7.a());
        if (r9 == null) goto L18;
        sf(r9.b(), r9.a(), Long.parseLong(r8));
        return;
    L18:
        return;
    L19:
        return;
    L9:
        r1 = false;
        goto L10
    }
}
