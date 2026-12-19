package com.facebook.login.widget;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.Profile;
import com.facebook.appevents.c0;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.k;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginTargetApp;
import com.facebook.login.s;
import com.facebook.w;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.live.party.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class LoginButton extends k {

    @NotNull
    public static final a A = null;
    private static final String B = null;
    private boolean k;

    @Nullable
    private String l;

    @Nullable
    private String m;

    @NotNull
    private final b n;
    private boolean o;

    @NotNull
    private ToolTipPopup.Style p;

    @NotNull
    private ToolTipMode q;
    private long r;

    @Nullable
    private ToolTipPopup s;

    @Nullable
    private com.facebook.g t;

    @NotNull
    private kotlin.j<? extends s> u;

    @Nullable
    private Float v;
    private int w;

    @NotNull
    private final String x;

    @Nullable
    private com.facebook.i y;

    @Nullable
    private androidx.activity.result.b<Collection<String>> z;

    @Metadata
    public static final enum ToolTipMode extends Enum<ToolTipMode> {
        private static final /* synthetic */ ToolTipMode[] $VALUES = null;
        public static final ToolTipMode AUTOMATIC = null;

        @NotNull
        public static final a Companion = null;

        @NotNull
        private static final ToolTipMode DEFAULT = null;
        public static final ToolTipMode DISPLAY_ALWAYS = null;
        public static final ToolTipMode NEVER_DISPLAY = null;
        private final int intValue;

        @NotNull
        private final String stringValue;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @Nullable
            public final ToolTipMode a(int r7) {
                ToolTipMode[] r0 = ToolTipMode.values();
                int r1 = r0.length;
                int r3 = 0;
            L3:
                if (r3 >= r1) goto L11;
                ToolTipMode r4 = r0[r3];
                if (r4.getIntValue() != r7) goto L7;
                boolean r5 = true;
            L8:
                if (r5 == true) goto L15;
                r3 = r3 + 1;
                goto L3
            L15:
                return r4;
            L7:
                r5 = false;
                goto L8
            L11:
                return null;
            }

            @NotNull
            public final ToolTipMode b() {
                return ToolTipMode.access$getDEFAULT$cp();
            }
        }

        private static final /* synthetic */ ToolTipMode[] $values() {
            return new ToolTipMode[]{AUTOMATIC, DISPLAY_ALWAYS, NEVER_DISPLAY};
        }

        static {
            ToolTipMode r0 = new ToolTipMode("AUTOMATIC", 0, "automatic", 0);
            AUTOMATIC = r0;
            DISPLAY_ALWAYS = new ToolTipMode("DISPLAY_ALWAYS", 1, "display_always", 1);
            NEVER_DISPLAY = new ToolTipMode("NEVER_DISPLAY", 2, "never_display", 2);
            $VALUES = $values();
            Companion = new a(null);
            DEFAULT = r0;
        }

        private ToolTipMode(String r1, int r2, String r3, int r4) {
            super(r1, r2);
            this.stringValue = r3;
            this.intValue = r4;
        }

        public static final /* synthetic */ ToolTipMode access$getDEFAULT$cp() {
            return DEFAULT;
        }

        public static ToolTipMode valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ToolTipMode) Enum.valueOf(ToolTipMode.class, r1);
        }

        public static ToolTipMode[] values() {
            ToolTipMode[] r0 = $VALUES;
            return (ToolTipMode[]) Arrays.copyOf(r0, r0.length);
        }

        public final int getIntValue() {
            return this.intValue;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.stringValue;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static class b {

        @NotNull
        private DefaultAudience a;

        @NotNull
        private List<String> b;

        @NotNull
        private LoginBehavior c;

        @NotNull
        private String d;

        @NotNull
        private LoginTargetApp e;
        private boolean f;

        @Nullable
        private String g;
        private boolean h;

        public b() {
            this.a = DefaultAudience.FRIENDS;
            this.b = r.m();
            this.c = LoginBehavior.NATIVE_WITH_FALLBACK;
            this.d = "rerequest";
            this.e = LoginTargetApp.FACEBOOK;
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        @NotNull
        public final DefaultAudience b() {
            return this.a;
        }

        @NotNull
        public final LoginBehavior c() {
            return this.c;
        }

        @NotNull
        public final LoginTargetApp d() {
            return this.e;
        }

        @Nullable
        public final String e() {
            return this.g;
        }

        @NotNull
        public final List<String> f() {
            return this.b;
        }

        public final boolean g() {
            return this.h;
        }

        public final boolean h() {
            return this.f;
        }

        public final void i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.d = r2;
        }

        public final void j(@NotNull DefaultAudience r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void k(@NotNull LoginBehavior r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.c = r2;
        }

        public final void l(@NotNull LoginTargetApp r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.e = r2;
        }

        public final void m(@Nullable String r1) {
            this.g = r1;
        }

        public final void n(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void o(boolean r1) {
            this.h = r1;
        }
    }

    @Metadata
    protected class c implements View.OnClickListener {
        final /* synthetic */ LoginButton a;

        public c(LoginButton r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        public static /* synthetic */ void a(s r0, DialogInterface r1, int r2) {
            g(r0, r1, r2);
        }

        private static final void g(s r0, DialogInterface r1, int r2) {
            if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L10;
            return;
        L10:
            Intrinsics.checkNotNullParameter(r0, "$loginManager");     // Catch: Throwable -> L7
            r0.u();     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        }

        @NotNull
        protected s b() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return null;
        L10:
            s r0 = s.j.c();     // Catch: Throwable -> L7
            r0.C(this.a.getDefaultAudience());     // Catch: Throwable -> L7
            r0.F(this.a.getLoginBehavior());     // Catch: Throwable -> L7
            r0.G(c());     // Catch: Throwable -> L7
            r0.B(this.a.getAuthType());     // Catch: Throwable -> L7
            r0.E(d());     // Catch: Throwable -> L7
            r0.J(this.a.getShouldSkipAccountDeduplication());     // Catch: Throwable -> L7
            r0.H(this.a.getMessengerPageId());     // Catch: Throwable -> L7
            r0.I(this.a.getResetMessengerState());     // Catch: Throwable -> L7
            return r0;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }

        @NotNull
        protected final LoginTargetApp c() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return null;
        L10:
            return LoginTargetApp.FACEBOOK;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }

        protected final boolean d() {
            com.facebook.internal.instrument.crashshield.a.d(this);
            return false;
        }

        protected final void e() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
            return;
        L28:
            s r0 = b();     // Catch: Throwable -> L25
            androidx.activity.result.b r1 = LoginButton.r(this.a);     // Catch: Throwable -> L25
            if (r1 == null) goto L12;
            s.c r2 = (s.c) r1.a();     // Catch: Throwable -> L25
            com.facebook.i r3 = this.a.getCallbackManager();     // Catch: Throwable -> L25
            if (r3 != null) goto L10;
            r3 = new CallbackManagerImpl();     // Catch: Throwable -> L25
        L10:
            r2.f(r3);     // Catch: Throwable -> L25
            r1.b(this.a.getProperties().f());     // Catch: Throwable -> L25
            return;
        L12:
            if (this.a.getFragment() == null) goto L18;
            Fragment r4 = this.a.getFragment();     // Catch: Throwable -> L25
            if (r4 == null) goto L30;
            LoginButton r5 = this.a;     // Catch: Throwable -> L25
            r0.r(r4, r5.getProperties().f(), r5.getLoggerID());     // Catch: Throwable -> L25
            return;
        L30:
            return;
        L18:
            if (this.a.getNativeFragment() == null) goto L23;
            android.app.Fragment r6 = this.a.getNativeFragment();     // Catch: Throwable -> L25
            if (r6 == null) goto L32;
            LoginButton r7 = this.a;     // Catch: Throwable -> L25
            r0.q(r6, r7.getProperties().f(), r7.getLoggerID());     // Catch: Throwable -> L25
            return;
        L32:
            return;
        L23:
            r0.p(LoginButton.q(this.a), this.a.getProperties().f(), this.a.getLoggerID());     // Catch: Throwable -> L25
            return;
        L25:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }

        protected final void f(@NotNull Context r10) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
            return;
        L22:
            Intrinsics.checkNotNullParameter(r10, "context");     // Catch: Throwable -> L19
            final s r0 = b();     // Catch: Throwable -> L19
            if (LoginButton.s(this.a) == false) goto L17;
            String r1 = this.a.getResources().getString(R.string.com_facebook_loginview_log_out_action);     // Catch: Throwable -> L19
            Intrinsics.checkNotNullExpressionValue(r1, "resources.getString(R.string.com_facebook_loginview_log_out_action)");     // Catch: Throwable -> L19
            String r2 = this.a.getResources().getString(R.string.com_facebook_loginview_cancel_action);     // Catch: Throwable -> L19
            Intrinsics.checkNotNullExpressionValue(r2, "resources.getString(R.string.com_facebook_loginview_cancel_action)");     // Catch: Throwable -> L19
            Profile r3 = Profile.Companion.b();     // Catch: Throwable -> L19
            if (r3 != null) goto L10;
            String r5 = null;
        L12:
            if (r5 == null) goto L15;
            d0 r6 = d0.a;     // Catch: Throwable -> L19
            String r7 = this.a.getResources().getString(R.string.com_facebook_loginview_logged_in_as);     // Catch: Throwable -> L19
            Intrinsics.checkNotNullExpressionValue(r7, "resources.getString(R.string.com_facebook_loginview_logged_in_as)");     // Catch: Throwable -> L19
            String r4 = String.format(r7, Arrays.copyOf(new Object[]{r3.getName()}, 1));     // Catch: Throwable -> L19
            String r8 = "java.lang.String.format(format, *args)";
        L14:
            Intrinsics.checkNotNullExpressionValue(r4, r8);     // Catch: Throwable -> L19
            AlertDialog.Builder r9 = new AlertDialog.Builder(r10);     // Catch: Throwable -> L19
            r9.setMessage(r4).setCancelable(true).setPositiveButton(r1, new f(r0)).setNegativeButton(r2, null);     // Catch: Throwable -> L19
            r9.create().show();     // Catch: Throwable -> L19
            return;
        L15:
            r4 = this.a.getResources().getString(R.string.com_facebook_loginview_logged_in_using_facebook);     // Catch: Throwable -> L19
            r8 = "{\n          resources.getString(R.string.com_facebook_loginview_logged_in_using_facebook)\n        }";
            goto L14
        L10:
            r5 = r3.getName();     // Catch: Throwable -> L19
            goto L12
        L17:
            r0.u();     // Catch: Throwable -> L19
            return;
        L19:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View r7) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L29;
            return;
        L29:
        L24:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
            return;
        L27:
            Intrinsics.checkNotNullParameter(r7, "v");     // Catch: Throwable -> L21
            LoginButton.p(this.a, r7);     // Catch: Throwable -> L21
            AccessToken.d r8 = AccessToken.Companion;     // Catch: Throwable -> L21
            AccessToken r0 = r8.i();     // Catch: Throwable -> L21
            boolean r9 = r8.k();     // Catch: Throwable -> L21
            if (r9 == false) goto L11;
            Context r1 = this.a.getContext();     // Catch: Throwable -> L21
            Intrinsics.checkNotNullExpressionValue(r1, "context");     // Catch: Throwable -> L21
            f(r1);     // Catch: Throwable -> L21
        L12:
            c0 r2 = new c0(this.a.getContext());     // Catch: Throwable -> L21
            Bundle r3 = new Bundle();     // Catch: Throwable -> L21
            int r4 = 0;
            if (r0 == null) goto L15;
            int r5 = 0;
        L16:
            r3.putInt("logging_in", r5);     // Catch: Throwable -> L21
            if (r9 == false) goto L19;
            r4 = 1;
        L19:
            r3.putInt("access_token_expired", r4);     // Catch: Throwable -> L21
            r2.g("fb_login_view_usage", r3);     // Catch: Throwable -> L21
            return;
        L15:
            r5 = 1;
            goto L16
        L11:
            e();     // Catch: Throwable -> L21
        L21:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L24
        }
    }

    @Metadata
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ToolTipMode.values().length];
            r0[ToolTipMode.AUTOMATIC.ordinal()] = 1;
            r0[ToolTipMode.DISPLAY_ALWAYS.ordinal()] = 2;
            r0[ToolTipMode.NEVER_DISPLAY.ordinal()] = 3;
            a = r0;
        }
    }

    @Metadata
    public static final class e extends com.facebook.g {
        final /* synthetic */ LoginButton f;

        e(LoginButton r1) {
            this.f = r1;
        }

        @Override // com.facebook.g
        protected void d(@Nullable AccessToken r1, @Nullable AccessToken r2) {
            this.f.E();
            this.f.C();
        }
    }

    static {
        A = new a(null);
        B = LoginButton.class.getName();
    }

    public LoginButton(@NotNull Context r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        this(r9, r10, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
    }

    public LoginButton(@NotNull Context r9, @Nullable AttributeSet r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        this(r9, r10, r11, 0, "fb_login_button_create", "fb_login_button_did_tap");
    }

    protected LoginButton(@NotNull Context r2, @Nullable AttributeSet r3, int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r6, "analyticsButtonCreatedEventName");
        Intrinsics.checkNotNullParameter(r7, "analyticsButtonTappedEventName");
        super(r2, r3, r4, r5, r6, r7);
        this.n = new b();
        this.p = ToolTipPopup.Style.BLUE;
        this.q = ToolTipMode.Companion.b();
        this.r = 6000;
        this.u = kotlin.k.b(LoginButton$loginManagerLazy$1.INSTANCE);
        this.w = 255;
        String r8 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r8, "randomUUID().toString()");
        this.x = r8;
    }

    private static final void A(com.facebook.i.a r0) {
    }

    private final void G(t r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r2 == null) goto L17;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L7:
        if (r2.j() == true) goto L9;
        return;
    L9:
        if (getVisibility() != 0) goto L19;
        x(r2.i());     // Catch: Throwable -> L12
        return;
    L19:
        return;
    }

    public static /* synthetic */ void m(String r0, LoginButton r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void n(com.facebook.i.a r0) {
        A(r0);
    }

    public static /* synthetic */ void o(LoginButton r0, t r1) {
        v(r0, r1);
    }

    public static final /* synthetic */ void p(LoginButton r0, View r1) {
        r0.b(r1);
    }

    public static final /* synthetic */ Activity q(LoginButton r0) {
        return r0.getActivity();
    }

    public static final /* synthetic */ androidx.activity.result.b r(LoginButton r0) {
        return r0.z;
    }

    public static final /* synthetic */ boolean s(LoginButton r0) {
        return r0.k;
    }

    private final void t() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        ToolTipMode r0 = this.q;     // Catch: Throwable -> L13
        int r1 = d.a[r0.ordinal()];     // Catch: Throwable -> L13
        if (r1 != 1) goto L8;
        z0 r2 = z0.a;     // Catch: Throwable -> L13
        final String r3 = z0.K(getContext());     // Catch: Throwable -> L13
        w.u().execute(new com.facebook.login.widget.d(r3, this));     // Catch: Throwable -> L13
        return;
    L8:
        if (r1 != 2) goto L17;
        String r4 = getResources().getString(R.string.com_facebook_tooltip_default);     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r4, "resources.getString(R.string.com_facebook_tooltip_default)");     // Catch: Throwable -> L13
        x(r4);     // Catch: Throwable -> L13
        return;
    L17:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void u(String r2, final LoginButton r3) {
        Intrinsics.checkNotNullParameter(r2, "$appId");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        final t r4 = FetchedAppSettingsManager.q(r2, false);
        r3.getActivity().runOnUiThread(new com.facebook.login.widget.e(r3, r4));
    }

    private static final void v(LoginButton r1, t r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r2);
    }

    private final void x(String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        ToolTipPopup r0 = new ToolTipPopup(r4, this);     // Catch: Throwable -> L7
        r0.h(this.p);     // Catch: Throwable -> L7
        r0.g(this.r);     // Catch: Throwable -> L7
        r0.i();     // Catch: Throwable -> L7
        this.s = r0;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final int z(String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return 0;
    L11:
        int r5 = f(r4);     // Catch: Throwable -> L8
        return ((getCompoundPaddingLeft() + getCompoundDrawablePadding()) + r5) + getCompoundPaddingRight();
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    protected final void B(@NotNull Context r10, @Nullable AttributeSet r11, int r12, int r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return;
    L21:
        Intrinsics.checkNotNullParameter(r10, "context");     // Catch: Throwable -> L18
        ToolTipMode.a r0 = ToolTipMode.Companion;     // Catch: Throwable -> L18
        this.q = r0.b();     // Catch: Throwable -> L18
        TypedArray r14 = r10.getTheme().obtainStyledAttributes(r11, new int[]{R.attr.com_facebook_confirm_logout, R.attr.com_facebook_login_button_radius, R.attr.com_facebook_login_button_transparency, R.attr.com_facebook_login_text, R.attr.com_facebook_logout_text, R.attr.com_facebook_tooltip_mode}, r12, r13);     // Catch: Throwable -> L18
        Intrinsics.checkNotNullExpressionValue(r14, "context\n            .theme\n            .obtainStyledAttributes(\n                attrs, R.styleable.com_facebook_login_view, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L18
        this.k = r14.getBoolean(0, true);     // Catch: Throwable -> L15
        setLoginText(r14.getString(3));     // Catch: Throwable -> L15
        setLogoutText(r14.getString(4));     // Catch: Throwable -> L15
        ToolTipMode r15 = r0.a(r14.getInt(5, r0.b().getIntValue()));     // Catch: Throwable -> L15
        if (r15 != null) goto L9;
        r15 = r0.b();     // Catch: Throwable -> L15
    L9:
        this.q = r15;     // Catch: Throwable -> L15
        if (r14.hasValue(1) == false) goto L12;
        this.v = Float.valueOf(r14.getDimension(1, 0.0f));     // Catch: Throwable -> L15
    L12:
        int r16 = r14.getInteger(2, 255);     // Catch: Throwable -> L15
        this.w = r16;     // Catch: Throwable -> L15
        int r17 = Math.max(0, r16);     // Catch: Throwable -> L15
        this.w = r17;     // Catch: Throwable -> L15
        this.w = Math.min(255, r17);     // Catch: Throwable -> L15
        r14.recycle();     // Catch: Throwable -> L18
        return;
    L15:
        th = move-exception;
        r14.recycle();     // Catch: Throwable -> L18
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected final void C() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        setCompoundDrawablesWithIntrinsicBounds(androidx.appcompat.content.res.a.b(getContext(), R.drawable.com_facebook_button_icon), null, null, null);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    protected final void D() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L31;
        return;
    L31:
        Float r0 = this.v;     // Catch: Throwable -> L28
        if (r0 != null) goto L8;
        return;
    L8:
        float r1 = r0.floatValue();     // Catch: Throwable -> L28
        Drawable r2 = getBackground();     // Catch: Throwable -> L28
        if (Build.VERSION.SDK_INT < 29) goto L25;
        if ((r2 instanceof StateListDrawable) == false) goto L25;
        int r3 = 0;
        int r4 = com.facebook.login.widget.a.a((StateListDrawable) r2);     // Catch: Throwable -> L28
        if (r4 <= 0) goto L25;
    L14:
        int r5 = r3 + 1;     // Catch: Throwable -> L28
        Drawable r6 = com.facebook.login.widget.b.a((StateListDrawable) r2, r3);     // Catch: Throwable -> L28
        if ((r6 instanceof GradientDrawable) == false) goto L17;
        GradientDrawable r7 = (GradientDrawable) r6;     // Catch: Throwable -> L28
    L18:
        if (r7 == null) goto L21;
        r7.setCornerRadius(r1);     // Catch: Throwable -> L28
    L21:
        if (r5 >= r4) goto L25;
        r3 = r5;
        goto L14
    L17:
        r7 = null;
    L25:
        if ((r2 instanceof GradientDrawable) == false) goto L34;
        ((GradientDrawable) r2).setCornerRadius(r1);     // Catch: Throwable -> L28
        return;
    L34:
        return;
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected final void E() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L26;
        return;
    L26:
        Resources r0 = getResources();     // Catch: Throwable -> L23
        if (isInEditMode() == false) goto L8;
    L13:
        String r1 = this.l;     // Catch: Throwable -> L23
        if (r1 != null) goto L12;
        r1 = r0.getString(getLoginButtonContinueLabel());     // Catch: Throwable -> L23
        Intrinsics.checkNotNullExpressionValue(r1, "resources.getString(loginButtonContinueLabel)");     // Catch: Throwable -> L23
        int r2 = getWidth();     // Catch: Throwable -> L23
        if (r2 == 0) goto L12;
        if (z(r1) <= r2) goto L12;
        r1 = r0.getString(R.string.com_facebook_loginview_log_in_button);     // Catch: Throwable -> L23
        Intrinsics.checkNotNullExpressionValue(r1, "resources.getString(R.string.com_facebook_loginview_log_in_button)");     // Catch: Throwable -> L23
    L12:
        setText(r1);     // Catch: Throwable -> L23
        return;
    L8:
        if (AccessToken.Companion.k() == false) goto L13;
        r1 = this.m;     // Catch: Throwable -> L23
        if (r1 != null) goto L12;
        r1 = r0.getString(R.string.com_facebook_loginview_log_out_button);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected final void F() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        getBackground().setAlpha(this.w);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // com.facebook.k
    protected void c(@NotNull Context r2, @Nullable AttributeSet r3, int r4, int r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return;
    L14:
        Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Throwable -> L11
        super.c(r2, r3, r4, r5);     // Catch: Throwable -> L11
        setInternalOnClickListener(getNewLoginClickListener());     // Catch: Throwable -> L11
        B(r2, r3, r4, r5);     // Catch: Throwable -> L11
        if (isInEditMode() == false) goto L8;
        setBackgroundColor(getResources().getColor(R.color.com_facebook_blue));     // Catch: Throwable -> L11
        setLoginText("Continue with Facebook");     // Catch: Throwable -> L11
    L9:
        E();     // Catch: Throwable -> L11
        D();     // Catch: Throwable -> L11
        F();     // Catch: Throwable -> L11
        C();     // Catch: Throwable -> L11
        return;
    L8:
        this.t = new e(this);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @NotNull
    public final String getAuthType() {
        return this.n.a();
    }

    @Nullable
    public final com.facebook.i getCallbackManager() {
        return this.y;
    }

    @NotNull
    public final DefaultAudience getDefaultAudience() {
        return this.n.b();
    }

    @Override // com.facebook.k
    protected int getDefaultRequestCode() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return 0;
    L10:
        return CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    @Override // com.facebook.k
    protected int getDefaultStyleResource() {
        return R.style.com_facebook_loginview_default_style;
    }

    @NotNull
    public final String getLoggerID() {
        return this.x;
    }

    @NotNull
    public final LoginBehavior getLoginBehavior() {
        return this.n.c();
    }

    @StringRes
    protected final int getLoginButtonContinueLabel() {
        return R.string.com_facebook_loginview_log_in_button_continue;
    }

    @NotNull
    protected final kotlin.j<s> getLoginManagerLazy() {
        return this.u;
    }

    @NotNull
    public final LoginTargetApp getLoginTargetApp() {
        return this.n.d();
    }

    @Nullable
    public final String getLoginText() {
        return this.l;
    }

    @Nullable
    public final String getLogoutText() {
        return this.m;
    }

    @Nullable
    public final String getMessengerPageId() {
        return this.n.e();
    }

    @NotNull
    protected c getNewLoginClickListener() {
        return new c(this);
    }

    @NotNull
    public final List<String> getPermissions() {
        return this.n.f();
    }

    @NotNull
    protected final b getProperties() {
        return this.n;
    }

    public final boolean getResetMessengerState() {
        return this.n.g();
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.n.h();
    }

    public final long getToolTipDisplayTime() {
        return this.r;
    }

    @NotNull
    public final ToolTipMode getToolTipMode() {
        return this.q;
    }

    @NotNull
    public final ToolTipPopup.Style getToolTipStyle() {
        return this.p;
    }

    @Override // com.facebook.k, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
        return;
    L22:
        super.onAttachedToWindow();     // Catch: Throwable -> L19
        if ((getContext() instanceof androidx.activity.result.c) == false) goto L12;
        Object r0 = getContext();     // Catch: Throwable -> L19
        if (r0 == null) goto L11;
        this.z = ((androidx.activity.result.c) r0).getActivityResultRegistry().i("facebook-login", this.u.getValue().i(this.y, this.x), new com.facebook.login.widget.c());     // Catch: Throwable -> L19
        goto L12
    L11:
        throw new NullPointerException("null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");     // Catch: Throwable -> L19
    L12:
        com.facebook.g r1 = this.t;     // Catch: Throwable -> L19
        if (r1 != null) goto L16;
        return;
    L16:
        if (r1.c() == false) goto L24;
        r1.e();     // Catch: Throwable -> L19
        E();     // Catch: Throwable -> L19
        return;
    L24:
        return;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        super.onDetachedFromWindow();     // Catch: Throwable -> L15
        androidx.activity.result.b<Collection<String>> r0 = this.z;     // Catch: Throwable -> L15
        if (r0 == null) goto L9;
        r0.d();     // Catch: Throwable -> L15
    L9:
        com.facebook.g r1 = this.t;     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        r1.f();     // Catch: Throwable -> L15
    L13:
        w();     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // com.facebook.k, android.widget.TextView, android.view.View
    protected void onDraw(@NotNull Canvas r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return;
    L14:
        Intrinsics.checkNotNullParameter(r2, "canvas");     // Catch: Throwable -> L11
        super.onDraw(r2);     // Catch: Throwable -> L11
        if (this.o == false) goto L8;
        return;
    L8:
        if (isInEditMode() == true) goto L17;
        this.o = true;     // Catch: Throwable -> L11
        t();     // Catch: Throwable -> L11
        return;
    L17:
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        super.onLayout(r2, r3, r4, r5, r6);     // Catch: Throwable -> L7
        E();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        Paint.FontMetrics r6 = getPaint().getFontMetrics();     // Catch: Throwable -> L10
        int r0 = (getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(r6.top) + Math.abs(r6.bottom)))) + getCompoundPaddingBottom();     // Catch: Throwable -> L10
        Resources r7 = getResources();     // Catch: Throwable -> L10
        int r1 = y(r4);     // Catch: Throwable -> L10
        String r2 = this.m;     // Catch: Throwable -> L10
        if (r2 != null) goto L8;
        r2 = r7.getString(R.string.com_facebook_loginview_log_out_button);     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r2, "resources.getString(R.string.com_facebook_loginview_log_out_button)");     // Catch: Throwable -> L10
    L8:
        setMeasuredDimension(View.resolveSize(Math.max(r1, z(r2)), r4), r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L12;
        return;
    L12:
        Intrinsics.checkNotNullParameter(r2, "changedView");     // Catch: Throwable -> L9
        super.onVisibilityChanged(r2, r3);     // Catch: Throwable -> L9
        if (r3 == 0) goto L14;
        w();     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void setAuthType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n.i(r2);
    }

    public final void setDefaultAudience(@NotNull DefaultAudience r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n.j(r2);
    }

    public final void setLoginBehavior(@NotNull LoginBehavior r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n.k(r2);
    }

    protected final void setLoginManagerLazy(@NotNull kotlin.j<? extends s> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.u = r2;
    }

    public final void setLoginTargetApp(@NotNull LoginTargetApp r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n.l(r2);
    }

    public final void setLoginText(@Nullable String r1) {
        this.l = r1;
        E();
    }

    public final void setLogoutText(@Nullable String r1) {
        this.m = r1;
        E();
    }

    public final void setMessengerPageId(@Nullable String r2) {
        this.n.m(r2);
    }

    public final void setPermissions(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n.n(r2);
    }

    public final void setPermissions(@NotNull String... r3) {
        Intrinsics.checkNotNullParameter(r3, "permissions");
        this.n.n(r.q(Arrays.copyOf(r3, r3.length)));
    }

    @Deprecated
    public final void setPublishPermissions(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "permissions");
        this.n.n(r2);
    }

    @Deprecated
    public final void setPublishPermissions(@NotNull String... r3) {
        Intrinsics.checkNotNullParameter(r3, "permissions");
        this.n.n(r.q(Arrays.copyOf(r3, r3.length)));
    }

    @Deprecated
    public final void setReadPermissions(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "permissions");
        this.n.n(r2);
    }

    @Deprecated
    public final void setReadPermissions(@NotNull String... r3) {
        Intrinsics.checkNotNullParameter(r3, "permissions");
        this.n.n(r.q(Arrays.copyOf(r3, r3.length)));
    }

    public final void setResetMessengerState(boolean r2) {
        this.n.o(r2);
    }

    public final void setToolTipDisplayTime(long r1) {
        this.r = r1;
    }

    public final void setToolTipMode(@NotNull ToolTipMode r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void setToolTipStyle(@NotNull ToolTipPopup.Style r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void w() {
        ToolTipPopup r0 = this.s;
        if (r0 == null) goto L6;
        r0.d();
    L6:
        this.s = null;
    }

    protected final int y(int r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
        return 0;
    L15:
        Resources r0 = getResources();     // Catch: Throwable -> L12
        String r2 = this.l;     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = r0.getString(R.string.com_facebook_loginview_log_in_button_continue);     // Catch: Throwable -> L12
        int r3 = z(r2);     // Catch: Throwable -> L12
        if (View.resolveSize(r3, r5) >= r3) goto L10;
        r2 = r0.getString(R.string.com_facebook_loginview_log_in_button);     // Catch: Throwable -> L12
    L10:
        return z(r2);
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }
}
