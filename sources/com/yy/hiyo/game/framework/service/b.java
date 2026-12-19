package com.yy.hiyo.game.framework.service;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.GameDialogType;
import com.yy.hiyo.game.service.bean.DialogOption;
import com.yy.hiyo.game.service.g;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b implements g {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;

    @Nullable
    private GameDialogType b;

    @NotNull
    private final h c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.service.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1865b implements x {
        final /* synthetic */ com.yy.hiyo.game.service.bean.g a;
        final /* synthetic */ Ref$BooleanRef b;
        final /* synthetic */ b c;
        final /* synthetic */ DialogOption d;
        final /* synthetic */ IComGameCallAppCallBack e;

        C1865b(com.yy.hiyo.game.service.bean.g r1, Ref$BooleanRef r2, b r3, DialogOption r4, IComGameCallAppCallBack r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            if (this.a.h() != GameDialogType.VerUpgrade) goto L5;
        L12:
            boolean r1 = false;
            if (this.b.element == false) goto L19;
            Intent r0 = new Intent("android.intent.action.VIEW");
            r0.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + this.c.getEnv().getContext().getPackageName()));
            r0.setPackage("com.android.vending");
            this.c.getEnv().getContext().startActivity(r0);     // Catch: Exception -> L17
        L31:
            this.d.setOption(1);
            IComGameCallAppCallBack r2 = this.e;
            if (r2 == null) goto L38;
        L11:
            r2.callGame(this.d);
            return;
        L38:
            return;
        L17:
            e = move-exception;
            com.yy.base.logger.m.d("GameComposeService", "startActivity exception", new Object[0]);
            e.printStackTrace();
            goto L31
        L19:
            Message r3 = Message.obtain();
            r3.what = com.yy.appbase.a.t;
            r3.getData().putString("auto_download", this.a.d());
            r3.getData().putString("source", "2");
            j r4 = ((l) ServiceManagerProxy.getService(l.class)).T0();
            if (r4 == null) goto L28;
            com.yy.hiyo.channel.base.service.plugin.a r5 = r4.R2();
            if (r5 == null) goto L28;
            ChannelPluginData r6 = r5.yf();
            if (r6 == null) goto L28;
            if (r6.isParty3D() != true) goto L28;
            r1 = true;
        L28:
            if (r1 == false) goto L30;
            v.r().a(com.yy.appbase.a.d.d1);
        L30:
            v.r().v(r3);
            b.c(this.c, this.a.d(), true);
            goto L31
        L5:
            if (this.a.h() == GameDialogType.AppUpgrade) goto L7;
        L9:
            this.d.setOption(1);
            r2 = this.e;
            if (r2 != null) goto L11;
            return;
        L7:
            if (this.b.element == false) goto L9;
            goto L9
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            b.c(this.c, this.a.d(), false);
            this.d.setOption(0);
            IComGameCallAppCallBack r0 = this.e;
            if (r0 == null) goto L6;
            r0.callGame(this.d);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.c = new h(r2.getContext());
    }

    public static /* synthetic */ void b(b r0, DialogInterface r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ void c(b r0, String r1, boolean r2) {
        r0.f(r1, r2);
    }

    private final int d(String r7) {
        GameInfo r0 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(r7);
        if (r0 != null) goto L28;
        com.yy.base.logger.m.l("GameComposeService", r7 + " gameInfo is null", new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L7;
        ToastUtils.n(this.a.getContext(), r7 + " gameInfo is null");
    L7:
        return 0;
    L28:
        com.yy.hiyo.game.framework.download.version.g r8 = GameVersion.a.E(r7);     // Catch: Exception -> L24
        if (r8 != null) goto L11;
        return 1;
    L11:
        if (TextUtils.isEmpty(r8.o()) == false) goto L13;
        return 1;
    L13:
        if (TextUtils.isEmpty(r0.getModulerVer()) == true) goto L33;
        String r3 = r8.o();     // Catch: Exception -> L24
        if (r3 != null) goto L17;
        r3 = "0";
    L17:
        Integer r4 = Integer.valueOf(r3);     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r4, "valueOf(localGame.getVersion() ?: \"0\")");     // Catch: Exception -> L24
        int r5 = r4.intValue();     // Catch: Exception -> L24
        Integer r6 = Integer.valueOf(r0.getModulerVer());     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r6, "valueOf(gameInfo.modulerVer)");     // Catch: Exception -> L24
        if (r5 < r6.intValue()) goto L34;
        com.yy.base.logger.m.l("GameComposeService", "没有最新版本可以更新 local:" + r8.o() + " gv:" + r0.getModulerVer(), new Object[0]);     // Catch: Exception -> L24
        if (com.yy.base.utils.g.e() == false) goto L30;
        ToastUtils.n(this.a.getContext(), "该游戏版本已经是客户端版本支持的最大游戏版本,需要更新客户端");     // Catch: Exception -> L24
        return 2;
    L30:
        return 2;
    L34:
        return 1;
    L33:
        return 1;
    L24:
        e = move-exception;
        com.yy.base.logger.m.d("GameComposeService", "checkHaveNewGame e:" + e, new Object[0]);
        return 1;
    }

    private final com.yy.yylite.commonbase.hiido.a e(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    private final void f(String r4, boolean r5) {
        if (r5 == false) goto L4;
        String r6 = "1";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(e("20028823").p("function_id", "upgrade_button_click").p("game_id", r4).p("popup_button_type", r6));
        return;
    L4:
        r6 = "0";
        goto L5
    }

    private final void h(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.i.O(e("20028823").p("function_id", "upgrade_popup_show").p("game_id", r4).p("upgrade_popup_sources", r5).p("goods_id", r6));
    }

    private static final void i(b r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b = null;
    }

    @Override // com.yy.hiyo.game.service.g
    public void J9(@NotNull com.yy.hiyo.game.service.bean.g r9, @Nullable IComGameCallAppCallBack r10) {
        Intrinsics.checkNotNullParameter(r9, "info");
        Ref$BooleanRef r3 = new Ref$BooleanRef();
        DialogOption r5 = new DialogOption();
        r5.setOption(-1);
        if (this.c.m() == false) goto L13;
        if (this.b != r9.h()) goto L13;
        com.yy.base.logger.m.l("GameComposeService", "同样的dialog正在显示", new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L9;
        ToastUtils.n(this.a.getContext(), "同样的dialog正在显示");
    L9:
        if (r10 == null) goto L51;
        r10.callGame(r5);
        return;
    L51:
        return;
    L13:
        if (r9.h() != GameDialogType.VerUpgrade) goto L15;
    L16:
        int r0 = d(r9.d());
        if (r0 != 0) goto L22;
        if (r10 == null) goto L52;
        r10.callGame(r5);
        return;
    L52:
        return;
    L22:
        if (r9.h() != GameDialogType.AppUpgrade) goto L27;
        if (r0 == 2) goto L27;
        if (r10 == null) goto L53;
        r10.callGame(r5);
        return;
    L53:
        return;
    L27:
        if (r0 != 2) goto L29;
        r3.element = true;
    L29:
        h(r9.d(), r9.f(), r9.e());
    L30:
        this.c.a();
        this.b = r9.h();
        e0 r1 = new e0();
        r1.p(false);
        r1.u(false);
        if (TextUtils.isEmpty(r9.g()) == true) goto L34;
        r1.w(r9.g());
    L34:
        if (r3.element == false) goto L36;
        String r2 = x0.k(R.string.content_dialog_upload_app_confirm);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.conte…ialog_upload_app_confirm)");
    L37:
        r1.q(r2);
        if (r3.element == false) goto L40;
        String r4 = x0.k(R.string.update_btn_desc);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.update_btn_desc)");
    L41:
        r1.s(r4);
        if (r3.element == false) goto L46;
        String r6 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.cancel)");
    L44:
        r1.o(r6);
    L49:
        r1.n(new C1865b(r9, r3, this, r5, r10));
        r1.t(new com.yy.hiyo.game.framework.service.a(this));
        this.c.x(r1);
        return;
    L46:
        if (TextUtils.isEmpty(r9.a()) == true) goto L48;
        r6 = r9.a();
        goto L44
    L48:
        r1.f();
        goto L49
    L40:
        r4 = r9.b();
        goto L41
    L36:
        r2 = r9.c();
        goto L37
    L15:
        if (r9.h() != GameDialogType.AppUpgrade) goto L30;
        goto L16
    }

    @NotNull
    public final m getEnv() {
        return this.a;
    }
}
