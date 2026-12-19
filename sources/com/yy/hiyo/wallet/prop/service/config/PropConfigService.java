package com.yy.hiyo.wallet.prop.service.config;

import android.os.SystemClock;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.da;
import com.yy.appbase.unifyconfig.config.ea;
import com.yy.appbase.unifyconfig.config.fa;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftChannelConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PropConfigService implements com.yy.hiyo.wallet.base.service.b, t {

    @NotNull
    private final List<Integer> a;

    @NotNull
    private final List<GiftChannelConfig> b;

    @NotNull
    private final Map<String, Long> c;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftChannelConfig>> {
        final /* synthetic */ PropConfigService a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        a(PropConfigService r1, String r2, long r3, int r5, String r6, String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        public void a(@Nullable List<GiftChannelConfig> r11) {
            PropConfigService.l(this.a).put(this.b, Long.valueOf(this.c));
            if (r11 != null) goto L5;
            return;
        L5:
            if ((!r11.isEmpty()) == false) goto L34;
            m.l("PropConfigService", "updatePropChannelConfig: " + r11, new Object[0]);
            List r0 = PropConfigService.k(this.a);
            int r3 = this.d;
            String r4 = this.e;
            String r5 = this.f;
            Iterator r1 = r0.iterator();
        L8:
            if (r1.hasNext() == false) goto L22;
            Object r6 = r1.next();
            GiftChannelConfig r7 = (GiftChannelConfig) r6;
            if (p1.k(String.valueOf(r3), r7.getSceneId()) == false) goto L19;
            if (r4 != null) goto L13;
            String r8 = "";
        L15:
            if (p1.k(r8, r7.getPluginId()) == false) goto L19;
            if (p1.k(r5, r7.getGameId()) == false) goto L19;
            boolean r9 = true;
        L20:
            if (r9 == false) goto L8;
        L23:
            GiftChannelConfig r10 = (GiftChannelConfig) r6;
            if (r10 == null) goto L26;
            PropConfigService.k(this.a).remove(r10);
        L26:
            PropConfigService.k(this.a).addAll(r11);
            return;
        L13:
            r8 = r4;
        L19:
            r9 = false;
            goto L20
        L22:
            r6 = null;
            goto L23
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftChannelConfig> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftChannelConfig>> {
        final /* synthetic */ PropConfigService a;
        final /* synthetic */ Function1<Boolean, Unit> b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        /* JADX WARN: Multi-variable type inference failed */
        b(PropConfigService r1, Function1<? super Boolean, Unit> r2, int r3, String r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public void a(@Nullable List<GiftChannelConfig> r11) {
            if (r11 != null) goto L4;
        L26:
            this.b.invoke(Boolean.TRUE);
            return;
        L4:
            if ((!r11.isEmpty()) == false) goto L26;
            m.l("PropConfigService", "forceCheckUpdatePropChannelConfigWithCallback: " + r11, new Object[0]);
            List r0 = PropConfigService.k(this.a);
            int r3 = this.c;
            String r4 = this.d;
            String r5 = this.e;
            Iterator r1 = r0.iterator();
        L7:
            if (r1.hasNext() == false) goto L21;
            Object r6 = r1.next();
            GiftChannelConfig r7 = (GiftChannelConfig) r6;
            if (p1.k(String.valueOf(r3), r7.getSceneId()) == false) goto L18;
            if (r4 != null) goto L12;
            String r8 = "";
        L14:
            if (p1.k(r8, r7.getPluginId()) == false) goto L18;
            if (p1.k(r5, r7.getGameId()) == false) goto L18;
            boolean r9 = true;
        L19:
            if (r9 == false) goto L7;
        L22:
            GiftChannelConfig r10 = (GiftChannelConfig) r6;
            if (r10 == null) goto L25;
            PropConfigService.k(this.a).remove(r10);
        L25:
            PropConfigService.k(this.a).addAll(r11);
            goto L26
        L12:
            r8 = r4;
        L18:
            r9 = false;
            goto L19
        L21:
            r6 = null;
            goto L22
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftChannelConfig> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            this.b.invoke(Boolean.FALSE);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PropConfigService a;
        final /* synthetic */ Function1 b;

        public c(PropConfigService r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            String r0 = PropConfigService.j(this.a);
            Unit r1 = null;
            if (r0 == null) goto L18;
            String r2 = w1.s0(r0 + File.separator + "sdk_prop_channel_list");
            if (r2 == null) goto L15;
            Ref$ObjectRef r3 = new Ref$ObjectRef();
            List r4 = com.yy.base.utils.json.a.i(r2, GiftChannelConfig.class);     // Catch: Exception -> L12
            T r5 = r4;
            if (r4 != null) goto L10;
            r5 = r.m();     // Catch: Exception -> L12
        L10:
            r3.element = r5;     // Catch: Exception -> L12
        L14:
            u.X(new f(r3, this.b), 0);
            r1 = Unit.a;
        L12:
            e = move-exception;
            m.e("PropConfigService", e);
        L15:
            if (r1 != null) goto L17;
            u.X(new e(this.b), 0);
        L17:
            r1 = Unit.a;
        L18:
            if (r1 != null) goto L23;
            u.X(new d(this.b), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function1 a;

        public d(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(null);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;

        public e(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(null);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Ref$ObjectRef a;
        final /* synthetic */ Function1 b;

        public f(Ref$ObjectRef r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.invoke(this.a.element);
        }
    }

    public static final class g implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftChannelConfig>> {
        final /* synthetic */ PropConfigService a;

        g(PropConfigService r1) {
            this.a = r1;
        }

        public void a(@Nullable List<GiftChannelConfig> r3) {
            if (r3 == null) goto L4;
            PropConfigService r0 = this.a;
            PropConfigService.k(r0).clear();
            PropConfigService.k(r0).addAll(r3);
        L4:
            PropConfigService.n(this.a, r3);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftChannelConfig> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ PropConfigService b;

        public h(List r1, PropConfigService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = this.a;
            if (r0 != null) goto L16;
            String r1 = "[]";
        L12:
            String r2 = PropConfigService.j(this.b);
            if (r2 == null) goto L18;
            boolean r3 = w1.G0(r1, r2 + File.separator + "sdk_prop_channel_list");
            StringBuilder r4 = new StringBuilder();
            r4.append("saveAllPropChannelConfigToFile: ");
            r4.append(r3);
            m.l("PropConfigService", r4.toString(), new Object[0]);
            return;
        L18:
            return;
        L16:
            r1 = com.yy.base.utils.json.a.o(r0);     // Catch: Exception -> L9
            if (r1 == null) goto L11;
            Intrinsics.checkNotNullExpressionValue(r1, "toJson(result)");     // Catch: Exception -> L9
        L11:
            r1 = "";
        L9:
            e = move-exception;
            m.e("PropConfigService", e);
            goto L11
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ PropConfigService a;

        public i(PropConfigService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PropConfigService.m(this.a);
        }
    }

    public PropConfigService() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        z.i().p(com.yy.framework.core.e.s, this);
        p(new AnonymousClass1(this));
    }

    public static final /* synthetic */ String j(PropConfigService r0) {
        return r0.o();
    }

    public static final /* synthetic */ List k(PropConfigService r0) {
        return r0.b;
    }

    public static final /* synthetic */ Map l(PropConfigService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void m(PropConfigService r0) {
        r0.q();
    }

    public static final /* synthetic */ void n(PropConfigService r0, List r1) {
        r0.s(r1);
    }

    private final String o() {
        if (com.yy.appbase.account.b.n() >= 0) goto L13;
        return null;
    L13:
        File r1 = com.yy.base.utils.filestorage.b.l().a("wallet" + File.separator + com.yy.appbase.account.b.n());     // Catch: Exception -> L9
        if (r1 == null) goto L15;
        return r1.getAbsolutePath();
    L15:
        return null;
    L9:
        File r0 = com.yy.base.utils.filestorage.b.l().i("wallet" + File.separator + com.yy.appbase.account.b.n());
        if (r0 != null) goto L12;
        return null;
    L12:
        return r0.getAbsolutePath();
    }

    private final void p(Function1<? super List<GiftChannelConfig>, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this, r5), 0, r0.a());
    }

    private final void q() {
        ((k) ServiceManagerProxy.getService(k.class)).Jw("", "", new g(this), null);
    }

    private final GiftChannelConfig r(String r5, String r6, String r7) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r1 = r0.next();
        GiftChannelConfig r2 = (GiftChannelConfig) r1;
        if (p1.k(r2.getSceneId(), r5) == true) goto L8;
    L12:
        boolean r3 = false;
    L13:
        if (r3 == false) goto L4;
    L17:
        return (GiftChannelConfig) r1;
    L8:
        if (p1.k(r2.getPluginId(), r6) == false) goto L12;
        if (p1.k(r2.getGameId(), r7) == false) goto L12;
        r3 = true;
        goto L13
    L15:
        r1 = null;
        goto L17
    }

    private final void s(List<GiftChannelConfig> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new h(r5, this), 0, r0.a());
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    @NotNull
    public List<Integer> a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
        if ((r0 instanceof da) == false) goto L10;
        ea r1 = ((da) r0).a();
        if (r1 == null) goto L10;
        List<Integer> r2 = r1.f();
        if (r2 == null) goto L10;
        this.a.clear();
        this.a.addAll(r2);
    L10:
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public void b(int r11, @Nullable String r12, @Nullable String r13, @NotNull Function1<? super Boolean, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "callback");
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        String r1 = String.valueOf(r11);
        if (r12 != null) goto L8;
        String r2 = "";
    L9:
        r0.Jw(r1, r2, new b(this, r14, r11, r12, r13), r13);
        return;
    L8:
        r2 = r12;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public void c(int r17, @Nullable String r18, @Nullable String r19) {
        long r2 = 0;
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append(r17);
        r0.append('_');
        if (r18 != null) goto L8;
        String r6 = "";
    L9:
        r0.append(r6);
        r0.append('_');
        if (r19 != null) goto L12;
        String r1 = "";
    L13:
        r0.append(r1);
        String r7 = r0.toString();
        Long r3 = this.c.get(r7);
        if (r3 == null) goto L16;
        r2 = r3.longValue();
    L16:
        long r10 = SystemClock.elapsedRealtime();
        if ((r10 - r2) > 600000) goto L19;
        return;
    L19:
        k r12 = (k) ServiceManagerProxy.getService(k.class);
        String r13 = String.valueOf(r17);
        if (r18 != null) goto L22;
        String r14 = "";
    L23:
        r12.Jw(r13, r14, new a(this, r7, r10, r17, r18, r19), r19);
        return;
    L22:
        r14 = r18;
        goto L23
    L12:
        r1 = r19;
        goto L13
    L8:
        r6 = r18;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public boolean d(@NotNull ResPersistUtils.Dir r4) {
        Intrinsics.checkNotNullParameter(r4, "dir");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
        if ((r0 instanceof da) == false) goto L18;
        da r1 = (da) r0;
        ea r2 = r1.a();
        if (r2 == null) goto L9;
        List<String> r3 = r2.k();
        if (r3 == null) goto L9;
        Boolean r5 = Boolean.valueOf(r3.contains(r4.getDir()));
    L11:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L14;
        return true;
    L14:
        ea r6 = r1.a();
        if (r6 != null) goto L17;
        return false;
    L17:
        return r6.j();
    L9:
        r5 = null;
        goto L11
    L18:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public int e(@NotNull ResPersistUtils.Dir r5) {
        Intrinsics.checkNotNullParameter(r5, "dir");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
        if ((r0 instanceof da) == false) goto L15;
        ea r1 = ((da) r0).a();
        if (r1 == null) goto L20;
        List<fa> r2 = r1.d();
        if (r2 == null) goto L21;
        Iterator<T> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L22;
        fa r4 = (fa) r3.next();
        if (p1.k(r4.a(), r5.getDir()) == false) goto L10;
        return r4.b();
    L22:
        return 0;
    L21:
        return 0;
    L20:
        return 0;
    L15:
        return 0;
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public int f() {
        if (da.b.d() == true) goto L5;
        return 0;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
        if ((r0 instanceof da) == false) goto L11;
        ea r1 = ((da) r0).a();
        if (r1 != null) goto L10;
        return 0;
    L10:
        return r1.g();
    L11:
        return 0;
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public void g() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new i(this), 700, r2.a());
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public int h() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
        if ((r0 instanceof da) == false) goto L8;
        ea r1 = ((da) r0).a();
        if (r1 != null) goto L7;
        return 10;
    L7:
        return r1.e();
    L8:
        return 10;
    }

    @Override // com.yy.hiyo.wallet.base.service.b
    public int i(int r4, @NotNull String r5, boolean r6, boolean r7, boolean r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        GiftChannelConfig r0 = r(String.valueOf(r4), r5, r9);
        if (r0 == null) goto L7;
        return r0.getChannelType();
    L7:
        if (r4 != (-1)) goto L11;
        GiftChannel r10 = GiftChannel.CHESS_GAME_ROOM_USED_CHANNEL;
    L69:
        return r10.getChannel();
    L11:
        if (r4 != 11) goto L14;
        r10 = GiftChannel.KTV_ROOM_USED_CHANNEL;
        goto L69
    L14:
        if (r4 != 22) goto L17;
        r10 = GiftChannel.CELEBRATE_CHANNEL;
        goto L69
    L17:
        if (r4 != 13) goto L19;
    L68:
        r10 = GiftChannel.PICK_ME_ROOM_USED_CHANNEL;
        goto L69
    L19:
        if (r4 == 21) goto L68;
        if (r4 != 15) goto L25;
        r10 = GiftChannel.MULTI_VIDEO_CHANNEL;
        goto L69
    L25:
        if (r4 != 16) goto L27;
    L67:
        r10 = GiftChannel.AUDIO_PK_CHANNEL;
        goto L69
    L27:
        if (r4 == 17) goto L67;
        if (r4 != 14) goto L45;
        if (r8 == true) goto L33;
        if (r6 == false) goto L43;
        if (r7 == false) goto L42;
        r10 = GiftChannel.VIDEO_PK_CHANNEL;
        goto L69
    L42:
        r10 = GiftChannel.RADIO_VIDEO_USED_CHANNEL;
        goto L69
    L43:
        r10 = GiftChannel.RADIO_ROOM_USED_CHANNEL;
        goto L69
    L33:
        if (Intrinsics.c(r9, "shashategong") == false) goto L36;
        r10 = GiftChannel.SHASHAXINGDONGDUI_XIUCHANG_ANDROID;
        goto L69
    L36:
        if (Intrinsics.c(r9, "shashazuqiu") == false) goto L38;
        r10 = GiftChannel.SHASHAZUQIUDUI_XIUCHANG_ANDROID;
        goto L69
    L38:
        r10 = GiftChannel.GAME_MLDZZ_ANDROID;
        goto L69
    L45:
        if (r4 != 10) goto L48;
        r10 = GiftChannel.VOICE_ROOM_USED_CHANNEL;
        goto L69
    L48:
        if (r4 != 19) goto L51;
        r10 = GiftChannel.PARTY_3D_CHANNEL;
        goto L69
    L51:
        if (r4 != 103) goto L57;
        if (Intrinsics.c(r5, "wangguojizhan_yuyinfang") == false) goto L55;
    L54:
        r10 = GiftChannel.HAGO_GAME_KINGDOM_ANDROID;
    L55:
        r10 = GiftChannel.VOICE_GAME_ROOM_USED_CHANNEL;
        goto L69
    L57:
        if (r4 != 104) goto L65;
        if (Intrinsics.c(r5, "shashategong") == false) goto L62;
        r10 = GiftChannel.SHASHAXINGDONGDUI_YUYINFANG_ANDROID;
        goto L69
    L62:
        if (Intrinsics.c(r5, "shashazuqiu") == false) goto L54;
        r10 = GiftChannel.SHASHAZUQIUDUI_YUYINFANG_ANDROID;
        goto L69
    L65:
        if (r4 == 1) goto L55;
        ChannelDefine.g(r4);
        goto L55
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == true) goto L10;
        return;
    L10:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        return;
    L12:
        this.c.clear();
        m.l("PropConfigService", "账号切换，重新请求", new Object[0]);
        this.b.clear();
        p(new C40441(this));
        g();
        return;
    L5:
        if (r6.a != com.yy.framework.core.e.s) goto L7;
        r7 = true;
        goto L8
    }
}
