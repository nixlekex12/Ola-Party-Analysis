package com.yy.hiyo.ktvtool.space.panelview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.ktvtool.base.bean.Permission;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import com.yy.hiyo.ktvtool.space.KTV3dService;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NoSongPanelView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.d d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private KTV3dPanelView.a g;
    private KTV3dService h;

    public static final class a implements com.yy.hiyo.ktvtool.space.panelview.guide.a {
        final /* synthetic */ NoSongPanelView a;
        final /* synthetic */ Function0<Unit> b;

        a(NoSongPanelView r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void a() {
            m.l("NoSongPanelView", "onOutClick", new Object[0]);
            KTV3dPanelView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L5;
            r0.C();
        L5:
            Function0<Unit> r1 = this.b;
            if (r1 == null) goto L9;
            r1.invoke();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void onClick() {
            KTV3dPanelView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L5;
            r0.y();
        L5:
            Function0<Unit> r1 = this.b;
            if (r1 == null) goto L8;
            r1.invoke();
        L8:
            m.l("NoSongPanelView", "onClick", new Object[0]);
        }
    }

    @JvmOverloads
    public NoSongPanelView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.d r7 = com.yy.hiyo.ktvtool.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…SongViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r7.b.setOnClickListener(new e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.d.b(r8, this);
        goto L7
    }

    public /* synthetic */ NoSongPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(NoSongPanelView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(NoSongPanelView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTV3dPanelView.a r5 = r3.g;
        if (r5 == null) goto L5;
        r5.y();
    L5:
        com.yy.hiyo.ktvtool.base.report.a r6 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r0 = r3.h;
        KTV3dService r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("service");
        r0 = null;
    L8:
        String r2 = r0.k().getChannel().e();
        KTV3dService r7 = r3.h;
        if (r7 != null) goto L11;
        Intrinsics.x("service");
    L12:
        r6.k(r2, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L11:
        r1 = r7;
        goto L12
    }

    @Nullable
    public final KTV3dPanelView.a getClickListener() {
        return this.g;
    }

    @NotNull
    public final YYImageView getGuideTargetView() {
        YYImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivChooseSong");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        this.f.a();
    }

    @KvoMethodAnnotation(name = "kvo_has_choose_song_permission", sourceClass = Permission.class)
    public final void onPermitChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        YYImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivChooseSong");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == false) goto L5;
        int r5 = 0;
    L6:
        r0.setVisibility(r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r1) {
        this.g = r1;
    }

    public final void t3(@NotNull KTV3dService r2) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.h = r2;
        this.f.d(r2.getData().getPermission());
    }

    public final void u3(@Nullable Function0<Unit> r4) {
        m.l("NoSongPanelView", "showGuide", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).y(new com.yy.hiyo.ktvtool.space.panelview.guide.c("1", new a(this, r4)));
    }
}
