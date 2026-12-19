package com.hago.android.discover.modules.square.country;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import com.hago.android.discover.data.DiscoverCountryItem;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.databinding.d0;
import com.hago.android.discover.q;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class CountryListPopWindow extends PopupWindow {

    @NotNull
    private final Context a;

    @NotNull
    private final d0 b;

    @NotNull
    private final DiscoverModuleData c;

    @NotNull
    private final List<DiscoverCountryItem> d;

    @NotNull
    private final f e;

    @NotNull
    private final a f;

    public CountryListPopWindow(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        this.a = r6;
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        d0 r7 = d0.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …ntryListBinding::inflate)");
        this.b = r7;
        this.c = ((q) ServiceManagerProxy.getService(q.class)).M();
        ArrayList r8 = new ArrayList();
        this.d = r8;
        this.e = new f(r8);
        this.f = new a(this);
        b();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = d0.c(r9, null, false);
        goto L7
    }

    public static final /* synthetic */ DiscoverModuleData a(CountryListPopWindow r0) {
        return r0.c;
    }

    private final void b() {
        setFocusable(true);
        setTouchable(true);
        setOutsideTouchable(true);
        setContentView(this.b.b());
        setWidth(-1);
        setHeight(-2);
        this.b.b.setLayoutManager(new GridLayoutManager(this.a, 4));
        this.e.w(DiscoverCountryItem.class, CountryViewHolder.c.a(new CountryListPopWindow$setupView$1(this)));
        this.b.b.setAdapter(this.e);
        k.k(this.b.c, 0, new CountryListPopWindow$setupView$2(this), 1, null);
        this.f.d(this.c);
    }

    @KvoMethodAnnotation(name = "country_list", sourceClass = DiscoverModuleData.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onCountryListChanged(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        this.d.clear();
        this.d.addAll(r3);
        this.e.notifyDataSetChanged();
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }
}
