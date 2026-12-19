package com.yy.hiyo.relation.findfriend.v2;

import android.app.Activity;
import com.yy.appbase.service.x;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.findfriend.v2.data.d;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends x<FindFriendModuleData> {
    void NL(@NotNull r.d r1, @Nullable Function1<? super List<d>, Unit> r2, @Nullable Function0<Unit> r3);

    void PG(boolean r1, boolean r2, boolean r3, @Nullable Function1<? super List<? extends e0>, Unit> r4, @Nullable Function0<Unit> r5);

    void Xm(@NotNull Activity r1);

    void Xt(@NotNull Activity r1);

    void dx();
}
