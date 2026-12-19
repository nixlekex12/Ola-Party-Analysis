package com.yy.hiyo.ktvtool.space.panelview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.PanelState;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import com.yy.hiyo.ktvtool.space.KTV3dService;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.weight.span.ChainSpan;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CollapsePanelView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.a d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private KTV3dService g;

    @Nullable
    private KTV3dPanelView.a h;

    @NotNull
    private final kotlin.j i;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PanelState.values().length];
            r0[PanelState.READY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[PanelState.SINGING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[PanelState.END.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @JvmOverloads
    public CollapsePanelView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.a r8 = com.yy.hiyo.ktvtool.databinding.a.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…anelViewBinding::inflate)");
        this.d = r8;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r8.d.setShowLineCount(2);
        r8.d.C();
        r8.d.setDividerHeight(CommonExtensionsKt.d(4).intValue());
        r8.d.setLineHeight(CommonExtensionsKt.d(20).intValue());
        r8.d.setOffsetFirstLine(false);
        r8.d.z(25.0f, 0.0f, 0.0f, com.yy.base.utils.i.e("#80000000"));
        r8.getRoot().setOnClickListener(new com.yy.hiyo.ktvtool.space.panelview.a(this));
        this.i = kotlin.k.b(new CollapsePanelView$rotateAnimator$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.ktvtool.databinding.a.b(r9, this);
        goto L7
    }

    public /* synthetic */ CollapsePanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final ObjectAnimator getRotateAnimator() {
        Object r0 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-rotateAnimator>(...)");
        return (ObjectAnimator) r0;
    }

    public static /* synthetic */ void r3(CollapsePanelView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(CollapsePanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        KTV3dPanelView.a r2 = r0.h;
        if (r2 == null) goto L6;
        r2.D();
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.databinding.a t3(CollapsePanelView r0) {
        return r0.d;
    }

    private final void v3(KTVRoomSongInfo r6, PanelState r7) {
        String r0 = r6.getSongId();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r6.getUid());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…getUserInfo(songInfo.uid)");
        if (CommonExtensionsKt.k(r2.avatar3d) == false) goto L14;
        String r3 = r2.avatar3d;
    L15:
        com.yy.base.imageloader.g.C(this.d.c, r3, 28, 28);
        this.d.f.setText(r6.getSongName());
        if (r7 != PanelState.END) goto L18;
        int r8 = R.string.ktv_3d_finish_singing_tip;
    L19:
        String r9 = x0.k(r8);
        String r10 = r6.getNick();
        if (CommonExtensionsKt.k(r10) == true) goto L22;
    L24:
        ChainSpan r4 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#FFEF16")).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of().color(ColorUtils.pa…Color(\"#FFEF16\")).build()");
        r4.w(r10, new Object[]{r5}).append(' ' + r9).a(new CollapsePanelView$updateSongInfo$1(this)).build();
        return;
    L22:
        if (r10.length() <= 15) goto L24;
        r10 = p1.b0(r10, 15) + 8230;
        goto L24
    L18:
        r8 = R.string.ktv_3d_ready_to_sing_tip;
        goto L19
    L14:
        r3 = r2.avatar;
        goto L15
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final KTV3dPanelView.a getClickListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        getRotateAnimator().cancel();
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
        this.d.d.w();
        return;
    L8:
        this.d.d.u(new File(r5));
        return;
    L5:
        r0 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_panel_state", sourceClass = KTV3dData.class)
    public final void onPanelState(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        Object r9 = r8.n(PanelState.NO_SONG);
        Intrinsics.checkNotNullExpressionValue(r9, "event.caseNewValue(PanelState.NO_SONG)");
        int r10 = a.a[((PanelState) r9).ordinal()];
        boolean r0 = true;
        KTV3dService r4 = null;
        if (r10 != 1) goto L5;
        YYTextView r11 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvTitle");
        com.yy.weight.extensions.k.Y(r11);
        YYTextView r12 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvSongName");
        com.yy.weight.extensions.k.Y(r12);
        KTVLyricView r13 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ktvLyric");
        com.yy.weight.extensions.k.E(r13);
        KTV3dService r14 = this.g;
        if (r14 != null) goto L38;
        Intrinsics.x("service");
    L39:
        KTVRoomSongInfo r15 = r4.a();
        PanelState r1 = PanelState.READY;
    L40:
        v3(r15, r1);
    L8:
        getRotateAnimator().end();
        return;
    L38:
        r4 = r14;
        goto L39
    L5:
        if (r10 != 2) goto L7;
        YYTextView r16 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvTitle");
        com.yy.weight.extensions.k.E(r16);
        YYTextView r17 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.tvSongName");
        com.yy.weight.extensions.k.E(r17);
        KTVLyricView r18 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.ktvLyric");
        com.yy.weight.extensions.k.Y(r18);
        getRotateAnimator().start();
        if (getVisibility() == 0) goto L20;
        r0 = false;
    L20:
        if (r0 == false) goto L42;
        com.yy.hiyo.ktvtool.base.report.a r19 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r2 = this.g;
        if (r2 != null) goto L24;
        Intrinsics.x("service");
        r2 = null;
    L24:
        String r3 = r2.k().getChannel().e();
        KTV3dService r5 = this.g;
        if (r5 != null) goto L27;
        Intrinsics.x("service");
        r5 = null;
    L27:
        String r6 = r5.k().getChannel().R2().yf().getPluginId();
        KTV3dService r7 = this.g;
        if (r7 != null) goto L30;
        Intrinsics.x("service");
        r7 = null;
    L30:
        boolean r20 = r7.getData().getCurSinging().isSinger();
        KTV3dService r21 = this.g;
        if (r21 != null) goto L33;
        Intrinsics.x("service");
    L34:
        r19.a(r3, r6, r20, r4.getData().isExpand());
        return;
    L33:
        r4 = r21;
        goto L34
    L42:
        return;
    L7:
        if (r10 != 3) goto L8;
        YYTextView r22 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.tvTitle");
        com.yy.weight.extensions.k.Y(r22);
        YYTextView r23 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.tvSongName");
        com.yy.weight.extensions.k.Y(r23);
        KTVLyricView r24 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.ktvLyric");
        com.yy.weight.extensions.k.E(r24);
        KTV3dService r25 = this.g;
        if (r25 != null) goto L12;
        Intrinsics.x("service");
    L13:
        r15 = r4.getData().getLastSong();
        if (r15 == null) goto L8;
        r1 = PanelState.END;
        goto L40
    L12:
        r4 = r25;
        goto L13
    }

    @KvoMethodAnnotation(name = "kvo_lyric_progress", sourceClass = SingingSong.class)
    public final void onSingProgress(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Object r5 = r4.n(0);
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(0)");
        this.d.d.F(((Number) r5).intValue());
    }

    @KvoMethodAnnotation(name = "songId", sourceClass = KTVRoomSongInfo.class)
    public final void onSongChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        KTV3dService r5 = this.g;
        KTV3dService r0 = null;
        if (r5 != null) goto L5;
        Intrinsics.x("service");
        r5 = null;
    L5:
        KTVRoomSongInfo r6 = r5.a();
        KTV3dService r2 = this.g;
        if (r2 != null) goto L8;
        Intrinsics.x("service");
    L9:
        v3(r6, r0.getData().getPanelState());
        return;
    L8:
        r0 = r2;
        goto L9
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r1) {
        this.h = r1;
    }

    public final void u3(@NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r3, "service");
        this.g = r3;
        this.f.d(r3.getData());
        this.f.d(r3.getData().getCurSinging());
        this.f.d(r3.a());
    }
}
