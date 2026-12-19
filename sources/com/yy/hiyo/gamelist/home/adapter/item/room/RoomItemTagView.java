package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomItemTagView extends YYFrameLayout {
    private final String a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final TextView c;

    @JvmOverloads
    public RoomItemTagView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RoomItemTagView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = x1.s(14);
        View.inflate(r2, R.layout.home_room_item_tag, this);
        View r5 = findViewById(R.id.roomTagIcon);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.roomTagIcon)");
        this.b = (RecycleImageView) r5;
        View r6 = findViewById(R.id.roomTagText);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.roomTagText)");
        this.c = (TextView) r6;
    }

    public /* synthetic */ RoomItemTagView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void gc(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "tagText");
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        com.yy.weight.extensions.k.E(this.b);
    L9:
        this.c.setText(r3);
        return;
    L8:
        com.yy.weight.extensions.k.Y(this.b);
        com.yy.weight.extensions.k.s(this.b, r4 + this.a);
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
