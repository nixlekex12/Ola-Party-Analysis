package com.yy.hiyo.gamelist.home.roogamematch.model;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b {
    static final /* synthetic */ l<Object>[] b = null;

    @NotNull
    private final AccountSharedPreferenceDelegate a;

    static {
        b = new l[]{z.i(new PropertyReference1Impl(b.class, "sp", "getSp()Landroid/content/SharedPreferences;", 0))};
    }

    public b() {
        this.a = new AccountSharedPreferenceDelegate("RoomGameMatchPersistent910", null, 0, 6, null);
    }

    private final SharedPreferences a() {
        return this.a.a(this, b[0]);
    }

    @WorkerThread
    public final void b(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        SharedPreferences.Editor r0 = a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        com.yy.hiyo.gamelist.home.roogamematch.bean.a r1 = r7.b();
        if (Intrinsics.c(r1, com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a) == false) goto L6;
        r0.putBoolean("key_filter_game_option_all", true);
        r0.remove("key_filter_game_ids");
    L8:
        Object r2 = r7.a().c();
        Intrinsics.checkNotNullExpressionValue(r2, "data.ageRangeOption.lower");
        r0.putInt("key_filter_age_lower", ((Number) r2).intValue());
        Object r3 = r7.a().d();
        Intrinsics.checkNotNullExpressionValue(r3, "data.ageRangeOption.upper");
        r0.putInt("key_filter_age_upper", ((Number) r3).intValue());
        r0.putString("key_filter_sex", r7.c().name());
        r0.putBoolean("key_filter_distance_priority_check", r7.d());
        monitor-enter(this);
        r0.putInt("key_store_times", a().getInt("key_store_times", 0) + 1);     // Catch: Throwable -> L14
        Unit r8 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        r0.apply();
        return;
    L14:
        th = move-exception;
        throw th;
    L6:
        if ((r1 instanceof com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) == false) goto L8;
        r0.putBoolean("key_filter_game_option_all", false);
        r0.putString("key_filter_game_ids", com.yy.base.utils.json.a.o(((com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) r7.b()).a()));
        goto L8
    }
}
