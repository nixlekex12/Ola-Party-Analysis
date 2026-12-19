package com.yy.hiyo.channel.service.family;

import androidx.annotation.MainThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.h0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import net.ihago.money.api.family.GetFamilyLcConfsRes;
import net.ihago.money.api.family.GetFamilyLvConfsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final List<FamilyLvConf> b = null;
    private static boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.family.a$a, reason: collision with other inner class name */
    public static final class C1699a extends k<GetFamilyLcConfsRes> {
        final /* synthetic */ h0 g;

        C1699a(h0 r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyLcConfsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            if (r4 != null) goto L5;
            String r0 = "UnKnown";
        L6:
            m.l("FamilyConfigFetcher", "errorCode:" + r5 + " reason:" + r4, new Object[0]);
            h0 r6 = this.g;
            if (r6 == null) goto L10;
            r6.a(r5, r0);
            return;
        L10:
            return;
        L5:
            r0 = r4;
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyLcConfsRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyLcConfsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            a r5 = a.a;
            if (r5.b() == true) goto L7;
            r5.d(true);
            r5.a().clear();
            List<FamilyLvConf> r7 = r5.a();
            List<FamilyLvConf> r0 = r3.confs;
            Intrinsics.checkNotNullExpressionValue(r0, "message.confs");
            r7.addAll(r0);
            m.l("FamilyConfigFetcher", "msg:" + r6 + " data:" + r3.confs + ' ', new Object[0]);
            h0 r8 = this.g;
            if (r8 == null) goto L11;
        L9:
            r8.b(r5.a());
            return;
        L11:
            return;
        L7:
            r8 = this.g;
            if (r8 != null) goto L9;
        }
    }

    static {
        a = new a();
        b = new ArrayList();
    }

    private a() {
    }

    @NotNull
    public final List<FamilyLvConf> a() {
        return b;
    }

    public final boolean b() {
        return c;
    }

    @MainThread
    public final void c(@Nullable h0 r5) {
        m.l("FamilyConfigFetcher", "request Config", new Object[0]);
        if (c == false) goto L7;
        m.l("FamilyConfigFetcher", "has requested", new Object[0]);
        if (r5 == null) goto L9;
        r5.b(b);
        return;
    L9:
        return;
    L7:
        GetFamilyLvConfsReq r0 = new GetFamilyLvConfsReq.Builder().build();
        r.o().M(r0, new C1699a(r5));
    }

    public final void d(boolean r1) {
        c = r1;
    }
}
