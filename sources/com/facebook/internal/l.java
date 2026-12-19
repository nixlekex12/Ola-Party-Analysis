package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.FacebookException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l extends androidx.fragment.app.c {

    @NotNull
    public static final a i = null;

    @Nullable
    private Dialog h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public l() {
    }

    public static /* synthetic */ void a(l r0, Bundle r1, FacebookException r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(l r0, Bundle r1, FacebookException r2) {
        e(r0, r1, r2);
    }

    private static final void d(l r1, Bundle r2, FacebookException r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f(r2, r3);
    }

    private static final void e(l r0, Bundle r1, FacebookException r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g(r1);
    }

    private final void f(Bundle r4, FacebookException r5) {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        q0 r1 = q0.a;
        Intent r2 = r0.getIntent();
        Intrinsics.checkNotNullExpressionValue(r2, "fragmentActivity.intent");
        Intent r6 = q0.n(r2, r4, r5);
        if (r5 != null) goto L8;
        int r7 = -1;
    L9:
        r0.setResult(r7, r6);
        r0.finish();
        return;
    L8:
        r7 = 0;
        goto L9
    }

    private final void g(Bundle r3) {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        Intent r1 = new Intent();
        if (r3 != null) goto L8;
        r3 = new Bundle();
    L8:
        r1.putExtras(r3);
        r0.setResult(-1, r1);
        r0.finish();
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
    @VisibleForTesting
    public final void c() {
        if (this.h == null) goto L5;
        return;
    L5:
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L8;
        return;
    L8:
        Intent r1 = r0.getIntent();
        q0 r2 = q0.a;
        Intrinsics.checkNotNullExpressionValue(r1, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Bundle r3 = q0.y(r1);
        if (r3 != null) goto L11;
        boolean r4 = false;
    L12:
        String r6 = null;
        Bundle r7 = null;
        if (r4 == true) goto L30;
        if (r3 != null) goto L16;
        String r5 = null;
    L17:
        if (r3 == null) goto L21;
        r7 = r3.getBundle("params");
    L21:
        if (z0.e0(r5) == false) goto L26;
        String r8 = "Cannot start a WebDialog with an empty/missing 'actionName'";
    L23:
        z0.l0("FacebookDialogFragment", r8);
        r0.finish();
        return;
    L26:
        if (r5 == null) goto L29;
        e1 r9 = new e1.a(r0, r5, r7).h(new j(this)).a();
    L39:
        this.h = r9;
        return;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    L16:
        r5 = r3.getString("action");
        goto L17
    L30:
        if (r3 == null) goto L34;
        r6 = r3.getString(RemoteMessageConst.Notification.URL);
    L34:
        if (z0.e0(r6) == false) goto L36;
        r8 = "Cannot start a fallback WebDialog with an empty/missing 'url'";
        goto L23
    L36:
        kotlin.jvm.internal.d0 r10 = kotlin.jvm.internal.d0.a;
        String r11 = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{com.facebook.w.m()}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "java.lang.String.format(format, *args)");
        p.a r12 = p.s;
        if (r6 == null) goto L42;
        r9 = r12.a(r0, r6, r11);
        r9.B(new k(this));
        goto L39
    L42:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    L11:
        r4 = r3.getBoolean("is_fallback", false);
        goto L12
    }

    public final void h(@Nullable Dialog r1) {
        this.h = r1;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r2) {
        Intrinsics.checkNotNullParameter(r2, "newConfig");
        super.onConfigurationChanged(r2);
        if ((this.h instanceof e1) == true) goto L5;
        return;
    L5:
        if (isResumed() == false) goto L12;
        Dialog r3 = this.h;
        if (r3 == null) goto L10;
        ((e1) r3).x();
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        c();
    }

    @Override // androidx.fragment.app.c
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle r2) {
        Dialog r0 = this.h;
        if (r0 != null) goto L6;
        f(null, null);
        setShowsDialog(false);
        Dialog r3 = super.onCreateDialog(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "super.onCreateDialog(savedInstanceState)");
        return r3;
    L6:
        if (r0 == null) goto L9;
        return r0;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog r0 = getDialog();
        if (r0 != null) goto L5;
    L7:
        super.onDestroyView();
        return;
    L5:
        if (getRetainInstance() == false) goto L7;
        r0.setDismissMessage(null);
        goto L7
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog r0 = this.h;
        if ((r0 instanceof e1) == false) goto L8;
        if (r0 == null) goto L7;
        ((e1) r0).x();
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
    }
}
