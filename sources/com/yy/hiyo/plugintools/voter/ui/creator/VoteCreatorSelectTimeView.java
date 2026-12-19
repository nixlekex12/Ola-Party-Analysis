package com.yy.hiyo.plugintools.voter.ui.creator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.databinding.z;
import com.yy.pushsvc.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoteCreatorSelectTimeView extends YYFrameLayout {

    @NotNull
    private final Function1<Integer, Unit> a;

    @NotNull
    private final z b;

    @NotNull
    private final List<Integer> c;

    @NotNull
    private final d d;

    @NotNull
    private final List<Integer> f;

    @NotNull
    private final d g;

    @NotNull
    private final List<Integer> h;

    @NotNull
    private final d i;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public VoteCreatorSelectTimeView(@NotNull Context r13, @NotNull Function1<? super Integer, Unit> r14, @Nullable AttributeSet r15) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, "listener");
        super(r13, r15);
        this.a = r14;
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L5
        z r18 = z.b(r17, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(this, Lay…troTimerBinding::inflate)");
        this.b = r18;
        ArrayList r19 = new ArrayList();
        this.c = r19;
        String r1 = x0.k(R.string.common_abbreviation_hour);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.common_abbreviation_hour)");
        this.d = new d(r13, r19, r1);
        ArrayList r110 = new ArrayList();
        this.f = r110;
        String r2 = x0.k(R.string.common_abbreviation_minute);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.common_abbreviation_minute)");
        this.g = new d(r13, r110, r2);
        ArrayList r111 = new ArrayList();
        this.h = r111;
        String r3 = x0.k(R.string.common_abbreviation_second);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.common_abbreviation_second)");
        this.i = new d(r13, r111, r3);
        setBackgroundResource(R.drawable.bg_1e2027_10_top);
        setClickable(true);
        com.yy.weight.extensions.k.k(r18.d, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r18.f, 0, new AnonymousClass2(this), 1, null);
        int r112 = 0;
        int r113 = 0;
    L9:
        if (r113 >= 6) goto L11;
        this.c.add(Integer.valueOf(r113));
        r113 = r113 + 1;
        goto L9
    L11:
        int r114 = 0;
    L13:
        if (r114 >= 61) goto L15;
        this.f.add(Integer.valueOf(r114));
        r114 = r114 + 1;
    L15:
        if (r112 >= 61) goto L17;
        this.h.add(Integer.valueOf(r112));
        r112 = r112 + 1;
        goto L15
    L17:
        this.b.b.setAdapter(this.d);
        this.b.c.setAdapter(this.g);
        this.b.h.setAdapter(this.i);
        this.b.b.e(0L, this.c.size());
        this.b.c.e(1L, this.f.size());
        this.b.h.e(0L, this.h.size());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r115 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r115, "from(context)");
        r18 = z.b(r115, this);
        goto L7
    }

    public /* synthetic */ VoteCreatorSelectTimeView(Context r1, Function1 r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ z gc(VoteCreatorSelectTimeView r0) {
        return r0.b;
    }

    private final int getTimeLen() {
        int r0 = this.b.b.b(this.c.size());
        if (r0 >= this.c.size()) goto L5;
        int r1 = this.c.get(r0).intValue() * BuildConfig.VERSION_CODE;
    L6:
        int r2 = this.b.c.b(this.f.size());
        if (r2 >= this.f.size()) goto L9;
        r1 = r1 + (this.f.get(r2).intValue() * 60);
    L9:
        int r3 = this.b.h.b(this.h.size());
        if (r3 < this.h.size()) goto L12;
        return r1;
    L12:
        return r1 + this.h.get(r3).intValue();
    L5:
        r1 = 0;
        goto L6
    }

    public static final /* synthetic */ int hc(VoteCreatorSelectTimeView r0) {
        return r0.getTimeLen();
    }

    @NotNull
    public final Function1<Integer, Unit> getListener() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
