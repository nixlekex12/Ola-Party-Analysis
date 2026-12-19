package com.yy.hiyo.plugintools.bomb;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.service.t;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.STATUS;
import com.yy.hiyo.plugintools.bomb.ui.playing.BombPlayingPanel;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.hitbymouth.CloseGameRes;
import net.ihago.money.api.hitbymouth.PublishAnswerRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombPlayingPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.plugintools.bomb.callback.a {

    @NotNull
    public static final a l = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<PublishAnswerRes> {
        final /* synthetic */ BombPlayingPresenter a;

        b(BombPlayingPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable PublishAnswerRes r1) {
            BombPlayingPresenter.jf(this.a).j();
            BombPlayingPresenter.kf(this.a).A1();
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(PublishAnswerRes r1) {
            a(r1);
        }
    }

    public static final class c implements x {
        final /* synthetic */ BombPlayingPresenter a;

        public static final class a implements com.yy.appbase.push.pushhiido.a<CloseGameRes> {
            final /* synthetic */ BombPlayingPresenter a;

            a(BombPlayingPresenter r1) {
                this.a = r1;
            }

            public void a(@Nullable CloseGameRes r1) {
                BombPlayingPresenter.jf(this.a).j();
            }

            @Override // com.yy.appbase.push.pushhiido.a
            public /* bridge */ /* synthetic */ void onSuccess(CloseGameRes r1) {
                a(r1);
            }
        }

        c(BombPlayingPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            BombPlayingPresenter.kf(this.a).Th(new a(this.a));
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    static {
        l = new a(null);
    }

    public BombPlayingPresenter() {
        this.h = k.b(new BombPlayingPresenter$binder$2(this));
        this.i = k.b(new BombPlayingPresenter$service$2(this));
        this.j = k.b(new BombPlayingPresenter$dialogManager$2(this));
        this.k = k.b(new BombPlayingPresenter$mPanel$2(this));
    }

    public static final /* synthetic */ BombPlayingPanel jf(BombPlayingPresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ d kf(BombPlayingPresenter r0) {
        return r0.pf();
    }

    private final com.yy.base.event.kvo.helper.a lf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final h mf() {
        return (h) this.j.getValue();
    }

    private final BombPlayingPanel nf() {
        return (BombPlayingPanel) this.k.getValue();
    }

    private final d pf() {
        return (d) this.i.getValue();
    }

    private final void qf() {
        e r0 = ((t) ServiceManagerProxy.getService(t.class)).ep(ToolsID.PluginTools.getId(), RoomPluginType.RPT_KAIKOUZHONG.getValue());
        e0 r1 = new e0();
        Object[] r2 = new Object[1];
        if (r0 == null) goto L6;
        String r3 = r0.o();
        if (r3 == null) goto L6;
    L7:
        r2[0] = r3;
        String r4 = x0.l(R.string.tips_play_close, r2);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…ttomItemBean?.text ?: \"\")");
        r1.q(r4);
        String r5 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.dialog_ok)");
        r1.s(r5);
        String r6 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.dialog_btn_no)");
        r1.o(r6);
        r1.n(new c(this));
        mf().x(r1);
        return;
    L6:
        r3 = "";
        goto L7
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    public void H5(long r9, long r11) {
        com.yy.hiyo.plugintools.bomb.c r0 = com.yy.hiyo.plugintools.bomb.c.a;
        int r1 = pf().Zh().getType();
        if (r11 != 0) goto L5;
        r0.n(r1);
    L6:
        pf().gi(r9, r11, new b(this));
        return;
    L5:
        r0.k(r1);
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    public void H8() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((BombRankPresenter) getPresenter(BombRankPresenter.class)).b();
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    public void X(long r1) {
        com.yy.hiyo.plugintools.bomb.callback.a.C2229a.c(this, r1);
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    @NotNull
    public d Z8() {
        d r0 = pf();
        Intrinsics.checkNotNullExpressionValue(r0, "service");
        return r0;
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    public void c7() {
        ((BombRankPresenter) getPresenter(BombRankPresenter.class)).mf(nf());
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    @NotNull
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return getChannel();
    }

    @KvoMethodAnnotation(name = "key_bomb_status", sourceClass = BombModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (pf().Zh().getStatus() != STATUS.RESULT.getValue()) goto L5;
    L6:
        nf().j();
        return;
    L5:
        if (pf().Zh().getStatus() == STATUS.END.getValue()) goto L6;
    }

    public final void rf() {
        lf().a();
        lf().d(pf().Zh());
        nf().a0(ef());
        if (pf().Zh().isManager() == false) goto L5;
        com.yy.hiyo.plugintools.bomb.c.a.h(pf().Zh().getType());
        return;
    L5:
        com.yy.hiyo.plugintools.bomb.c.a.i(pf().Zh().getType());
    }

    @Override // com.yy.hiyo.plugintools.bomb.callback.a
    public void xc() {
        qf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.j(pf().Zh().getType());
    }
}
