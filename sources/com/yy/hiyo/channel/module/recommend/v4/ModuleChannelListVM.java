package com.yy.hiyo.channel.module.recommend.v4;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GetModuleChannelsReq;
import net.ihago.room.api.rrec.GetModuleChannelsRes;
import net.ihago.room.api.rrec.PartyMaster;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleChannelListVM extends ChannelMoreListBaseVM {
    private final long k;
    private final long l;

    @NotNull
    private final kotlin.j m;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetModuleChannelsRes> {
        final /* synthetic */ ModuleChannelListVM d;
        final /* synthetic */ boolean f;

        a(ModuleChannelListVM r1, boolean r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            this.d.b(r3, r4, this.f);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            this.d.c(this.f);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetModuleChannelsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetModuleChannelsRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r10) == false) goto L5;
            ModuleChannelListVM r1 = this.d;
            Long r11 = r9.offset;
            Intrinsics.checkNotNullExpressionValue(r11, "message.offset");
            long r2 = r11.longValue();
            Boolean r13 = r9.has_more;
            Intrinsics.checkNotNullExpressionValue(r13, "message.has_more");
            boolean r4 = r13.booleanValue();
            List<RoomTabItem> r5 = r9.channels;
            List<PartyMaster> r6 = r9.party_masters;
            Intrinsics.checkNotNullExpressionValue(r6, "message.party_masters");
            r1.d(r2, r4, r5, r6, this.f);
            return;
        L5:
            this.d.a(this.f, r10, r12);
        }
    }

    public ModuleChannelListVM(long r1) {
        this.k = r1;
        this.l = 20;
        this.m = kotlin.k.b(ModuleChannelListVM$locationInfo$2.INSTANCE);
    }

    private final com.yy.location.e p() {
        return (com.yy.location.e) this.m.getValue();
    }

    private final void q(long r4, long r6, boolean r8) {
        com.yy.base.logger.m.l("ChannelMoreListBaseVM", "requestModuleChannels moduleId: " + r4 + " loadMore: " + r8, new Object[0]);
        GetModuleChannelsReq.Builder r5 = new GetModuleChannelsReq.Builder().offset(Long.valueOf(r6)).page_num(Long.valueOf(this.l)).module_id(Long.valueOf(r4)).channel(com.yy.appbase.account.b.k()).ab_frame36(Boolean.FALSE);
        com.yy.location.e r7 = p();
        if (r7 == null) goto L5;
        r5.longitude(Double.valueOf(r7.f())).latitude(Double.valueOf(r7.e())).country(r7.b()).city(r7.a());
    L5:
        com.yy.hiyo.proto.r.o().M(r5.build(), new a(this, r8));
    }

    @Override // com.yy.hiyo.channel.module.recommend.v4.ChannelMoreListBaseVM
    public void o(long r7, boolean r9) {
        q(this.k, r7, r9);
    }
}
