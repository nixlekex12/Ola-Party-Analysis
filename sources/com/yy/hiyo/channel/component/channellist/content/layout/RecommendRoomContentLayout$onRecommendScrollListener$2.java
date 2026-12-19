package com.yy.hiyo.channel.component.channellist.content.layout;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class RecommendRoomContentLayout$onRecommendScrollListener$2 extends Lambda implements Function0<a> {
    final /* synthetic */ c this$0;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            c.v3(this.a).v(0);
            c.v3(this.a).x(true);
            return;
        }
    }

    RecommendRoomContentLayout$onRecommendScrollListener$2(c r1) {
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
