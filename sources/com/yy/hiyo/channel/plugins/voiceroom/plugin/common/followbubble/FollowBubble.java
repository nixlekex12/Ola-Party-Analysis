package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.databinding.o;
import com.yy.hiyo.mvp.base.x;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FollowBubble extends YYFrameLayout {

    @NotNull
    private final o a;

    public static final enum FollowState extends Enum<FollowState> {
        private static final /* synthetic */ FollowState[] $VALUES = null;
        public static final FollowState FOLLOWED = null;
        public static final FollowState LOADING = null;
        public static final FollowState NOT_FOLLOW = null;

        private static final /* synthetic */ FollowState[] $values() {
            return new FollowState[]{NOT_FOLLOW, LOADING, FOLLOWED};
        }

        static {
            NOT_FOLLOW = new FollowState("NOT_FOLLOW", 0);
            LOADING = new FollowState("LOADING", 1);
            FOLLOWED = new FollowState("FOLLOWED", 2);
            $VALUES = $values();
        }

        private FollowState(String r1, int r2) {
            super(r1, r2);
        }

        public static FollowState valueOf(String r1) {
            return (FollowState) Enum.valueOf(FollowState.class, r1);
        }

        public static FollowState[] values() {
            return (FollowState[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FollowState.values().length];
            r0[FollowState.LOADING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FollowState.FOLLOWED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FollowState.NOT_FOLLOW.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static final class b implements View.OnClickListener {
        final /* synthetic */ FollowState a;
        final /* synthetic */ Function0<Unit> b;

        b(FollowState r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View r2) {
            if (this.a != FollowState.NOT_FOLLOW) goto L6;
            this.b.invoke();
            return;
        }
    }

    @JvmOverloads
    public FollowBubble(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FollowBubble(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        o r8 = o.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…owBubbleBinding::inflate)");
        this.a = r8;
        r8.i.getIndeterminateDrawable().mutate().setColorFilter(-678365, PorterDuff.Mode.SRC_IN);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = o.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ FollowBubble(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void gc(@NotNull String r2, @NotNull LiveData<FollowState> r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "followText");
        Intrinsics.checkNotNullParameter(r3, "state");
        Intrinsics.checkNotNullParameter(r4, "followAction");
        this.a.g.setText(r2);
        r3.j(x.c.a(this), new com.yy.hiyo.mvp.base.a.q(new FollowBubble$setData$$inlined$observe$1(this, r4)));
    }

    @NotNull
    public final o getBinding() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
