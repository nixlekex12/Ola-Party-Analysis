package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ScheduleTimeVH extends BaseItemBinder.ViewHolder<ScheduleTimeItem> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.j b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final String f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.ScheduleTimeVH$a$a, reason: collision with other inner class name */
        public static final class C1636a extends BaseItemBinder<ScheduleTimeItem, ScheduleTimeVH> {
            final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b b;

            C1636a(com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ScheduleTimeVH q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.channel.plugins.radio.lunmic.databinding.j r4 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.j.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new ScheduleTimeVH(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ScheduleTimeItem, ScheduleTimeVH> a(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1636a(r2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SelectState.values().length];
            r0[SelectState.SELECTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[SelectState.DISABLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        g = new a(null);
    }

    public ScheduleTimeVH(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.databinding.j r2, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        this.d = kotlin.k.b(new ScheduleTimeVH$mBinder$2(this));
        this.f = "ScheduleTimeVH_State";
        this.itemView.setOnClickListener(new e(this));
    }

    public static /* synthetic */ void s(ScheduleTimeVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(ScheduleTimeVH r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b r3 = r1.c;
        ScheduleTimeItem r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final void w(SelectState r3) {
        int r4 = b.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        int r5 = R.color.color_ffc102;
        int r0 = R.color.color_1affc102;
    L9:
        this.b.b.setTextColor(x0.b(r5));
        this.b.b.setBackgroundColor(x0.b(r0));
        return;
    L5:
        if (r4 == 2) goto L7;
        r5 = R.color.color_666666;
        r0 = R.color.color_white;
        goto L9
    L7:
        r5 = R.color.common_color_14_transparent_20;
        r0 = R.color.color_f6f6f6;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(ScheduleTimeItem r1) {
        v(r1);
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = ScheduleTimeItem.class)
    public final void updateScheduleData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        SelectState r3 = (SelectState) r2.o();
        if (r3 == null) goto L6;
        w(r3);
        return;
    }

    public void v(@NotNull ScheduleTimeItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.itemView.setTag(R.id.schedule_time_tag, r3);
        u().b(this.f);
        u().e(this.f, r3);
        this.b.b.setText(r3.getFormatTime());
        w(r3.getState());
    }
}
