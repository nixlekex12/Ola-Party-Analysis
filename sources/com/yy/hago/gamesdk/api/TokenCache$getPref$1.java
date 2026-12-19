package com.yy.hago.gamesdk.api;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.z;
import kotlin.reflect.f;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
final class TokenCache$getPref$1 extends MutablePropertyReference0 {
    TokenCache$getPref$1(b r1) {
        super(r1);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    @Nullable
    public Object get() {
        return ((b) this.receiver).d();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getName() {
        return "pref";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public f getOwner() {
        return z.b(b.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getSignature() {
        return "getPref()Landroid/content/SharedPreferences;";
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public void set(@Nullable Object r2) {
        ((b) this.receiver).h((SharedPreferences) r2);
    }
}
