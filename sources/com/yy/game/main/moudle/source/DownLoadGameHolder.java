package com.yy.game.main.moudle.source;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.http.PreDownLoadUtils;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.image.RoundImageView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DownLoadGameHolder extends RecyclerView.a0 {

    @NotNull
    public static final a y = null;

    @Nullable
    private final p b;

    @NotNull
    private final String c;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final TextView f;

    @NotNull
    private final TextView g;

    @NotNull
    private final TextView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final TextView l;

    @NotNull
    private final YYProgressBar m;

    @NotNull
    private final YYTextView n;
    private boolean o;
    private long p;
    private long q;
    private long r;
    private long s;
    private float t;

    @Nullable
    private String u;

    @NotNull
    private final com.yy.base.event.kvo.helper.a v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            r0[GameDownloadInfo.DownloadState.download_not.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[GameDownloadInfo.DownloadState.download_fail.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[GameDownloadInfo.DownloadState.download_pause.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ DownLoadGameHolder b;

        public c(com.yy.base.event.kvo.b r1, DownLoadGameHolder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameDownloadInfo.DownloadState r0 = (GameDownloadInfo.DownloadState) this.a.o();
            com.yy.base.logger.m.l("DownLoadGameHolder", "onUpdateDownState gid:" + DownLoadGameHolder.E(this.b) + " gameState:" + r0, new Object[0]);
            if (r0 != null) goto L5;
            int r1 = -1;
        L7:
            if (r1 != 1) goto L9;
            DownLoadGameHolder.C(this.b).setVisibility(0);
            DownLoadGameHolder.B(this.b).setVisibility(0);
            DownLoadGameHolder.D(this.b).setVisibility(8);
            DownLoadGameHolder.y(this.b).setVisibility(8);
            DownLoadGameHolder.z(this.b).setVisibility(8);
            DownLoadGameHolder.A(this.b).setVisibility(0);
            DownLoadGameHolder.v(this.b).setVisibility(8);
            DownLoadGameHolder.F(this.b).setVisibility(8);
        L25:
            DownLoadGameHolder.w(this.b).setVisibility(8);
            return;
        L9:
            if (r1 != 2) goto L11;
            p r2 = this.b.O();
            if (r2 == null) goto L29;
            r2.a(DownLoadGameHolder.E(this.b));
            return;
        L29:
            return;
        L11:
            if (r1 != 3) goto L13;
            com.yy.base.logger.m.l("DownLoadGameHolder", "gid:" + DownLoadGameHolder.E(this.b) + " download_fail", new Object[0]);
            return;
        L13:
            if (r1 == 4) goto L18;
            DownLoadGameHolder.C(this.b).setVisibility(8);
            DownLoadGameHolder.B(this.b).setVisibility(8);
            DownLoadGameHolder.D(this.b).setVisibility(0);
            DownLoadGameHolder.y(this.b).setVisibility(0);
            DownLoadGameHolder.z(this.b).setVisibility(0);
            DownLoadGameHolder.A(this.b).setVisibility(8);
            DownLoadGameHolder.v(this.b).setVisibility(0);
            if (DownLoadGameHolder.G(this.b) == true) goto L19;
            DownLoadGameHolder.F(this.b).setVisibility(0);
        L19:
            DownLoadGameHolder.F(this.b).setVisibility(8);
            DownLoadGameHolder.w(this.b).setVisibility(0);
            return;
        L18:
            DownLoadGameHolder.C(this.b).setVisibility(8);
            DownLoadGameHolder.B(this.b).setVisibility(8);
            DownLoadGameHolder.D(this.b).setVisibility(0);
            DownLoadGameHolder.y(this.b).setVisibility(0);
            DownLoadGameHolder.z(this.b).setVisibility(0);
            DownLoadGameHolder.A(this.b).setVisibility(8);
            DownLoadGameHolder.v(this.b).setVisibility(0);
            goto L19
        L5:
            r1 = b.a[r0.ordinal()];
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ DownLoadGameHolder a;

        public d(DownLoadGameHolder r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DownLoadGameHolder.J(this.a);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ DownLoadGameHolder a;

        public e(DownLoadGameHolder r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DownLoadGameHolder.J(this.a);
        }
    }

    public static final class f implements x {
        final /* synthetic */ DownLoadGameHolder a;
        final /* synthetic */ GameInfo b;

        f(DownLoadGameHolder r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            DownLoadGameHolder.H(this.a, false);
            IGameService r0 = this.a.N();
            if (r0 == null) goto L5;
            r0.JB(this.b);
        L5:
            this.b.downloadInfo.setState(GameDownloadInfo.DownloadState.download_not);
            com.yy.game.main.moudle.source.c.a.c(this.b.gid, true);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            DownLoadGameHolder.H(this.a, false);
            this.b.downloadInfo.setState(GameDownloadInfo.DownloadState.downloading);
            IGameService r0 = this.a.N();
            if (r0 == null) goto L5;
            r0.Wf(this.b, GameDownloadInfo.DownloadType.no_pause);
        L5:
            com.yy.game.main.moudle.source.c.a.c(this.b.gid, false);
        }
    }

    static {
        y = new a(null);
    }

    public DownLoadGameHolder(@Nullable p r2, @NotNull View r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "source");
        super(r3);
        this.b = r2;
        this.c = r4;
        View r5 = r3.findViewById(R.id.game_icon);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.game_icon)");
        this.d = (RoundImageView) r5;
        View r6 = r3.findViewById(R.id.game_name);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.game_name)");
        this.f = (TextView) r6;
        View r7 = r3.findViewById(R.id.game_name_temp);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.game_name_temp)");
        this.g = (TextView) r7;
        View r8 = r3.findViewById(R.id.source_des);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.source_des)");
        this.h = (TextView) r8;
        View r9 = r3.findViewById(R.id.cancelDownLoadBt);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.cancelDownLoadBt)");
        this.i = (RecycleImageView) r9;
        View r10 = r3.findViewById(R.id.pauseBt);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.pauseBt)");
        this.j = (RecycleImageView) r10;
        View r11 = r3.findViewById(R.id.continueBt);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.continueBt)");
        this.k = (RecycleImageView) r11;
        View r12 = r3.findViewById(R.id.downloadDes);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.downloadDes)");
        this.l = (TextView) r12;
        View r13 = r3.findViewById(R.id.downloadPb);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.downloadPb)");
        YYProgressBar r14 = (YYProgressBar) r13;
        this.m = r14;
        View r15 = r3.findViewById(R.id.downLoadTvBt);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.downLoadTvBt)");
        this.n = (YYTextView) r15;
        this.v = new com.yy.base.event.kvo.helper.a(this);
        this.w = kotlin.k.b(DownLoadGameHolder$gameService$2.INSTANCE);
        this.x = kotlin.k.b(DownLoadGameHolder$gameInfoService$2.INSTANCE);
        r14.setMax(100);
        P();
        initView();
    }

    public static final /* synthetic */ YYTextView A(DownLoadGameHolder r0) {
        return r0.n;
    }

    public static final /* synthetic */ TextView B(DownLoadGameHolder r0) {
        return r0.h;
    }

    public static final /* synthetic */ TextView C(DownLoadGameHolder r0) {
        return r0.f;
    }

    public static final /* synthetic */ TextView D(DownLoadGameHolder r0) {
        return r0.g;
    }

    public static final /* synthetic */ String E(DownLoadGameHolder r0) {
        return r0.u;
    }

    public static final /* synthetic */ RecycleImageView F(DownLoadGameHolder r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean G(DownLoadGameHolder r0) {
        return r0.o;
    }

    public static final /* synthetic */ void H(DownLoadGameHolder r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void I(DownLoadGameHolder r0, GameInfo r1) {
        r0.Q(r1);
    }

    public static final /* synthetic */ void J(DownLoadGameHolder r0) {
        r0.U();
    }

    private final void K(GameInfo r3) {
        this.p = System.currentTimeMillis();
        GameDownloadInfo r0 = r3.downloadInfo;
        if (r0 == null) goto L5;
        long r1 = r0.getProgress();
    L6:
        this.r = r1;
        IGameService r2 = N();
        if (r2 == null) goto L10;
        r2.Wf(r3, GameDownloadInfo.DownloadType.no_pause);
        return;
    L10:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private final GameInfo L() {
        com.yy.hiyo.game.service.i r0 = M();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getGameInfoByGid(this.u);
    }

    private final void P() {
        com.yy.weight.extensions.k.k(this.n, 0, new DownLoadGameHolder$initDownloadBt$1(this), 1, null);
        com.yy.weight.extensions.k.k(this.i, 0, new DownLoadGameHolder$initDownloadBt$2(this), 1, null);
        com.yy.weight.extensions.k.k(this.j, 0, new DownLoadGameHolder$initDownloadBt$3(this), 1, null);
        com.yy.weight.extensions.k.k(this.k, 0, new DownLoadGameHolder$initDownloadBt$4(this), 1, null);
    }

    private final void Q(GameInfo r4) {
        e0 r0 = new e0();
        String r1 = x0.k(R.string.tips_confirm_cancel_dialog_content);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…rm_cancel_dialog_content)");
        r0.q(r1);
        String r2 = x0.k(R.string.tips_confirm_cancel_dialog_confirm);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_…rm_cancel_dialog_confirm)");
        r0.s(r2);
        String r3 = x0.k(R.string.tips_confirm_cancel_dialog_cancel);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_…irm_cancel_dialog_cancel)");
        r0.o(r3);
        r0.n(new f(this, r4));
        new com.yy.framework.core.ui.dialog.frame.h(this.itemView.getContext()).x(r0);
    }

    private static final void S(DownLoadGameHolder r2, Long r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.V(r3.longValue());
    }

    private static final void T(GameInfo r1, DownLoadGameHolder r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L6;
        r2.K(r1);
        return;
    }

    private final void U() {
        GameInfo r0 = L();
        if (r0 == null) goto L32;
        long r2 = r0.downloadInfo.getProgress();     // Catch: Exception -> L27
        long r4 = r0.downloadInfo.getTotalBytes();     // Catch: Exception -> L27
        if (r4 != 0) goto L7;
    L24:
        Number r1 = Float.valueOf(0.0f);     // Catch: Exception -> L27
    L25:
        this.m.setProgress((int) (r1.floatValue() * 100));     // Catch: Exception -> L27
        return;
    L7:
        if (r2 > r4) goto L24;
        long r8 = System.currentTimeMillis() - this.p;     // Catch: Exception -> L27
        this.q = r8;     // Catch: Exception -> L27
        long r10 = r2 - this.r;     // Catch: Exception -> L27
        this.s = r10;     // Catch: Exception -> L27
        if (r8 <= 0) goto L15;
        if (r10 <= 0) goto L15;
        this.t = ((r10 / r8) / 1024.0f) * 1000.0f;     // Catch: Exception -> L27
    L15:
        if (this.t != 0.0f) goto L17;
        boolean r3 = true;
    L19:
        if (r3 == true) goto L22;
        TextView r5 = this.l;     // Catch: Exception -> L27
        d0 r12 = d0.a;     // Catch: Exception -> L27
        String r7 = String.format("%.2fMB / %.2fMB (%.2fkb/s)", Arrays.copyOf(new Object[]{Double.valueOf(r2 / 1048576.0d), Double.valueOf(r4 / 1048576.0d), Float.valueOf(this.t)}, 3));     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");     // Catch: Exception -> L27
    L21:
        r5.setText(r7);     // Catch: Exception -> L27
        r1 = Double.valueOf(r2 / r4);     // Catch: Exception -> L27
        goto L25
    L22:
        r5 = this.l;     // Catch: Exception -> L27
        d0 r9 = d0.a;     // Catch: Exception -> L27
        r7 = String.format("%.2fMB / %.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(r2 / 1048576.0d), Double.valueOf(r4 / 1048576.0d)}, 2));     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");     // Catch: Exception -> L27
        goto L21
    L17:
        r3 = false;
    L27:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private final void V(double r7) {
        if (r7 != 0.0d) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        this.h.setText(x0.k(R.string.title_source_unknow_file_size));
        return;
    L8:
        this.h.setText(x0.l(R.string.title_source_size, new Object[]{Double.valueOf(r7 / 1048576.0d)}));
        return;
    L5:
        r2 = false;
        goto L6
    }

    private final void initView() {
        if (com.yy.base.utils.e0.f() == false) goto L5;
        TextView r0 = this.f;
        int r1 = 19;
    L6:
        r0.setGravity(r1);
        this.g.setGravity(r1);
        this.h.setGravity(r1);
        this.l.setGravity(r1);
        return;
    L5:
        r0 = this.f;
        r1 = 21;
        goto L6
    }

    public static /* synthetic */ void s(DownLoadGameHolder r0, Long r1) {
        S(r0, r1);
    }

    public static /* synthetic */ void t(GameInfo r0, DownLoadGameHolder r1) {
        T(r0, r1);
    }

    public static final /* synthetic */ void u(DownLoadGameHolder r0, GameInfo r1) {
        r0.K(r1);
    }

    public static final /* synthetic */ RecycleImageView v(DownLoadGameHolder r0) {
        return r0.i;
    }

    public static final /* synthetic */ RecycleImageView w(DownLoadGameHolder r0) {
        return r0.k;
    }

    public static final /* synthetic */ GameInfo x(DownLoadGameHolder r0) {
        return r0.L();
    }

    public static final /* synthetic */ TextView y(DownLoadGameHolder r0) {
        return r0.l;
    }

    public static final /* synthetic */ YYProgressBar z(DownLoadGameHolder r0) {
        return r0.m;
    }

    @Nullable
    public final com.yy.hiyo.game.service.i M() {
        return (com.yy.hiyo.game.service.i) this.x.getValue();
    }

    @Nullable
    public final IGameService N() {
        return (IGameService) this.w.getValue();
    }

    @Nullable
    public final p O() {
        return this.b;
    }

    public final void R(@NotNull com.yy.game.main.moudle.gameinfo.data.a r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        com.yy.hiyo.game.service.i r0 = M();
        String r1 = null;
        if (r0 == null) goto L5;
        final GameInfo r2 = r0.getGameInfoByGid(r7.b());
    L6:
        if (r2 == null) goto L10;
        String r3 = r2.getModulerUrl();
        if (r3 == null) goto L10;
        PreDownLoadUtils.INSTANCE.getRequestContentLength(r3, new com.yy.game.main.moudle.source.a(this));
    L10:
        com.yy.base.event.kvo.helper.a r4 = this.v;
        if (r2 == null) goto L13;
        GameDownloadInfo r5 = r2.downloadInfo;
    L14:
        r4.d(r5);
        if (this.u != null) goto L23;
        this.u = r7.b();
        GameInfo r6 = L();
        if (r6 != null) goto L19;
    L24:
        RoundImageView r8 = this.d;
        if (r2 == null) goto L27;
        String r9 = r2.getIconUrl();
    L28:
        com.yy.base.imageloader.g.Q(r8, r9);
        TextView r10 = this.f;
        if (r2 == null) goto L31;
        String r11 = r2.getGname();
    L32:
        r10.setText(r11);
        TextView r12 = this.g;
        if (r2 == null) goto L35;
        r1 = r2.getGname();
    L35:
        r12.setText(r1);
        if (r7.a() == false) goto L39;
        com.yy.base.logger.m.l("DownLoadGameHolder", "自动下载", new Object[0]);
        u.X(new com.yy.game.main.moudle.source.b(r2, this), 500);
        return;
    L39:
        return;
    L31:
        r11 = null;
        goto L32
    L27:
        r9 = null;
        goto L28
    L19:
        if (r6.downloadInfo.isDownloading() == false) goto L21;
        String r13 = "1";
    L22:
        com.yy.game.main.moudle.source.c.a.e(r6.gid, r13, this.c);
        goto L24
    L21:
        r13 = "0";
        goto L22
    L23:
        this.u = r7.b();
        goto L24
    L13:
        r5 = null;
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class)
    public final void onUpdateDownState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        u.X(new c(r4, this), 0);
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class)
    public final void onUpdateProgress(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        u.X(new d(this), 0);
    }

    @KvoMethodAnnotation(name = "totalBytes", sourceClass = GameDownloadInfo.class)
    public final void onUpdateTotal(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        u.X(new e(this), 0);
    }
}
