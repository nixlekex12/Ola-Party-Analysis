package com.yy.hiyo.channel.family;

import android.content.Context;
import com.yy.appbase.data.n;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.proto.r;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.hgrouter.service.b {
    void Ft(@NotNull String r1, @NotNull Context r2, @NotNull String r3, @NotNull com.yy.appbase.callback.b<HashMap<Long, d1.r>> r4);

    void Qa(@NotNull String r1, @NotNull r.d r2, int r3, int r4, boolean r5, boolean r6, @Nullable com.yy.base.callback.a<n<a>> r7);

    void RN(@NotNull String r1, boolean r2, @Nullable com.yy.base.callback.a<List<FamilyMemberItemData>> r3);

    void Xp(@NotNull String r1);

    @NotNull
    FamilyModuleData getData();

    void p2(int r1, boolean r2, @NotNull FamilyMemberItemData r3);

    void tC(@NotNull String r1, @NotNull Context r2, @NotNull String r3, @NotNull com.yy.appbase.callback.b<HashMap<Long, d1.r>> r4);
}
