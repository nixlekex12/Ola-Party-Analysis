package com.duowan.hiyo.dress.innner.business.mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.duowan.hiyo.dress.utils.CountDownTextView;
import com.duowan.hiyo.dress.utils.CountDownTimerSet;
import com.duowan.hiyo.dress.utils.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.c;
import com.yy.weight.span.d;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressItemTimeout extends CountDownTextView {

    @SourceDebugExtension
    public static final class a implements b {
        final /* synthetic */ DressItemTimeout a;

        a(DressItemTimeout r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.utils.b
        public void a(long r5) {
            float r1 = 15;
            this.a.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.dress_mall_count_down, d.a(w0.d(r1), w0.d(r1)), c.f()).d().append(CountDownTimerSet.a.e(r5)).l());
        }
    }

    @JvmOverloads
    public DressItemTimeout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        setCountdownListener(new a(this));
    }

    @Override // com.duowan.hiyo.dress.utils.CountDownTextView, com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
