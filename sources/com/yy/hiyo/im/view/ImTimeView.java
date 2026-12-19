package com.yy.hiyo.im.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ImTimeView extends YYTextView {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(long r8) {
            Calendar r0 = Calendar.getInstance(Locale.getDefault());
            r0.setTime(new Date());
            Calendar r1 = Calendar.getInstance(Locale.getDefault());
            r1.setTime(new Date(r8));
            if (r0.get(1) != r1.get(1)) goto L15;
            if (r0.get(2) != r1.get(2)) goto L15;
            if (r0.get(5) != r1.get(5)) goto L11;
            return com.yy.base.utils.d.a.b(new Date(r8), "HHmm");
        L11:
            if ((r0.get(5) - 1) != r1.get(5)) goto L15;
            return x0.k(R.string.im_time_yesterday) + ' ' + com.yy.base.utils.d.a.b(new Date(r8), "HHmm");
        L15:
            return com.yy.base.utils.d.a.b(new Date(r8), "yyyyMMdd HHmm");
        }
    }

    static {
        a = new a(null);
    }

    @JvmOverloads
    public ImTimeView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ImTimeView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ ImTimeView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void b(boolean r1, long r2) {
        if (r1 == false) goto L4;
        int r3 = 0;
    L5:
        setVisibility(r3);
        setText(a.a(r2));
        return;
    L4:
        r3 = 8;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
