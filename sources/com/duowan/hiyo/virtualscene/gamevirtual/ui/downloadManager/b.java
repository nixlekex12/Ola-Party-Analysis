package com.duowan.hiyo.virtualscene.gamevirtual.ui.downloadManager;

import com.live.party.R;
import com.yy.appbase.http.PreDownLoadUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final a t = null;

    @Nullable
    private String a;

    @Nullable
    private YYProgressBar b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private Boolean e;
    private int f;

    @NotNull
    private final Map<String, Long> g;

    @NotNull
    private final Map<String, Long> h;

    @NotNull
    private final com.duowan.hiyo.virtualscene.gamevirtual.ui.brief.b i;
    private long j;
    private boolean k;
    private boolean l;
    private long m;
    private long n;
    private long o;
    private long p;
    private float q;
    private int r;
    private boolean s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        t = new a(null);
    }

    public b() {
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new com.duowan.hiyo.virtualscene.gamevirtual.ui.brief.b();
        this.r = 10;
    }

    public static /* synthetic */ void a(b r0, GameInfo r1, Long r2) {
        m(r0, r1, r2);
    }

    private final void c(GameDownloadInfo r2) {
        com.yy.base.event.kvo.a.a(r2, this, "onUpdateProgress");
    }

    private final boolean d() {
        Boolean r2 = this.e;
        if (r2 == null) goto L6;
        Intrinsics.e(r2);
        return r2.booleanValue();
    L6:
        this.f = 0;
        GameInfo r3 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(this.a);
        if (r3 != null) goto L9;
        return true;
    L9:
        this.e = Boolean.FALSE;
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r3) == true) goto L12;
        m.l("GameDownloadViewManager", "need download " + r3.gid, new Object[0]);
        this.f = this.f + 1;
        l(r3);
        this.e = Boolean.TRUE;
    L12:
        List<String> r4 = r3.getComDependGids();
        if (r4 == null) goto L22;
        Iterator<T> r5 = r4.iterator();
    L16:
        if (r5.hasNext() == false) goto L22;
        GameInfo r6 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithTypeOrAll((String) r5.next(), GameInfoSource.THREE_D);
        if (r6 == null) goto L16;
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r6) == true) goto L16;
        m.l("GameDownloadViewManager", "need download " + r6.gid, new Object[0]);
        this.f = this.f + 1;
        l(r6);
        this.e = Boolean.TRUE;
    L22:
        Boolean r0 = this.e;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    private final long f() {
        this.j = 0;
        Iterator<Map.Entry<String, Long>> r2 = this.h.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<String, Long> r3 = r2.next();
        if (r3.getValue().longValue() == 0) goto L4;
        this.j += r3.getValue().longValue();
        goto L4
    L9:
        return this.j;
    }

    private final Long g() {
        if (this.f != 0) goto L6;
        return null;
    L6:
        if (this.g.size() != this.f) goto L13;
        long r0 = 0;
        Iterator<Map.Entry<String, Long>> r2 = this.g.entrySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L12;
        r0 = r0 + r2.next().getValue().longValue();
        goto L9
    L12:
        return Long.valueOf(r0);
    L13:
        return null;
    }

    private final int h(GameInfo r8) {
        float r0 = 0.0f;
        if (r8 == null) goto L17;
        Long r1 = this.h.get(r8.gid);
        Long r9 = this.g.get(r8.gid);
        if (r1 == null) goto L17;
        if (r1.longValue() == 0) goto L17;
        if (r9 == null) goto L17;
        if (r9.longValue() == 0) goto L17;
        if (r1.longValue() > r9.longValue()) goto L17;
        if (this.f == 0) goto L17;
        r0 = (((float) (r1.longValue() / r9.longValue())) * 80) / this.f;
    L17:
        return (int) r0;
    }

    private final int i(GameInfo r5) {
        if (r5 == null) goto L13;
        int r1 = h(r5) + 0;
        List<String> r6 = r5.getComDependGids();
        if (r6 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue(r6, "comDependGids");
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L11;
        String r0 = (String) r7.next();
        r1 = r1 + h(((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithTypeOrAll(r0, GameInfoSource.THREE_D));
    L11:
        return r1;
    L13:
        return 0;
    }

    private final void l(final GameInfo r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (this.g.containsKey(r6.gid) == true) goto L6;
    L9:
        String r0 = r6.getModulerUrl();
        if (r0 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r0, "modulerUrl");
        PreDownLoadUtils.INSTANCE.getRequestContentLength(r0, new com.duowan.hiyo.virtualscene.gamevirtual.ui.downloadManager.a(this, r6));
        return;
    L15:
        return;
    L6:
        if (this.g.get(r6.gid) == null) goto L9;
        Long r1 = this.g.get(r6.gid);
        Intrinsics.e(r1);
        if (r1.longValue() <= 0) goto L9;
    }

    private static final void m(b r1, GameInfo r2, Long r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Map<String, Long> r4 = r1.g;
        String r5 = r2.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "gameInfo.gid");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.put(r5, r3);
    }

    private final void n(String r4, long r5, long r7) {
        if (r5 == 0) goto L6;
        Long r6 = Long.valueOf(r5);
        this.h.put(r4, r6);
    L6:
        if (r7 != 0) goto L8;
        return;
    L8:
        if (this.g.get(r4) != null) goto L12;
        Long r8 = Long.valueOf(r7);
        this.g.put(r4, r8);
        return;
    }

    private final void o(GameInfo r8) {
        if (r8 == null) goto L10;
        GameDownloadInfo r0 = r8.downloadInfo;
        if (r0 == null) goto L11;
        String r2 = r0.gameId;
        Intrinsics.checkNotNullExpressionValue(r2, "this.gameId");
        n(r2, r0.getProgress(), r0.getTotalBytes());
        if (r0.getProgress() >= r0.getTotalBytes()) goto L8;
        this.k = true;
    L8:
        m.l("GameDownloadViewManager", r0.gameId + ' ' + r8.hashCode() + " process: " + r0.getProgress() + " total:" + r0.getTotalBytes(), new Object[0]);
        return;
    L11:
        return;
    }

    private final void p() {
        Long r0 = g();
        if (this.g.size() != this.f) goto L36;
        if (r0 == null) goto L36;
        if (r0.longValue() == 0) goto L36;
        this.n = System.currentTimeMillis() - this.m;
        long r1 = f();
        long r6 = r1 - this.o;
        this.p = r6;
        long r8 = this.n;
        if (r8 > 0) goto L10;
    L33:
        YYTextView r2 = this.c;
        if (r2 == null) goto L45;
    L39:
        String r3 = x0.k(R.string.tips_downloading_resource_no_total);
    L40:
        r2.setText(r3);
        return;
    L45:
        return;
    L10:
        if (r6 <= 0) goto L33;
        float r4 = ((r6 / r8) / 1024.0f) * 1000.0f;
        this.q = r4;
        int r9 = 60;
        if (r4 <= 0.0f) goto L14;
        int r5 = (int) (((r0.longValue() - r1) / 1024.0f) / this.q);
    L16:
        if (this.s == true) goto L29;
        if (r5 == 0) goto L19;
    L21:
        YYTextView r7 = this.c;
        if (r7 == null) goto L43;
        Object[] r10 = new Object[3];
        if (r5 > 60) goto L28;
        r9 = r5;
    L28:
        r10[0] = Integer.valueOf(r9);
        r10[1] = Double.valueOf(r1 / 1048576.0d);
        r10[2] = Double.valueOf(r0.longValue() / 1048576.0d);
        r7.setText(x0.l(R.string.tips_downloading_resource_have_total, r10));
        return;
    L43:
        return;
    L19:
        if (r1 == 0) goto L21;
    L29:
        this.s = true;
        r2 = this.c;
        if (r2 == null) goto L44;
        r3 = x0.l(R.string.tips_download_completed_loading, new Object[]{Integer.valueOf(this.r)});
        goto L40
    L44:
        return;
    L14:
        r5 = 60;
    L36:
        r2 = this.c;
        if (r2 != null) goto L39;
    }

    private final void r() {
        GameInfo r1 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(this.a);
        o(r1);
        if (r1 == null) goto L11;
        List<String> r2 = r1.getComDependGids();
        if (r2 == null) goto L11;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        String r4 = (String) r3.next();
        o(((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithTypeOrAll(r4, GameInfoSource.THREE_D));
    L11:
        if (this.k == true) goto L13;
        return;
    L13:
        if (this.l == true) goto L15;
        this.l = true;
        this.m = System.currentTimeMillis();
        this.o = f();
    L15:
        int r0 = i(r1);
        YYProgressBar r5 = this.b;
        if (r5 == null) goto L19;
        r5.setProgress(r0);
    L19:
        p();
    }

    public final void b() {
        m.l("GameDownloadViewManager", "bindGame", new Object[0]);
        this.k = false;
        p();
        GameInfo r1 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(this.a);
        if (r1 == null) goto L5;
        this.i.i(r1);
        GameDownloadInfo r2 = r1.downloadInfo;
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.downloadInfo");
        c(r2);
    L5:
        this.i.k(this.d);
        List<String> r3 = r1.getComDependGids();
        if (r3 == null) goto L13;
        Iterator<T> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L19;
        String r5 = (String) r4.next();
        GameInfo r6 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithTypeOrAll(r5, GameInfoSource.THREE_D);
        if (r6 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r6, "comGameInfo");
        GameDownloadInfo r7 = r6.downloadInfo;
        Intrinsics.checkNotNullExpressionValue(r7, "comGameInfo.downloadInfo");
        c(r7);
        goto L9
    L19:
        return;
    }

    public final void e() {
        m.l("GameDownloadViewManager", "destroyManager", new Object[0]);
        this.i.h();
        this.k = false;
        this.l = false;
        this.m = 0;
        this.o = 0;
    }

    public final void j(@Nullable String r4, @NotNull YYProgressBar r5, @NotNull YYTextView r6, @NotNull YYTextView r7) {
        Intrinsics.checkNotNullParameter(r5, "progressBar");
        Intrinsics.checkNotNullParameter(r6, "tipView");
        Intrinsics.checkNotNullParameter(r7, "briefView");
        m.l("GameDownloadViewManager", "initManager", new Object[0]);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        d();
    }

    public final boolean k() {
        return d();
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onUpdateProgress(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        r();
    }

    public final void q(int r1) {
        this.r = r1;
    }
}
