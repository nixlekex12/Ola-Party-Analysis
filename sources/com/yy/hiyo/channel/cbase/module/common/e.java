package com.yy.hiyo.channel.cbase.module.common;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.biz.SwitchAVModeReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static SwitchAVModeReq.AVMode b;

    public static final class a implements h0 {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ Function0<Unit> b;

        a(Function0<Unit> r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.invoke();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.channel.cbase.utils.preference.a.b = true;
            this.b.invoke();
        }
    }

    static {
        a = new e();
        b = SwitchAVModeReq.AVMode.AVMode_Audio;
    }

    private e() {
    }

    @NotNull
    public final SwitchAVModeReq.AVMode a() {
        return b;
    }

    public final void b(@NotNull SwitchAVModeReq.AVMode r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }

    public final void c(@NotNull Context r3, @NotNull Function0<Unit> r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "okAction");
        Intrinsics.checkNotNullParameter(r5, "cancelAction");
        new h(r3).x(new f0.e().e(x0.k(R.string.ktv_video_mobile_network_tip)).f(x0.k(R.string.dialog_btn_yes)).h(x0.k(R.string.dialog_btn_no)).c(true).d(new a(r5, r4)).a());
    }
}
