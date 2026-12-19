package com.yy.im.pushnotify;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MsgJumpHelper {

    @NotNull
    public static final MsgJumpHelper a = null;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.im.pushnotify.MsgJumpHelper$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2627a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2627a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new C2627a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        a = new MsgJumpHelper();
    }

    private MsgJumpHelper() {
    }

    @JvmStatic
    public static final void a() {
        ServiceManagerProxy.b(new a(MsgJumpHelper$jumpToVoiceChatList$1.INSTANCE));
    }
}
