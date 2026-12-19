package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class LoginFragment extends Fragment {

    @NotNull
    public static final a m = null;

    @Nullable
    private String h;

    @Nullable
    private LoginClient.Request i;
    private LoginClient j;
    private androidx.activity.result.b<Intent> k;
    private View l;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements LoginClient.a {
        final /* synthetic */ LoginFragment a;

        b(LoginFragment r1) {
            this.a = r1;
        }

        @Override // com.facebook.login.LoginClient.a
        public void a() {
            LoginFragment.d(this.a);
        }

        @Override // com.facebook.login.LoginClient.a
        public void b() {
            LoginFragment.c(this.a);
        }
    }

    static {
        m = new a(null);
    }

    public LoginFragment() {
    }

    public static /* synthetic */ void a(LoginFragment r0, LoginClient.Result r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, ActivityResult r1) {
        m(r0, r1);
    }

    public static final /* synthetic */ void c(LoginFragment r0) {
        r0.j();
    }

    public static final /* synthetic */ void d(LoginFragment r0) {
        r0.q();
    }

    private final Function1<ActivityResult, Unit> i(final FragmentActivity r2) {
        return new LoginFragment$getLoginMethodHandlerCallback$1(this, r2);
    }

    private final void j() {
        View r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        o();
        return;
    L6:
        Intrinsics.x("progressBar");
        throw null;
    }

    private final void k(Activity r1) {
        ComponentName r2 = r1.getCallingActivity();
        if (r2 != null) goto L5;
        return;
    L5:
        this.h = r2.getPackageName();
    }

    private static final void l(LoginFragment r1, LoginClient.Result r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "outcome");
        r1.n(r2);
    }

    private static final void m(Function1 r1, ActivityResult r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void n(LoginClient.Result r4) {
        this.i = null;
        if (r4.code != LoginClient.Result.Code.CANCEL) goto L5;
        int r0 = 0;
    L6:
        Bundle r1 = new Bundle();
        r1.putParcelable("com.facebook.LoginFragment:Result", r4);
        Intent r5 = new Intent();
        r5.putExtras(r1);
        FragmentActivity r2 = getActivity();
        if (isAdded() == false) goto L11;
        if (r2 == null) goto L12;
        r2.setResult(r0, r5);
        r2.finish();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r0 = -1;
        goto L6
    }

    private final void q() {
        View r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        p();
        return;
    L6:
        Intrinsics.x("progressBar");
        throw null;
    }

    @NotNull
    protected LoginClient e() {
        return new LoginClient(this);
    }

    @NotNull
    public final androidx.activity.result.b<Intent> f() {
        androidx.activity.result.b<Intent> r0 = this.k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("launcher");
        throw null;
    }

    @LayoutRes
    protected int g() {
        return R.layout.com_facebook_login_fragment;
    }

    @NotNull
    public final LoginClient h() {
        LoginClient r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("loginClient");
        throw null;
    }

    protected void o() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        super.onActivityResult(r2, r3, r4);
        h().onActivityResult(r2, r3, r4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        if (r3 != null) goto L5;
        LoginClient r4 = null;
    L6:
        if (r4 == null) goto L8;
        r4.setFragment(this);
    L9:
        this.j = r4;
        h().setOnCompletedListener(new m(this));
        FragmentActivity r5 = getActivity();
        if (r5 != null) goto L12;
        return;
    L12:
        k(r5);
        Intent r0 = r5.getIntent();
        if (r0 == null) goto L17;
        Bundle r1 = r0.getBundleExtra("com.facebook.LoginFragment:Request");
        if (r1 == null) goto L17;
        this.i = (LoginClient.Request) r1.getParcelable("request");
    L17:
        androidx.activity.result.contract.c r2 = new androidx.activity.result.contract.c();
        final Function1<ActivityResult, Unit> r6 = i(r5);
        androidx.activity.result.b<Intent> r7 = registerForActivityResult(r2, new n(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.k = r7;
        return;
    L8:
        r4 = e();
        goto L9
    L5:
        r4 = (LoginClient) r3.getParcelable("loginClient");
        goto L6
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        View r5 = r2.inflate(g(), r3, false);
        View r6 = r5.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        Intrinsics.checkNotNullExpressionValue(r6, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.l = r6;
        h().setBackgroundProcessingListener(new b(this));
        return r5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        h().cancelCurrentHandler();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View r0 = getView();
        if (r0 != null) goto L5;
        View r1 = null;
    L6:
        if (r1 == null) goto L9;
        r1.setVisibility(8);
        return;
    L9:
        return;
    L5:
        r1 = r0.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        goto L6
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.h != null) goto L9;
        Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
        FragmentActivity r0 = getActivity();
        if (r0 == null) goto L11;
        r0.finish();
        return;
    L11:
        return;
    L9:
        h().startOrContinueAuth(this.i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r3, "outState");
        super.onSaveInstanceState(r3);
        r3.putParcelable("loginClient", h());
    }

    protected void p() {
    }
}
