package com.yy.im.module.room.game;

import androidx.annotation.WorkerThread;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.im.base.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGameService implements com.yy.im.module.room.game.b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final ImGameModuleData c;

    /* JADX INFO: renamed from: com.yy.im.module.room.game.ImGameService$1, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass1 extends Lambda implements Function1<i, Unit> {
        final /* synthetic */ ImGameService this$0;

        /* JADX INFO: renamed from: com.yy.im.module.room.game.ImGameService$1$a */
        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ImGameService a;
            final /* synthetic */ List b;

            public a(ImGameService r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List r0 = ImGameService.b(this.a);
                if (r0.isEmpty() == false) goto L5;
                ImGameService.d(this.a, this.b);
                return;
            L5:
                ImGameService.c(this.a, this.b, r0);
            }
        }

        AnonymousClass1(ImGameService r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(ImGameService r0, GameInfoSource r1, List r2) {
            invoke$lambda$2(r0, r1, r2);
        }

        private static final void invoke$lambda$2(ImGameService r7, GameInfoSource r8, List r9) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            if (r8 != GameInfoSource.IN_VOICE_ROOM) goto L55;
            boolean r10 = true;
            ArrayList r1 = null;
            if (r9 == null) goto L41;
            ArrayList r2 = new ArrayList();
            Iterator r11 = r9.iterator();
        L8:
            if (r11.hasNext() == false) goto L40;
            Object r3 = r11.next();
            GameInfo r4 = (GameInfo) r3;
            if (r4 == null) goto L12;
            String r5 = r4.gid;
        L14:
            if (Intrinsics.c(r5, "pickme") == true) goto L37;
            if (r4 == null) goto L17;
            String r6 = r4.gid;
        L19:
            if (Intrinsics.c(r6, "base") == true) goto L37;
            if (r4 == null) goto L22;
            String r12 = r4.gid;
        L24:
            if (Intrinsics.c(r12, "multivideo") == true) goto L37;
            if (r4 == null) goto L27;
            String r13 = r4.gid;
        L29:
            if (Intrinsics.c(r13, "ludoyuyinfang") == true) goto L37;
            if (r4 != null) goto L32;
        L34:
            boolean r14 = false;
        L35:
            if (r14 == false) goto L37;
            boolean r15 = true;
        L38:
            if (r15 == false) goto L8;
            r2.add(r3);
            goto L8
        L32:
            if (r4.is3DParty() == true) goto L34;
            r14 = true;
            goto L35
        L27:
            r13 = null;
            goto L29
        L22:
            r12 = null;
            goto L24
        L17:
            r6 = null;
        L37:
            r15 = false;
            goto L38
        L12:
            r5 = null;
            goto L14
        L40:
            r1 = r2;
        L41:
            if (r1 != null) goto L43;
        L46:
            if (r10 == false) goto L48;
            r7.h().getPartyGameList().d(r.m());
            return;
        L48:
            u.T(new a(r7, r1), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L43:
            if (r1.isEmpty() == true) goto L46;
            r10 = false;
            goto L46
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull i r3) {
            Intrinsics.checkNotNullParameter(r3, "$this$observeService");
            final ImGameService r0 = this.this$0;
            r3.addGameInfoListener(new f(r0), true);
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ImGameService a;
        final /* synthetic */ List b;

        public a(ImGameService r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.h().getPartyGameList().d(this.b);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ImGameService a;
        final /* synthetic */ List b;

        public b(ImGameService r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.h().getPartyGameList().d(this.b);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ String a;

        public c(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n.b.putString("last_played_party_game_id", this.a);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(i.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public ImGameService() {
        this.a = "ImGameService";
        this.b = "ImPartyGameList" + com.yy.appbase.account.b.n();
        this.c = new ImGameModuleData();
        ServiceManagerProxy.b(new d(new AnonymousClass1(this)));
    }

    public static final /* synthetic */ List b(ImGameService r0) {
        return r0.e();
    }

    public static final /* synthetic */ void c(ImGameService r0, List r1, List r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void d(ImGameService r0, List r1) {
        r0.l(r1);
    }

    @WorkerThread
    private final List<com.yy.im.module.room.game.partygame.a> e() {
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, this.b);
        List<com.yy.im.module.room.game.partygame.a> r1 = com.yy.base.utils.json.a.i(r0, com.yy.im.module.room.game.partygame.a.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            JsonParser…ta::class.java)\n        }");     // Catch: Exception -> L5
        return r1;
    L5:
        e = move-exception;
        m.d(this.a, "parse jsonStr: " + r0 + " error: " + e, new Object[0]);
        return r.m();
    }

    private final String f() {
        return n.b.getString("last_played_party_game_id", null);
    }

    private final void i(List<? extends GameInfo> r12, List<com.yy.im.module.room.game.partygame.a> r13) {
        ArrayList r0 = new ArrayList();
        String r1 = f();
        List<com.yy.im.module.room.game.partygame.a> r2 = new ArrayList();
        Iterator<com.yy.im.module.room.game.partygame.a> r3 = r13.iterator();
    L3:
        Object r5 = null;
        String r6 = "";
        if (r3.hasNext() == false) goto L27;
        com.yy.im.module.room.game.partygame.a r4 = r3.next();
        if (Intrinsics.c(r4.b(), r1) == true) goto L3;
        Iterator<T> r7 = r12.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        Object r8 = r7.next();
        if (Intrinsics.c(r4.b(), ((GameInfo) r8).gid) == false) goto L10;
        r5 = r8;
    L14:
        GameInfo r9 = (GameInfo) r5;
        if (r9 == null) goto L3;
        String r10 = r9.gid;
        if (r10 != null) goto L19;
        r10 = "";
    L19:
        String r11 = r9.getImIconUrl();
        if (r11 != null) goto L22;
        r11 = "";
    L22:
        String r14 = r9.getGname();
        if (r14 == null) goto L26;
        r6 = r14;
    L26:
        r2.add(new com.yy.im.module.room.game.partygame.a(r10, r11, r6));
        goto L3
    L27:
        Iterator<? extends GameInfo> r15 = r12.iterator();
        com.yy.im.module.room.game.partygame.a r16 = null;
    L29:
        if (r15.hasNext() == false) goto L62;
        GameInfo r17 = r15.next();
        if (Intrinsics.c(r17.gid, r1) == true) goto L32;
        Iterator<T> r18 = r13.iterator();
    L44:
        if (r18.hasNext() == false) goto L48;
        Object r19 = r18.next();
        if (Intrinsics.c(r17.gid, ((com.yy.im.module.room.game.partygame.a) r19).b()) == false) goto L44;
    L50:
        if (((com.yy.im.module.room.game.partygame.a) r19) != null) goto L29;
        String r20 = r17.gid;
        if (r20 != null) goto L54;
        r20 = "";
    L54:
        String r21 = r17.getImIconUrl();
        if (r21 != null) goto L57;
        r21 = "";
    L57:
        String r22 = r17.getGname();
        if (r22 != null) goto L60;
        r22 = "";
    L60:
        r0.add(new com.yy.im.module.room.game.partygame.a(r20, r21, r22));
        goto L29
    L48:
        r19 = null;
        goto L50
    L32:
        String r23 = r17.gid;
        if (r23 != null) goto L35;
        r23 = "";
    L35:
        String r24 = r17.getImIconUrl();
        if (r24 != null) goto L38;
        r24 = "";
    L38:
        String r25 = r17.getGname();
        if (r25 != null) goto L41;
        r25 = "";
    L41:
        r16 = new com.yy.im.module.room.game.partygame.a(r23, r24, r25);
        goto L29
    L62:
        if ((!r0.isEmpty()) == false) goto L64;
        r2.addAll(0, r0);
    L64:
        if (r16 == null) goto L66;
        r2.add(0, r16);
    L66:
        n(r2);
        u.X(new a(this, r2), 0);
    }

    private final void l(List<? extends GameInfo> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends GameInfo> r10 = r9.iterator();
        com.yy.im.module.room.game.partygame.a r1 = null;
        com.yy.im.module.room.game.partygame.a r2 = null;
    L4:
        if (r10.hasNext() == false) goto L34;
        GameInfo r3 = r10.next();
        String r6 = "";
        if (Intrinsics.c(r3.gid, "chat") == true) goto L7;
        if (Intrinsics.c(r3.gid, "ktv") == true) goto L17;
        String r7 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r7, "gameInfo.gid");
        String r5 = r3.getImIconUrl();
        if (r5 != null) goto L28;
        r5 = "";
    L28:
        String r4 = r3.getGname();
        if (r4 == null) goto L32;
        r6 = r4;
    L32:
        r0.add(new com.yy.im.module.room.game.partygame.a(r7, r5, r6));
        goto L4
    L17:
        String r8 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r8, "gameInfo.gid");
        String r11 = r3.getImIconUrl();
        if (r11 != null) goto L20;
        r11 = "";
    L20:
        String r12 = r3.getGname();
        if (r12 == null) goto L24;
        r6 = r12;
    L24:
        r1 = new com.yy.im.module.room.game.partygame.a(r8, r11, r6);
        goto L4
    L7:
        String r13 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r13, "gameInfo.gid");
        String r14 = r3.getImIconUrl();
        if (r14 != null) goto L10;
        r14 = "";
    L10:
        String r15 = r3.getGname();
        if (r15 == null) goto L14;
        r6 = r15;
    L14:
        r2 = new com.yy.im.module.room.game.partygame.a(r13, r14, r6);
        goto L4
    L34:
        if (r1 == null) goto L36;
        r0.add(0, r1);
    L36:
        if (r2 == null) goto L38;
        r0.add(0, r2);
    L38:
        n(r0);
        u.X(new b(this, r0), 0);
    }

    @WorkerThread
    private final void n(List<com.yy.im.module.room.game.partygame.a> r4) {
        String r5 = com.yy.base.utils.json.a.o(r4);
        com.yy.base.utils.filestorage.b.l().D(true, r5, this.b);
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return h();
    }

    @NotNull
    public ImGameModuleData h() {
        return this.c;
    }

    @Override // com.yy.im.module.room.game.b
    public void ma(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(r5), 0, r0.a());
    }

    @Override // com.yy.im.module.room.game.b
    public boolean vs() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L5;
        q2 r1 = (q2) r0;
    L6:
        if (r1 == null) goto L10;
        r2 r2 = r1.a();
        if (r2 == null) goto L10;
        return r2.a2;
    L10:
        return false;
    L5:
        r1 = null;
        goto L6
    }
}
