package com.snapchat.kit.sdk.login.networking;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.login.dagger.scope.LoginScope;
import com.snapchat.kit.sdk.login.models.MePayload;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@LoginScope
public class a {
    private final LoginClient a;
    private final com.snapchat.kit.sdk.login.a.a b;

    @Inject
    a(LoginClient r1, com.snapchat.kit.sdk.login.a.a r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ com.snapchat.kit.sdk.login.a.a a(a r0) {
        return r0.b;
    }

    public void a(@NonNull String r7, @Nullable Map<String, Object> r8, @NonNull final FetchUserDataCallback r9) {
        final long r0 = System.currentTimeMillis();
        this.b.a("fetchMeData", 1);
        this.a.fetchMeData(new MePayload(r7, r8)).a(new AnonymousClass1(this, r0, r9));
    }
}
