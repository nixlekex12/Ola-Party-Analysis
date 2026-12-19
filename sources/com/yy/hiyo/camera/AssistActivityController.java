package com.yy.hiyo.camera;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.hiyo.camera.growth.SchemeLeadChannelExperiment;
import java.util.Set;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class AssistActivityController {

    @NotNull
    public static final AssistActivityController a = null;

    @NotNull
    private static final j b = null;

    @Nullable
    private static SchemeLeadChannelExperiment.SchemeLeadChannelExperimentCreator c;

    static {
        a = new AssistActivityController();
        b = k.b(AssistActivityController$mAssistActivitySet$2.INSTANCE);
    }

    private AssistActivityController() {
    }

    private final Set<FragmentActivity> a() {
        return (Set) b.getValue();
    }

    public static /* synthetic */ void f(AssistActivityController r0, int r1, Object r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.e(r1, r2);
    }

    public final void b(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        a().add(r2);
        if (c != null) goto L6;
        c = new SchemeLeadChannelExperiment.SchemeLeadChannelExperimentCreator();
        return;
    }

    public final void c(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        a().remove(r2);
        if (a().isEmpty() == false) goto L6;
        c = null;
        return;
    }

    public final void d(int r3, @Nullable Object r4) {
        SchemeLeadChannelExperiment.SchemeLeadChannelExperimentCreator r0 = c;
        if (r0 == null) goto L5;
        AbsExperiment r1 = r0.r();
    L6:
        if (r1 == null) goto L9;
        Message r2 = Message.obtain();
        r2.what = r3;
        r2.obj = r4;
        Intrinsics.checkNotNullExpressionValue(r2, "obtain().apply {\n       …his.obj = param\n        }");
        r1.E(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void e(int r3, @Nullable Object r4) {
        SchemeLeadChannelExperiment.SchemeLeadChannelExperimentCreator r0 = c;
        if (r0 == null) goto L5;
        AbsExperiment r1 = r0.r();
    L6:
        if (r1 == null) goto L9;
        Message r2 = Message.obtain();
        r2.what = r3;
        r2.obj = r4;
        Intrinsics.checkNotNullExpressionValue(r2, "obtain().apply {\n       …his.obj = param\n        }");
        r1.F(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
