package com.yy.hiyo.app.web.request.prerequest.config;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class PreRequestConfig {

    @NotNull
    private String md5;

    @Nullable
    private List<PreRequestConfigItem> projects;
    private int refreshTime;
    private int status;

    public PreRequestConfig() {
        this.md5 = "";
    }

    @NotNull
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final List<PreRequestConfigItem> getProjects() {
        return this.projects;
    }

    public final int getRefreshTime() {
        return this.refreshTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isConfigValid() {
        List<PreRequestConfigItem> r0 = this.projects;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if ((!r0.isEmpty()) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final void setMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.md5 = r2;
    }

    public final void setProjects(@Nullable List<PreRequestConfigItem> r1) {
        this.projects = r1;
    }

    public final void setRefreshTime(int r1) {
        this.refreshTime = r1;
    }

    public final void setStatus(int r1) {
        this.status = r1;
    }

    @NotNull
    public String toString() {
        if (g.e() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("PreRequestConfigItem {md5='");
        r0.append(this.md5);
        r0.append("', refreshTime='");
        r0.append(this.refreshTime);
        r0.append("', projects=");
        List<PreRequestConfigItem> r1 = this.projects;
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
