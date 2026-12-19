package com.yy.hiyo.ktvtool.space.panelview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SingingView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.f d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private KTV3dPanelView.a g;

    @JvmOverloads
    public SingingView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.f r7 = com.yy.hiyo.ktvtool.databinding.f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…gingViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r7.c.setShowLineCount(3);
        r7.c.C();
        r7.c.setDividerHeight(CommonExtensionsKt.d(4).intValue());
        r7.c.setLineHeight(CommonExtensionsKt.d(20).intValue());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.f.b(r8, this);
        goto L7
    }

    public /* synthetic */ SingingView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Nullable
    public final KTV3dPanelView.a getClickListener() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        this.f.a();
    }

    @KvoMethodAnnotation(name = "kvo_lyric_path", sourceClass = SingingSong.class)
    public final void onLyricPath(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(\"\")");
        String r5 = (String) r4;
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.d.c.w();
        this.d.b.setProgress(0);
        return;
    L8:
        this.d.c.u(new File(r5));
        return;
    L5:
        r0 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_lyric_progress", sourceClass = SingingSong.class)
    public final void onSingProgress(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        Object r0 = r5.n(0);
        Intrinsics.checkNotNullExpressionValue(r0, "event.caseNewValue(0)");
        int r1 = ((Number) r0).intValue();
        this.d.c.F(r1);
        com.yy.base.event.kvo.e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "event.source<SingingSong>()");
        this.d.b.setProgress((int) ((r1 / ((SingingSong) r6).getSingProgressTotal()) * 100));
    }

    @KvoMethodAnnotation(name = "songId", sourceClass = KTVRoomSongInfo.class)
    public final void onSongName(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<KTVRoomSongInfo>()");
        this.d.d.setText(((KTVRoomSongInfo) r3).getSongName());
    }

    public final void r3(@NotNull com.yy.hiyo.ktvtool.base.service.b r3) {
        Intrinsics.checkNotNullParameter(r3, "service");
        this.f.d(r3.a());
        this.f.d(r3.getData().getCurSinging());
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r1) {
        this.g = r1;
    }
}
