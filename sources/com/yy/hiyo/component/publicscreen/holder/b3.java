package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetEmojiListMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b3 extends d<GroupGreetEmojiListMsg> {
    private final View r;

    public b3(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.r = r2.findViewById(R.id.mGreetCloseBtn);
    }

    public static /* synthetic */ void e0(b3 r0, int r1, String r2, GroupGreetEmojiListMsg r3, View r4) {
        h0(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void f0(b3 r0, View r1) {
        j0(r0, r1);
    }

    private final void g0(final String r4, YYLinearLayout r5, final GroupGreetEmojiListMsg r6, final int r7) {
        int r0 = com.yy.base.utils.w0.d(60.0f);
        ViewGroup.LayoutParams r1 = new LinearLayout.LayoutParams(r0, r0);
        RecycleImageView r2 = new RecycleImageView(r5.getContext());
        r5.addView(r2, r1);
        com.yy.base.imageloader.g.s0(r2, r4).g(true).d(true).i(com.yy.base.utils.x0.e(R.drawable.icon_default_photo)).q(com.yy.base.utils.x0.e(R.drawable.icon_default_photo)).m();
        r2.setOnClickListener(new a3(this, r7, r4, r6));
    }

    private static final void h0(b3 r1, int r2, String r3, GroupGreetEmojiListMsg r4, View r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$url");
        Intrinsics.checkNotNullParameter(r4, "$msg");
        Message r6 = Message.obtain();
        r6.what = com.yy.hiyo.channel.base.bean.a.M;
        r6.obj = r3;
        Intrinsics.checkNotNullExpressionValue(r6, "with(Message.obtain()) {…       this\n            }");
        com.yy.hiyo.component.publicscreen.callback.e r0 = r1.d;
        if (r0 == null) goto L5;
        r0.b(r6);
    L5:
        Message r7 = Message.obtain();
        r7.what = com.yy.hiyo.channel.base.bean.a.L;
        r7.obj = r4;
        Intrinsics.checkNotNullExpressionValue(r7, "with(Message.obtain()) {…       this\n            }");
        com.yy.hiyo.component.publicscreen.callback.e r8 = r1.d;
        if (r8 == null) goto L8;
        r8.b(r7);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "greet_guide_click").p("greet_guide_id", String.valueOf(r2 + 1)));
    }

    private static final void j0(b3 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.L;
        r3.obj = r1.E();
        Intrinsics.checkNotNullExpressionValue(r3, "with(Message.obtain()) {…       this\n            }");
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((GroupGreetEmojiListMsg) r1, r2);
    }

    public void i0(@Nullable GroupGreetEmojiListMsg r5, int r6) {
        super.A(r5, r6);
        int r7 = 0;
        if (r5 == null) goto L7;
        List<String> r0 = r5.mEmojiList;
        if (r0 == null) goto L7;
        int r1 = r0.size();
    L8:
        YYLinearLayout r2 = (YYLinearLayout) this.itemView.findViewById(R.id.mGreetEmojiLayout);
        if (r1 > 0) goto L11;
    L26:
        this.r.setOnClickListener(new z2(this));
        return;
    L11:
        if (r1 <= 4) goto L13;
        r1 = 4;
    L13:
        Intrinsics.checkNotNullExpressionValue(r2, "llLayout");
        if (r2.getChildCount() == 0) goto L16;
        boolean r3 = true;
    L17:
        if (r3 == false) goto L19;
        r2.removeAllViews();
    L19:
        if (r7 >= r1) goto L26;
        if (r5 == null) goto L22;
        List<String> r4 = r5.mEmojiList;
    L23:
        if (r4 == null) goto L25;
        List<String> r8 = r5.mEmojiList;
        Intrinsics.e(r8);
        String r9 = r8.get(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "newData.mEmojiList!![index]");
        g0(r9, r2, r5, r7);
    L25:
        r7 = r7 + 1;
        goto L19
    L22:
        r4 = null;
        goto L23
    L16:
        r3 = false;
    L7:
        r1 = 0;
        goto L8
    }
}
