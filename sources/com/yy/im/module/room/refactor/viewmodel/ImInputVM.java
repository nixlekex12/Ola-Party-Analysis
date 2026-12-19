package com.yy.im.module.room.refactor.viewmodel;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.j6;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.j1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.teamgame.TeamModeHelper;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.module.room.InputLayout;
import com.yy.im.module.room.InteractiveEmojiViewManager;
import com.yy.im.module.room.refactor.game.IMGameVM;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.im.srv.emoji.Source;
import net.ihago.money.api.aipack.AIStatus;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImInputVM extends IMViewModel implements InputLayout.l, InputLayout.m, com.yy.hiyo.emotion.base.container.page.a, com.yy.hiyo.emotion.base.g.b, com.yy.im.module.room.game.a {

    @Nullable
    private a f;

    @Nullable
    private InputLayout g;
    private boolean h;
    private final int i;
    private int j;

    @NotNull
    private String k;
    private int l;

    @NotNull
    private final kotlin.j m;

    public static final class a implements com.yy.appbase.service.callback.m {

        @NotNull
        private final com.yy.appbase.service.p a;

        /* JADX INFO: renamed from: com.yy.im.module.room.refactor.viewmodel.ImInputVM$a$a, reason: collision with other inner class name */
        public static final class C2621a implements com.yy.appbase.service.m {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.appbase.service.p b;

            C2621a(a r1, com.yy.appbase.service.p r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.m
            public void onError(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "errorMsg");
                com.yy.base.logger.m.l("CustomEmoji", " createEmoji onError,code:" + r3 + " msg:" + r4, new Object[0]);
            }

            @Override // com.yy.appbase.service.m
            public void onSuccess(@NotNull List<FavorItem> r3) {
                Intrinsics.checkNotNullParameter(r3, "createItem");
                com.yy.base.logger.m.l("CustomEmoji", " createEmoji success,list:" + r3, new Object[0]);
                a.b(this.a, this.b);
            }
        }

        @SourceDebugExtension
        public static final class b implements com.yy.hiyo.im.base.k.c {
            final /* synthetic */ Ref$IntRef a;
            final /* synthetic */ Ref$IntRef b;
            final /* synthetic */ a c;

            b(Ref$IntRef r1, Ref$IntRef r2, a r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void a(@Nullable String r2, int r3, @Nullable Exception r4) {
                com.yy.base.logger.m.l("CustomEmoji", " upload failed,errod cod:" + r3, new Object[0]);
                if (r4 == null) goto L6;
                r4.printStackTrace();
                return;
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void b(@Nullable String r4, @Nullable String r5) {
                com.yy.base.logger.m.l("CustomEmoji", " upload success,url:%" + r5, new Object[0]);
                if (r5 == null) goto L6;
                a r6 = this.c;
                a.a(r6, r5, r6.d(), this.a.element, this.b.element);
                return;
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void c(@Nullable String r1, int r2, int r3) {
                this.a.element = r2;
                this.b.element = r3;
            }
        }

        public static final class c implements com.yy.appbase.service.q {
            final /* synthetic */ com.yy.appbase.service.p a;

            c(com.yy.appbase.service.p r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.p
            public void S7(@NotNull List<FavorItem> r2) {
                Intrinsics.checkNotNullParameter(r2, "emojiList");
                this.a.S7(r2);
            }

            @Override // com.yy.appbase.service.q
            public void j5(int r1, @NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "errorMsg");
            }
        }

        public a(@NotNull com.yy.appbase.service.p r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.a = r2;
        }

        public static final /* synthetic */ void a(a r0, String r1, com.yy.appbase.service.p r2, int r3, int r4) {
            r0.c(r1, r2, r3, r4);
        }

        public static final /* synthetic */ void b(a r0, com.yy.appbase.service.p r1) {
            r0.e(r1);
        }

        private final void c(String r5, com.yy.appbase.service.p r6, int r7, int r8) {
            com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L5;
            com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
        L6:
            ArrayList r2 = new ArrayList();
            r2.add(Integer.valueOf(Source.S_ALBUM.getValue()));
            ArrayList r3 = new ArrayList();
            r3.add(r5);
            ArrayList r9 = new ArrayList();
            r9.add(Integer.valueOf(com.yy.hiyo.emotion.base.d.a.h(r7, r8)));
            if (r1 == null) goto L10;
            r1.cq(r2, r3, r9, new C2621a(this, r6));
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L6
        }

        private final void e(com.yy.appbase.service.p r4) {
            com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L5;
            com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
        L6:
            if (r1 == null) goto L9;
            r1.o(true, new c(r4));
            return;
        L9:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r5) {
            Ref$IntRef r0 = new Ref$IntRef();
            Ref$IntRef r1 = new Ref$IntRef();
            new com.yy.hiyo.im.base.k().a(r5, new b(r0, r1, this));
        }

        @NotNull
        public final com.yy.appbase.service.p d() {
            return this.a;
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    public static final class b implements com.yy.im.module.room.refactor.callback.b {
        final /* synthetic */ ImInputVM a;

        b(ImInputVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.refactor.callback.b
        public void a(boolean r1, int r2) {
            if (this.a.tf() == false) goto L5;
            return;
        L5:
            ImInputVM.ff(this.a, r1);
            if (r1 == false) goto L12;
            InputLayout r3 = ImInputVM.ef(this.a);
            if (r3 == null) goto L12;
            com.yy.hiyo.emotion.base.g r4 = r3.getEmoticonHandler();
            if (r4 == null) goto L12;
            r4.f();
        L12:
            InputLayout r5 = ImInputVM.ef(this.a);
            if (r5 == null) goto L16;
            r5.S0(r1);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ImInputVM a;

        c(ImInputVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class), this.a.Ye(), EPath.PATH_FROM_MESSAGE.getValue(), null, null, 12, null);
            this.a.getMvpContext().r().sf();
        }
    }

    public static final class d implements com.yy.im.module.room.widget.callback.a {
        final /* synthetic */ ImInputVM a;

        d(ImInputVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.widget.callback.a
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            this.a.S2(r3);
            this.a.getMvpContext().r().ag(r3);
            InputLayout r4 = ImInputVM.ef(this.a);
            if (r4 == null) goto L5;
            r4.o1(false);
        L5:
            d1.u("key_mask_input_guid_show" + this.a.Ye(), true);
        }

        @Override // com.yy.im.module.room.widget.callback.a
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.getMvpContext().r().bg(r2);
        }
    }

    public ImInputVM() {
        this.i = 1000;
        this.j = -1;
        this.k = "";
        this.m = kotlin.k.b(ImInputVM$matchService$2.INSTANCE);
    }

    private final void Bf(int r16, String r17, int r18, int r19, int r20) {
        if (r16 == Source.S_TENOR.getValue()) goto L5;
        int r11 = 0;
    L6:
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…).getUserInfo(mTargetUid)");
        ImMsgVM r1 = getMvpContext().A();
        String r4 = r17 + System.currentTimeMillis();
        long r5 = Ye();
        String r7 = r0.avatar;
        String r2 = r0.nick;
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        r1.Of("", r17, r4, r5, r7, r2, r18, r19, r11, r17, 1, r20);
        return;
    L5:
        r11 = 1;
        goto L6
    }

    private final void Df(int r2, String r3) {
        this.j = r2;
        this.k = r3;
        if (r2 != 1) goto L11;
        InputLayout r4 = this.g;
        if (r4 == null) goto L7;
        r4.setText(r3);
    L7:
        InputLayout r5 = this.g;
        if (r5 == null) goto L12;
        r5.g1();
        return;
    L12:
        return;
    }

    public static /* synthetic */ void bf(ImInputVM r0, GameInfo r1, int r2, int r3, int r4, boolean r5) {
        yf(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void cf(ImInputVM r0, View r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void df(ImInputVM r0, GameInfo r1) {
        rf(r0, r1);
    }

    public static final /* synthetic */ InputLayout ef(ImInputVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ void ff(ImInputVM r0, boolean r1) {
        r0.h = r1;
    }

    private final boolean gf() {
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(Ye()).isFollow() == false) goto L5;
    L34:
        return false;
    L5:
        if (com.yy.appbase.extensions.f.b(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye())) == true) goto L34;
        Integer r3 = null;
        if (ServiceManagerProxy.e() == true) goto L9;
    L11:
        com.hgrouter.service.b r0 = null;
    L12:
        com.yy.appbase.service.s r1 = (com.yy.appbase.service.s) r0;
        if (r1 != null) goto L15;
    L17:
        boolean r2 = false;
    L18:
        if (r2 == false) goto L34;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L25;
        com.yy.appbase.service.f0 r5 = (com.yy.appbase.service.f0) r4.U(com.yy.appbase.service.f0.class);
        if (r5 == null) goto L25;
        r3 = Integer.valueOf(r5.aC(Ye()));
    L25:
        if (r3 != null) goto L28;
    L29:
        if (r3 == null) goto L34;
        if (r3.intValue() != 0) goto L34;
    L33:
        return true;
    L28:
        if (10 == r3.intValue()) goto L33;
    L15:
        if (r1.cc() != true) goto L17;
        r2 = true;
        goto L18
    L9:
        if (ServiceManagerProxy.c().b(com.yy.appbase.service.s.class) == false) goto L11;
        r0 = ServiceManagerProxy.getService(com.yy.appbase.service.s.class);
        goto L12
    }

    private final void hf() {
        if (this.g != null) goto L6;
        return;
    L6:
        if (((com.yy.hiyo.voice.base.offlinevoice.f) getServiceManager().U(com.yy.hiyo.voice.base.offlinevoice.f.class)).Bk(VoiceScene.IM) == false) goto L10;
        InputLayout r0 = this.g;
        if (r0 == null) goto L15;
        boolean r1 = true;
    L13:
        r0.setRecordValid(r1);
        return;
    L15:
        return;
    L10:
        r0 = this.g;
        if (r0 == null) goto L16;
        r1 = false;
        goto L13
    }

    private static final void nf(ImInputVM r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        InputLayout r2 = r0.g;
        if (r2 == null) goto L7;
        com.yy.hiyo.emotion.base.g r3 = r2.getEmoticonHandler();
        if (r3 == null) goto L7;
        r3.f();
    L7:
        InputLayout r4 = r0.g;
        if (r4 == null) goto L12;
        com.yy.hiyo.emotion.base.g r5 = r4.getEmoticonHandler();
        if (r5 == null) goto L12;
        r5.g();
    L12:
        InputLayout r6 = r0.g;
        if (r6 == null) goto L16;
        r6.r0();
        return;
    }

    private final boolean pf() {
        if (com.yy.appbase.extensions.f.b(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye())) == false) goto L10;
        int r1 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getAiDetail().getAiStatus();
        long r2 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getChatStat().getRemain();
        getMvpContext().r().bf(String.valueOf(r1), String.valueOf(Ye()), String.valueOf(r2));
        if (r1 != AIStatus.AI_STATUS_EFFECTING.getValue()) goto L7;
        return false;
    L7:
        if (((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getChatStat().getRemain() > 0) goto L13;
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).We("1", Ye());
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    private static final void rf(ImInputVM r6, GameInfo r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$info");
        InputLayout r0 = r6.g;
        if (r0 == null) goto L7;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L7;
        r1.Db(r7.gid, true);
    L7:
        InputLayout r2 = r6.g;
        if (r2 == null) goto L12;
        com.yy.im.module.room.game.pkgame.c r3 = r2.getGameListTab();
        if (r3 == null) goto L12;
        r3.pa(r7);
    L12:
        IMGameVM.gg(r6.getMvpContext().p(), r7, null, null, 6, null);
    }

    private final boolean uf() {
        if (((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).zE(Ye()).isFriend() == false) goto L5;
        return false;
    L5:
        if (com.yy.appbase.abtest.newab.d.j0.matchB() == false) goto L12;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_NOT_FRIEND_SEND_IMAGE);
        if ((r0 instanceof j6) == true) goto L9;
        return false;
    L9:
        return !((j6) r0).b();
    L12:
        return false;
    }

    private static final void yf(ImInputVM r9, GameInfo r10, int r11, int r12, int r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.af(r9.Ye()) == false) goto L5;
        j1.e(r9.Xe(), x0.k(R.string.im_add_black_tips));
        r9.zf(2);
        return;
    L5:
        boolean r2 = r9.getMvpContext().p().Jf(r10);
        r10.setImGameInviteSource(r11);
        if (r2 == false) goto L16;
        com.yy.base.logger.m.l("MessagePage", "onGameDownloadForSendInvite!", new Object[0]);
        if (TeamModeHelper.isMultiMode(r10) == false) goto L10;
        r9.getMvpContext().p().Uf(r10, null);
    L21:
        r9.getMvpContext().r().hf(r2, r10, r12, r13, r11, r14);
        r9.zf(1);
        return;
    L10:
        InputLayout r1 = r9.g;
        if (r1 == null) goto L15;
        com.yy.im.module.room.game.pkgame.c r3 = r1.getGameListTab();
        if (r3 == null) goto L15;
        r3.Db(r10.gid, true);
    L15:
        IMGameVM.gg(r9.getMvpContext().p(), r10, null, null, 4, null);
        goto L21
    L16:
        InputLayout r4 = r9.g;
        if (r4 == null) goto L21;
        com.yy.im.module.room.game.pkgame.c r5 = r4.getGameListTab();
        if (r5 == null) goto L21;
        r5.f4(r10);
        goto L21
    }

    private final void zf(int r3) {
        if (lf() != 21) goto L6;
        getMvpContext().r().Qf(r3);
        return;
    }

    public final void Af() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        String r1 = r0.getContent();
        if (r1 == null) goto L9;
        getMvpContext().D().Af(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()), r1);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public boolean B3() {
        UserInfoKS r0 = getMvpContext().I().pf();
        if (r0 == null) goto L5;
        boolean r1 = com.yy.appbase.extensions.f.b(r0);
    L7:
        return !r1;
    L5:
        r1 = false;
        goto L7
    }

    public final void Cf(@Nullable String r3) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L9;
        r1.Db(r3, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.l
    public boolean E9(int r7, @Nullable MotionEvent r8) {
        int r0 = 37;
        boolean r3 = false;
        if (R.id.et_input != r7) goto L7;
        if (com.yy.hiyo.login.base.utils.a.a.c(36) == false) goto L7;
    L10:
        if (r8 != null) goto L12;
    L14:
        if (r3 == false) goto L18;
        if (R.id.et_input != r7) goto L17;
        r0 = 36;
    L17:
        com.yy.hiyo.login.base.utils.a.a(r0);
    L18:
        return true;
    L12:
        if (r8.getAction() != 1) goto L14;
        r3 = true;
    L7:
        if (R.id.iv_face == r7) goto L9;
    L19:
        if (R.id.et_input == r7) goto L21;
    L29:
        return false;
    L21:
        if (gf() == false) goto L27;
        Intrinsics.e(r8);
        if (r8.getAction() != 1) goto L25;
        ToastUtils.m(Xe(), R.string.tips_forbid_sendmsg_to_minor_new, 0);
    L25:
        return true;
    L27:
        if (pf() == false) goto L29;
        return true;
    L9:
        if (com.yy.hiyo.login.base.utils.a.a.c(37) == false) goto L19;
        goto L10
    }

    public final void Ef(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L9;
        r1.Db(r3.gid, false);
        return;
    L9:
        return;
    }

    public final void Ff(int r4) {
        InputLayout r0 = this.g;
        boolean r2 = false;
        if (r0 == null) goto L9;
        com.yy.hiyo.emotion.base.g r1 = r0.getEmoticonHandler();
        if (r1 == null) goto L9;
        if (r1.i() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L13;
        com.yy.base.logger.m.l("IMViewModel", "showGamePanel error ,isEmoticonViewVisible is true", new Object[0]);
        return;
    L13:
        if (r4 != 1) goto L15;
        InputLayout r5 = this.g;
        if (r5 != null) goto L40;
    L42:
        if (r2 == false) goto L53;
        getMvpContext().n().ff(true);
        InputLayout r6 = this.g;
        if (r6 == null) goto L54;
        r6.X0();
        return;
    L54:
        return;
    L53:
        return;
    L40:
        if (r5.getViewState() != 0) goto L42;
        r2 = true;
        goto L42
    L15:
        if (r4 != 2) goto L17;
        InputLayout r7 = this.g;
        if (r7 != null) goto L31;
    L33:
        if (r2 == false) goto L50;
        getMvpContext().n().ff(true);
        InputLayout r8 = this.g;
        if (r8 == null) goto L51;
        r8.d1(getMvpContext().Q().s());
        return;
    L51:
        return;
    L50:
        return;
    L31:
        if (r7.getViewState() != 0) goto L33;
        r2 = true;
        goto L33
    L17:
        if (r4 != 3) goto L55;
        InputLayout r9 = this.g;
        if (r9 != null) goto L22;
    L24:
        if (r2 == false) goto L47;
        getMvpContext().n().ff(true);
        InputLayout r10 = this.g;
        if (r10 == null) goto L48;
        r10.g1();
        return;
    L48:
        return;
    L47:
        return;
    L22:
        if (r9.getViewState() != 0) goto L24;
        r2 = true;
        goto L24
    L55:
        return;
    L9:
        r3 = false;
        goto L10
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void G(@NotNull FavorItem r9) {
        Intrinsics.checkNotNullParameter(r9, "entity");
        Integer r0 = r9.source;
        Intrinsics.checkNotNullExpressionValue(r0, "entity.source");
        int r3 = r0.intValue();
        String r4 = r9.url;
        Intrinsics.checkNotNullExpressionValue(r4, "entity.url");
        Integer r1 = r9.width;
        Intrinsics.checkNotNullExpressionValue(r1, "entity.width");
        int r5 = r1.intValue();
        Integer r10 = r9.height;
        Intrinsics.checkNotNullExpressionValue(r10, "entity.height");
        Bf(r3, r4, r5, r10.intValue(), 1);
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void Gc() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L6;
        r0.r0();
        return;
    }

    public final void Gf(boolean r2) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L6;
        r0.Y0(r2);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void H4(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "emoticonView");
        getMvpContext().n().ff(false);
        getMvpContext().D().Cf(false);
        HiidoReportVM.Nf(getMvpContext().r(), "emoji_ent", null, 2, null);
        getMvpContext().X().cf(r6, false);
        if (getMvpContext().Q().A() == false) goto L6;
        getMvpContext().i().k1(-this.l);
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void H6() {
        getMvpContext().X().H6();
    }

    public final void Hf() {
        Ff(1);
    }

    public final void If() {
        com.yy.base.logger.m.l("IMViewModel", "showMaskInputPanel", new Object[0]);
        com.yy.im.module.room.widget.l r0 = new com.yy.im.module.room.widget.l(getMvpContext().getContext(), new d(this));
        MsgWindow r1 = getMvpContext().m();
        if (r1 == null) goto L6;
        r0.X(r1);
        return;
    }

    public final void Jf(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L9;
        r1.f4(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void K8() {
        getMvpContext().r().gf();
        getMvpContext().p().Cf();
    }

    public final void Kf(boolean r1) {
        if (r1 == false) goto L6;
        InputLayout r2 = this.g;
        if (r2 == null) goto L10;
        r2.m0();
        return;
    L10:
        return;
    L6:
        InputLayout r3 = this.g;
        if (r3 == null) goto L12;
        r3.Z0();
        return;
    }

    public final void Lf(boolean r1) {
        if (r1 == false) goto L6;
        InputLayout r2 = this.g;
        if (r2 == null) goto L10;
        r2.o0();
        return;
    L10:
        return;
    L6:
        InputLayout r3 = this.g;
        if (r3 == null) goto L12;
        r3.c1();
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    @Nullable
    public com.yy.im.module.room.sticker.view.e M9(@Nullable Context r4) {
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L12;
        return null;
    L12:
        return getMvpContext().t().vf(r4);
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }

    public final void Mf(boolean r2, boolean r3, boolean r4) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L5;
        r0.p1(r2, r3, r4);
    L5:
        if (r4 == false) goto L10;
        InputLayout r5 = this.g;
        if (r5 == null) goto L11;
        r5.w0();
        return;
    L11:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void S2(@Nullable String r13) {
        if (r13 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        UserInfoKS r3 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IUserInfoServ…).getUserInfo(mTargetUid)");
        if (r13.length() > this.i) goto L16;
        getMvpContext().A().Tf(r13, Ye(), r3.avatar, r3.nick);
        InputLayout r4 = this.g;
        if (r4 == null) goto L18;
        r4.setText("");
    L18:
        if (this.j == 1) goto L20;
        return;
    L20:
        if (Intrinsics.c(r13, this.k) == false) goto L30;
        InputLayout r14 = this.g;
        if (r14 == null) goto L24;
        r14.v0();
    L24:
        InputLayout r15 = this.g;
        if (r15 == null) goto L27;
        r15.d1(0);
    L27:
        this.k = "";
        return;
    L30:
        return;
    L16:
        ToastUtils.q(Xe(), x0.l(R.string.chat_text_too_long_tips, new Object[]{Integer.valueOf(this.i)}), 0);
        goto L18
    L5:
        if (r13.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.emotion.base.container.page.a
    public void Sb(@NotNull com.yy.hiyo.emotion.base.container.page.c r3) {
        Intrinsics.checkNotNullParameter(r3, "pageEntity");
        InputLayout r4 = this.g;
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        getMvpContext().r().ng();
        return;
    L10:
        return;
    L5:
        if (r4.getCurrentPageType() != 4) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.im.module.room.InputLayout.l
    public boolean cd(int r10) {
        if (R.id.et_input != r10) goto L7;
        if (com.yy.hiyo.login.base.utils.a.a(36) == false) goto L7;
    L10:
        return true;
    L7:
        if (R.id.iv_face != r10) goto L12;
        if (com.yy.hiyo.login.base.utils.a.a(37) == true) goto L10;
    L12:
        if (R.id.iv_face == r10) goto L17;
        if (R.id.iv_photo == r10) goto L17;
        if (R.id.et_input == r10) goto L17;
        if (R.id.iv_send == r10) goto L17;
    L33:
        return false;
    L17:
        if (R.id.iv_photo != r10) goto L27;
        if (uf() == false) goto L27;
        RelationInfo r11 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(Ye());
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
        if (r11.isFollow() == false) goto L23;
        com.yy.framework.core.ui.dialog.frame.f r12 = com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.im_chat_limit_image_ok_btn)).p(x0.k(R.string.im_chat_limit_image_send)).j();
    L24:
        r0.x(r12);
        getMvpContext().r().tf();
        return true;
    L23:
        r12 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.im_chat_limit_image_send), x0.k(R.string.im_chat_limit_image_follow_btn), x0.k(R.string.im_chat_limit_image_ok_btn), true, true, new c(this));
    L27:
        if (gf() == false) goto L31;
        ToastUtils.m(Xe(), R.string.tips_forbid_sendmsg_to_minor_new, 0);
        return true;
    L31:
        if (pf() == false) goto L33;
        return true;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void dc(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r8) {
        Intrinsics.checkNotNullParameter(r8, "entity");
        int r2 = r8.b;
        String r3 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r3, "entity.url");
        Bf(r2, r3, r8.e, r8.f, 2);
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void e1(@Nullable com.yy.im.module.room.data.a r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        InteractiveEmojiViewManager.INSTANCE.showView(getMvpContext().h(), r10);
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…).getUserInfo(mTargetUid)");
        getMvpContext().A().Qf(r10.a(), com.yy.im.module.room.data.b.a(r10), Ye(), r0.avatar, r0.nick);
        com.yy.im.module.room.lifecycle.a r1 = getMvpContext().N();
        long r2 = Ye();
        String r11 = com.yy.im.module.room.data.b.a(r10);
        Intrinsics.checkNotNullExpressionValue(r11, "getContentByEmojiData(data)");
        r1.c(r2, r11);
        HiidoReportVM r12 = getMvpContext().r();
        if (getMvpContext().Q().w() == false) goto L7;
        String r3 = "discoverpeople";
    L8:
        r12.jg(10, r3);
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void e7() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L7;
        com.yy.hiyo.emotion.base.g r1 = r0.getEmoticonHandler();
        if (r1 == null) goto L7;
        r1.g();
    L7:
        InputLayout r2 = this.g;
        if (r2 == null) goto L12;
        com.yy.hiyo.emotion.base.g r3 = r2.getEmoticonHandler();
        if (r3 == null) goto L12;
        r3.f();
    L12:
        InputLayout r4 = this.g;
        if (r4 == null) goto L15;
        r4.r0();
    L15:
        getMvpContext().n().ff(false);
        getMvpContext().t().Bf();
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void f3(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "emoticonView");
        if (this.h == true) goto L5;
        getMvpContext().n().ff(true);
    L5:
        getMvpContext().D().Cf(false);
        z5();
        HiidoReportVM.Nf(getMvpContext().r(), "emoji_ent", null, 2, null);
        getMvpContext().X().cf(r6, true);
        getMvpContext().p().Cf();
        if (getMvpContext().Q().A() == false) goto L9;
        this.l = Math.max(((int) (((double) w0.f()) * 0.8d)) - CommonExtensionsKt.d(400).intValue(), CommonExtensionsKt.d(100).intValue());
        getMvpContext().i().k1(this.l);
        return;
    }

    @Nullable
    public final Map<String, Object> getExtendInfo() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L7;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L7;
        return r1.getExtendInfo();
    L7:
        return null;
    }

    @Nullable
    public final Rect getRecordIconRect() {
        InputLayout r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getRecordIconRect();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m814if(@Nullable BasicGameInfo r2) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L9;
        r1.bb(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void j0() {
        getMvpContext().v().j0();
    }

    public final void jf(@Nullable GameInfo r2) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L8;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L9;
        r1.pa(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void k() {
        com.yy.framework.core.v.r().b(com.yy.appbase.a.h.a, 1);
        com.yy.im.module.room.utils.f.a.k();
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void kc(@Nullable GifSet r20) {
        if (r20 == null) goto L27;
        Gif r0 = r20.getNanoGif();
        Gif r1 = r20.getTinyGif();
        UserInfoKS r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…).getUserInfo(mTargetUid)");
        String r3 = "";
        if (r0 == null) goto L18;
        ImMsgVM r5 = getMvpContext().A();
        String r4 = r0.getUrl();
        if (r4 != null) goto L8;
        String r7 = "";
    L9:
        String r8 = r0.getUrl() + System.currentTimeMillis();
        long r9 = Ye();
        String r11 = r2.avatar;
        String r6 = r2.nick;
        if (r6 != null) goto L12;
        String r12 = "";
    L13:
        int r13 = r0.getWidth();
        int r14 = r0.getHeight();
        int r15 = r20.getType();
        if (r1 == null) goto L16;
        String r16 = r1.getUrl();
    L17:
        r5.Of("", r7, r8, r9, r11, r12, r13, r14, r15, r16, 0, 3);
        goto L18
    L16:
        r16 = "";
        goto L17
    L12:
        r12 = r6;
        goto L13
    L8:
        r7 = r4;
    L18:
        HiidoReportVM r10 = getMvpContext().r();
        if (r1 == null) goto L21;
        String r17 = r1.getUrl();
    L22:
        if (r17 == null) goto L25;
        r3 = r17;
    L25:
        r10.lf(r3);
        return;
    L21:
        r17 = null;
        goto L22
    }

    public final boolean kf() {
        return this.h;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void l7(boolean r2) {
        getMvpContext().n().ff(r2);
        getMvpContext().D().Cf(false);
    }

    public int lf() {
        return getMvpContext().Q().o();
    }

    @Override // com.yy.im.module.room.InputLayout.m
    @Nullable
    public View me(@Nullable Context r4) {
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L12;
        return null;
    L12:
        return getMvpContext().t().me(r4);
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }

    public final void mf(@Nullable InputLayout r2) {
        this.g = r2;
        if (r2 == null) goto L8;
        r2.setInputInterceptor(this);
        r2.setInputLayoutCallback(this);
        r2.setPageSelectListener(this);
        r2.setGameOperationListener(this);
        com.yy.hiyo.emotion.base.g r3 = r2.getEmoticonHandler();
        if (r3 == null) goto L7;
        r3.c(this);
    L7:
        getMvpContext().n().cf(new s(this));
    L8:
        getMvpContext().g(new b(this));
        InputLayout r4 = this.g;
        if (r4 == null) goto L11;
        r4.e1(false);
    L11:
        hf();
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void o(boolean r3, @Nullable com.yy.appbase.service.q r4) {
        if (r4 == null) goto L5;
        ((com.yy.appbase.service.n) getServiceManager().U(com.yy.appbase.service.n.class)).o(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        InteractiveEmojiViewManager.INSTANCE.release();
        InputLayout r0 = this.g;
        if (r0 == null) goto L5;
        r0.v0();
    L5:
        InputLayout r1 = this.g;
        if (r1 == null) goto L8;
        r1.setInputLayoutCallback(null);
    L8:
        InputLayout r2 = this.g;
        if (r2 == null) goto L12;
        r2.setGameOperationListener(null);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        wf((IMContext) r1);
    }

    @Override // com.yy.im.module.room.game.a
    public void q2(@NotNull com.yy.im.module.room.game.partygame.a r8) {
        Intrinsics.checkNotNullParameter(r8, "partyGame");
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L8;
        UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
        if (r1 == null) goto L8;
        String r2 = r1.nick;
        if (r2 == null) goto L8;
    L9:
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.K0;
        Bundle r4 = new Bundle();
        com.yy.hiyo.im.r r5 = (com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class);
        if (r5 == null) goto L12;
        long r6 = r5.Sh();
    L13:
        r4.putLong("uid", r6);
        r4.putString("gid", r8.b());
        r4.putString("room_name", x0.l(R.string.title_find_friend_new_channel_name, new Object[]{r2}));
        r4.putInt("discover_page_type", getMvpContext().Q().e());
        r3.setData(r4);
        com.yy.framework.core.v.r().v(r3);
        com.yy.im.module.room.game.b r7 = (com.yy.im.module.room.game.b) ServiceManagerProxy.getService(com.yy.im.module.room.game.b.class);
        if (r7 == null) goto L16;
        r7.ma(r8.b());
    L16:
        zf(1);
        return;
    L12:
        r6 = 0;
    L8:
        r2 = "";
        goto L9
    }

    public final void qf(@NotNull final GameInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "info");
        com.yy.base.logger.m.l("IMViewModel", "onDownloadSucceed mCurrSendGameInfo", new Object[0]);
        if (TeamModeHelper.isMultiMode(r8) == false) goto L5;
        getMvpContext().p().Uf(r8, new t(this, r8));
        return;
    L5:
        InputLayout r0 = this.g;
        if (r0 == null) goto L10;
        com.yy.im.module.room.game.pkgame.c r1 = r0.getGameListTab();
        if (r1 == null) goto L10;
        r1.Db(r8.gid, true);
    L10:
        InputLayout r2 = this.g;
        if (r2 == null) goto L15;
        com.yy.im.module.room.game.pkgame.c r3 = r2.getGameListTab();
        if (r3 == null) goto L15;
        r3.pa(r8);
    L15:
        IMGameVM.gg(getMvpContext().p(), r8, null, null, 6, null);
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void r5() {
        getMvpContext().p().Cf();
    }

    public final boolean sf() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L7;
        com.yy.hiyo.emotion.base.g r1 = r0.getEmoticonHandler();
        if (r1 == null) goto L7;
        return r1.i();
    L7:
        return false;
    }

    public final boolean tf() {
        InputLayout r0 = this.g;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.K0();
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void v4() {
        HiidoReportVM.Nf(getMvpContext().r(), "dialog_box", null, 2, null);
        getMvpContext().p().Cf();
    }

    public final boolean vf() {
        InputLayout r0 = this.g;
        if (r0 == null) goto L9;
        com.yy.hiyo.emotion.base.g r1 = r0.getEmoticonHandler();
        if (r1 == null) goto L9;
        if (r1.i() != true) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L19;
        InputLayout r3 = this.g;
        if (r3 == null) goto L16;
        com.yy.hiyo.emotion.base.g r4 = r3.getEmoticonHandler();
        if (r4 == null) goto L16;
        r4.f();
    L16:
        getMvpContext().n().ff(false);
    L17:
        getMvpContext().D().Cf(false);
        return true;
    L19:
        InputLayout r5 = this.g;
        if (r5 != null) goto L22;
    L24:
        boolean r6 = false;
    L25:
        if (r6 == false) goto L31;
        InputLayout r7 = this.g;
        if (r7 == null) goto L29;
        r7.r0();
    L29:
        getMvpContext().p().Cf();
        goto L17
    L31:
        if (getMvpContext().p().tg() == false) goto L33;
        return true;
    L33:
        Af();
        return false;
    L22:
        if (r5.J0() != true) goto L24;
        r6 = true;
    L9:
        r2 = false;
        goto L10
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void w(@Nullable com.yy.appbase.service.p r5) {
        if (this.f != null) goto L8;
        if (r5 == null) goto L6;
        a r0 = new a(r5);
    L7:
        this.f = r0;
        goto L8
    L6:
        r0 = null;
    L8:
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L14;
        com.yy.hiyo.camera.base.a r7 = (com.yy.hiyo.camera.base.a) r6.U(com.yy.hiyo.camera.base.a.class);
        if (r7 == null) goto L15;
        r7.nj("FTImSelectImage", 5, 1, this.f);
        return;
    L15:
        return;
    }

    public void wf(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        r3.Q();
        if (r3.Q().q() == 1) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.e(r3.Q().v()) == true) goto L9;
        Df(r3.Q().q(), r3.Q().v());
        return;
    }

    public final void xf(int r2) {
        InputLayout r0 = this.g;
        if (r0 == null) goto L6;
        r0.T0(r2);
        return;
    }

    @Override // com.yy.im.module.room.game.a
    public void y6(@Nullable final GameInfo r10, final int r11, final int r12, final int r13, final boolean r14) {
        com.yy.base.logger.m.l("MessagePage", "sendGameInvite!", new Object[0]);
        if (r10 != null) goto L7;
        zf(2);
        return;
    L7:
        if (com.yy.base.utils.network.g.N(Xe()) == true) goto L10;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        zf(2);
        return;
    L10:
        getMvpContext().p().og(r10);
        getMvpContext().p().cg(r10, true);
        if (getMvpContext().p().nf(r10.getGid()) == true) goto L14;
        zf(2);
        return;
    L14:
        com.yy.base.taskexecutor.u.W(new u(this, r10, r13, r12, r11, r14));
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void z5() {
    }
}
