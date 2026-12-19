package com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat;

import android.app.Dialog;
import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class UnCompatiblePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a, u, com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a {

    @NotNull
    private final com.yy.hiyo.channel.component.seat.d<Boolean> h;

    @NotNull
    private final com.yy.hiyo.channel.component.seat.d<GameInfo> i;

    public static final class a implements com.yy.framework.core.ui.dialog.frame.f {
        private YYTextView a;
        private YYTextView b;
        private RoundImageView c;
        final /* synthetic */ GameInfo d;
        final /* synthetic */ h f;

        a(GameInfo r1, h r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void a(h r0, View r1) {
            b(r0, r1);
        }

        private static final void b(h r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$manager");
            r0.a();
        }

        private final void c(View r3) {
            View r0 = r3.findViewById(R.id.content_img);
            Intrinsics.checkNotNullExpressionValue(r0, "container.findViewById(R.id.content_img)");
            this.c = (RoundImageView) r0;
            View r1 = r3.findViewById(R.id.content_title);
            Intrinsics.checkNotNullExpressionValue(r1, "container.findViewById(R.id.content_title)");
            this.b = (YYTextView) r1;
            View r4 = r3.findViewById(R.id.content_text);
            Intrinsics.checkNotNullExpressionValue(r4, "container.findViewById(R.id.content_text)");
            this.a = (YYTextView) r4;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@NotNull Dialog r5) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            r5.setContentView(R.layout.uncompat_seat_game_rule_channel);
            r5.setCanceledOnTouchOutside(true);
            r5.setCancelable(true);
            View r6 = r5.findViewById(R.id.rule_container);
            Intrinsics.checkNotNullExpressionValue(r6, "ruleView");
            c(r6);
            View r7 = r6.findViewById(R.id.close_icon);
            final h r0 = this.f;
            r7.setOnClickListener(new b(r0));
            YYTextView r8 = this.b;
            YYTextView r1 = null;
            if (r8 != null) goto L5;
            Intrinsics.x("mContentTitle");
            r8 = null;
        L5:
            r8.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
            YYTextView r9 = this.b;
            if (r9 != null) goto L8;
            Intrinsics.x("mContentTitle");
            r9 = null;
        L8:
            r9.setText(this.d.getGname());
            if (r.f(this.d.getGameRuleList()) == true) goto L22;
            RoundImageView r10 = this.c;
            if (r10 != null) goto L13;
            Intrinsics.x("mContentImg");
            r10 = null;
        L13:
            k.t(r10, this.d.getGameRuleList().get(0).getBgUrl(), R.drawable.default_error_status);
            YYTextView r11 = this.a;
            if (r11 != null) goto L16;
            Intrinsics.x("mContentText");
            r11 = null;
        L16:
            r11.setMovementMethod(new ScrollingMovementMethod());
            YYTextView r12 = this.a;
            if (r12 != null) goto L19;
            Intrinsics.x("mContentText");
        L20:
            r1.setText(this.d.getGameRuleList().get(0).getContent());
            return;
        L19:
            r1 = r12;
            goto L20
        }
    }

    public UnCompatiblePresenter() {
        this.h = new com.yy.hiyo.channel.component.seat.d();
        this.i = new com.yy.hiyo.channel.component.seat.d();
    }

    private final boolean X6() {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r0 = ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).jf(null, null);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(AbsPluginPr…eWhileRunning(null, null)");
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        return false;
    L7:
        if (r0.a == false) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a
    @NotNull
    public LiveData<Boolean> C0() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a
    public void Q1(long r3, @Nullable RoleSession r5) {
        if (r3 > 0) goto L5;
        return;
    L5:
        if (r3 != com.yy.appbase.account.b.n()) goto L9;
        this.h.n(Boolean.valueOf(X6()));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a
    @NotNull
    public LiveData<GameInfo> V() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L7;
        i r4 = (i) r3.U(i.class);
        if (r4 == null) goto L7;
        r4.addGameInfoListener(this, true);
    L7:
        this.h.n(Boolean.valueOf(X6()));
        getChannel().p3().t0(this);
    }

    @Override // com.yy.hiyo.game.service.callback.u
    public void j2(@Nullable GameInfoSource r3, @Nullable List<GameInfo> r4) {
        if (r3 != GameInfoSource.IN_VOICE_ROOM) goto L24;
        if (r4 == null) goto L25;
        Iterator<T> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Object r6 = r5.next();
        if (Intrinsics.c(cf(), ((GameInfo) r6).gid) == false) goto L7;
    L12:
        GameInfo r7 = (GameInfo) r6;
        if (r7 == null) goto L26;
        this.i.n(r7);
        c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L19;
        i r9 = (i) r8.U(i.class);
        if (r9 == null) goto L19;
        r9.removeGameInfoListener(this);
    L19:
        m.l("FTVoiceRoom_UnCompatible", "game info %s", new Object[]{r7});
        return;
    L26:
        return;
    L11:
        r6 = null;
        goto L12
    L25:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a
    public void m5() {
        if (X6() == false) goto L6;
        m.l("FTVoiceRoom_UnCompatible", "quitGameMode", new Object[0]);
        getChannel().R2().Dc(null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        i r1 = (i) r0.U(i.class);
        if (r1 == null) goto L7;
        r1.removeGameInfoListener(this);
    L7:
        getChannel().p3().be(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a
    public void showGameRule(@Nullable GameInfo r3) {
        if (r3 != null) goto L5;
        com.yy.base.featurelog.d.a("FTVoiceRoom_UnCompatible", "showGameRule error,game info null", new Object[0]);
        return;
    L5:
        h r0 = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        r0.x(new a(r3, r0));
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        UnCompatibleView r0 = new UnCompatibleView(r1, null, 2, null);
        r0.setPresenter(this);
        r6.c(r0);
    }
}
