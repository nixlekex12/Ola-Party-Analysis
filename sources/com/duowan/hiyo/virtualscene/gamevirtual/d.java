package com.duowan.hiyo.virtualscene.gamevirtual;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.gamevirtual.bean.SoloUserInfo;
import com.duowan.hiyo.virtualscene.module.GameMessagePresent;
import com.duowan.hiyo.virtualscene.module.dressup.DressPresent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.soloshow.EnterShowInfo;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.appbase.virtualgameaction.VirtualGameAction;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.GamePhotoOption;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d implements com.duowan.hiyo.virtualscene.c {

    @NotNull
    private final VirtualSceneMvpContext a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;

        public a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = w1.b0(this.a.l().getContext(), "").getAbsolutePath() + File.separator + "gameTakePhoto" + System.currentTimeMillis();
            GamePhotoOption r1 = new GamePhotoOption();
            r1.getSavePhotoOption().setPhotoSavePath(r0);
            String r2 = com.yy.base.utils.json.a.o(r1);
            if (u.O() == false) goto L5;
            GameMessagePresent r3 = (GameMessagePresent) this.a.l().getPresenter(GameMessagePresent.class);
            Intrinsics.checkNotNullExpressionValue(r2, "json");
            r3.bf(r2, AppNotifyGameDefine.OpenPhotoPageNotify);
            return;
        L5:
            u.W(new b(this.a, r2));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ String b;

        public b(d r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameMessagePresent r0 = (GameMessagePresent) this.a.l().getPresenter(GameMessagePresent.class);
            Intrinsics.checkNotNullExpressionValue(this.b, "json");
            r0.bf(this.b, AppNotifyGameDefine.OpenPhotoPageNotify);
        }
    }

    public d(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
    }

    public static /* synthetic */ void i(d r0) {
        n(r0);
    }

    public static /* synthetic */ void j(d r0) {
        m(r0);
    }

    public static /* synthetic */ void k(d r0) {
        o(r0);
    }

    private static final void m(d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((GameMessagePresent) r2.a.getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.openDiyMain);
    }

    private static final void n(d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((GameMessagePresent) r2.a.getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.OpenDressPageNotify);
    }

    private static final void o(d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((GameMessagePresent) r2.a.getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.OpenPvpNotify);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void a(long r8) {
        SoloUserInfo r6 = new SoloUserInfo(r8, 0, 2, null);
        GameMessagePresent r9 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r10 = com.yy.base.utils.json.a.o(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "toJson(userInfo)");
        r9.bf(r10, AppNotifyGameDefine.OpenFashionShowNotify);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void appCallGameWithCallback(@NotNull String r3, @NotNull AppNotifyGameDefine r4, @NotNull IAppCallGameCallback r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "callback");
        ((GameMessagePresent) this.a.getPresenter(GameMessagePresent.class)).af(r3, r4, r5);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void b() {
        u.q(new com.duowan.hiyo.virtualscene.gamevirtual.a(this));
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void c() {
        u.q(new c(this));
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void d(@NotNull String r3, @NotNull AppNotifyGameDefine r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "baseGameNotify");
        ((GameMessagePresent) this.a.getPresenter(GameMessagePresent.class)).bf(r3, r4);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void e(long r8) {
        SoloUserInfo r6 = new SoloUserInfo(r8, 0, 2, null);
        GameMessagePresent r9 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r10 = com.yy.base.utils.json.a.o(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "toJson(userInfo)");
        r9.bf(r10, AppNotifyGameDefine.OpenAssetsShowNotify);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void f(long r2, int r4) {
        SoloUserInfo r0 = new SoloUserInfo(r2, r4);
        GameMessagePresent r3 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r5 = com.yy.base.utils.json.a.o(r0);
        Intrinsics.checkNotNullExpressionValue(r5, "toJson(userInfo)");
        r3.bf(r5, AppNotifyGameDefine.ChangeFashionViewStateNotify);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void g(@NotNull EnterShowType r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r5, "token");
        EnterShowInfo r0 = new EnterShowInfo(r2.getValue(), r3, r5);
        GameMessagePresent r4 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r6 = com.yy.base.utils.json.a.o(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "toJson(showInfo)");
        r4.bf(r6, AppNotifyGameDefine.PlayEnterShowNotify);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void gen3dAvatarAndScene() {
        DressPresent.qf((DressPresent) this.a.getPresenter(DressPresent.class), null, 1, null);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void getRoleState(long r3, long r5, @Nullable IAppCallGameCallback r7) {
        if (r7 == null) goto L5;
        JSONObject r0 = new JSONObject();
        r0.put("uidOne", r3);
        r0.put("uidTwo", r5);
        GameMessagePresent r4 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "requestParams.toString()");
        r4.af(r6, AppNotifyGameDefine.GET_ROLE_STATE_FOR_STAT, r7);
        return;
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void h() {
        ((GameMessagePresent) this.a.getPresenter(GameMessagePresent.class)).bf("{}", AppNotifyGameDefine.OnPvpVoucherChange);
    }

    @NotNull
    public final VirtualSceneMvpContext l() {
        return this.a;
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void onBackKeyPressed() {
        ((GameMessagePresent) this.a.getPresenter(GameMessagePresent.class)).bf("{}", AppNotifyGameDefine.OnBackKeyPressed);
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void openPhotoMode() {
        if (u.O() == false) goto L5;
        u.S(new a(this));
        return;
    L5:
        String r0 = w1.b0(l().getContext(), "").getAbsolutePath() + File.separator + "gameTakePhoto" + System.currentTimeMillis();
        GamePhotoOption r1 = new GamePhotoOption();
        r1.getSavePhotoOption().setPhotoSavePath(r0);
        String r2 = com.yy.base.utils.json.a.o(r1);
        if (u.O() == false) goto L8;
        GameMessagePresent r3 = (GameMessagePresent) l().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r2, "json");
        r3.bf(r2, AppNotifyGameDefine.OpenPhotoPageNotify);
        return;
    L8:
        u.W(new b(this, r2));
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void openPvp() {
        u.q(new com.duowan.hiyo.virtualscene.gamevirtual.b(this));
    }

    @Override // com.duowan.hiyo.virtualscene.c
    public void playAction(long r8, long r10, int r12) {
        VirtualGameAction r6 = new VirtualGameAction(r8, r10, r12);
        GameMessagePresent r9 = (GameMessagePresent) this.a.getPresenter(GameMessagePresent.class);
        String r11 = com.yy.base.utils.json.a.o(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "toJson(info)");
        r9.bf(r11, AppNotifyGameDefine.PlayActionNotify);
    }
}
