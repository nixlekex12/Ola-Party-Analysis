package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.a0;
import com.facebook.appevents.c0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class DeviceAuthDialog extends androidx.fragment.app.c {

    @NotNull
    public static final a s = null;

    @NotNull
    private static final String t = null;

    @NotNull
    private static final String u = null;
    private static final int v = 0;
    private View h;
    private TextView i;
    private TextView j;

    @Nullable
    private DeviceAuthMethodHandler k;

    @NotNull
    private final AtomicBoolean l;

    @Nullable
    private volatile a0 m;

    @Nullable
    private volatile ScheduledFuture<?> n;

    @Nullable
    private volatile RequestState o;
    private boolean p;
    private boolean q;

    @Nullable
    private LoginClient.Request r;

    @Metadata
    private static final class RequestState implements Parcelable {

        @JvmField
        @NotNull
        public static final Parcelable.Creator<RequestState> CREATOR = null;

        @NotNull
        public static final b Companion = null;

        @Nullable
        private String authorizationUri;
        private long interval;
        private long lastPoll;

        @Nullable
        private String requestCode;

        @Nullable
        private String userCode;

        @Metadata
        public static final class a implements Parcelable.Creator<RequestState> {
            a() {
            }

            @NotNull
            public RequestState a(@NotNull Parcel r2) {
                Intrinsics.checkNotNullParameter(r2, "parcel");
                return new RequestState(r2);
            }

            @NotNull
            public RequestState[] b(int r1) {
                return new RequestState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ RequestState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ RequestState[] newArray(int r1) {
                return b(r1);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new b(null);
            CREATOR = new a();
        }

        public RequestState() {
        }

        protected RequestState(@NotNull Parcel r3) {
            Intrinsics.checkNotNullParameter(r3, "parcel");
            this.authorizationUri = r3.readString();
            this.userCode = r3.readString();
            this.requestCode = r3.readString();
            this.interval = r3.readLong();
            this.lastPoll = r3.readLong();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Nullable
        public final String getAuthorizationUri() {
            return this.authorizationUri;
        }

        public final long getInterval() {
            return this.interval;
        }

        @Nullable
        public final String getRequestCode() {
            return this.requestCode;
        }

        @Nullable
        public final String getUserCode() {
            return this.userCode;
        }

        public final void setInterval(long r1) {
            this.interval = r1;
        }

        public final void setLastPoll(long r1) {
            this.lastPoll = r1;
        }

        public final void setRequestCode(@Nullable String r1) {
            this.requestCode = r1;
        }

        public final void setUserCode(@Nullable String r5) {
            this.userCode = r5;
            d0 r0 = d0.a;
            String r6 = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{r5}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(locale, format, *args)");
            this.authorizationUri = r6;
        }

        public final boolean withinLastRefreshWindow() {
            if (this.lastPoll != 0) goto L6;
            return false;
        L6:
            if (((new Date().getTime() - this.lastPoll) - (this.interval * 1000)) >= 0) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "dest");
            r3.writeString(this.authorizationUri);
            r3.writeString(this.userCode);
            r3.writeString(this.requestCode);
            r3.writeLong(this.interval);
            r3.writeLong(this.lastPoll);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ b a(a r0, JSONObject r1) {
            return r0.b(r1);
        }

        private final b b(JSONObject r11) throws JSONException {
            JSONArray r12 = r11.getJSONObject("permissions").getJSONArray(RemoteMessageConst.DATA);
            ArrayList r0 = new ArrayList();
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            int r3 = r12.length();
            if (r3 <= 0) goto L38;
            int r5 = 0;
        L5:
            int r6 = r5 + 1;
            JSONObject r7 = r12.optJSONObject(r5);
            String r8 = r7.optString("permission");
            Intrinsics.checkNotNullExpressionValue(r8, "permission");
            if (r8.length() != 0) goto L8;
            boolean r9 = true;
        L9:
            if (r9 == false) goto L11;
        L34:
            if (r6 >= r3) goto L38;
            r5 = r6;
            goto L5
        L11:
            if (Intrinsics.c(r8, "installed") == true) goto L34;
            String r10 = r7.optString("status");
            if (r10 == null) goto L34;
            int r13 = r10.hashCode();
            if (r13 == (-1309235419)) goto L31;
            if (r13 == 280295099) goto L27;
            if (r13 != 568196142) goto L34;
            if (r10.equals("declined") == false) goto L34;
            r1.add(r8);
            goto L34
        L27:
            if (r10.equals("granted") == false) goto L34;
            r0.add(r8);
            goto L34
        L31:
            if (r10.equals("expired") == false) goto L34;
            r2.add(r8);
            goto L34
        L8:
            r9 = false;
        L38:
            return new b(r0, r1, r2);
        }
    }

    @Metadata
    private static final class b {

        @NotNull
        private List<String> a;

        @NotNull
        private List<String> b;

        @NotNull
        private List<String> c;

        public b(@NotNull List<String> r2, @NotNull List<String> r3, @NotNull List<String> r4) {
            Intrinsics.checkNotNullParameter(r2, "grantedPermissions");
            Intrinsics.checkNotNullParameter(r3, "declinedPermissions");
            Intrinsics.checkNotNullParameter(r4, "expiredPermissions");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final List<String> a() {
            return this.b;
        }

        @NotNull
        public final List<String> b() {
            return this.c;
        }

        @NotNull
        public final List<String> c() {
            return this.a;
        }
    }

    @Metadata
    public static final class c extends Dialog {
        final /* synthetic */ DeviceAuthDialog a;

        c(DeviceAuthDialog r1, FragmentActivity r2, int r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (this.a.p() == false) goto L6;
            super.onBackPressed();
            return;
        }
    }

    static {
        s = new a(null);
        t = "device/login";
        u = "device/login_status";
        v = 1349174;
    }

    public DeviceAuthDialog() {
        this.l = new AtomicBoolean();
    }

    private final void A(RequestState r6) {
        this.o = r6;
        TextView r0 = this.i;
        if (r0 == null) goto L26;
        r0.setText(r6.getUserCode());
        com.facebook.devicerequests.internal.a r1 = com.facebook.devicerequests.internal.a.a;
        Bitmap r2 = com.facebook.devicerequests.internal.a.c(r6.getAuthorizationUri());
        BitmapDrawable r3 = new BitmapDrawable(getResources(), r2);
        TextView r4 = this.j;
        if (r4 == null) goto L24;
        r4.setCompoundDrawablesWithIntrinsicBounds(null, r3, null, null);
        TextView r5 = this.i;
        if (r5 == null) goto L22;
        r5.setVisibility(0);
        View r7 = this.h;
        if (r7 == null) goto L20;
        r7.setVisibility(8);
        if (this.q == true) goto L16;
        if (com.facebook.devicerequests.internal.a.f(r6.getUserCode()) == false) goto L16;
        new c0(getContext()).f("fb_smart_login_service");
    L16:
        if (r6.withinLastRefreshWindow() == false) goto L18;
        y();
        return;
    L18:
        u();
        return;
    L20:
        Intrinsics.x("progressBar");
        throw null;
    L22:
        Intrinsics.x("confirmationCode");
        throw null;
    L24:
        Intrinsics.x("instructions");
        throw null;
    L26:
        Intrinsics.x("confirmationCode");
        throw null;
    }

    private static final void C(DeviceAuthDialog r3, GraphResponse r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "response");
        if (r3.p == false) goto L6;
        return;
    L6:
        if (r4.b() == null) goto L15;
        FacebookRequestError r5 = r4.b();
        if (r5 != null) goto L10;
        FacebookException r6 = null;
    L11:
        if (r6 != null) goto L13;
        r6 = new FacebookException();
    L13:
        r3.r(r6);
        return;
    L10:
        r6 = r5.getException();
        goto L11
    L15:
        JSONObject r7 = r4.c();
        if (r7 != null) goto L18;
        r7 = new JSONObject();
    L18:
        RequestState r0 = new RequestState();
        r0.setUserCode(r7.getString("user_code"));     // Catch: JSONException -> L22
        r0.setRequestCode(r7.getString("code"));     // Catch: JSONException -> L22
        r0.setInterval(r7.getLong("interval"));     // Catch: JSONException -> L22
        r3.A(r0);
        return;
    L22:
        e = move-exception;
        r3.r(new FacebookException(e));
    }

    public static /* synthetic */ void a(DeviceAuthDialog r0, String r1, Date r2, Date r3, GraphResponse r4) {
        t(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(DeviceAuthDialog r0, GraphResponse r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void c(DeviceAuthDialog r0, GraphResponse r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void d(DeviceAuthDialog r0, String r1, b r2, String r3, Date r4, Date r5, DialogInterface r6, int r7) {
        w(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void e(DeviceAuthDialog r0, View r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void f(DeviceAuthDialog r0, DialogInterface r1, int r2) {
        x(r0, r1, r2);
    }

    public static /* synthetic */ void g(DeviceAuthDialog r0) {
        z(r0);
    }

    private static final void h(DeviceAuthDialog r5, GraphResponse r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "response");
        if (r5.l.get() == false) goto L5;
        return;
    L5:
        FacebookRequestError r0 = r6.b();
        if (r0 == null) goto L44;
        int r1 = r0.getSubErrorCode();
        boolean r2 = true;
        if (r1 != v) goto L11;
    L14:
        if (r2 == false) goto L17;
        r5.y();
        return;
    L17:
        if (r1 != 1349152) goto L26;
        RequestState r7 = r5.o;
        if (r7 == null) goto L22;
        com.facebook.devicerequests.internal.a r3 = com.facebook.devicerequests.internal.a.a;
        com.facebook.devicerequests.internal.a.a(r7.getUserCode());
    L22:
        LoginClient.Request r8 = r5.r;
        if (r8 == null) goto L27;
        r5.B(r8);
        return;
    L27:
        r5.q();
        return;
    L26:
        if (r1 == 1349173) goto L27;
        FacebookRequestError r9 = r6.b();
        if (r9 != null) goto L31;
        FacebookException r10 = null;
    L32:
        if (r10 != null) goto L34;
        r10 = new FacebookException();
    L34:
        r5.r(r10);
        return;
    L31:
        r10 = r9.getException();
        goto L32
    L11:
        if (r1 == 1349172) goto L14;
        r2 = false;
        goto L14
    L44:
        JSONObject r11 = r6.c();     // Catch: JSONException -> L41
        if (r11 != null) goto L39;
        r11 = new JSONObject();     // Catch: JSONException -> L41
    L39:
        String r4 = r11.getString("access_token");     // Catch: JSONException -> L41
        Intrinsics.checkNotNullExpressionValue(r4, "resultObject.getString(\"access_token\")");     // Catch: JSONException -> L41
        r5.s(r4, r11.getLong("expires_in"), Long.valueOf(r11.optLong("data_access_expiration_time")));     // Catch: JSONException -> L41
        return;
    L41:
        e = move-exception;
        r5.r(new FacebookException(e));
    }

    private final void j(String r13, b r14, String r15, Date r16, Date r17) {
        DeviceAuthMethodHandler r1 = this.k;
        if (r1 == null) goto L6;
        r1.onSuccess(r15, com.facebook.w.m(), r13, r14.c(), r14.a(), r14.b(), AccessTokenSource.DEVICE_AUTH, r16, null, r17);
    L6:
        Dialog r2 = getDialog();
        if (r2 == null) goto L11;
        r2.dismiss();
        return;
    }

    private final GraphRequest m() {
        Bundle r0 = new Bundle();
        RequestState r1 = this.o;
        if (r1 != null) goto L5;
        String r2 = null;
    L6:
        r0.putString("code", r2);
        r0.putString("access_token", k());
        return GraphRequest.n.B(null, u, r0, new d(this));
    L5:
        r2 = r1.getRequestCode();
        goto L6
    }

    private static final void o(DeviceAuthDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q();
    }

    private final void s(final String r24, long r25, Long r27) {
        Bundle r0 = new Bundle();
        r0.putString("fields", "id,permissions,name");
        final Date r3 = null;
        if (r25 == 0) goto L5;
        final Date r6 = new Date(new Date().getTime() + (r25 * 1000));
    L6:
        if (r27 != null) goto L9;
    L10:
        if (r27 == null) goto L12;
        r3 = new Date(r27.longValue() * 1000);
    L12:
        GraphRequest r1 = GraphRequest.n.x(new AccessToken(r24, com.facebook.w.m(), "0", null, null, null, null, r6, null, r3, null, Segment.SHARE_MINIMUM, null), "me", new g(this, r24, r6, r3));
        r1.I(HttpMethod.GET);
        r1.J(r0);
        r1.l();
        return;
    L9:
        if (r27.longValue() == 0) goto L12;
    L5:
        r6 = null;
        goto L6
    }

    private static final void t(DeviceAuthDialog r8, String r9, Date r10, Date r11, GraphResponse r12) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$accessToken");
        Intrinsics.checkNotNullParameter(r12, "response");
        if (r8.l.get() == false) goto L5;
        return;
    L5:
        FacebookRequestError r0 = r12.b();
        if (r0 == null) goto L38;
        FacebookException r13 = r0.getException();
        if (r13 != null) goto L10;
        r13 = new FacebookException();
    L10:
        r8.r(r13);
        return;
    L38:
        JSONObject r14 = r12.c();     // Catch: JSONException -> L35
        if (r14 != null) goto L15;
        r14 = new JSONObject();     // Catch: JSONException -> L35
    L15:
        String r2 = r14.getString("id");     // Catch: JSONException -> L35
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.getString(\"id\")");     // Catch: JSONException -> L35
        b r3 = a.a(s, r14);     // Catch: JSONException -> L35
        String r5 = r14.getString("name");     // Catch: JSONException -> L35
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.getString(\"name\")");     // Catch: JSONException -> L35
        RequestState r15 = r8.o;
        if (r15 == null) goto L20;
        com.facebook.devicerequests.internal.a r1 = com.facebook.devicerequests.internal.a.a;
        com.facebook.devicerequests.internal.a.a(r15.getUserCode());
    L20:
        FetchedAppSettingsManager r16 = FetchedAppSettingsManager.a;
        com.facebook.internal.t r17 = FetchedAppSettingsManager.f(com.facebook.w.m());
        Boolean r4 = null;
        if (r17 == null) goto L28;
        EnumSet<SmartLoginOption> r18 = r17.r();
        if (r18 == null) goto L28;
        r4 = Boolean.valueOf(r18.contains(SmartLoginOption.RequireConfirm));
    L28:
        if (Intrinsics.c(r4, Boolean.TRUE) == true) goto L30;
    L33:
        r8.j(r2, r3, r9, r10, r11);
        return;
    L30:
        if (r8.q == true) goto L33;
        r8.q = true;
        r8.v(r2, r3, r9, r5, r10, r11);
        return;
    L35:
        e = move-exception;
        r8.r(new FacebookException(e));
    }

    private final void u() {
        RequestState r0 = this.o;
        if (r0 == null) goto L6;
        r0.setLastPoll(new Date().getTime());
    L6:
        this.m = m().l();
    }

    private final void v(final String r13, final b r14, final String r15, String r16, final Date r17, final Date r18) {
        String r0 = getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
        Intrinsics.checkNotNullExpressionValue(r0, "resources.getString(R.string.com_facebook_smart_login_confirmation_title)");
        String r1 = getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
        Intrinsics.checkNotNullExpressionValue(r1, "resources.getString(R.string.com_facebook_smart_login_confirmation_continue_as)");
        String r2 = getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
        Intrinsics.checkNotNullExpressionValue(r2, "resources.getString(R.string.com_facebook_smart_login_confirmation_cancel)");
        d0 r3 = d0.a;
        String r4 = String.format(r1, Arrays.copyOf(new Object[]{r16}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "java.lang.String.format(format, *args)");
        AlertDialog.Builder r5 = new AlertDialog.Builder(getContext());
        r5.setMessage(r0).setCancelable(true).setNegativeButton(r4, new h(this, r13, r14, r15, r17, r18)).setPositiveButton(r2, new i(this));
        r5.create().show();
    }

    private static final void w(DeviceAuthDialog r0, String r1, b r2, String r3, Date r4, Date r5, DialogInterface r6, int r7) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$userId");
        Intrinsics.checkNotNullParameter(r2, "$permissions");
        Intrinsics.checkNotNullParameter(r3, "$accessToken");
        r0.j(r1, r2, r3, r4, r5);
    }

    private static final void x(DeviceAuthDialog r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        View r3 = r0.n(false);
        Dialog r4 = r0.getDialog();
        if (r4 == null) goto L6;
        r4.setContentView(r3);
    L6:
        LoginClient.Request r5 = r0.r;
        if (r5 == null) goto L11;
        r0.B(r5);
        return;
    }

    private final void y() {
        RequestState r0 = this.o;
        if (r0 != null) goto L5;
        Long r1 = null;
    L6:
        if (r1 == null) goto L9;
        this.n = DeviceAuthMethodHandler.Companion.a().schedule(new com.facebook.login.c(this), r1.longValue(), TimeUnit.SECONDS);
        return;
    L9:
        return;
    L5:
        r1 = Long.valueOf(r0.getInterval());
        goto L6
    }

    private static final void z(DeviceAuthDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u();
    }

    public void B(@NotNull LoginClient.Request r5) {
        Intrinsics.checkNotNullParameter(r5, "request");
        this.r = r5;
        Bundle r0 = new Bundle();
        r0.putString("scope", TextUtils.join(",", r5.getPermissions()));
        z0 r1 = z0.a;
        z0.s0(r0, "redirect_uri", r5.getDeviceRedirectUriString());
        z0.s0(r0, "target_user_id", r5.getDeviceAuthTargetUserId());
        r0.putString("access_token", k());
        com.facebook.devicerequests.internal.a r6 = com.facebook.devicerequests.internal.a.a;
        Map<String, String> r7 = i();
        if (r7 != null) goto L5;
        Map r8 = null;
    L6:
        r0.putString("device_info", com.facebook.devicerequests.internal.a.d(r8));
        GraphRequest.n.B(null, t, r0, new e(this)).l();
        return;
    L5:
        r8 = j0.A(r7);
        goto L6
    }

    @Nullable
    public Map<String, String> i() {
        return null;
    }

    @NotNull
    public String k() {
        return a1.b() + '|' + a1.c();
    }

    @LayoutRes
    protected int l(boolean r1) {
        if (r1 == false) goto L4;
        return R.layout.com_facebook_smart_device_dialog_fragment;
    L4:
        return R.layout.com_facebook_device_auth_dialog_fragment;
    }

    @NotNull
    protected View n(boolean r4) {
        LayoutInflater r0 = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(r0, "requireActivity().layoutInflater");
        View r5 = r0.inflate(l(r4), null);
        Intrinsics.checkNotNullExpressionValue(r5, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View r1 = r5.findViewById(R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.progress_bar)");
        this.h = r1;
        View r2 = r5.findViewById(R.id.confirmation_code);
        if (r2 == null) goto L15;
        this.i = (TextView) r2;
        View r3 = r5.findViewById(R.id.cancel_button);
        if (r3 == null) goto L13;
        ((Button) r3).setOnClickListener(new f(this));
        View r6 = r5.findViewById(R.id.com_facebook_device_auth_instructions);
        if (r6 == null) goto L11;
        TextView r7 = (TextView) r6;
        this.j = r7;
        r7.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return r5;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    L13:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
    L15:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    @Override // androidx.fragment.app.c
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle r3) {
        c r0 = new c(this, requireActivity(), R.style.com_facebook_auth_dialog);
        if (com.facebook.devicerequests.internal.a.e() == true) goto L5;
    L7:
        boolean r4 = false;
    L8:
        r0.setContentView(n(r4));
        return r0;
    L5:
        if (this.q == true) goto L7;
        r4 = true;
        goto L8
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        View r5 = super.onCreateView(r2, r3, r4);
        LoginFragment r6 = (LoginFragment) ((FacebookActivity) requireActivity()).g();
        LoginMethodHandler r0 = null;
        if (r6 == null) goto L9;
        LoginClient r7 = r6.h();
        if (r7 == null) goto L9;
        r0 = r7.getCurrentHandler();
    L9:
        this.k = (DeviceAuthMethodHandler) r0;
        if (r4 == null) goto L16;
        RequestState r8 = (RequestState) r4.getParcelable("request_state");
        if (r8 == null) goto L16;
        A(r8);
    L16:
        return r5;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.p = true;
        this.l.set(true);
        super.onDestroyView();
        a0 r1 = this.m;
        if (r1 == null) goto L6;
        r1.cancel(true);
    L6:
        ScheduledFuture<?> r2 = this.n;
        if (r2 == null) goto L11;
        r2.cancel(true);
        return;
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        super.onDismiss(r2);
        if (this.p == true) goto L6;
        q();
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r3, "outState");
        super.onSaveInstanceState(r3);
        if (this.o == null) goto L6;
        r3.putParcelable("request_state", this.o);
        return;
    }

    protected boolean p() {
        return true;
    }

    protected void q() {
        if (this.l.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        RequestState r0 = this.o;
        if (r0 == null) goto L9;
        com.facebook.devicerequests.internal.a r1 = com.facebook.devicerequests.internal.a.a;
        com.facebook.devicerequests.internal.a.a(r0.getUserCode());
    L9:
        DeviceAuthMethodHandler r2 = this.k;
        if (r2 == null) goto L13;
        r2.onCancel();
    L13:
        Dialog r3 = getDialog();
        if (r3 == null) goto L18;
        r3.dismiss();
        return;
    }

    protected void r(@NotNull FacebookException r4) {
        Intrinsics.checkNotNullParameter(r4, "ex");
        if (this.l.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        RequestState r0 = this.o;
        if (r0 == null) goto L9;
        com.facebook.devicerequests.internal.a r1 = com.facebook.devicerequests.internal.a.a;
        com.facebook.devicerequests.internal.a.a(r0.getUserCode());
    L9:
        DeviceAuthMethodHandler r2 = this.k;
        if (r2 == null) goto L13;
        r2.onError(r4);
    L13:
        Dialog r5 = getDialog();
        if (r5 == null) goto L18;
        r5.dismiss();
        return;
    }
}
