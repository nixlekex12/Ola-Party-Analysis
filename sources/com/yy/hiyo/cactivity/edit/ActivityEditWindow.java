package com.yy.hiyo.cactivity.edit;

import android.content.ClipData;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import biz.ChannelType;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.cactivity.base.bean.Theme;
import com.yy.hiyo.cactivity.base.service.f;
import com.yy.hiyo.cactivity.create.ActivityCreateWindow;
import com.yy.hiyo.cactivity.create.d0;
import com.yy.hiyo.cactivity.databinding.l;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.GetRes;
import net.ihago.channel.srv.callact.ModifyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityEditWindow extends ActivityCreateWindow {

    @NotNull
    private final com.yy.hiyo.cactivity.base.param.b B;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.d C;

    @Nullable
    private ActInfo D;
    private boolean E;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<ModifyRes> {
        final /* synthetic */ ActivityEditWindow a;
        final /* synthetic */ Ref$BooleanRef b;

        /* JADX INFO: renamed from: com.yy.hiyo.cactivity.edit.ActivityEditWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1184a implements Runnable {
            final /* synthetic */ Ref$BooleanRef a;
            final /* synthetic */ ActivityEditWindow b;

            public RunnableC1184a(Ref$BooleanRef r1, ActivityEditWindow r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.element == false) goto L5;
                h r0 = ActivityEditWindow.re(this.b);
                e0 r1 = new e0();
                r1.f();
                String r2 = x0.k(R.string.ca_activity_need_review_tip);
                Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.ca_activity_need_review_tip)");
                r1.q(r2);
                r0.x(r1);
            L5:
                d0.a.a(this.b.getCallBacks(), false, 1, null);
            }
        }

        a(ActivityEditWindow r1, Ref$BooleanRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ModifyRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ActivityEditWindow.ie(this.a);
        }

        public void a(@Nullable ModifyRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            ActivityEditWindow.ie(this.a);
            com.yy.hiyo.cactivity.base.service.h r6 = ActivityEditWindow.oe(this.a).VG();
            ActInfo r7 = ActivityEditWindow.se(this.a);
            Intrinsics.e(r7);
            String r8 = r7.act_id;
            Intrinsics.checkNotNullExpressionValue(r8, "lastAct!!.act_id");
            com.yy.hiyo.cactivity.base.service.h.a.a(r6, r8, 0, 2, null);
            ToastUtils.n(g.b, x0.k(R.string.toast_save_success));
            u.X(new RunnableC1184a(this.b, this.a), 1000);
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ ActivityEditWindow a;

        b(ActivityEditWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            this.a.getCallBacks().Le(true);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<GetRes> {
        final /* synthetic */ ActivityEditWindow a;

        c(ActivityEditWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ActivityEditWindow.Ee(this.a);
        }

        public void a(@NotNull GetRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r3, "ext");
            ActivityEditWindow.pe(this.a).F.hideAllStatus();
            ActivityEditWindow.ze(this.a, r2.act_info);
            ActivityEditWindow.Be(this.a, r2);
            ActivityEditWindow.ue(this.a, r2);
            ActivityEditWindow.De(this.a, r2);
            ActivityEditWindow.Ae(this.a, r2);
            ActivityEditWindow.xe(this.a, r2);
            ActivityEditWindow.we(this.a, r2);
            ActivityEditWindow.he(this.a);
        }
    }

    public ActivityEditWindow(@NotNull com.yy.hiyo.cactivity.base.param.b r3, @NotNull com.yy.hiyo.cactivity.base.bean.d r4, @Nullable Context r5, @NotNull d0 r6) {
        Intrinsics.checkNotNullParameter(r3, "editParam");
        Intrinsics.checkNotNullParameter(r4, "configData");
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        super(new com.yy.hiyo.cactivity.base.param.a(r3.b()), r4, r5, r6);
        this.B = r3;
        this.C = (com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class);
    }

    public static final /* synthetic */ void Ae(ActivityEditWindow r0, GetRes r1) {
        r0.setName(r1);
    }

    public static final /* synthetic */ void Be(ActivityEditWindow r0, GetRes r1) {
        r0.setRoomInfo(r1);
    }

    public static final /* synthetic */ void De(ActivityEditWindow r0, GetRes r1) {
        r0.setTheme(r1);
    }

    public static final /* synthetic */ void Ee(ActivityEditWindow r0) {
        r0.Re();
    }

    private final void Fe() {
        String r0 = getBinding().t.getText().toString();
        String r1 = getBinding().s.getText().toString();
        View r2 = getBinding().H.getRightView();
        boolean r4 = true;
        if (this.D != null) goto L5;
    L47:
        r4 = false;
    L48:
        r2.setEnabled(r4);
        return;
    L5:
        if (Od() == false) goto L47;
        if (getThemeId().length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L47;
        if (r0.length() <= 0) goto L14;
        boolean r5 = true;
    L15:
        if (r5 == false) goto L19;
        ActInfo r6 = this.D;
        Intrinsics.e(r6);
        if (Intrinsics.c(r0, r6.name) == false) goto L48;
    L19:
        if (r1.length() <= 0) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L25;
        ActInfo r8 = this.D;
        Intrinsics.e(r8);
        if (Intrinsics.c(r1, r8.desc) == false) goto L48;
    L25:
        String r9 = getMCoverUrl();
        ActInfo r10 = this.D;
        Intrinsics.e(r10);
        if (Intrinsics.c(r9, r10.cover) == false) goto L48;
        long r11 = getMStartTime() / 1000;
        ActInfo r12 = this.D;
        Intrinsics.e(r12);
        Long r13 = r12.start_at;
        if (r13 == null) goto L48;
        if (r11 != r13.longValue()) goto L48;
        long r14 = getMEndTime() / 1000;
        ActInfo r15 = this.D;
        Intrinsics.e(r15);
        Long r16 = r15.end_at;
        if (r16 == null) goto L48;
        if (r14 != r16.longValue()) goto L48;
        String r17 = getThemeId();
        ActInfo r18 = this.D;
        Intrinsics.e(r18);
        if (Intrinsics.c(r17, r18.theme_id) == false) goto L48;
        if (this.E == false) goto L47;
        ActInfo r19 = this.D;
        if (r19 == null) goto L44;
        boolean r20 = Intrinsics.c(Boolean.valueOf(getBinding().T.isChecked()), r19.is_allow_guest);
    L45:
        if (r20 == true) goto L47;
    L44:
        r20 = false;
        goto L45
    L21:
        r7 = false;
        goto L22
    L14:
        r5 = false;
        goto L15
    L9:
        r3 = false;
        goto L10
    }

    private final int Ie(long r2) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r2);
        return r0.get(11);
    }

    private final int Je(long r4) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r4 * 1000);
        return r0.get(12);
    }

    private static final void Ke(ActivityEditWindow r13, View r14) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        ActInfo.Builder r15 = new ActInfo.Builder();
        ActInfo r0 = r13.D;
        Intrinsics.e(r0);
        ActInfo.Builder r16 = r15.act_id(r0.act_id);
        ActInfo.Builder r1 = new ActInfo.Builder();
        Ref$BooleanRef r2 = new Ref$BooleanRef();
        String r3 = r13.getBinding().t.getText().toString();
        ActInfo r4 = r13.D;
        Intrinsics.e(r4);
        if (Intrinsics.c(r3, r4.name) == true) goto L5;
        r16.name = r3;
        r1.name = "1";
    L5:
        String r5 = r13.getBinding().s.getText().toString();
        ActInfo r6 = r13.D;
        Intrinsics.e(r6);
        if (Intrinsics.c(r5, r6.desc) == true) goto L8;
        r16.desc = r5;
        r1.desc = "1";
    L8:
        String r7 = r13.getMCoverUrl();
        ActInfo r8 = r13.D;
        Intrinsics.e(r8);
        if (Intrinsics.c(r7, r8.cover) == true) goto L11;
        r16.cover = r13.getMCoverUrl();
        r1.cover = "1";
        r2.element = true;
    L11:
        long r9 = r13.getMStartTime() / 1000;
        ActInfo r10 = r13.D;
        Intrinsics.e(r10);
        Long r11 = r10.start_at;
        if (r11 != null) goto L15;
    L16:
        r16.start_at = r13.getMStartTime() / 1000;
        r1.start_at = 1;
    L17:
        long r12 = r13.getMEndTime() / 1000;
        ActInfo r17 = r13.D;
        Intrinsics.e(r17);
        Long r18 = r17.end_at;
        if (r18 != null) goto L21;
    L22:
        r16.end_at = r13.getMEndTime() / 1000;
        r1.end_at = 1;
    L23:
        String r19 = r13.getThemeId();
        ActInfo r20 = r13.D;
        Intrinsics.e(r20);
        if (Intrinsics.c(r19, r20.theme_id) == true) goto L27;
        r16.theme_id = r13.getThemeId();
        r1.theme_id = "1";
    L27:
        if (r13.E == false) goto L34;
        ActInfo r21 = r13.D;
        if (r21 == null) goto L31;
        boolean r22 = Intrinsics.c(Boolean.valueOf(r13.getBinding().T.isChecked()), r21.is_allow_guest);
    L32:
        if (r22 == true) goto L34;
        r16.is_allow_guest = r13.getBinding().T.isChecked();
        r1.is_allow_guest = true;
        goto L34
    L31:
        r22 = false;
    L34:
        r13.be();
        f r23 = r13.C.Ht();
        ActInfo r110 = r16.build();
        Intrinsics.checkNotNullExpressionValue(r110, "builder.build()");
        ActInfo r24 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r24, "selector.build()");
        r23.b(r110, r24, new a(r13, r2));
        return;
    L21:
        if (r12 == r18.longValue()) goto L23;
    L15:
        if (r9 == r11.longValue()) goto L17;
        goto L16
    }

    private final void Le() {
        getBinding().F.showLoading();
        this.C.VG().k(this.B.a(), new c(this));
    }

    private static final void Oe(ActivityEditWindow r1, GetRes r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$res");
        q1.g(r1.getContext()).setPrimaryClip(ClipData.newPlainText("", r2.cinfo.ccute_info.vcid));
        ToastUtils.l(r1.getContext(), R.string.channel_setting_copy_id);
    }

    private static final void Pe(ActivityEditWindow r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Fe();
    }

    private final void Re() {
        getBinding().F.showError();
        getBinding().F.setOnStatusClickListener(new com.yy.hiyo.cactivity.edit.a(this));
    }

    private static final void Se(ActivityEditWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Le();
    }

    public static /* synthetic */ void de(ActivityEditWindow r0, CompoundButton r1, boolean r2) {
        Pe(r0, r1, r2);
    }

    public static /* synthetic */ void ee(ActivityEditWindow r0, View r1) {
        Ke(r0, r1);
    }

    public static /* synthetic */ void fe(ActivityEditWindow r0, View r1) {
        Se(r0, r1);
    }

    public static /* synthetic */ void ge(ActivityEditWindow r0, GetRes r1, View r2) {
        Oe(r0, r1, r2);
    }

    public static final /* synthetic */ void he(ActivityEditWindow r0) {
        r0.Fe();
    }

    public static final /* synthetic */ void ie(ActivityEditWindow r0) {
        r0.id();
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.service.d oe(ActivityEditWindow r0) {
        return r0.C;
    }

    public static final /* synthetic */ l pe(ActivityEditWindow r0) {
        return r0.getBinding();
    }

    public static final /* synthetic */ h re(ActivityEditWindow r0) {
        return r0.getDialogManager();
    }

    public static final /* synthetic */ ActInfo se(ActivityEditWindow r0) {
        return r0.D;
    }

    private final void setCover(GetRes r3) {
        com.yy.base.imageloader.g.Q(getBinding().g, r3.act_info.cover);
        YYImageView r0 = getBinding().y;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivUploadImg");
        k.E(r0);
        YYTextView r1 = getBinding().j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.btnUploadImg");
        k.E(r1);
        YYTextView r2 = getBinding().L;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvCoverTip");
        k.E(r2);
        getBinding().g.setOnClickListener(null);
        YYFrameLayout r4 = getBinding().u;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivChangeCover");
        k.Y(r4);
        String r5 = r3.act_info.cover;
        Intrinsics.checkNotNullExpressionValue(r5, "res.act_info.cover");
        setMCoverUrl(r5);
    }

    private final void setDate(GetRes r8) {
        long r0 = r8.act_info.start_at.longValue() * 1000;
        setMStartTime(r0);
        setMStartDate(r0);
        setMStartHour(Ie(r0));
        setMStarMinute(Je(r0));
        YYTextView r4 = getBinding().E;
        com.yy.base.utils.d r5 = com.yy.base.utils.d.a;
        r4.setText(r5.e(r0 / 1000, "yyyyMMdd HHmm"));
        long r1 = r8.act_info.end_at.longValue() * 1000;
        setMEndTime(r1);
        setMEndDate(r1);
        setMStartHour(Ie(r1));
        setMEndMinute(Je(r1));
        getBinding().r.setText(r5.e(r1 / 1000, "yyyyMMdd HHmm"));
    }

    private final void setDesc(GetRes r2) {
        getBinding().s.setText(r2.act_info.desc);
    }

    private final void setName(GetRes r2) {
        getBinding().t.setText(r2.act_info.name);
    }

    private final void setRoomInfo(final GetRes r6) {
        Integer r0 = r6.cinfo.channel_type;
        int r1 = ChannelType.CT_TOP.getValue();
        int r2 = 0;
        if (r0 != null) goto L6;
    L8:
        boolean r3 = false;
    L9:
        this.E = r3;
        RoundImageView r4 = getBinding().x;
        if (this.E == false) goto L12;
        String r5 = r6.cinfo.avatar;
    L13:
        com.yy.base.imageloader.g.D(r4, r5, 45, 45, R.drawable.icon_avatar_default_male);
        getBinding().Q.setText(r6.cinfo.name);
        getBinding().P.setText("ID: " + r6.cinfo.ccute_info.vcid);
        getBinding().v.setOnClickListener(new com.yy.hiyo.cactivity.edit.b(this, r6));
        YYConstraintLayout r7 = getBinding().B;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.permissionContainer");
        if (this.E == true) goto L17;
        r2 = 8;
    L17:
        r7.setVisibility(r2);
        if (this.E == false) goto L21;
        getBinding().T.setOnCheckedChangeListener(new com.yy.hiyo.cactivity.edit.c(this));
        return;
    L21:
        return;
    L12:
        r5 = r6.cinfo.room_avatar;
        goto L13
    L6:
        if (r0.intValue() != r1) goto L8;
        r3 = true;
        goto L9
    }

    private final void setTheme(GetRes r5) {
        Iterator<T> r0 = com.yy.hiyo.cactivity.base.bean.d.c.a().m().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Theme r1 = (Theme) r0.next();
        r1.setSelect(Intrinsics.c(r5.act_info.theme_id, r1.getId()));
        goto L4
    }

    public static final /* synthetic */ void ue(ActivityEditWindow r0, GetRes r1) {
        r0.setCover(r1);
    }

    public static final /* synthetic */ void we(ActivityEditWindow r0, GetRes r1) {
        r0.setDate(r1);
    }

    public static final /* synthetic */ void xe(ActivityEditWindow r0, GetRes r1) {
        r0.setDesc(r1);
    }

    public static final /* synthetic */ void ze(ActivityEditWindow r0, ActInfo r1) {
        r0.D = r1;
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    protected void Dd() {
        YYImageView r0 = getBinding().w;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivHelp");
        k.E(r0);
        getBinding().H.setRightLayout(R.layout.layout_channel_act_save_btn);
        ViewGroup.LayoutParams r1 = getBinding().H.getRightView().getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
    L6:
        if (r2 == null) goto L9;
        r2.setMarginEnd(CommonExtensionsKt.d(5).intValue());
    L9:
        getBinding().H.getRightView().setEnabled(false);
        getBinding().H.getRightView().setOnClickListener(new d(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    protected void Ld() {
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    protected void Qd() {
        Fe();
    }

    public final boolean Y6() {
        if (getBinding().H.getRightView().isEnabled() == false) goto L6;
        f0 r0 = new f0.e().e(x0.k(R.string.ca_abandon_modify)).f(x0.k(R.string.gender_select_dialog_confirm)).d(new b(this)).a();
        getDialogLinkManager().x(r0);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    public void ed() {
        Fe();
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    protected void gd() {
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        Le();
    }

    @Override // com.yy.hiyo.cactivity.create.ActivityCreateWindow
    protected void sd() {
        YYTextView r0 = getBinding().i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.btnCreate");
        k.E(r0);
    }
}
