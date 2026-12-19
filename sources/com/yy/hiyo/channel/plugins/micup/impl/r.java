package com.yy.hiyo.channel.plugins.micup.impl;

import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.plugins.micup.songrepo.SongRepoTag;
import common.Header;
import net.ihago.room.srv.micup.ChooseSongLibReq;
import net.ihago.room.srv.micup.ChooseSongLibRes;
import net.ihago.room.srv.micup.ChooseSongLibTypeNotify;
import net.ihago.room.srv.micup.MicUPNotify;
import net.ihago.room.srv.micup.SongLibTypeInfo;
import net.ihago.room.srv.micup.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class r implements com.yy.hiyo.channel.plugins.micup.interfaces.o {
    private String a;
    private com.yy.hiyo.channel.plugins.micup.songrepo.g b;
    private com.yy.hiyo.channel.plugins.micup.interfaces.p c;
    private com.yy.hiyo.channel.plugins.micup.songrepo.f d;
    private com.yy.hiyo.proto.callback.f<MicUPNotify> e;

    class a implements com.yy.hiyo.proto.callback.f<MicUPNotify> {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull MicUPNotify r3) {
            if (com.yy.base.utils.r.e(r.h(this.a)) == false) goto L5;
            return;
        L5:
            Header r0 = r3.header;
            if (r0 == null) goto L8;
            String r1 = r0.roomid;
        L10:
            if (r1.equals(r.h(this.a)) == true) goto L13;
            return;
        L13:
            if (r3.uri != Uri.kUriChooseSongLib) goto L16;
            r.i(this.a, r3.choose_song_lib_type);
            return;
        L16:
            return;
        L8:
            r1 = "";
            goto L10
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.room.srv.micup";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((MicUPNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b extends com.yy.hiyo.proto.callback.k<ChooseSongLibRes> {
        final /* synthetic */ com.yy.appbase.common.f g;
        final /* synthetic */ r h;

        b(r r1, com.yy.appbase.common.f r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((ChooseSongLibRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.appbase.common.f r0 = this.g;
            if (r0 == null) goto L6;
            r0.a(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((ChooseSongLibRes) r1, r2, r4);
        }

        public void x(@NonNull ChooseSongLibRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            if (this.g != null) goto L5;
            return;
        L5:
            if (q(r2) == false) goto L7;
            this.g.onSuccess(Boolean.TRUE);
            return;
        L7:
            this.g.a(r2, r4);
        }
    }

    class c implements com.yy.appbase.common.f<com.yy.hiyo.channel.plugins.micup.songrepo.g> {
        final /* synthetic */ com.yy.appbase.common.f a;
        final /* synthetic */ r b;

        c(r r1, com.yy.appbase.common.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        public void b(@Nullable com.yy.hiyo.channel.plugins.micup.songrepo.g r2) {
            r.j(this.b, r2);
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(@Nullable com.yy.hiyo.channel.plugins.micup.songrepo.g r1) {
            b(r1);
        }
    }

    public r(String r2) {
        this.d = new com.yy.hiyo.channel.plugins.micup.songrepo.f();
        this.e = new a(this);
        this.a = r2;
    }

    public static /* synthetic */ void f(r r0, DefaultWindow r1, com.yy.hiyo.channel.plugins.micup.songrepo.j r2, com.yy.hiyo.channel.plugins.micup.songrepo.b r3, com.yy.hiyo.channel.plugins.micup.songrepo.g r4) {
        r0.k(r1, r2, r3, r4);
    }

    public static /* synthetic */ void g(r r0, DefaultWindow r1, com.yy.hiyo.channel.plugins.micup.songrepo.j r2) {
        r0.l(r1, r2);
    }

    static /* synthetic */ String h(r r0) {
        return r0.a;
    }

    static /* synthetic */ void i(r r0, ChooseSongLibTypeNotify r1) {
        r0.m(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.songrepo.g j(r r0, com.yy.hiyo.channel.plugins.micup.songrepo.g r1) {
        r0.b = r1;
        return r1;
    }

    private /* synthetic */ void k(DefaultWindow r2, com.yy.hiyo.channel.plugins.micup.songrepo.j r3, com.yy.hiyo.channel.plugins.micup.songrepo.b r4, com.yy.hiyo.channel.plugins.micup.songrepo.g r5) {
        r2.getPanelLayer().jc(r3, true);
        if (r4 == null) goto L6;
        r4.Xa(r5);
    L6:
        if (com.yy.base.utils.r.e(this.a) == true) goto L9;
        com.yy.hiyo.channel.plugins.micup.j.i(this.a, r5.a());
        return;
    }

    private /* synthetic */ void l(DefaultWindow r2, com.yy.hiyo.channel.plugins.micup.songrepo.j r3) {
        r2.getPanelLayer().jc(r3, true);
        if (com.yy.base.utils.r.e(this.a) == true) goto L6;
        com.yy.hiyo.channel.plugins.micup.j.h(this.a);
        return;
    }

    private void m(ChooseSongLibTypeNotify r5) {
        if (this.c == null) goto L8;
        SongLibTypeInfo r6 = r5.info;
        if (r6 == null) goto L9;
        com.yy.hiyo.channel.plugins.micup.songrepo.g r0 = new com.yy.hiyo.channel.plugins.micup.songrepo.g(r6.id.longValue(), r6.name, SongRepoTag.NONE);
        this.b = r0;
        this.c.Fd(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void a(com.yy.hiyo.channel.plugins.micup.interfaces.p r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void b(com.yy.appbase.common.f<com.yy.hiyo.channel.plugins.micup.songrepo.g> r4) {
        if (com.yy.base.utils.r.e(this.a) == false) goto L5;
        return;
    L5:
        this.d.b(this.a, new c(this, r4));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    @androidx.annotation.Nullable
    public com.yy.hiyo.channel.plugins.micup.songrepo.g c() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void d(com.yy.hiyo.channel.plugins.micup.songrepo.g r6, com.yy.appbase.common.f<Boolean> r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.channel.plugins.micup.songrepo.g r0 = this.b;
        if (r0 == null) goto L10;
        if (r0.a() != r6.a()) goto L10;
        return;
    L10:
        if (com.yy.base.utils.r.e(this.a) == false) goto L12;
        return;
    L12:
        ChooseSongLibReq r8 = new ChooseSongLibReq.Builder().song_lib_type(Long.valueOf(r6.a())).build();
        com.yy.hiyo.proto.r.o().I(this.a, r8, new b(this, r7));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void destroy() {
        com.yy.hiyo.proto.r.o().S(this.e);
        this.b = null;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void e(final DefaultWindow r4, final com.yy.hiyo.channel.plugins.micup.songrepo.b r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        final com.yy.hiyo.channel.plugins.micup.songrepo.j r0 = new com.yy.hiyo.channel.plugins.micup.songrepo.j(r4.getContext(), this.d);
        r0.setSongRepoSelectListener(new p(this, r4, r0, r5));
        r0.setOutsideClickListener(new q(this, r4, r0));
        r4.getPanelLayer().xc(r0, true);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.o
    public void init() {
        com.yy.hiyo.proto.r.o().B(this.e);
    }
}
