package com.yy.framework.extension;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.a;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultBindingWindow<V extends androidx.viewbinding.a> extends DefaultWindow {

    @NotNull
    private final V a;

    public DefaultBindingWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull AbstractWindow.WindowLayerType r4, @NotNull String r5, @NotNull n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends V> r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "useLayerType");
        Intrinsics.checkNotNullParameter(r5, "name");
        Intrinsics.checkNotNullParameter(r6, "inflate");
        super(r2, r3, r4, r5);
        LayoutInflater r7 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        ViewGroup r8 = getBaseLayer();
        Intrinsics.checkNotNullExpressionValue(r8, "baseLayer");
        if (getBaseLayer() == null) goto L5;
        boolean r9 = true;
    L6:
        this.a = r6.invoke(r7, r8, Boolean.valueOf(r9));
        return;
    L5:
        r9 = false;
        goto L6
    }

    public /* synthetic */ DefaultBindingWindow(Context r7, g0 r8, AbstractWindow.WindowLayerType r9, String r10, n r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER;
    L5:
        this(r7, r8, r9, r10, r11);
    }

    @NotNull
    protected final V getBinding() {
        return this.a;
    }
}
