package com.yy.hiyo.channel.module.anchorlevel;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDReq;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDRes;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeReq;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeRes;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseReq;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.anchorlevel.a$a, reason: collision with other inner class name */
    public static final class C1394a extends k<GetAnchorLevelByUIDRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> g;

        C1394a(com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> r1) {
            this.g = r1;
            super("GetAnchorLevelByUIDRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorLevelByUIDRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{""});
        L5:
            m.l("AnchorLevelModel", "getAnchorLevelByUid onError=" + r5 + ", code=" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorLevelByUIDRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorLevelByUIDRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            m.l("AnchorLevelModel", "getAnchorLevelByUid onResponse code=" + r6, new Object[0]);
            if (r.u(r6) == false) goto L7;
            com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> r7 = this.g;
            if (r7 == null) goto L11;
            r7.O1(r5, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> r0 = this.g;
            if (r0 == null) goto L13;
            r0.W8((int) r6, r8, new Object[]{r5});
            return;
        }
    }

    public static final class b extends k<GetAnchorLevelUpgradeRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> g;

        b(com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> r1) {
            this.g = r1;
            super("GetAnchorLevelUpgradeRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorLevelUpgradeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{""});
        L5:
            m.l("AnchorLevelModel", "getAnchorLevelUpgrade onError=" + r5 + ", code=" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorLevelUpgradeRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorLevelUpgradeRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            m.l("AnchorLevelModel", "getAnchorLevelUpgrade onResponse code=" + r6, new Object[0]);
            if (r.u(r6) == false) goto L7;
            com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> r7 = this.g;
            if (r7 == null) goto L11;
            r7.O1(r5, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> r0 = this.g;
            if (r0 == null) goto L13;
            r0.W8((int) r6, r8, new Object[]{r5});
            return;
        }
    }

    public static final class c extends k<GetLiveInfoForCloseRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetLiveInfoForCloseRes> g;

        c(com.yy.appbase.callback.b<GetLiveInfoForCloseRes> r1) {
            this.g = r1;
            super("GetLiveInfoForCloseRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLiveInfoForCloseRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<GetLiveInfoForCloseRes> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{""});
        L5:
            m.l("AnchorLevelModel", "getLiveInfoForClose onError=" + r5 + ", code=" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLiveInfoForCloseRes) r1, r2, r4);
        }

        public void x(@NotNull GetLiveInfoForCloseRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            m.l("AnchorLevelModel", "getLiveInfoForClose onResponse code=" + r6, new Object[0]);
            if (r.u(r6) == false) goto L7;
            com.yy.appbase.callback.b<GetLiveInfoForCloseRes> r7 = this.g;
            if (r7 == null) goto L11;
            r7.O1(r5, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<GetLiveInfoForCloseRes> r0 = this.g;
            if (r0 == null) goto L13;
            r0.W8((int) r6, r8, new Object[]{r5});
            return;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(long r2, @Nullable com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> r4) {
        GetAnchorLevelByUIDReq r3 = new GetAnchorLevelByUIDReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new C1394a(r4));
    }

    public final void b(@NotNull String r4, @Nullable com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetAnchorLevelUpgradeReq r0 = new GetAnchorLevelUpgradeReq.Builder().build();
        r.o().N(r4, r0, new b(r5));
    }

    public final void c(@NotNull String r4, @Nullable com.yy.appbase.callback.b<GetLiveInfoForCloseRes> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetLiveInfoForCloseReq r0 = new GetLiveInfoForCloseReq.Builder().build();
        r.o().N(r4, r0, new c(r5));
    }
}
