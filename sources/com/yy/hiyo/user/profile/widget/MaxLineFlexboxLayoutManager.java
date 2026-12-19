package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import com.google.android.flexbox.FlexLine;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MaxLineFlexboxLayoutManager extends FlexboxLayoutManager {
    private int a;

    public MaxLineFlexboxLayoutManager(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2);
    }

    @Override // com.google.android.flexbox.FlexboxLayoutManager, com.google.android.flexbox.FlexContainer
    @NotNull
    public List<FlexLine> getFlexLinesInternal() {
        List<FlexLine> r0 = super.getFlexLinesInternal();
        int r1 = r0.size();
        int r2 = this.a;
        boolean r3 = false;
        if (1 > r2) goto L6;
        if (r2 >= r1) goto L6;
        r3 = true;
    L6:
        if (r3 == false) goto L8;
        r0.subList(r2, r1).clear();
    L8:
        Intrinsics.checkNotNullExpressionValue(r0, "flexLines");
        return r0;
    }
}
