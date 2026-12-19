package com.yy.hiyo.screenlive.base;

import android.os.SystemClock;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.share.ContinueReq;
import net.ihago.channel.srv.share.ContinueRes;
import net.ihago.channel.srv.share.GetStatusReq;
import net.ihago.channel.srv.share.GetStatusRes;
import net.ihago.channel.srv.share.PauseReq;
import net.ihago.channel.srv.share.PauseRes;
import net.ihago.channel.srv.share.ShareNotify;
import net.ihago.channel.srv.share.StartReq;
import net.ihago.channel.srv.share.StartRes;
import net.ihago.channel.srv.share.StatusSwitchNotify;
import net.ihago.channel.srv.share.StopReq;
import net.ihago.channel.srv.share.StopRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ScreenLiveDataPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a p = null;

    @Nullable
    private WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> h;

    @Nullable
    private WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> i;
    private boolean j;
    private long k;
    private long l;

    @NotNull
    private final ScreenLivePluginData m;

    @NotNull
    private String n;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<ShareNotify> o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<ShareNotify> {
        final /* synthetic */ ScreenLiveDataPresenter a;

        b(ScreenLiveDataPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull ShareNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (r4.__isDefaultInstance() == false) goto L5;
            return;
        L5:
            if (r4.status_switch.__isDefaultInstance() == true) goto L12;
            String r0 = r4.status_switch.cid;
            if (p1.m(r0, this.a.e()) == false) goto L9;
            ScreenLiveDataPresenter.sf(this.a, r4.status_switch);
            return;
        L9:
            com.yy.base.logger.m.d("ScreenCaptureDataPresenter", "cid not equals, notify:" + r4.status_switch + ", cid:" + r0 + ", cur:" + this.a.e(), new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.share";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((ShareNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<ContinueRes> {
        final /* synthetic */ ScreenLiveDataPresenter g;
        final /* synthetic */ com.yy.appbase.callback.b<ScreenLivePluginData> h;

        c(ScreenLiveDataPresenter r1, com.yy.appbase.callback.b<ScreenLivePluginData> r2, String r3, boolean r4) {
            this.g = r1;
            this.h = r2;
            super(r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ContinueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            ScreenLiveDataPresenter.mf(this.g, r4, r3);
            com.yy.appbase.callback.b<ScreenLivePluginData> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ContinueRes) r1, r2, r4);
        }

        public void x(@NotNull ContinueRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "continueLive onResponse:" + r4 + ", code:" + r5 + ", tips:" + r7, new Object[0]);
            if (q(r5) == false) goto L5;
            ScreenLiveDataPresenter.kf(this.g, this.h);
            return;
        L5:
            int r6 = (int) r5;
            ScreenLiveDataPresenter.mf(this.g, r6, r7);
            com.yy.appbase.callback.b<ScreenLivePluginData> r8 = this.h;
            if (r8 == null) goto L10;
            r8.W8(r6, r7, new Object[0]);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<StartRes> {
        final /* synthetic */ ScreenLiveDataPresenter g;
        final /* synthetic */ com.yy.appbase.callback.b<ScreenLivePluginData> h;

        d(ScreenLiveDataPresenter r1, com.yy.appbase.callback.b<ScreenLivePluginData> r2, String r3, boolean r4) {
            this.g = r1;
            this.h = r2;
            super(r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StartRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            ScreenLiveDataPresenter.jf(this.g).setValue("Kvo_live_status", 0);
            ScreenLiveDataPresenter.nf(this.g, r6, r5);
            com.yy.appbase.callback.b<ScreenLivePluginData> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StartRes) r1, r2, r4);
        }

        public void x(@NotNull StartRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "startStatus onResponse:" + r5 + ", code:" + r6 + ", tips:" + r8, new Object[0]);
            if (q(r6) == false) goto L5;
            ScreenLiveDataPresenter r7 = this.g;
            com.yy.appbase.callback.b<ScreenLivePluginData> r9 = this.h;
            String r10 = r5.share_id;
            Intrinsics.checkNotNullExpressionValue(r10, "res.share_id");
            ScreenLiveDataPresenter.lf(r7, r9, r10);
            return;
        L5:
            ScreenLiveDataPresenter.jf(this.g).setValue("Kvo_live_status", 0);
            int r11 = (int) r6;
            ScreenLiveDataPresenter.nf(this.g, r11, r8);
            com.yy.appbase.callback.b<ScreenLivePluginData> r12 = this.h;
            if (r12 == null) goto L10;
            r12.W8(r11, r8, new Object[0]);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<PauseRes> {
        final /* synthetic */ com.yy.appbase.callback.b<ScreenLivePluginData> g;
        final /* synthetic */ ScreenLiveDataPresenter h;

        e(com.yy.appbase.callback.b<ScreenLivePluginData> r1, ScreenLiveDataPresenter r2, String r3, boolean r4) {
            this.g = r1;
            this.h = r2;
            super(r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PauseRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<ScreenLivePluginData> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PauseRes) r1, r2, r4);
        }

        public void x(@NotNull PauseRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "pauseLive onResponse:" + r4 + ", code:" + r5 + ", tips:" + r7, new Object[0]);
            if (q(r5) == false) goto L5;
            ScreenLiveDataPresenter.pf(this.h, this.g);
            return;
        L5:
            com.yy.appbase.callback.b<ScreenLivePluginData> r6 = this.g;
            if (r6 == null) goto L10;
            r6.W8((int) r5, r7, new Object[0]);
            return;
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetStatusRes> {
        final /* synthetic */ ScreenLiveDataPresenter g;
        final /* synthetic */ com.yy.appbase.callback.b<ScreenLivePluginData> h;

        f(ScreenLiveDataPresenter r1, com.yy.appbase.callback.b<ScreenLivePluginData> r2, String r3, boolean r4) {
            this.g = r1;
            this.h = r2;
            super(r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<ScreenLivePluginData> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetStatusRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "requestLiveStatus onResponse status:" + r5.status + ", uid:" + r5.sharer_uid + ", code:" + r6 + ", cid:" + this.g.e(), new Object[0]);
            if (q(r6) == false) goto L11;
            ScreenLiveDataPresenter.jf(this.g).setValue("Kvo_uid", r5.sharer_uid);
            ScreenLivePluginData r7 = ScreenLiveDataPresenter.jf(this.g);
            ScreenLivePluginData.a r9 = ScreenLivePluginData.Companion;
            Integer r10 = r5.status;
            if (r10 != null) goto L7;
            int r11 = 0;
        L8:
            r7.setValue("Kvo_live_status", Integer.valueOf(r9.a(r11)));
            ScreenLiveDataPresenter r12 = this.g;
            String r13 = r5.share_id;
            Intrinsics.checkNotNullExpressionValue(r13, "res.share_id");
            ScreenLiveDataPresenter.qf(r12, r13);
            com.yy.appbase.callback.b<ScreenLivePluginData> r14 = this.h;
            if (r14 == null) goto L15;
            r14.O1(ScreenLiveDataPresenter.jf(this.g), new Object[0]);
            return;
        L15:
            return;
        L7:
            r11 = r10.intValue();
            goto L8
        L11:
            com.yy.appbase.callback.b<ScreenLivePluginData> r15 = this.h;
            if (r15 == null) goto L17;
            r15.W8((int) r6, r8, new Object[0]);
            return;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<StopRes> {
        final /* synthetic */ com.yy.appbase.callback.b<ScreenLivePluginData> g;
        final /* synthetic */ ScreenLiveDataPresenter h;

        g(com.yy.appbase.callback.b<ScreenLivePluginData> r1, ScreenLiveDataPresenter r2, String r3, boolean r4) {
            this.g = r1;
            this.h = r2;
            super(r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StopRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<ScreenLivePluginData> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StopRes) r1, r2, r4);
        }

        public void x(@NotNull StopRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "stopLive onResponse:" + r4 + ", code:" + r5 + ", tips:" + r7, new Object[0]);
            if (q(r5) == false) goto L5;
            ScreenLiveDataPresenter.rf(this.h, this.g);
            return;
        L5:
            com.yy.appbase.callback.b<ScreenLivePluginData> r6 = this.g;
            if (r6 == null) goto L10;
            r6.W8((int) r5, r7, new Object[0]);
            return;
        }
    }

    static {
        p = new a(null);
    }

    public ScreenLiveDataPresenter() {
        this.m = new ScreenLivePluginData();
        this.n = "";
        this.o = new b(this);
    }

    private static final void Af(ScreenLiveDataPresenter r3, com.yy.appbase.callback.b<ScreenLivePluginData> r4) {
        r3.m.setValue("Kvo_uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r3.m.setValue("Kvo_live_status", 1);
        r3.Gf();
        if (r4 == null) goto L6;
        r4.O1(r3.m, new Object[0]);
        return;
    }

    private final void Bf(com.yy.appbase.callback.b<ScreenLivePluginData> r7) {
        StartReq r0 = new StartReq.Builder().cid(e()).build();
        r.o().N(e(), r0, new d(this, r7, "ScreenCaptureDataPresenter startLive", this.j));
        if (this.j == false) goto L6;
        Cf(this, r7, "");
        return;
    }

    private static final void Cf(ScreenLiveDataPresenter r3, com.yy.appbase.callback.b<ScreenLivePluginData> r4, String r5) {
        r3.m.setValue("Kvo_uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r3.m.setValue("Kvo_live_status", 1);
        r3.If();
        if (r4 == null) goto L5;
        r4.O1(r3.m, new Object[0]);
    L5:
        r3.n = r5;
    }

    private final void Ff(int r3, String r4) {
        WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> r0 = this.i;
        if (r0 == null) goto L7;
        com.yy.appbase.callback.b<ScreenLivePluginData> r1 = r0.get();
        if (r1 == null) goto L7;
        r1.W8(r3, r4, new Object[0]);
    L7:
        this.i = null;
    }

    private final void Gf() {
        WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> r0 = this.i;
        if (r0 == null) goto L7;
        com.yy.appbase.callback.b<ScreenLivePluginData> r1 = r0.get();
        if (r1 == null) goto L7;
        r1.O1(this.m, new Object[0]);
    L7:
        this.i = null;
        this.k = SystemClock.elapsedRealtime();
    }

    private final void Hf(int r3, String r4) {
        WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> r0 = this.h;
        if (r0 == null) goto L7;
        com.yy.appbase.callback.b<ScreenLivePluginData> r1 = r0.get();
        if (r1 == null) goto L7;
        r1.W8(r3, r4, new Object[0]);
    L7:
        this.h = null;
    }

    private final void If() {
        WeakReference<com.yy.appbase.callback.b<ScreenLivePluginData>> r0 = this.h;
        if (r0 == null) goto L7;
        com.yy.appbase.callback.b<ScreenLivePluginData> r1 = r0.get();
        if (r1 == null) goto L7;
        r1.O1(this.m, new Object[0]);
    L7:
        this.h = null;
        i.a.d(e());
        this.k = SystemClock.elapsedRealtime();
    }

    private static final void Kf(ScreenLiveDataPresenter r9, com.yy.appbase.callback.b<ScreenLivePluginData> r10) {
        r9.m.setValue("Kvo_uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r9.m.setValue("Kvo_live_status", 2);
        if (r10 == null) goto L6;
        r10.O1(r9.m, new Object[0]);
    L6:
        if (r9.k <= 0) goto L9;
        r9.l += SystemClock.elapsedRealtime() - r9.k;
        r9.k = 0;
        com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "pauseLive liveDuration = " + r9.l, new Object[0]);
        return;
    }

    private static final void Of(ScreenLiveDataPresenter r4, com.yy.appbase.callback.b<ScreenLivePluginData> r5) {
        r4.m.setValue("Kvo_uid", 0);
        r4.m.setValue("Kvo_live_status", 3);
        if (r5 == null) goto L6;
        r5.O1(r4.m, new Object[0]);
        return;
    }

    private final void Pf(StatusSwitchNotify r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateStatus uid:");
        String r1 = null;
        if (r6 == null) goto L5;
        Long r2 = r6.sharer_uid;
    L6:
        r0.append(r2);
        r0.append(", status:");
        if (r6 == null) goto L9;
        Integer r3 = r6.status;
    L10:
        r0.append(r3);
        int r4 = 0;
        com.yy.base.logger.m.l("ScreenCaptureDataPresenter", r0.toString(), new Object[0]);
        ScreenLivePluginData r5 = this.m;
        if (r6 == null) goto L13;
        Long r7 = r6.sharer_uid;
    L14:
        r5.setValue("Kvo_uid", r7);
        ScreenLivePluginData.a r8 = ScreenLivePluginData.Companion;
        if (r6 == null) goto L17;
        Integer r9 = r6.status;
    L18:
        if (r9 == null) goto L21;
        r4 = r9.intValue();
    L21:
        int r10 = r8.a(r4);
        this.m.setValue("Kvo_live_status", Integer.valueOf(r10));
        if (r10 != 0) goto L24;
    L26:
        this.k = 0;
        this.l = 0;
    L27:
        if (r6 == null) goto L29;
        r1 = r6.share_id;
    L29:
        if (r1 != null) goto L31;
        r1 = "";
    L31:
        this.n = r1;
        return;
    L24:
        if (r10 == 3) goto L26;
    L17:
        r9 = null;
        goto L18
    L13:
        r7 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ ScreenLivePluginData jf(ScreenLiveDataPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void kf(ScreenLiveDataPresenter r0, com.yy.appbase.callback.b r1) {
        Af(r0, r1);
    }

    public static final /* synthetic */ void lf(ScreenLiveDataPresenter r0, com.yy.appbase.callback.b r1, String r2) {
        Cf(r0, r1, r2);
    }

    public static final /* synthetic */ void mf(ScreenLiveDataPresenter r0, int r1, String r2) {
        r0.Ff(r1, r2);
    }

    public static final /* synthetic */ void nf(ScreenLiveDataPresenter r0, int r1, String r2) {
        r0.Hf(r1, r2);
    }

    public static final /* synthetic */ void pf(ScreenLiveDataPresenter r0, com.yy.appbase.callback.b r1) {
        Kf(r0, r1);
    }

    public static final /* synthetic */ void qf(ScreenLiveDataPresenter r0, String r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void rf(ScreenLiveDataPresenter r0, com.yy.appbase.callback.b r1) {
        Of(r0, r1);
    }

    public static final /* synthetic */ void sf(ScreenLiveDataPresenter r0, StatusSwitchNotify r1) {
        r0.Pf(r1);
    }

    private final void zf(com.yy.appbase.callback.b<ScreenLivePluginData> r7) {
        ContinueReq r0 = new ContinueReq.Builder().cid(e()).build();
        r.o().N(e(), r0, new c(this, r7, "ScreenCaptureDataPresenter continueLive", this.j));
        if (this.j == false) goto L6;
        Af(this, r7);
        return;
    }

    public final void Df() {
        Hf(0, "captureFail");
        Ff(0, "captureFail");
    }

    public final void Ef(@Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r3) {
        int r0 = this.m.getLiveStatus();
        if (r0 != 0) goto L5;
    L10:
        Bf(r3);
        return;
    L5:
        if (r0 != 2) goto L7;
        zf(r3);
        return;
    L7:
        if (r0 == 3) goto L10;
    }

    @NotNull
    public ScreenLivePluginData Jf(@Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r7) {
        PauseReq r0 = new PauseReq.Builder().cid(e()).build();
        r.o().N(e(), r0, new e(r7, this, "ScreenCaptureDataPresenter pauseLive", this.j));
        if (this.j == false) goto L6;
        Kf(this, r7);
    L6:
        return this.m;
    }

    @NotNull
    public ScreenLivePluginData Lf(@Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r7) {
        GetStatusReq r0 = new GetStatusReq.Builder().cid(e()).build();
        r.o().N(e(), r0, new f(this, r7, "ScreenCaptureDataPresenter requestLiveStatus", this.j));
        return this.m;
    }

    @NotNull
    public ScreenLivePluginData Mf(@NotNull String r2, @Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r3) {
        Intrinsics.checkNotNullParameter(r2, "avatarUrl");
        this.h = new WeakReference(r3);
        this.m.notifyStart();
        return this.m;
    }

    @NotNull
    public ScreenLivePluginData Nf(@Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r7) {
        StopReq r0 = new StopReq.Builder().cid(e()).build();
        r.o().N(e(), r0, new g(r7, this, "ScreenCaptureDataPresenter stopLive", this.j));
        if (this.j == false) goto L6;
        Of(this, r7);
    L6:
        return this.m;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r.o().B(this.o);
        Lf(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        r.o().S(this.o);
        if (yf() == false) goto L6;
        Nf(null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @NotNull
    public ScreenLivePluginData tf(@Nullable com.yy.appbase.callback.b<ScreenLivePluginData> r2) {
        this.i = new WeakReference(r2);
        this.m.notifyStart();
        return this.m;
    }

    public long uf() {
        if (this.m.getLivingUid() != com.yy.appbase.account.b.n()) goto L14;
        int r0 = this.m.getLiveStatus();
        if (r0 != 1) goto L7;
    L9:
        long r1 = this.l;
        com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "getLiveDuration lastLiveDuration = " + this.l, new Object[0]);
        if (this.k <= 0) goto L12;
        long r4 = SystemClock.elapsedRealtime() - this.k;
        r1 = r1 + r4;
        com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "getLiveDuration curLiveDuration = " + r4, new Object[0]);
    L12:
        com.yy.base.logger.m.l("ScreenCaptureDataPresenter", "getLiveDuration finalDuration = " + r1, new Object[0]);
        return r1;
    L7:
        if (r0 == 2) goto L9;
    L14:
        return 0;
    }

    @NotNull
    public ScreenLivePluginData vf() {
        return this.m;
    }

    @NotNull
    public String wf() {
        return this.n;
    }

    public boolean xf() {
        if (this.m.getLiveStatus() != 1) goto L5;
        return true;
    L5:
        if (this.m.getLiveStatus() == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean yf() {
        if (this.m.getLivingUid() == com.yy.appbase.account.b.n()) goto L5;
    L9:
        return false;
    L5:
        if (this.m.getLiveStatus() != 1) goto L7;
        return true;
    L7:
        if (this.m.getLiveStatus() != 2) goto L9;
        return true;
    }
}
