package com.yy.hiyo.teamup.list.bean;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class None extends FilterContentBean {
    public None() {
        String r3 = x0.k(R.string.teamup_filter_none);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.teamup_filter_none)");
        super("", r3, true, false, 8, null);
    }

    @Override // com.yy.hiyo.teamup.list.bean.FilterContentBean
    public /* bridge */ /* synthetic */ FilterContentBean copy() {
        return copy();
    }

    @Override // com.yy.hiyo.teamup.list.bean.FilterContentBean
    @NotNull
    public None copy() {
        None r0 = new None();
        r0.setSelect(isSelect());
        return r0;
    }
}
