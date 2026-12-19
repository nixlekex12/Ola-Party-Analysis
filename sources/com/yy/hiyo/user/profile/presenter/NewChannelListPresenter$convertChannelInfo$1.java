package com.yy.hiyo.user.profile.presenter;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class NewChannelListPresenter$convertChannelInfo$1 extends Lambda implements Function1<List<? extends UserInfoKS>, Unit> {
    final /* synthetic */ ArrayList<MyJoinChannelItem> $mData;
    final /* synthetic */ a this$0;

    NewChannelListPresenter$convertChannelInfo$1(ArrayList<MyJoinChannelItem> r1, a r2) {
        this.$mData = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends UserInfoKS> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<? extends UserInfoKS> r10) {
        Intrinsics.checkNotNullParameter(r10, "userList");
        Iterable r0 = this.$mData;
        if (r0 != null) goto L5;
        r0 = r.m();
    L5:
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r1.add(new z(false, (MyJoinChannelItem) r2.next()));
        goto L7
    L9:
        List r3 = r.X0(r1);
        Iterator<T> r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L18;
        Object r4 = r11.next();
        if (((UserInfoKS) r4).uid != a.a(null)) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L11;
    L19:
        UserInfoKS r6 = (UserInfoKS) r4;
        if (r6 == null) goto L22;
        String r12 = r6.avatar;
    L23:
        if (r12 != null) goto L25;
        r12 = "";
    L25:
        a.d(null, r3, r12);
        return;
    L22:
        r12 = null;
        goto L23
    L15:
        r5 = false;
        goto L16
    L18:
        r4 = null;
        goto L19
    }
}
