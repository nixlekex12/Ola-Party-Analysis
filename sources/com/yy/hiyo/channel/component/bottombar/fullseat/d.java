package com.yy.hiyo.channel.component.bottombar.fullseat;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import biz.SourceEntry;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import net.ihago.room.api.rrec.QuickMatchOne4ClientRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;

    @Nullable
    private View b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private Dialog f;

    @Nullable
    private e g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<QuickMatchOne4ClientRes> {
        final /* synthetic */ d g;

        public static final class a implements EnterParam.d {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onError(int r3, @Nullable String r4) {
                m.l("FullSeatDialog", "quick match error code: " + r3 + ", info: " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onSuccess() {
                m.l("FullSeatDialog", "quick match onSuccess", new Object[0]);
                Dialog r0 = d.d(this.a);
                if (r0 == null) goto L6;
                r0.dismiss();
                return;
            }
        }

        b(d r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((QuickMatchOne4ClientRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("FullSeatDialog", "matchChannel onError reason: " + r3 + ", code: " + r4, new Object[0]);
            ToastUtils.n(g.b, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((QuickMatchOne4ClientRes) r1, r2, r4);
        }

        public void x(@NotNull QuickMatchOne4ClientRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.w(r7, r8, r10);
            m.l("FullSeatDialog", "matchChannel: code=" + r8 + ", msg: " + r10 + ", res: " + com.yy.base.utils.json.a.o(r7), new Object[0]);
            if (r.u(r8) == true) goto L5;
            ToastUtils.n(g.b, r10);
            return;
        L5:
            EnterParam r9 = EnterParam.of(r7.cid).Z(SourceEntry.SE_FULL_SEAT_RAND_MATCH.getValue()).a0(new EntryInfo(FirstEntType.DRESS_SAVE_GUIDE, "5", null, 4, null)).W(new a(this.g)).V();
            Message r11 = Message.obtain();
            r11.what = com.yy.appbase.a.d.f;
            r11.obj = r9;
            v.r().v(r11);
        }
    }

    static {
        i = new a(null);
    }

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
    }

    public static /* synthetic */ void a(d r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(d r0, DialogInterface r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ Dialog d(d r0) {
        return r0.f;
    }

    private static final void e(d r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        e r2 = r0.g;
        if (r2 == null) goto L6;
        r2.close();
        return;
    }

    private final void f() {
        YYTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.channel.component.bottombar.fullseat.b(this));
    L5:
        YYTextView r1 = this.d;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new c(this));
        return;
    }

    private static final void g(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h = true;
        Dialog r2 = r0.f;
        if (r2 == null) goto L5;
        r2.dismiss();
    L5:
        e r3 = r0.g;
        if (r3 == null) goto L8;
        r3.a();
    L8:
        r0.j(r0.a);
    }

    private static final void h(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h = true;
        Dialog r2 = r0.f;
        if (r2 == null) goto L5;
        r2.dismiss();
    L5:
        e r3 = r0.g;
        if (r3 == null) goto L9;
        r3.cancel();
        return;
    }

    private final void i() {
        View r0 = this.b;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.okBtn);
    L6:
        this.c = r2;
        View r3 = this.b;
        if (r3 == null) goto L9;
        r1 = (YYTextView) r3.findViewById(R.id.cancelBtn);
    L9:
        this.d = r1;
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void j(String r3) {
        QuickMatchOne4ClientReq r4 = new QuickMatchOne4ClientReq.Builder().match_gid("pub_3d").sex("").source_entry(Integer.valueOf(SourceEntry.SE_QUICK_JOIN.getValue())).gangup_filters(new LinkedHashMap()).build();
        r.o().M(r4, new b(this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.L1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.f = r4;
        if (r4 == null) goto L5;
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_full_seat_dialog, null);
        this.b = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        i();
        f();
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
    L5:
        Dialog r5 = this.f;
        if (r5 == null) goto L9;
        r5.setOnDismissListener(new com.yy.hiyo.channel.component.bottombar.fullseat.a(this));
        return;
    }

    public final void k(@Nullable e r1) {
        this.g = r1;
    }
}
