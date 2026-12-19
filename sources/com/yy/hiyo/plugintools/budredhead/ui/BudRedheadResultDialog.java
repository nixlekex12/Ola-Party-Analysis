package com.yy.hiyo.plugintools.budredhead.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadPunishmentData;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.truthordare.EPunishmentType;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadResultDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final com.yy.hiyo.plugintools.budredhead.callback.c b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private HeadFrameImageView h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private YYImageView j;

    @NotNull
    private final Function0<Unit> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements j0 {
        final /* synthetic */ BudRedheadResultDialog a;

        b(BudRedheadResultDialog r1) {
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
            HeadFrameImageView r8 = BudRedheadResultDialog.g(this.a);
            if (r8 == null) goto L17;
            r8.setHeadFrame(r0);
            return;
        }
    }

    static {
        l = new a(null);
    }

    public BudRedheadResultDialog(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull com.yy.hiyo.plugintools.budredhead.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new BudRedheadResultDialog$binder$2(this));
        this.k = new BudRedheadResultDialog$timeoutRunnable$1(this);
    }

    public static /* synthetic */ void a(BudRedheadResultDialog r0, UserInfo r1, View r2) {
        t(r0, r1, r2);
    }

    public static /* synthetic */ void b(Function0 r0) {
        j(r0);
    }

    public static /* synthetic */ void c(Function0 r0) {
        p(r0);
    }

    public static /* synthetic */ void d(BudRedheadResultDialog r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void e(BudRedheadResultDialog r0, DialogInterface r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void f(Function0 r0) {
        l(r0);
    }

    public static final /* synthetic */ HeadFrameImageView g(BudRedheadResultDialog r0) {
        return r0.h;
    }

    private final void h(Dialog r6) {
        WindowManager.LayoutParams r2 = null;
        r6.setContentView(View.inflate(r6.getContext(), o(), null));
        Window r0 = r6.getWindow();
        if (r0 == null) goto L6;
        r2 = r0.getAttributes();
    L6:
        if (r2 == null) goto L9;
        r2.width = (int) (((double) a1.f().m()) * 0.834d);
    L9:
        if (r2 == null) goto L12;
        r2.height = ((int) ((((double) a1.f().m()) * 0.834d) * 1.193d)) + w0.d(50);
    L12:
        this.d = (YYTextView) r6.findViewById(R.id.punishContentTv);
        this.f = (YYTextView) r6.findViewById(R.id.punishTypeTv);
        this.g = (YYTextView) r6.findViewById(R.id.nickTv);
        this.h = (HeadFrameImageView) r6.findViewById(R.id.headImg);
        this.i = (RecycleImageView) r6.findViewById(R.id.bgImg);
        this.j = (YYImageView) r6.findViewById(R.id.punishTvBg);
        View r1 = r6.findViewById(R.id.titleTv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.titleTv)");
        FontUtils.FontType r3 = FontUtils.FontType.HagoTitle;
        FontUtils.d((YYTextView) r1, FontUtils.b(r3));
        YYTextView r4 = this.g;
        FontUtils.FontType r5 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r4, FontUtils.b(r5));
        FontUtils.d(this.d, FontUtils.b(r3));
        FontUtils.d(this.f, FontUtils.b(r5));
        Window r7 = r6.getWindow();
        if (r7 == null) goto L15;
        r7.setGravity(17);
    L15:
        Window r8 = r6.getWindow();
        if (r8 == null) goto L19;
        r8.setAttributes(r2);
    L19:
        r6.findViewById(R.id.closeImg).setOnClickListener(new h(this));
        r6.setOnDismissListener(new i(this));
    }

    private static final void i(BudRedheadResultDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final Function0<Unit> r3 = r1.k;
        com.yy.base.taskexecutor.u.Z(new j(r3));
        r1.b.dismiss();
    }

    private static final void j(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void k(BudRedheadResultDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final Function0<Unit> r3 = r1.k;
        com.yy.base.taskexecutor.u.Z(new k(r3));
        r1.q();
    }

    private static final void l(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final com.yy.base.event.kvo.helper.a m() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private final int o() {
        return R.layout.layout_bud_redhead_result_dialog;
    }

    private static final void p(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void q() {
        m().a();
    }

    private final void r(long r3) {
        ((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).at(r3, new b(this));
    }

    private final void s(final UserInfo r6) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L7;
        r0.setText(r6.nick);
    L7:
        if (((int) r6.sex.longValue()) != ESexType.ESTFemale.getValue()) goto L9;
        int r1 = R.drawable.icon_avatar_default_female;
    L10:
        Long r2 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        r(r2.longValue());
        HeadFrameImageView r3 = this.h;
        if (r3 == null) goto L13;
        CircleImageView r4 = r3.getCircleImageView();
    L14:
        float r5 = 60;
        com.yy.base.imageloader.g.F(r4, r6.avatar, w0.d(r5), w0.d(r5), x0.e(r1));
        HeadFrameImageView r7 = this.h;
        if (r7 == null) goto L18;
        r7.setOnClickListener(new f(this, r6));
        return;
    L18:
        return;
    L13:
        r4 = null;
        goto L14
    L9:
        r1 = R.drawable.icon_avatar_default_male;
        goto L10
    }

    private static final void t(BudRedheadResultDialog r0, UserInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$it");
        com.yy.hiyo.plugintools.budredhead.callback.c r3 = r0.b;
        Long r4 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.uid");
        r3.d(r4.longValue());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.X1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        if (r4 == null) goto L4;
        h(r4);
    L4:
        BudRedheadModuleData r5 = ((com.yy.hiyo.plugintools.budredhead.service.a) this.a.c3(com.yy.hiyo.plugintools.budredhead.service.a.class)).Nh();
        BudRedheadPunishmentData r0 = r5.getPunishmentData();
        m().a();
        m().d(r0);
        m().d(r5);
        final Function0<Unit> r6 = this.k;
        com.yy.base.taskexecutor.u.X(new g(r6), 3000);
    }

    @NotNull
    public final com.yy.hiyo.plugintools.budredhead.callback.c n() {
        return this.b;
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onBudPlayTypeChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Boolean r5 = (Boolean) r4.o();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.booleanValue() == false) goto L10;
        YYImageView r6 = this.j;
        if (r6 == null) goto L9;
        r6.setBackgroundResource(R.drawable.icon_bud_cp_bg);
    L9:
        DyResLoader r7 = DyResLoader.a;
        RecycleImageView r0 = this.i;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.plugintools.a.d;
        String r2 = "bg_bud_redhead_cp_result";
    L14:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        r7.f(r0, r1);
        return;
    L10:
        YYImageView r8 = this.j;
        if (r8 == null) goto L13;
        r8.setBackgroundResource(R.drawable.icon_bud_bg);
    L13:
        r7 = DyResLoader.a;
        r0 = this.i;
        r1 = com.yy.hiyo.plugintools.a.f;
        r2 = "bg_bud_redhead_result";
        goto L14
    }

    @KvoMethodAnnotation(name = "key_punishment_content", sourceClass = BudRedheadPunishmentData.class)
    public final void onContentUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        YYTextView r0 = this.d;
        if (r0 == null) goto L11;
        String r3 = (String) r2.o();
        if (r3 != null) goto L9;
        r3 = "";
    L9:
        r0.setText(r3);
        return;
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
        YYTextView r1 = this.f;
        if (r1 == null) goto L14;
        r1.setText(x0.k(r4));
        return;
    L14:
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
        s(r3);
        return;
    }
}
