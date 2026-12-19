package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.databinding.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.GetCoffersReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TreasuryView extends YYFrameLayout {

    @NotNull
    private final m a;

    @Nullable
    private String b;

    @JvmOverloads
    public TreasuryView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        m r7 = m.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…suryViewBinding::inflate)");
        this.a = r7;
        YYTextView r8 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvBalance");
        com.yy.weight.extensions.k.H(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = m.b(r9, this);
        goto L7
    }

    public static final /* synthetic */ m gc(TreasuryView r0) {
        return r0.a;
    }

    public static final /* synthetic */ String hc(TreasuryView r0, long r1) {
        return r0.jc(r1);
    }

    private final String jc(long r5) {
        if (r5 < 1000) goto L11;
        long r0 = 1000;
        long r6 = r5 / r0;
        if (r5 >= 1000000) goto L8;
        int r7 = (int) r6;
        StringBuilder r8 = new StringBuilder();
        r8.append(r7);
        String r9 = "k+";
    L9:
        r8.append(r9);
        return r8.toString();
    L8:
        int r10 = (int) (r6 / r0);
        r8 = new StringBuilder();
        r8.append(r10);
        r9 = "M+";
        goto L9
    L11:
        return String.valueOf(r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        this.b = r4;
        GetCoffersReq r0 = new GetCoffersReq.Builder().fid(r4).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.family.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.family.a) ((l) r2)).a(r0).a().a(new TreasuryView$requestData$1(this, r4)).a(TreasuryView$requestData$2.INSTANCE);
    }
}
