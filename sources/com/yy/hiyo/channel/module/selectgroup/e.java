package com.yy.hiyo.channel.module.selectgroup;

import biz.CInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetRelateChannelReq;
import net.ihago.channel.srv.mgr.GetRelateChannelRes;
import net.ihago.channel.srv.mgr.RelateChannelReq;
import net.ihago.channel.srv.mgr.RelateChannelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String a;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.d<GetRelateChannelRes> {
        final /* synthetic */ e d;
        final /* synthetic */ com.yy.hiyo.channel.module.selectgroup.callback.d f;

        a(e r1, com.yy.hiyo.channel.module.selectgroup.callback.d r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.hiyo.channel.module.selectgroup.callback.d r6 = this.f;
            if (r6 == null) goto L5;
            r6.b(r5, r4);
        L5:
            m.l(e.a(this.d), "getSelectChannelData, fail, code:%s, msg:%s", new Object[]{Integer.valueOf(r5), r4});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.hiyo.channel.module.selectgroup.callback.d r6 = this.f;
            if (r6 == null) goto L5;
            r6.b(-1, "timeout");
        L5:
            m.l(e.a(this.d), "getSelectChannelData, fail, code:%s, msg:%s", new Object[]{-1, "timeout"});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRelateChannelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetRelateChannelRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.l(r8, r9, r11);
            if (r.u(r9) == false) goto L40;
            ArrayList r10 = new ArrayList();
            List<CInfo> r12 = r8.cinfos;
            if (r12 == null) goto L37;
            Iterator<T> r13 = r12.iterator();
            int r14 = 0;
        L8:
            if (r13.hasNext() == false) goto L36;
            Object r0 = r13.next();
            int r3 = r14 + 1;
            if (r14 >= 0) goto L12;
            kotlin.collections.r.v();
        L12:
            CInfo r1 = (CInfo) r0;
            com.yy.hiyo.channel.module.selectgroup.data.a r4 = new com.yy.hiyo.channel.module.selectgroup.data.a();
            String r5 = r1.avatar;
            Intrinsics.checkNotNullExpressionValue(r5, "cInfo.avatar");
            r4.k(r5);
            String r6 = r1.name;
            Intrinsics.checkNotNullExpressionValue(r6, "cInfo.name");
            r4.n(r6);
            Boolean r7 = r1.relate;
            Intrinsics.checkNotNullExpressionValue(r7, "cInfo.relate");
            r4.q(r7.booleanValue());
            Integer r15 = r1.version;
            Intrinsics.checkNotNullExpressionValue(r15, "cInfo.version");
            r4.v(r15.intValue());
            String r16 = r1.cid;
            Intrinsics.checkNotNullExpressionValue(r16, "cInfo.cid");
            r4.l(r16);
            String r17 = r1.password;
            Intrinsics.checkNotNullExpressionValue(r17, "cInfo.password");
            r4.o(r17);
            Integer r18 = r1.first_type;
            if (r18 != null) goto L16;
        L17:
            Integer r2 = r1.first_type;
            String r19 = "cInfo.first_type";
        L18:
            Intrinsics.checkNotNullExpressionValue(r2, r19);
            r4.t(r2.intValue());
        L25:
            List<Integer> r20 = r8.role_limit;
            if (r20 != null) goto L28;
        L30:
            List<Integer> r21 = r8.role_count;
            if (r21 == null) goto L35;
            if (r21.size() <= r14) goto L35;
            Integer r110 = r8.role_count.get(r14);
            Intrinsics.checkNotNullExpressionValue(r110, "message.role_count[index]");
            r4.u(r110.intValue());
        L35:
            r10.add(r4);
            r14 = r3;
            goto L8
        L28:
            if (r20.size() <= r14) goto L30;
            Integer r22 = r8.role_limit.get(r14);
            Intrinsics.checkNotNullExpressionValue(r22, "message.role_limit[index]");
            r4.m(r22.intValue());
            goto L30
        L16:
            if (r18.intValue() != 0) goto L17;
            Integer r23 = r1.second_type;
            if (r23 != null) goto L23;
        L24:
            r2 = r1.second_type;
            r19 = "cInfo.second_type";
            goto L18
        L23:
            if (r23.intValue() == 0) goto L25;
        L36:
            m.l(e.a(this.d), "getSelectChannelData, success, data:%s", new Object[]{r10});
        L37:
            com.yy.hiyo.channel.module.selectgroup.callback.d r24 = this.f;
            if (r24 == null) goto L48;
            r24.onSuccess(r10);
            return;
        L48:
            return;
        L40:
            m.l(e.a(this.d), "getSelectChannelData, fail, code:%s, msg:%s", new Object[]{Long.valueOf(r9), r11});
            com.yy.hiyo.channel.module.selectgroup.callback.d r25 = this.f;
            if (r25 == null) goto L50;
            r25.b(r9, r11);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<RelateChannelRes> {
        final /* synthetic */ e d;
        final /* synthetic */ int f;
        final /* synthetic */ boolean g;
        final /* synthetic */ com.yy.hiyo.channel.module.selectgroup.callback.a h;

        b(e r1, int r2, boolean r3, com.yy.hiyo.channel.module.selectgroup.callback.a r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.hiyo.channel.module.selectgroup.callback.a r6 = this.h;
            if (r6 == null) goto L5;
            r6.iq(r5, r4);
        L5:
            m.l(e.a(this.d), "selectChannel, fail, code:%s, msg:%s", new Object[]{Integer.valueOf(r5), r4});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.hiyo.channel.module.selectgroup.callback.a r6 = this.h;
            if (r6 == null) goto L5;
            r6.iq(-1, "timeout");
        L5:
            m.l(e.a(this.d), "selectChannel, fail, code:%s, msg:%s", new Object[]{-1, "timeout"});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(RelateChannelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull RelateChannelRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            if (r.u(r6) == false) goto L7;
            m.l(e.a(this.d), "selectChannel, success, itemIndex:%s, relate:%s", new Object[]{Integer.valueOf(this.f), Boolean.valueOf(this.g)});
            com.yy.hiyo.channel.module.selectgroup.callback.a r7 = this.h;
            if (r7 == null) goto L11;
            r7.p7(this.f, this.g);
            return;
        L11:
            return;
        L7:
            m.l(e.a(this.d), "selectChannel, fail, code:%s, msg:%s", new Object[]{Long.valueOf(r6), r8});
            com.yy.hiyo.channel.module.selectgroup.callback.a r9 = this.h;
            if (r9 == null) goto L13;
            r9.iq(r6, r8);
            return;
        }
    }

    public e() {
        this.a = "SelectChannelVM";
    }

    public static final /* synthetic */ String a(e r0) {
        return r0.a;
    }

    public final void b(long r2, @NotNull String r4, boolean r5, @Nullable com.yy.hiyo.channel.module.selectgroup.callback.d r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        GetRelateChannelReq r3 = new GetRelateChannelReq.Builder().uid(Long.valueOf(r2)).from_cid(r4).set(Boolean.valueOf(r5)).build();
        r.o().M(r3, new a(this, r6));
    }

    public final void c(int r3, @NotNull List<String> r4, boolean r5, @Nullable com.yy.hiyo.channel.module.selectgroup.callback.a r6) {
        Intrinsics.checkNotNullParameter(r4, "cids");
        RelateChannelReq r7 = new RelateChannelReq.Builder().relate(Boolean.valueOf(r5)).cids(r4).build();
        r.o().M(r7, new b(this, r3, r5, r6));
    }
}
