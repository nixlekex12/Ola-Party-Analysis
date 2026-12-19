package com.yy.hiyo.channel.creator.sceneselect;

import android.graphics.drawable.ColorDrawable;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class Party3DSceneSelectWindow$initRecyclerView$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Party3DSceneSelectWindow this$0;

    Party3DSceneSelectWindow$initRecyclerView$1(Party3DSceneSelectWindow r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r7) {
        if (((a) Party3DSceneSelectWindow.Cc(this.this$0).get(r7)).b() == false) goto L5;
        return;
    L5:
        if (Intrinsics.c(((GameInfo) ((a) Party3DSceneSelectWindow.Cc(this.this$0).get(r7)).a()).gid, Party3DSceneSelectWindow.n.a()) == true) goto L27;
        String r0 = CommonExtensionsKt.h(((GameInfo) ((a) Party3DSceneSelectWindow.Cc(this.this$0).get(r7)).a()).getBgPicUrl());
        if (r0 == null) goto L10;
        g.s0(Party3DSceneSelectWindow.Ac(this.this$0).b, r0).w(true).q(new ColorDrawable(-16777216)).y(o.i(), o.h()).t(true).m();
    L10:
        Iterator r1 = Party3DSceneSelectWindow.Cc(this.this$0).iterator();
        int r3 = 0;
    L12:
        if (r1.hasNext() == false) goto L21;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L16;
        r.v();
    L16:
        a r6 = (a) r4;
        if (r3 != r7) goto L19;
        boolean r8 = true;
    L20:
        r6.c(r8);
        r3 = r5;
        goto L12
    L19:
        r8 = false;
        goto L20
    L21:
        Party3DSceneSelectWindow.Bc(this.this$0).notifyDataSetChanged();
        return;
    }
}
