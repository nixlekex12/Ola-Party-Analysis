package com.yy.hiyo.channel.plugins.pickme.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.ihago.room.srv.makefriend.ChangeToShowAnimationStageReq;
import net.ihago.room.srv.makefriend.ChangeToShowAnimationStageRes;
import net.ihago.room.srv.makefriend.FriendInfo;
import net.ihago.room.srv.makefriend.FriendNotify;
import net.ihago.room.srv.makefriend.GetRoundInfoReq;
import net.ihago.room.srv.makefriend.GetRoundInfoRes;
import net.ihago.room.srv.makefriend.GetVipSeatGiftDataReq;
import net.ihago.room.srv.makefriend.GetVipSeatGiftDataRes;
import net.ihago.room.srv.makefriend.NewRoundReq;
import net.ihago.room.srv.makefriend.NewRoundRes;
import net.ihago.room.srv.makefriend.PublishResultNotify;
import net.ihago.room.srv.makefriend.PublishResultReq;
import net.ihago.room.srv.makefriend.PublishResultRes;
import net.ihago.room.srv.makefriend.RoundStatus;
import net.ihago.room.srv.makefriend.SelectFriendItem;
import net.ihago.room.srv.makefriend.SelectFriendNotify;
import net.ihago.room.srv.makefriend.SelectFriendReq;
import net.ihago.room.srv.makefriend.SelectFriendRes;
import net.ihago.room.srv.makefriend.StartPublishResultReq;
import net.ihago.room.srv.makefriend.StartPublishResultRes;
import net.ihago.room.srv.makefriend.StartSelectFriendReq;
import net.ihago.room.srv.makefriend.StartSelectFriendRes;
import net.ihago.room.srv.makefriend.Uri;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.yy.hiyo.channel.plugins.pickme.model.base.b, com.yy.hiyo.proto.callback.f<FriendNotify> {
    private final List<com.yy.hiyo.channel.plugins.pickme.model.base.a> a;
    private String b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.model.a$a, reason: collision with other inner class name */
    class C1620a extends k<GetRoundInfoRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.d g;
        final /* synthetic */ a h;

        C1620a(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetRoundInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.channel.plugins.pickme.model.base.d r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetRoundInfoRes) r1, r2, r4);
        }

        public void x(@NonNull GetRoundInfoRes r6, long r7, String r9) {
            super.w(r6, r7, r9);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r7 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r7, r9);
            return;
        L9:
            com.yy.hiyo.channel.plugins.pickme.bean.f r8 = new com.yy.hiyo.channel.plugins.pickme.bean.f();
            int r10 = this.h.n(r6.status);
            if (r10 != (-1)) goto L12;
            r8.j(false);
        L14:
            if (r6.hasIntroduce.booleanValue() == false) goto L16;
            r8.g(true);
        L17:
            ArrayList r11 = new ArrayList();
            List<FriendInfo> r12 = r6.select_friends;
            if (r12 == null) goto L23;
            Iterator<FriendInfo> r13 = r12.iterator();
        L21:
            if (r13.hasNext() == false) goto L23;
            FriendInfo r0 = r13.next();
            com.yy.hiyo.channel.plugins.pickme.bean.d r2 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
            r2.f(r0.from_uid.longValue());
            r2.d(r0.to_uid.longValue());
            r2.e(1);
            r11.add(r2);
        L23:
            List<FriendInfo> r14 = r6.publish_friends;
            if (r14 == null) goto L29;
            Iterator<FriendInfo> r15 = r14.iterator();
        L27:
            if (r15.hasNext() == false) goto L29;
            FriendInfo r1 = r15.next();
            com.yy.hiyo.channel.plugins.pickme.bean.d r3 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
            r3.f(r1.from_uid.longValue());
            r3.d(r1.to_uid.longValue());
            r3.e(2);
            r11.add(r3);
        L29:
            r8.h(r11);
            ArrayList r16 = new ArrayList();
            if (r6.cp_values.isEmpty() == true) goto L32;
            r16.addAll(r6.cp_values);
        L32:
            r8.f(r16);
            this.g.onSuccess(r8);
            return;
        L16:
            r8.g(false);
            goto L17
        L12:
            r8.j(true);
            r8.i(r10);
            goto L14
        }
    }

    class b extends k<StartSelectFriendRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        b(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((StartSelectFriendRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            m.d("FTPickMe#ProtoService", "start select friend onError: %s, code: ", new Object[]{r4, Integer.valueOf(r5)});
            com.yy.hiyo.channel.plugins.pickme.model.base.c r0 = this.g;
            if (r0 == null) goto L6;
            r0.a(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((StartSelectFriendRes) r1, r2, r4);
        }

        public void x(@NonNull StartSelectFriendRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            m.l("FTPickMe#ProtoService", "start select friend success code: %s,msg: %s", new Object[]{Long.valueOf(r4), r6});
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class c extends k<SelectFriendRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        c(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SelectFriendRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.channel.plugins.pickme.model.base.c r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SelectFriendRes) r1, r2, r4);
        }

        public void x(@NonNull SelectFriendRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class d extends k<NewRoundRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        d(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((NewRoundRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.channel.plugins.pickme.model.base.c r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((NewRoundRes) r1, r2, r4);
        }

        public void x(@NonNull NewRoundRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class e extends k<StartPublishResultRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        e(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((StartPublishResultRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            this.g.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((StartPublishResultRes) r1, r2, r4);
        }

        public void x(@NonNull StartPublishResultRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class f extends k<PublishResultRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        f(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((PublishResultRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.channel.plugins.pickme.model.base.c r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((PublishResultRes) r1, r2, r4);
        }

        public void x(@NonNull PublishResultRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class g extends k<ChangeToShowAnimationStageRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.c g;
        final /* synthetic */ a h;

        g(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.c r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((ChangeToShowAnimationStageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.hiyo.channel.plugins.pickme.model.base.c r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((ChangeToShowAnimationStageRes) r1, r2, r4);
        }

        public void x(@NonNull ChangeToShowAnimationStageRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (this.g != null) goto L6;
            return;
        L6:
            if (r4 == ProtoResult.SUCCESS.getCode()) goto L9;
            this.g.a(r4, r6);
            return;
        L9:
            this.g.onSuccess();
        }
    }

    class h extends k<GetVipSeatGiftDataRes> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.d g;
        final /* synthetic */ a h;

        h(a r1, com.yy.hiyo.channel.plugins.pickme.model.base.d r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetVipSeatGiftDataRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            this.g.a(r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetVipSeatGiftDataRes) r1, r2, r4);
        }

        public void x(@NonNull GetVipSeatGiftDataRes r5, long r6, String r8) {
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L5;
            this.g.onSuccess(new com.yy.hiyo.channel.plugins.pickme.bean.h(r5.room_highest_uid.longValue(), r5.room_highest_diamonds.longValue()));
            return;
        L5:
            this.g.a(r6, "");
        }
    }

    static /* synthetic */ class i {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RoundStatus.values().length];
            a = r0;
            r0[RoundStatus.NotStart.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[RoundStatus.Introduce.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[RoundStatus.SelectFriend.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[RoundStatus.PublishResult.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[RoundStatus.CPGiftStage.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[RoundStatus.CPShowStage.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[RoundStatus.GameOver.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public a(String r2) {
        this.a = new LinkedList();
        this.b = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void a(@Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r5) {
        StartSelectFriendReq r0 = new StartSelectFriendReq().newBuilder().build();
        r.o().N(this.b, r0, new b(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void b(@Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r5) {
        StartPublishResultReq r0 = new StartPublishResultReq.Builder().build();
        r.o().N(this.b, r0, new e(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void c(long r4, boolean r6, @Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r7) {
        FriendInfo r5 = new FriendInfo.Builder().from_uid(Long.valueOf(com.yy.appbase.account.b.n())).to_uid(Long.valueOf(r4)).build();
        SelectFriendItem r8 = new SelectFriendItem.Builder().friend(r5).select(Boolean.valueOf(r6)).build();
        SelectFriendReq r9 = new SelectFriendReq.Builder().select_friend_items(Collections.singletonList(r8)).build();
        r.o().N(this.b, r9, new c(this, r7));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void d(com.yy.hiyo.channel.plugins.pickme.model.base.a r2) {
        this.a.remove(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void e() {
        r.o().S(this);
        this.a.clear();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void f(long r3, @Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r5) {
        PublishResultReq r4 = new PublishResultReq.Builder().uids(Collections.singletonList(Long.valueOf(r3))).build();
        r.o().N(this.b, r4, new f(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void g() {
        r.o().B(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void h(@Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r5) {
        ChangeToShowAnimationStageReq r0 = new ChangeToShowAnimationStageReq.Builder().build();
        r.o().N(this.b, r0, new g(this, r5));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.room.srv.makefriend";
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void i(@Nullable com.yy.hiyo.channel.plugins.pickme.model.base.c r5) {
        NewRoundReq r0 = new NewRoundReq.Builder().build();
        r.o().N(this.b, r0, new d(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void j(com.yy.hiyo.channel.plugins.pickme.model.base.a r2) {
        if (this.a.contains(r2) == false) goto L5;
        return;
    L5:
        this.a.add(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void k(com.yy.hiyo.channel.plugins.pickme.model.base.d<com.yy.hiyo.channel.plugins.pickme.bean.h> r5) {
        GetVipSeatGiftDataReq r0 = new GetVipSeatGiftDataReq.Builder().build();
        r.o().N(this.b, r0, new h(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.model.base.b
    public void l(@Nullable com.yy.hiyo.channel.plugins.pickme.model.base.d<com.yy.hiyo.channel.plugins.pickme.bean.f> r5) {
        GetRoundInfoReq r0 = new GetRoundInfoReq.Builder().build();
        r.o().N(this.b, r0, new C1620a(this, r5));
    }

    public void m(@NonNull FriendNotify r8) {
        Uri r0 = r8.uri;
        if (r0 != Uri.kUriStartIntroduce) goto L9;
        m.l("FTPickMe#ProtoService", "onStartIntroduce", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r9 = this.a.iterator();
    L6:
        if (r9.hasNext() == false) goto L107;
        r9.next().g();
        goto L6
    L107:
        return;
    L9:
        if (r0 != Uri.kUriStartSelectFriend) goto L15;
        m.l("FTPickMe#ProtoService", "onStartSelectNotify", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r10 = this.a.iterator();
    L12:
        if (r10.hasNext() == false) goto L108;
        r10.next().i();
        goto L12
    L108:
        return;
    L15:
        if (r0 != Uri.kUriSelectFriend) goto L37;
        m.l("FTPickMe#ProtoService", "onSelectStatusNotify", new Object[0]);
        SelectFriendNotify r11 = r8.select_friend_notify;
        if (r11 != null) goto L19;
        return;
    L19:
        ArrayList r1 = new ArrayList();
        List<SelectFriendItem> r12 = r11.select_friend_items;
        if (r12 == null) goto L32;
        Iterator<SelectFriendItem> r13 = r12.iterator();
    L23:
        if (r13.hasNext() == false) goto L32;
        SelectFriendItem r2 = r13.next();
        if (r2.friend == null) goto L23;
        com.yy.hiyo.channel.plugins.pickme.bean.d r3 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
        r3.f(r2.friend.from_uid.longValue());
        r3.d(r2.friend.to_uid.longValue());
        if (r2.select.booleanValue() == false) goto L30;
        r3.e(1);
    L31:
        r1.add(r3);
        goto L23
    L30:
        r3.e(0);
    L32:
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r14 = this.a.iterator();
    L34:
        if (r14.hasNext() == false) goto L109;
        r14.next().d(r1);
        goto L34
    L109:
        return;
    L37:
        if (r0 != Uri.kUriStartPublishResult) goto L43;
        m.l("FTPickMe#ProtoService", "onPublishStartNotify", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r15 = this.a.iterator();
    L40:
        if (r15.hasNext() == false) goto L110;
        r15.next().e();
        goto L40
    L110:
        return;
    L43:
        if (r0 != Uri.kUriPublishResult) goto L64;
        m.l("FTPickMe#ProtoService", "onPublishResultNotify", new Object[0]);
        PublishResultNotify r16 = r8.publish_result_notify;
        if (r16 != null) goto L47;
        return;
    L47:
        ArrayList r4 = new ArrayList();
        List<FriendInfo> r5 = r16.publish_friends;
        if (r5 == null) goto L53;
        Iterator<FriendInfo> r6 = r5.iterator();
    L51:
        if (r6.hasNext() == false) goto L53;
        FriendInfo r7 = r6.next();
        com.yy.hiyo.channel.plugins.pickme.bean.d r17 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
        r17.f(r7.from_uid.longValue());
        r17.d(r7.to_uid.longValue());
        r17.e(2);
        r4.add(r17);
    L53:
        ArrayList r18 = new ArrayList();
        List<FriendInfo> r19 = r16.match_results;
        if (r19 == null) goto L59;
        Iterator<FriendInfo> r20 = r19.iterator();
    L57:
        if (r20.hasNext() == false) goto L59;
        FriendInfo r21 = r20.next();
        com.yy.hiyo.channel.plugins.pickme.bean.d r22 = new com.yy.hiyo.channel.plugins.pickme.bean.d();
        r22.f(r21.from_uid.longValue());
        r22.d(r21.to_uid.longValue());
        r18.add(r22);
    L59:
        com.yy.hiyo.channel.plugins.pickme.bean.e r23 = new com.yy.hiyo.channel.plugins.pickme.bean.e();
        r23.d(r4);
        r23.c(r18);
        r23.e(r16.random.intValue());
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r24 = this.a.iterator();
    L61:
        if (r24.hasNext() == false) goto L111;
        r24.next().f(r23);
        goto L61
    L111:
        return;
    L64:
        if (r0 != Uri.kUriCPGiftStage) goto L70;
        m.l("FTPickMe#ProtoService", "onCPSendGiftNotify", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r25 = this.a.iterator();
    L67:
        if (r25.hasNext() == false) goto L112;
        com.yy.hiyo.channel.plugins.pickme.model.base.a r26 = r25.next();
        r26.h(r8.cp_gift_stage_notify.cp_datas, false);
        r26.a();
        goto L67
    L112:
        return;
    L70:
        if (r0 != Uri.kUriCPShow) goto L76;
        m.l("FTPickMe#ProtoService", "onCPShowAnimNotify, cp size: %d", new Object[]{Integer.valueOf(r8.cp_show_notify.cp_datas.size())});
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r27 = this.a.iterator();
    L73:
        if (r27.hasNext() == false) goto L113;
        r27.next().c(r8.cp_show_notify.cp_datas);
        goto L73
    L113:
        return;
    L76:
        if (r0 != Uri.kUriCPRoundOver) goto L82;
        m.l("FTPickMe#ProtoService", "onRoundOverNotify", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r28 = this.a.iterator();
    L79:
        if (r28.hasNext() == false) goto L114;
        com.yy.hiyo.channel.plugins.pickme.model.base.a r29 = r28.next();
        r29.b();
        r29.h(null, false);
        goto L79
    L114:
        return;
    L82:
        if (r0 == Uri.kUriCPGiftStageCPValueChange) goto L84;
        return;
    L84:
        if (r8.cp_gift_stage_cp_value_change_notify.cp_datas.isEmpty() == true) goto L106;
        Iterator<com.yy.hiyo.channel.plugins.pickme.model.base.a> r30 = this.a.iterator();
    L87:
        if (r30.hasNext() == false) goto L115;
        r30.next().h(r8.cp_gift_stage_cp_value_change_notify.cp_datas, true);
        goto L87
    L115:
        return;
    }

    public int n(RoundStatus r2) {
        switch(i.a[r2.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return -1;
    L5:
        return 6;
    L6:
        return 5;
    L7:
        return 4;
    L8:
        return 3;
    L9:
        return 2;
    L10:
        return 1;
    L11:
        return 0;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
        m((FriendNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
