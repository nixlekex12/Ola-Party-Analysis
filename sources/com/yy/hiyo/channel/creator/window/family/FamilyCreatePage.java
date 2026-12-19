package com.yy.hiyo.channel.creator.window.family;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.weight.SwitchButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyCreatePage extends YYFrameLayout implements com.yy.appbase.service.callback.m {

    @NotNull
    private final DefaultWindow a;

    @NotNull
    private final FragmentActivity b;

    @NotNull
    private final com.yy.hiyo.channel.creator.o c;

    @NotNull
    private final CreateFamilyInfo d;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.k f;

    @NotNull
    private final YYImageView g;

    @NotNull
    private final YYEditText h;

    @NotNull
    private final TextView i;

    @NotNull
    private final CommonStatusLayout j;

    @NotNull
    private final ConstraintLayout k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final RecycleImageView m;

    @NotNull
    private final YYLinearLayout n;
    private final int o;
    private int p;

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;

    @NotNull
    private String r;

    @NotNull
    private InputFilter s;

    public static final class a implements TextWatcher {
        final /* synthetic */ FamilyCreatePage a;

        a(FamilyCreatePage r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
            if (r1 == null) goto L5;
            FamilyCreatePage.wc(this.a);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.creator.service.c.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ FamilyCreatePage a;

        c(FamilyCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            Context r5 = com.yy.base.g.b;
            if (r4 == null) goto L5;
            String r6 = r4.getLocalizedMessage();
        L6:
            ToastUtils.q(r5, r6, 1);
            FamilyCreatePage.Kc(this.a, false, null, 2, null);
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r4) {
            if (r4 == null) goto L7;
            String r5 = r4.mUrl;
            if (r5 == null) goto L7;
            FamilyCreatePage.xc(this.a, true, r5);
            Unit r6 = Unit.a;
        L8:
            if (r6 != null) goto L11;
            FamilyCreatePage.Kc(this.a, false, null, 2, null);
            return;
        L11:
            return;
        L7:
            r6 = null;
            goto L8
        }
    }

    public FamilyCreatePage(@NotNull DefaultWindow r3, @NotNull FragmentActivity r4, @NotNull com.yy.hiyo.channel.creator.o r5, @NotNull CreateFamilyInfo r6) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        Intrinsics.checkNotNullParameter(r6, "familyInfo");
        super(r4);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.k r9 = com.yy.hiyo.channel.creator.databinding.k.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        this.f = r9;
        this.o = 30;
        this.p = 1;
        this.q = new com.yy.base.event.kvo.helper.a(this);
        this.r = "";
        this.s = new com.yy.hiyo.channel.creator.window.family.b();
        View r10 = findViewById(R.id.icon_back_iv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.icon_back_iv)");
        this.g = (YYImageView) r10;
        View r11 = findViewById(R.id.input_et);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.input_et)");
        this.h = (YYEditText) r11;
        View r12 = findViewById(R.id.create_btn);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.create_btn)");
        this.i = (TextView) r12;
        View r13 = findViewById(R.id.loading_status);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.loading_status)");
        this.j = (CommonStatusLayout) r13;
        View r14 = findViewById(R.id.root_view_cl);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.root_view_cl)");
        this.k = (ConstraintLayout) r14;
        View r15 = findViewById(R.id.tv_type);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.tv_type)");
        this.l = (YYTextView) r15;
        View r16 = findViewById(R.id.rv_type);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.rv_type)");
        this.m = (RecycleImageView) r16;
        View r17 = findViewById(R.id.ll_type);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.ll_type)");
        this.n = (YYLinearLayout) r17;
        Cc();
        Sc();
        Oc();
        com.yy.yylite.commonbase.hiido.a r18 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "creat_family_page_show");
        Intrinsics.checkNotNullExpressionValue(r18, "obtain()\n            .ev…\"creat_family_page_show\")");
        com.yy.appbase.extensions.e.b(r18);
        ServiceManagerProxy.b(new b(new AnonymousClass1(this)));
        r9.c.r.setChecked(com.yy.hiyo.channel.base.bean.l.b.c());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r19 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r9 = com.yy.hiyo.channel.creator.databinding.k.c(r19, this, true);
        goto L7
    }

    public static final /* synthetic */ CreateFamilyInfo Ac(FamilyCreatePage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a Bc(FamilyCreatePage r0) {
        return r0.q;
    }

    private final void Cc() {
        int r0 = this.p;
        if (r0 != 1) goto L7;
        this.l.setText(x0.k(R.string.title_channel_type_public));
        RecycleImageView r1 = this.m;
        int r2 = R.drawable.channel_create_group_unlock;
    L5:
        com.yy.base.imageloader.g.P(r1, r2);
        return;
    L7:
        if (r0 != 2) goto L10;
        this.l.setText(x0.k(R.string.title_channel_type_private));
        r1 = this.m;
        r2 = R.drawable.channel_create_group_lock;
        goto L5
    }

    private final boolean Ec() {
        return Ic();
    }

    private final void Fc() {
        if (Ec() == false) goto L5;
        TextView r0 = this.i;
        float r1 = 1.0f;
    L6:
        r0.setAlpha(r1);
        return;
    L5:
        r0 = this.i;
        r1 = 0.3f;
        goto L6
    }

    private final boolean Ic() {
        if (this.h.length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private final void Jc(boolean r4, String r5) {
        hideLoading();
        if (r4 == true) goto L5;
        return;
    L5:
        this.c.HH(this.p, getInputContent(), r5, !this.f.c.r.isChecked());
    }

    static /* synthetic */ void Kc(FamilyCreatePage r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.Jc(r1, r2);
    }

    private final void Nc() {
        a0.b(getContext(), this.h);
    }

    private final void Oc() {
        this.h.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.o), this.s});
        this.h.setMaxLines(5);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void Sc() {
        this.h.addTextChangedListener(new a(this));
        this.n.setOnClickListener(new com.yy.hiyo.channel.creator.window.family.c(this));
        this.i.setOnClickListener(new d(this));
        this.g.setOnClickListener(new e(this));
        this.k.setOnTouchListener(new f(this));
        this.f.c.l.g.setOnCheckedChangeListener(new g(this));
        this.f.c.o.setOnClickListener(new h(this));
        this.f.c.b.setOnClickListener(new i(this));
    }

    private static final void Tc(FamilyCreatePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r4 = r2.p;
        if (r4 != 1) goto L6;
        r2.hd();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.m1("1", "1");
        return;
    L6:
        if (r4 != 2) goto L10;
        r2.id();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.m1("1", "2");
        return;
    }

    private static final void Uc(FamilyCreatePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.d.getSelectedTheme() != null) goto L7;
        ToastUtils.l(r3.getContext(), R.string.tips_empty_family_theme);
        return;
    L7:
        if (TextUtils.isEmpty(r3.r) == false) goto L9;
        r3.c.HH(r3.p, r3.getInputContent(), "", !r3.f.c.r.isChecked());
    L10:
        RoomTrack.INSTANCE.onVoiceRoomCreateOkClick("0", "");
        return;
    L9:
        r3.od();
        goto L10
    }

    private static final void Vc(FamilyCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.onBack();
        RoomTrack.INSTANCE.onVoiceRoomCreateCancelClick();
    }

    private static final boolean Yc(FamilyCreatePage r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2.getAction() != 0) goto L7;
        r0.Nc();
        return true;
    L7:
        return true;
    }

    private static final void ad(FamilyCreatePage r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L6;
        r0.c.dD(r2);
        return;
    }

    private static final void bd(FamilyCreatePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        a0.b(r3.getContext(), r3);
        FamilyThemesPanel r5 = new FamilyThemesPanel(r3.b, r3.a, r3.d);
        r3.a.getPanelLayer().Ac(r5, true);
    }

    private static final void cd(FamilyCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.gd();
    }

    private final void dd(String r3) {
        com.yy.base.imageloader.g.C(this.f.c.j, r3, 90, 90);
        Group r4 = this.f.c.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.pageFamilyCreate.groupSelectFinishStatus");
        com.yy.weight.extensions.k.Y(r4);
        Group r5 = this.f.c.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.pageFamilyCreate.groupSelectCoverStatus");
        com.yy.weight.extensions.k.E(r5);
    }

    private static final CharSequence ed(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        if (r0.toString().contentEquals("\n") == false) goto L5;
        return "";
    L5:
        return null;
    }

    public static /* synthetic */ void gc(FamilyCreatePage r0, View r1) {
        cd(r0, r1);
    }

    private final void gd() {
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).OI("FTAddAvatarProfile", this, 2, 1.0f);
    }

    private final String getInputContent() {
        String r0 = p1.c(this.b, this.h.getText().toString());
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.Notification.CONTENT);
        return kotlin.text.h.f1(r0).toString();
    }

    public static /* synthetic */ boolean hc(FamilyCreatePage r0, View r1, MotionEvent r2) {
        return Yc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(FamilyCreatePage r0, SwitchButton r1, boolean r2, boolean r3) {
        ad(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lc(FamilyCreatePage r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void mc(FamilyCreatePage r0, View r1) {
        Tc(r0, r1);
    }

    private final void od() {
        showLoading();
        ((y) ServiceManagerProxy.c().U(y.class)).bf("channelCreator/" + (System.currentTimeMillis() / ((long) 1000)) + com.yy.appbase.account.b.n() + w1.L(this.r), this.r, new c(this));
    }

    @KvoMethodAnnotation(name = "selectedTheme", sourceClass = CreateFamilyInfo.class, thread = 1)
    private final void onThemeSelected(com.yy.base.event.core.d r2) {
        YYTextView r3 = this.f.c.w;
        FamilyThemeInfo r0 = this.d.getSelectedTheme();
        if (r0 == null) goto L7;
        String r1 = r0.name;
        if (r1 == null) goto L7;
    L8:
        r3.setText(r1);
        return;
    L7:
        r1 = x0.k(R.string.please_select);
        goto L8
    }

    public static /* synthetic */ void pc(FamilyCreatePage r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void qc(FamilyCreatePage r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ CharSequence uc(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return ed(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void wc(FamilyCreatePage r0) {
        r0.Fc();
    }

    public static final /* synthetic */ void xc(FamilyCreatePage r0, boolean r1, String r2) {
        r0.Jc(r1, r2);
    }

    @Override // com.yy.appbase.service.callback.m
    public void L5(@Nullable String r2) {
        if (CommonExtensionsKt.k(r2) == false) goto L6;
        Intrinsics.e(r2);
        this.r = r2;
        dd(r2);
        return;
    }

    public final void Mc() {
        this.h.setFocusable(true);
        this.h.setFocusableInTouchMode(true);
        this.h.requestFocus();
        Object r0 = getContext().getSystemService("input_method");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) r0).showSoftInput(this.h, 1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hd() {
        this.p = 2;
        Fc();
        Cc();
    }

    public final void hideLoading() {
        this.j.hideLoading();
    }

    public final void id() {
        this.p = 1;
        Fc();
        Cc();
    }

    @Override // com.yy.appbase.service.callback.m
    public /* synthetic */ void j8() {
        com.yy.appbase.service.callback.l.b(this);
    }

    public final void kd() {
    }

    @Override // com.yy.appbase.service.callback.m
    public /* synthetic */ void onBackPress() {
        com.yy.appbase.service.callback.l.a(this);
    }

    public final void setActiveDays(long r4) {
        this.f.c.l.l.setText(p1.o(x0.k(R.string.duration_day), new Object[]{Long.valueOf(r4)}));
    }

    public final void setActiveMic(long r4) {
        this.f.c.l.m.setText(p1.o(x0.k(R.string.duration_level), new Object[]{Long.valueOf(r4)}));
    }

    public final void setDurationLevel(long r4) {
        this.f.c.l.n.setText(p1.o(x0.k(R.string.duration_level), new Object[]{Long.valueOf(r4)}));
    }

    public final void setWealthLevel(long r4) {
        this.f.c.l.t.setText(p1.o(x0.k(R.string.level), new Object[]{Long.valueOf(r4)}));
    }

    public final void showLoading() {
        this.j.showLoading();
    }
}
