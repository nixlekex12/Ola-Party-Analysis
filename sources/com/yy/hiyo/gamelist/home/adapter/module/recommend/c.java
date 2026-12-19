package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import android.view.View;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {
    public static final /* synthetic */ ModuleContainer a(ModuleContainer r0) {
        return b(r0);
    }

    private static final ModuleContainer b(ModuleContainer r2) {
        View r0 = r2.findViewById(R.id.more_icon);
        if (r0 == null) goto L5;
        k.W(r0, w0.d(32));
    L5:
        return r2;
    }
}
