package com.yy.hiyo.gamelist.home.ui.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.DrawableRes;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.gamelist.databinding.m;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewGameDownloadingLayout extends YYConstraintLayout {

    @NotNull
    public static final a q = null;

    @Nullable
    private GameInfo d;

    @Nullable
    private AGameItemData f;

    @Nullable
    private Function1<? super GameDownloadInfo.DownloadState, Unit> g;
    private boolean h;

    @NotNull
    private final m i;

    @Nullable
    private Integer j;

    @Nullable
    private Integer k;

    @Nullable
    private Integer l;

    @Nullable
    private Integer m;

    @Nullable
    private Integer n;

    @Nullable
    private Drawable o;

    @NotNull
    private final com.yy.base.event.kvo.helper.a p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements u {
        final /* synthetic */ NewGameDownloadingLayout a;
        final /* synthetic */ com.yy.hiyo.game.service.i b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ NewGameDownloadingLayout a;
            final /* synthetic */ GameInfo b;
            final /* synthetic */ com.yy.hiyo.game.service.i c;
            final /* synthetic */ b d;

            public a(NewGameDownloadingLayout r1, GameInfo r2, com.yy.hiyo.game.service.i r3, b r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                NewGameDownloadingLayout.t3(this.a, this.b);
                this.c.removeGameInfoListener(this.d);
            }
        }

        b(NewGameDownloadingLayout r1, com.yy.hiyo.game.service.i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(@Nullable GameInfoSource r5, @Nullable List<GameInfo> r6) {
            GameInfo r7 = null;
            Object r8 = null;
            if (r6 == null) goto L15;
            NewGameDownloadingLayout r0 = this.a;
            Iterator<T> r9 = r6.iterator();
        L6:
            if (r9.hasNext() == false) goto L14;
            Object r1 = r9.next();
            String r2 = ((GameInfo) r1).gid;
            AGameItemData r3 = NewGameDownloadingLayout.s3(r0);
            if (r3 == null) goto L10;
            String r4 = r3.itemId;
        L12:
            if (Intrinsics.c(r2, r4) == false) goto L6;
            r8 = r1;
            goto L14
        L10:
            r4 = null;
        L14:
            r7 = (GameInfo) r8;
        L15:
            if (r7 == null) goto L21;
            com.yy.base.taskexecutor.u.X(new a(this.a, r7, this.b, this), 0);
            return;
        }
    }

    static {
        q = new a(null);
    }

    public NewGameDownloadingLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public NewGameDownloadingLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewGameDownloadingLayout(@Nullable Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        m r8 = m.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Hom…ngLayoutBinding::inflate)");
        this.i = r8;
        this.p = new com.yy.base.event.kvo.helper.a(this);
        if (r4 == null) goto L10;
        TypedArray r9 = r4.obtainStyledAttributes(r5, new int[]{R.attr.textStyle, R.attr.progressDrawable, com.live.party.R.attr.loadingTextColor, com.live.party.R.attr.loadingTextSize, com.live.party.R.attr.progressbarHeight, com.live.party.R.attr.progressbarWidth, com.live.party.R.attr.showProgress});
    L12:
        if (r9 == null) goto L17;
        setProgressbarWidth(Integer.valueOf((int) r9.getDimension(5, CommonExtensionsKt.d(47).floatValue())));
        setProgressbarHeight(Integer.valueOf((int) r9.getDimension(4, 0.0f)));
        setLoadingTextSize(Integer.valueOf((int) r9.getDimension(3, CommonExtensionsKt.x(10).floatValue())));
        setLoadingTextColor(Integer.valueOf(r9.getColor(2, -16126)));
        Drawable r10 = r9.getDrawable(1);
        if (r10 == null) goto L16;
        setProgressDrawable(r10);
    L16:
        setTextStyle(Integer.valueOf(r9.getInt(0, 0)));
        this.h = r9.getBoolean(6, false);
        r9.recycle();
    L17:
        y3(10);
        return;
    L10:
        r9 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = m.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void r3(NewGameDownloadingLayout r0, com.yy.hiyo.game.service.i r1) {
        w3(r0, r1);
    }

    public static final /* synthetic */ AGameItemData s3(NewGameDownloadingLayout r0) {
        return r0.f;
    }

    private final void setGameInfo(GameInfo r3) {
        if (Intrinsics.c(r3, this.d) == false) goto L5;
    L7:
        if (r3 != null) goto L9;
        y3(0);
        return;
    L9:
        this.d = r3;
        this.p.e("GameDownloadInfo", r3.downloadInfo);
        return;
    L5:
        if (this.d == null) goto L7;
        this.p.b("GameDownloadInfo");
        goto L7
    }

    public static final /* synthetic */ void t3(NewGameDownloadingLayout r0, GameInfo r1) {
        r0.setGameInfo(r1);
    }

    private final void u3(GameDownloadInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        GameInfo r0 = this.d;
        if (r0 == null) goto L17;
        if (r0 == null) goto L8;
        GameDownloadInfo r1 = r0.downloadInfo;
    L10:
        if (Intrinsics.c(r3, r1) == true) goto L18;
        this.p.b("GameDownloadInfo");
        GameInfo r4 = this.d;
        if (r4 == null) goto L19;
        GameDownloadInfo r5 = r4.downloadInfo;
        if (r5 == null) goto L20;
        this.p.e("GameDownloadInfo", r5);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L8:
        r1 = null;
        goto L10
    }

    private final boolean v3(GameDownloadInfo r4) {
        GameDownloadInfo.DownloadType r0 = null;
        if (r4 == null) goto L5;
        GameDownloadInfo.DownloadType r1 = r4.downloadType;
    L7:
        if (r1 == GameDownloadInfo.DownloadType.silent) goto L14;
        GameDownloadInfo.DownloadType r2 = GameDownloadInfo.DownloadType.none;
        if (r4 == null) goto L11;
        r0 = r4.downloadType;
    L11:
        if (r2 == r0) goto L14;
        return false;
    L14:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private static final void w3(NewGameDownloadingLayout r1, com.yy.hiyo.game.service.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.addGameInfoListener(new b(r1, r2), true);
    }

    private final void y3(int r5) {
        if (r5 >= 10) goto L5;
        this.i.b.setProgress(10);
    L7:
        if (this.h == false) goto L10;
        m r6 = this.i;
        r6.c.setText(x0.l(com.live.party.R.string.home_new_game_downloading_loading_with_progress, new Object[]{Integer.valueOf(r6.b.getProgress())}));
        return;
    L10:
        return;
    L5:
        this.i.b.setProgress(r5);
        goto L7
    }

    private final void z3(GameDownloadInfo r5) {
        u3(r5);
        y3((int) ((r5.getProgress() * ((long) 100)) / r5.getTotalBytes()));
    }

    @Nullable
    public final Integer getLoadingTextColor() {
        return this.n;
    }

    @Nullable
    public final Integer getLoadingTextSize() {
        return this.l;
    }

    @Nullable
    public final Function1<GameDownloadInfo.DownloadState, Unit> getMDownloadStateChangeListener() {
        return this.g;
    }

    public final boolean getMShowProgress() {
        return this.h;
    }

    @Nullable
    public final Drawable getProgressDrawable() {
        return this.o;
    }

    @Nullable
    public final Integer getProgressbarHeight() {
        return this.k;
    }

    @Nullable
    public final Integer getProgressbarWidth() {
        return this.j;
    }

    @Nullable
    public final Integer getTextStyle() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        GameInfo r0 = this.d;
        if (r0 == null) goto L5;
        this.p.e("GameDownloadInfo", r0.downloadInfo);
    L5:
        y3(10);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p.a();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onStateChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        Function1<? super GameDownloadInfo.DownloadState, Unit> r0 = this.g;
        if (r0 == null) goto L6;
        r0.invoke(r5.getState());
    L6:
        if (v3(r5) == false) goto L8;
        return;
    L8:
        u3(r5);
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onUpdateProgress(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        if (r5.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        if (v3(r5) == true) goto L10;
        z3(r5);
        return;
    }

    public final void setData(@Nullable AGameItemData r4) {
        String r0 = null;
        if (r4 == null) goto L5;
        String r1 = r4.getGid();
    L6:
        GameInfo r2 = this.d;
        if (r2 == null) goto L10;
        r0 = r2.gid;
    L10:
        if (Intrinsics.c(r1, r0) == true) goto L14;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L14;
        r3.d(com.yy.hiyo.game.service.i.class, new j(this));
    L14:
        this.f = r4;
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void setLoadingTextColor(@Nullable Integer r2) {
        this.n = r2;
        if (r2 == null) goto L6;
        int r3 = r2.intValue();
        this.i.c.setTextColor(r3);
        return;
    }

    public final void setLoadingTextSize(@Nullable Integer r2) {
        this.l = r2;
        if (r2 == null) goto L6;
        this.i.c.getPaint().setTextSize(r2.intValue());
        return;
    }

    public final void setMDownloadStateChangeListener(@Nullable Function1<? super GameDownloadInfo.DownloadState, Unit> r1) {
        this.g = r1;
    }

    public final void setMShowProgress(boolean r1) {
        this.h = r1;
    }

    public final void setProgressDrawable(@Nullable Drawable r2) {
        this.o = r2;
        if (r2 == null) goto L6;
        this.i.b.setProgressDrawable(r2);
        return;
    }

    public final void setProgressDrawableRes(@DrawableRes int r1) {
        setProgressDrawable(x0.e(r1));
    }

    public final void setProgressbarHeight(@Nullable Integer r2) {
        this.k = r2;
        if (r2 == null) goto L8;
        int r3 = r2.intValue();
        if (r3 <= 0) goto L9;
        this.i.b.getLayoutParams().height = r3;
        return;
    L9:
        return;
    }

    public final void setProgressbarWidth(@Nullable Integer r2) {
        this.j = r2;
        if (r2 == null) goto L6;
        this.i.b.getLayoutParams().width = r2.intValue();
        return;
    }

    public final void setTextStyle(@Nullable Integer r3) {
        this.m = r3;
        if (r3 == null) goto L6;
        int r4 = r3.intValue();
        this.i.c.setTypeface(null, r4);
        return;
    }
}
