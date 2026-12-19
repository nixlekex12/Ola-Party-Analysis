package com.yy.hiyo.channel.plugins.micup.songrepo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class j extends com.yy.appbase.ui.panel.a implements b {

    @NotNull
    private final f a;
    private View b;
    private h c;
    private FrameLayout d;
    private View f;

    @Nullable
    private b g;

    @Nullable
    private a h;

    public j(@Nullable Context r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "dataProvider");
        super(r2);
        this.a = r3;
        V();
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static /* synthetic */ void U(j r0, View r1) {
        W(r0, r1);
    }

    private final void V() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_song_repo_panel_channel, this, false);
        Intrinsics.checkNotNullExpressionValue(r0, "from(context).inflate(\n …nel_channel, this, false)");
        this.b = r0;
        h r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("panelRootView");
        r0 = null;
    L5:
        View r1 = r0.findViewById(R.id.view_outside);
        Intrinsics.checkNotNullExpressionValue(r1, "panelRootView.findViewById(R.id.view_outside)");
        this.f = r1;
        if (r1 != null) goto L8;
        Intrinsics.x("outsideView");
        r1 = null;
    L8:
        r1.setOnClickListener(new i(this));
        h r3 = new h(getContext());
        this.c = r3;
        r3.setSongRepoSelectListener(this);
        h r4 = this.c;
        if (r4 != null) goto L11;
        Intrinsics.x("songRepoListPage");
        r4 = null;
    L11:
        r4.setSongRepoDataProvider(this.a);
        View r5 = this.b;
        if (r5 != null) goto L14;
        Intrinsics.x("panelRootView");
        r5 = null;
    L14:
        View r6 = r5.findViewById(R.id.fl_song_repo_container);
        Intrinsics.checkNotNullExpressionValue(r6, "panelRootView.findViewBy…d.fl_song_repo_container)");
        FrameLayout r7 = (FrameLayout) r6;
        this.d = r7;
        if (r7 != null) goto L17;
        Intrinsics.x("songRepoContainer");
        r7 = null;
    L17:
        h r8 = this.c;
        if (r8 != null) goto L20;
        Intrinsics.x("songRepoListPage");
        r8 = null;
    L20:
        r7.addView(r8, -1, -1);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -1);
        View r10 = this.b;
        if (r10 != null) goto L23;
        Intrinsics.x("panelRootView");
        r10 = null;
    L23:
        setContent(r10, r9);
        h r11 = this.c;
        if (r11 != null) goto L26;
        Intrinsics.x("songRepoListPage");
    L27:
        r2.lc();
        return;
    L26:
        r2 = r11;
        goto L27
    }

    private static final void W(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.h;
        if (r2 == null) goto L6;
        r2.T();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.songrepo.b
    public void Xa(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "songRepo");
        b r0 = this.g;
        if (r0 == null) goto L6;
        r0.Xa(r2);
        return;
    }

    @Nullable
    public final a getOutsideClickListener() {
        return this.h;
    }

    @Nullable
    public final b getSongRepoSelectListener() {
        return this.g;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOutsideClickListener(@Nullable a r1) {
        this.h = r1;
    }

    public final void setSongRepoSelectListener(@Nullable b r1) {
        this.g = r1;
    }
}
