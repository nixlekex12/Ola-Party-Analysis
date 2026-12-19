package com.yy.hiyo.newchannellist.v5.listui.holder;

import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.hiyo.newchannellist.NewChannelListRequest_RoomFrameKt;
import com.yy.hiyo.newchannellist.PartyFrame;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g0;
import net.ihago.money.api.globalmetadata.Resource;
import net.ihago.money.api.globalmetadata.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView$setData$1", f = "ItemHolder.RoomFrame.kt", l = {33}, m = "invokeSuspend")
final class RoomFrameView$setData$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ com.yy.hiyo.newchannellist.l $data;
    final /* synthetic */ boolean $useSquare;
    int label;
    final /* synthetic */ RoomFrameView this$0;

    static final class a<T> implements kotlinx.coroutines.flow.e {
        final /* synthetic */ boolean a;
        final /* synthetic */ RoomFrameView b;

        /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView$setData$1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2184a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[ResourceType.values().length];
                r0[ResourceType.ResourceTypeSvga.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
            L13:
                r0[ResourceType.ResourceTypePng.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
            L19:
                r0[ResourceType.ResourceTypeWebp.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
            L15:
                r0[ResourceType.ResourceTypeJpg.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
            L7:
                a = r0;
            }
        }

        a(boolean r1, RoomFrameView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Nullable
        public final Object a(@NotNull PartyFrame r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            if (this.a == false) goto L5;
            Resource r7 = r5.b();
        L6:
            RoomFrameView r8 = this.b;
            String r0 = r7.resource_url;
            Intrinsics.checkNotNullExpressionValue(r0, "frame.resource_url");
            int r1 = 0;
            if (r0.length() != 0) goto L9;
            boolean r2 = true;
        L11:
            if (r2 == false) goto L13;
            r1 = 8;
        L13:
            r8.setVisibility(r1);
            ResourceType r9 = r7.resource_type;
            if (r9 != null) goto L16;
            int r10 = -1;
        L18:
            if (r10 == 1) goto L28;
            if (r10 != 2) goto L22;
        L26:
            RoomFrameView.a(this.b).b.setTag(RoomFrameView.a(this.b).b.getId(), "");
            SVGAImageView r11 = RoomFrameView.a(this.b).b;
            Intrinsics.checkNotNullExpressionValue(r11, "bind.frame");
            com.yy.weight.extensions.k.q(r11, r7.resource_url, Integer.MIN_VALUE, Integer.MIN_VALUE);
        L32:
            return Unit.a;
        L22:
            if (r10 == 3) goto L26;
            if (r10 == 4) goto L26;
            RoomFrameView.a(this.b).b.i();
            RoomFrameView.a(this.b).b.setTag(RoomFrameView.a(this.b).b.getId(), "");
            this.b.setVisibility(8);
            goto L32
        L28:
            if (Intrinsics.c(RoomFrameView.a(this.b).b.getTag(RoomFrameView.a(this.b).b.getId()), r7.resource_url) == false) goto L30;
            RoomFrameView.a(this.b).b.A();
            goto L32
        L30:
            RoomFrameView.a(this.b).b.setTag(RoomFrameView.a(this.b).b.getId(), r7.resource_url);
            SVGAImageView r12 = RoomFrameView.a(this.b).b;
            Intrinsics.checkNotNullExpressionValue(r12, "bind.frame");
            ViewExtensionsKt.l(r12, r7.resource_url, true);
            goto L32
        L16:
            r10 = C2184a.a[r9.ordinal()];
            goto L18
        L9:
            r2 = false;
            goto L11
        L5:
            r7 = r5.a();
            goto L6
        }

        @Override // kotlinx.coroutines.flow.e
        public /* bridge */ /* synthetic */ Object emit(Object r1, kotlin.coroutines.c r2) {
            return a((PartyFrame) r1, r2);
        }
    }

    RoomFrameView$setData$1(com.yy.hiyo.newchannellist.l r1, boolean r2, RoomFrameView r3, kotlin.coroutines.c<? super RoomFrameView$setData$1> r4) {
        this.$data = r1;
        this.$useSquare = r2;
        this.this$0 = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        return new RoomFrameView$setData$1(this.$data, this.$useSquare, this.this$0, r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((RoomFrameView$setData$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r6);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r6);
        kotlinx.coroutines.flow.d<PartyFrame> r7 = NewChannelListRequest_RoomFrameKt.f(this.$data);
        a r2 = new a(this.$useSquare, this.this$0);
        this.label = 1;
        if (r7.a(r2, this) != r0) goto L12;
        return r0;
    }
}
