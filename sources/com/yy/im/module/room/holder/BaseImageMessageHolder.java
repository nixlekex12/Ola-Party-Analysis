package com.yy.im.module.room.holder;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.memoryrecycle.views.YYImageView;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class BaseImageMessageHolder extends ChatBaseHolder {

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ ImageView a;
        final /* synthetic */ YYImageView b;
        final /* synthetic */ com.yy.im.model.a c;
        final /* synthetic */ BaseImageMessageHolder d;

        a(ImageView r1, YYImageView r2, com.yy.im.model.a r3, BaseImageMessageHolder r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(@Nullable Drawable r3, boolean r4, @Nullable DataSource r5) {
            this.a.setVisibility(8);
            Object r6 = this.b.getTag(R.id.chat_message_data);
            com.yy.im.model.a r7 = this.c;
            if (r7 == r6) goto L5;
            return;
        L5:
            if (r7.a.getContentType() != 2) goto L23;
            this.b.setVisibility(0);
            if (r3 == null) goto L24;
            int r8 = r3.getIntrinsicWidth();     // Catch: Throwable -> L14
            int r9 = r3.getIntrinsicHeight();     // Catch: Throwable -> L14
            if (r8 <= 0) goto L12;
            if (r9 <= 0) goto L12;
            this.d.fitImageViewSize(this.b, r8, r9);     // Catch: Throwable -> L14
        L12:
            this.b.setImageDrawable(r3);     // Catch: Throwable -> L14
            return;
        L14:
            th = move-exception;
            if (com.yy.base.g.f == true) goto L19;
            com.yy.base.logger.m.e("ChatBaseHolder", th);
            return;
        L19:
            throw new RuntimeException(th);
        L24:
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.setVisibility(8);
            Object r3 = this.b.getTag(R.id.chat_message_data);
            com.yy.im.model.a r0 = this.c;
            if (r0 == r3) goto L5;
            return;
        L5:
            if (r0.a.getContentType() != 2) goto L9;
            this.b.setVisibility(0);
            this.b.setImageResource(R.drawable.img_received_failed);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public BaseImageMessageHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
    }

    private final float getScaleSize(int r4, int r5) {
        float r0 = 1.0f;
        if (r4 <= 0) goto L15;
        if (r5 <= 0) goto L15;
        float r6 = r4;
        if (r6 <= 90.0f) goto L9;
        float r7 = 90.0f / r6;
    L10:
        float r8 = r5;
        if (r8 <= 90.0f) goto L14;
        r0 = 90.0f / r8;
    L14:
        return Math.max(r7, r0);
    L9:
        r7 = 1.0f;
    L15:
        return 1.0f;
    }

    private final void reportShowEvent() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_type", "1"));
    }

    public void fitImageViewSize(@NotNull ImageView r11, int r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "view");
        ViewGroup.LayoutParams r0 = r11.getLayoutParams();
        float r1 = r12;
        float r2 = r13;
        float r3 = r1 / r2;
        boolean r6 = true;
        boolean r7 = false;
        if (r3 < 1.77f) goto L6;
        int r14 = (int) (com.yy.base.utils.w0.d(r2) * (160.0f / r1));
        int r15 = ChatBaseHolder.MAX_PIC_SIZE;
    L22:
        if (r0.width == r15) goto L25;
        r0.width = r15;
        r7 = true;
    L25:
        if (r0.height == r14) goto L27;
        r0.height = r14;
    L28:
        if (r6 == false) goto L31;
        r11.setLayoutParams(r0);
        return;
    L31:
        return;
    L27:
        r6 = r7;
        goto L28
    L6:
        if (r3 > 0.56f) goto L9;
        r15 = (int) (com.yy.base.utils.w0.d(r1) * (160.0f / r2));
        r14 = ChatBaseHolder.MAX_PIC_SIZE;
        goto L22
    L9:
        if (0.75f <= r3) goto L11;
    L13:
        boolean r4 = false;
    L14:
        if (r4 == false) goto L17;
    L15:
        r14 = ChatBaseHolder.DEFAULT_PIC_SIZE;
        r15 = r14;
        goto L22
    L17:
        if (r3 <= 0.56f) goto L15;
        if (r3 >= 1.77f) goto L15;
        int r5 = (int) (com.yy.base.utils.w0.d(r1) * getScaleSize(r12, r13));
        r14 = (int) (com.yy.base.utils.w0.d(r2) * getScaleSize(r12, r13));
        r15 = r5;
        goto L22
    L11:
        if (r3 > 1.33f) goto L13;
        r4 = true;
        goto L14
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    protected final void showImage(@NotNull ImageView r7, @NotNull YYImageView r8, @NotNull com.yy.im.model.a r9) {
        Intrinsics.checkNotNullParameter(r7, "loadingView");
        Intrinsics.checkNotNullParameter(r8, "ivImageMsg");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        r8.setTag(R.id.chat_message_data, r9);
        int[] r0 = r9.a.getImageSize();
        boolean r3 = false;
        if (r0 != null) goto L5;
        int r4 = ChatBaseHolder.DEFAULT_PIC_SIZE;
        r0 = new int[]{r4, r4};
    L5:
        r7.setVisibility(8);
        r8.setVisibility(0);
        fitImageViewSize(r7, r0[0], r0[1]);
        fitImageViewSize(r8, r0[0], r0[1]);
        if (r9.a.isSendByMe() == true) goto L8;
    L13:
        int r1 = r7.getLayoutParams().height;
        int r5 = r7.getLayoutParams().width;
        if (r1 <= 0) goto L21;
        if (r5 <= 0) goto L21;
        int r6 = ChatBaseHolder.MAX_PIC_SIZE;
        if (r1 > r6) goto L21;
        if (r5 > r6) goto L21;
        r3 = true;
    L21:
        if (((!com.yy.base.imageloader.o.l(r9.a.getContent())) & r3) == false) goto L23;
        String r2 = r9.a.getContent() + com.yy.base.utils.x1.s(75);
    L24:
        String r10 = "{\n            val height…t\n            }\n        }";
    L12:
        Intrinsics.checkNotNullExpressionValue(r2, r10);
        com.yy.base.imageloader.g.T(r8, r2, -1, -1, new a(r7, r8, r9, this));
        ImMessageDBBean r11 = r9.a;
        if (r11 != null) goto L28;
        return;
    L28:
        if (r11.getFromType() != 2) goto L32;
        reportShowEvent();
        return;
    L32:
        return;
    L23:
        r2 = r9.a.getContent();
        goto L24
    L8:
        if (r9.a.getReserve2() == null) goto L13;
        if (new File(r9.a.getReserve2()).exists() == false) goto L13;
        r2 = r9.a.getReserve2();
        r10 = "{\n            // 产品要求，本地…essage.reserve2\n        }";
        goto L12
    }
}
