package com.yy.hiyo.ktvtool.videoktv;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.model.bean.RoomInfo;
import com.yy.hiyo.channel.cbase.module.ktv.base.g;
import com.yy.hiyo.channel.cbase.module.ktv.base.h;
import com.yy.hiyo.channel.cbase.module.ktv.base.j;
import com.yy.hiyo.channel.cbase.module.ktv.base.k;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.common.f;
import com.yy.hiyo.ktvtool.base.common.i;
import com.yy.hiyo.ktvtool.list.musiclibrary.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RadioKTVController implements com.yy.hiyo.ktvtool.base.common.b, h {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final g b;

    @NotNull
    private final f c;

    @NotNull
    private final com.yy.hiyo.ktvtool.model.c d;

    @NotNull
    private final i e;

    @NotNull
    private final LinkedHashSet<com.yy.hiyo.ktvtool.base.common.c> f;

    @NotNull
    private final LinkedHashSet<j<?>> g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final e i;

    @NotNull
    private final com.yy.hiyo.ktvtool.list.songlist.g j;

    @NotNull
    private final b k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.ktvtool.base.common.h {
        final /* synthetic */ RadioKTVController a;

        b(RadioKTVController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void b(@Nullable f r4) {
            m.l("RadioKTVController", "onViewCreate", new Object[0]);
            Iterator r0 = RadioKTVController.j(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.ktvtool.base.common.c) r0.next()).b(r4);
            goto L4
        L6:
            Iterator r5 = RadioKTVController.m(this.a).iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            ((j) r5.next()).D3();
            goto L8
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void c(@Nullable f r4) {
            m.l("RadioKTVController", "onQuited", new Object[0]);
            Iterator r0 = RadioKTVController.j(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.ktvtool.base.common.c) r0.next()).c(r4);
            goto L4
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void d(@Nullable f r4) {
            m.l("RadioKTVController", "onViewDestory", new Object[0]);
            Iterator r0 = RadioKTVController.j(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.ktvtool.base.common.c) r0.next()).d(r4);
            goto L4
        L6:
            Iterator r5 = RadioKTVController.m(this.a).iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            ((j) r5.next()).D6();
            goto L8
        }
    }

    public static final class c implements com.yy.appbase.callback.b<k> {
        final /* synthetic */ RadioKTVController a;

        c(RadioKTVController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(k r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("RadioKTVController", "getKtvPanelConfig onFail, errCode=" + r2 + ", msg=" + r3, new Object[0]);
        }

        public void a(@Nullable k r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("RadioKTVController", "getKtvPanelConfig onSuccess, data=" + r3, new Object[0]);
            RadioKTVController.l(this.a).m0(r3);
        }
    }

    static {
        l = new a(null);
    }

    public RadioKTVController(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4, @NotNull g r5) {
        Intrinsics.checkNotNullParameter(r4, "roomPageContext");
        Intrinsics.checkNotNullParameter(r5, "ktvCallback");
        this.a = r4;
        this.b = r5;
        f r0 = new f();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.context.ChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage>");
        r0.c((ChannelPageContext) r4);
        this.c = r0;
        this.d = new com.yy.hiyo.ktvtool.model.c(1);
        i r6 = new i();
        this.e = r6;
        this.f = new LinkedHashSet();
        LinkedHashSet<j<?>> r1 = new LinkedHashSet();
        this.g = r1;
        this.h = kotlin.k.b(new RadioKTVController$ktvPanelPresenter$2(this));
        e r2 = new e(r5.a(), this);
        r6.d(r2.I());
        r1.add(r2);
        this.i = r2;
        com.yy.hiyo.ktvtool.list.songlist.g r3 = new com.yy.hiyo.ktvtool.list.songlist.g(r5.a(), this);
        r6.e(r3.m());
        r1.add(r3);
        this.j = r3;
        this.k = new b(this);
    }

    public static final /* synthetic */ g i(RadioKTVController r0) {
        return r0.b;
    }

    public static final /* synthetic */ LinkedHashSet j(RadioKTVController r0) {
        return r0.f;
    }

    public static final /* synthetic */ i k(RadioKTVController r0) {
        return r0.e;
    }

    public static final /* synthetic */ d l(RadioKTVController r0) {
        return r0.n();
    }

    public static final /* synthetic */ LinkedHashSet m(RadioKTVController r0) {
        return r0.g;
    }

    private final d n() {
        return (d) this.h.getValue();
    }

    private final boolean o() {
        f r0 = this.d.getContext();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1 = r0.a();
        if (r1 == null) goto L11;
        e0 r2 = r1.getChannel();
        if (r2 == null) goto L11;
        d1 r3 = r2.t3();
        if (r3 == null) goto L11;
        Boolean r4 = Boolean.valueOf(r3.N());
    L13:
        return com.yy.appbase.extension.a.a(r4);
    L11:
        r4 = null;
        goto L13
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public int B() {
        return this.b.B();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public void C() {
        this.b.C();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public void D(long r2) {
        this.b.D(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.h
    public void a() {
        m.l("RadioKTVController", "closeKTV", new Object[0]);
        this.k.d(this.c);
        this.d.onDestroy();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b, com.yy.hiyo.ktvtool.base.inter.controller.b
    @NotNull
    public com.yy.hiyo.ktvtool.base.common.d b() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.h
    public void c() {
        boolean r0 = false;
        m.l("RadioKTVController", "startKTV", new Object[0]);
        this.d.onCreate(this.c);
        this.k.b(this.c);
        n().J0();
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1 = this.a;
        if ((r1 instanceof ChannelPageContext) == false) goto L5;
        ChannelPageContext r2 = (ChannelPageContext) r1;
    L7:
        if (r2 == null) goto L15;
        RoomData r3 = r2.h();
        if (r3 == null) goto L15;
        RoomInfo r4 = r3.getRoomInfo();
        if (r4 == null) goto L15;
        if (r4.isRoomOwner(com.yy.appbase.account.b.n()) != true) goto L15;
        r0 = true;
    L15:
        if (r0 == false) goto L17;
    L18:
        this.b.F(new c(this));
        return;
    L17:
        if (o() == true) goto L18;
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public void d(long r2) {
        this.b.H(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.h
    public void e(boolean r4) {
        m.l("RadioKTVController", "changeMode, isVideoMode=" + r4, new Object[0]);
        n().y(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.h
    public int f() {
        com.yy.hiyo.ktvtool.model.c r0 = this.d;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.cbase.module.ktv.room.b r1 = r0.a();
        if (r1 == null) goto L11;
        KTVRoomData r2 = r1.getCurrentKTVRoomData();
        if (r2 == null) goto L11;
        KTVRoomSongInfo r3 = r2.getCurrentSongInfo();
        if (r3 == null) goto L11;
        return r3.getStatus();
    L11:
        return -1;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    @NotNull
    public RoomData g() {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.a;
        RoomData r2 = null;
        if ((r0 instanceof ChannelPageContext) == false) goto L5;
        ChannelPageContext r1 = (ChannelPageContext) r0;
    L6:
        if (r1 == null) goto L8;
        r2 = r1.h();
    L8:
        if (r2 == null) goto L10;
        return r2;
    L10:
        return new RoomData();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    @NotNull
    public i h() {
        return this.e;
    }
}
