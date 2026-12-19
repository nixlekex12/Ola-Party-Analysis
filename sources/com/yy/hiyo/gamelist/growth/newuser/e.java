package com.yy.hiyo.gamelist.growth.newuser;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.growth.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends l {

    @NotNull
    private final String a;

    @Nullable
    private final n b;

    @NotNull
    private final String c;

    @NotNull
    private final View d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private RoundImageView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private RecycleImageView i;

    @NotNull
    private ProgressBar j;

    @Nullable
    private GameInfo k;
    private boolean l;
    private boolean m;

    @NotNull
    private final Runnable n;

    @NotNull
    private final Runnable o;

    public e(@NotNull Context r7, @NotNull String r8, @Nullable n r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "mGameId");
        super(r7);
        this.a = r8;
        this.b = r9;
        this.c = "GameDownloadWindow";
        GameInfo r0 = null;
        View r10 = LayoutInflater.from(r7).inflate(R.layout.layout_new_user_game_download, null);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context).inflate(R.…user_game_download, null)");
        this.d = r10;
        com.yy.base.event.kvo.helper.a r11 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r11;
        Runnable r1 = new a(this);
        this.n = r1;
        Runnable r2 = new b(this);
        this.o = r2;
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setContent(r10, new RelativeLayout.LayoutParams(-1, -1));
        setCanKeyback(false);
        setCanHideOutside(false);
        r10.setOnClickListener(new c());
        View r4 = r10.findViewById(R.id.ivGameIcon);
        Intrinsics.checkNotNullExpressionValue(r4, "mContainer.findViewById(R.id.ivGameIcon)");
        this.g = (RoundImageView) r4;
        View r5 = r10.findViewById(R.id.pb_download);
        Intrinsics.checkNotNullExpressionValue(r5, "mContainer.findViewById(R.id.pb_download)");
        this.j = (ProgressBar) r5;
        View r6 = r10.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r6, "mContainer.findViewById(R.id.tv_text)");
        this.h = (YYTextView) r6;
        View r12 = r10.findViewById(R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(r12, "mContainer.findViewById(R.id.iv_close)");
        RecycleImageView r13 = (RecycleImageView) r12;
        this.i = r13;
        r13.setOnClickListener(new d(this));
        com.yy.hiyo.game.service.i r14 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r14 == null) goto L5;
        r0 = r14.getGameInfoByGid(r8);
    L5:
        this.k = r0;
        if (p1.E(r8) == true) goto L17;
        if (r0 == null) goto L17;
        if (p1.G(r0.getIconUrl()) == false) goto L12;
        String r15 = r0.getIconUrl();
    L13:
        com.yy.base.imageloader.g.Q(this.g, r15);
        IGameService r16 = (IGameService) ServiceManagerProxy.c().U(IGameService.class);
        boolean r17 = r16.ry(r0);
        this.m = r17;
        if (r17 == true) goto L16;
        this.l = true;
        r16.vK(r0);
        r16.Wf(r0, GameDownloadInfo.DownloadType.no_pause);
        r11.d(r0.downloadInfo);
        this.j.setVisibility(0);
        d0();
        return;
    L16:
        u.Y(r1);
        u.X(r1, 1000);
        u.Y(r2);
        u.X(r2, 1000);
        return;
    L12:
        r15 = r0.getImIconUrl();
    L17:
        u.Y(r1);
        u.X(r1, 300);
    }

    public static /* synthetic */ void U(View r0) {
        Y(r0);
    }

    public static /* synthetic */ void V(e r0) {
        b0(r0);
    }

    public static /* synthetic */ void W(e r0) {
        c0(r0);
    }

    public static /* synthetic */ void X(e r0, View r1) {
        Z(r0, r1);
    }

    private static final void Y(View r0) {
    }

    private static final void Z(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(true);
    }

    private static final void b0(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hide(true);
    }

    private static final void c0(e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        GameInfo r0 = r2.k;
        if (r0 == null) goto L8;
        n r1 = r2.b;
        if (r1 == null) goto L9;
        r1.onResult(r0.gid, r2.m);
        return;
    L9:
        return;
    }

    private final void d0() {
        GameInfo r0 = this.k;
        String r1 = null;
        if (r0 == null) goto L7;
        GameDownloadInfo r2 = r0.downloadInfo;
        if (r2 == null) goto L7;
        GameDownloadInfo.DownloadState r3 = r2.getState();
    L9:
        if (r3 != GameDownloadInfo.DownloadState.download_fail) goto L11;
        this.j.setProgressDrawable(x0.e(R.drawable.bg_download_game_progress_fail));
        this.h.setTextColor(com.yy.base.utils.i.e("#ff416d"));
        this.h.setTextSize(2, 12.0f);
        this.h.setText(x0.k(R.string.download_game_fail));
        u.Y(this.n);
        u.X(this.n, 2000);
        return;
    L11:
        this.j.setProgressDrawable(x0.e(R.drawable.bg_download_game_progress_success));
        this.h.setTextColor(x0.b(R.color.white));
        this.h.setTextSize(2, 16.0f);
        YYTextView r4 = this.h;
        GameInfo r5 = this.k;
        if (r5 == null) goto L14;
        r1 = r5.getGname();
    L14:
        r4.setText(r1);
        return;
    L7:
        r3 = null;
        goto L9
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadState(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r8 = (GameDownloadInfo) r7;
        m.l(this.c, "onDownloadState state:" + r8.getState() + ", gid:" + r8.gameId + ", pause:" + r8.isPause(), new Object[0]);
        if (r8.getState() != GameDownloadInfo.DownloadState.download_fail) goto L6;
        d0();
        this.m = false;
    L8:
        u.Y(this.o);
        u.X(this.o, 500);
        return;
    L6:
        if (r8.getState() != GameDownloadInfo.DownloadState.download_finish) goto L8;
        this.j.setVisibility(8);
        this.m = true;
        u.Y(this.n);
        u.X(this.n, 500);
        goto L8
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.f.a();
        u.Y(this.n);
        u.Y(this.o);
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onProgress(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r6 = (GameDownloadInfo) r5;
        this.j.setMax((int) r6.getTotalBytes());
        this.j.setProgress((int) r6.getProgress());
    }
}
