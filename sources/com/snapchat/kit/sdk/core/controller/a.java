package com.snapchat.kit.sdk.core.controller;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.WeakHashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class a implements LoginStateController {
    private final WeakHashMap<LoginStateController.OnLoginStateChangedListener, Void> a;
    private final WeakHashMap<LoginStateController.OnLoginStartListener, Void> b;
    private final Handler c;

    @Inject
    a(Handler r2) {
        this.a = new WeakHashMap();
        this.b = new WeakHashMap();
        this.c = r2;
    }

    static /* synthetic */ Collection a(a r0) {
        return r0.e();
    }

    static /* synthetic */ Collection b(a r0) {
        return r0.f();
    }

    @NonNull
    private Collection<LoginStateController.OnLoginStateChangedListener> e() {
        return new ArrayList(this.a.keySet());
    }

    @NonNull
    private Collection<LoginStateController.OnLoginStartListener> f() {
        return new ArrayList(this.b.keySet());
    }

    public void a() {
        this.c.post(new AnonymousClass1(this));
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController
    public void addOnLoginStartListener(LoginStateController.OnLoginStartListener r3) {
        this.b.put(r3, null);
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController
    public void addOnLoginStateChangedListener(LoginStateController.OnLoginStateChangedListener r3) {
        this.a.put(r3, null);
    }

    public void b() {
        this.c.post(new AnonymousClass2(this));
    }

    public void c() {
        this.c.post(new AnonymousClass3(this));
    }

    public void d() {
        this.c.post(new AnonymousClass4(this));
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController
    public void removeOnLoginStartListener(LoginStateController.OnLoginStartListener r2) {
        this.b.remove(r2);
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController
    public void removeOnLoginStateChangedListener(LoginStateController.OnLoginStateChangedListener r2) {
        this.a.remove(r2);
    }
}
