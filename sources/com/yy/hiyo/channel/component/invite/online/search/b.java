package com.yy.hiyo.channel.component.invite.online.search;

import androidx.annotation.MainThread;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.OnlineUserInviteStatus;
import com.yy.hiyo.channel.base.bean.OnlineUserSearchData;
import com.yy.hiyo.channel.base.bean.z0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y0;
import com.yy.hiyo.proto.callback.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.base.srv.elastic.SearchRoomUserReq;
import net.ihago.base.srv.elastic.SearchRoomUserRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.hiyo.channel.service.a implements y0 {

    @NotNull
    private final j d;

    @NotNull
    private final String f;

    @NotNull
    private final OnlineUserSearchData g;

    public static final class a extends k<SearchRoomUserRes> {
        final /* synthetic */ b g;
        final /* synthetic */ long h;

        a(b r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SearchRoomUserRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d(b.Th(this.g), "fetchOnlineUser onError code: " + r4, new Object[0]);
            this.g.y7().getOnlineUserList().d(r.m());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SearchRoomUserRes) r1, r2, r4);
        }

        public void x(@NotNull SearchRoomUserRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            super.w(r20, r21, r23);
            m.l(b.Th(this.g), "fetchOnlineUser onResponse code: " + r21, new Object[0]);
            UserInfo r2 = r20.user;
            String r3 = null;
            if (r2 == null) goto L5;
            Long r4 = r2.uid;
        L7:
            if (r4 != null) goto L9;
            long r12 = 0;
        L11:
            if (com.yy.hiyo.proto.r.u(r21) == true) goto L13;
        L29:
            m.d(b.Th(this.g), "fetchOnlineUser invalid info resUid: " + r12 + " , vid: " + this.h, new Object[0]);
            List r1 = r.m();
        L30:
            this.g.y7().getOnlineUserList().d(r1);
            return;
        L13:
            if (r12 == 0) goto L29;
            long r14 = this.h;
            UserInfo r5 = r20.user;
            if (r5 == null) goto L18;
            String r6 = r5.nick;
        L20:
            if (r6 != null) goto L22;
            String r16 = "";
        L23:
            if (r5 == null) goto L25;
            r3 = r5.avatar;
        L25:
            if (r3 != null) goto L27;
            String r17 = "";
        L28:
            r1 = r.e(new z0(r12, r14, r16, r17, b.Nh(this.g, r12)));
            goto L30
        L27:
            r17 = r3;
            goto L28
        L22:
            r16 = r6;
            goto L23
        L18:
            r6 = null;
            goto L20
        L9:
            r12 = r4.longValue();
            goto L11
        L5:
            r4 = null;
            goto L7
        }
    }

    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "currentChannel");
        super(r2);
        this.d = r2;
        this.f = "OnlineUserSearchService";
        this.g = new OnlineUserSearchData();
    }

    public static final /* synthetic */ OnlineUserInviteStatus Nh(b r0, long r1) {
        return r0.Wh(r1);
    }

    public static final /* synthetic */ String Th(b r0) {
        return r0.f;
    }

    private final OnlineUserInviteStatus Wh(long r5) {
        d1 r0 = this.d.t3();
        boolean r1 = false;
        if (r0 == null) goto L5;
        boolean r2 = r0.O(com.yy.appbase.account.b.n());
    L6:
        if (r2 == false) goto L8;
        h1 r3 = this.d.T2();
        if (r3 == null) goto L12;
        boolean r4 = r3.ea();
    L13:
        if (r4 == true) goto L15;
        h1 r6 = this.d.T2();
        if (r6 == null) goto L19;
        r1 = r6.Fa(r5);
    L19:
        if (r1 == false) goto L23;
        return OnlineUserInviteStatus.SEATED;
    L23:
        return OnlineUserInviteStatus.INVITEABLE;
    L15:
        return OnlineUserInviteStatus.NONE;
    L12:
        r4 = false;
        goto L13
    L8:
        return OnlineUserInviteStatus.NONE;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.y0
    @MainThread
    public void i0(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l(this.f, "fetchOnlineUser cid: " + r4 + " , vid: " + r5, new Object[0]);
        if (h.C(r4) == false) goto L5;
        return;
    L5:
        if (r5 == 0) goto L10;
        com.yy.hiyo.proto.r.o().H(new SearchRoomUserReq.Builder().cid(r4).vid(Long.valueOf(r5)).build(), new a(this, r5));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y0
    @MainThread
    public void resetData() {
        y7().getOnlineUserList().clear();
    }

    @Override // com.yy.hiyo.channel.base.service.y0
    @NotNull
    public OnlineUserSearchData y7() {
        return this.g;
    }
}
