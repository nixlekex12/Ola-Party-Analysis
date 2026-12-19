package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.radio.databinding.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.cloudgaming.CloseGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends YYRelativeLayout {

    @NotNull
    public static final b b = null;

    @NotNull
    private final v a;

    public static final class a implements h0 {
        final /* synthetic */ RadioCloudGameOperationPresenter a;
        final /* synthetic */ g b;

        a(RadioCloudGameOperationPresenter r1, g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("RadioCloudGameOperationView", "clickCloseGame onCancel", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("RadioCloudGameOperationView", "onOk presenter is destroyed", new Object[0]);
            return;
        L6:
            g.b0(this.b, this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<CloseGameRes> {
        final /* synthetic */ g g;

        c(g r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CloseGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            ToastUtils.n(this.g.getContext(), x0.k(R.string.tips_close_radio_cloud_game_failed));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CloseGameRes) r1, r2, r4);
        }

        public void x(@NotNull CloseGameRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
        }
    }

    static {
        b = new b(null);
    }

    public g(@Nullable final Context r8, @NotNull String r9, @NotNull final RadioCloudGameOperationPresenter r10) {
        Intrinsics.checkNotNullParameter(r9, "gid");
        Intrinsics.checkNotNullParameter(r10, "presenter");
        super(r8);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        v r0 = v.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Vie…perationBinding::inflate)");
        this.a = r0;
        GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r9);
        YYTextView r2 = r0.c;
        if (r11 == null) goto L12;
        String r12 = r11.getGname();
        if (r12 == null) goto L12;
    L13:
        r2.setText(r12);
        r0.g.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.cloudgame.c(r10));
        r0.b.setOnClickListener(new d(r8, r10, this));
        r0.d.setOnClickListener(new e(r8, this));
        r0.f.setOnClickListener(new f(r10));
        View r13 = r0.g;
        int r14 = 0;
        if (r10.getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L16;
        int r4 = 0;
    L17:
        r13.setVisibility(r4);
        View r15 = r0.b;
        if (r10.getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L20;
        int r5 = 0;
    L21:
        r15.setVisibility(r5);
        View r16 = r0.f;
        if (r10.getChannel().getOwnerUid() == com.yy.appbase.account.b.n()) goto L25;
        r14 = 8;
    L25:
        r16.setVisibility(r14);
        return;
    L20:
        r5 = 8;
        goto L21
    L16:
        r4 = 8;
    L12:
        r12 = "";
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r6 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r0 = v.c(r6, this, true);
        goto L7
    }

    public static /* synthetic */ void S(RadioCloudGameOperationPresenter r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void T(Context r0, RadioCloudGameOperationPresenter r1, g r2, View r3) {
        X(r0, r1, r2, r3);
    }

    public static /* synthetic */ void U(Context r0, g r1, View r2) {
        Y(r0, r1, r2);
    }

    public static /* synthetic */ void V(RadioCloudGameOperationPresenter r0, View r1) {
        W(r0, r1);
    }

    private static final void W(RadioCloudGameOperationPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        r r4 = r.a;
        RelativeLayout r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IBaseEnvServic…er.currentWindow.extLayer");
        r4.d(r0, r2);
    }

    private static final void X(Context r1, RadioCloudGameOperationPresenter r2, g r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        new com.yy.framework.core.ui.dialog.frame.h(r1).x(new f0.e().e(x0.k(R.string.short_tips_room_minimize_confirm)).c(true).d(new a(r2, r3)).a());
    }

    private static final void Y(Context r0, g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.e(r0);
        RadioCloudGameGiftEffectLimitPopWindow r3 = new RadioCloudGameGiftEffectLimitPopWindow(r0);
        RecycleImageView r4 = r1.a.d;
        Intrinsics.checkNotNullExpressionValue(r4, "mBinding.vrcgoSetting");
        r3.b(r4);
    }

    private static final void Z(RadioCloudGameOperationPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        ((TopPresenter) r0.getPresenter(TopPresenter.class)).Tf();
    }

    public static final /* synthetic */ void b0(g r0, RadioCloudGameOperationPresenter r1) {
        r0.c0(r1);
    }

    private final void c0(RadioCloudGameOperationPresenter r2) {
        ((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) r2.getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Nh(new c(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setVolumeSelected(boolean r2) {
        this.a.g.setSelected(r2);
    }
}
