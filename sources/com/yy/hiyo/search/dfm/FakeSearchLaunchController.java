package com.yy.hiyo.search.dfm;

import android.os.Message;
import com.yy.appbase.aab.DMFLaunchController;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.DFMInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FakeSearchLaunchController extends DMFLaunchController {

    @NotNull
    private final m f;

    @Nullable
    private final int[] g;

    public FakeSearchLaunchController(@NotNull m r2, @Nullable int[] r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2, r3, DFM.SEARCH);
        this.f = r2;
        this.g = r3;
    }

    @Override // com.yy.appbase.aab.DMFLaunchController
    public void tO(@NotNull DFMInfo r2, @Nullable Message r3) {
        Intrinsics.checkNotNullParameter(r2, "dfmInfo");
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.Z;
        r4.obj = new FakeSearchLaunchController$handleMessageOnNotInstalled$1(r3);
        v.r().v(r4);
    }
}
