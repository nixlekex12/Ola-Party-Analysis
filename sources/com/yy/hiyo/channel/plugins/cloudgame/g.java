package com.yy.hiyo.channel.plugins.cloudgame;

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
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.GameOperationPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends YYRelativeLayout {

    @NotNull
    public static final c c = null;

    @NotNull
    private final CloudGameOperationPresenter a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.c b;

    public static final class a implements h0 {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("CloudGameOperationView", "clickCloseGame onCancel", new Object[0]);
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
            if (g.c0(this.a).isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.plugin.a r0 = g.c0(this.a).getChannel().R2();
            if (r0 == null) goto L9;
            r0.Dc(null);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> {
        final /* synthetic */ g g;

        b(g r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(g r0, GetRoomGameStatusRes r1) {
            z(r0, r1);
        }

        private static final void z(g r7, GetRoomGameStatusRes r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$res");
            if (g.c0(r7).isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGameOperationView", "onResponse destroyed", new Object[0]);
            return;
        L6:
            Long r0 = r8.anchor_uid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.anchor_uid");
            if (r0.longValue() <= 0) goto L9;
            Long r9 = r8.anchor_uid;
            long r2 = com.yy.appbase.account.b.n();
            if (r9 != null) goto L16;
        L11:
            g.b0(r7).f.setVisibility(8);
            g.b0(r7).b.setVisibility(8);
            return;
        L16:
            if (r9.longValue() != r2) goto L11;
        L10:
            g.b0(r7).f.setVisibility(0);
            g.b0(r7).b.setVisibility(0);
            return;
        L9:
            if (g.c0(r7).getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L11;
            goto L10
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetRoomGameStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.base.logger.m.d("CloudGameOperationView", "onError getStatus error: " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetRoomGameStatusRes) r1, r2, r4);
        }

        public void y(@NotNull final GetRoomGameStatusRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            final g r3 = this.g;
            com.yy.base.thread.c.b(1, new h(r3, r1));
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new c(null);
    }

    public g(@Nullable final Context r5, @NotNull CloudGameOperationPresenter r6) {
        Intrinsics.checkNotNullParameter(r6, "mPresenter");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.c r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.c.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…perationBinding::inflate)");
        this.b = r8;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.a.getChannel().R2().yf().getPluginId());
        YYTextView r1 = r8.c;
        if (r0 == null) goto L12;
        String r3 = r0.getGname();
        if (r3 == null) goto L12;
    L13:
        r1.setText(r3);
        r8.g.setOnClickListener(new com.yy.hiyo.channel.plugins.cloudgame.c(this));
        r8.b.setOnClickListener(new d(r5, this));
        r8.d.setOnClickListener(new e(this));
        r8.f.setOnClickListener(new f(this));
        String r9 = (String) this.a.getChannel().R2().yf().getExt("plugin_launcher", "");
        Intrinsics.checkNotNullExpressionValue(r9, "pluginLauncher");
        if (kotlin.text.h.C(r9) == false) goto L17;
        ((com.yy.hiyo.channel.plugins.cloudgame.service.b) this.a.getChannel().c3(com.yy.hiyo.channel.plugins.cloudgame.service.b.class)).Th(new b(this));
        return;
    L17:
        if (Intrinsics.c(r9, String.valueOf(com.yy.appbase.account.b.n())) == false) goto L19;
        View r10 = r8.f;
        int r4 = 0;
    L20:
        r10.setVisibility(r4);
        r8.b.setVisibility(r4);
        return;
    L19:
        r10 = r8.f;
        r4 = 8;
    L12:
        r3 = "";
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.c.c(r11, this, true);
        goto L7
    }

    public static /* synthetic */ void S(Context r0, g r1, View r2) {
        X(r0, r1, r2);
    }

    public static /* synthetic */ void T(g r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void U(g r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void V(g r0, View r1) {
        W(r0, r1);
    }

    private static final void W(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d0 r4 = d0.a;
        RelativeLayout r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IBaseEnvServic…er.currentWindow.extLayer");
        r4.d(r0, r2.a);
    }

    private static final void X(Context r1, g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        new com.yy.framework.core.ui.dialog.frame.h(r1).x(new f0.e().e(x0.k(R.string.short_tips_room_minimize_confirm)).c(true).d(new a(r2)).a());
    }

    private static final void Y(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameOperationPresenter r3 = (GameOperationPresenter) r1.a.getPresenter(GameOperationPresenter.class);
        RecycleImageView r4 = r1.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "mBinding.vcgoSetting");
        r3.Zf(r4);
    }

    private static final void Z(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((TopPresenter) r0.a.getPresenter(TopPresenter.class)).Tf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cloudgame.databinding.c b0(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ CloudGameOperationPresenter c0(g r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setVolumeSelected(boolean r2) {
        this.b.g.setSelected(r2);
    }
}
