package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatEmotionGuideHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.b0 binding;

    @Nullable
    private com.yy.im.model.a mData;
    private boolean mHasShow;
    private int mPosition;

    @Nullable
    private List<? extends Sticker> mStickerList;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatEmotionGuideHolder$a$a, reason: collision with other inner class name */
        public static final class C2576a extends BaseItemBinder<com.yy.im.model.a, ChatEmotionGuideHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2576a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ChatEmotionGuideHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.b0 r5 = com.yy.im.databinding.b0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent…                   false)");
                return new ChatEmotionGuideHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatEmotionGuideHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2576a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatEmotionGuideHolder(@NotNull com.yy.im.databinding.b0 r6, @NotNull com.yy.hiyo.mvp.base.h r7) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        Intrinsics.checkNotNullParameter(r7, "iMvpContext");
        super(r6.b(), r7);
        this.binding = r6;
        View.OnClickListener r8 = new c0(this);
        int r3 = 0;
        RecycleImageView[] r1 = {r6.d, r6.f, r6.g, r6.h};
    L3:
        if (r3 >= 4) goto L5;
        r1[r3].setOnClickListener(r8);
        r3 = r3 + 1;
        goto L3
    L5:
        this.binding.b.setOnClickListener(new d0(this));
    }

    private static final void _init_$lambda$1(ChatEmotionGuideHolder r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (Intrinsics.c(r4, r3.binding.d) == false) goto L6;
        int r5 = 0;
    L12:
        List<? extends Sticker> r0 = r3.mStickerList;
        if (r0 != null) goto L15;
        return;
    L15:
        if (r5 >= r0.size()) goto L22;
        com.yy.im.model.a r1 = r3.mData;
        if (r1 == null) goto L23;
        r3.onSelect(r1, r3.mPosition, r0.get(r5), r5);
        return;
    L23:
        return;
    L22:
        return;
    L6:
        if (Intrinsics.c(r4, r3.binding.f) == false) goto L9;
        r5 = 1;
        goto L12
    L9:
        if (Intrinsics.c(r4, r3.binding.g) == false) goto L11;
        r5 = 2;
        goto L12
    L11:
        r5 = 3;
        goto L12
    }

    private static final void _init_$lambda$4(ChatEmotionGuideHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.model.a r3 = r1.mData;
        if (r3 == null) goto L6;
        r1.onClose(r3, r1.mPosition);
        return;
    }

    private final void onClose(com.yy.im.model.a r8, int r9) {
        com.yy.im.module.room.refactor.a r10 = getEventCallback();
        if (r10 == null) goto L5;
        r10.f();
    L5:
        com.yy.im.module.room.refactor.a r11 = getEventCallback();
        if (r11 == null) goto L9;
        r11.M(new NoSocialGuideHandler.c(5, r8.a.getToUserId(), null, null));
        return;
    }

    private final void onSelect(com.yy.im.model.a r23, int r24, Sticker r25, int r26) {
        NoSocialGuideHandler.c r8 = new NoSocialGuideHandler.c(4, r23.a.getToUserId(), Integer.valueOf(r26), r25.downloadUrl);
        com.yy.im.module.room.refactor.a r2 = getEventCallback();
        if (r2 == null) goto L5;
        r2.M(r8);
    L5:
        com.yy.im.module.room.refactor.a r9 = getEventCallback();
        if (r9 == null) goto L9;
        r9.P(null, r25.downloadUrl, r25.downloadUrl + System.currentTimeMillis(), r23.a.getToUserId(), "", "", CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 0, "", 2);
        return;
    }

    public static /* synthetic */ void s(ChatEmotionGuideHolder r0, View r1) {
        _init_$lambda$1(r0, r1);
    }

    private static final void setData$doUpdate(ChatEmotionGuideHolder r6, com.yy.im.model.a r7, List<? extends Sticker> r8) {
        com.yy.im.databinding.b0 r1 = r6.binding;
        int r3 = 0;
        RecycleImageView[] r0 = {r1.d, r1.f, r1.g, r1.h};
        int r2 = r8.size();
    L3:
        if (r3 >= r2) goto L6;
        com.yy.base.imageloader.g.Q(r0[r3], r8.get(r3).downloadUrl);
        r3 = r3 + 1;
        goto L3
    L6:
        if (r6.mHasShow == true) goto L10;
        r6.mHasShow = true;
        r6.onShow(r7, r6.mPosition);
        return;
    }

    private static final void setData$lambda$8$lambda$7(final ChatEmotionGuideHolder r2, final com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$it");
        r2.mStickerList = com.yy.base.utils.json.a.i(r3.a.getContent(), Sticker.class);
        com.yy.base.taskexecutor.u.U(new b0(r3, r2));
    }

    private static final void setData$lambda$8$lambda$7$lambda$6(com.yy.im.model.a r7, ChatEmotionGuideHolder r8) {
        Intrinsics.checkNotNullParameter(r7, "$it");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r7.f(r8.mStickerList);
        com.yy.im.model.a r0 = r8.mData;
        if (r0 == r7) goto L12;
        boolean r1 = false;
        if (r0 == null) goto L11;
        ImMessageDBBean r2 = r0.a;
        if (r2 == null) goto L11;
        if (r7.a.id != r2.id) goto L11;
        r1 = true;
    L11:
        if (r1 == true) goto L12;
        return;
    L12:
        if (r0 != null) goto L14;
        return;
    L14:
        List<? extends Sticker> r9 = r8.mStickerList;
        if (r9 != null) goto L17;
        return;
    L17:
        setData$doUpdate(r8, r0, r9);
    }

    public static /* synthetic */ void t(com.yy.im.model.a r0, ChatEmotionGuideHolder r1) {
        setData$lambda$8$lambda$7$lambda$6(r0, r1);
    }

    public static /* synthetic */ void u(ChatEmotionGuideHolder r0, com.yy.im.model.a r1) {
        setData$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ void v(ChatEmotionGuideHolder r0, View r1) {
        _init_$lambda$4(r0, r1);
    }

    @NotNull
    public final com.yy.im.databinding.b0 getBinding() {
        return this.binding;
    }

    public final void onShow(@NotNull com.yy.im.model.a r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        com.yy.im.module.room.refactor.a r10 = getEventCallback();
        if (r10 == null) goto L6;
        r10.M(new NoSocialGuideHandler.c(3, r8.a.getToUserId(), null, null));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.mData = r3;
        this.mPosition = getPosition();
        Object r0 = r3.c();
        if ((r0 instanceof List) == false) goto L5;
        List<? extends Sticker> r1 = (List) r0;
    L6:
        this.mStickerList = r1;
        if (r1 == null) goto L10;
        if (r1 == null) goto L12;
        setData$doUpdate(this, r3, r1);
        return;
    L12:
        return;
    L10:
        com.yy.base.taskexecutor.u.q(new a0(this, r3));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
