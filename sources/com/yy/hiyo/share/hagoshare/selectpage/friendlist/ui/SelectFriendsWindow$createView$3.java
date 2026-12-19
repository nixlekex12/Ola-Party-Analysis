package com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
/* synthetic */ class SelectFriendsWindow$createView$3 extends FunctionReferenceImpl implements Function2<Integer, a, Unit> {
    SelectFriendsWindow$createView$3(Object r8) {
        super(2, r8, SelectFriendsWindow.class, "share", "share(ILcom/yy/hiyo/share/hagoshare/selectpage/friendlist/ui/SelectFriendItemBean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1, a r2) {
        invoke(r1.intValue(), r2);
        return Unit.a;
    }

    public final void invoke(int r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "p1");
        SelectFriendsWindow.Jc((SelectFriendsWindow) this.receiver, r2, r3);
    }
}
