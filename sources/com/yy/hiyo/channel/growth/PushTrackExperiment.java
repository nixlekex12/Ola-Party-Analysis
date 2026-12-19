package com.yy.hiyo.channel.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.d;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.home.PageType;
import com.yy.base.logger.m;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PushTrackExperiment extends AbsExperiment {

    @NotNull
    public static final a n = null;
    private boolean l;

    @Nullable
    private String m;

    @GrowthExperimentCreator
    public static final class PushTrackExperimentCreator extends d {
        public PushTrackExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new PushTrackExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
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
        n = new a(null);
    }

    public PushTrackExperiment() {
        m("PushTrackExperiment");
    }

    private final void S(boolean r2) {
        if (this.l == true) goto L5;
        this.l = r2;
        return;
    L5:
        if (r2 == true) goto L9;
        T();
        return;
    }

    private final void T() {
        this.m = null;
        Q();
        K();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        if (r5.what != l.I) goto L15;
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L13;
        String r7 = (String) r6;
        if (h.P(r7, "718", false, 2, null) == false) goto L9;
    L12:
        this.m = "143";
        L();
        S(x());
        return;
    L9:
        if (h.P(r7, "720", false, 2, null) == true) goto L12;
        if (h.P(r7, "740", false, 2, null) == true) goto L12;
        return;
    L13:
        m.w("PushTrackExperiment", "enter no pushId", new Object[0]);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != l.f877J) goto L6;
        String r3 = this.m;
        T();
        return r3;
    L6:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        this.l = false;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        S(x());
    }
}
