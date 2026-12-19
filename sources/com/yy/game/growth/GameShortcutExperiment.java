package com.yy.game.growth;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameShortCutConfig;
import com.yy.hiyo.game.base.singlegame.SingleGamePref;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameShortcutExperiment extends AbsExperiment {

    @NotNull
    public static final a m = null;

    @Nullable
    private Boolean l;

    @GrowthExperimentCreator
    public static final class GameShortcutExperimentCreator extends com.yy.appbase.growth.d {
        public GameShortcutExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new GameShortcutExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ com.yy.hiyo.game.framework.module.growth.b a;
        final /* synthetic */ GameShortcutExperiment b;
        final /* synthetic */ int c;
        final /* synthetic */ GameInfo d;
        final /* synthetic */ String e;

        b(com.yy.hiyo.game.framework.module.growth.b r1, GameShortcutExperiment r2, int r3, GameInfo r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public static /* synthetic */ void a(Bitmap r0, String r1, GameInfo r2, com.yy.hiyo.game.framework.module.growth.b r3, GameShortcutExperiment r4, String r5) {
            d(r0, r1, r2, r3, r4, r5);
        }

        public static /* synthetic */ void b(GameShortcutExperiment r0, Bitmap r1, int r2, GameInfo r3, com.yy.hiyo.game.framework.module.growth.b r4, String r5) {
            c(r0, r1, r2, r3, r4, r5);
        }

        private static final void c(final GameShortcutExperiment r8, Bitmap r9, int r10, final GameInfo r11, final com.yy.hiyo.game.framework.module.growth.b r12, final String r13) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            final Bitmap r2 = GameShortcutExperiment.X(r8, r9, r10);
            final String r3 = GameShortcutExperiment.Y(r8, r11);
            com.yy.base.taskexecutor.u.W(new u(r2, r3, r11, r12, r8, r13));
        }

        private static final void d(Bitmap r3, String r4, GameInfo r5, com.yy.hiyo.game.framework.module.growth.b r6, GameShortcutExperiment r7, String r8) {
            Intrinsics.checkNotNullParameter(r3, "$cutBitmap");
            Intrinsics.checkNotNullParameter(r4, "$uri");
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Bundle r0 = new Bundle();
            r0.putParcelable("iconBmp", r3);
            r0.putString(RemoteMessageConst.Notification.URL, r4);
            r0.putString("title", r5.getGname());
            r0.putString("shortcut_id", r5.gid);
            Message r9 = new Message();
            r9.what = com.yy.framework.core.d.MSG_SEND_SHORTCUT_TO_DESKTOP;
            r9.setData(r0);
            Object r10 = com.yy.framework.core.v.r().n(r9);
            com.yy.base.logger.m.l("GameShortcutExperiment", "createShortCut gid: %s, sendSuccess: %s", new Object[]{r5.gid, r10});
            if ((r10 instanceof Boolean) == true) goto L5;
        L9:
            GameShortcutExperiment.Z(r7, r5, r8, r6);
            return;
        L5:
            if (((Boolean) r10).booleanValue() == false) goto L9;
            if (r6 == null) goto L8;
            r6.K();
        L8:
            SingleGamePref.setBoolean("has_clicked_add_shortcut" + r5.gid, true);
            String r11 = x0.k(R.string.game_shortcut_add_toast_description);
            Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.game_…ut_add_toast_description)");
            GameShortcutExperiment.a0(r7, r11, true);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_add_success_show").p("gid", r5.gid).p("trigger_type", r8));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.c("GameShortcutExperiment", "loadBitmap", r4, new Object[0]);
            com.yy.hiyo.game.framework.module.growth.b r5 = this.a;
            if (r5 == null) goto L6;
            r5.a();
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r9) {
            if (r9 != null) goto L7;
            com.yy.base.logger.m.d("GameShortcutExperiment", "loadBitmap is null", new Object[0]);
            com.yy.hiyo.game.framework.module.growth.b r10 = this.a;
            if (r10 == null) goto L9;
            r10.a();
            return;
        L9:
            return;
        L7:
            final GameShortcutExperiment r1 = this.b;
            final int r3 = this.c;
            final GameInfo r4 = this.d;
            final com.yy.hiyo.game.framework.module.growth.b r5 = this.a;
            final String r6 = this.e;
            com.yy.base.taskexecutor.u.q(new t(r1, r9, r3, r4, r5, r6));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.hiyo.mixmodule.shortcut.a.InterfaceC2106a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ GameShortcutExperiment c;
        final /* synthetic */ com.yy.hiyo.game.framework.module.growth.b d;
        final /* synthetic */ boolean e;

        c(String r1, String r2, GameShortcutExperiment r3, com.yy.hiyo.game.framework.module.growth.b r4, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.mixmodule.shortcut.a.InterfaceC2106a
        public void a() {
            GameShortcutExperiment.W(this.c, this.a, this.b, this.d);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_pop_create_click").p("gid", this.a).p("trigger_type", this.b));
        }

        @Override // com.yy.hiyo.mixmodule.shortcut.a.InterfaceC2106a
        public void b() {
            if (this.e == false) goto L8;
            SingleGamePref.setLong("has_close_add_shortcut" + this.a, Long.valueOf(System.currentTimeMillis()));
            com.yy.hiyo.game.framework.module.growth.b r0 = this.d;
            if (r0 == null) goto L7;
            r0.b();
        L7:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_pop_exit_click").p("gid", this.a).p("trigger_type", this.b));
            return;
        L8:
            ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.Y0(), "");
        }

        @Override // com.yy.hiyo.mixmodule.shortcut.a.InterfaceC2106a
        public void c() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_pop_close_click").p("gid", this.a).p("trigger_type", this.b));
        }
    }

    public static final class d extends ClickableSpan {
        final /* synthetic */ Ref$ObjectRef<i0> a;
        final /* synthetic */ GameShortcutExperiment b;
        final /* synthetic */ GameInfo c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.growth.b f;

        d(Ref$ObjectRef<i0> r1, GameShortcutExperiment r2, GameInfo r3, String r4, com.yy.hiyo.game.framework.module.growth.b r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "widget");
            i0 r5 = this.a.element;
            if (r5 == null) goto L5;
            r5.c();
        L5:
            GameShortcutExperiment.W(this.b, this.c.gid, this.d, this.f);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_permission_try_click").p("gid", this.c.gid).p("trigger_type", this.d));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            super.updateDrawState(r2);
            r2.setColor(com.yy.base.utils.i.e("#3371FF"));
            r2.setUnderlineText(false);
            r2.clearShadowLayer();
        }
    }

    public static final class e implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.hiyo.game.framework.module.growth.b a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ String c;
        final /* synthetic */ GameShortcutExperiment d;

        e(com.yy.hiyo.game.framework.module.growth.b r1, GameInfo r2, String r3, GameShortcutExperiment r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.game.framework.module.growth.b r0 = this.a;
            if (r0 == null) goto L5;
            r0.b();
        L5:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_permission_cancle").p("gid", this.b.gid).p("trigger_type", this.c));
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
            com.yy.hiyo.game.framework.module.growth.b r0 = this.a;
            if (r0 == null) goto L5;
            r0.b();
        L5:
            Context r1 = this.d.q();
            if ((r1 instanceof Activity) == false) goto L9;
            com.yy.appbase.permission.helper.e.c((Activity) r1);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_permission_setting").p("gid", this.b.gid).p("trigger_type", this.c));
            return;
        }
    }

    static {
        m = new a(null);
    }

    public GameShortcutExperiment() {
    }

    public static /* synthetic */ void S(View r0) {
        p0(r0);
    }

    public static /* synthetic */ void T(com.yy.hiyo.game.framework.module.growth.b r0, DialogInterface r1) {
        n0(r0, r1);
    }

    public static /* synthetic */ void U(GamePlayInfoDBBean r0) {
        c0(r0);
    }

    public static /* synthetic */ void V(GameShortcutExperiment r0, View r1) {
        q0(r0, r1);
    }

    public static final /* synthetic */ void W(GameShortcutExperiment r0, String r1, String r2, com.yy.hiyo.game.framework.module.growth.b r3) {
        r0.d0(r1, r2, r3);
    }

    public static final /* synthetic */ Bitmap X(GameShortcutExperiment r0, Bitmap r1, int r2) {
        return r0.e0(r1, r2);
    }

    public static final /* synthetic */ String Y(GameShortcutExperiment r0, GameInfo r1) {
        return r0.k0(r1);
    }

    public static final /* synthetic */ void Z(GameShortcutExperiment r0, GameInfo r1, String r2, com.yy.hiyo.game.framework.module.growth.b r3) {
        r0.m0(r1, r2, r3);
    }

    public static final /* synthetic */ void a0(GameShortcutExperiment r0, String r1, boolean r2) {
        r0.o0(r1, r2);
    }

    private final boolean b0(GameShortCutConfig r20, String r21) {
        GameShortCutConfig.Condition r1 = r20.getGameCondition(r21);
        String r5 = "GameShortcutExperiment";
        if (r1 != null) goto L5;
    L43:
        boolean r2 = false;
    L44:
        if (r2 == false) goto L61;
        long r3 = SingleGamePref.getLong("has_close_add_shortcut" + r21, 0);
        long r10 = s1.a.a((long) r20.getDialogDays());
        long r12 = System.currentTimeMillis();
        long r13 = r12 - r3;
        com.yy.base.logger.m.l(r5, "checkMatchConfig lastClose: %d, cur: %d, threeDay: %d, dif: %d", new Object[]{Long.valueOf(r3), Long.valueOf(r12), Long.valueOf(r10), Long.valueOf(r13)});
        if (r13 <= r10) goto L48;
        boolean r4 = true;
    L49:
        if (r4 == false) goto L61;
        if (SingleGamePref.getBoolean("has_clicked_add_shortcut" + r21, false) == false) goto L65;
        Object r0 = com.yy.framework.core.v.r().m(com.yy.framework.core.d.MSG_CHECK_SHORTCUT_EXIST, r21);
        if ((r0 instanceof Boolean) == false) goto L55;
        Boolean r6 = (Boolean) r0;
    L57:
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L66;
        return false;
    L66:
        return true;
    L55:
        r6 = null;
        goto L57
    L65:
        return true;
    L48:
        r4 = false;
    L61:
        return false;
    L5:
        if (r1.getCount() <= 0) goto L7;
    L9:
        com.yy.hiyo.game.kvomodule.b r11 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r11 == null) goto L12;
        List<GamePlayInfoDBBean> r14 = r11.v();
    L13:
        if (r14 == null) goto L43;
        ArrayList r15 = new ArrayList(r11.v());
        long r16 = System.currentTimeMillis();
        final GamePlayInfoDBBean r17 = r11.N();
        if (r17 != null) goto L17;
        int r18 = 0;
    L19:
        if (r17 != null) goto L21;
        long r19 = 0;
    L22:
        if (r17 != null) goto L24;
    L26:
        Iterator r7 = r15.iterator();
    L28:
        if (r7.hasNext() == false) goto L38;
        GamePlayInfoDBBean r8 = (GamePlayInfoDBBean) r7.next();
        if (Intrinsics.c(r8, r17) == true) goto L37;
        if (Intrinsics.c(r8.c(), r21) == false) goto L37;
        if (s1.r(r16, r8.g()) == false) goto L37;
        r18 = r18 + 1;
        r19 = r19 + ((long) ((int) (r8.e() / ((long) 60000))));
    L37:
        r5 = r5;
        goto L28
    L38:
        r5 = r5;
        com.yy.base.logger.m.l(r5, "checkMatchConfig %s, count: %d, time: %d", new Object[]{r1, Integer.valueOf(r18), Long.valueOf(r19)});
        if (r18 < r1.getCount()) goto L41;
    L42:
        r2 = true;
        goto L44
    L41:
        if (r19 < r1.getTime()) goto L43;
    L24:
        if (com.yy.base.g.f == false) goto L26;
        com.yy.base.taskexecutor.u.q(new q(r17));
        goto L26
    L21:
        r19 = (r16 - r11.N().g()) / ((long) 60000);
        goto L22
    L17:
        r18 = 1;
        goto L19
    L12:
        r14 = null;
        goto L13
    L7:
        if (r1.getTime() > 0) goto L9;
        goto L9
    }

    private static final void c0(GamePlayInfoDBBean r0) {
    }

    private final void d0(String r11, String r12, com.yy.hiyo.game.framework.module.growth.b r13) {
        if (r11 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L15;
        com.yy.base.logger.m.d("GameShortcutExperiment", "createGameCut gid is empty", new Object[0]);
        if (r13 == null) goto L43;
        r13.a();
        return;
    L43:
        return;
    L15:
        GameInfo r8 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r11);
        if (r8 != null) goto L21;
        if (r13 == null) goto L19;
        r13.a();
    L19:
        com.yy.base.logger.m.d("GameShortcutExperiment", "createGameCut gid is empty gid: %s", new Object[]{r11});
        return;
    L21:
        Object r14 = com.yy.framework.core.v.r().m(com.yy.framework.core.d.MSG_CHECK_SHORTCUT_EXIST, r11);
        if ((r14 instanceof Boolean) == false) goto L24;
        Boolean r15 = (Boolean) r14;
    L26:
        if (Intrinsics.c(r15, Boolean.TRUE) == false) goto L31;
        if (r13 == null) goto L29;
        r13.K();
    L29:
        SingleGamePref.setBoolean("has_clicked_add_shortcut" + r8.gid, true);
        String r16 = x0.k(R.string.game_shortcut_exist_toast_description);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.game_…_exist_toast_description)");
        o0(r16, false);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_added_show").p("gid", r8.gid).p("trigger_type", r12));
        return;
    L31:
        Activity r17 = p();
        if (r17 != null) goto L34;
    L41:
        m0(r8, r12, r13);
        return;
    L34:
        if (com.yy.appbase.permission.helper.e.h(r17) == false) goto L41;
        int r18 = w0.d(48.0f);
        String r0 = r8.getIconUrl();
        if (TextUtils.isEmpty(r0) == false) goto L39;
        r0 = r8.getImIconUrl();
    L39:
        com.yy.base.imageloader.g.I(com.yy.base.g.b, r0, new b(r13, this, r18, r8, r12), r18, r18);
        return;
    L24:
        r15 = null;
        goto L26
    L5:
        if (r11.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    private final Bitmap e0(Bitmap r8, int r9) {
        int r0 = (int) (((double) r9) * 0.39d);
        BitmapFactory.Options r1 = new BitmapFactory.Options();
        r1.outWidth = r0;
        r1.outHeight = r0;
        Bitmap r2 = com.yy.base.memoryrecycle.b.l(q().getResources(), R.drawable.short_cut_corner);
        Bitmap r3 = x1.E(r2, r0, r0);
        Bitmap r10 = x1.E(r8, r9, r9);
        Canvas r4 = new Canvas(r10);
        int r5 = r9 - r0;
        r4.drawBitmap(r3, new Rect(0, 0, r0, r0), new Rect(r5, r5, r9, r9), null);
        r4.save();
        r4.restore();
        r2.recycle();
        r3.recycle();
        Intrinsics.checkNotNullExpressionValue(r10, "cutBitmap");
        return r10;
    }

    private final void f0(Message r4) {
        Bundle r0 = r4.getData();
        if (r0 == null) goto L10;
        String r1 = r0.getString("gameId");
        String r2 = r0.getString("trigger_type");
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.game.framework.module.growth.b) == false) goto L7;
        com.yy.hiyo.game.framework.module.growth.b r6 = (com.yy.hiyo.game.framework.module.growth.b) r5;
    L8:
        d0(r1, r2, r6);
        return;
    L7:
        r6 = null;
        goto L8
    }

    private final void g0(Message r11, boolean r12) {
        Object r0 = r11.obj;
        GameShortCutConfig r2 = null;
        if ((r0 instanceof com.yy.hiyo.game.framework.module.growth.b) == false) goto L5;
        com.yy.hiyo.game.framework.module.growth.b r9 = (com.yy.hiyo.game.framework.module.growth.b) r0;
    L6:
        if (r12 == false) goto L8;
    L12:
        Bundle r13 = r11.getData();
        if (r13 != null) goto L17;
        if (r9 == null) goto L47;
        r9.a();
        return;
    L47:
        return;
    L17:
        String r1 = r13.getString("gameId");
        boolean r3 = r13.getBoolean("ignoreConfig", false);
        boolean r4 = r13.getBoolean("orCreate", false);
        String r5 = r13.getString("trigger_type");
        if (r5 != null) goto L20;
        r5 = "0";
    L20:
        String r6 = r5;
        boolean r8 = r13.getBoolean("dialog_close_icon", true);
        if (r1 != null) goto L26;
        com.yy.base.logger.m.d("GameShortcutExperiment", "handleDialog gid is null", new Object[0]);
        if (r9 == null) goto L48;
        r9.a();
        return;
    L48:
        return;
    L26:
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_SHORT_CUT);
        if ((r7 instanceof GameShortCutConfig) == false) goto L29;
        r2 = (GameShortCutConfig) r7;
    L29:
        if (r2 != null) goto L33;
        if (r9 == null) goto L49;
        r9.a();
        return;
    L49:
        return;
    L33:
        if (r12 == false) goto L35;
        l0(r2, r1, r6, false, r8, r9);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_but_click").p("gid", r1));
        return;
    L35:
        if (r3 == false) goto L37;
    L44:
        l0(r2, r1, r6, true, r8, r9);
        return;
    L37:
        if (b0(r2, r1) == true) goto L44;
        com.yy.base.logger.m.l("GameShortcutExperiment", "showCreateDialog 不满足条件, orCreate: " + r4, new Object[0]);
        if (r4 == false) goto L41;
        d0(r1, r6, r9);
        return;
    L41:
        if (r9 == null) goto L51;
        r9.a();
        return;
    L51:
        return;
    L8:
        if (i() == true) goto L12;
        if (r9 == null) goto L46;
        r9.a();
        return;
    L46:
        return;
    L5:
        r9 = null;
        goto L6
    }

    private final void h0(Message r2) {
        g0(r2, true);
    }

    private final void i0(Message r9) {
        Object r0 = r9.obj;
        Bundle r10 = r9.getData();
        if ((r0 instanceof com.yy.game.gamemodule.webgame.o) == true) goto L5;
        return;
    L5:
        if (i() == false) goto L7;
    L10:
        com.yy.game.gamemodule.webgame.o r1 = (com.yy.game.gamemodule.webgame.o) r0;
        r1.i(true);
        if (this.l != null) goto L13;
        this.l = Boolean.valueOf(com.yy.appbase.account.a.a().getBoolean("key_shortcut_first_exposure", true));
    L13:
        String r3 = null;
        if (Intrinsics.c(this.l, Boolean.TRUE) == false) goto L23;
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_SHORT_CUT);
        if ((r2 instanceof GameShortCutConfig) == false) goto L18;
        GameShortCutConfig r4 = (GameShortCutConfig) r2;
    L19:
        if (r4 == null) goto L23;
        String r5 = SystemUtils.f();
        Intrinsics.checkNotNullExpressionValue(r5, "getLang()");
        GameShortCutConfig.Text r6 = r4.getGameText(r5);
        if (r6 == null) goto L23;
        r1.k(r6.getTip(), r4.getTipDelay());
        this.l = Boolean.FALSE;
        com.yy.appbase.account.a.a().putBoolean("key_shortcut_first_exposure", false);
        goto L23
    L18:
        r4 = null;
    L23:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_but_show");
        if (r10 == null) goto L26;
        r3 = r10.getString("gameId", "");
    L26:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("gid", r3));
        return;
    L7:
        if (j() == true) goto L10;
        ((com.yy.game.gamemodule.webgame.o) r0).i(false);
    }

    private final void j0(Message r2) {
        g0(r2, false);
    }

    private final String k0(GameInfo r3) {
        return "game/jumpGame?gameId=" + r3.gid + "&scrollTo=true&show_guide=false&isDeepLink=false&shortcut=true&ignoreGaming=true";
    }

    private final void l0(GameShortCutConfig r14, String r15, String r16, boolean r17, boolean r18, com.yy.hiyo.game.framework.module.growth.b r19) {
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r15);
        if (r0 != null) goto L8;
        com.yy.base.logger.m.d("GameShortcutExperiment", "createGameCut gid is empty gid: %s", new Object[]{r15});
        if (r19 == null) goto L25;
        r19.a();
        return;
    L25:
        return;
    L8:
        String r1 = r0.getIconUrl();
        if (TextUtils.isEmpty(r1) == false) goto L11;
        r1 = r0.getImIconUrl();
    L11:
        String r10 = r1;
        Intrinsics.checkNotNullExpressionValue(r10, "imgUrl");
        com.yy.hiyo.mixmodule.shortcut.a r11 = new com.yy.hiyo.mixmodule.shortcut.a(r10, new c(r15, r16, this, r19, r17));
        com.yy.framework.core.ui.dialog.frame.h r2 = t();
        if (r2 == null) goto L14;
        r2.x(r11);
    L14:
        String r3 = SystemUtils.f();
        Intrinsics.checkNotNullExpressionValue(r3, "getLang()");
        GameShortCutConfig.Text r4 = r14.getGameText(r3);
        if (r4 == null) goto L20;
        String r5 = r4.getMsg();
        String r6 = r4.getBtn1();
        if (r17 == false) goto L19;
        String r12 = x0.k(R.string.game_exit_button);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.game_exit_button)");
        r11.b(r5, r6, r12);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_pop_exit_show").p("gid", r15).p("trigger_type", r16));
        goto L20
    L19:
        r11.b(r5, r6, "");
    L20:
        if (r18 == true) goto L22;
        r11.a(false);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_pop_show").p("gid", r15).p("trigger_type", r16));
        return;
    L22:
        r11.a(true);
        goto L23
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.yy.appbase.ui.dialog.i0] */
    private final void m0(GameInfo r17, String r18, final com.yy.hiyo.game.framework.module.growth.b r19) {
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        SpannableStringBuilder r5 = new SpannableStringBuilder(x0.l(R.string.desc_shortcut_permission, new Object[]{r17.getGname()}));
        r5.append("\n");
        String r0 = x0.k(R.string.game_shortcut_permission_try_part_one);
        r5.append(r0);
        String r11 = x0.k(R.string.game_shortcut_permission_try_part_two);
        Intrinsics.checkNotNullExpressionValue(r11, "tryAgainTxt");
        int r1 = kotlin.text.h.h0(r5, r11, 0, false, 4, null);
        if (r1 >= 0) goto L5;
        Intrinsics.checkNotNullExpressionValue(r0, "tryAgainTxtPart");
        r1 = kotlin.text.h.h0(r5, r0, 0, false, 4, null);
    L5:
        int r10 = r1;
        if (r10 < 0) goto L8;
        SpannableStringBuilder r12 = r5;
        r12.setSpan(new d(r9, this, r17, r18, r19), r10, r12.length(), 33);
    L9:
        r9.element = i0.d().j(x0.k(R.string.title_shortcut_unnabble_create)).e(r12).f(x0.k(R.string.btn_short_cut_setting)).g(x0.k(R.string.btn_cancel)).b(new p(r19)).d(new e(r19, r17, r18, this)).a();
        com.yy.framework.core.ui.dialog.frame.h r2 = t();
        if (r2 == null) goto L12;
        r2.x((com.yy.framework.core.ui.dialog.frame.f) r9.element);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "no_permission_pop_show").p("gid", r17.gid).p("trigger_type", r18));
        return;
    L8:
        r12 = r5;
        goto L9
    }

    private static final void n0(com.yy.hiyo.game.framework.module.growth.b r0, DialogInterface r1) {
        if (r0 == null) goto L5;
        r0.b();
        return;
    }

    private final void o0(String r4, boolean r5) {
        TextPaint r2 = null;
        final View r0 = LayoutInflater.from(q()).inflate(R.layout.layout_create_short_cut_success_tips, null);
        if (r0 == null) goto L5;
        TextView r1 = (TextView) r0.findViewById(R.id.tvTip);
    L6:
        if (r1 == null) goto L9;
        r1.setText(r4);
    L9:
        if (r0 == null) goto L11;
        TextView r6 = (TextView) r0.findViewById(R.id.tvLearnMore);
    L12:
        if (r5 == false) goto L22;
        if (r6 == null) goto L15;
        com.yy.weight.extensions.k.Y(r6);
    L15:
        if (r6 == null) goto L17;
        r2 = r6.getPaint();
    L17:
        if (r2 == null) goto L20;
        r2.setFlags(8);
    L20:
        if (r6 == null) goto L24;
        r6.setOnClickListener(new r());
    L24:
        com.yy.framework.core.ui.f r7 = v();
        if (r7 == null) goto L27;
        r7.a(r0);
    L27:
        com.yy.base.taskexecutor.u.X(new s(this, r0), 5500);
        return;
    L22:
        if (r6 == null) goto L24;
        com.yy.weight.extensions.k.E(r6);
        goto L24
    L11:
        r6 = null;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private static final void p0(View r2) {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.Y0(), "");
    }

    private static final void q0(GameShortcutExperiment r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.framework.core.ui.f r3 = r1.v();
        if (r3 == null) goto L6;
        r3.t(r2);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.growth.l.u) goto L6;
        i0(r3);
        return;
    L6:
        if (r0 != com.yy.appbase.growth.l.v) goto L9;
        h0(r3);
        return;
    L9:
        if (r0 != com.yy.appbase.growth.l.w) goto L12;
        j0(r3);
        return;
    L12:
        if (r0 != com.yy.appbase.growth.l.x) goto L18;
        f0(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }

    @Override // com.yy.appbase.growth.e
    public boolean h() {
        return true;
    }

    @Override // com.yy.appbase.growth.e
    public boolean i() {
        return false;
    }

    @Override // com.yy.appbase.growth.e
    public boolean j() {
        return false;
    }
}
