package com.yy.hiyo.user.profile.soloshow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SoloShowContainer extends YYFrameLayout {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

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

    public SoloShowContainer(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public SoloShowContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public SoloShowContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = kotlin.k.b(new SoloShowContainer$gameContainer$2(this));
        this.b = kotlin.k.b(new SoloShowContainer$gameTouchView$2(this));
        this.c = kotlin.k.b(new SoloShowContainer$createRoomView$2(this));
        View.inflate(r2, R.layout.layout_solo_show_container, this);
    }

    @NotNull
    public final RecycleImageView getCreateRoomView() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-createRoomView>(...)");
        return (RecycleImageView) r0;
    }

    @NotNull
    public final YYFrameLayout getGameContainer() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-gameContainer>(...)");
        return (YYFrameLayout) r0;
    }

    @NotNull
    public final YYConstraintLayout getGameTouchView() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-gameTouchView>(...)");
        return (YYConstraintLayout) r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
