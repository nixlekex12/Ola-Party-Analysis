package com.yy.appbase.aab;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.DFMInfo;
import com.yy.hiyo.aab.IDFMService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class DMFLaunchController extends l {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;

    @Nullable
    private final int[] b;

    @NotNull
    private final DFM c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public DMFLaunchController(@NotNull m r2, @Nullable int[] r3, @NotNull DFM r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r4, "dfm");
        super(r2);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 == null) goto L9;
        DFMInfo r0 = ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).Yl(this.c);
        com.yy.base.logger.m.l("DMFLaunchController", "handleMessage: " + r0.isComplete(), new Object[0]);
        if (r0.isComplete() == false) goto L7;
        com.yy.base.logger.m.d("DMFLaunchController", "为啥没有移除，还能接收到信息: " + r0.isComplete(), new Object[0]);
        return;
    L7:
        tO(r0, r6);
        return;
    }

    public void tO(@NotNull DFMInfo r4, @Nullable Message r5) {
        Intrinsics.checkNotNullParameter(r4, "dfmInfo");
        ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).Lt(r4.getDfm(), new DMFLaunchController$handleMessageOnNotInstalled$1(r4, r5));
    }
}
