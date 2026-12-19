package com.google.android.gms.auth.api.signin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.gms.auth.api.signin.internal.zbm;
import com.google.android.gms.auth.api.signin.internal.zbn;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class GoogleSignIn {
    private GoogleSignIn() {
    }

    @NonNull
    public static GoogleSignInAccount getAccountForExtension(@NonNull Context r1, @NonNull GoogleSignInOptionsExtension r2) {
        Preconditions.checkNotNull(r1, "please provide a valid Context object");
        Preconditions.checkNotNull(r2, "please provide valid GoogleSignInOptionsExtension");
        GoogleSignInAccount r3 = getLastSignedInAccount(r1);
        if (r3 != null) goto L6;
        r3 = GoogleSignInAccount.createDefault();
    L6:
        return r3.requestExtraScopes(zbb(r2.getImpliedScopes()));
    }

    @NonNull
    public static GoogleSignInAccount getAccountForScopes(@NonNull Context r2, @NonNull Scope r3, @NonNull Scope... r4) {
        Preconditions.checkNotNull(r2, "please provide a valid Context object");
        Preconditions.checkNotNull(r3, "please provide at least one valid scope");
        GoogleSignInAccount r5 = getLastSignedInAccount(r2);
        if (r5 != null) goto L5;
        r5 = GoogleSignInAccount.createDefault();
    L5:
        r5.requestExtraScopes(new Scope[]{r3});
        r5.requestExtraScopes(r4);
        return r5;
    }

    @NonNull
    public static GoogleSignInClient getClient(@NonNull Activity r1, @NonNull GoogleSignInOptions r2) {
        return new GoogleSignInClient(r1, (GoogleSignInOptions) Preconditions.checkNotNull(r2));
    }

    @NonNull
    public static GoogleSignInClient getClient(@NonNull Context r1, @NonNull GoogleSignInOptions r2) {
        return new GoogleSignInClient(r1, (GoogleSignInOptions) Preconditions.checkNotNull(r2));
    }

    @Nullable
    public static GoogleSignInAccount getLastSignedInAccount(@NonNull Context r0) {
        return zbn.zbc(r0).zba();
    }

    @NonNull
    public static Task<GoogleSignInAccount> getSignedInAccountFromIntent(@Nullable Intent r2) {
        GoogleSignInResult r3 = zbm.zbd(r2);
        GoogleSignInAccount r0 = r3.getSignInAccount();
        if (r3.getStatus().isSuccess() == false) goto L9;
        if (r0 == null) goto L9;
        return Tasks.forResult(r0);
    L9:
        return Tasks.forException(ApiExceptionUtil.fromStatus(r3.getStatus()));
    }

    public static boolean hasPermissions(@Nullable GoogleSignInAccount r1, @NonNull GoogleSignInOptionsExtension r2) {
        Preconditions.checkNotNull(r2, "Please provide a non-null GoogleSignInOptionsExtension");
        return hasPermissions(r1, zbb(r2.getImpliedScopes()));
    }

    public static boolean hasPermissions(@Nullable GoogleSignInAccount r1, @NonNull Scope... r2) {
        if (r1 != null) goto L5;
        return false;
    L5:
        HashSet r0 = new HashSet();
        Collections.addAll(r0, r2);
        return r1.getGrantedScopes().containsAll(r0);
    }

    public static void requestPermissions(@NonNull Activity r1, int r2, @Nullable GoogleSignInAccount r3, @NonNull GoogleSignInOptionsExtension r4) {
        Preconditions.checkNotNull(r1, "Please provide a non-null Activity");
        Preconditions.checkNotNull(r4, "Please provide a non-null GoogleSignInOptionsExtension");
        requestPermissions(r1, r2, r3, zbb(r4.getImpliedScopes()));
    }

    public static void requestPermissions(@NonNull Activity r1, int r2, @Nullable GoogleSignInAccount r3, @NonNull Scope... r4) {
        Preconditions.checkNotNull(r1, "Please provide a non-null Activity");
        Preconditions.checkNotNull(r4, "Please provide at least one scope");
        r1.startActivityForResult(zba(r1, r3, r4), r2);
    }

    public static void requestPermissions(@NonNull Fragment r1, int r2, @Nullable GoogleSignInAccount r3, @NonNull GoogleSignInOptionsExtension r4) {
        Preconditions.checkNotNull(r1, "Please provide a non-null Fragment");
        Preconditions.checkNotNull(r4, "Please provide a non-null GoogleSignInOptionsExtension");
        requestPermissions(r1, r2, r3, zbb(r4.getImpliedScopes()));
    }

    public static void requestPermissions(@NonNull Fragment r1, int r2, @Nullable GoogleSignInAccount r3, @NonNull Scope... r4) {
        Preconditions.checkNotNull(r1, "Please provide a non-null Fragment");
        Preconditions.checkNotNull(r4, "Please provide at least one scope");
        r1.startActivityForResult(zba(r1.getActivity(), r3, r4), r2);
    }

    @NonNull
    private static Intent zba(@NonNull Activity r2, @Nullable GoogleSignInAccount r3, @NonNull Scope... r4) {
        GoogleSignInOptions.Builder r0 = new GoogleSignInOptions.Builder();
        if (r4.length <= 0) goto L5;
        r0.requestScopes(r4[0], r4);
    L5:
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r3.getEmail()) == true) goto L10;
        r0.setAccountName((String) Preconditions.checkNotNull(r3.getEmail()));
    L10:
        return new GoogleSignInClient(r2, r0.build()).getSignInIntent();
    }

    @NonNull
    private static Scope[] zbb(@Nullable List r1) {
        if (r1 != null) goto L6;
        return new Scope[0];
    L6:
        return (Scope[]) r1.toArray(new Scope[r1.size()]);
    }
}
