package com.yy.hiyo.ktvtool.space.panelview;

import android.content.Context;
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
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import com.yy.hiyo.ktvtool.space.KTV3dService;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GetReadyView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.c d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private KTV3dPanelView.a g;
    private KTV3dService h;

    @JvmOverloads
    public GetReadyView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.c r7 = com.yy.hiyo.ktvtool.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eadyViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r7.k.setOnClickListener(new c(this));
        r7.c.setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.c.b(r8, this);
        goto L7
    }

    public /* synthetic */ GetReadyView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(GetReadyView r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(GetReadyView r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(GetReadyView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTV3dPanelView.a r5 = r3.g;
        if (r5 == null) goto L5;
        r5.v();
    L5:
        YYTextView r6 = r3.d.k;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvStart");
        com.yy.weight.extensions.k.E(r6);
        YYLinearLayout r7 = r3.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.llKtvProgress");
        com.yy.weight.extensions.k.Y(r7);
        com.yy.hiyo.ktvtool.base.report.a r8 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r0 = r3.h;
        KTV3dService r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("service");
        r0 = null;
    L8:
        String r2 = r0.k().getChannel().e();
        KTV3dService r9 = r3.h;
        if (r9 != null) goto L11;
        Intrinsics.x("service");
    L12:
        r8.o(r2, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L11:
        r1 = r9;
        goto L12
    }

    private static final void u3(GetReadyView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        KTV3dPanelView.a r4 = r2.g;
        if (r4 == null) goto L9;
        KTV3dService r5 = r2.h;
        if (r5 != null) goto L7;
        Intrinsics.x("service");
        r5 = null;
    L7:
        r4.E(r5.a().getUid());
        return;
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

    @KvoMethodAnnotation(name = "kvo_download_progress", sourceClass = SingingSong.class)
    public final void onDownloadProgress(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "event");
        com.yy.base.event.kvo.e r10 = r9.t();
        Intrinsics.checkNotNullExpressionValue(r10, "event.source<SingingSong>()");
        SingingSong r11 = (SingingSong) r10;
        boolean r5 = true;
        int r6 = 0;
        if (r11.getDownloadProgress() > 0) goto L5;
    L7:
        this.d.d.setProgress(0);
        this.d.h.setText(x0.k(R.string.short_tips_ktv_download_hint));
        YYLinearLayout r12 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.llKtvProgress");
        com.yy.weight.extensions.k.E(r12);
    L8:
        YYConstraintLayout r13 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bottomContainer");
        YYTextView r0 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvStart");
        if (r0.getVisibility() != 0) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == true) goto L20;
        YYLinearLayout r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.llKtvProgress");
        if (r2.getVisibility() != 0) goto L16;
        boolean r3 = true;
    L17:
        if (r3 == true) goto L20;
        r5 = false;
        goto L20
    L16:
        r3 = false;
    L20:
        if (r5 == true) goto L23;
        r6 = 8;
    L23:
        r13.setVisibility(r6);
        return;
    L11:
        r1 = false;
        goto L12
    L5:
        if (r11.getDownloadProgressTotal() <= 0) goto L7;
        YYLinearLayout r4 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llKtvProgress");
        com.yy.weight.extensions.k.Y(r4);
        int r14 = (int) ((r11.getDownloadProgress() / r11.getDownloadProgressTotal()) * 100);
        this.d.d.setProgress(r14);
        this.d.h.setText(x0.l(R.string.short_tips_ktv_download, new Object[]{Integer.valueOf(r14)}));
        goto L8
    }

    @KvoMethodAnnotation(name = "songId", sourceClass = KTVRoomSongInfo.class)
    public final void onSongChange(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        com.yy.base.event.kvo.e r8 = r7.t();
        Intrinsics.checkNotNullExpressionValue(r8, "event.source<KTVRoomSongInfo>()");
        KTVRoomSongInfo r9 = (KTVRoomSongInfo) r8;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9.getUid());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…).getUserInfo(source.uid)");
        if (CommonExtensionsKt.k(r0.avatar3d) == false) goto L5;
        String r1 = r0.avatar3d;
    L6:
        com.yy.base.imageloader.g.C(this.d.c, r1, 32, 32);
        this.d.i.setText(r0.nick);
        this.d.j.setText(r9.getSongName());
        long r2 = r9.getUid();
        boolean r10 = true;
        int r4 = 0;
        if (r2 != com.yy.appbase.account.b.n()) goto L9;
        boolean r3 = true;
    L10:
        YYTextView r5 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvStart");
        if (r3 == false) goto L13;
        int r6 = 0;
    L14:
        r5.setVisibility(r6);
        YYConstraintLayout r11 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.bottomContainer");
        YYTextView r12 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvStart");
        if (r12.getVisibility() != 0) goto L17;
        boolean r13 = true;
    L18:
        if (r13 == true) goto L26;
        YYLinearLayout r14 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.llKtvProgress");
        if (r14.getVisibility() != 0) goto L22;
        boolean r15 = true;
    L23:
        if (r15 == true) goto L26;
        r10 = false;
        goto L26
    L22:
        r15 = false;
    L26:
        if (r10 == true) goto L29;
        r4 = 8;
    L29:
        r11.setVisibility(r4);
        return;
    L17:
        r13 = false;
        goto L18
    L13:
        r6 = 8;
        goto L14
    L9:
        r3 = false;
        goto L10
    L5:
        r1 = r0.avatar;
        goto L6
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r1) {
        this.g = r1;
    }

    public final void v3(@NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r3, "service");
        this.h = r3;
        this.f.d(r3.a());
        this.f.d(r3.getData().getCurSinging());
    }
}
