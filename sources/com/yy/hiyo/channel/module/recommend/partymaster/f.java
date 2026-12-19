package com.yy.hiyo.channel.module.recommend.partymaster;

import com.yy.appbase.recommend.bean.n;
import com.yy.appbase.recommend.bean.p;
import com.yy.hiyo.channel.module.recommend.base.bean.p0;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends TabDataRepository {

    @NotNull
    private List<n> r;

    @Nullable
    private p0 s;

    public f(@NotNull p r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        super(r3, null, 2, null);
        this.r = new ArrayList();
    }

    public final void L() {
        this.s = null;
        this.r.clear();
    }
}
