package com.yy.hiyo.plugintools.throwthunder.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.databinding.p;
import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import com.yy.hiyo.plugintools.throwthunder.data.ThunderGameStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.throwthunder.GetPgInfoRes;
import net.ihago.money.api.throwthunder.Rank;
import net.ihago.money.api.throwthunder.ThunderMsg;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderOperatePanel extends YYConstraintLayout {

    @NotNull
    public static final a n = null;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.plugintools.throwthunder.ui.a f;

    @NotNull
    private final j g;

    @NotNull
    private final p h;

    @NotNull
    private final j i;

    @Nullable
    private AbsChannelWindow j;
    private int k;
    private long l;

    @Nullable
    private GetPgInfoRes m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ThunderGameStatus.values().length];
            r0[ThunderGameStatus.PLAYING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ThunderGameStatus.SHOW_RESULT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c implements x {
        final /* synthetic */ ThrowThunderOperatePanel a;

        c(ThrowThunderOperatePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            ThrowThunderOperatePanel.s3(this.a).u1();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    static {
        n = new a(null);
    }

    public ThrowThunderOperatePanel(@NotNull Context r4, @NotNull com.yy.hiyo.plugintools.throwthunder.ui.a r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r4;
        this.f = r5;
        this.g = k.b(new ThrowThunderOperatePanel$binder$2(this));
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p r7 = p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…atePanelBinding::inflate)");
        this.h = r7;
        this.i = k.b(new ThrowThunderOperatePanel$mPanel$2(this));
        D3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ void B3(ThrowThunderOperatePanel r0, Rank r1, Rank r2) {
        r0.T3(r1, r2);
    }

    public static final /* synthetic */ void C3(ThrowThunderOperatePanel r0, UserInfo r1, long r2) {
        r0.V3(r1, r2);
    }

    private final void D3() {
        com.yy.weight.extensions.k.k(this.h.m, 0, new ThrowThunderOperatePanel$createView$1(this), 1, null);
        com.yy.weight.extensions.k.k(this.h.c, 0, new ThrowThunderOperatePanel$createView$2(this), 1, null);
        com.yy.weight.extensions.k.k(this.h.s, 0, new ThrowThunderOperatePanel$createView$3(this), 1, null);
        com.yy.weight.extensions.k.k(this.h.i, 0, new ThrowThunderOperatePanel$createView$4(this), 1, null);
        com.yy.weight.extensions.k.k(this.h.l.f, 0, new ThrowThunderOperatePanel$createView$5(this), 1, null);
        com.yy.weight.extensions.k.k(this.h.l.l, 0, new ThrowThunderOperatePanel$createView$6(this), 1, null);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        N3(this.f.t1(), false);
        int r0 = H3(this.f.t1());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, r0);
        r1.addRule(12);
        this.k = r0;
        getMPanel().setContent(this, r1);
        FontUtils.d(this.h.x, FontUtils.b(FontUtils.FontType.HagoTitle));
        FontUtils.d(this.h.u, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        YYTextView r2 = this.h.q;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.punishHelpCharmTv");
        com.yy.weight.extensions.k.H(r2);
    }

    private final int H3(boolean r5) {
        if (r5 == false) goto L4;
        double r0 = a1.f().m();
        double r2 = 1.097d;
    L6:
        return (int) (r0 * r2);
    L4:
        r0 = a1.f().m();
        r2 = 0.9388d;
        goto L6
    }

    private final void J3() {
        YYImageView r0 = this.h.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playAgainBg");
        com.yy.weight.extensions.k.E(r0);
        YYImageView r1 = this.h.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.playAgainImg");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = this.h.o;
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

    private final void L3() {
        this.l = 0;
        this.m = null;
        this.f.e(new ThrowThunderOperatePanel$reqRankUserData$1(this));
    }

    private final void M3() {
        this.l = this.f.v1();
        this.m = null;
        this.f.e(new ThrowThunderOperatePanel$reqThunderUserData$1(this));
    }

    private final void N3(boolean r5, boolean r6) {
        if (r5 == false) goto L4;
        Q3();
        DyResLoader r0 = DyResLoader.a;
        RecycleImageView r1 = this.h.b;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.plugintools.a.l;
        String r3 = "icon_throw_thunder_bg_max";
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r0.f(r1, r2);
        if (r6 == false) goto L15;
        int r7 = H3(r5);
        if (this.k != r7) goto L10;
        return;
    L10:
        this.k = r7;
        ViewGroup.LayoutParams r8 = getLayoutParams();
        if (r8 == null) goto L14;
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) r8;
        r9.height = r7;
        setLayoutParams(r9);
        return;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L15:
        return;
    L4:
        J3();
        r0 = DyResLoader.a;
        r1 = this.h.b;
        r2 = com.yy.hiyo.plugintools.a.m;
        r3 = "icon_throw_thunder_bg_min";
        goto L5
    }

    static /* synthetic */ void O3(ThrowThunderOperatePanel r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.N3(r1, r2);
    }

    private final void P3() {
        e0 r0 = new e0();
        r0.p(true);
        String r1 = x0.k(R.string.throw_thunder_dialog_operate_clase);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.throw…der_dialog_operate_clase)");
        r0.q(r1);
        String r2 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_btn_no)");
        r0.o(r2);
        String r3 = x0.k(R.string.dialog_btn_yes);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dialog_btn_yes)");
        r0.s(r3);
        r0.n(new c(this));
        new h(getContext()).x(r0);
    }

    private final void Q3() {
        YYImageView r0 = this.h.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playAgainBg");
        com.yy.weight.extensions.k.Y(r0);
        YYImageView r1 = this.h.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.playAgainImg");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.h.o;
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

    private final void R3() {
        this.h.u.setText(x0.k(R.string.throw_thunder_tips_rank_people));
        YYConstraintLayout r0 = this.h.v;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.punishUserLy");
        com.yy.weight.extensions.k.J(r0);
        ConstraintLayout r1 = this.h.l.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.operateRankLy.root");
        com.yy.weight.extensions.k.Y(r1);
        if (this.f.t1() == true) goto L5;
    L7:
        O3(this, false, false, 2, null);
    L8:
        L3();
        return;
    L5:
        if (this.f.isGaming() == false) goto L7;
        O3(this, true, false, 2, null);
        goto L8
    }

    private final void S3() {
        this.h.u.setText(x0.k(R.string.throw_thunder_tips_punish_people));
        YYConstraintLayout r0 = this.h.v;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.punishUserLy");
        com.yy.weight.extensions.k.Y(r0);
        ConstraintLayout r1 = this.h.l.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.operateRankLy.root");
        com.yy.weight.extensions.k.E(r1);
        if (this.f.t1() == true) goto L5;
    L7:
        O3(this, false, false, 2, null);
    L8:
        getBinder().a();
        getBinder().d(this.f.getData());
        M3();
        return;
    L5:
        if (this.f.isGaming() == false) goto L7;
        O3(this, true, false, 2, null);
        goto L8
    }

    private final void T3(Rank r18, Rank r19) {
        Long r3 = r18.info.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "roomRankUser.info.uid");
        if (r3.longValue() <= 0) goto L9;
        YYTextView r4 = this.h.l.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.operateRankLy.rankUserOneNickTv");
        com.yy.weight.extensions.k.Y(r4);
        YYLinearLayout r5 = this.h.l.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.operateRankLy.rankUserOneValueTv");
        com.yy.weight.extensions.k.Y(r5);
        YYTextView r6 = this.h.l.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.operateRankLy.rankUserOneDefaultTv");
        com.yy.weight.extensions.k.E(r6);
        UserInfo r7 = r18.info;
        if (((int) r7.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L7;
        int r8 = R.drawable.icon_avatar_default_female;
    L8:
        float r12 = 60;
        g.F(this.h.l.f.getCircleImageView(), r7.avatar, w0.d(r12), w0.d(r12), x0.e(r8));
        com.yy.hiyo.plugintools.throwthunder.e r9 = com.yy.hiyo.plugintools.throwthunder.e.a;
        Long r10 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "it.uid");
        r9.b(r10.longValue(), new ThrowThunderOperatePanel$updateRankUser$1$1(this));
        this.h.l.c.setText(String.valueOf(r18.score));
    L10:
        Long r1 = r19.info.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "platformRankUser.info.uid");
        if (r1.longValue() <= 0) goto L17;
        YYTextView r11 = this.h.l.m;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.operateRankLy.rankUserTwoNickTv");
        com.yy.weight.extensions.k.Y(r11);
        YYLinearLayout r13 = this.h.l.n;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.operateRankLy.rankUserTwoValueTv");
        com.yy.weight.extensions.k.Y(r13);
        YYTextView r14 = this.h.l.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.operateRankLy.rankUserTwoDefaultTv");
        com.yy.weight.extensions.k.E(r14);
        UserInfo r2 = r19.info;
        if (((int) r2.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L15;
        int r15 = R.drawable.icon_avatar_default_female;
    L16:
        float r16 = 60;
        g.F(this.h.l.l.getCircleImageView(), r2.avatar, w0.d(r16), w0.d(r16), x0.e(r15));
        com.yy.hiyo.plugintools.throwthunder.e r17 = com.yy.hiyo.plugintools.throwthunder.e.a;
        Long r20 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r20, "it.uid");
        r17.b(r20.longValue(), new ThrowThunderOperatePanel$updateRankUser$2$1(this));
        this.h.l.j.setText(String.valueOf(r19.score));
        return;
    L15:
        r15 = R.drawable.icon_avatar_default_male;
        goto L16
    L17:
        YYTextView r21 = this.h.l.m;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.operateRankLy.rankUserTwoNickTv");
        com.yy.weight.extensions.k.E(r21);
        YYLinearLayout r22 = this.h.l.n;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.operateRankLy.rankUserTwoValueTv");
        com.yy.weight.extensions.k.E(r22);
        YYTextView r23 = this.h.l.k;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.operateRankLy.rankUserTwoDefaultTv");
        com.yy.weight.extensions.k.Y(r23);
        float r24 = 60;
        g.F(this.h.l.l.getCircleImageView(), "", w0.d(r24), w0.d(r24), x0.e(R.drawable.icon_throw_thunder_default_avatar));
        return;
    L7:
        r8 = R.drawable.icon_avatar_default_male;
        goto L8
    L9:
        YYTextView r25 = this.h.l.g;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.operateRankLy.rankUserOneNickTv");
        com.yy.weight.extensions.k.E(r25);
        YYLinearLayout r26 = this.h.l.h;
        Intrinsics.checkNotNullExpressionValue(r26, "binding.operateRankLy.rankUserOneValueTv");
        com.yy.weight.extensions.k.E(r26);
        YYTextView r27 = this.h.l.d;
        Intrinsics.checkNotNullExpressionValue(r27, "binding.operateRankLy.rankUserOneDefaultTv");
        com.yy.weight.extensions.k.Y(r27);
        float r28 = 60;
        g.F(this.h.l.f.getCircleImageView(), "", w0.d(r28), w0.d(r28), x0.e(R.drawable.icon_throw_thunder_default_avatar));
        goto L10
    }

    private final void V3(UserInfo r6, long r7) {
        this.h.k.setText(r6.nick);
        if (((int) r6.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L5;
        int r0 = R.drawable.icon_avatar_default_female;
    L6:
        com.yy.hiyo.plugintools.throwthunder.e r1 = com.yy.hiyo.plugintools.throwthunder.e.a;
        Long r2 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        r1.b(r2.longValue(), new ThrowThunderOperatePanel$updateThunderUser$1$1(this));
        float r3 = 70;
        g.F(this.h.i.getCircleImageView(), r6.avatar, w0.d(r3), w0.d(r3), x0.e(r0));
        setCharmText(r7);
        m1 r8 = new m1();
        Long r9 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "user.uid");
        r8.b = r9.longValue();
        this.h.h.c(r8);
        this.h.h.L3(this.f.getData());
        return;
    L5:
        r0 = R.drawable.icon_avatar_default_male;
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    private final l getMPanel() {
        return (l) this.i.getValue();
    }

    public static final /* synthetic */ p r3(ThrowThunderOperatePanel r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.throwthunder.ui.a s3(ThrowThunderOperatePanel r0) {
        return r0.f;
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
    private final void setCharmText(long r16) {
        String r7 = x0.l(R.string.throw_thunder_dialog_operate_diff_value, new Object[]{"&&&"});
        Intrinsics.checkNotNullExpressionValue(r7, "text");
        List r3 = kotlin.text.h.J0(r7, new String[]{"&&&"}, false, 0, 6, null);
        if (r3 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L11;
    L25:
        this.h.q.setText(x0.l(R.string.throw_thunder_dialog_operate_diff_value, new Object[]{String.valueOf(r16)}));
        return;
    L11:
        if (r3.size() != 2) goto L25;
        SpannableStringBuilder r6 = new SpannableStringBuilder();
        Iterator r4 = r3.iterator();
        int r8 = 0;
    L15:
        if (r4.hasNext() == false) goto L23;
        Object r9 = r4.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L19;
        r.v();
    L19:
        String r11 = (String) r9;
        if (r8 != 1) goto L22;
        int r12 = r6.length();
        String r13 = String.valueOf(r16);
        r6.append(r13);
        r6.setSpan(new AbsoluteSizeSpan(10, true), r12, r13.length() + r12, 17);
        int r14 = r6.length();
        r6.append(" ");
        Drawable r15 = x0.e(R.drawable.ic_charm_value);
        r15.setBounds(0, CommonExtensionsKt.d(1).intValue(), CommonExtensionsKt.d(11).intValue(), CommonExtensionsKt.d(11).intValue());
        r6.setSpan(new com.yy.weight.d(r15, 2, CommonExtensionsKt.d(1).floatValue(), CommonExtensionsKt.d(1).floatValue()), r14, r14 + 1, 17);
    L22:
        r6.append(r11);
        r8 = r10;
        goto L15
    L23:
        this.h.q.setText(r6);
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r5 = false;
        goto L9
    }

    public static final /* synthetic */ GetPgInfoRes t3(ThrowThunderOperatePanel r0) {
        return r0.m;
    }

    public static final /* synthetic */ long u3(ThrowThunderOperatePanel r2) {
        return r2.l;
    }

    public static final /* synthetic */ Context v3(ThrowThunderOperatePanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ void w3(ThrowThunderOperatePanel r0, GetPgInfoRes r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void y3(ThrowThunderOperatePanel r0, long r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void z3(ThrowThunderOperatePanel r0) {
        r0.P3();
    }

    public final void K3() {
        AbsChannelWindow r0 = this.j;
        if (r0 == null) goto L7;
        com.yy.framework.core.ui.e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        getBinder().a();
        this.j = null;
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.j = r3;
        if (r3 == null) goto L8;
        com.yy.framework.core.ui.e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.xc(getMPanel(), true);
    L8:
        if (this.f.isPlaying() == false) goto L10;
        S3();
        return;
    L10:
        R3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        K3();
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_status", sourceClass = ThrowThunderData.class)
    public final void onStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        ThunderGameStatus r3 = (ThunderGameStatus) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (b.a[r3.ordinal()] == 1) goto L7;
        R3();
        return;
    L7:
        S3();
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_user", sourceClass = ThrowThunderData.class)
    public final void onUserUpdate(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        ThunderMsg r7 = (ThunderMsg) r6.o();
        if (r7 == null) goto L13;
        Long r0 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "it.uid");
        if (r0.longValue() <= 0) goto L14;
        Long r8 = r7.uid;
        long r1 = this.l;
        if (r8 != null) goto L10;
    L11:
        M3();
        return;
    L10:
        if (r8.longValue() != r1) goto L11;
        return;
    L14:
        return;
    }
}
