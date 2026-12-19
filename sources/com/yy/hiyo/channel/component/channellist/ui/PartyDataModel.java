package com.yy.hiyo.channel.component.channellist.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.GetTodayRoomDataReq;
import net.ihago.money.api.anchorlevel.GetTodayRoomDataRes;
import net.ihago.money.api.anchorlevel.StatInfo;
import net.ihago.money.api.anchorlevel.StatType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PartyDataModel implements i0 {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final kotlin.j<PartyDataModel> d = null;
    private final int a;

    @NotNull
    private Map<String, Long> b;

    public static final class a implements com.yy.framework.core.t {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final i0 a() {
            return (i0) PartyDataModel.c().getValue();
        }

        public final void b() {
            com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.M0, this);
        }

        @Override // com.yy.framework.core.t
        public void notify(@NotNull com.yy.framework.core.y r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.NOTIFICATION);
            if (r7.a != com.yy.appbase.notify.a.M0) goto L12;
            Object r8 = r7.b;
            if ((r8 instanceof String) == false) goto L7;
            String r9 = (String) r8;
        L8:
            String r2 = r9;
            if (r2 == null) goto L13;
            i0.a.a(PartyDataModel.c.a(), StatType.StatTypeAll, r2, null, 4, null);
            return;
        L13:
            return;
        L7:
            r9 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetTodayRoomDataRes> {
        final /* synthetic */ StatType g;
        final /* synthetic */ Function2<String, StatInfo, Unit> h;
        final /* synthetic */ PartyDataModel i;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Function2 a;
            final /* synthetic */ GetTodayRoomDataRes b;

            public a(Function2 r1, GetTodayRoomDataRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function2 r0 = this.a;
                if (r0 == null) goto L9;
                GetTodayRoomDataRes r1 = this.b;
                String r2 = r1.time_zone;
                if (r2 != null) goto L7;
                r2 = "";
            L7:
                StatInfo r3 = r1.info;
                Intrinsics.checkNotNullExpressionValue(r3, "res.info");
                r0.invoke(r2, r3);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.channellist.ui.PartyDataModel$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1275b implements Runnable {
            final /* synthetic */ PartyDataModel a;
            final /* synthetic */ GetTodayRoomDataRes b;

            public RunnableC1275b(PartyDataModel r1, GetTodayRoomDataRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PartyDataModel r0 = this.a;
                Long r1 = this.b.info.beans;
                Intrinsics.checkNotNullExpressionValue(r1, "res.info.beans");
                r0.g(r1.longValue());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(StatType r1, Function2<? super String, ? super StatInfo, Unit> r2, PartyDataModel r3, String r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super(r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTodayRoomDataRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTodayRoomDataRes) r1, r2, r4);
        }

        public void x(@NotNull GetTodayRoomDataRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L8;
            com.yy.base.taskexecutor.u.X(new a(this.h, r3), 0);
            if (this.g != StatType.StatTypeAll) goto L9;
            PartyDataModel r5 = this.i;
            com.yy.weight.extensions.a.C2724a r7 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new RunnableC1275b(r5, r3), 0, r7.a());
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PartyDataModel a;
        final /* synthetic */ Function2 b;

        public c(PartyDataModel r1, Function2 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.hiyo.channel.cbase.e.b.getString(com.yy.appbase.account.b.n() + "_party_live_bean", "");
            HashMap r1 = new HashMap();
            if (p1.G(r0) == true) goto L21;
        L15:
            PartyDataModel r2 = this.a;
            ArrayList r3 = new ArrayList(r1.size());
            Iterator r4 = r1.entrySet().iterator();
        L17:
            if (r4.hasNext() == false) goto L19;
            Map.Entry r5 = (Map.Entry) r4.next();
            r3.add(kotlin.o.a(r5.getKey(), Long.valueOf(CommonExtensionsKt.p(kotlin.text.h.p((String) r5.getValue())))));
            goto L17
        L19:
            PartyDataModel.e(r2, kotlin.collections.j0.t(r3));
            com.yy.base.taskexecutor.u.X(new d(this.b, this.a), 0);
            return;
        L21:
            JSONObject r6 = new JSONObject(r0);     // Catch: Exception -> L9
            Iterator<String> r7 = r6.keys();     // Catch: Exception -> L9
            Intrinsics.checkNotNullExpressionValue(r7, "jsonObject.keys()");     // Catch: Exception -> L9
        L6:
            if (r7.hasNext() == false) goto L15;
            String r8 = r7.next();     // Catch: Exception -> L9
            String r9 = r6.optString(r8);     // Catch: Exception -> L9
            Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(key)");     // Catch: Exception -> L9
            r1.put(r8, r9);     // Catch: Exception -> L9
        L9:
            e = move-exception;
            com.yy.base.logger.m.d("FTVoiceRoom.Drawer.PartyData", "parseConfig exception, msg:%s, configs:%s", new Object[]{e.getMessage(), r0});
            if (com.yy.base.utils.g.e() == false) goto L15;
            throw new RuntimeException(e);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function2 a;
        final /* synthetic */ PartyDataModel b;

        public d(Function2 r1, PartyDataModel r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function2 r0 = this.a;
            Long r1 = (Long) PartyDataModel.b(this.b).get(String.valueOf(PartyDataModel.d(this.b)));
            long r2 = -1;
            if (r1 == null) goto L5;
            long r4 = r1.longValue();
        L6:
            Long r3 = Long.valueOf(r4);
            Long r5 = (Long) PartyDataModel.b(this.b).get(String.valueOf(PartyDataModel.d(this.b) - 1));
            if (r5 == null) goto L9;
            r2 = r5.longValue();
        L9:
            r0.invoke(r3, Long.valueOf(r2));
            return;
        L5:
            r4 = -1;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ PartyDataModel b;

        public e(long r1, PartyDataModel r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", "saveBean " + this.a, new Object[0]);
            HashMap r0 = new HashMap();
            String r6 = "";
            String r2 = com.yy.hiyo.channel.cbase.e.b.getString(com.yy.appbase.account.b.n() + "_party_live_bean", "");
            if (p1.E(r2) == false) goto L21;
        L15:
            com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", "saveBean by putInFlag", new Object[0]);
            Pair[] r3 = new Pair[2];
            r3[0] = kotlin.o.a(String.valueOf(PartyDataModel.d(this.b)), String.valueOf(this.a));
            String r1 = String.valueOf(PartyDataModel.d(this.b) - 1);
            String r4 = (String) r0.get(String.valueOf(PartyDataModel.d(this.b) - 1));
            if (r4 == null) goto L19;
            r6 = r4;
        L19:
            r3[1] = kotlin.o.a(r1, r6);
            String r5 = com.yy.base.utils.json.a.o(kotlin.collections.j0.k(r3));
            com.yy.hiyo.channel.cbase.e.b.putString(com.yy.appbase.account.b.n() + "_party_live_bean", r5);
            return;
        L21:
            JSONObject r7 = new JSONObject(r2);     // Catch: Exception -> L9
            Iterator<String> r9 = r7.keys();     // Catch: Exception -> L9
            Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.keys()");     // Catch: Exception -> L9
        L6:
            if (r9.hasNext() == false) goto L15;
            String r10 = r9.next();     // Catch: Exception -> L9
            String r11 = r7.optString(r10);     // Catch: Exception -> L9
            Intrinsics.checkNotNullExpressionValue(r11, "jsonObject.optString(key)");     // Catch: Exception -> L9
            r0.put(r10, r11);     // Catch: Exception -> L9
        L9:
            e = move-exception;
            com.yy.base.logger.m.d("FTVoiceRoom.Drawer.PartyData", "parseConfig exception, msg:%s, configs:%s", new Object[]{e.getMessage(), r2});
            if (com.yy.base.utils.g.e() == false) goto L15;
            throw new RuntimeException(e);
        }
    }

    static {
        c = new a(null);
        d = kotlin.k.b(PartyDataModel$Companion$DEFAULT$2.INSTANCE);
    }

    public PartyDataModel() {
        this.a = (int) (System.currentTimeMillis() / com.yy.base.utils.m.a);
        this.b = kotlin.collections.j0.h();
    }

    public static final /* synthetic */ Map b(PartyDataModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ kotlin.j c() {
        return d;
    }

    public static final /* synthetic */ int d(PartyDataModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(PartyDataModel r0, Map r1) {
        r0.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.i0
    public void a(@NotNull StatType r5, @NotNull String r6, @Nullable Function2<? super String, ? super StatInfo, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        GetTodayRoomDataReq r0 = new GetTodayRoomDataReq.Builder().sequence(Long.valueOf(System.nanoTime())).type(r5).build();
        com.yy.hiyo.proto.r.o().I(r6, r0, new b(r5, r7, this, "FTVoiceRoom.Drawer.PartyData.GetTodayRoomData." + r5));
    }

    public void f(@NotNull Function2<? super Long, ? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "next");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new c(this, r5), 0, r0.a());
    }

    public void g(long r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new e(r5, this), 0, r0.a());
    }
}
