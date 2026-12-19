package com.duowan.hiyo.dress.innner.business.page.guide;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public final class b implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Nullable
    private final Function1<Integer, Unit> d;

    @NotNull
    private final String f;

    @Nullable
    private DressSaveGuideView g;
    private boolean h;

    public static final class a implements c {
        final /* synthetic */ b a;
        final /* synthetic */ Dialog b;

        a(b r1, Dialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.dress.innner.business.page.guide.c
        public void b() {
            b.b(this.a, true);
            this.b.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable String r2, @NotNull String r3, @NotNull String r4, @Nullable Function1<? super Integer, Unit> r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "mGid");
        Intrinsics.checkNotNullParameter(r4, "mSaveSource");
        Intrinsics.checkNotNullParameter(r6, "showSource");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
    }

    public static /* synthetic */ void a(b r0, DialogInterface r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ void b(b r0, boolean r1) {
        r0.h = r1;
    }

    private static final void d(b r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function1<Integer, Unit> r4 = r2.d;
        if (r4 == null) goto L5;
        r4.invoke(0);
    L5:
        r2.g = null;
        if (r2.h == true) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_guide_room_close_click").p("room_id", r2.a).p("game_id", r2.b).p("click_suorce", r2.f));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void c(@NotNull List<RoomTabItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        DressSaveGuideView r0 = this.g;
        if (r0 == null) goto L6;
        r0.h0(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.h;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r10) {
        Intrinsics.checkNotNullParameter(r10, "dialog");
        Window r0 = r10.getWindow();
        r10.setCancelable(true);
        r10.setCanceledOnTouchOutside(true);
        r10.setOnDismissListener(new com.duowan.hiyo.dress.innner.business.page.guide.a(this));
        if (r0 != null) goto L5;
        return;
    L5:
        Context r3 = r10.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "dialog.context");
        DressSaveGuideView r1 = new DressSaveGuideView(r3, this.a, this.b, new a(this, r10), this.c, this.f);
        this.g = r1;
        r0.setContentView(r1);
        WindowManager.LayoutParams r11 = r0.getAttributes();
        r11.width = -1;
        r11.height = -2;
        r0.setGravity(80);
        r0.setAttributes(r11);
        r0.setWindowAnimations(R.style.DialogAnimation);
    }
}
