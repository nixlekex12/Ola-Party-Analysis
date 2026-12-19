package com.yy.hiyo.bbs.bussiness.tag.bean;

import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements e0 {
    private final int a;

    public n() {
        this(0, 1, null);
    }

    public n(@StringRes int r1) {
        this.a = r1;
    }

    public /* synthetic */ n(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = R.string.title_discover_people_module;
    L5:
        this(r1);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof n) == true) goto L9;
        return false;
    L9:
        if (this.a == ((n) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "DiscoverPeopleTitle(titleRes=" + this.a + ')';
    }
}
