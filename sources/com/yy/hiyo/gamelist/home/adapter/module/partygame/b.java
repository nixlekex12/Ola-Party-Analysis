package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends BaseAdapter {

    @NotNull
    private final Context a;

    @Nullable
    private List<String> b;

    @Nullable
    private List<String> c;

    public final class a {

        @NotNull
        private final CircleImageView a;

        @NotNull
        private final YYTextView b;
        final /* synthetic */ b c;

        public a(@NotNull b r2, @NotNull CircleImageView r3, YYTextView r4) {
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

    public b(@NotNull Context r2, @Nullable List<String> r3, @Nullable List<String> r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<String> r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // android.widget.Adapter
    @NotNull
    public Object getItem(int r2) {
        List<String> r0 = this.b;
        if (r0 == null) goto L6;
        String r3 = r0.get(r2);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return "";
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    @NotNull
    public View getView(int r5, @Nullable View r6, @Nullable ViewGroup r7) {
        List<String> r8 = this.b;
        if (r8 == null) goto L5;
        String r9 = r8.get(r5);
    L6:
        List<String> r1 = this.c;
        if (r1 == null) goto L9;
        String r10 = r1.get(r5);
    L10:
        if (r6 != null) goto L12;
        r6 = X2CUtils.inflate(this.a, R.layout.party_game_viewflipper_item, null);
        View r2 = r6.findViewById(R.id.header_image);
        Intrinsics.checkNotNullExpressionValue(r2, "childView.findViewById(R.id.header_image)");
        View r3 = r6.findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r3, "childView.findViewById(R.id.content_tv)");
        a r0 = new a(this, (CircleImageView) r2, (YYTextView) r3);
        r6.setTag(r0);
    L13:
        com.yy.base.imageloader.g.R(r0.b(), r10 + x1.s(75), R.drawable.icon_avatar_default_female);
        r0.a().setText(EmojiManager.INSTANCE.getExpressionString(r9, w0.d(12.0f)));
        Intrinsics.checkNotNullExpressionValue(r6, "childView");
        return r6;
    L12:
        Object r4 = r6.getTag();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.module.partygame.FlipperAdapter.VH");
        r0 = (a) r4;
        goto L13
    L9:
        r10 = null;
        goto L10
    L5:
        r9 = null;
        goto L6
    }
}
