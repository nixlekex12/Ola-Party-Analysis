package com.yy.hiyo.growth.notify;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.d;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.growth.notify.processor.WebNotifyProcessor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NotificationShowDialogExperiment extends AbsExperiment {

    @NotNull
    public static final a l = null;

    @GrowthExperimentCreator
    public static final class NotificationShowDialogExperimentCreator extends d {
        public NotificationShowDialogExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new NotificationShowDialogExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public NotificationShowDialogExperiment() {
    }

    private final void S(Integer r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.intValue() != 0) goto L12;
        com.yy.hiyo.growth.notify.dialog.d.b r11 = new WebNotifyProcessor().b(q(), new h5.d0(0, 0, null, null, 15, null), null);
        if (r11 == null) goto L13;
        h r0 = t();
        if (r0 == null) goto L14;
        new com.yy.hiyo.growth.notify.dialog.d().i(r0, r11);
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        S(Integer.valueOf(r2.arg1));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
