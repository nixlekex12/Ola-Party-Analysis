package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;
import com.yy.hiyo.login.phone.windows.NoteContentEditText;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindSearchWindow extends BaseLoginWindow {

    @NotNull
    private final com.yy.hiyo.login.databinding.q b;

    @NotNull
    private final b c;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ ChangeBindSearchWindow a;

        a(ChangeBindSearchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            ChangeBindSearchWindow.Jc(this.a).b.setEnabled(r2);
            ChangeBindSearchWindow.Jc(this.a).b.setSelected(r2);
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ ChangeBindSearchWindow a;

        b(ChangeBindSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r5) {
            Intrinsics.checkNotNullParameter(r5, "s");
            YYTextView r0 = ChangeBindSearchWindow.Jc(this.a).b;
            boolean r2 = true;
            if (r5.length() <= 0) goto L5;
            boolean r1 = true;
        L6:
            r0.setEnabled(r1);
            YYTextView r3 = ChangeBindSearchWindow.Jc(this.a).b;
            if (r5.length() > 0) goto L10;
            r2 = false;
        L10:
            r3.setSelected(r2);
            return;
        L5:
            r1 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    public ChangeBindSearchWindow() {
        super("LOGIN_CHANGE_BIND_SEARCH", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.login.databinding.q r0 = com.yy.hiyo.login.databinding.q.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…ndSearchBinding::inflate)");
        this.b = r0;
        b r4 = new b(this);
        this.c = r4;
        NoteContentEditText r7 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r7, "bind.queryNumber");
        i.e(r7);
        r0.h.addTextChangedListener(r4);
        r0.b.setOnClickListener(new l(this));
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.f1, this);
        t.b(t.a, "progress_query_exposure", null, 2, null);
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r8 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.yy.hiyo.login.databinding.q.c(r8, r1, r3);
        goto L15
    }

    public static /* synthetic */ void Cc(ChangeBindSearchWindow r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void Ec(String r0, ChangeBindSearchWindow r1, String r2, View r3) {
        Nc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void Fc(String r0, ChangeBindSearchWindow r1, View r2) {
        Oc(r0, r1, r2);
    }

    private static final void Ic(final ChangeBindSearchWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final String r4 = r2.b.h.getText().toString();
        ((w) ServiceManagerProxy.getService(w.class)).JL(r4, new ChangeBindSearchWindow$1$1(r2, r4), ChangeBindSearchWindow$1$2.INSTANCE);
        t.b(t.a, "query_next_click", null, 2, null);
    }

    public static final /* synthetic */ com.yy.hiyo.login.databinding.q Jc(ChangeBindSearchWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ void Kc(ChangeBindSearchWindow r0, String r1, String r2, String r3) {
        r0.Mc(r1, r2, r3);
    }

    private final void Mc(final String r7, String r8, final String r9) {
        this.b.i.setText(R.string.query_subtitle_phone);
        PhoneCodeItem r0 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.phoneCodeItem");
        String r5 = null;
        com.yy.hiyo.login.phone.views.c.d(r0, 0, 1, null);
        NoteContentEditText r1 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r1, "bind.queryNumber");
        com.yy.weight.extensions.k.E(r1);
        YYImageView r2 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r2, "bind.queryIcon");
        com.yy.weight.extensions.k.E(r2);
        this.b.f.setClickable(false);
        this.b.f.getMCountryView().setTextColor(-6710887);
        this.b.f.getEditText().setTextColor(-6710887);
        this.b.f.getEditText().setText(r9);
        this.b.f.getEditText().setInputType(0);
        PhoneNumberItem r3 = this.b.f;
        CountryHelper.CountryInfo r4 = CountryHelper.d(r8);
        if (r4 == null) goto L5;
        r5 = r4.englishName;
    L5:
        if (r5 != null) goto L7;
        r5 = "";
    L7:
        r3.B3(r8, r5);
        PhoneNumberItem r10 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r10, "bind.phoneNumItem");
        com.yy.weight.extensions.k.Y(r10);
        PhoneCodeItem r11 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r11, "bind.phoneCodeItem");
        com.yy.weight.extensions.k.Y(r11);
        this.b.d.setCodeBtnClick(new j(r7, this, r9));
        this.b.d.z3(new a(this));
        this.b.b.setEnabled(false);
        this.b.b.setOnClickListener(new k(r7, this));
    }

    private static final void Nc(String r1, final ChangeBindSearchWindow r2, final String r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "$workId");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$phoneMasked");
        ((w) ServiceManagerProxy.getService(w.class)).JL(r1, new ChangeBindSearchWindow$showPhoneViews$1$1(r2, r3), new ChangeBindSearchWindow$showPhoneViews$1$2(r2));
    }

    private static final void Oc(final String r3, final ChangeBindSearchWindow r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$workId");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ((w) ServiceManagerProxy.getService(w.class)).SH(r3, r4.b.d.getCodeFormat(), new ChangeBindSearchWindow$showPhoneViews$3$1(r3), new ChangeBindSearchWindow$showPhoneViews$3$2(r4));
        t.b(t.a, "verify_next_click", null, 2, null);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.appbase.notify.a.f1) goto L11;
        Object r4 = r3.b;
        if ((r4 instanceof Intent) == false) goto L7;
        Intent r5 = (Intent) r4;
    L8:
        if (r5 == null) goto L12;
        com.yy.hiyo.login.phone.j.d(r5, new ChangeBindSearchWindow$notify$1$1(this));
        return;
    L12:
        return;
    L7:
        r5 = null;
        goto L8
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.f1, this);
    }
}
