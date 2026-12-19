package com.yy.hiyo.channel.module.main.enter.upgard;

import biz.CInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetMoveMemberChannelReq;
import net.ihago.channel.srv.mgr.GetMoveMemberChannelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String a;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetMoveMemberChannelRes> {
        final /* synthetic */ f d;
        final /* synthetic */ String f;
        final /* synthetic */ b g;

        a(f r1, String r2, b r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, @Nullable String r6, int r7) {
            m.l(f.b(this.d), "getUpgardChannel fail, parentId:%s, code:%s", new Object[]{this.f, Integer.valueOf(r7)});
            b r8 = this.g;
            if (r8 == null) goto L5;
            r8.b(r7, r6);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.l(f.b(this.d), "getUpgardChannel fail, parentId:%s, timeout", new Object[]{this.f});
            b r6 = this.g;
            if (r6 == null) goto L5;
            r6.b(-1, "");
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMoveMemberChannelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetMoveMemberChannelRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.l(r9, r10, r12);
            if (r.u(r10) == false) goto L17;
            List<CInfo> r11 = r9.cinfos;
            List<Integer> r13 = r9.member_count;
            ArrayList r14 = new ArrayList();
            if (r11 == null) goto L14;
            if (r13 == null) goto L14;
            Iterator<CInfo> r0 = r11.iterator();
        L9:
            if (r0.hasNext() == false) goto L14;
            CInfo r4 = r0.next();
            com.yy.hiyo.channel.module.main.enter.upgard.bean.a r5 = new com.yy.hiyo.channel.module.main.enter.upgard.bean.a();
            String r6 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "cinfo.cid");
            r5.f(r6);
            String r7 = r4.name;
            Intrinsics.checkNotNullExpressionValue(r7, "cinfo.name");
            r5.g(r7);
            Boolean r8 = r4.is_private;
            Intrinsics.checkNotNullExpressionValue(r8, "cinfo.is_private");
            r5.i(r8.booleanValue());
            r5.j(true);
            Integer r15 = r13.get(r11.indexOf(r4));
            Intrinsics.checkNotNullExpressionValue(r15, "memberNumList[cinfoList.indexOf(cinfo)]");
            r5.h(r15.intValue());
            if (r5.c() <= 1) goto L13;
            r5.h(r5.c() - 1);
        L13:
            r14.add(r5);
        L14:
            m.l(f.b(this.d), "getUpgardChannel success, silentUpgrade: %s parentId:%s, data:%s, size: %s", new Object[]{r9.silent_upgrade, this.f, r14, Integer.valueOf(r14.size())});
            b r16 = this.g;
            if (r16 == null) goto L24;
            Boolean r17 = r9.silent_upgrade;
            Intrinsics.checkNotNullExpressionValue(r17, "message.silent_upgrade");
            r16.a(r17.booleanValue(), r14);
            return;
        L24:
            return;
        L17:
            m.l(f.b(this.d), "getUpgardChannel fail, parentId:%s, code:%s", new Object[]{this.f, Long.valueOf(r10)});
            b r18 = this.g;
            if (r18 == null) goto L26;
            r18.b(r10, r12);
            return;
        }
    }

    public f() {
        this.a = "UpgardModel";
    }

    public static /* synthetic */ void a(com.yy.hiyo.channel.module.main.enter.upgard.a r0) {
        e(r0);
    }

    public static final /* synthetic */ String b(f r0) {
        return r0.a;
    }

    private static final void e(com.yy.hiyo.channel.module.main.enter.upgard.a r3) {
        if (r3 == null) goto L5;
        r3.b(-1, "service proto had remove");
        return;
    }

    public final void c(@NotNull String r5, @Nullable b r6) {
        Intrinsics.checkNotNullParameter(r5, "parentId");
        m.l(this.a, "getUpgardChannel", new Object[0]);
        if (com.yy.base.utils.r.e(r5) == false) goto L6;
        m.l(this.a, "getUpgardChannel parentId null", new Object[0]);
        return;
    L6:
        GetMoveMemberChannelReq r0 = new GetMoveMemberChannelReq.Builder().pid(r5).build();
        r.o().M(r0, new a(this, r5, r6));
    }

    public final void d(@NotNull String r2, @NotNull List<String> r3, @Nullable final com.yy.hiyo.channel.module.main.enter.upgard.a r4) {
        Intrinsics.checkNotNullParameter(r2, "parentId");
        Intrinsics.checkNotNullParameter(r3, "list");
        m.l(this.a, "upgard", new Object[0]);
        u.W(new e(r4));
    }
}
