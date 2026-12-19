package com.yy.hiyo.ktvtool.space.panelview;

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
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.PanelState;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class EndView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.b d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private KTV3dPanelView.a g;

    @Nullable
    private com.yy.appbase.component.a h;
    private com.yy.hiyo.ktvtool.base.service.b i;

    public static final class a implements com.yy.appbase.component.a.c {
        final /* synthetic */ long a;
        final /* synthetic */ EndView b;

        a(long r1, EndView r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.component.a.c
        public void onCancel() {
        }

        @Override // com.yy.appbase.component.a.c
        public void onFinish() {
            KTV3dPanelView.a r0 = this.b.getClickListener();
            if (r0 == null) goto L6;
            r0.K();
            return;
        }

        @Override // com.yy.appbase.component.a.c
        public void onTick(long r3) {
            long r0 = this.a;
            EndView.t3(this.b).c.setProgress((int) (((r0 - r3) / r0) * 100));
        }
    }

    @JvmOverloads
    public EndView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.b r7 = com.yy.hiyo.ktvtool.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…dEndViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r7.b.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.b.b(r8, this);
        goto L7
    }

    public /* synthetic */ EndView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void onHide() {
        com.yy.appbase.component.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    private final void onShow() {
        v3(5000);
    }

    public static /* synthetic */ void r3(EndView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(EndView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.ktvtool.base.service.b r4 = r2.i;
        if (r4 != null) goto L5;
        Intrinsics.x("service");
        r4 = null;
    L5:
        KTVRoomSongInfo r5 = r4.getData().getLastSong();
        if (r5 == null) goto L11;
        long r0 = r5.getUid();
        KTV3dPanelView.a r6 = r2.g;
        if (r6 == null) goto L12;
        r6.E(r0);
        return;
    L12:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.databinding.b t3(EndView r0) {
        return r0.d;
    }

    private final void v3(long r8) {
        com.yy.appbase.component.a r6 = new com.yy.appbase.component.a(r8, 100, new a(r8, this));
        this.h = r6;
        r6.e();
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
        com.yy.appbase.component.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_panel_state", sourceClass = KTV3dData.class)
    public final void onPanelState(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        PanelState r0 = (PanelState) r3.p();
        if (r0 != null) goto L5;
        r0 = PanelState.NO_SONG;
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "event.oldValue<PanelState>() ?: PanelState.NO_SONG");
        Object r4 = r3.n(PanelState.NO_SONG);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(PanelState.NO_SONG)");
        PanelState r5 = (PanelState) r4;
        if (r0 == r5) goto L13;
        PanelState r1 = PanelState.END;
        if (r5 != r1) goto L10;
        onShow();
    L10:
        if (r0 != r1) goto L14;
        onHide();
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_last_song", sourceClass = KTV3dData.class)
    public final void onSongChange(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        KTVRoomSongInfo r9 = (KTVRoomSongInfo) r8.o();
        if (r9 == null) goto L10;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9.getUid());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoService>().getUserInfo(it.uid)");
        if (CommonExtensionsKt.k(r0.avatar3d) == false) goto L7;
        String r1 = r0.avatar3d;
    L8:
        com.yy.base.imageloader.g.C(this.d.b, r1, 32, 32);
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r3 = r0.nick;
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#FFEF16")).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of().color(ColorUtils.pa…Color(\"#FFEF16\")).build()");
        r2.w(r3, new Object[]{r5}).append(' ' + x0.k(R.string.ktv_3d_finish_singing_tip)).a(new EndView$onSongChange$1$1(this)).build();
        this.d.g.setText(r9.getSongName());
        return;
    L7:
        r1 = r0.avatar;
        goto L8
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r1) {
        this.g = r1;
    }

    public final void u3(@NotNull com.yy.hiyo.ktvtool.base.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.i = r2;
        this.f.d(r2.getData());
    }
}
