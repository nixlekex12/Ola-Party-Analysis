package com.yy.hiyo.channel.component.spaceroomprofile;

import android.annotation.SuppressLint;
import android.util.Log;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class h extends com.yy.framework.core.ui.l {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final String b;

    @NotNull
    private final AbsChannelWindow c;

    @Nullable
    private f0 d;

    public static final class a implements i {
        final /* synthetic */ h a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.spaceroomprofile.h$a$a, reason: collision with other inner class name */
        public static final class C1362a implements IAppCallGameCallback {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            C1362a(String r1, long r2, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
            public void onCallback(@NotNull String r12) {
                Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
                com.yy.base.logger.m.l("SpaceRoomProfileCardPanel", "followClick data: " + r12, new Object[0]);
                JSONObject r0 = new JSONObject(r12);     // Catch: Exception -> L10
                int r13 = r0.optInt("stateOne", 3);     // Catch: Exception -> L10
                int r2 = r0.optInt("stateTwo", 3);     // Catch: Exception -> L10
                long r7 = r0.optLong("placeNumOne", -1);     // Catch: Exception -> L10
                long r4 = r0.optLong("placeNumTwo", -1);     // Catch: Exception -> L10
                com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "householder_follow_click").p("room_id", this.a).p("follow_status", String.valueOf(r13)).p("followed_status", String.valueOf(r2)).p("other_uid", String.valueOf(this.b)).p("game_id", this.c);     // Catch: Exception -> L10
                if (r13 != 2) goto L6;
                r1.p("follow_seat_id", String.valueOf(r7));     // Catch: Exception -> L10
            L6:
                if (r2 != 2) goto L8;
                r1.p("followed_seat_id", String.valueOf(r4));     // Catch: Exception -> L10
            L8:
                com.yy.yylite.commonbase.hiido.i.O(r1);     // Catch: Exception -> L10
                return;
            L10:
                e = move-exception;
                com.yy.base.logger.m.d("SpaceRoomProfileCardPanel", "followClick error: " + Log.getStackTraceString(e), new Object[0]);
            }
        }

        public static final class b implements IAppCallGameCallback {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            b(String r1, long r2, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
            public void onCallback(@NotNull String r12) {
                Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
                com.yy.base.logger.m.l("SpaceRoomProfileCardPanel", "messageFollowClick data: " + r12, new Object[0]);
                JSONObject r0 = new JSONObject(r12);     // Catch: Exception -> L10
                int r13 = r0.optInt("stateOne", 3);     // Catch: Exception -> L10
                int r2 = r0.optInt("stateTwo", 3);     // Catch: Exception -> L10
                long r7 = r0.optLong("placeNumOne", -1);     // Catch: Exception -> L10
                long r4 = r0.optLong("placeNumTwo", -1);     // Catch: Exception -> L10
                com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "message_click").p("room_id", this.a).p("follow_status", String.valueOf(r13)).p("followed_status", String.valueOf(r2)).p("other_uid", String.valueOf(this.b)).p("game_id", this.c);     // Catch: Exception -> L10
                if (r13 != 2) goto L6;
                r1.p("follow_seat_id", String.valueOf(r7));     // Catch: Exception -> L10
            L6:
                if (r2 != 2) goto L8;
                r1.p("followed_seat_id", String.valueOf(r4));     // Catch: Exception -> L10
            L8:
                com.yy.yylite.commonbase.hiido.i.O(r1);     // Catch: Exception -> L10
                return;
            L10:
                e = move-exception;
                com.yy.base.logger.m.d("SpaceRoomProfileCardPanel", "messageFollowClick error: " + Log.getStackTraceString(e), new Object[0]);
            }
        }

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.spaceroomprofile.i
        public void a(@NotNull String r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "cid");
            ((IGamePlayPresenter) h.U(this.a).getPresenter(IGamePlayPresenter.class)).getRoleState(com.yy.appbase.account.b.n(), r9, new C1362a(r8, r9, r11));
        }

        @Override // com.yy.hiyo.channel.component.spaceroomprofile.i
        public void b() {
            h.V(this.a, true);
        }

        @Override // com.yy.hiyo.channel.component.spaceroomprofile.i
        public void c(@NotNull String r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "cid");
            ((IGamePlayPresenter) h.U(this.a).getPresenter(IGamePlayPresenter.class)).getRoleState(com.yy.appbase.account.b.n(), r9, new b(r8, r9, r11));
        }
    }

    public h(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4, @NotNull String r5, @NotNull AbsChannelWindow r6) {
        Intrinsics.checkNotNullParameter(r4, "mMvpContext");
        Intrinsics.checkNotNullParameter(r5, "mCid");
        Intrinsics.checkNotNullParameter(r6, "mWindow");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        this.c = r6;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        FragmentActivity r7 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "mMvpContext.context");
        f0 r1 = new f0(r7, r5, new a(this), r6);
        this.d = r1;
        setContent(r1, r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c U(h r0) {
        return r0.a;
    }

    public static final /* synthetic */ void V(h r0, boolean r1) {
        r0.hide(r1);
    }

    public final void W() {
        this.c.getPanelLayer().xc(this, true);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        f0 r0 = this.d;
        if (r0 == null) goto L6;
        r0.s();
        return;
    }
}
