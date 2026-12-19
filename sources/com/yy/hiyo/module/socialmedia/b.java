package com.yy.hiyo.module.socialmedia;

import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final Map<String, Object> c = null;

    @Nullable
    private FirebaseRemoteConfig a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        Boolean r1 = Boolean.FALSE;
        c = j0.k(new Pair[]{o.a("will_pay", r1), o.a("will_churn", r1), o.a("test_app", r1)});
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void getConfig() {
        FirebaseRemoteConfig r0 = vO();
        if (r0 == null) goto L8;
        Task<Boolean> r1 = r0.fetchAndActivate();
        if (r1 == null) goto L9;
        r1.addOnCompleteListener(getActivity(), new com.yy.hiyo.module.socialmedia.a(this));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void tO(b r0, Task r1) {
        uO(r0, r1);
    }

    private static final void uO(b r4, Task r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        boolean r0 = false;
        if (r5.isSuccessful() == false) goto L5;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(r4), "remote config fetch succeeded.", new Object[0]);
    L6:
        FirebaseRemoteConfig r6 = r4.a;
        if (r6 != null) goto L9;
    L11:
        boolean r7 = false;
    L12:
        if (r7 == false) goto L14;
        h.a.f(new ThirdTrackEvent("prediction_payer"));
    L14:
        FirebaseRemoteConfig r8 = r4.a;
        if (r8 != null) goto L17;
    L19:
        boolean r9 = false;
    L20:
        if (r9 == false) goto L22;
        h.a.f(new ThirdTrackEvent("prediction_churner"));
    L22:
        FirebaseRemoteConfig r10 = r4.a;
        if (r10 != null) goto L25;
    L27:
        if (r0 == false) goto L30;
        h.a.f(new ThirdTrackEvent("prediction_test"));
        return;
    L30:
        return;
    L25:
        if (r10.getBoolean("test_app") != true) goto L27;
        r0 = true;
        goto L27
    L17:
        if (r8.getBoolean("will_churn") != true) goto L19;
        r9 = true;
        goto L20
    L9:
        if (r6.getBoolean("will_pay") != true) goto L11;
        r7 = true;
        goto L12
    L5:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(r4), "remote config fetch failed.", new Object[0]);
        goto L6
    }

    private final FirebaseRemoteConfig vO() {
        if (this.a != null) goto L9;
        FirebaseRemoteConfig r0 = FirebaseRemoteConfig.getInstance();     // Catch: Exception -> L6
        r0.setDefaultsAsync(c);     // Catch: Exception -> L6
        this.a = r0;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.base.logger.m.e(com.yy.appbase.extensions.b.a(this), e);
    L9:
        return this.a;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        getConfig();
        return;
    L10:
        return;
    L5:
        if (r3.a != e.l) goto L7;
        r0 = true;
        goto L7
    }
}
