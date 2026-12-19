package com.yy.hiyo.app.web.request.prerequest.config;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class PreRequestConfigItem {

    @NotNull
    private String name;

    @Nullable
    private List<PreFetchItem> prefetch;

    public PreRequestConfigItem() {
        this.name = "";
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<PreFetchItem> getPrefetch() {
        return this.prefetch;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setPrefetch(@Nullable List<PreFetchItem> r1) {
        this.prefetch = r1;
    }

    @NotNull
    public String toString() {
        if (g.e() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("PreRequestConfigItem {name='");
        r0.append(this.name);
        r0.append("', preFetch=");
        List<PreFetchItem> r1 = this.prefetch;
        if (r1 == null) goto L9;
        String r2 = r1.toString();
    L10:
        r0.append(r2);
        r0.append('}');
        return r0.toString();
    L9:
        r2 = null;
        goto L10
    L5:
        return super.toString();
    }
}
