package com.yy.hiyo.user.profile.edit;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.ESexType;
import biz.UserInfo;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.f0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.j0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ab;
import com.yy.appbase.unifyconfig.config.w4;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.hiyo.user.profile.k2;
import com.yy.hiyo.user.profile.widget.NewEditProfileItemView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.uinfo.api.uinfo.ERet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewEditProfileInfoWindow extends DefaultWindow {

    @NotNull
    private final com.yy.hiyo.user.profile.edit.j a;

    @Nullable
    private BaseQuickAdapter<String, BaseViewHolder> b;

    @NotNull
    private ArrayList<String> c;

    @Nullable
    private String d;
    private int f;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h g;
    private final UserInfo.Builder h;

    @NotNull
    private final UserInfo.Builder i;
    private boolean j;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private CircleImageView l;
    private boolean m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    @NotNull
    private final com.yy.hiyo.user.databinding.d o;
    private long p;

    @Nullable
    private UserInfoKS q;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.f r;

    @Nullable
    private Pair<String, String> s;

    @NotNull
    private final j t;

    @NotNull
    private String u;
    private final int v;

    public static final class a extends androidx.recyclerview.widget.l.e {
        final /* synthetic */ NewEditProfileInfoWindow a;

        a(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void clearView(@NotNull RecyclerView r3, @NotNull RecyclerView.a0 r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            Intrinsics.checkNotNullParameter(r4, "viewHolder");
            super.clearView(r3, r4);
            NewEditProfileInfoWindow r5 = this.a;
            View r6 = r4.itemView;
            Intrinsics.checkNotNullExpressionValue(r6, "it.itemView");
            NewEditProfileInfoWindow.Ld(r5, r6, 1.2f, 1.0f);
        }

        @Override // androidx.recyclerview.widget.l.e
        public int getMovementFlags(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            Intrinsics.checkNotNullParameter(r3, "viewHolder");
            if (TextUtils.isEmpty((CharSequence) kotlin.collections.r.k0(NewEditProfileInfoWindow.yd(this.a), r3.getAdapterPosition())) == false) goto L7;
            return androidx.recyclerview.widget.l.e.makeMovementFlags(0, 0);
        L7:
            return androidx.recyclerview.widget.l.e.makeMovementFlags(15, 0);
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean isItemViewSwipeEnabled() {
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean isLongPressDragEnabled() {
            return true;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean onMove(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3, @NotNull RecyclerView.a0 r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            Intrinsics.checkNotNullParameter(r3, "viewHolder");
            Intrinsics.checkNotNullParameter(r4, "target");
            int r5 = r4.getAdapterPosition();
            int r6 = r3.getAdapterPosition();
            if (TextUtils.isEmpty((CharSequence) kotlin.collections.r.k0(NewEditProfileInfoWindow.yd(this.a), r5)) == false) goto L5;
            return false;
        L5:
            if (TextUtils.isEmpty((CharSequence) kotlin.collections.r.k0(NewEditProfileInfoWindow.yd(this.a), r6)) == true) goto L14;
            Collections.swap(NewEditProfileInfoWindow.yd(this.a), r6, r5);
            RecyclerView.Adapter r7 = r2.getAdapter();
            if (r7 == null) goto L13;
            r7.notifyItemMoved(r6, r5);
            return true;
        L13:
            return true;
        L14:
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSelectedChanged(@Nullable RecyclerView.a0 r3, int r4) {
            super.onSelectedChanged(r3, r4);
            if (r4 != 0) goto L5;
            ArrayList r5 = new ArrayList();
            r5.addAll(NewEditProfileInfoWindow.yd(this.a));
            r5.remove("");
            this.a.oe(r5);
            return;
        L5:
            if (r4 != 2) goto L13;
            if (r3 == null) goto L11;
            NewEditProfileInfoWindow r6 = this.a;
            View r7 = r3.itemView;
            Intrinsics.checkNotNullExpressionValue(r7, "it.itemView");
            NewEditProfileInfoWindow.Ld(r6, r7, 1.0f, 1.2f);
            return;
        L11:
            return;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSwiped(@NotNull RecyclerView.a0 r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "viewHolder");
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ NewEditProfileInfoWindow a;

        b(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            k2.o(false, "");
            com.yy.framework.core.v.r().a(com.yy.hiyo.user.base.e.g);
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
            Object r0 = NewEditProfileInfoWindow.wd(this.a).f.getTag();
            if (r0 == null) goto L5;
            String r1 = r0.toString();
        L7:
            if (com.yy.appbase.util.a.c(r1) == false) goto L10;
            int r2 = x0.b(R.color.error_toast_bg);
            com.yy.appbase.ui.toast.h.j(x0.k(R.string.edit_profile_birth_restriction), r2, 4000, 20, 0.0f, false);
            return;
        L10:
            this.a.ge();
            k2.o(true, this.a.getReportEditType());
            return;
        L5:
            r1 = null;
            goto L7
        }
    }

    public static final class c implements com.yy.appbase.callback.d {
        final /* synthetic */ NewEditProfileInfoWindow a;

        c(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "text");
            com.yy.base.featurelog.c.m("onBioClick onTextSave text = " + r4);
            com.yy.base.featurelog.d.b("FTModifyProfile", "onBioClick onTextSave text = " + r4, new Object[0]);
            this.a.De(r4);
            NewEditProfileInfoWindow.Dd(this.a).sign(r4);
            NewEditProfileInfoWindow.Fd(this.a).sign("1");
            NewEditProfileInfoWindow.Od(this.a, true);
            k2.i(1);
            this.a.setReportEditType(this.a.getReportEditType() + "#1");
        }

        @Override // com.yy.appbase.callback.d
        public void b() {
            k2.h(1);
        }

        @Override // com.yy.appbase.callback.d
        public void c(@NotNull String r1) {
            com.yy.appbase.callback.d.a.a(this, r1);
        }

        @Override // com.yy.appbase.callback.d
        public void d(@NotNull FrameLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
        }

        @Override // com.yy.appbase.callback.d
        @NotNull
        public String getText() {
            return NewEditProfileInfoWindow.wd(this.a).u.getText().toString();
        }
    }

    public static final class d implements j0.a {
        final /* synthetic */ NewEditProfileInfoWindow a;

        d(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.j0.a
        public void onCancel() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(@NotNull DatePicker r3, int r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r3, "view");
            String r7 = com.yy.appbase.util.a.b(r4, r5, r6);
            Intrinsics.checkNotNullExpressionValue(r7, "getBirthdayString(year, month, dayOfMonth)");
            if (NewEditProfileInfoWindow.Kd(this.a, r7) == true) goto L6;
            NewEditProfileInfoWindow.wd(this.a).f.setTextContent(com.yy.hiyo.user.base.d.c(r7));
            NewEditProfileInfoWindow.wd(this.a).f.setTag(r7);
            NewEditProfileInfoWindow.Dd(this.a).birthday(r7);
            NewEditProfileInfoWindow r8 = this.a;
            NewEditProfileInfoWindow.Md(r8, NewEditProfileInfoWindow.Bd(r8) & (-2));
            NewEditProfileInfoWindow.Dd(this.a).flag_bit(Long.valueOf(NewEditProfileInfoWindow.Bd(this.a)));
            NewEditProfileInfoWindow.Fd(this.a).flag_bit(1L);
            NewEditProfileInfoWindow.Fd(this.a).birthday("1");
            NewEditProfileInfoWindow.Od(this.a, true);
            return;
        }
    }

    public static final class e implements com.yy.appbase.service.callback.c0 {
        final /* synthetic */ String a;
        final /* synthetic */ NewEditProfileInfoWindow b;

        e(String r1, NewEditProfileInfoWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "imageUrl");
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4);
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4, new Object[0]);
            NewEditProfileInfoWindow r6 = this.b;
            r6.Be(r4, NewEditProfileInfoWindow.Cd(r6));
            NewEditProfileInfoWindow.Dd(this.b).avatar(r4);
            NewEditProfileInfoWindow.Fd(this.b).avatar("1");
            NewEditProfileInfoWindow.Od(this.b, true);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
            this.b.hideLoading();
            ToastUtils.q(this.b.getContext(), x0.k(R.string.upload_success), 0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
            this.b.setReportEditType(this.b.getReportEditType() + "#2");
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r3, @Nullable String r4, @Nullable String r5) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r5);
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onResponseError response = " + r5, new Object[0]);
            if (r3 == ERet.KRetUinfoAvatarLimit.getValue()) goto L5;
            ToastUtils.q(this.b.getContext(), x0.k(R.string.upload_failed), 0);
        L5:
            this.b.hideLoading();
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onError = " + r3, new Object[0]);
            ToastUtils.q(this.b.getContext(), x0.k(R.string.upload_failed), 0);
            this.b.hideLoading();
        }
    }

    @SourceDebugExtension
    public static final class f implements com.yy.appbase.service.callback.v {
        final /* synthetic */ NewEditProfileInfoWindow a;
        final /* synthetic */ boolean b;

        f(NewEditProfileInfoWindow r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@NotNull String r5, long r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.featurelog.c.m("onCompleteClick onResponseError  response = " + r5);
            com.yy.base.featurelog.d.b("FTModifyProfile", "onCompleteClick onResponseError  response = " + r5, new Object[0]);
            NewEditProfileInfoWindow.vd(this.a);
            if (r6 != (-1)) goto L8;
            if (Intrinsics.c("KReturnParamError", r5) == false) goto L8;
            Context r7 = this.a.getContext();
            int r8 = R.string.toast_illegal_string;
        L13:
            ToastUtils.q(r7, x0.k(r8), 0);
            return;
        L8:
            if (r6 == NewEditProfileInfoWindow.xd(this.a)) goto L10;
        L12:
            r7 = this.a.getContext();
            r8 = R.string.submission_failed;
            goto L13
        L10:
            if (p1.G(r5) == false) goto L12;
            ToastUtils.q(this.a.getContext(), r5, 0);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.featurelog.c.m("onCompleteClick onUISuccess");
            com.yy.base.featurelog.d.b("FTModifyProfile", "onCompleteClick onUISuccess", new Object[0]);
            ToastUtils.q(this.a.getContext(), x0.k(R.string.submission_ok), 0);
            com.yy.framework.core.v.r().a(com.yy.hiyo.user.base.e.g);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
            NewEditProfileInfoWindow.vd(this.a);
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_USER_TXT});
            if (this.b == false) goto L6;
            NewEditProfileInfoWindow.Pd(this.a);
            return;
        }
    }

    public static final class g implements com.yy.appbase.callback.d {
        final /* synthetic */ NewEditProfileInfoWindow a;

        g(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "text");
            com.yy.base.featurelog.c.m("onHometownClick onTextSave text = " + r4);
            com.yy.base.featurelog.d.b("FTModifyProfile", "onHometownClick onTextSave text = " + r4, new Object[0]);
            NewEditProfileInfoWindow.wd(this.a).i.setTextContent(r4);
            NewEditProfileInfoWindow.Dd(this.a).hometown(r4);
            NewEditProfileInfoWindow.Fd(this.a).hometown("1");
            NewEditProfileInfoWindow.Od(this.a, true);
            k2.i(6);
            this.a.setReportEditType(this.a.getReportEditType() + "#6");
        }

        @Override // com.yy.appbase.callback.d
        public void b() {
            k2.h(6);
        }

        @Override // com.yy.appbase.callback.d
        public void c(@NotNull String r1) {
            com.yy.appbase.callback.d.a.a(this, r1);
        }

        @Override // com.yy.appbase.callback.d
        public void d(@NotNull FrameLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
        }

        @Override // com.yy.appbase.callback.d
        @NotNull
        public String getText() {
            String r0 = NewEditProfileInfoWindow.wd(this.a).i.getTextContent();
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }
    }

    public static final class h implements com.yy.appbase.callback.d {
        final /* synthetic */ NewEditProfileInfoWindow a;

        h(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.d
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "text");
            NewEditProfileInfoWindow.wd(this.a).k.setTextContent(r3);
            NewEditProfileInfoWindow.Dd(this.a).nick(r3);
            NewEditProfileInfoWindow.Fd(this.a).nick("1");
            NewEditProfileInfoWindow.Od(this.a, true);
            k2.i(3);
            this.a.setReportEditType(this.a.getReportEditType() + "#3");
        }

        @Override // com.yy.appbase.callback.d
        public void b() {
            k2.h(3);
        }

        @Override // com.yy.appbase.callback.d
        public void c(@NotNull String r1) {
            com.yy.appbase.callback.d.a.a(this, r1);
        }

        @Override // com.yy.appbase.callback.d
        public void d(@NotNull FrameLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
        }

        @Override // com.yy.appbase.callback.d
        @NotNull
        public String getText() {
            String r0 = NewEditProfileInfoWindow.wd(this.a).k.getTextContent();
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }
    }

    public static final class i implements com.yy.appbase.service.callback.c0 {
        i() {
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(@NotNull String r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "imageUrl");
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.B));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
        }
    }

    public static final class j implements com.yy.hiyo.user.base.basic.e {
        final /* synthetic */ NewEditProfileInfoWindow a;

        j(NewEditProfileInfoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.base.basic.e
        @NotNull
        public String a() {
            Pair r0 = NewEditProfileInfoWindow.Gd(this.a);
            if (r0 == null) goto L6;
            String r1 = (String) r0.getSecond();
            if (r1 == null) goto L6;
            return r1;
        L6:
            return "";
        }

        @Override // com.yy.hiyo.user.base.basic.e
        @NotNull
        public String b() {
            Pair r0 = NewEditProfileInfoWindow.Gd(this.a);
            if (r0 == null) goto L6;
            String r1 = (String) r0.getFirst();
            if (r1 == null) goto L6;
            return r1;
        L6:
            return "";
        }

        @Override // com.yy.hiyo.user.base.basic.e
        public void c(int r7, @Nullable com.yy.framework.core.ui.dialog.frame.h r8) {
            com.yy.base.featurelog.c.m("onChangeGenderClick submit sex = " + r7);
            com.yy.base.featurelog.d.b("FTModifyProfile", "onChangeGenderClick submit sex = " + r7, new Object[0]);
            NewEditProfileInfoWindow.zd(this.a).a();
            NewEditProfileInfoWindow.Ie(this.a, r7, 0, 2, null);
            NewEditProfileInfoWindow.Dd(this.a).sex(Long.valueOf((long) r7));
            NewEditProfileInfoWindow r9 = this.a;
            NewEditProfileInfoWindow.Md(r9, NewEditProfileInfoWindow.Bd(r9) & (-3));
            NewEditProfileInfoWindow.Dd(this.a).flag_bit(Long.valueOf(NewEditProfileInfoWindow.Bd(this.a)));
            NewEditProfileInfoWindow.Fd(this.a).sex(1L);
            NewEditProfileInfoWindow.Fd(this.a).flag_bit(1L);
            NewEditProfileInfoWindow.Od(this.a, true);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.b0, Integer.valueOf(r7)));
            this.a.setReportEditType(this.a.getReportEditType() + "#5");
        }

        @Override // com.yy.hiyo.user.base.basic.e
        public void d(@Nullable com.yy.framework.core.ui.dialog.frame.h r3) {
            com.yy.base.featurelog.c.m("onChangeGenderClick cancel");
            com.yy.base.featurelog.d.b("FTModifyProfile", "onChangeGenderClick cancel", new Object[0]);
            NewEditProfileInfoWindow.zd(this.a).a();
        }
    }

    public NewEditProfileInfoWindow(@NotNull Context r6, @NotNull com.yy.hiyo.user.profile.edit.j r7) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6, r7, "NewEditProfileInfoWindow");
        this.a = r7;
        this.c = new ArrayList();
        this.f = ESexType.ESTFemale.getValue();
        this.g = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        this.h = new UserInfo.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n()));
        this.i = new UserInfo.Builder();
        this.n = new com.yy.base.event.kvo.helper.a(this);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r3 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.d r9 = com.yy.hiyo.user.databinding.d.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…leWindowBinding::inflate)");
        this.o = r9;
        getBaseLayer().addView(r9.b());
        this.k = (RecycleImageView) findViewById(R.id.default_head_icon);
        this.l = (CircleImageView) findViewById(R.id.defaultAvatarShade);
        r9.k.setTextTitle(x0.k(R.string.profile_nickename));
        r9.f.setTextTitle(x0.k(R.string.profile_birthday));
        r9.h.setTextTitle(x0.k(R.string.profile_gender));
        r9.j.setTextTitle(x0.k(R.string.profile_label));
        r9.i.setTextTitle(x0.k(R.string.profile_hometown));
        r9.t.setLayoutManager(new GridLayoutManager(r6, 3));
        final int r10 = R.layout.new_item_album;
        final ArrayList<String> r0 = this.c;
        BaseQuickAdapter<String, BaseViewHolder> r2 = new AnonymousClass1(r10, r0);
        this.b = r2;
        r9.t.setAdapter(r2);
        r9.t.addItemDecoration(new com.yy.appbase.ui.widget.recycler.a(10));
        r9.p.setOnClickListener(new v(this));
        r9.q.setVisibility(0);
        r9.k.setOnClickListener(new z(this));
        r9.h.setOnClickListener(new a0(this));
        r9.f.setOnClickListener(new b0(this));
        r9.n.setOnClickListener(new c0(this));
        r9.w.setOnClickListener(new d0(this));
        r9.j.setOnClickListener(new l(this));
        r9.i.setOnClickListener(new m(this));
        r9.u.setOnClickListener(new n(this));
        r9.v.setOnClickListener(new o(this));
        r9.o.setOnClickListener(new w(this));
        BaseQuickAdapter<String, BaseViewHolder> r11 = this.b;
        if (r11 == null) goto L11;
        r11.setOnItemChildClickListener(new x(this));
    L11:
        new androidx.recyclerview.widget.l(new a(this)).d(r9.t);
        k2.b("profile_pg_head_show");
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.b1, this);
        UserInfoKS r12 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r12, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.n.d(r12);
        r9.l.setOnClickListener(new y());
        this.t = new j(this);
        this.u = "";
        this.v = 361;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = com.yy.hiyo.user.databinding.d.c(r13, null, false);
        goto L7
    }

    public static /* synthetic */ void Ac(NewEditProfileInfoWindow r0, View r1) {
        kd(r0, r1);
    }

    private static final void Ae(NewEditProfileInfoWindow r4, List r5, Ref$IntRef r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$realSize");
        r4.c.clear();
        r4.c.addAll(r5);
        String r7 = r4.c.get(0);
        if (r7 != null) goto L5;
    L10:
        boolean r8 = false;
    L11:
        if (r8 == false) goto L14;
        r4.c.remove(0);
    L14:
        if (r4.c.size() >= 9) goto L16;
        r4.c.add("");
        int r9 = r4.c.size() - 1;
    L17:
        r6.element = r9;
        BaseQuickAdapter<String, BaseViewHolder> r10 = r4.b;
        if (r10 == null) goto L20;
        r10.notifyDataSetChanged();
    L20:
        YYTextView r11 = r4.o.x;
        kotlin.jvm.internal.d0 r12 = kotlin.jvm.internal.d0.a;
        String r13 = x0.l(R.string.profile_edit_select, new Object[]{Integer.valueOf(r6.element), 9});
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.profi…edit_select, realSize, 9)");
        String r14 = String.format(r13, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r11.setText(r14);
        return;
    L16:
        r9 = r4.c.size();
        goto L17
    L5:
        if (r7.length() != 0) goto L7;
        boolean r15 = true;
    L8:
        if (r15 != true) goto L10;
        r8 = true;
        goto L11
    L7:
        r15 = false;
        goto L8
    }

    public static /* synthetic */ void Bc(NewEditProfileInfoWindow r0, View r1) {
        sd(r0, r1);
    }

    public static final /* synthetic */ long Bd(NewEditProfileInfoWindow r2) {
        return r2.p;
    }

    public static /* synthetic */ void Cc(NewEditProfileInfoWindow r0, long r1, int r3) {
        ue(r0, r1, r3);
    }

    public static final /* synthetic */ int Cd(NewEditProfileInfoWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ UserInfo.Builder Dd(NewEditProfileInfoWindow r0) {
        return r0.h;
    }

    public static /* synthetic */ void Ec(NewEditProfileInfoWindow r0) {
        xe(r0);
    }

    public static /* synthetic */ void Fc(NewEditProfileInfoWindow r0, BaseQuickAdapter r1, View r2, int r3) {
        ed(r0, r1, r2, r3);
    }

    public static final /* synthetic */ UserInfo.Builder Fd(NewEditProfileInfoWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ Pair Gd(NewEditProfileInfoWindow r0) {
        return r0.s;
    }

    public static /* synthetic */ void Ic(NewEditProfileInfoWindow r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ void Ie(NewEditProfileInfoWindow r0, int r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = -1;
    L5:
        r0.Fe(r1, r2);
    }

    public static /* synthetic */ void Jc(NewEditProfileInfoWindow r0) {
        Sd(r0);
    }

    public static /* synthetic */ void Kc(NewEditProfileInfoWindow r0, View r1) {
        dd(r0, r1);
    }

    public static final /* synthetic */ boolean Kd(NewEditProfileInfoWindow r0, String r1) {
        return r0.Vd(r1);
    }

    public static final /* synthetic */ void Ld(NewEditProfileInfoWindow r0, View r1, float r2, float r3) {
        r0.re(r1, r2, r3);
    }

    public static /* synthetic */ void Mc(NewEditProfileInfoWindow r0, List r1, Ref$IntRef r2) {
        Ae(r0, r1, r2);
    }

    public static final /* synthetic */ void Md(NewEditProfileInfoWindow r0, long r1) {
        r0.p = r1;
    }

    public static /* synthetic */ void Nc(NewEditProfileInfoWindow r0, View r1) {
        hd(r0, r1);
    }

    public static /* synthetic */ void Oc(NewEditProfileInfoWindow r0, String r1) {
        ee(r0, r1);
    }

    public static final /* synthetic */ void Od(NewEditProfileInfoWindow r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Pd(NewEditProfileInfoWindow r0) {
        r0.se();
    }

    private final void Qd() {
        com.yy.base.taskexecutor.u.W(new u(this));
    }

    public static /* synthetic */ void Sc(NewEditProfileInfoWindow r0, View r1) {
        rd(r0, r1);
    }

    private static final void Sd(NewEditProfileInfoWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.a();
    }

    public static /* synthetic */ void Tc(NewEditProfileInfoWindow r0, View r1) {
        cd(r0, r1);
    }

    public static /* synthetic */ void Uc(View r0) {
        gd(r0);
    }

    private final void Ud() {
        boolean r2 = false;
        if (com.yy.appbase.account.a.a().getBoolean("key_profile_complete_report", false) == true) goto L31;
        Object r0 = this.o.f.getTag();
        if (r0 == null) goto L7;
        String r1 = r0.toString();
    L8:
        int r3 = com.yy.appbase.util.a.a(r1);
        if (r3 > 0) goto L12;
        com.yy.appbase.thirdreport.h r4 = com.yy.appbase.thirdreport.h.a;
        ThirdTrackEvent r5 = new ThirdTrackEvent(ThirdTrackEvent.s);
    L11:
        r4.f(r5);
    L26:
        if (this.f != UserInfoKS.FEMALE) goto L28;
        com.yy.appbase.thirdreport.h r6 = com.yy.appbase.thirdreport.h.a;
        ThirdTrackEvent r7 = new ThirdTrackEvent(ThirdTrackEvent.u);
    L29:
        r6.f(r7);
        com.yy.appbase.account.a.a().putBoolean("key_profile_complete_report", true);
        return;
    L28:
        r6 = com.yy.appbase.thirdreport.h.a;
        r7 = new ThirdTrackEvent(ThirdTrackEvent.t);
        goto L29
    L12:
        if (1 <= r3) goto L14;
    L16:
        if (r2 == false) goto L18;
        r4 = com.yy.appbase.thirdreport.h.a;
        r5 = new ThirdTrackEvent(ThirdTrackEvent.o);
        goto L11
    L18:
        com.yy.appbase.thirdreport.h r8 = com.yy.appbase.thirdreport.h.a;
        r8.f(new ThirdTrackEvent(ThirdTrackEvent.p));
        if (r3 >= 25) goto L23;
        ThirdTrackEvent r9 = new ThirdTrackEvent(ThirdTrackEvent.q);
    L21:
        r8.f(r9);
        goto L26
    L23:
        if (r3 >= 35) goto L26;
        r9 = new ThirdTrackEvent(ThirdTrackEvent.r);
        goto L21
    L14:
        if (r3 >= 18) goto L16;
        r2 = true;
        goto L16
    L7:
        r1 = null;
        goto L8
    }

    public static /* synthetic */ void Vc(NewEditProfileInfoWindow r0, View r1) {
        pd(r0, r1);
    }

    private final boolean Vd(String r8) {
        if (r8 != null) goto L4;
    L8:
        int r1 = x0.b(R.color.error_toast_bg);
        com.yy.appbase.ui.toast.h.j(x0.k(R.string.edit_profile_birth_restriction), r1, 4000, 20, 0.0f, false);
        return true;
    L4:
        if (com.yy.appbase.util.a.c(r8) == true) goto L8;
        return false;
    }

    public static /* synthetic */ void Yc(NewEditProfileInfoWindow r0, View r1) {
        id(r0, r1);
    }

    public static /* synthetic */ void ad(com.yy.appbase.ui.dialog.q.a r0, NewEditProfileInfoWindow r1, DialogInterface r2, int r3) {
        be(r0, r1, r2, r3);
    }

    private static final void bd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(2);
        r0.de();
        k2.b("profile_pg_head_click");
    }

    private static final void be(com.yy.appbase.ui.dialog.q.a r4, NewEditProfileInfoWindow r5, DialogInterface r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "$builder");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        k2.i(4);
        if (com.yy.base.utils.m.a(r4.f()) == false) goto L6;
        ToastUtils.q(r5.getContext(), x0.k(R.string.toast_after_now), 0);
    L8:
        r6.dismiss();
        return;
    L6:
        if (r5.Vd(r4.f()) == true) goto L8;
        r5.o.f.setTextContent(com.yy.hiyo.user.base.d.c(r4.f()));
        r5.o.f.setTag(r4.f());
        r5.h.birthday(r4.f());
        long r0 = r5.p & (-2);
        r5.p = r0;
        r5.h.flag_bit(Long.valueOf(r0));
        r5.i.flag_bit(1L);
        r5.i.birthday("1");
        r5.j = true;
        r5.u += "#4";
        goto L8
    }

    private static final void cd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(3);
        r0.ie();
    }

    private static final void ce(DialogInterface r0, int r1) {
        k2.h(4);
        r0.dismiss();
    }

    private static final void dd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        CheckBox r2 = r0.o.g;
        r2.setChecked(!r2.isChecked());
    }

    private static final void ed(NewEditProfileInfoWindow r0, BaseQuickAdapter r1, View r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        int r4 = r2.getId();
        if (r4 != R.id.editPhoto) goto L9;
        if (TextUtils.isEmpty(r0.c.get(r3)) == true) goto L11;
        r0.a.Mh(r0.c.get(r3), r3);
        return;
    L11:
        r0.a.k4();
        return;
    L9:
        if (r4 != R.id.editAddPhoto) goto L14;
        k2.f("profile_photo_add_click");
        goto L11
    }

    private static final void ee(NewEditProfileInfoWindow r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (TextUtils.isEmpty(r5) == false) goto L6;
        ToastUtils.q(r4.getContext(), x0.k(R.string.upload_failed), 0);
        com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick avatar path is null", new Object[0]);
        return;
    L6:
        com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick path = " + r5, new Object[0]);
        r4.showLoading();
        com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick start upload image", new Object[0]);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).updateAvatar(r5, new e(r5, r4));
    }

    private static final void gd(View r1) {
        com.yy.framework.core.v.r().a(com.yy.appbase.a.E);
    }

    private static final void hd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(5);
        r0.fe();
    }

    private static final void id(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(4);
        r0.Zd();
    }

    private static final void kd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.onBack();
        if (r0.j == false) goto L6;
        k2.p(2);
        return;
    }

    private static final void od(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Object r2 = r0.o.f.getTag();
        if (r2 == null) goto L5;
        String r3 = r2.toString();
    L7:
        if (r0.Vd(r3) == false) goto L9;
        return;
    L9:
        r0.onBack();
        k2.f("profile_confirm_click");
        if (r0.j == false) goto L12;
        k2.p(1);
    L12:
        r0.Ud();
        return;
    L5:
        r3 = null;
        goto L7
    }

    private static final void pd(NewEditProfileInfoWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        k2.g(7);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.C, -1, -1, Integer.valueOf(r3.f));
        r3.u += "#7";
    }

    private final void pe(UserInfo.Builder r7, int r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025801");
        if (r7.sex != 0) goto L7;
        String r1 = "F";
    L8:
        r0.p("gender", r1);
        r0.p("data_source_id", String.valueOf(r8));
        if (TextUtils.isEmpty(r7.birthday) == true) goto L12;
        r0.p("birthday", r7.birthday);
    L12:
        if (TextUtils.isEmpty(r7.nick) == true) goto L15;
        r0.p("nick_name", r7.nick);
    L15:
        if (TextUtils.isEmpty(r7.job) == true) goto L18;
        r0.p("job", r7.job);
    L18:
        if (TextUtils.isEmpty(r7.hometown) == true) goto L21;
        r0.p("hometown", r7.hometown);
    L21:
        if (TextUtils.isEmpty(r7.sign) == true) goto L23;
        r0.p("signature", r7.sign);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r0);
        return;
    L7:
        r1 = "M";
        goto L8
    }

    private static final void qd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(6);
        r0.he();
    }

    private static final void rd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k2.g(1);
        r0.Xd();
    }

    private final void re(View r7, float r8, float r9) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{r8, r9});
        Intrinsics.checkNotNullExpressionValue(r1, "ofFloat(view, \"scaleX\", start, end)");
        ObjectAnimator r10 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{r8, r9});
        Intrinsics.checkNotNullExpressionValue(r10, "ofFloat(view, \"scaleY\", start, end)");
        AnimatorSet r11 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r11, this, "");
        r11.setDuration(80);
        r11.setInterpolator(new LinearInterpolator());
        r11.playTogether(new Animator[]{r1, r10});
        r11.start();
    }

    private static final void sd(NewEditProfileInfoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Xd();
    }

    private final void se() {
        ((f0) ServiceManagerProxy.getService(f0.class)).DN(com.yy.appbase.account.b.n(), new p(this));
    }

    public static /* synthetic */ void uc(NewEditProfileInfoWindow r0, View r1) {
        qd(r0, r1);
    }

    private static final void ue(NewEditProfileInfoWindow r0, long r1, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (((com.yy.appbase.service.s) ServiceManagerProxy.getService(com.yy.appbase.service.s.class)).Wx() == true) goto L6;
        ToastUtils.q(r0.getContext(), x0.k(R.string.profile_edit_under_age_close), 0);
        return;
    }

    public static final /* synthetic */ void vd(NewEditProfileInfoWindow r0) {
        r0.Qd();
    }

    public static /* synthetic */ void wc(NewEditProfileInfoWindow r0, View r1) {
        od(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.user.databinding.d wd(NewEditProfileInfoWindow r0) {
        return r0.o;
    }

    private final void we() {
        com.yy.base.taskexecutor.u.W(new k(this));
    }

    public static /* synthetic */ void xc(DialogInterface r0, int r1) {
        ce(r0, r1);
    }

    public static final /* synthetic */ int xd(NewEditProfileInfoWindow r0) {
        return r0.v;
    }

    private static final void xe(NewEditProfileInfoWindow r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r5.g.x(new m0("", true, false, null));
    }

    public static final /* synthetic */ ArrayList yd(NewEditProfileInfoWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h zd(NewEditProfileInfoWindow r0) {
        return r0.g;
    }

    public final void Be(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "imageUrl");
        this.d = r5;
        int r1 = 0;
        if (kotlin.text.h.U(r5, "guest", false, 2, null) == false) goto L11;
        RecycleImageView r0 = this.k;
        if (r0 == null) goto L8;
        r0.setVisibility(0);
    L8:
        CircleImageView r2 = this.l;
        if (r2 == null) goto L20;
    L18:
        r2.setVisibility(r1);
    L20:
        if (r6 != UserInfoKS.FEMALE) goto L22;
        CircleImageView r7 = this.o.m;
        int r3 = R.drawable.icon_avatar_default_female;
    L23:
        com.yy.base.imageloader.g.R(r7, r5, r3);
        return;
    L22:
        r7 = this.o.m;
        r3 = R.drawable.icon_avatar_default_male;
        goto L23
    L11:
        RecycleImageView r4 = this.k;
        r1 = 8;
        if (r4 == null) goto L15;
        r4.setVisibility(8);
    L15:
        r2 = this.l;
        if (r2 != null) goto L18;
        goto L18
    }

    public final void De(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        YYTextView r0 = this.o.u;
        int r1 = 8;
    L6:
        r0.setVisibility(r1);
        this.o.u.setText(r3);
        return;
    L5:
        r0 = this.o.u;
        r1 = 0;
        goto L6
    }

    public final void Ee(@Nullable String r4, long r5) {
        this.o.f.setTag(r4);
        if ((r5 & 1) != 1) goto L5;
        this.o.f.setTextContent(x0.k(R.string.profile_not_filled));
        return;
    L5:
        this.o.f.setTextContent(com.yy.hiyo.user.base.d.c(r4));
        Object r6 = this.o.f.getTag();
        if (r6 == null) goto L8;
        String r7 = r6.toString();
    L9:
        Vd(r7);
        return;
    L8:
        r7 = null;
        goto L9
    }

    public final void Fe(int r4, long r5) {
        this.f = r4;
        if (r5 <= 0) goto L8;
        if ((r5 & 2) != 2) goto L8;
        NewEditProfileItemView r6 = this.o.h;
        int r7 = R.string.profile_not_filled;
    L10:
        r6.setTextContent(x0.k(r7));
        return;
    L8:
        if (r4 != UserInfoKS.FEMALE) goto L12;
        r6 = this.o.h;
        r7 = R.string.female;
        goto L10
    L12:
        if (r4 != UserInfoKS.MALE) goto L15;
        r6 = this.o.h;
        r7 = R.string.male;
        goto L10
    }

    public final void Je(@Nullable UserInfoKS r6) {
        this.q = r6;
        if (r6 == null) goto L5;
        long r2 = r6.flatBit;
    L6:
        this.p = r2;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.ver <= 0) goto L17;
        String r0 = r6.avatar;
        this.d = r0;
        Intrinsics.e(r0);
        Be(r0, r6.sex);
        this.o.k.setTextContent(r6.nick);
        Ee(r6.birthday, r6.flatBit);
        if (TextUtils.isEmpty(r6.sign) == true) goto L13;
        this.o.u.setText(r6.sign);
        YYTextView r1 = this.o.u;
        int r3 = 0;
    L14:
        r1.setVisibility(r3);
        Fe(r6.sex, r6.flatBit);
        this.o.i.setTextContent(r6.hometown);
        return;
    L13:
        r1 = this.o.u;
        r3 = 8;
        goto L14
    L17:
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public final boolean Wd() {
        return this.o.g.isChecked();
    }

    public final void Xd() {
        com.yy.base.featurelog.d.b("FTModifyProfile", "onBioClick", new Object[0]);
        com.yy.base.featurelog.c.m("onBioClick");
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.n, -1, -1, new c(this));
    }

    public final void Zd() {
        String r1 = null;
        if (com.yy.appbase.util.g.a().b() == false) goto L8;
        final com.yy.appbase.ui.dialog.q.a r0 = new com.yy.appbase.ui.dialog.q.a(getContext());
        r0.k(new r(r0, this));
        r0.i(new s());
        Object r2 = this.o.f.getTag();
        if (r2 == null) goto L7;
        r1 = r2.toString();
    L7:
        r0.h(r1);
        com.yy.appbase.ui.dialog.q r3 = r0.d();
        Intrinsics.checkNotNullExpressionValue(r3, "builder.create()");
        r3.show();
        return;
    L8:
        j0 r4 = new j0(getContext(), 3, new d(this));
        Object r5 = this.o.f.getTag();
        if (r5 == null) goto L11;
        r1 = r5.toString();
    L11:
        r4.j(r1);
        r4.e().setMaxDate(System.currentTimeMillis());
        r4.show();
    }

    public final void de() {
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick", new Object[0]);
        if (com.yy.appbase.extensions.f.a(this.q) == false) goto L15;
        UserInfoKS r1 = this.q;
        if (r1 == null) goto L7;
        String r2 = r1.shot3d;
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        if (r1 == null) goto L12;
        long r4 = r1.uid;
    L13:
        com.yy.appbase.dress.a r0 = new com.yy.appbase.dress.a(r2, true, r4);
        Message r3 = Message.obtain();
        r3.what = com.yy.framework.core.d.OPEN_DRESS_PREVIEW_WINDOW;
        r3.obj = r0;
        com.yy.framework.core.v.r().v(r3);
        return;
    L12:
        r4 = 0;
        goto L13
    L7:
        r2 = null;
        goto L8
    L15:
        com.yy.base.featurelog.c.l("onChangeAvatarClick");
        com.yy.appbase.service.callback.m r5 = new q(this);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).ok("FTEditAvatarProfile", r5, 1);
    }

    public final void fe() {
        com.yy.base.featurelog.d.b("FTModifyProfile", "onChangeGenderClick", new Object[0]);
        com.yy.base.featurelog.c.m("onChangeGenderClick");
        this.s = com.yy.hiyo.user.profile.edit.i.a.a(this.q);
        com.yy.hiyo.user.profile.edit.h r0 = new com.yy.hiyo.user.profile.edit.h(this.t, this.g, 1);
        this.r = r0;
        this.g.x(r0);
    }

    public final void ge() {
        com.yy.base.featurelog.d.b("FTModifyProfile", "onCompleteClick", new Object[0]);
        com.yy.base.featurelog.c.m("onCompleteClick");
        String r1 = p1.c(getContext(), this.o.k.getTextContent());
        NewEditProfileItemView r2 = this.o.k;
        if (r1 != null) goto L5;
        String r3 = "";
    L6:
        r2.setTextContent(r3);
        pe(this.h, 3);
        if (TextUtils.isEmpty(r1) == false) goto L10;
        return;
    L10:
        if (GlobalBanInterface.f.l() == false) goto L12;
        com.yy.base.logger.m.d("NewEditProfileInfoWindow", "reset info at window!!!", new Object[0]);
    L12:
        com.yy.base.logger.m.l("NewEditProfileInfoWindow", "start upload profile: " + com.yy.base.utils.json.a.o(this.h), new Object[0]);
        com.yy.base.featurelog.c.m("onCompleteClick start upload profile userInfo = " + com.yy.base.utils.json.a.o(this.h));
        we();
        UnifyConfig r4 = UnifyConfig.INSTANCE;
        com.yy.appbase.unifyconfig.config.a r5 = r4.getConfigData(BssCode.SEX_MODIFY_WHITELIST_CONFIG);
        w4 r6 = null;
        if ((r5 instanceof ab) == false) goto L15;
        ab r7 = (ab) r5;
    L16:
        if (r7 != null) goto L18;
    L19:
        UserInfoKS r8 = this.q;
        if (r8 == null) goto L22;
        long r9 = r8.flatBit;
    L23:
        long r10 = (r9 & 60) >> 2;
        if (r8 != null) goto L26;
    L28:
        boolean r11 = false;
    L30:
        if (r11 == true) goto L41;
        com.yy.appbase.unifyconfig.config.a r12 = r4.getConfigData(BssCode.GENDER_MODIFY_COUNT_CONFIG);
        if (r12 != null) goto L35;
        com.yy.base.logger.m.d("NewEditProfileInfoWindow", "onCompleteClick configData is null", new Object[0]);
    L35:
        if ((r12 instanceof w4) == false) goto L37;
        r6 = (w4) r12;
    L37:
        if (r6 == null) goto L39;
        int r0 = r6.a();
    L40:
        long r13 = (Math.min(r10 + 1, Math.min(Math.max(r0, 0), 15)) << 2) | (this.p & ((long) (-61)));
        this.p = r13;
        this.h.flag_bit(Long.valueOf(r13));
        this.i.flag_bit(1L);
    L44:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).ar(this.i.build(), this.h.build(), new f(this, ((com.yy.appbase.service.s) ServiceManagerProxy.getService(com.yy.appbase.service.s.class)).Wx()));
        return;
    L39:
        r0 = -1;
        goto L40
    L41:
        long r14 = (this.p & ((long) (-61))) | (r10 << 2);
        this.p = r14;
        if (this.i.flag_bit != 1) goto L44;
        this.h.flag_bit(Long.valueOf(r14));
        goto L44
    L26:
        if (this.h.sex != r8.sex) goto L28;
        r11 = true;
        goto L30
    L22:
        r9 = 0;
        goto L23
    L18:
        if (r7.a() == true) goto L44;
    L15:
        r7 = null;
        goto L16
    L5:
        r3 = r1;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.user.profile.edit.j getCallback() {
        return this.a;
    }

    public final boolean getMHasChanged() {
        return this.j;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        YYLinearLayout r0 = this.o.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llTopBar");
        return r0;
    }

    @NotNull
    public final String getReportEditType() {
        return this.u;
    }

    public final void he() {
        com.yy.base.featurelog.d.b("FTModifyProfile", "onHometownClick", new Object[0]);
        com.yy.base.featurelog.c.m("onHometownClick");
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.k, -1, -1, new g(this));
    }

    public final void hideLoading() {
        this.o.s.setVisibility(8);
    }

    public final void ie() {
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.l, -1, -1, new h(this));
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        super.notify(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.a != com.yy.appbase.notify.a.b1) goto L15;
        UserInfoKS r6 = this.q;
        if (r6 != null) goto L9;
        return;
    L9:
        if ((r6.flatBit & 256) != 256) goto L11;
        long r0 = 256 | this.p;
    L12:
        this.p = r0;
        return;
    L11:
        r0 = this.p & (-257);
        goto L12
    }

    public final void oe(@Nullable List<String> r3) {
        Collections.reverse(r3);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).replaceAllAlbum(r3, new i());
    }

    public final void onBack() {
        if (this.j == true) goto L5;
        com.yy.framework.core.v.r().a(com.yy.hiyo.user.base.e.g);
        return;
    L5:
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.dialog_edit_save), x0.k(R.string.edit_save), x0.k(R.string.not_save), true, true, new b(this));
        this.g.x(r0);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.b1, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (this.m == false) goto L5;
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_USER_TXT, PunishType.PT_LIMIT_USER_IMG, PunishType.PT_LIMIT_USER_PHOTO});
    L5:
        this.m = false;
    }

    @KvoMethodAnnotation(name = "flatBit", sourceClass = UserInfoKS.class, thread = 1)
    public final void onUserInfoFlagBitChanged(@Nullable com.yy.base.event.kvo.b r3) {
        if (r3 == null) goto L4;
        UserInfoKS r4 = (UserInfoKS) r3.t();
    L5:
        boolean r0 = true;
        if (r4 != null) goto L8;
    L10:
        r0 = false;
    L11:
        YYConstraintLayout r5 = this.o.b;
        if (r0 == false) goto L14;
        r5.setVisibility(8);
        return;
    L14:
        r5.setVisibility(0);
        return;
    L8:
        if (com.yy.appbase.extensions.f.c(r4) != true) goto L10;
    L4:
        r4 = null;
        goto L5
    }

    public final void setReportEditType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.u = r2;
    }

    public final void showLoading() {
        this.o.s.setVisibility(0);
    }

    public final void ze(@Nullable final List<String> r3) {
        final Ref$IntRef r0 = new Ref$IntRef();
        if (r3 != null) goto L5;
    L10:
        k2.n(r0.element);
        return;
    L5:
        if (r3.size() <= 0) goto L10;
        final Runnable r1 = new t(this, r3, r0);
        if (this.o.t.isComputingLayout() == false) goto L9;
        this.o.t.post(r1);
        goto L10
    L9:
        com.yy.weight.extensions.k.w(this, new NewEditProfileInfoWindow$updateAlbum$1(r1));
        goto L10
    }
}
