package com.yy.hiyo.plugintools.voter.service;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.vote.EUri;
import net.ihago.money.api.vote.OptionStatItem;
import net.ihago.money.api.vote.VoteItem;
import net.ihago.money.api.vote.VoteUpdateNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements f<VoteUpdateNotify> {

    @NotNull
    private final c a;

    @NotNull
    private final String b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EUri.values().length];
            r0[EUri.URI_VOTE_UPDATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[EUri.URI_CREATE_VOTE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[EUri.URI_VOTE_CLOSE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[EUri.URI_VOTE_SETTLED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public e(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.b = "VoterNotify";
    }

    private final boolean a(VoteUpdateNotify r5) {
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
        return true;
    L5:
        if (CommonExtensionsKt.k(r5.header.roomid) == true) goto L7;
        return true;
    L7:
        if (p1.k(r0, r5.header.roomid) == true) goto L12;
        m.d(this.b, "onNotify %s", new Object[]{"广播非当前房间 cur: " + r0 + ", notify: " + r5.header.roomid + ", uri: " + r5.uri});
        return false;
    L12:
        return true;
    }

    private final void c(EUri r4, VoteUpdateNotify r5) {
        m.l(this.b, "parseNotify: " + r4, new Object[0]);
        int r6 = a.a[r4.ordinal()];
        if (r6 != 1) goto L5;
        c r7 = this.a;
        List<OptionStatItem> r0 = r5.update_info;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.update_info");
        r7.d(r0, (int) r5.vote_num.longValue());
        return;
    L5:
        if (r6 != 2) goto L7;
        c r8 = this.a;
        VoteItem r9 = r5.vote_info;
        Intrinsics.checkNotNullExpressionValue(r9, "notify.vote_info");
        r8.a(r9);
        return;
    L7:
        if (r6 != 3) goto L9;
        this.a.b();
        return;
    L9:
        if (r6 != 4) goto L19;
        this.a.c();
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void b(@NotNull VoteUpdateNotify r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        if (a(r3) == true) goto L5;
        return;
    L5:
        EUri r0 = r3.uri;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uri");
        c(r0, r3);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.vote";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        b((VoteUpdateNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
