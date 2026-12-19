package com.yy.hiyo.channel.plugins.family.square;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.CInfo;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.databinding.o;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilySquareItemHolder extends BaseVH<com.yy.hiyo.channel.plugins.family.base.c> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final o d;
    private final float f;

    @NotNull
    private final kotlin.j g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.family.square.FamilySquareItemHolder$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1574a extends BaseItemBinder<com.yy.hiyo.channel.plugins.family.base.c, FamilySquareItemHolder> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1574a(com.yy.appbase.common.event.c r1) {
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
            protected FamilySquareItemHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                o r8 = o.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                FamilySquareItemHolder r9 = new FamilySquareItemHolder(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = o.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.family.base.c, FamilySquareItemHolder> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1574a(r2);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ FamilySquareItemHolder a;

        b(FamilySquareItemHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.C().i.setVisibility(8);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            YYTextView r4 = this.a.C().i;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.familyType");
            com.yy.weight.extensions.k.Y(r4);
            this.a.C().i.setText(r2);
        }
    }

    static {
        h = new a(null);
    }

    public FamilySquareItemHolder(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = w0.d(100);
        this.g = kotlin.k.b(FamilySquareItemHolder$familyService$2.INSTANCE);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.plugins.family.square.b(this));
        r4.d.setOnClickListener(new c(this));
    }

    public static final /* synthetic */ String A(FamilySquareItemHolder r0, String r1, TextPaint r2, float r3) {
        return r0.D(r1, r2, r3);
    }

    public static final /* synthetic */ float B(FamilySquareItemHolder r0) {
        return r0.f;
    }

    private final String D(String r2, TextPaint r3, float r4) {
        return TextUtils.ellipsize(r2, r3, r4, TextUtils.TruncateAt.END).toString();
    }

    private final n E() {
        return (n) this.g.getValue();
    }

    public static /* synthetic */ void w(FamilySquareItemHolder r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(FamilySquareItemHolder r0, View r1) {
        y(r0, r1);
    }

    private static final void y(FamilySquareItemHolder r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.common.event.b r6 = r4.t();
        if (r6 == null) goto L6;
        com.yy.hiyo.channel.plugins.family.base.c r7 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r6, new l(r7, false, 2, null), null, 2, null);
        return;
    }

    private static final void z(FamilySquareItemHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.plugins.family.base.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new l(r5, true), null, 2, null);
        return;
    }

    @NotNull
    public final o C() {
        return this.d;
    }

    public void F(@NotNull com.yy.hiyo.channel.plugins.family.base.c r26) {
        Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.DATA);
        super.setData(r26);
        RoundedImageView r2 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.familyCover");
        CInfo r3 = r26.a();
        if (r3 == null) goto L5;
        String r4 = r3.avatar;
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        float r5 = 80;
        ImageData.Builder<Drawable> r6 = HgImageLoader.t(r2).l(r4).y(w0.d(r5), w0.d(r5));
        r6.p(R.drawable.ico_default_channel_cover);
        r6.m();
        YYTextView r7 = this.d.l;
        String r8 = r26.a().name;
        if (r8.length() != 0) goto L11;
        boolean r9 = true;
    L12:
        if (r9 == false) goto L14;
        r8 = " ";
    L14:
        r7.setText(r8);
        YYTextView r10 = this.d.k;
        StringBuilder r11 = new StringBuilder();
        r11.append(r26.k());
        r11.append('/');
        r11.append(r26.g());
        r10.setText(r11.toString());
        n r12 = E();
        Integer r13 = r26.a().first_type;
        Intrinsics.checkNotNullExpressionValue(r13, "data.cInfo.first_type");
        int r14 = r13.intValue();
        Integer r15 = r26.a().second_type;
        Intrinsics.checkNotNullExpressionValue(r15, "data.cInfo.second_type");
        r12.i6(r14, r15.intValue(), new b(this));
        int r16 = r26.d().size();
        if (r16 != 0) goto L17;
        CircleImageView r17 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.avatar1");
        com.yy.weight.extensions.k.E(r17);
        CircleImageView r18 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.avatar2");
        com.yy.weight.extensions.k.E(r18);
        YYTextView r19 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.followerDesc");
        com.yy.weight.extensions.k.E(r19);
    L27:
        if (r26.r() == false) goto L29;
        YYTextView r20 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.btnJoin");
        com.yy.weight.extensions.k.E(r20);
    L30:
        this.d.g.setSource("2");
        FamilyBadgeView r21 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.familyBadge");
        FamilyBadgeView.k(r21, r26, false, 2, null);
        return;
    L29:
        YYTextView r22 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.btnJoin");
        com.yy.weight.extensions.k.Y(r22);
        goto L30
    L17:
        YYTextView r110 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.followerDesc");
        com.yy.weight.extensions.k.Y(r110);
        CircleImageView r23 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.avatar1");
        com.yy.weight.extensions.k.Y(r23);
        CircleImageView r24 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.avatar1");
        float r111 = 15;
        HgImageLoader.t(r24).l(r26.d().get(0).a()).y(w0.d(r111), w0.d(r111)).m();
        CircleImageView r25 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.avatar2");
        if (r16 < 2) goto L20;
        com.yy.weight.extensions.k.Y(r25);
        CircleImageView r27 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r27, "binding.avatar2");
        HgImageLoader.t(r27).l(r26.d().get(1).a()).y(w0.d(r111), w0.d(r111)).m();
    L21:
        String r28 = r.r0(r.N0(r26.d(), 2), ",", null, null, 0, null, new FamilySquareItemHolder$setData$followUsers$1(this), 30, null);
        if (r16 <= 2) goto L24;
        String r29 = x0.l(R.string.more_following_user_in_the_family, new Object[]{r28, Integer.valueOf(r16 - 2)});
        String r30 = "{\n                Resour…rCount - 2)\n            }";
    L25:
        Intrinsics.checkNotNullExpressionValue(r29, r30);
        int r31 = kotlin.text.h.h0(r29, r28, 0, false, 6, null);
        IChainSpan r32 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r29);
        TextAppearanceSpan r33 = com.yy.weight.span.f.d().c(-16777216).b();
        Intrinsics.checkNotNullExpressionValue(r33, "of().color(Color.BLACK).build()");
        this.d.j.setText(r32.i(r33, r31, r28.length() + r31).l());
        goto L27
    L24:
        r29 = x0.l(R.string.following_user_in_the_family, new Object[]{r28});
        r30 = "{\n                Resour…ollowUsers)\n            }";
        goto L25
    L20:
        com.yy.weight.extensions.k.E(r25);
        goto L21
    L11:
        r9 = false;
        goto L12
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        F((com.yy.hiyo.channel.plugins.family.base.c) r1);
    }
}
