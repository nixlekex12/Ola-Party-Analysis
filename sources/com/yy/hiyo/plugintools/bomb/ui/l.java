package com.yy.hiyo.plugintools.bomb.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.hitbymouth.PlayType;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class l extends YYConstraintLayout {
    private final boolean d;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.c f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @Nullable
    private BombModuleData h;

    @SourceDebugExtension
    public static final class a implements j0 {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r3) {
            String r0 = "";
            if (r3 == null) goto L13;
            Integer r4 = (Integer) r.j0(r3);
            if (r4 == null) goto L13;
            int r5 = r4.intValue();
            t.a r6 = ((t) ServiceManagerProxy.getService(t.class)).W3(r5);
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
            l.D3(this.a).n.setHeadFrame(r0);
        }
    }

    public l(@NotNull Context r4, @NotNull final com.yy.hiyo.plugintools.bomb.callback.b r5, @NotNull com.yy.hiyo.dyres.inner.d r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "bgRes");
        super(r4);
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.c r9 = com.yy.hiyo.plugintools.databinding.c.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…sultViewBinding::inflate)");
        this.f = r9;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        YYTextView r10 = r9.m;
        FontUtils.FontType r0 = FontUtils.FontType.HagoTitle;
        FontUtils.d(r10, FontUtils.b(r0));
        FontUtils.d(r9.y, FontUtils.b(r0));
        FontUtils.d(r9.o, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r9.t, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        DyResLoader.a.f(r9.d, r6);
        r9.w.setOnClickListener(new g(r5));
        r9.g.setOnClickListener(new h(r5));
        r9.i.setOnClickListener(new i(r5));
        r9.p.setOnClickListener(new j(r5));
        r9.n.setOnClickListener(new k(r5, this));
        if (this.d == false) goto L10;
        r9.y.setText(x0.k(R.string.tips_bomb_title));
        r9.c.setBackgroundResource(R.drawable.bg_2fe095_10_006cff);
        YYImageView r11 = r9.w;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.rankImg");
        com.yy.weight.extensions.k.Y(r11);
        YYImageView r12 = r9.i;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.closeImg");
        com.yy.weight.extensions.k.E(r12);
        return;
    L10:
        r9.y.setText(x0.k(R.string.short_tips_game_over));
        r9.c.setBackgroundResource(R.drawable.bg_2fe095_006cff_10dp);
        YYImageView r13 = r9.w;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.rankImg");
        com.yy.weight.extensions.k.E(r13);
        YYImageView r14 = r9.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.closeImg");
        com.yy.weight.extensions.k.Y(r14);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r15 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r9 = com.yy.hiyo.plugintools.databinding.c.c(r15, this, true);
        goto L7
    }

    private static final void B3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.y();
    }

    private static final void C3(com.yy.hiyo.plugintools.bomb.callback.b r0, l r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        BombModuleData r3 = r1.h;
        if (r3 == null) goto L7;
        UserInfo r4 = r3.getHitUser();
        if (r4 == null) goto L7;
        Long r5 = r4.uid;
    L8:
        if (r5 != null) goto L10;
        long r6 = 0;
    L11:
        r0.d(r6);
        return;
    L10:
        r6 = r5.longValue();
    L7:
        r5 = null;
        goto L8
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.databinding.c D3(l r0) {
        return r0.f;
    }

    private final void H3() {
        YYImageView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.closeBg");
        com.yy.weight.extensions.k.E(r0);
        YYImageView r1 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.closeGameImg");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.closeTv");
        com.yy.weight.extensions.k.E(r2);
        YYImageView r3 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.playAgainBg");
        com.yy.weight.extensions.k.E(r3);
        YYImageView r4 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.playAgainImg");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.f.r;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.playAgainTv");
        com.yy.weight.extensions.k.E(r5);
    }

    private final void J3() {
        YYImageView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.closeBg");
        com.yy.weight.extensions.k.Y(r0);
        YYImageView r1 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.closeGameImg");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.closeTv");
        com.yy.weight.extensions.k.Y(r2);
        YYImageView r3 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.playAgainBg");
        com.yy.weight.extensions.k.Y(r3);
        YYImageView r4 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.playAgainImg");
        com.yy.weight.extensions.k.Y(r4);
        YYTextView r5 = this.f.r;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.playAgainTv");
        com.yy.weight.extensions.k.Y(r5);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void K3() {
        if (this.h != null) goto L5;
        return;
    L5:
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        Resources r2 = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(r2, "context.resources");
        com.yy.weight.utils.f r0 = new com.yy.weight.utils.f(r1, r2);
        SpannableStringBuilder r3 = new SpannableStringBuilder();
        BombModuleData r4 = this.h;
        Intrinsics.e(r4);
        if (r4.getType() != PlayType.PT_NUMBER.getValue()) goto L8;
        StringBuilder r5 = new StringBuilder();
        BombModuleData r6 = this.h;
        Intrinsics.e(r6);
        r5.append(r6.getNumberMin());
        r5.append('-');
        BombModuleData r7 = this.h;
        Intrinsics.e(r7);
        r5.append(r7.getNumberMax());
        String r8 = r5.toString();
        r3.append(r8);
        r3.append("  ");
        BombModuleData r9 = this.h;
        Intrinsics.e(r9);
        r3.append(String.valueOf(r9.getNumber()));
        r0.r(r8, r8, "#ffffff", r3);
    L9:
        this.f.m.setText(r3);
        return;
    L8:
        BombModuleData r10 = this.h;
        Intrinsics.e(r10);
        r3.append(r10.getGroupText());
        r3.append("  ");
        BombModuleData r11 = this.h;
        Intrinsics.e(r11);
        r3.append(r11.getWord());
        BombModuleData r12 = this.h;
        Intrinsics.e(r12);
        String r13 = r12.getGroupText();
        BombModuleData r14 = this.h;
        Intrinsics.e(r14);
        r0.r(r13, r14.getGroupText(), "#ffffff", r3);
        goto L9
    }

    private final void L3(UserInfo r5) {
        this.f.o.setText(r5.nick);
        if (((int) r5.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L5;
        int r0 = R.drawable.icon_avatar_default_female;
    L6:
        Long r1 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "it.uid");
        setHeadFrame(r1.longValue());
        float r2 = 60;
        com.yy.base.imageloader.g.F(this.f.n.getCircleImageView(), r5.avatar, w0.d(r2), w0.d(r2), x0.e(r0));
        return;
    L5:
        r0 = R.drawable.icon_avatar_default_male;
        goto L6
    }

    public static /* synthetic */ void r3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(com.yy.hiyo.plugintools.bomb.callback.b r0, l r1, View r2) {
        C3(r0, r1, r2);
    }

    private final void setHeadFrame(long r3) {
        ((t) ServiceManagerProxy.getService(t.class)).at(r3, new a(this));
    }

    public static /* synthetic */ void t3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void u3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void v3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        B3(r0, r1);
    }

    private static final void w3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.xe();
    }

    private static final void y3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.D5();
    }

    private static final void z3(com.yy.hiyo.plugintools.bomb.callback.b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.dismiss();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_bomb_punishment", sourceClass = BombModuleData.class)
    public final void onContentUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        String r3 = (String) r2.o();
        if (r3 == null) goto L6;
        this.f.t.setText(r3);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.a();
    }

    @KvoMethodAnnotation(name = "key_bomb_group_text", sourceClass = BombModuleData.class)
    public final void onGroupUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        K3();
    }

    @KvoMethodAnnotation(name = "key_bomb_manger", sourceClass = BombModuleData.class)
    public final void onManagerUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.booleanValue() == true) goto L7;
    L9:
        H3();
        return;
    L7:
        if (this.d == false) goto L9;
        J3();
    }

    @KvoMethodAnnotation(name = "key_bomb_number_max", sourceClass = BombModuleData.class)
    public final void onMaxUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        K3();
    }

    @KvoMethodAnnotation(name = "key_bomb_user", sourceClass = BombModuleData.class)
    public final void onUserUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        UserInfo r5 = (UserInfo) r4.o();
        if (r5 == null) goto L13;
        String r2 = r5.avatar;
        if (r2 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        if (r3 == true) goto L13;
        L3(r5);
        HeadFrameImageView r6 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.headImg");
        com.yy.weight.extensions.k.Y(r6);
        YYTextView r7 = this.f.o;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.nickTv");
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.f.u;
        int r0 = R.string.tips_bomb_punish_user;
    L14:
        r8.setText(x0.k(r0));
        return;
    L7:
        if (r2.length() == 0) goto L10;
        r3 = false;
    L13:
        HeadFrameImageView r9 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.headImg");
        com.yy.weight.extensions.k.E(r9);
        YYTextView r10 = this.f.o;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.nickTv");
        com.yy.weight.extensions.k.E(r10);
        r8 = this.f.u;
        r0 = R.string.tips_bomb_punish_title;
        goto L14
    }

    public final void setData(@NotNull BombModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.h = r2;
        this.g.d(r2);
    }
}
