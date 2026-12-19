package com.yy.hiyo.gamelist.home.adapter.item.single;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.e;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.hiyo.gamelist.home.adapter.item.a<c> implements e {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.e
    public void c(@NotNull SingleItemData r3) {
        Intrinsics.checkNotNullParameter(r3, "singleItemData");
        Message r0 = Message.obtain();
        r0.what = d.SHOW_VIDEO_PLAYER;
        r0.obj = r3;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.e
    public void d(@NotNull SingleItemData r2) {
        Intrinsics.checkNotNullParameter(r2, "singleItemData");
        com.yy.hiyo.gamelist.home.videoplayer.a.b().c(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public c h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.layout_full_line_item, r4, false);
        if (r5 == 20004) goto L7;
        Intrinsics.checkNotNullExpressionValue(r6, "itemView");
        return new com.yy.hiyo.gamelist.home.adapter.item.single.a(r6, this);
    L7:
        return new c(r6, this);
    }
}
