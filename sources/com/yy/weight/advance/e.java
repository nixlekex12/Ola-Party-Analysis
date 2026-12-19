package com.yy.weight.advance;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.lang.CharSequence;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e<DATA extends CharSequence> extends b<YYTextView, DATA> {
    public e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.weight.advance.b
    public /* bridge */ /* synthetic */ View b(Object r1) {
        return m((CharSequence) r1);
    }

    @NotNull
    protected YYTextView m(@NotNull DATA r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        YYTextView r0 = new YYTextView(c());
        r0.setText(r3);
        return r0;
    }
}
