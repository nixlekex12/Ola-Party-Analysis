package com.yy.hiyo.ktvtool.service;

import android.text.TextUtils;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ktv.srv.popularity.LevelDownMsg;
import net.ihago.ktv.srv.popularity.LevelUpMsg;
import net.ihago.ktv.srv.popularity.PopNotify;
import net.ihago.ktv.srv.popularity.SingBeginMsg;
import net.ihago.ktv.srv.popularity.SingEndMsg;
import net.ihago.ktv.srv.popularity.StageChangeMsg;
import net.ihago.ktv.srv.popularity.StageUpMsg;
import net.ihago.ktv.srv.popularity.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a implements f<PopNotify> {

    @NotNull
    private final d a;

    public a(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    private final boolean a(PopNotify r5) {
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
    L10:
        return true;
    L5:
        if (CommonExtensionsKt.k(r5.header.roomid) == false) goto L10;
        if (p1.k(r0, r5.header.roomid) == true) goto L10;
        m.d("KTVPopularityNotify", "onNotify %s", new Object[]{"KTV人气广播非当前房间 cur: " + r0 + ", notify: " + r5.header.roomid + ", uris: " + r5.uris});
        return false;
    }

    private final void c(int r5, PopNotify r6) {
        m.l("KTVPopularityNotify", "parseNotify uri=" + r5, new Object[0]);
        if (TextUtils.isEmpty(r6.cid) == false) goto L7;
        m.d("KTVPopularityNotify", "parseNotify cid is empty!", new Object[0]);
        return;
    L7:
        if (r5 != Uri.URI_POP_SING_BEGIN_MSG.getValue()) goto L10;
        d r7 = this.a;
        String r0 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.cid");
        SingBeginMsg r8 = r6.sing_begin_msg;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.sing_begin_msg");
        r7.d(r0, r8);
        return;
    L10:
        if (r5 != Uri.URI_POP_STAGE_CHANGE_MSG.getValue()) goto L13;
        d r9 = this.a;
        String r1 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.cid");
        StageChangeMsg r10 = r6.stage_change_msg;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.stage_change_msg");
        r9.e(r1, r10);
        return;
    L13:
        if (r5 != Uri.URI_POP_STAGE_UP_MSG.getValue()) goto L16;
        d r11 = this.a;
        String r2 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
        StageUpMsg r12 = r6.stage_up_msg;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.stage_up_msg");
        r11.f(r2, r12);
        return;
    L16:
        if (r5 != Uri.URI_POP_SING_END_MSG.getValue()) goto L19;
        d r13 = this.a;
        String r3 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.cid");
        SingEndMsg r14 = r6.sing_over_msg;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.sing_over_msg");
        r13.b(r3, r14);
        return;
    L19:
        if (r5 != Uri.URI_POP_LEVEL_UP_MSG.getValue()) goto L22;
        d r15 = this.a;
        String r4 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.cid");
        LevelUpMsg r16 = r6.level_up_msg;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.level_up_msg");
        r15.a(r4, r16);
        return;
    L22:
        if (r5 != Uri.URI_POP_LEVEL_DOWN_MSG.getValue()) goto L30;
        d r17 = this.a;
        String r18 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.cid");
        LevelDownMsg r19 = r6.level_down_msg;
        Intrinsics.checkNotNullExpressionValue(r19, "notify.level_down_msg");
        r17.c(r18, r19);
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void b(@NotNull PopNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        if (a(r4) == true) goto L5;
        return;
    L5:
        List<Integer> r0 = r4.uris;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Integer r2 = (Integer) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        c(r2.intValue(), r4);
        goto L7
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.ktv.srv.popularity";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        b((PopNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
