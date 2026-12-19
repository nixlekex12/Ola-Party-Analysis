package com.yy.hiyo.channel.plugins.party3d.anchoract;

import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.busitask.GetResourceConfigReq;
import net.ihago.money.api.busitask.GetRoomTaskReq;
import net.ihago.money.api.busitask.GetRoomTaskRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dAnchorActService implements anchoract.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final j a;

    @NotNull
    private final List<anchoract.b> b;

    @Nullable
    private com.yy.appbase.push.pushhiido.a<Integer> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public Party3dAnchorActService() {
        this.a = k.b(Party3dAnchorActService$rpcService$2.INSTANCE);
        this.b = new ArrayList();
    }

    public static final /* synthetic */ List b(Party3dAnchorActService r0) {
        return r0.b;
    }

    private final net.ihago.money.api.busitask.a c() {
        return (net.ihago.money.api.busitask.a) this.a.getValue();
    }

    @Override // anchoract.a
    public void UM(int r2) {
        com.yy.appbase.push.pushhiido.a<Integer> r0 = this.c;
        if (r0 == null) goto L6;
        r0.onSuccess(Integer.valueOf(r2));
        return;
    }

    @Override // anchoract.a
    public void Uo(@NotNull final com.yy.appbase.push.pushhiido.a<GetRoomTaskRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.b.clear();
        c().b(new GetRoomTaskReq("")).a().a(new Party3dAnchorActService$reqRoomTask$1(r4)).a(new Party3dAnchorActService$reqRoomTask$2(r4));
    }

    @Override // anchoract.a
    public void aq(@Nullable com.yy.appbase.push.pushhiido.a<Integer> r1) {
        this.c = r1;
    }

    @Override // anchoract.a
    public void fe() {
        this.c = null;
    }

    @Override // anchoract.a
    public void p0() {
        this.b.clear();
        c().a(new GetResourceConfigReq("")).a().a(new Party3dAnchorActService$reqConfig$1(this)).a(Party3dAnchorActService$reqConfig$2.INSTANCE);
    }
}
