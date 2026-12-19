package com.yy.hiyo.channel.plugins.radio.video;

import android.text.TextUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class UserLinkMicPresenter$showLoading$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ UserLinkMicPresenter this$0;

    UserLinkMicPresenter$showLoading$1(UserLinkMicPresenter r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (UserLinkMicPresenter.Vf(this.this$0) == false) goto L9;
        this.this$0.Bf().a1(true, Boolean.TRUE, r4);
        return;
    }
}
