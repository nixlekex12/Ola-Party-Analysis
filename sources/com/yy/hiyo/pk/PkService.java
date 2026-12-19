package com.yy.hiyo.pk;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.base.video.create.c;
import com.yy.hiyo.pk.video.data.PkDataManager;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkService implements com.yy.hiyo.pk.base.video.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final PkDataManager b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public PkService() {
        this.a = k.b(PkService$videoHandlerManager$2.INSTANCE);
        this.b = new PkDataManager();
    }

    private final com.yy.hiyo.pk.video.a b() {
        return (com.yy.hiyo.pk.video.a) this.a.getValue();
    }

    @Override // com.yy.hiyo.pk.base.video.a
    @Nullable
    public c KF(@NotNull VideoPkCreateParam r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        return b().a(this.b, r3);
    }

    @Override // com.yy.hiyo.pk.base.video.a
    public boolean Ow() {
        return true;
    }
}
