package com.yy.hiyo.channel.service.config;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.yy.base.utils.g1;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a {
    private final long a;

    @NotNull
    private final SharedPreferences b;

    public a(long r7) {
        this.a = r7;
        g1 r0 = g1.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        this.b = g1.g(r0, r1, "ChannelConfig8980", 0, 4, null);
    }

    private final String b(String r4) {
        return r4 + this.a;
    }

    @WorkerThread
    @Nullable
    public final ChannelPermissionData a() {
        String r0 = this.b.getString(b("key_permission_"), null);
        if (r0 != null) goto L5;
        return null;
    L5:
        return (ChannelPermissionData) com.yy.base.utils.json.a.j(r0, ChannelPermissionData.class);
    }

    @WorkerThread
    public final void c(@Nullable ChannelPermissionData r4) {
        if (r4 != null) goto L5;
        this.b.edit().remove(b("key_permission_")).apply();
        return;
    L5:
        SharedPreferences.Editor r1 = this.b.edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.putString(b("key_permission_"), com.yy.base.utils.json.a.o(r4));
        r1.apply();
    }
}
