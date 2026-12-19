package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AssistGameWebPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a j = null;

    @Nullable
    private YYRelativeLayout h;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public AssistGameWebPresenter() {
    }

    private final ViewGroup jf(int r4) {
        if (this.h != null) goto L5;
        this.h = new YYRelativeLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, r4);
        r0.addRule(12);
        YYRelativeLayout r5 = this.h;
        Intrinsics.e(r5);
        if (r5.getParent() != null) goto L8;
    L16:
        ef().getBaseLayer().addView(this.h, r0);
        YYRelativeLayout r6 = this.h;
        Intrinsics.e(r6);
        return r6;
    L8:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r5.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r5);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L16;
        throw e;
    }

    private final void mf() {
        m.l("ChannelWebPresenter", "remove", new Object[0]);
        nf();
    }

    public final void kf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        GamePlayPresenter r0 = (GamePlayPresenter) getPresenter(GamePlayPresenter.class);
        if (r0 == null) goto L6;
        r0.hd(AppNotifyGameDefine.NotifyH5toGame, r3);
        return;
    }

    public final void lf(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        boolean r1 = false;
        m.l("ChannelWebPresenter", "openWebView url" + r5, new Object[0]);
        if (r5.length() != 0) goto L5;
        r1 = true;
    L5:
        if (r1 == false) goto L8;
        return;
    L8:
        if (this.i != null) goto L10;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        this.i = new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a(r2, r6);
        jf(r6).addView(this.i);
    L10:
        com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a r7 = this.i;
        if (r7 == null) goto L14;
        r7.setData(r5);
        return;
    }

    public final void nf() {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        jf(0).removeAllViews();
        this.i = null;
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        mf();
    }
}
