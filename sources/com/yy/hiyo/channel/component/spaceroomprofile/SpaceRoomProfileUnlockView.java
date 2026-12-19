package com.yy.hiyo.channel.component.spaceroomprofile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.u5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.RoomLvMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SpaceRoomProfileUnlockView extends YYRelativeLayout {

    @NotNull
    public static final a b = null;

    @NotNull
    private final u5 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public SpaceRoomProfileUnlockView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        u5 r7 = u5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…leUnlockBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u5.c(r8, this, true);
        goto L7
    }

    public SpaceRoomProfileUnlockView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        u5 r8 = u5.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…leUnlockBinding::inflate)");
        this.a = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = u5.c(r9, this, true);
        goto L7
    }

    public final void S(@NotNull RoomLvMeta r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        if (r8.unlock_theme.__isDefaultInstance() == true) goto L8;
        this.a.d.setText(x0.l(R.string.text_space_room_profile_level_unlocktheme, new Object[]{String.valueOf(r8.lv)}));
        RecycleImageView r0 = this.a.b;
        String r9 = r8.unlock_theme.pic;
    L5:
        com.yy.base.imageloader.g.C(r0, r9, 50, 50);
        return;
    L8:
        if (r8.capacity.__isDefaultInstance() == true) goto L11;
        this.a.d.setText(x0.l(R.string.text_space_room_profile_level_capacity, new Object[]{String.valueOf(r8.lv), String.valueOf(r8.capacity.max_users)}));
        r0 = this.a.b;
        r9 = r8.capacity.pic;
        goto L5
    L11:
        if (r8.rec_plus.__isDefaultInstance() == true) goto L13;
        this.a.d.setText(x0.l(R.string.text_space_room_profile_level_recplus, new Object[]{String.valueOf(r8.lv)}));
        r0 = this.a.b;
        r9 = r8.rec_plus.pic;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
