package com.hago.android.discover.modules.ranklist.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.hago.android.discover.data.DiscoverRankListType;
import com.hago.android.discover.data.h;
import com.hago.android.discover.databinding.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverRankListItemViewV2 extends YYConstraintLayout {

    @NotNull
    private final w d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverRankListType.values().length];
            r0[DiscoverRankListType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[DiscoverRankListType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[DiscoverRankListType.KTV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @JvmOverloads
    public DiscoverRankListItemViewV2(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DiscoverRankListItemViewV2(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…stItemV2Binding::inflate)");
        this.d = r8;
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = w.b(r9, this);
        goto L7
    }

    public /* synthetic */ DiscoverRankListItemViewV2(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void r3(DiscoverRankListItemViewV2 r0, String r1) {
        r0.s3(r1);
    }

    private final void s3(String r3) {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r3, "");
    }

    private final void t3(@DrawableRes int r5, @StringRes int r6, h r7) {
        this.d.getRoot().setBackgroundResource(r5);
        this.d.i.setText(x0.k(r6));
        List<UserInfoKS> r8 = r7.c();
        String r0 = null;
        if (r.o(r8) < 0) goto L5;
        UserInfoKS r9 = r8.get(0);
    L6:
        UserInfoKS r10 = r9;
        if (r10 == null) goto L9;
        String r11 = r10.avatar;
    L10:
        String r12 = "";
        if (r11 != null) goto L13;
        r11 = "";
    L13:
        g.D(this.d.c, r11, 60, 60, R.drawable.icon_avatar_default_male);
        List<UserInfoKS> r13 = r7.c();
        if (1 > r.o(r13)) goto L16;
        UserInfoKS r14 = r13.get(1);
    L17:
        UserInfoKS r15 = r14;
        if (r15 == null) goto L20;
        String r16 = r15.avatar;
    L21:
        if (r16 != null) goto L23;
        r16 = "";
    L23:
        g.D(this.d.f, r16, 40, 40, R.drawable.icon_avatar_default_male);
        List<UserInfoKS> r17 = r7.c();
        if (2 > r.o(r17)) goto L26;
        UserInfoKS r18 = r17.get(2);
    L27:
        UserInfoKS r19 = r18;
        if (r19 == null) goto L30;
        r0 = r19.avatar;
    L30:
        if (r0 == null) goto L33;
        r12 = r0;
    L33:
        g.D(this.d.h, r12, 40, 40, R.drawable.icon_avatar_default_male);
        return;
    L26:
        r18 = null;
        goto L27
    L20:
        r16 = null;
        goto L21
    L16:
        r14 = null;
        goto L17
    L9:
        r11 = null;
        goto L10
    L5:
        r9 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull final h r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        DiscoverRankListType r0 = r8.b();
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        int r2 = R.string.title_discover_game_master;
    L12:
        t3(R.drawable.bg_discover_rank_list_game_v2, r2, r8);
    L13:
        k.k(this.d.getRoot(), 0, new AnonymousClass1(this, r8), 1, null);
        return;
    L5:
        if (r1 != 2) goto L7;
        t3(R.drawable.bg_discover_rank_list_party_v2, R.string.title_discover_party_master, r8);
        goto L13
    L7:
        if (r1 == 3) goto L9;
        m.d("DiscoverRankListItemVH", "error type.", new Object[0]);
        goto L13
    L9:
        r2 = R.string.title_discover_ktv_master;
        goto L12
    }
}
