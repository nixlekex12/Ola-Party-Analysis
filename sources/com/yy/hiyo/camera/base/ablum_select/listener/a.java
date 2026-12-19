package com.yy.hiyo.camera.base.ablum_select.listener;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.callback.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends m {

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum_select.listener.a$a, reason: collision with other inner class name */
    public static final class C1193a {
        public static void a(@NotNull a r0, @NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
        }
    }

    void E7(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1);

    void V5();

    void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1);

    void d8(int r1);

    void i9(@NotNull List<com.yy.base.image.compress.a> r1);

    void p4(@NotNull List<String> r1);
}
