package com.yy.hiyo.login.basicprofile;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.login.v0;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RegisterWindow extends DefaultWindow implements c, com.yy.hiyo.login.security.route.b {

    @NotNull
    public static final a h = null;

    @NotNull
    private final d a;

    @Nullable
    private final UserInfo.Builder b;

    @NotNull
    private final com.yy.hiyo.login.databinding.a c;
    private int d;
    private boolean f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements TextWatcher {
        final /* synthetic */ RegisterWindow a;

        public b(RegisterWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            RegisterWindow.Nc(this.a);
            YYTextView r3 = RegisterWindow.Oc(this.a).h;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.errorTipsName");
            com.yy.weight.extensions.k.E(r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    static {
        h = new a(null);
    }

    public RegisterWindow(@NotNull Context r5, @NotNull d r6, @Nullable UserInfo.Builder r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        super(r5, r6, "RegisterWindow");
        this.a = r6;
        this.b = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        com.yy.hiyo.login.databinding.a r10 = com.yy.hiyo.login.databinding.a.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…cProfileBinding::inflate)");
        this.c = r10;
        this.d = -1;
        Uc();
        Tc();
        r10.b.setOnClickListener(new e(this));
        r10.i.setOnClickListener(new f(this));
        YYEditText r11 = r10.j;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.etNickname");
        r11.addTextChangedListener(new b(this));
        r10.j.setOnFocusChangeListener(new g(this));
        r10.j.setFilters(new InputFilter[]{new InputFilter.LengthFilter(35)});
        r10.l.setOnClickListener(new h(this));
        r10.m.setOnClickListener(new i(this));
        r10.c.setOnClickListener(new j(this));
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 == null) goto L13;
        boolean r0 = true;
    L14:
        r10 = com.yy.hiyo.login.databinding.a.c(r12, r8, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(RegisterWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void Bc(RegisterWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Cc(RegisterWindow r0, View r1) {
        Jc(r0, r1);
    }

    private static final void Ec(RegisterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.MI();
    }

    private static final void Fc(RegisterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        v0.n();
        r0.a.Zh();
    }

    private static final void Ic(RegisterWindow r0, View r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 == true) goto L6;
        r0.a.AM(r0.c.j.getText().toString());
        return;
    }

    private static final void Jc(RegisterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        int r2 = UserInfoKS.FEMALE;
        r0.d = r2;
        r0.bd(r2);
    }

    private static final void Kc(RegisterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        int r2 = UserInfoKS.MALE;
        r0.d = r2;
        r0.bd(r2);
    }

    private static final void Mc(RegisterWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.Yc() == false) goto L6;
        r2.a.za();
        return;
    L6:
        if (r2.f == true) goto L11;
        YYTextView r4 = r2.c.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.errorTipsAvatar");
        if (r4.getVisibility() == 0) goto L11;
        r4.setVisibility(0);
    L11:
        if (r2.d >= 0) goto L16;
        YYTextView r5 = r2.c.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.errorTipsGender");
        if (r5.getVisibility() == 0) goto L16;
        r5.setVisibility(0);
    L16:
        if (TextUtils.isEmpty(r2.getNickName()) == false) goto L21;
        YYTextView r6 = r2.c.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.errorTipsName");
        if (r6.getVisibility() == 0) goto L21;
        r6.setVisibility(0);
    L21:
        if (TextUtils.isEmpty(r2.getBirthday()) == false) goto L27;
        YYTextView r7 = r2.c.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.errorTipsBirthday");
        if (r7.getVisibility() == 0) goto L28;
        r7.setVisibility(0);
        return;
    L28:
        return;
    }

    public static final /* synthetic */ void Nc(RegisterWindow r0) {
        r0.Tc();
    }

    public static final /* synthetic */ com.yy.hiyo.login.databinding.a Oc(RegisterWindow r0) {
        return r0.c;
    }

    private final void Sc() {
        if (Vc() == false) goto L6;
        ad();
        return;
    }

    private final void Tc() {
        boolean r0 = Yc();
        m.l("RegisterWindow", "checkSaveClickStatus, enable = " + r0, new Object[0]);
        if (r0 == false) goto L5;
        this.c.c.setBackground(x0.e(R.drawable.bg_ffef16_5dp));
        YYTextView r1 = this.c.c;
        int r2 = R.color.black;
    L6:
        r1.setTextColor(x0.b(r2));
        return;
    L5:
        this.c.c.setBackground(x0.e(R.drawable.bg_ffef16_5dp_30));
        r1 = this.c.c;
        r2 = R.color.grey_cccccc;
        goto L6
    }

    private final void Uc() {
        if (this.b == null) goto L11;
        m.l("RegisterWindow", "inflateDefaultUserInfo, nick =  " + this.b.nick + ", birthday = " + this.b.birthday + ", sex = " + this.b.sex, new Object[0]);
        if (TextUtils.isEmpty(this.b.nick) == true) goto L8;
        String r0 = this.b.nick;
        Intrinsics.checkNotNullExpressionValue(r0, "defaultInfoBuilder.nick");
        x1(r0);
    L8:
        if (TextUtils.isEmpty(this.b.birthday) == true) goto L10;
        String r1 = this.b.birthday;
        Intrinsics.checkNotNullExpressionValue(r1, "defaultInfoBuilder.birthday");
        h8(r1);
    L10:
        bd((int) this.b.sex);
    L11:
        d1.u("key_is_register_window_show", true);
    }

    private final boolean Vc() {
        return com.yy.appbase.util.a.c(getBirthday());
    }

    private final boolean Yc() {
        m.l("RegisterWindow", "isSaveBtnEnable, ageBlock = " + this.g + ",  hasUpdateAvatar = " + this.f + ", selectGender = " + this.d + ", nick = " + this.c.j.getText() + ", birthday = " + this.c.i.getText(), new Object[0]);
        if (this.g == false) goto L6;
    L4:
        return true;
    L6:
        if (this.f == true) goto L8;
        return false;
    L8:
        if (this.d >= 0) goto L10;
        return false;
    L10:
        if (TextUtils.isEmpty(this.c.j.getText().toString()) == false) goto L12;
        return false;
    L12:
        if (TextUtils.isEmpty(this.c.i.getText().toString()) == false) goto L4;
        return false;
    }

    private final void ad() {
        m.l("RegisterWindow", "toastAgeInvalid", new Object[0]);
        v0.J();
        com.yy.appbase.ui.toast.h.j(x0.k(R.string.login_profile_birth_restriction), x0.b(R.color.error_toast_bg), 4000, 20, x0.d(R.dimen.commom_titlebar_height), false);
    }

    private final void bd(int r5) {
        this.d = r5;
        if (r5 != UserInfoKS.MALE) goto L8;
        YYTextView r6 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.errorTipsGender");
        com.yy.weight.extensions.k.E(r6);
        YYLinearLayout r7 = this.c.m;
        Drawable r0 = x0.e(R.drawable.bg_register_gender_selected);
    L5:
        r7.setBackground(r0);
        YYLinearLayout r8 = this.c.l;
        Drawable r1 = x0.e(R.drawable.bg_register_gender_unselected);
    L6:
        r8.setBackground(r1);
        Tc();
        return;
    L8:
        if (r5 != UserInfoKS.FEMALE) goto L10;
        YYTextView r9 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.errorTipsGender");
        com.yy.weight.extensions.k.E(r9);
        this.c.m.setBackground(x0.e(R.drawable.bg_register_gender_unselected));
        r8 = this.c.l;
        r1 = x0.e(R.drawable.bg_register_gender_selected);
        goto L6
    L10:
        this.d = -1;
        r7 = this.c.m;
        r0 = x0.e(R.drawable.bg_register_gender_unselected);
        goto L5
    }

    public static /* synthetic */ void uc(RegisterWindow r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void wc(RegisterWindow r0, View r1, boolean r2) {
        Ic(r0, r1, r2);
    }

    public static /* synthetic */ void xc(RegisterWindow r0, View r1) {
        Ec(r0, r1);
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    public void T6(@Nullable String r3, @Nullable Integer r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        m.l("RegisterWindow", "updateAvatar, url = " + r3 + ", defaultAvatarId = " + r4, new Object[0]);
        YYTextView r5 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.errorTipsAvatar");
        com.yy.weight.extensions.k.E(r5);
        this.f = true;
        CircleImageView r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.avatar");
        Intrinsics.e(r3);
        float r0 = 80;
        ImageData.Builder<Drawable> r7 = HgImageLoader.t(r6).l(r3).y(w0.d(r0), w0.d(r0));
        r7.p(R.drawable.icon_avatar);
        r7.m();
        Tc();
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    public boolean Wa() {
        return c.a.b(this);
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    @Nullable
    public String getBirthday() {
        if (this.c.i.getTag() != null) goto L7;
        return null;
    L7:
        return this.c.i.getTag().toString();
    }

    @NotNull
    public final d getCallBacks() {
        return this.a;
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    public int getGender() {
        return this.d;
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    @NotNull
    public String getHometown() {
        return c.a.a(this);
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    @Nullable
    public String getNickName() {
        if (this.c.j.getText() != null) goto L7;
        return null;
    L7:
        return this.c.j.getText().toString();
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    public void h8(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "birthDay");
        m.l("RegisterWindow", "updateBirthDay, birthDay = " + r4, new Object[0]);
        YYTextView r0 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.errorTipsBirthday");
        com.yy.weight.extensions.k.E(r0);
        this.c.i.setText(com.yy.hiyo.user.base.d.c(r4));
        this.c.i.setTag(r4);
        Tc();
        Sc();
    }

    @Override // com.yy.hiyo.login.basicprofile.c
    public void x1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        m.l("RegisterWindow", "updateName, name = " + r4, new Object[0]);
        YYTextView r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.errorTipsName");
        com.yy.weight.extensions.k.E(r0);
        this.c.j.setText(r4);
        Tc();
    }
}
