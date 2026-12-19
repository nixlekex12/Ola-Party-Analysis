package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class NewFollowingModuleView$mAnimatingTask$2 extends Lambda implements Function0<a> {
    final /* synthetic */ k this$0;

    public static final class a implements Runnable {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.s(this.a) == false) goto L6;
            k.r(this.a);
            u.X(this, 6000);
            return;
        }
    }

    NewFollowingModuleView$mAnimatingTask$2(k r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final a invoke() {
        return new a(this.this$0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ a invoke() {
        return invoke();
    }
}
