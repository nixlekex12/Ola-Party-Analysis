package com.yy.game.gamemodule.pkgame.tools.ui;

import android.content.Context;
import android.graphics.drawable.InsetDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.databinding.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class j extends BaseItemBinder.ViewHolder<com.yy.game.gamemodule.pkgame.tools.h> {

    @NotNull
    private final e0 b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GamePropType.values().length];
            r0[GamePropType.EGPT_GIFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[GamePropType.EGPT_EMOJI.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[GamePropType.EGPT_SPOOF.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public j(@NotNull ViewGroup r2, @NotNull e0 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "bind");
        super(r3.b());
        this.b = r3;
    }

    public /* synthetic */ j(ViewGroup r3, e0 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L9;
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r4 = e0.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r8 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r4 = e0.c(r8, r3, false);
    L9:
        this(r3, r4);
    }

    public void s(@NotNull com.yy.game.gamemodule.pkgame.tools.h r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        if (r12.a().a() == 1826) goto L5;
        int r0 = R.drawable.game_coin_result_icon_gold;
    L6:
        int r1 = a.a[r12.a().d().ordinal()];
        if (r1 != 1) goto L9;
        int r2 = R.string.pkgame_tool_gift_title;
    L16:
        String r3 = x0.k(r2);
    L17:
        Intrinsics.checkNotNullExpressionValue(r3, "title");
        SpannableStringBuilder r9 = new SpannableStringBuilder(kotlin.text.h.J(r3, "#", "", false, 4, null));
        int r4 = kotlin.text.h.h0(r3, "#", 0, false, 6, null);
        InsetDrawable r10 = new InsetDrawable(x0.e(r0).mutate(), 0, 0, 0, 1);
        float r5 = 10;
        int r6 = 0;
        r10.setBounds(0, 0, w0.d(r5), w0.d(r5) + 1);
        SpannableStringBuilder r7 = new SpannableStringBuilder();
        r7.append(" ", new ImageSpan(r10, 0), 33).append(String.valueOf(r12.a().b()));
        this.b.c.setText(r9.replace(r4, r4, r7));
        View r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.divider");
        if (r12.b() == true) goto L21;
        r6 = 8;
    L21:
        r8.setVisibility(r6);
        return;
    L9:
        if (r1 != 2) goto L11;
    L14:
        r3 = x0.k(R.string.pkgame_tool_emoji_title);
        goto L17
    L11:
        if (r1 != 3) goto L14;
        r2 = R.string.pkgame_tool_joke_title;
        goto L16
    L5:
        r0 = R.drawable.icon_me_crystal;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.game.gamemodule.pkgame.tools.h r1) {
        s(r1);
    }
}
