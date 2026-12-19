package com.yy.hiyo.channel.plugins.party3d.level;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.Guideline;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.ani.h;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomLevelUpgradeDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final b i = null;

    @NotNull
    private final j a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.level.bean.d b;

    @Nullable
    private a c;

    @Nullable
    private YYSvgaImageView d;

    @Nullable
    private YYTextView f;
    private int g;

    @NotNull
    private final kotlin.j h;

    public interface a {
        void dismiss();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new b(null);
    }

    public RoomLevelUpgradeDialog(@NotNull j r2, @NotNull com.yy.hiyo.channel.plugins.party3d.level.bean.d r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "upgradeInfo");
        this.a = r2;
        this.b = r3;
        this.h = k.a(LazyThreadSafetyMode.NONE, new RoomLevelUpgradeDialog$countDownTask$2(this));
    }

    public static /* synthetic */ void a(RoomLevelUpgradeDialog r0, DialogInterface r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(ValueAnimator r0, RoomLevelUpgradeDialog r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.hiyo.channel.plugins.party3d.level.bean.b r0, View r1, YYTextView r2, RecycleImageView r3, YYTextView r4, YYTextView r5, YYView r6, boolean r7, YYImageView r8, YYImageView r9, RecycleImageView r10, YYTextView r11, ValueAnimator r12) {
        j(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ void d(RoomLevelUpgradeDialog r0, View r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ void e(RoomLevelUpgradeDialog r0) {
        r0.f();
    }

    private final void f() {
        int r0 = this.g;
        if (r0 >= 4) goto L8;
        this.g = r0 + 1;
        YYTextView r1 = this.f;
        if (r1 == null) goto L14;
        r1.setText(x0.k(R.string.btn_pick_me_get_it) + " (" + (5 - this.g) + "s)");
        return;
    L14:
        return;
    L8:
        g().stop();
        a r2 = this.c;
        if (r2 == null) goto L13;
        r2.dismiss();
        return;
    }

    private final i g() {
        return (i) this.h.getValue();
    }

    private static final void h(RoomLevelUpgradeDialog r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        m.l("RoomLevelUpgradeDialog", "dismiss!", new Object[0]);
        r2.g().stop();
    }

    private static final void i(RoomLevelUpgradeDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void j(com.yy.hiyo.channel.plugins.party3d.level.bean.b r1, View r2, YYTextView r3, RecycleImageView r4, YYTextView r5, YYTextView r6, YYView r7, boolean r8, YYImageView r9, YYImageView r10, RecycleImageView r11, YYTextView r12, ValueAnimator r13) {
        Intrinsics.checkNotNullParameter(r13, "animator");
        Object r14 = r13.getAnimatedValue();
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.Float");
        float r15 = ((Float) r14).floatValue();
        if (r1 == null) goto L10;
        r2.setAlpha(r15);
        r3.setAlpha(r15);
        r4.setAlpha(r15);
        r5.setAlpha(r15);
        if ((r1 instanceof com.yy.hiyo.channel.plugins.party3d.level.bean.e) == false) goto L7;
        r6.setAlpha(r15);
    L7:
        r7.setAlpha(r15);
        if (r8 == false) goto L10;
        r9.setAlpha(r15);
        r10.setAlpha(r15);
    L10:
        r11.setScaleX(r15);
        r11.setScaleY(r15);
        r12.setAlpha(r15);
    }

    private static final void k(ValueAnimator r3, RoomLevelUpgradeDialog r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r3.start();
        YYSvgaImageView r5 = r4.d;
        if (r5 == null) goto L5;
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.plugins.party3d.a.s;
        Intrinsics.checkNotNullExpressionValue(r1, "party_3d_room_level_up");
        r0.m(r5, r1, true);
    L5:
        r4.g().start();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.I1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r24) {
        Intrinsics.checkNotNullParameter(r24, "dialog");
        r24.setOnDismissListener(new c(this));
        Window r1 = r24.getWindow();
        if (r1 == null) goto L58;
        if (com.yy.base.g.a() <= 1) goto L7;
        r1.setWindowAnimations(R.style.alpha_dialog_anim);
    L7:
        WindowManager.LayoutParams r2 = r1.getAttributes();
        if (r2 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r2, "layoutParams");
        r2.width = (int) (((double) AbstractWindow.getWindowWidth()) * 0.75d);
        r2.height = -2;
    L10:
        r1.setAttributes(r2);
        r1.setContentView(R.layout.layout_dialog_room_level_upgrade_tips);
        RecycleImageView r3 = (RecycleImageView) r1.findViewById(R.id.iv_cover);
        final RecycleImageView r4 = (RecycleImageView) r1.findViewById(R.id.iv_level);
        this.d = (YYSvgaImageView) r1.findViewById(R.id.svga_level_effect);
        YYTextView r5 = (YYTextView) r1.findViewById(R.id.tv_level);
        YYTextView r8 = (YYTextView) r1.findViewById(R.id.tv_privilege_title);
        YYTextView r10 = (YYTextView) r1.findViewById(R.id.tv_privilege_desc);
        RecycleImageView r9 = (RecycleImageView) r1.findViewById(R.id.iv_privilege_icon);
        final YYTextView r15 = (YYTextView) r1.findViewById(R.id.tv_confirm_btn);
        this.f = r15;
        final YYImageView r14 = (YYImageView) r1.findViewById(R.id.iv_decoration_left);
        final YYImageView r13 = (YYImageView) r1.findViewById(R.id.iv_decoration_right);
        final YYView r12 = (YYView) r1.findViewById(R.id.iv_privilege_border);
        YYTextView r11 = (YYTextView) r1.findViewById(R.id.tv_new_tips);
        View r6 = r1.findViewById(R.id.cur_level_prize);
        r5.setText("Lv." + this.b.a());
        Guideline r7 = (Guideline) r1.findViewById(R.id.guide_line_1);
        Guideline r16 = (Guideline) r1.findViewById(R.id.guide_line_2);
        final View r17 = r1.findViewById(R.id.bg_level_privilege);
        final com.yy.hiyo.channel.plugins.party3d.level.bean.b r18 = this.b.b();
        final boolean r19 = this.b.c();
        YYTextView r110 = r11;
        r15.setOnClickListener(new d(this));
        r15.setText(x0.k(R.string.btn_pick_me_get_it) + " (5s)");
        List<Integer[]> r20 = s8.b.d();
        if (this.b.a() < r20.get(0)[0].intValue()) goto L17;
        if (this.b.a() > r20.get(0)[1].intValue()) goto L17;
        DyResLoader r21 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r111 = com.yy.hiyo.channel.plugins.party3d.a.b;
        Intrinsics.checkNotNullExpressionValue(r111, "bg_level_upgrade_1");
        r21.f(r3, r111);
        r4.setImageResource(R.drawable.icon_room_level_1);
        r14.setImageResource(R.drawable.icon_level_decoration_1);
        r13.setImageResource(R.drawable.icon_level_decoration_1);
        r15.setBackgroundResource(R.color.color_74d1ff);
        int r22 = R.drawable.bg_level_up_prize_icon_1;
    L15:
        r12.setBackgroundResource(r22);
        Intrinsics.checkNotNullExpressionValue(r6, "curLevelPrizeGroup");
        if (r18 != null) goto L30;
        com.yy.weight.extensions.k.E(r6);
        r7.setGuidelinePercent(0.6f);
        r16.setGuidelinePercent(0.207f);
        final YYTextView r112 = r10;
        RecycleImageView r113 = r9;
        YYTextView r23 = r8;
        int r25 = 2;
    L56:
        float[] r26 = new float[r25];
        r26 = {x03c8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array;
        final ValueAnimator r27 = h.ofFloat(r26);
        final YYTextView r28 = r23;
        final YYTextView r29 = r110;
        final RecycleImageView r30 = r113;
        r27.addUpdateListener(new e(r18, r17, r28, r30, r112, r29, r12, r19, r14, r13, r4, r15));
        r27.setDuration(1000);
        r27.setRepeatCount(0);
        u.X(new f(r27, this), 300);
        return;
    L30:
        com.yy.weight.extensions.k.Y(r6);
        if (r19 == false) goto L33;
        String r31 = x0.k(R.string.party3d_tips_unlock_privilege);
        r23 = r8;
    L34:
        r23.setText(r31);
        boolean r32 = r18 instanceof com.yy.hiyo.channel.plugins.party3d.level.bean.e;
        if (r32 == false) goto L45;
        com.yy.hiyo.channel.plugins.party3d.level.bean.e r33 = (com.yy.hiyo.channel.plugins.party3d.level.bean.e) r18;
        VirtualSceneListItemInfo r34 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).ue(r33.b());
        if (r34 == null) goto L43;
        GameInfo r35 = r34.getGameInfo();
        if (r35 == null) goto L43;
        String r36 = r35.getGname();
        if (r36 == null) goto L43;
    L44:
        r112 = r10;
        r112.setText(r36);
        r113 = r9;
        com.yy.base.imageloader.g.D(r113, r33.a(), 60, 60, R.drawable.icon_default_photo);
        String r37 = "theme-" + r33.b();
    L52:
        if (r32 == true) goto L54;
        YYTextView r38 = r110;
        Intrinsics.checkNotNullExpressionValue(r38, "tvNew");
        com.yy.weight.extensions.k.E(r38);
    L55:
        com.yy.hiyo.channel.cbase.module.party3d.a r39 = com.yy.hiyo.channel.cbase.module.party3d.a.a;
        int r40 = this.b.a();
        String r41 = this.a.R2().yf().getId();
        r110 = r38;
        Intrinsics.checkNotNullExpressionValue(r41, "channel.pluginService.curPluginData.id");
        r39.q(r40, r41, r37, r19);
        r25 = 2;
        goto L56
    L54:
        r38 = r110;
    L43:
        r36 = r33.b();
        goto L44
    L45:
        r112 = r10;
        r113 = r9;
        if ((r18 instanceof com.yy.hiyo.channel.plugins.party3d.level.bean.a) == false) goto L49;
        com.yy.hiyo.channel.plugins.party3d.level.bean.a r114 = (com.yy.hiyo.channel.plugins.party3d.level.bean.a) r18;
        r112.setText(x0.l(R.string.party3d_tips_more_guest, new Object[]{Integer.valueOf(r114.a())}));
        com.yy.base.imageloader.g.D(r113, r114.b(), 60, 60, R.drawable.icon_default_photo);
        r37 = "cap-" + r114.a();
        goto L52
    L49:
        if ((r18 instanceof com.yy.hiyo.channel.plugins.party3d.level.bean.c) == false) goto L51;
        r112.setText(x0.k(R.string.party3d_tips_official_recommended));
        com.yy.base.imageloader.g.D(r113, ((com.yy.hiyo.channel.plugins.party3d.level.bean.c) r18).a(), 60, 60, R.drawable.icon_default_photo);
        r37 = "rec";
        goto L52
    L51:
        r37 = "";
        goto L52
    L33:
        r23 = r8;
        r23.setTypeface(Typeface.DEFAULT);
        Intrinsics.checkNotNullExpressionValue(r14, "decorationLeft");
        com.yy.weight.extensions.k.E(r14);
        Intrinsics.checkNotNullExpressionValue(r13, "decorationRight");
        com.yy.weight.extensions.k.E(r13);
        r31 = x0.k(R.string.party3d_tips_unlock_privilege_next);
    L17:
        if (this.b.a() < r20.get(1)[0].intValue()) goto L22;
        if (this.b.a() > r20.get(1)[1].intValue()) goto L22;
        DyResLoader r42 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r43 = com.yy.hiyo.channel.plugins.party3d.a.c;
        Intrinsics.checkNotNullExpressionValue(r43, "bg_level_upgrade_2");
        r42.f(r3, r43);
        r4.setImageResource(R.drawable.icon_room_level_2);
        r14.setImageResource(R.drawable.icon_level_decoration_2);
        r13.setImageResource(R.drawable.icon_level_decoration_2);
        r15.setBackgroundResource(R.color.color_00e3bc);
        r22 = R.drawable.bg_level_up_prize_icon_2;
    L22:
        if (this.b.a() >= r20.get(2)[0].intValue()) goto L24;
    L26:
        DyResLoader r44 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r45 = com.yy.hiyo.channel.plugins.party3d.a.e;
        Intrinsics.checkNotNullExpressionValue(r45, "bg_level_upgrade_4");
        r44.f(r3, r45);
        r4.setImageResource(R.drawable.icon_room_level_4);
        r14.setImageResource(R.drawable.icon_level_decoration_4);
        r13.setImageResource(R.drawable.icon_level_decoration_4);
        r15.setBackgroundResource(R.color.color_ffef16);
        r22 = R.drawable.bg_level_up_prize_icon_4;
        goto L15
    L24:
        if (this.b.a() > r20.get(2)[1].intValue()) goto L26;
        DyResLoader r46 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r47 = com.yy.hiyo.channel.plugins.party3d.a.d;
        Intrinsics.checkNotNullExpressionValue(r47, "bg_level_upgrade_3");
        r46.f(r3, r47);
        r4.setImageResource(R.drawable.icon_room_level_3);
        r14.setImageResource(R.drawable.icon_level_decoration_3);
        r13.setImageResource(R.drawable.icon_level_decoration_3);
        r15.setBackgroundResource(R.color.color_ffa573);
        r22 = R.drawable.bg_level_up_prize_icon_3;
        goto L15
    }

    public final void l(@Nullable a r1) {
        this.c = r1;
    }
}
