package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.FoundPartyMasterNotify;
import net.ihago.room.api.rrec.FoundPartyMasterReq;
import net.ihago.room.api.rrec.FoundPartyMasterRes;
import net.ihago.room.api.rrec.MeetupNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a c = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a a;

    @NotNull
    private final C1665b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.b$b, reason: collision with other inner class name */
    public static final class C1665b implements f<MeetupNotify> {
        final /* synthetic */ b a;

        C1665b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MeetupNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            if (r3.uri.getValue() != MeetupNotify.URI.FOUND_PARTY_MASTER.getValue()) goto L8;
            com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a r0 = this.a.a();
            if (r0 == null) goto L9;
            FoundPartyMasterNotify r4 = r3.found_party_master;
            Intrinsics.checkNotNullExpressionValue(r4, "notify.found_party_master");
            r0.Cc(r4);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.api.rrec";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MeetupNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c extends k<FoundPartyMasterRes> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((FoundPartyMasterRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("PartyMasterRequestManager", "requestFoundPartyMaster, onError, code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((FoundPartyMasterRes) r1, r2, r4);
        }

        public void x(@NotNull FoundPartyMasterRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            m.l("PartyMasterRequestManager", "requestFoundPartyMaster, onResponse, code=" + r3 + ", msg=" + r5, new Object[0]);
        }
    }

    static {
        c = new a(null);
    }

    public b() {
        this.b = new C1665b(this);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a a() {
        return this.a;
    }

    public final void b() {
        r.o().B(this.b);
    }

    public final void c(long r4) {
        m.l("PartyMasterRequestManager", "requestFoundPartyMaster, masterUid=" + r4, new Object[0]);
        r.o().H(new FoundPartyMasterReq.Builder().master_uid(Long.valueOf(r4)).build(), new c());
    }

    public final void d(@Nullable com.yy.hiyo.channel.plugins.voiceroom.plugin.common.party.a r1) {
        this.a = r1;
    }

    public final void e() {
        r.o().S(this.b);
    }
}
