package com.yy.hiyo.gamelist.home.videogame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.databinding.p;
import com.yy.hiyo.gamelist.home.adapter.item.videogame.VideoGameItemData;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    private static final a i = null;

    @NotNull
    private final VideoGameDownloadWindow d;

    @NotNull
    private final VideoGameItemData f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final p h;

    private static final class a {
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
            r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L25:
            r0[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L39:
            r0[GameDownloadInfo.DownloadState.wait_in_line.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L29:
            r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L31:
            r0[GameDownloadInfo.DownloadState.download_fail.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L23:
            r0[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L33:
            r0[GameDownloadInfo.DownloadState.download_not.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L35:
            r0[GameDownloadInfo.DownloadState.download_pause.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L27:
            r0[GameDownloadInfo.DownloadState.download_complete.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L12:
            a = r0;
        }
    }

    static {
        i = new a(null);
    }

    public d(@NotNull Context r5, @NotNull VideoGameDownloadWindow r6, @NotNull VideoGameItemData r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "mWindow");
        Intrinsics.checkNotNullParameter(r7, "videoGameData");
        super(r5);
        this.d = r6;
        this.f = r7;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        p r10 = p.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Hom…loadPageBinding::inflate)");
        this.h = r10;
        r10.b.setData(this.f);
        r10.k.setData(this.f);
        i r11 = (i) ServiceManagerProxy.getService(i.class);
        if (r11 == null) goto L12;
        GameInfo r12 = r11.getGameInfoByGid(this.f.getGid());
        if (r12 == null) goto L12;
        this.g.d(r12.downloadInfo);
    L12:
        r10.g.setLoadingColor(com.yy.base.utils.i.c(this.f.bgColor));
        g.Q(r10.g, this.f.getGameCover());
        r10.i.setText(this.f.title);
        r10.h.setText(this.f.desc);
        r10.j.setText(x0.l(R.string.home_video_game_play_num, new Object[]{Integer.valueOf(this.f.player)}));
        r10.c.setOnClickListener(new com.yy.hiyo.gamelist.home.videogame.b(this));
        r10.d.setOnClickListener(new c(this));
        if (com.yy.base.utils.network.g.N(r5) == true) goto L18;
        w3();
        return;
    L18:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = p.b(r13, this);
        goto L7
    }

    public static /* synthetic */ void r3(d r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.wc();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_back_click").p("gid", r2.f.getGid()));
    }

    private static final void u3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.uc(r0.f);
    }

    private final void v3() {
        YYImageView r0 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvBtnRetry");
        k.E(r0);
        YYImageView r1 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvDownloadShadow");
        k.E(r1);
        NewGameDownloadingLayout r2 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mDownloadLayout");
        k.E(r2);
        i r3 = (i) ServiceManagerProxy.getService(i.class);
        if (r3 == null) goto L8;
        GameInfo r4 = r3.getGameInfoByGid(this.f.getGid());
        if (r4 == null) goto L9;
        this.d.xc(r4);
        return;
    L9:
        return;
    }

    private final void w3() {
        NewGameDownloadingLayout r0 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mDownloadLayout");
        k.E(r0);
        YYImageView r1 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvDownloadShadow");
        k.Y(r1);
        YYImageView r2 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mIvBtnRetry");
        k.Y(r2);
        ToastUtils.l(getContext(), R.string.video_game_download_failed_toast);
    }

    private final void y3() {
        YYImageView r0 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvBtnRetry");
        k.E(r0);
        YYImageView r1 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvDownloadShadow");
        k.Y(r1);
        NewGameDownloadingLayout r2 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mDownloadLayout");
        k.Y(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.a();
    }

    public final void onHidden() {
        this.h.k.H3();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onStateChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<GameDownloadInfo>()");
        GameDownloadInfo.DownloadState r4 = ((GameDownloadInfo) r3).getState();
        if (r4 != null) goto L5;
        int r5 = -1;
    L6:
        switch(r5) {
            case 1: goto L10;
            case 2: goto L10;
            case 3: goto L10;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L12;
            case 8: goto L12;
            case 9: goto L12;
            default: goto L7;
        };
    L7:
        YYImageView r6 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mIvBtnRetry");
        k.E(r6);
        YYImageView r7 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mIvDownloadShadow");
        k.E(r7);
        NewGameDownloadingLayout r8 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mDownloadLayout");
        k.E(r8);
        return;
    L8:
        v3();
        return;
    L9:
        w3();
        return;
    L10:
        y3();
        return;
    L12:
        return;
    L5:
        r5 = b.a[r4.ordinal()];
        goto L6
    }

    public final void z3() {
        this.h.k.J3();
    }
}
