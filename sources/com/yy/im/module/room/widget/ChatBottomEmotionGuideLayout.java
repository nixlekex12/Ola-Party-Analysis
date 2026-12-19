package com.yy.im.module.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatBottomEmotionGuideLayout extends YYConstraintLayout {

    @NotNull
    private final YYImageView d;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final List<RecycleImageView> k;

    @NotNull
    private final List<Sticker> l;

    @Nullable
    private Function2<? super Sticker, ? super Integer, Unit> m;

    @Nullable
    private Function0<Unit> n;

    @Nullable
    private Function0<Unit> o;

    @JvmOverloads
    public ChatBottomEmotionGuideLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChatBottomEmotionGuideLayout(@NotNull Context r18, @Nullable AttributeSet r19, int r20) {
        Intrinsics.checkNotNullParameter(r18, "context");
        super(r18, r19, r20);
        this.l = new ArrayList();
        View.inflate(r18, R.layout.view_im_emotion_guide, this);
        setBackgroundResource(R.drawable.bg_new_im_message_page);
        View r1 = findViewById(R.id.ivClose);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.ivClose)");
        YYImageView r3 = (YYImageView) r1;
        this.d = r3;
        View r2 = findViewById(R.id.sticker1);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.sticker1)");
        RecycleImageView r4 = (RecycleImageView) r2;
        this.f = r4;
        View r5 = findViewById(R.id.sticker2);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.sticker2)");
        RecycleImageView r6 = (RecycleImageView) r5;
        this.g = r6;
        View r7 = findViewById(R.id.sticker3);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.sticker3)");
        RecycleImageView r9 = (RecycleImageView) r7;
        this.h = r9;
        View r8 = findViewById(R.id.sticker4);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.sticker4)");
        RecycleImageView r10 = (RecycleImageView) r8;
        this.i = r10;
        View r11 = findViewById(R.id.sayHiBtn);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.sayHiBtn)");
        this.j = (RecycleImageView) r11;
        com.yy.weight.extensions.k.k(r3, 0, new AnonymousClass1(this), 1, null);
        final int r12 = 0;
        List<RecycleImageView> r13 = r.p(new RecycleImageView[]{r4, r6, r9, r10});
        this.k = r13;
        Iterator<T> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L9;
        Object r15 = r14.next();
        int r16 = r12 + 1;
        if (r12 >= 0) goto L8;
        r.v();
    L8:
        com.yy.weight.extensions.k.k((RecycleImageView) r15, 0, new ChatBottomEmotionGuideLayout$2$1(this, r12), 1, null);
        r12 = r16;
        goto L4
    L9:
        com.yy.weight.extensions.k.k(this.j, 0, new AnonymousClass3(this), 1, null);
    }

    public /* synthetic */ ChatBottomEmotionGuideLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ List r3(ChatBottomEmotionGuideLayout r0) {
        return r0.l;
    }

    @Nullable
    public final Function0<Unit> getOnCloseClick() {
        return this.o;
    }

    @Nullable
    public final Function2<Sticker, Integer, Unit> getOnEmotionClick() {
        return this.m;
    }

    @Nullable
    public final Function0<Unit> getOnSayHiClick() {
        return this.n;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull List<? extends Sticker> r4) {
        Intrinsics.checkNotNullParameter(r4, "stickerList");
        if (r4.size() <= 4) goto L5;
        r4 = r4.subList(0, 4);
    L5:
        this.l.clear();
        this.l.addAll(r4);
        Iterator r5 = r.a1(this.l).iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        IndexedValue r0 = (IndexedValue) r5.next();
        com.yy.base.imageloader.g.R(this.k.get(r0.a()), ((Sticker) r0.b()).downloadUrl, R.drawable.icon_default_photo);
        goto L7
    }

    public final void setOnCloseClick(@Nullable Function0<Unit> r1) {
        this.o = r1;
    }

    public final void setOnEmotionClick(@Nullable Function2<? super Sticker, ? super Integer, Unit> r1) {
        this.m = r1;
    }

    public final void setOnSayHiClick(@Nullable Function0<Unit> r1) {
        this.n = r1;
    }
}
