package com.yy.hiyo.wallet.vid;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.vipid.GetLevelConfReq;
import net.ihago.money.api.vipid.GetLevelConfRes;
import net.ihago.money.api.vipid.LevelConfItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c implements u {

    @NotNull
    public static final a b = null;

    @NotNull
    private t<List<com.yy.hiyo.wallet.base.vid.a>> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetLevelConfRes> {
        final /* synthetic */ c d;

        b(c r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean d() {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetLevelConfRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetLevelConfRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.l(r7, r8, r10);
            m.l("UserIDConfigModel", "getTasksConfig onResponse code:" + r8, new Object[0]);
            ArrayList r11 = new ArrayList();
            if (r.u(r8) == false) goto L15;
            d1.y("id_config_version", r7.version);
            Map<Long, LevelConfItem> r9 = r7.level_configs;
            if (r9 == null) goto L12;
            Set<Map.Entry<Long, LevelConfItem>> r12 = r9.entrySet();
            if (r12 == null) goto L12;
            Iterator<T> r13 = r12.iterator();
        L10:
            if (r13.hasNext() == false) goto L12;
            Map.Entry r14 = (Map.Entry) r13.next();
            Object r0 = r14.getKey();
            Intrinsics.checkNotNullExpressionValue(r0, "it.key");
            long r1 = ((Number) r0).longValue();
            String r3 = ((LevelConfItem) r14.getValue()).bg_url;
            Intrinsics.checkNotNullExpressionValue(r3, "it.value.bg_url");
            String r4 = ((LevelConfItem) r14.getValue()).id_url;
            Intrinsics.checkNotNullExpressionValue(r4, "it.value.id_url");
            String r5 = ((LevelConfItem) r14.getValue()).jump_url;
            Intrinsics.checkNotNullExpressionValue(r5, "it.value.jump_url");
            r11.add(new com.yy.hiyo.wallet.base.vid.a(r1, r3, r4, r5));
        L12:
            this.d.e().q(r11);
            c.c(this.d, r11);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public c() {
        this.a = new t();
        f();
    }

    public static /* synthetic */ void a(ArrayList r0) {
        j(r0);
    }

    public static /* synthetic */ void b(c r0) {
        h(r0);
    }

    public static final /* synthetic */ void c(c r0, ArrayList r1) {
        r0.i(r1);
    }

    private final void d(String r4) {
        m.l("UserIDConfigModel", "getTasksConfig", new Object[0]);
        GetLevelConfReq r5 = new GetLevelConfReq.Builder().version(r4).build();
        r.o().H(r5, new b(this));
    }

    private final void f() {
        g();
        String r0 = d1.p("id_config_version", "0");
        Intrinsics.checkNotNullExpressionValue(r0, "getStringValue(KEY_ID_CONFIG_VERSION, \"0\")");
        d(r0);
    }

    private final void g() {
        m.l("UserIDConfigModel", "loadFromLocal", new Object[0]);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.vid.a(this));
    }

    private static final void h(c r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        List r0 = com.yy.base.utils.json.a.i(com.yy.base.utils.filestorage.b.l().t(true, "vid_configs"), com.yy.hiyo.wallet.base.vid.a.class);     // Catch: Exception -> L5
        r3.a.n(new ArrayList(r0));     // Catch: Exception -> L5
        m.l("UserIDConfigModel", "loadFromLocal: " + r0.size(), new Object[0]);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private final void i(final ArrayList<com.yy.hiyo.wallet.base.vid.a> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("saveToFile ");
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.size());
    L6:
        r0.append(r1);
        m.l("UserIDConfigModel", r0.toString(), new Object[0]);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.vid.b(r4));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void j(ArrayList r3) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        String r4 = com.yy.base.utils.json.a.o(r3);
        com.yy.base.utils.filestorage.b.l().D(true, r4, "vid_configs");
    }

    @NotNull
    public final t<List<com.yy.hiyo.wallet.base.vid.a>> e() {
        return this.a;
    }
}
