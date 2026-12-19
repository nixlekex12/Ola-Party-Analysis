package com.hago.android.discover.modules.ranklist.v1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.hago.android.discover.data.DiscoverRankListType;
import com.hago.android.discover.data.h;
import com.hago.android.discover.databinding.v;
import com.hago.android.discover.g;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverRankListItemViewV1 extends YYConstraintLayout {

    @NotNull
    private final v d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverRankListType.values().length];
            r0[DiscoverRankListType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[DiscoverRankListType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[DiscoverRankListType.KTV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[DiscoverRankListType.RankTypeActivity.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public DiscoverRankListItemViewV1(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        v r6 = v.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…stItemV1Binding::inflate)");
        this.d = r6;
        g r0 = g.a;
        setLayoutParams(new ViewGroup.LayoutParams(r0.e(), r0.c()));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = v.b(r7, this);
        goto L7
    }

    public static final /* synthetic */ void r3(DiscoverRankListItemViewV1 r0, String r1) {
        r0.s3(r1);
    }

    private final void s3(String r3) {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r3, "");
    }

    private final void u3(float r3) {
        float r0 = 1.0f - Math.abs(r3);
        float r4 = 0.8f;
        if (r0 < 0.0f) goto L6;
        r4 = 0.8f + (r0 * 0.2f);
    L6:
        setAlpha(r4);
    }

    private final void v3(float r3) {
        float r0 = 1.0f - Math.abs(r3);
        if (r0 >= 0.0f) goto L6;
        r0 = 0.0f;
    L6:
        this.d.f.setAlpha(r0);
        this.d.i.setAlpha(r0);
        this.d.l.setAlpha(r0);
    }

    private final void w3(@DrawableRes int r4, @DrawableRes int r5, @ColorInt int r6, @StringRes int r7, List<? extends UserInfoKS> r8) {
        this.d.b.setImageResource(r4);
        this.d.m.setImageResource(r5);
        this.d.n.setTextColor(r6);
        this.d.n.setText(x0.k(r7));
        this.d.f.setTextColor(r6);
        this.d.i.setTextColor(r6);
        this.d.l.setTextColor(r6);
        String r9 = null;
        if (r.o(r8) < 0) goto L5;
        UserInfoKS r10 = r8.get(0);
    L6:
        UserInfoKS r11 = r10;
        CircleImageView r12 = this.d.d;
        if (r11 == null) goto L9;
        String r13 = r11.avatar;
    L10:
        String r0 = "";
        if (r13 != null) goto L13;
        r13 = "";
    L13:
        com.yy.base.imageloader.g.D(r12, r13, 55, 55, R.drawable.icon_avatar_default_male);
        YYTextView r14 = this.d.f;
        if (r11 == null) goto L16;
        String r15 = r11.nick;
    L17:
        if (r15 != null) goto L19;
        r15 = "";
    L19:
        r14.setText(r15);
        if (1 > r.o(r8)) goto L22;
        UserInfoKS r16 = r8.get(1);
    L23:
        UserInfoKS r17 = r16;
        CircleImageView r18 = this.d.h;
        if (r17 == null) goto L26;
        String r19 = r17.avatar;
    L27:
        if (r19 != null) goto L29;
        r19 = "";
    L29:
        com.yy.base.imageloader.g.D(r18, r19, 40, 40, R.drawable.icon_avatar_default_male);
        YYTextView r20 = this.d.i;
        if (r17 == null) goto L32;
        String r21 = r17.nick;
    L33:
        if (r21 != null) goto L35;
        r21 = "";
    L35:
        r20.setText(r21);
        if (2 > r.o(r8)) goto L38;
        UserInfoKS r22 = r8.get(2);
    L39:
        UserInfoKS r23 = r22;
        CircleImageView r24 = this.d.k;
        if (r23 == null) goto L42;
        String r25 = r23.avatar;
    L43:
        if (r25 != null) goto L45;
        r25 = "";
    L45:
        com.yy.base.imageloader.g.D(r24, r25, 40, 40, R.drawable.icon_avatar_default_male);
        YYTextView r26 = this.d.l;
        if (r23 == null) goto L48;
        r9 = r23.nick;
    L48:
        if (r9 == null) goto L51;
        r0 = r9;
    L51:
        r26.setText(r0);
        return;
    L42:
        r25 = null;
        goto L43
    L38:
        r22 = null;
        goto L39
    L32:
        r21 = null;
        goto L33
    L26:
        r19 = null;
        goto L27
    L22:
        r16 = null;
        goto L23
    L16:
        r15 = null;
        goto L17
    L9:
        r13 = null;
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull final h r17) {
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.DATA);
        DiscoverRankListType r1 = r17.b();
        int r2 = a.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        w3(R.drawable.bg_discover_rank_list_game_v1, R.drawable.bg_discover_rank_list_game_title, i.e("#8C3A00"), R.string.title_discover_game_master, r17.c());
    L15:
        k.k(this, 0, new AnonymousClass1(this, r17), 1, null);
        return;
    L5:
        if (r2 != 2) goto L7;
        w3(R.drawable.bg_discover_rank_list_party_v1, R.drawable.bg_discover_rank_list_party_title, i.e("#51008C"), R.string.title_discover_party_master, r17.c());
        goto L15
    L7:
        if (r2 != 3) goto L9;
        w3(R.drawable.bg_discover_rank_list_ktv_v1, R.drawable.bg_discover_rank_list_ktv_title, i.e("#00408C"), R.string.title_discover_ktv_master, r17.c());
        goto L15
    L9:
        if (r2 == 4) goto L11;
        m.d("DiscoverRankListItemView", "error type.", new Object[0]);
        goto L15
    L11:
        w3(R.drawable.bg_discover_rank_list_activity_v1, R.drawable.bg_discover_rank_list_activity_title, i.e("#BA0201"), R.string.title_discover_activity_master, r17.c());
        goto L15
    }

    public final void t3(float r2) {
        if (r2 != 0.0f) goto L5;
        boolean r0 = true;
    L6:
        setEnabled(r0);
        v3(r2);
        u3(r2);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
