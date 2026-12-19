package com.yy.hiyo.plugintools.budredhead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadPunishmentData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.truthordare.EPunishmentType;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BudRedheadOperatePanel extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.plugintools.budredhead.callback.a f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.e h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private AbsChannelWindow j;
    private boolean k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ BudRedheadOperatePanel a;

        b(BudRedheadOperatePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getCallback().g();
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
            super.o9(r1);
            this.a.getCallback().g();
        }
    }

    @SourceDebugExtension
    public static final class c implements j0 {
        final /* synthetic */ BudRedheadOperatePanel a;

        c(BudRedheadOperatePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r3) {
            String r0 = "";
            if (r3 == null) goto L13;
            Integer r4 = (Integer) kotlin.collections.r.j0(r3);
            if (r4 == null) goto L13;
            int r5 = r4.intValue();
            com.yy.appbase.service.t.a r6 = ((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).W3(r5);
            if (r6 == null) goto L9;
            String r7 = r6.a;
        L10:
            if (r7 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r7, "serviceOf<IHonorService>…eFromCache(it)?.url ?: \"\"");
            r0 = r7;
            goto L13
        L9:
            r7 = null;
        L13:
            BudRedheadOperatePanel.v3(this.a).h.setHeadFrame(r0);
        }
    }

    static {
        l = new a(null);
    }

    public BudRedheadOperatePanel(@NotNull Context r4, @NotNull com.yy.hiyo.plugintools.budredhead.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r4;
        this.f = r5;
        this.g = kotlin.k.b(new BudRedheadOperatePanel$binder$2(this));
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.e r7 = com.yy.hiyo.plugintools.databinding.e.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…atePanelBinding::inflate)");
        this.h = r7;
        this.i = kotlin.k.b(new BudRedheadOperatePanel$mPanel$2(this));
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.plugintools.databinding.e.c(r8, this, true);
        goto L7
    }

    private static final void B3(BudRedheadOperatePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.K6();
        r0.D3();
    }

    private final void C3() {
        YYImageView r0 = this.h.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playAgainBg");
        com.yy.weight.extensions.k.E(r0);
        YYImageView r1 = this.h.l;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.playAgainImg");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = this.h.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.playAgainTv");
        com.yy.weight.extensions.k.E(r2);
        YYImageView r3 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.closeBg");
        com.yy.weight.extensions.k.E(r3);
        YYImageView r4 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.closeImg");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.closeTv");
        com.yy.weight.extensions.k.E(r5);
    }

    private final void H3() {
        YYImageView r0 = this.h.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playAgainBg");
        com.yy.weight.extensions.k.Y(r0);
        YYImageView r1 = this.h.l;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.playAgainImg");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.h.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.playAgainTv");
        com.yy.weight.extensions.k.Y(r2);
        YYImageView r3 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.closeBg");
        com.yy.weight.extensions.k.Y(r3);
        YYImageView r4 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.closeImg");
        com.yy.weight.extensions.k.Y(r4);
        YYTextView r5 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.closeTv");
        com.yy.weight.extensions.k.Y(r5);
    }

    private final void K3(final UserInfo r6) {
        this.h.j.setText(r6.nick);
        if (((int) r6.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L5;
        int r0 = R.drawable.icon_avatar_default_female;
    L6:
        Long r1 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "user.uid");
        setHeadFrame(r1.longValue());
        float r3 = 60;
        com.yy.base.imageloader.g.F(this.h.h.getCircleImageView(), r6.avatar, w0.d(r3), w0.d(r3), x0.e(r0));
        this.h.h.setOnClickListener(new e(this, r6));
        return;
    L5:
        r0 = R.drawable.icon_avatar_default_male;
        goto L6
    }

    private static final void L3(BudRedheadOperatePanel r0, UserInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$user");
        com.yy.hiyo.plugintools.budredhead.callback.a r3 = r0.f;
        Long r4 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "user.uid");
        r3.d(r4.longValue());
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.i.getValue();
    }

    public static /* synthetic */ void r3(BudRedheadOperatePanel r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void s3(BudRedheadOperatePanel r0, UserInfo r1, View r2) {
        L3(r0, r1, r2);
    }

    private final void setHeadFrame(long r3) {
        ((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).at(r3, new c(this));
    }

    public static /* synthetic */ void t3(BudRedheadOperatePanel r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void u3(View r0) {
        y3(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.databinding.e v3(BudRedheadOperatePanel r0) {
        return r0.h;
    }

    private final void w3() {
        if (this.k == false) goto L5;
        double r0 = a1.f().m();
        double r2 = 1.097d;
    L6:
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) (r0 * r2));
        this.h.b.setOnClickListener(new com.yy.hiyo.plugintools.budredhead.ui.b());
        this.h.k.setOnClickListener(new com.yy.hiyo.plugintools.budredhead.ui.c(this));
        this.h.c.setOnClickListener(new d(this));
        r1.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r1);
        getMPanel().setListener(new b(this));
        YYTextView r3 = this.h.t;
        FontUtils.FontType r4 = FontUtils.FontType.HagoTitle;
        FontUtils.d(r3, FontUtils.b(r4));
        FontUtils.d(this.h.o, FontUtils.b(r4));
        YYTextView r5 = this.h.p;
        FontUtils.FontType r6 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r5, FontUtils.b(r6));
        FontUtils.d(this.h.r, FontUtils.b(r6));
        return;
    L5:
        r0 = a1.f().m();
        r2 = 0.9388d;
        goto L6
    }

    private static final void y3(View r0) {
    }

    private static final void z3(BudRedheadOperatePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.y();
        r0.D3();
    }

    public final void D3() {
        AbsChannelWindow r0 = this.j;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        getBinder().a();
    }

    public final void J3(@Nullable AbsChannelWindow r6, @NotNull BudRedheadModuleData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        BudRedheadPunishmentData r0 = r7.getPunishmentData();
        this.j = r6;
        if (this.k == false) goto L5;
        double r1 = a1.f().m();
        double r3 = 1.097d;
    L6:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, (int) (r1 * r3));
        r2.addRule(12);
        getMPanel().setContent(this, r2);
        if (this.k == false) goto L9;
        H3();
    L10:
        if (r6 == null) goto L14;
        e0 r8 = r6.getPanelLayer();
        if (r8 == null) goto L14;
        r8.xc(getMPanel(), true);
    L14:
        getBinder().a();
        getBinder().d(r0);
        getBinder().d(r7);
        return;
    L9:
        C3();
        goto L10
    L5:
        r1 = a1.f().m();
        r3 = 0.9388d;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.plugintools.budredhead.callback.a getCallback() {
        return this.f;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onBudPlayTypeChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Boolean r5 = (Boolean) r4.o();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.booleanValue() == false) goto L7;
        this.h.k.setBackgroundResource(R.drawable.bg_700984_5);
        this.h.c.setBackgroundResource(R.drawable.bg_700984_5);
        this.h.b.setBackgroundResource(R.drawable.bg_d528c1_10);
        DyResLoader r6 = DyResLoader.a;
        RecycleImageView r0 = this.h.b;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.plugintools.a.c;
        String r2 = "bg_bud_redhead_cp_operate";
    L8:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        r6.f(r0, r1);
        return;
    L7:
        this.h.k.setBackgroundResource(R.drawable.bg_b34c29ae_5);
        this.h.c.setBackgroundResource(R.drawable.bg_b34c29ae_5);
        this.h.b.setBackgroundResource(R.drawable.bg_321f7c_10);
        r6 = DyResLoader.a;
        r0 = this.h.b;
        r1 = com.yy.hiyo.plugintools.a.e;
        r2 = "bg_bud_redhead_operate";
        goto L8
    }

    @KvoMethodAnnotation(name = "key_punishment_content", sourceClass = BudRedheadPunishmentData.class)
    public final void onContentUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        this.h.o.setText((CharSequence) r2.o());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        D3();
    }

    @KvoMethodAnnotation(name = "key_punishment_type", sourceClass = BudRedheadPunishmentData.class)
    public final void onTypeUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Integer r3 = (Integer) r2.o();
        int r0 = EPunishmentType.PT_DARE.getValue();
        if (r3 != null) goto L6;
    L8:
        int r4 = R.string.tips_play_punishment_truth;
    L9:
        this.h.r.setText(x0.k(r4));
        return;
    L6:
        if (r3.intValue() != r0) goto L8;
        r4 = R.string.tips_play_punishment_dare;
        goto L9
    }

    @KvoMethodAnnotation(name = "key_punishment_user", sourceClass = BudRedheadPunishmentData.class)
    public final void onUserUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        UserInfo r3 = (UserInfo) r2.o();
        if (r3 == null) goto L6;
        K3(r3);
        return;
    }

    public final void setManager(boolean r1) {
        this.k = r1;
    }
}
