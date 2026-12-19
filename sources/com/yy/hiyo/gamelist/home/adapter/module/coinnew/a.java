package com.yy.hiyo.gamelist.home.adapter.module.coinnew;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseAdapter {

    @NotNull
    private final Context a;

    @Nullable
    private List<? extends CarouselData> b;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.coinnew.a$a, reason: collision with other inner class name */
    public final class C1900a {

        @NotNull
        private final CircleImageView a;

        @NotNull
        private final YYTextView b;
        final /* synthetic */ a c;

        public C1900a(@NotNull a r2, @NotNull CircleImageView r3, YYTextView r4) {
            Intrinsics.checkNotNullParameter(r3, "headerIv");
            Intrinsics.checkNotNullParameter(r4, "contentTv");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @NotNull
        public final YYTextView a() {
            return this.b;
        }

        @NotNull
        public final CircleImageView b() {
            return this.a;
        }
    }

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public final void a(@Nullable List<? extends CarouselData> r1) {
        this.b = r1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<? extends CarouselData> r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // android.widget.Adapter
    @Nullable
    public Object getItem(int r2) {
        List<? extends CarouselData> r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get(r2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    @NotNull
    public View getView(int r5, @Nullable View r6, @Nullable ViewGroup r7) {
        List<? extends CarouselData> r8 = this.b;
        String r0 = null;
        if (r8 == null) goto L5;
        CarouselData r9 = r8.get(r5);
    L6:
        if (r6 != null) goto L8;
        r6 = X2CUtils.inflate(this.a, R.layout.home_coin_viewflipper_item, null);
        View r1 = r6.findViewById(R.id.header_image);
        Intrinsics.checkNotNullExpressionValue(r1, "childView.findViewById(R.id.header_image)");
        View r2 = r6.findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "childView.findViewById(R.id.content_tv)");
        C1900a r10 = new C1900a(this, (CircleImageView) r1, (YYTextView) r2);
        r6.setTag(r10);
    L9:
        CircleImageView r3 = r10.b();
        StringBuilder r4 = new StringBuilder();
        if (r9 == null) goto L12;
        String r11 = r9.getHeadUrl();
    L13:
        r4.append(r11);
        r4.append(x1.s(75));
        g.R(r3, r4.toString(), R.drawable.icon_avatar_default_female);
        YYTextView r12 = r10.a();
        if (r9 == null) goto L16;
        r0 = r9.getInfoText();
    L16:
        r12.setText(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "childView");
        return r6;
    L12:
        r11 = null;
        goto L13
    L8:
        Object r13 = r6.getTag();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.module.coinnew.BottomViewFlipperAdapter.VH");
        r10 = (C1900a) r13;
        goto L9
    L5:
        r9 = null;
        goto L6
    }
}
