package com.yy.hiyo.channel.plugins.radio.service.notify;

import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.carousel.Notify;
import net.ihago.channel.srv.carousel.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements f<Notify> {

    @NotNull
    private final b a;

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "proxy");
        this.a = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void a(@NotNull Notify r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (this.a.b(r5) == true) goto L5;
        return;
    L5:
        List<Integer> r0 = r5.uris;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Integer r2 = (Integer) r1.next();
        b r3 = this.a;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.c(r2.intValue(), r5);
        goto L7
    L9:
        Integer r4 = r5.uri;
        int r6 = Uri.UriNone.getValue();
        if (r4 == null) goto L15;
        if (r4.intValue() != r6) goto L15;
        return;
    L15:
        if (r5.uris.contains(r5.uri) == true) goto L20;
        b r7 = this.a;
        Integer r8 = r5.uri;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.uri");
        r7.c(r8.intValue(), r5);
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.carousel";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        a((Notify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
