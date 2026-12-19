package com.yy.hiyo.matchlistbase.screening;

import android.text.TextUtils;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ScreeningConfig {

    @NotNull
    private String cityType;
    private int endAge;

    @NotNull
    private String local;
    private long sex;
    private int startAge;

    @NotNull
    private List<Integer> tabsId;

    public ScreeningConfig() {
        this.sex = 3;
        this.startAge = 18;
        this.endAge = 100;
        this.local = "";
        this.cityType = "";
        this.tabsId = new ArrayList();
    }

    @NotNull
    public final String getCityType() {
        return this.cityType;
    }

    public final int getEndAge() {
        return this.endAge;
    }

    @NotNull
    public final String getLocal() {
        return this.local;
    }

    public final long getSex() {
        return this.sex;
    }

    public final int getStartAge() {
        return this.startAge;
    }

    @NotNull
    public final List<Integer> getTabsId() {
        return this.tabsId;
    }

    @NotNull
    public final ScreeningConfig praseInfo() {
        String r0 = d1.p("key_recommend_screening_info", "");
        if (TextUtils.isEmpty(r0) == true) goto L7;
        ScreeningConfig r1 = (ScreeningConfig) com.yy.base.utils.json.a.j(r0, ScreeningConfig.class);
        if (r1 == null) goto L7;
        this.sex = r1.sex;
        this.startAge = r1.startAge;
        this.endAge = r1.endAge;
        this.local = r1.local;
        this.cityType = r1.cityType;
        this.tabsId = r1.tabsId;
    L7:
        return this;
    }

    public final void save() {
        d1.y("key_recommend_screening_info", com.yy.base.utils.json.a.o(this));
    }

    public final void setCityType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cityType = r2;
    }

    public final void setEndAge(int r1) {
        this.endAge = r1;
    }

    public final void setLocal(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.local = r2;
    }

    public final void setSex(long r1) {
        this.sex = r1;
    }

    public final void setStartAge(int r1) {
        this.startAge = r1;
    }

    public final void setTabsId(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tabsId = r2;
    }
}
