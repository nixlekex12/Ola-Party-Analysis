package com.yy.hiyo.channel.service;

import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.UiThread;
import biz.CInfo;
import biz.SourceEntry;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.service.n1;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.GetPartyInfosReq;
import net.ihago.channel.srv.edge.GetPartyInfosRes;
import net.ihago.channel.srv.edge.PartyInfo;
import net.ihago.channel.srv.mgr.PartyInfoChannel;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserReq;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements n1 {

    @NotNull
    public static final a c = null;

    @Nullable
    private GetGroups4NewUserRes a;
    private long b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetGroups4NewUserRes> {
        final /* synthetic */ h0 g;
        final /* synthetic */ com.yy.appbase.common.f<GetGroups4NewUserRes> h;

        b(h0 r1, com.yy.appbase.common.f<GetGroups4NewUserRes> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGroups4NewUserRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpHallGroupList error code: " + r5, new Object[0]);
            com.yy.appbase.common.f<GetGroups4NewUserRes> r0 = this.h;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGroups4NewUserRes) r1, r2, r4);
        }

        public void x(@NotNull GetGroups4NewUserRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            h0.c(this.g, r4);
            h0.d(this.g, SystemClock.elapsedRealtime());
            com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpHallGroupList res " + r4.groups.size(), new Object[0]);
            this.h.onSuccess(r4);
            return;
        L5:
            com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpHallGroupList fail code: " + r5, new Object[0]);
            com.yy.appbase.common.f<GetGroups4NewUserRes> r6 = this.h;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r6.a(r5, r7);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetPartyInfosRes> {
        final /* synthetic */ com.yy.appbase.common.f<PartyInfo> g;
        final /* synthetic */ String h;

        c(com.yy.appbase.common.f<PartyInfo> r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPartyInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpStickyOnTopRoom onError " + r5 + ' ' + r4, new Object[0]);
            com.yy.appbase.common.f<PartyInfo> r0 = this.g;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPartyInfosRes) r1, r2, r4);
        }

        @UiThread
        public void x(@NotNull GetPartyInfosRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpStickyOnTopRoom onResponse " + r5 + ' ' + r7, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L14;
            Iterator<PartyInfo> r6 = r4.infos.iterator();
        L6:
            if (r6.hasNext() == false) goto L13;
            PartyInfo r8 = r6.next();
            Boolean r9 = r8.is_front;
            Intrinsics.checkNotNullExpressionValue(r9, "info.is_front");
            if (r9.booleanValue() == false) goto L6;
            Integer r10 = r8.channel.onlines;
            Intrinsics.checkNotNullExpressionValue(r10, "info.channel.onlines");
            if (r10.intValue() <= 0) goto L6;
            this.g.onSuccess(r8);
            return;
        L13:
            com.yy.appbase.common.f<PartyInfo> r11 = this.g;
            r5 = -1;
            r7 = "cannot found sticky on top room in channel " + this.h;
        L17:
            r11.a(r5, r7);
            return;
        L14:
            r11 = this.g;
            if (r7 != null) goto L17;
            r7 = "";
            goto L17
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.common.f<PartyInfo> {
        final /* synthetic */ h0 a;
        final /* synthetic */ String b;
        final /* synthetic */ FirstEntType c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Function1<Boolean, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        d(h0 r1, String r2, FirstEntType r3, String r4, String r5, Function1<? super Boolean, Unit> r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r7, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("TeamUpHallGroupService", "request sticky on top room failed " + r7 + ' ' + r9, new Object[0]);
            h0.b(this.a, this.b, "", this.c, this.d, this.e);
            this.f.invoke(Boolean.FALSE);
        }

        public void b(@Nullable PartyInfo r11) {
            if (r11 == null) goto L20;
            PartyInfoChannel r12 = r11.channel;
            if (r12 == null) goto L20;
            CInfo r13 = r12.cinfo;
            if (r13 == null) goto L20;
            String r14 = r13.cid;
            if (r14 == null) goto L20;
            if (r14.length() <= 0) goto L13;
            boolean r2 = true;
        L14:
            if (r2 == true) goto L17;
            r14 = null;
        L17:
            String r3 = r14;
            if (r3 == null) goto L20;
            h0 r4 = this.a;
            String r5 = this.b;
            FirstEntType r6 = this.c;
            String r7 = this.d;
            String r8 = this.e;
            Function1<Boolean, Unit> r15 = this.f;
            com.yy.base.logger.m.l("TeamUpHallGroupService", "sticky on top id " + r3, new Object[0]);
            h0.b(r4, r3, r5, r6, r7, r8);
            r15.invoke(Boolean.TRUE);
            return;
        L13:
            r2 = false;
        L20:
            String r9 = this.b;
            h0 r16 = this.a;
            FirstEntType r10 = this.c;
            String r17 = this.d;
            String r18 = this.e;
            Function1<Boolean, Unit> r19 = this.f;
            com.yy.base.logger.m.l("TeamUpHallGroupService", "cannot find sticky on top room of " + r9, new Object[0]);
            h0.b(r16, r9, "", r10, r17, r18);
            r19.invoke(Boolean.FALSE);
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(PartyInfo r1) {
            b(r1);
        }
    }

    static {
        c = new a(null);
    }

    public h0() {
    }

    public static final /* synthetic */ void b(h0 r0, String r1, String r2, FirstEntType r3, String r4, String r5) {
        r0.f(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void c(h0 r0, GetGroups4NewUserRes r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void d(h0 r0, long r1) {
        r0.b = r1;
    }

    private final void e(String r4, com.yy.appbase.common.f<PartyInfo> r5) {
        GetPartyInfosReq r0 = new GetPartyInfosReq.Builder().cid(r4).build();
        com.yy.hiyo.proto.r.o().I(r4, r0, new c(r5, r4));
    }

    private final void f(String r4, String r5, FirstEntType r6, String r7, String r8) {
        com.yy.framework.core.v r0 = com.yy.framework.core.v.r();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = EnterParam.of(r4).Z(SourceEntry.SE_AMONGUS_ENTRY.getValue()).a0(new EntryInfo(r6, r7, r8)).U(r5).V();
        r0.v(r1);
    }

    @Override // com.yy.hiyo.channel.base.service.n1
    public void Ho(@NotNull String r9, @NotNull FirstEntType r10, @NotNull String r11, @NotNull String r12, @NotNull Function1<? super Boolean, Unit> r13) {
        Intrinsics.checkNotNullParameter(r9, "cid");
        Intrinsics.checkNotNullParameter(r10, "firstEntType");
        Intrinsics.checkNotNullParameter(r11, "secondEntType");
        Intrinsics.checkNotNullParameter(r12, "thirdEntType");
        Intrinsics.checkNotNullParameter(r13, "callback");
        e(r9, new d(this, r9, r10, r11, r12, r13));
    }

    @Override // com.yy.hiyo.channel.base.service.n1
    public void bI(boolean r5, @NotNull com.yy.appbase.common.f<GetGroups4NewUserRes> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (this.a != null) goto L5;
    L8:
        GetGroups4NewUserReq r7 = new GetGroups4NewUserReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r7, new b(this, r6));
        return;
    L5:
        if ((SystemClock.elapsedRealtime() - this.b) >= 10800000) goto L8;
        r6.onSuccess(this.a);
        com.yy.base.logger.m.l("TeamUpHallGroupService", "fetchTeamUpHallGroupList cache", new Object[0]);
    }
}
