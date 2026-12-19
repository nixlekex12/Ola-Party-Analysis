package com.yy.hiyo.teamup.list.viewholder;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class GangupHallVH$avatars$2 extends Lambda implements Function0<ArrayList<String>> {
    final /* synthetic */ k this$0;

    GangupHallVH$avatars$2(k r1) {
        this.this$0 = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final ArrayList<String> invoke2() {
        ArrayList<String> r0 = new ArrayList(4);
        k r2 = this.this$0;
        int r3 = 0;
    L3:
        if (r3 >= 4) goto L10;
        com.yy.hiyo.channel.common.b r4 = k.w(r2);
        if (r4 == null) goto L9;
        String r5 = r4.zz();
        if (r5 == null) goto L9;
        r0.add(r5);
    L9:
        r3 = r3 + 1;
        goto L3
    L10:
        return r0;
    }
}
