package com.yy.hiyo.game.framework.download.version;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameVersion {

    @NotNull
    public static final GameVersion a = null;
    private static final long b = 0;
    private static final long c = 0;

    @NotNull
    private static final ConcurrentHashMap<String, g> d = null;

    @NotNull
    private static final Map<GameInfoSource, a> e = null;

    @NotNull
    private static final CopyOnWriteArrayList<Runnable> f = null;

    @NotNull
    private static final ReentrantLock g = null;

    @NotNull
    private static final j h = null;
    private static volatile boolean i;

    @Nullable
    private static com.yy.base.taskexecutor.g j;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface GameDownloadType {
    }

    private static final class a implements Runnable {

        @NotNull
        private final GameInfoSource a;

        @Nullable
        private Map<String, ? extends BasicGameInfo> b;

        public a(@NotNull GameInfoSource r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            this.a = r2;
        }

        public final void a(@Nullable Map<String, ? extends BasicGameInfo> r1) {
            this.b = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameVersion.g(GameVersion.a, this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ Ref$ObjectRef c;
        final /* synthetic */ boolean d;

        public b(String r1, String r2, Ref$ObjectRef r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            long r0 = w1.R(new File(com.yy.hiyo.game.framework.download.j.g(this.a, this.b)));
            ((g) this.c.element).B(r0);
            if (this.d == false) goto L6;
            GameVersion.h(GameVersion.a, 5000);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        public c(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.hiyo.game.framework.download.j.g(this.a, this.b);
            String r1 = com.yy.hiyo.game.framework.engine.b.f(this.a);
            Context r2 = com.yy.base.g.b;
            Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
            String r3 = com.yy.hago.gamesdk.cache.a.g(r2, this.a);
            w1.B(new File(r0));
            w1.B(new File(r1));
            if (TextUtils.isEmpty(r3) == true) goto L6;
            w1.B(new File(r3));
            return;
        }
    }

    static {
        a = new GameVersion();
        TimeUnit r0 = TimeUnit.DAYS;
        b = r0.toMillis(30);
        c = r0.toMillis(7);
        d = new ConcurrentHashMap();
        e = new LinkedHashMap();
        f = new CopyOnWriteArrayList();
        g = new ReentrantLock();
        h = k.b(GameVersion$mJsonType$2.INSTANCE);
    }

    private GameVersion() {
    }

    private final void A(String r6, boolean r7, boolean r8) {
        m.l("GameVersion", "deleteGameInner gameId: %s", new Object[]{r6});
        BasicGameInfo r1 = D(r6);
        if (r1 == null) goto L5;
        GameDownloadInfo r3 = r1.downloadInfo;
    L6:
        if (r3 == null) goto L9;
        r3.setState(GameDownloadInfo.DownloadState.download_not);
    L9:
        if (r1 == null) goto L11;
        com.yy.hiyo.game.framework.engine.b.e(r1);
    L11:
        g r9 = d.get(r6);
        if (r9 == null) goto L23;
        r9.s(r8);
        String r10 = r9.f();
        String r2 = r9.p();
        r9.a();
        if (r7 == false) goto L17;
        a0(a, 0, 1, null);
    L17:
        if (u.O() == false) goto L19;
        u.y(new c(r10, r2));
        return;
    L19:
        String r11 = com.yy.hiyo.game.framework.download.j.g(r10, r2);
        String r12 = com.yy.hiyo.game.framework.engine.b.f(r10);
        Context r0 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        String r13 = com.yy.hago.gamesdk.cache.a.g(r0, r10);
        w1.B(new File(r11));
        w1.B(new File(r12));
        if (TextUtils.isEmpty(r13) == true) goto L25;
        w1.B(new File(r13));
        return;
    L25:
        return;
    L23:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final BasicGameInfo D(String r4) {
        if (ServiceManagerProxy.e() == true) goto L5;
        return null;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.getGameInfoByGid(r4);
    L11:
        return null;
    }

    private final Type F() {
        Object r0 = h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mJsonType>(...)");
        return (Type) r0;
    }

    private final boolean J() {
        return i;
    }

    private final void K() {
        CopyOnWriteArrayList<Runnable> r2 = f;
        m.l("GameVersion", "handlePendingTask %d", new Object[]{Integer.valueOf(r2.size())});
        if ((true ^ r2.isEmpty()) == false) goto L11;
        Iterator<T> r0 = r2.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((Runnable) r0.next()).run();
        goto L6
    L8:
        f.clear();
        return;
    }

    private final void S() {
        if (J() == false) goto L6;
        return;
    L6:
        if (com.yy.appbase.account.b.n() >= 0) goto L9;
        m.l("GameVersion", "readStateConfig not login", new Object[0]);
        return;
    L9:
        u.q(new com.yy.hiyo.game.framework.download.version.b());
    }

    private static final void T() {
        GameVersion r0 = a;
        if (r0.J() == false) goto L6;
        m.l("GameVersion", "readStateConfig had read before", new Object[0]);
        return;
    L6:
        String r1 = com.yy.hiyo.game.framework.download.j.j();
        g.lock();     // Catch: Throwable -> L24 Exception -> L26
        File r4 = new File(r1);     // Catch: Throwable -> L24 Exception -> L26
        if (r4.exists() == true) goto L10;
    L11:
        r0.v();     // Catch: Throwable -> L24 Exception -> L26
    L13:
        if (r4.exists() == false) goto L22;
        Map r2 = (Map) com.yy.base.utils.json.a.h(r1, r0.F());     // Catch: Throwable -> L24 Exception -> L26
        if (r2 == null) goto L22;
        Iterator r3 = r2.entrySet().iterator();     // Catch: Throwable -> L24 Exception -> L26
    L18:
        if (r3.hasNext() == false) goto L22;
        Map.Entry r5 = (Map.Entry) r3.next();     // Catch: Throwable -> L24 Exception -> L26
        String r6 = (String) r5.getKey();     // Catch: Throwable -> L24 Exception -> L26
        g r7 = (g) r5.getValue();     // Catch: Throwable -> L24 Exception -> L26
        if (TextUtils.isEmpty(r6) == true) goto L18;
        d.put(r6, r7);     // Catch: Throwable -> L24 Exception -> L26
    L22:
        GameVersion r8 = a;     // Catch: Throwable -> L24 Exception -> L26
        r8.s();     // Catch: Throwable -> L24 Exception -> L26
        r8.K();     // Catch: Throwable -> L24 Exception -> L26
        i = true;     // Catch: Throwable -> L24 Exception -> L26
        m.l("GameVersion", "readStateConfig mStorageGameInfos.size: %d", new Object[]{Integer.valueOf(d.size())});     // Catch: Throwable -> L24 Exception -> L26
    L28:
        g.unlock();
        return;
    L10:
        if (d1.g("check_old_config_key", false) == true) goto L13;
    L26:
        e = move-exception;
        m.d("GameVersion", "readStateConfig error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        g.unlock();
        throw th;
    }

    private static final void V(GameInfoSource r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$source");
        Intrinsics.checkNotNullParameter(r2, "$list");
        a.W(r1, r2);
    }

    private final void W(GameInfoSource r5, List<? extends GameInfo> r6) {
        LinkedHashMap r0 = new LinkedHashMap();
        if (r.f(r6) == true) goto L9;
        Iterator<? extends GameInfo> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L9;
        GameInfo r1 = r7.next();
        String r2 = r1.getGid();
        Intrinsics.checkNotNullExpressionValue(r2, "info.getGid()");
        r0.put(r2, r1);
    L9:
        if (r.g(r0) == true) goto L16;
        Map<GameInfoSource, a> r8 = e;
        a r3 = r8.get(r5);
        if (r3 != null) goto L13;
        r3 = new a(r5);
        r8.put(r5, r3);
    L13:
        r3.a(r0);
        u.Z(r3);
        u.r(r3, 1000);
        return;
    }

    private final void Z(long r5) {
        m.l("GameVersion", "writeStateConfig start mStorageGameInfos.size: %s", new Object[]{Integer.valueOf(d.size())});
        Runnable r0 = new com.yy.hiyo.game.framework.download.version.a();
        if (j != null) goto L5;
        j = u.h(r5, false);
    L5:
        com.yy.base.taskexecutor.g r6 = j;
        if (r6 == null) goto L9;
        r6.execute(r0);
        return;
    }

    public static /* synthetic */ void a(List r0) {
        p(r0);
    }

    static /* synthetic */ void a0(GameVersion r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 100;
    L5:
        r0.Z(r1);
    }

    public static /* synthetic */ void b(String r0, boolean r1, boolean r2) {
        z(r0, r1, r2);
    }

    private static final void b0() {
        String r0 = com.yy.hiyo.game.framework.download.j.j();
        ReentrantLock r1 = g;     // Catch: Throwable -> L6
        r1.lock();     // Catch: Throwable -> L6
        com.yy.base.utils.json.a.q(r0, d, a.F());     // Catch: Throwable -> L6
        r1.unlock();
        return;
    L6:
        th = move-exception;
        g.unlock();
        throw th;
    }

    public static /* synthetic */ void c(GameInfoSource r0, List r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void d(String r0, String r1, String r2, boolean r3, boolean r4, String r5) {
        k(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void e() {
        b0();
    }

    public static /* synthetic */ void f() {
        T();
    }

    public static final /* synthetic */ void g(GameVersion r0, GameInfoSource r1, Map r2) {
        r0.t(r1, r2);
    }

    public static final /* synthetic */ void h(GameVersion r0, long r1) {
        r0.Z(r1);
    }

    private static final void k(String r8, String r9, String r10, boolean r11, boolean r12, String r13) {
        Intrinsics.checkNotNullParameter(r8, "$gid");
        Intrinsics.checkNotNullParameter(r9, "$version");
        Intrinsics.checkNotNullParameter(r10, "$md5");
        Intrinsics.checkNotNullParameter(r13, "$verName");
        a.l(r8, r9, r10, r11, r12, r13);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.yy.hiyo.game.framework.download.version.g, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void l(String r6, String r7, String r8, boolean r9, boolean r10, String r11) {
        m.l("GameVersion", "addGameInner gid: %s, version: %s", new Object[]{r6, r7});
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        ConcurrentHashMap<String, g> r3 = d;
        ?? r4 = r3.get(r6);
        r0.element = r4;
        if (r4 != 0) goto L5;
        ?? r5 = new g();
        r0.element = r5;
        r3.put(r6, (g) r5);
    L5:
        ((g) r0.element).v(r6);
        ((g) r0.element).D(r7);
        ((g) r0.element).z(r8);
        ((g) r0.element).w(r9);
        ((g) r0.element).u(System.currentTimeMillis());
        ((g) r0.element).s(true);
        ((g) r0.element).x(false);
        ((g) r0.element).A(0);
        ((g) r0.element).C(r11);
        if (u.O() == false) goto L8;
        u.S(new b(r6, r7, r0, r10));
        return;
    L8:
        ((g) r0.element).B(w1.R(new File(com.yy.hiyo.game.framework.download.j.g(r6, r7))));
        if (r10 == false) goto L13;
        h(a, 5000);
        return;
    }

    private final void m(String r8) {
        String r2 = com.yy.hiyo.game.framework.download.flag.a.c(r8);
        String r3 = com.yy.hiyo.game.framework.download.flag.a.a(r8);
        boolean r4 = com.yy.hiyo.game.framework.download.flag.a.e(r8);
        File r1 = new File(com.yy.hiyo.game.framework.download.j.g(r8, r2));
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.isDirectory() == true) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "version");
        Intrinsics.checkNotNullExpressionValue(r3, "md5");
        j(r8, r2, r3, r4, false, "");
        return;
    }

    private final boolean n(Map<String, ? extends BasicGameInfo> r10) {
        File r1 = new File(com.yy.hiyo.game.framework.download.j.e());
        if (r1.exists() == true) goto L5;
        return false;
    L5:
        if (r1.isDirectory() == false) goto L33;
        File[] r0 = r1.listFiles();
        if (r0 == null) goto L34;
        int r2 = r0.length;
        int r3 = 0;
        boolean r4 = false;
    L9:
        if (r3 >= r2) goto L27;
        String r5 = r0[r3].getName();
        g r6 = d.get(r5);
        if (r10.containsKey(r5) == true) goto L22;
        Object[] r7 = new Object[2];
        r7[0] = r5;
        if (r6 == null) goto L15;
        Integer r8 = Integer.valueOf(r6.k());
    L16:
        r7[1] = r8;
        m.b("GameVersion", "checkAppGameFile id: %s, preDelete: %d", r7);
        if (r6 != null) goto L19;
    L21:
        r4 = true;
    L25:
        r3 = r3 + 1;
        goto L9
    L19:
        if (r6.k() > 20) goto L21;
        r6.A(r6.k() + 1);
        goto L21
    L15:
        r8 = null;
        goto L16
    L22:
        if (r6 == null) goto L25;
        r6.A(0);
        goto L25
    L27:
        return r4;
    L34:
        return false;
    L33:
        return false;
    }

    private static final void p(List r7) {
        Intrinsics.checkNotNullParameter(r7, "$deletes");
        Iterator r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        String r2 = (String) r8.next();
        y(a, r2, false, false, 4, null);
        goto L4
    }

    private final boolean q(BasicGameInfo r3) {
        m.o();
        File r1 = new File(com.yy.hiyo.game.framework.download.j.h(r3));
        if (r1.exists() == true) goto L5;
        return false;
    L5:
        if (r1.isDirectory() == false) goto L8;
        return false;
    L8:
        return r(r3);
    }

    private final boolean r(BasicGameInfo r5) {
        String r0 = com.yy.hiyo.game.framework.download.j.h(r5);
        m.o();
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        if (u(r5, r0) == false) goto L5;
        return true;
    L5:
        File r1 = new File(r0);
        if (RemoteGameDebugService.k.b(r5.getGid()) == true) goto L9;
        return true;
    L9:
        return w1.j(r1, r5.getModulerMd5(), 0);
    }

    private final boolean s() {
        m.o();
        File r1 = new File(com.yy.hiyo.game.framework.download.j.e());
        if (r1.exists() == true) goto L5;
        return false;
    L5:
        if (r1.isDirectory() == false) goto L49;
        File[] r0 = r1.listFiles();
        if (r0 == null) goto L9;
        int r3 = r0.length;
    L10:
        ArrayList r2 = new ArrayList(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        int r4 = r0.length;
        int r5 = 0;
        boolean r6 = false;
    L12:
        if (r5 >= r4) goto L28;
        String r7 = r0[r5].getName();
        r2.add(r7);
        GameVersion r8 = a;
        Intrinsics.checkNotNullExpressionValue(r7, "id");
        BasicGameInfo r9 = r8.D(r7);
        if (r9 == null) goto L27;
        g r10 = d.get(r7);
        if (r8.q(r9) == false) goto L24;
        if (r10 != null) goto L23;
        String r11 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r11, "info.gid");
        String r12 = r9.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r12, "info.modulerVer");
        String r13 = r9.getModulerMd5();
        Intrinsics.checkNotNullExpressionValue(r13, "info.modulerMd5");
        boolean r14 = r9.isModuleGray();
        String r15 = r9.getModulerVerName();
        if (r15 != null) goto L21;
        r15 = "";
    L22:
        r8.j(r11, r12, r13, r14, false, r15);
    L26:
        r6 = true;
        goto L27
    L21:
        Intrinsics.checkNotNullExpressionValue(r15, "info.modulerVerName ?: \"\"");
        goto L22
    L23:
        r10.x(false);
        r6 = r10.E(r9);
        goto L27
    L24:
        if (r10 == null) goto L26;
        m.l("GameVersion", "checkFileState check file not valid and delete, id: %s", new Object[]{r7});
    L27:
        r5 = r5 + 1;
        goto L12
    L28:
        ArrayList r16 = new ArrayList();
        Set<String> r17 = d.keySet();
        Intrinsics.checkNotNullExpressionValue(r17, "mStorageGameInfos.keys");
        Iterator<T> r18 = r17.iterator();
    L30:
        if (r18.hasNext() == false) goto L35;
        String r19 = (String) r18.next();
        if (r2.contains(r19) == true) goto L30;
        r16.add(r19);
        goto L30
    L35:
        if ((!r16.isEmpty()) == false) goto L38;
        d.keySet().removeAll(r16);
        return true;
    L38:
        return r6;
    L9:
        r3 = 0;
        goto L10
    L49:
        return false;
    }

    private final void t(GameInfoSource r1, Map<String, ? extends BasicGameInfo> r2) {
        if (r.g(r2) == false) goto L5;
        return;
    L5:
        Intrinsics.e(r2);
        boolean r3 = n(r2);
        if (s() == true) goto L10;
        if (r3 == true) goto L10;
        boolean r4 = false;
    L11:
        if (r4 == false) goto L14;
        Z(8000);
        return;
    L14:
        return;
    L10:
        r4 = true;
        goto L11
    }

    private final boolean u(BasicGameInfo r10, String r11) {
        List r12 = kotlin.text.h.J0(r11, new String[]{"_"}, false, 0, 6, null);
        if ((!r12.isEmpty()) == false) goto L9;
        String r13 = (String) r12.get(r12.size() - 1);
        String r14 = r13.substring(0, kotlin.text.h.n0(r13, ".", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String…ing(startIndex, endIndex)");
        int r15 = p1.V(r14);
        int r0 = p1.V(r10.getModulerVer());
        m.o();
        if (r15 == 0) goto L9;
        if (r15 < r0) goto L9;
        r10.setModulerVer(String.valueOf(r15));
        return true;
    L9:
        return false;
    }

    private final void v() {
        boolean r0 = false;
        m.l("GameVersion", "configFromFile", new Object[0]);
        d1.u("check_old_config_key", true);
        File r3 = new File(com.yy.hiyo.game.framework.download.j.f());
        if (r3.exists() == true) goto L5;
    L20:
        if (r0 == false) goto L31;
        a0(this, 0, 1, null);
        return;
    L31:
        return;
    L5:
        if (r3.isDirectory() == false) goto L20;
        File[] r1 = r3.listFiles();
        if (r1 == null) goto L20;
        ArrayList r4 = new ArrayList();
        int r5 = r1.length;
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L14;
        File r7 = r1[r6];
        if (r7.isDirectory() == false) goto L13;
        r4.add(r7);
    L13:
        r6 = r6 + 1;
        goto L9
    L14:
        Iterator r2 = r4.iterator();
    L16:
        if (r2.hasNext() == false) goto L20;
        String r8 = ((File) r2.next()).getName();
        m.o();
        if (TextUtils.isEmpty(r8) == true) goto L16;
        GameVersion r9 = a;
        Intrinsics.checkNotNullExpressionValue(r8, "gid");
        r9.m(r8);
        r0 = true;
        goto L16
    }

    public static /* synthetic */ void y(GameVersion r0, String r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = false;
    L8:
        r0.x(r1, r2, r3);
    }

    private static final void z(String r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$gameId");
        a.A(r1, r2, r3);
    }

    @NotNull
    public final List<g> B() {
        ArrayList r0 = new ArrayList();
        if (J() == true) goto L6;
        m.d("GameVersion", "getDownloadGame not init source", new Object[0]);
        return r0;
    L6:
        Collection<g> r1 = d.values();
        Intrinsics.checkNotNullExpressionValue(r1, "mStorageGameInfos.values");
        ArrayList r4 = new ArrayList();
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        Object r5 = r2.next();
        if ((true ^ ((g) r5).g()) == false) goto L8;
        r4.add(r5);
        goto L8
    L12:
        Iterator r3 = r4.iterator();
    L14:
        if (r3.hasNext() == false) goto L16;
        g r6 = (g) r3.next();
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r0.add(r6);
        goto L14
    L16:
        m.l("GameVersion", "getDownloadGame size: %d", new Object[]{Integer.valueOf(r0.size())});
        return r0;
    }

    public final int C(@Nullable BasicGameInfo r10) {
        if (r10 != null) goto L5;
        return 2;
    L5:
        if (TextUtils.isEmpty(r10.getGid()) == false) goto L8;
        return 2;
    L8:
        if (J() == true) goto L11;
        m.d("GameVersion", "getGameDownloadType not init source", new Object[0]);
        return 2;
    L11:
        g r1 = d.get(r10.getGid());
        if (r1 != null) goto L15;
        return 1;
    L15:
        if (r1.k() <= 0) goto L17;
        r1.A(0);
    L17:
        int r4 = p1.V(r1.p());
        int r5 = p1.V(r10.getModulerVer());
        boolean r6 = r10.isModuleGray();
        boolean r7 = r1.r();
        if (p1.n(r1.j(), r10.getModulerMd5()) == false) goto L24;
        if (r4 == 0) goto L22;
        if (r4 == r5) goto L22;
        r10.setModulerVer(String.valueOf(r4));
    L22:
        return 0;
    L24:
        if (RemoteGameDebugService.k.f(r10.gid) == false) goto L26;
        return 2;
    L26:
        if (r7 == false) goto L31;
        if (r6 == false) goto L30;
        if (r5 != r4) goto L30;
        return 0;
    L30:
        return 2;
    L31:
        if (r4 == 0) goto L34;
        if (r5 >= r4) goto L34;
        r10.setModulerVer(String.valueOf(r4));
    L34:
        if (r4 != 0) goto L36;
        return 1;
    L36:
        if (r5 > r4) goto L41;
        return 0;
    L41:
        return 2;
    }

    @Nullable
    public final g E(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        return d.get(r2);
    }

    public final long G() {
        long r3 = 0;
        if (J() == true) goto L6;
        m.d("GameVersion", "getTotalSize not init source", new Object[0]);
        return 0;
    L6:
        Collection<g> r0 = d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "mStorageGameInfos.values");
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r3 = r3 + ((g) r1.next()).m();
        goto L8
    L10:
        m.l("GameVersion", "getTotalSize: %d", new Object[]{Long.valueOf(r3)});
        return r3;
    }

    @NotNull
    public final String H(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (J() == true) goto L6;
        m.d("GameVersion", "getVersion not init source, gid: %s", new Object[]{r4});
        return "";
    L6:
        g r5 = d.get(r4);
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5.p();
    }

    @NotNull
    public final String I(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (J() == true) goto L6;
        m.d("GameVersion", "getVersionName not init source, gid: %s", new Object[]{r4});
        return "";
    L6:
        g r5 = d.get(r4);
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5.n();
    }

    public final void L(boolean r5) {
        m.l("GameVersion", "init hadInit: %b, reset: %b", new Object[]{Boolean.valueOf(J()), Boolean.valueOf(r5)});
        if (r5 == false) goto L6;
        i = false;
    L6:
        if (J() == false) goto L8;
        return;
    L8:
        S();
    }

    public final boolean M(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (J() == true) goto L6;
        m.d("GameVersion", "isAlreadyDownload not init source, gid: %s", new Object[]{r4});
        return false;
    L6:
        g r5 = d.get(r4);
        if (r5 != null) goto L9;
    L11:
        return false;
    L9:
        if (r5.q() == false) goto L11;
        return true;
    }

    public final boolean N(@Nullable BasicGameInfo r11, boolean r12) {
        if (r11 != null) goto L5;
    L44:
        m.d("GameVersion", "isGameInfoValid info is null", new Object[0]);
        return false;
    L5:
        if (TextUtils.isEmpty(r11.getGid()) == true) goto L44;
        m.l("GameVersion", "isGameInfoValid gid: " + r11.gid, new Object[0]);
        if (J() == true) goto L11;
        m.d("GameVersion", "isGameInfoValid not init source", new Object[0]);
        return false;
    L11:
        g r2 = d.get(r11.getGid());
        if (r2 != null) goto L16;
        m.d("GameVersion", "isGameInfoValid storageVersionInfo is null", new Object[0]);
        return false;
    L16:
        if (r2.k() <= 0) goto L18;
        r2.A(0);
    L18:
        int r3 = p1.V(r2.p());
        int r4 = p1.V(r11.getModulerVer());
        boolean r5 = r11.isModuleGray();
        boolean r6 = r2.r();
        String r7 = r2.j();
        String r8 = r11.getModulerMd5();
        m.l("GameVersion", "isGameInfoValid storageVersion: " + r3 + ", infoVersion: " + r4 + ", isInfoGray: " + r5 + ", isStorageGray: " + r6 + ", storageMd5: " + r7 + ", infoMd5: " + r8, new Object[0]);
        if (p1.n(r7, r8) == false) goto L25;
        if (r3 == 0) goto L23;
        if (r3 == r4) goto L23;
        r11.setModulerVer(String.valueOf(r3));
    L23:
        return true;
    L25:
        if (RemoteGameDebugService.k.f(r11.gid) == false) goto L27;
        return false;
    L27:
        if (r6 == false) goto L35;
        if (r5 == false) goto L46;
        if (r4 == r3) goto L33;
        if (r12 == true) goto L32;
        return false;
    L32:
        if (P(r11) == true) goto L33;
        return false;
    L33:
        return true;
    L46:
        return false;
    L35:
        if (r3 == 0) goto L38;
        if (r4 >= r3) goto L38;
        r11.setModulerVer(String.valueOf(r3));
    L38:
        if (r4 <= r3) goto L42;
        if (r12 == true) goto L41;
        return false;
    L41:
        if (P(r11) == true) goto L42;
        return false;
    L42:
        return true;
    }

    public final boolean O(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (J() == true) goto L6;
        m.d("GameVersion", "isGrayGame not init source, gid: %s", new Object[]{r4});
        return false;
    L6:
        g r5 = d.get(r4);
        if (r5 != null) goto L9;
        return false;
    L9:
        return r5.r();
    }

    public final boolean P(@NotNull BasicGameInfo r10) {
        Intrinsics.checkNotNullParameter(r10, "gameInfo");
        g r0 = d.get(r10.getGid());
        if (r0 != null) goto L6;
        m.d("GameVersion", "isNonForceUpdate storage is null", new Object[0]);
        return false;
    L6:
        int r3 = p1.V(r0.p());
        int r4 = p1.V(r10.getModulerVer());
        boolean r1 = r0.r();
        boolean r5 = r10.isModuleGray();
        m.l("GameVersion", "isNonForceUpdate storageVersion: " + r3 + ", infoVersion: " + r4 + ", isStorageGray: " + r1 + ", isInfoGray: " + r5 + ", minCompatibleVer: " + r10.getMinCompatibleVer(), new Object[0]);
        if (r3 <= 0) goto L20;
        if (r5 != r1) goto L23;
        long r2 = r10.getMinCompatibleVer();
        if (0 <= r2) goto L13;
    L15:
        boolean r6 = false;
    L16:
        if (r6 == false) goto L21;
        if (r3 >= r4) goto L22;
        return true;
    L22:
        return false;
    L21:
        return false;
    L13:
        if (r2 > r3) goto L15;
        r6 = true;
        goto L16
    L23:
        return false;
    L20:
        return false;
    }

    public final void Q() {
        d.clear();
    }

    @NotNull
    public final String R(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (J() == true) goto L6;
        m.d("GameVersion", "md5 not init source, gid: %s", new Object[]{r4});
        return "";
    L6:
        g r5 = d.get(r4);
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5.j();
    }

    public final void U(@NotNull final GameInfoSource r4, @NotNull final List<? extends GameInfo> r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "list");
        if (r5.isEmpty() == false) goto L6;
        return;
    L6:
        if (J() == false) goto L8;
        W(r4, r5);
        return;
    L8:
        m.d("GameVersion", "setGameInfoList not init source: %s", new Object[]{r4});
        f.add(new f(r4, r5));
    }

    public final void X(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        g r5 = d.get(r4);
        if (r5 == null) goto L9;
        r5.y(System.currentTimeMillis());
        a0(this, 0, 1, null);
        return;
    }

    public final void Y(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "gameId");
        if (l.E() == false) goto L6;
        m.l("GameVersion", "updatePlayCount gameId: %s, count: %d", new Object[]{r5, Integer.valueOf(r6)});
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L8;
        return;
    L8:
        g r7 = d.get(r5);
        if (r7 == null) goto L12;
        r7.t(r6);
        a0(this, 0, 1, null);
        return;
    }

    public final void i(@NotNull BasicGameInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "info");
        String r2 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r2, "info.gid");
        String r3 = r9.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r3, "info.modulerVer");
        String r4 = r9.getModulerMd5();
        Intrinsics.checkNotNullExpressionValue(r4, "info.modulerMd5");
        boolean r5 = r9.isModuleGray();
        String r10 = r9.getModulerVerName();
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        j(r2, r3, r4, r5, true, r10);
    }

    public final void j(@NotNull final String r10, @NotNull final String r11, @NotNull final String r12, final boolean r13, final boolean r14, @NotNull final String r15) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        Intrinsics.checkNotNullParameter(r11, "version");
        Intrinsics.checkNotNullParameter(r12, "md5");
        Intrinsics.checkNotNullParameter(r15, "verName");
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return;
    L6:
        if (J() == false) goto L8;
        l(r10, r11, r12, r13, r14, r15);
        return;
    L8:
        m.d("GameVersion", "addGame not init gid: %s", new Object[]{r10});
        f.add(new com.yy.hiyo.game.framework.download.version.c(r10, r11, r12, r13, r14, r15));
    }

    public final void o() {
        if (J() == true) goto L6;
        m.d("GameVersion", "checkDeleteGame not init", new Object[0]);
        return;
    L6:
        ConcurrentHashMap<String, g> r4 = d;
        m.l("GameVersion", "checkDeleteGame size: %d", new Object[]{Integer.valueOf(r4.size())});
        final ArrayList r3 = new ArrayList();
        Collection<g> r5 = r4.values();
        Intrinsics.checkNotNullExpressionValue(r5, "mStorageGameInfos.values");
        Iterator<T> r6 = r5.iterator();
        boolean r7 = false;
    L8:
        if (r6.hasNext() == false) goto L22;
        g r8 = (g) r6.next();
        long r9 = System.currentTimeMillis() - r8.i();
        long r10 = System.currentTimeMillis() - r8.d();
        if (r9 > b) goto L12;
    L15:
        long r11 = c;
        if (r9 <= r11) goto L8;
        if (r10 <= r11) goto L8;
        if (r8.c() >= 3) goto L8;
        m.l("GameVersion", "checkDeleteGame 游戏总局数小于3局，且近7天没有玩过的游戏 gid: %s, total: %d", new Object[]{r8.f(), Integer.valueOf(r8.c())});
    L14:
        r3.add(r8.f());
        r7 = true;
        goto L8
    L12:
        if (r10 <= c) goto L15;
        m.l("GameVersion", "checkDeleteGame 近30天没有玩过该游戏 gid: %s", new Object[]{r8.f()});
        goto L14
    L22:
        u.y(new d(r3));
        if (r7 == false) goto L36;
        Z(8000);
        return;
    }

    public final void w() {
        if (J() == true) goto L6;
        m.d("GameVersion", "deleteAllGame not init", new Object[0]);
        return;
    L6:
        w1.B(new File(com.yy.hiyo.game.framework.download.j.e()));
        d.clear();
    }

    public final void x(@NotNull final String r4, final boolean r5, final boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return;
    L6:
        if (J() == false) goto L8;
        A(r4, r5, r6);
        return;
    L8:
        m.d("GameVersion", "deleteGame not init gid: %s, write: %b", new Object[]{r4, Boolean.valueOf(r5)});
        f.add(new e(r4, r5, r6));
    }
}
