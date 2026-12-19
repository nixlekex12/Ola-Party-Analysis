package com.yy.hiyo.game.framework.engine;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.game.service.bean.j;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final Activity a(Context r3) {
        if ((r3 instanceof Activity) == false) goto L6;
        return (Activity) r3;
    L6:
        if ((r3 instanceof ContextWrapper) == false) goto L8;
        Context r4 = ((ContextWrapper) r3).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context.baseContext");
        return a(r4);
    L8:
        m.d("GameEngineFactory", "context canot to activity", new Object[0]);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final e b(@NotNull Context r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "gamePlayContext");
        com.yy.hiyo.game.framework.engine.cocos.e.d0();
        return new com.yy.hiyo.game.framework.engine.cocos.e(a.a(r2), r3);
    }

    public final void c(@NotNull String r3, int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "handlerId");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.hiyo.sepservice.message.a r0 = com.hiyo.sepservice.message.a.a;
        Message r1 = Message.obtain();
        r1.obj = r5;
        r1.what = r4;
        r1.arg1 = r6;
        Unit r7 = Unit.a;
        Intrinsics.checkNotNullExpressionValue(r1, "obtain().apply {\n       …    arg1 = type\n        }");
        r0.c(r3, r1);
    }

    @NotNull
    public final String d(@NotNull String r3, int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "handlerId");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.hiyo.sepservice.message.a r0 = com.hiyo.sepservice.message.a.a;
        Message r1 = Message.obtain();
        r1.obj = r5;
        r1.what = r4;
        r1.arg1 = r6;
        Unit r7 = Unit.a;
        Intrinsics.checkNotNullExpressionValue(r1, "obtain().apply {\n       …arg1 = type\n            }");
        return String.valueOf(r0.d(r3, r1));
    }
}
