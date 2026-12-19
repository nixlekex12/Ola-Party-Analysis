package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetHelloMsg;
import com.yy.hiyo.component.publicscreen.widge.GreetLabelViewGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d3 extends e<GroupGreetHelloMsg> {
    private final YYTextView s;
    private final View t;
    private final GreetLabelViewGroup u;

    public d3(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tvDesc);
        this.t = this.itemView.findViewById(R.id.btnWelcome);
        this.u = (GreetLabelViewGroup) this.itemView.findViewById(R.id.label_layout);
    }

    public static /* synthetic */ void i0(d3 r0, View r1) {
        k0(r0, r1);
    }

    private static final void k0(d3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.K;
        r4.obj = r2.E();
        Intrinsics.checkNotNullExpressionValue(r4, "with(Message.obtain()) {…   this\n                }");
        com.yy.hiyo.component.publicscreen.callback.e r5 = r2.d;
        if (r5 == null) goto L5;
        r5.b(r4);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_user_pop_msg_click"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quick_msg_show"));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        j0((GroupGreetHelloMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    public void j0(@Nullable GroupGreetHelloMsg r5, int r6) {
        super.A(r5, r6);
        YYTextView r7 = this.s;
        if (r5 == null) goto L5;
        String r0 = r5.content;
    L6:
        r7.setText(r0);
        if (r5 != null) goto L9;
    L11:
        boolean r8 = false;
    L12:
        View r1 = this.t;
        Intrinsics.checkNotNullExpressionValue(r1, "mWelcome");
        if ((!r8) == false) goto L18;
        if (r1.getVisibility() == 0) goto L20;
        r1.setVisibility(0);
    L20:
        if (r8 == true) goto L22;
        this.t.setOnClickListener(new c3(this));
    L22:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_user_pop_msg_show"));
        return;
    L18:
        if (r1.getVisibility() == 8) goto L20;
        r1.setVisibility(8);
        goto L20
    L9:
        if (com.yy.appbase.account.b.n() != r5.memberUid) goto L11;
        r8 = true;
        goto L12
    L5:
        r0 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "greet_labels", sourceClass = GroupGreetHelloMsg.class)
    public final void updateLabels(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        List<? extends ProfileLabel> r4 = (List) r3.o();
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        GreetLabelViewGroup r1 = this.u;
        Intrinsics.checkNotNullExpressionValue(r1, "mLabelLayout");
        com.yy.weight.extensions.k.Y(r1);
        this.u.r(r4, this.i);
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }
}
