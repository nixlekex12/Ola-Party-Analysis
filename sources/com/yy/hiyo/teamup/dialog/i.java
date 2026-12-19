package com.yy.hiyo.teamup.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.yy.hiyo.teamup.list.config.a a;
    private Dialog b;
    private View c;
    private View d;
    private View f;
    private SVGAImageView g;
    private View h;
    private View i;

    @SourceDebugExtension
    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "svgaVideoEntity");
            View r4 = i.h(this.a);
            SVGAImageView r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("normalBg");
            r4 = null;
        L5:
            r4.setVisibility(4);
            View r5 = i.g(this.a);
            if (r5 != null) goto L8;
            Intrinsics.x("ivGamepad");
            r5 = null;
        L8:
            r5.setVisibility(4);
            SVGAImageView r6 = i.i(this.a);
            if (r6 != null) goto L11;
            Intrinsics.x("svgaBg");
        L12:
            r0.A();
            return;
        L11:
            r0 = r6;
            goto L12
        }
    }

    public i(@NotNull com.yy.hiyo.teamup.list.config.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.a = r2;
    }

    public static /* synthetic */ void a(i r0) {
        k(r0);
    }

    public static /* synthetic */ void b(i r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void c(i r0) {
        m(r0);
    }

    public static /* synthetic */ void d(i r0, View r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void e(i r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void f(Dialog r0, View r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ View g(i r0) {
        return r0.i;
    }

    public static final /* synthetic */ View h(i r0) {
        return r0.h;
    }

    public static final /* synthetic */ SVGAImageView i(i r0) {
        return r0.g;
    }

    private final void j() {
        Dialog r0 = this.b;
        View r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("dialog");
        r0 = null;
    L6:
        if (r0.isShowing() == true) goto L8;
        return;
    L8:
        View r2 = this.f;
        if (r2 != null) goto L11;
        Intrinsics.x("btnJoinScan");
        r2 = null;
    L11:
        int r3 = -r2.getWidth();
        View r4 = this.d;
        if (r4 != null) goto L14;
        Intrinsics.x("btnJoin");
        r4 = null;
    L14:
        int r5 = r4.getWidth();
        View r6 = this.f;
        if (r6 != null) goto L17;
        Intrinsics.x("btnJoinScan");
        r6 = null;
    L17:
        r6.setX(r3);
        View r7 = this.f;
        if (r7 != null) goto L20;
        Intrinsics.x("btnJoinScan");
    L21:
        r1.animate().x(r5).setDuration(3141).withEndAction(new e(this)).start();
        return;
    L20:
        r1 = r7;
        goto L21
    }

    private static final void k(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
    }

    private static final void l(Dialog r0, View r1) {
        r0.cancel();
    }

    private static final void m(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
    }

    private final void n() {
        if ((this.a instanceof com.yy.hiyo.teamup.list.config.a.C2351a) == false) goto L20;
        View r0 = this.d;
        View r2 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("btnJoin");
        r0 = null;
    L7:
        r0.setVisibility(0);
        View r1 = this.c;
        if (r1 != null) goto L10;
        Intrinsics.x("btnCreate");
        r1 = null;
    L10:
        r1.setVisibility(0);
        View r3 = this.c;
        if (r3 != null) goto L13;
        Intrinsics.x("btnCreate");
        r3 = null;
    L13:
        r3.setOnClickListener(new g(this));
        View r4 = this.d;
        if (r4 != null) goto L16;
        Intrinsics.x("btnJoin");
    L17:
        r2.setOnClickListener(new h(this));
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_show").p("room_id", ((com.yy.hiyo.teamup.list.config.a.C2351a) this.a).c()).p("gid", ((com.yy.hiyo.teamup.list.config.a.C2351a) this.a).a().gid).p("scene_type", "1");
        Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n            .ev…  .put(\"scene_type\", \"1\")");
        com.yy.appbase.extensions.e.b(r5);
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_long_show").p("room_id", ((com.yy.hiyo.teamup.list.config.a.C2351a) this.a).c()).p("gid", ((com.yy.hiyo.teamup.list.config.a.C2351a) this.a).a().gid).p("scene_type", "1");
        Intrinsics.checkNotNullExpressionValue(r6, "obtain()\n            .ev…  .put(\"scene_type\", \"1\")");
        com.yy.appbase.extensions.e.b(r6);
        return;
    L16:
        r2 = r4;
        goto L17
    L20:
        throw new IllegalStateException("Check failed.".toString());
    }

    private static final void o(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Dialog r4 = r2.b;
        if (r4 != null) goto L5;
        Intrinsics.x("dialog");
        r4 = null;
    L5:
        r4.cancel();
        ((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).b().invoke();
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_createroom_click").p("room_id", ((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).c()).p("gid", ((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).a().gid).p("scene_type", "1");
        Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …  .put(\"scene_type\", \"1\")");
        com.yy.appbase.extensions.e.b(r5);
    }

    private static final void p(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Dialog r4 = r2.b;
        if (r4 != null) goto L5;
        Intrinsics.x("dialog");
        r4 = null;
    L5:
        r4.cancel();
        r2.s(((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).a());
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_join_click").p("room_id", ((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).c()).p("gid", ((com.yy.hiyo.teamup.list.config.a.C2351a) r2.a).a().gid).p("scene_type", "1");
        Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …  .put(\"scene_type\", \"1\")");
        com.yy.appbase.extensions.e.b(r5);
    }

    private final void q() {
        if ((this.a instanceof com.yy.hiyo.teamup.list.config.a.b) == false) goto L17;
        View r0 = this.d;
        View r2 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("btnJoin");
        r0 = null;
    L7:
        r0.setVisibility(0);
        View r1 = this.c;
        if (r1 != null) goto L10;
        Intrinsics.x("btnCreate");
        r1 = null;
    L10:
        r1.setVisibility(8);
        View r3 = this.d;
        if (r3 != null) goto L13;
        Intrinsics.x("btnJoin");
    L14:
        r2.setOnClickListener(new f(this));
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_show").p("room_id", ((com.yy.hiyo.teamup.list.config.a.b) this.a).b()).p("gid", ((com.yy.hiyo.teamup.list.config.a.b) this.a).a().gid).p("scene_type", "2");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain()\n            .ev…  .put(\"scene_type\", \"2\")");
        com.yy.appbase.extensions.e.b(r4);
        return;
    L13:
        r2 = r3;
        goto L14
    L17:
        throw new IllegalStateException("Check failed.".toString());
    }

    private static final void r(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Dialog r4 = r2.b;
        if (r4 != null) goto L5;
        Intrinsics.x("dialog");
        r4 = null;
    L5:
        r4.cancel();
        r2.s(((com.yy.hiyo.teamup.list.config.a.b) r2.a).a());
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickjoin_window_join_click").p("room_id", ((com.yy.hiyo.teamup.list.config.a.b) r2.a).b()).p("gid", ((com.yy.hiyo.teamup.list.config.a.b) r2.a).a().gid).p("scene_type", "2");
        Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …  .put(\"scene_type\", \"2\")");
        com.yy.appbase.extensions.e.b(r5);
    }

    private final void s(GameInfo r5) {
        if (r5 != null) goto L5;
        m.l("TeamUpRoomMatchingOptim", "quick join room game info is null", new Object[0]);
        return;
    L5:
        v r0 = v.r();
        Message r1 = new Message();
        r1.what = com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE;
        r1.obj = r5;
        Bundle r6 = new Bundle();
        r6.putInt("key_first_ent_type", FirstEntType.OTHER_ROOM_LIST.getValue());
        r6.putString("key_sec_ent_type", "4");
        r6.putString("key_third_ent_type", "1");
        r1.setData(r6);
        r0.v(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 239798;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.b = r5;
        Window r0 = r5.getWindow();
        if (r0 == null) goto L7;
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.width = -1;
        r1.height = -2;
        r0.setAttributes(r1);
        r0.setGravity(80);
        r0.setWindowAnimations(R.style.DialogAnimation);
    L7:
        r5.setContentView(R.layout.layout_teamup_room_maching_optimization_strategy_dilaog);
        View r2 = r5.findViewById(R.id.matching_opt_dialog_create_room);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.matching_opt_dialog_create_room)");
        this.c = r2;
        View r3 = r5.findViewById(R.id.matching_opt_dialog_join_room);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.matching_opt_dialog_join_room)");
        this.d = r3;
        r5.findViewById(R.id.matching_opt_dialog_close).setOnClickListener(new c(r5));
        View r4 = r5.findViewById(R.id.matching_opt_dialog_btn_scan);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.matching_opt_dialog_btn_scan)");
        this.f = r4;
        View r6 = r5.findViewById(R.id.matching_opt_dialog_big_circle_svga);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.matchi…t_dialog_big_circle_svga)");
        SVGAImageView r7 = (SVGAImageView) r6;
        this.g = r7;
        SVGAImageView r8 = null;
        if (r7 != null) goto L10;
        Intrinsics.x("svgaBg");
        r7 = null;
    L10:
        r7.setScaleX(1.2f);
        SVGAImageView r9 = this.g;
        if (r9 != null) goto L13;
        Intrinsics.x("svgaBg");
        r9 = null;
    L13:
        r9.setScaleY(1.2f);
        View r10 = r5.findViewById(R.id.matching_opt_dialog_big_circle);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.matching_opt_dialog_big_circle)");
        this.h = r10;
        View r11 = r5.findViewById(R.id.matching_op_dialog_center_drawable);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.matchi…p_dialog_center_drawable)");
        this.i = r11;
        com.yy.hiyo.teamup.list.config.a r12 = this.a;
        if ((r12 instanceof com.yy.hiyo.teamup.list.config.a.C2351a) == false) goto L17;
        n();
    L19:
        View r13 = this.d;
        if (r13 != null) goto L22;
        Intrinsics.x("btnJoin");
        r13 = null;
    L22:
        r13.post(new d(this));
        DyResLoader r14 = DyResLoader.a;
        SVGAImageView r15 = this.g;
        if (r15 != null) goto L25;
        Intrinsics.x("svgaBg");
    L26:
        com.yy.hiyo.dyres.inner.d r16 = com.yy.hiyo.teamup.list.a.a;
        Intrinsics.checkNotNullExpressionValue(r16, "bg_matching_optimize_dialog");
        r14.k(r8, r16, new a(this));
        return;
    L25:
        r8 = r15;
        goto L26
    L17:
        if ((r12 instanceof com.yy.hiyo.teamup.list.config.a.b) == false) goto L19;
        q();
        goto L19
    }
}
