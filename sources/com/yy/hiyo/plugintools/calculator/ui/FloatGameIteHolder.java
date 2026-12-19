package com.yy.hiyo.plugintools.calculator.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.weight.image.CircleImageView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.calculator.SpinGame;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FloatGameIteHolder extends BaseItemBinder.ViewHolder<SpinGame> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.calculator.callback.b c;

    @NotNull
    private final j d;
    private final CircleImageView f;
    private final YYImageView g;
    private final YYImageView h;
    private final YYTextView i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.calculator.ui.FloatGameIteHolder$a$a, reason: collision with other inner class name */
        public static final class C2233a extends BaseItemBinder<SpinGame, FloatGameIteHolder> {
            final /* synthetic */ com.yy.hiyo.plugintools.calculator.callback.b b;

            C2233a(com.yy.hiyo.plugintools.calculator.callback.b r1) {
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
            protected FloatGameIteHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_float_game_item_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new FloatGameIteHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<SpinGame, FloatGameIteHolder> a(@NotNull com.yy.hiyo.plugintools.calculator.callback.b r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2233a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public FloatGameIteHolder(@NotNull View r2, @NotNull com.yy.hiyo.plugintools.calculator.callback.b r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = k.b(new FloatGameIteHolder$binder$2(this));
        CircleImageView r4 = (CircleImageView) r2.findViewById(R.id.gameImg);
        this.f = r4;
        this.g = (YYImageView) r2.findViewById(R.id.selectStatus);
        this.h = (YYImageView) r2.findViewById(R.id.selectImg);
        this.i = (YYTextView) r2.findViewById(R.id.nameTv);
        r4.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void s(FloatGameIteHolder r0, View r1) {
        t(r0, r1);
    }

    private static final void t(FloatGameIteHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.plugintools.calculator.callback.b r4 = r2.c;
        SpinGame r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.kd(r0);
        SpinGame r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r2.v(r5);
    }

    private final void v(SpinGame r3) {
        if (this.c.U9(r3) == false) goto L5;
        YYImageView r4 = this.h;
        Intrinsics.checkNotNullExpressionValue(r4, "selectImg");
        com.yy.weight.extensions.k.Y(r4);
        YYImageView r5 = this.g;
        Intrinsics.checkNotNullExpressionValue(r5, "selectStatus");
        com.yy.weight.extensions.k.Y(r5);
        YYTextView r6 = this.i;
        String r0 = "#ffef16";
    L6:
        r6.setTextColor(i.e(r0));
        return;
    L5:
        YYImageView r7 = this.h;
        Intrinsics.checkNotNullExpressionValue(r7, "selectImg");
        com.yy.weight.extensions.k.E(r7);
        YYImageView r8 = this.g;
        Intrinsics.checkNotNullExpressionValue(r8, "selectStatus");
        com.yy.weight.extensions.k.E(r8);
        r6 = this.i;
        r0 = "#ffffff";
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(SpinGame r1) {
        u(r1);
    }

    public void u(@NotNull SpinGame r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        v(r5);
        float r2 = 60;
        com.yy.base.imageloader.g.C(this.f, r5.meta.game_icon, w0.d(r2), w0.d(r2));
        this.i.setText(r5.game_name);
    }
}
