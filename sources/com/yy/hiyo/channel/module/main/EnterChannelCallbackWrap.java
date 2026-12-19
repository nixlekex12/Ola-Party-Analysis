package com.yy.hiyo.channel.module.main;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EnterChannelCallbackWrap implements EnterParam.d {

    @NotNull
    private final EnterParam a;

    @Nullable
    private final EnterParam.d b;

    public EnterChannelCallbackWrap(@NotNull EnterParam r2, @Nullable EnterParam.d r3) {
        Intrinsics.checkNotNullParameter(r2, "enterParam");
        this.a = r2;
        this.b = r3;
    }

    private final void b(EnterParam r4, String r5, String r6, Function1<? super com.yy.yylite.commonbase.hiido.a, Unit> r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").e("media_source_ddl_jump").p("room_id", r4.roomId).p("code", r5);
        EntryInfo r0 = r4.entryInfo;
        String r1 = null;
        if (r0 == null) goto L5;
        FirstEntType r2 = r0.getFirstEntType();
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("firstEntType", String.valueOf(r2));
        EntryInfo r3 = r4.entryInfo;
        if (r3 == null) goto L9;
        String r10 = r3.getSecondEntType();
    L10:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("secondEntType", String.valueOf(r10));
        EntryInfo r12 = r4.entryInfo;
        if (r12 == null) goto L13;
        String r13 = r12.getThirdEntType();
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("thirdEntType", String.valueOf(r13));
        if (r6 == null) goto L17;
        r14.p("reason", r6);
    L17:
        Object r15 = r4.getExtra("deep_link", null);
        if (r15 == null) goto L20;
        r14.p("ddl_uri", r15.toString());
    L20:
        String r16 = (String) r4.getExtra("deep_link_source", "");
        if (r16 != null) goto L23;
    L27:
        if (r7 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue(r14, "event");
        r7.invoke(r14);
    L29:
        com.yy.yylite.commonbase.hiido.i.O(r14);
        return;
    L23:
        if (CommonExtensionsKt.k(r16) == false) goto L25;
        r1 = r16;
    L25:
        if (r1 == null) goto L27;
        r14.p("dlSource", r1);
        goto L27
    L13:
        r13 = null;
        goto L14
    L9:
        r10 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void c(EnterChannelCallbackWrap r0, EnterParam r1, String r2, String r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.b(r1, r2, r3, r4);
    }

    public final void a(@Nullable EnterParam r1, final long r2, long r4, @Nullable String r6) {
        b(this.a, String.valueOf(r4), r6, new EnterChannelCallbackWrap$onOtherError$1(r2));
    }

    @Override // com.yy.hiyo.channel.base.EnterParam.d
    public void onError(int r9, @Nullable String r10) {
        com.yy.base.logger.m.d("EnterCallbackWrap", "onError errorCode: " + r9 + ", errorInfo: " + r10, new Object[0]);
        EnterParam.d r0 = this.b;
        if (r0 == null) goto L6;
        r0.onError(r9, r10);
    L6:
        if (r9 != 102) goto L8;
        return;
    L8:
        if (r9 == 1016) goto L12;
        c(this, this.a, String.valueOf(r9), r10, null, 8, null);
        return;
    }

    @Override // com.yy.hiyo.channel.base.EnterParam.d
    public void onSuccess() {
        EnterParam.d r0 = this.b;
        if (r0 == null) goto L5;
        r0.onSuccess();
    L5:
        c(this, this.a, "00", "success", null, 8, null);
    }
}
