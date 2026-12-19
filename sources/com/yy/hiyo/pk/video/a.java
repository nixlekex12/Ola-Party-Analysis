package com.yy.hiyo.pk.video;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.base.video.create.c;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.handler.VideoPkHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C2211a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.video.a$a, reason: collision with other inner class name */
    public static final class C2211a {
        private C2211a() {
        }

        public /* synthetic */ C2211a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2211a(null);
    }

    public a() {
    }

    @NotNull
    public final c a(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        return new VideoPkHandler(r2, r3);
    }
}
