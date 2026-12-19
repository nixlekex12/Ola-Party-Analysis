package com.yy.hiyo.gamelist.home.roogamematch;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import android.view.View;
import android.widget.RadioGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.roogamematch.bean.SexOption;
import com.yy.weight.rangebar.RangeSeekBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FilterDialog extends BottomSheetDialog {
    static final /* synthetic */ kotlin.reflect.l<Object>[] f = null;

    @NotNull
    private final com.yy.appbase.util.w a;

    @NotNull
    private final List<Pair<GameInfo, View>> b;

    @Nullable
    private Function1<? super com.yy.hiyo.gamelist.home.roogamematch.bean.b, Unit> c;

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.a d;

    public static final class a implements RangeSeekBar.a {
        final /* synthetic */ RangeSeekBar a;
        final /* synthetic */ FilterDialog b;

        a(RangeSeekBar r1, FilterDialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void a(@Nullable RangeSeekBar r1) {
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void b(@Nullable RangeSeekBar r1) {
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void c(@Nullable RangeSeekBar r4, int r5, int r6, boolean r7) {
            if (r7 == true) goto L11;
        L7:
            FilterDialog.j(this.b, r5 + 15, r6 + 15);
            return;
        L11:
            Object r8 = this.a.getContext().getSystemService("vibrator");     // Catch: Exception -> L9
            Intrinsics.f(r8, "null cannot be cast to non-null type android.os.Vibrator");     // Catch: Exception -> L9
            Vibrator r9 = (Vibrator) r8;     // Catch: Exception -> L9
            if (Build.VERSION.SDK_INT < 26) goto L6;
            b0.a(r9, a0.a(5, -1));     // Catch: Exception -> L9
        L10:
            goto L7
        L6:
            r9.vibrate(5);     // Catch: Exception -> L9
            goto L10
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ FilterDialog a;

        b(FilterDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            FilterDialog.i(this.a).l.setChecked(true);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SexOption.values().length];
            r0[SexOption.ALL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SexOption.MALE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SexOption.FEMALE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        f = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(FilterDialog.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
    }

    public FilterDialog(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        this.a = new com.yy.appbase.util.w(com.yy.hiyo.game.service.i.class);
        com.yy.hiyo.gamelist.databinding.a r9 = com.yy.hiyo.gamelist.databinding.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(layoutInflater)");
        this.d = r9;
        setContentView(r9.b());
        View r10 = findViewById(R.id.design_bottom_sheet);
        if (r10 == null) goto L5;
        BottomSheetBehavior r11 = BottomSheetBehavior.from(r10);
        Intrinsics.checkNotNullExpressionValue(r11, "from(bottomSheet)");
        r11.setState(3);
        r11.setSkipCollapsed(true);
        r11.setPeekHeight(0);
    L5:
        com.yy.hiyo.game.service.i r12 = l();
        if (r12 == null) goto L21;
        List<GameInfo> r13 = r12.getVoiceRoomGameInfoList();
        if (r13 == null) goto L21;
        Collection r2 = new ArrayList();
        Iterator<T> r14 = r13.iterator();
    L11:
        if (r14.hasNext() == false) goto L22;
        Object r3 = r14.next();
        GameInfo r4 = (GameInfo) r3;
        if (Intrinsics.c(r4.gid, "radio") == false) goto L15;
    L18:
        boolean r5 = true;
    L19:
        if (r5 == true) goto L11;
        r2.add(r3);
        goto L11
    L15:
        if (Intrinsics.c(r4.gid, "chat") == true) goto L18;
        r5 = false;
    L22:
        this.d.g.removeAllViews();
        List r15 = kotlin.collections.r.e0(r2);
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r15, 10));
        Iterator r16 = r15.iterator();
    L24:
        if (r16.hasNext() == false) goto L26;
        GameInfo r1 = (GameInfo) r16.next();
        View r6 = View.inflate(getContext(), R.layout.item_dialog_room_game_filter, null);
        View r7 = r6.findViewById(R.id.gameCover);
        Intrinsics.checkNotNullExpressionValue(r7, "gameInfoItemView.findViewById(R.id.gameCover)");
        View r17 = r6.findViewById(R.id.gameName);
        Intrinsics.checkNotNullExpressionValue(r17, "gameInfoItemView.findViewById(R.id.gameName)");
        com.yy.base.imageloader.g.Q((RoundedImageView) r7, r1.getIconUrl());
        ((YYTextView) r17).setText(r1.getGname());
        this.d.g.addView(r6);
        r0.add(new Pair(r1, r6));
        goto L24
    L26:
        this.b = r0;
        Iterator r18 = r0.iterator();
    L28:
        if (r18.hasNext() == false) goto L30;
        ((View) ((Pair) r18.next()).component2()).setOnClickListener(new com.yy.hiyo.gamelist.home.roogamematch.a(this));
        goto L28
    L30:
        this.d.f.setOnClickListener(new com.yy.hiyo.gamelist.home.roogamematch.b(this));
        RangeSeekBar r19 = this.d.c;
        r19.setMax(25);
        r19.setOnRangeSeekBarChangeListener(new a(r19, this));
        m(r19.getProgressStart() + 15, r19.getProgressEnd() + 15);
        this.d.d.setOnClickListener(new com.yy.hiyo.gamelist.home.roogamematch.c(this));
        k();
        this.d.m.setOnClickListener(new d(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_show"));
        return;
    L21:
        r2 = kotlin.collections.r.m();
        goto L22
    }

    public static /* synthetic */ void a(FilterDialog r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(FilterDialog r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(FilterDialog r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void d(FilterDialog r0, View r1) {
        g(r0, r1);
    }

    private static final void e(FilterDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d.l.isChecked() == true) goto L8;
        Activity r3 = r1.getOwnerActivity();
        if (r3 != null) goto L7;
        return;
    L7:
        com.yy.appbase.permission.helper.e.H(r3, new b(r1), true);
        return;
    L8:
        r1.d.l.setChecked(false);
    }

    private static final void f(FilterDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.isSelected() == false) goto L5;
        r2.setSelected(false);
        r1.d.f.setChecked(false);
    L6:
        r1.k();
        return;
    L5:
        r2.setSelected(true);
        goto L6
    }

    private static final void g(FilterDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        boolean r4 = r2.d.f.isChecked();
        Iterator<Pair<GameInfo, View>> r0 = r2.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().component2().setSelected(r4);
        goto L4
    L6:
        r2.k();
    }

    private static final void h(FilterDialog r17, View r18) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        Function1<? super com.yy.hiyo.gamelist.home.roogamematch.bean.b, Unit> r1 = r17.c;
        if (r1 != null) goto L5;
    L59:
        r17.dismiss();
        return;
    L5:
        if (r17.d.f.isChecked() == false) goto L7;
        com.yy.hiyo.gamelist.home.roogamematch.bean.a r2 = com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a;
    L18:
        com.yy.appbase.util.p r3 = new com.yy.appbase.util.p(Integer.valueOf(r17.d.c.getProgressStart() + 15), Integer.valueOf(r17.d.c.getProgressEnd() + 15));
        int r4 = r17.d.j.getCheckedRadioButtonId();
        if (r4 != R.id.genderAll) goto L22;
    L20:
        SexOption r5 = SexOption.ALL;
    L27:
        boolean r6 = r17.d.l.isChecked();
        r1.invoke(new com.yy.hiyo.gamelist.home.roogamematch.bean.b(r2, r3, r5, r6));
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_confirm_click").p("agestart", String.valueOf(r3.c())).p("ageend", String.valueOf(r3.d()));
        int r8 = c.a[r5.ordinal()];
        String r9 = "2";
        if (r8 != 1) goto L30;
        String r10 = "1";
    L38:
        com.yy.yylite.commonbase.hiido.a r11 = r7.p("sex", r10);
        if (r6 == false) goto L41;
        String r12 = "1";
    L42:
        com.yy.yylite.commonbase.hiido.a r13 = r11.p("nearby", r12);
        com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a r14 = com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a;
        if (Intrinsics.c(r2, r14) == false) goto L47;
        Iterable r15 = r17.b;
        CharSequence r16 = null;
        CharSequence r19 = null;
        int r110 = 0;
        CharSequence r111 = null;
        FilterDialog$6$1$1 r112 = FilterDialog$6$1$1.INSTANCE;
        int r113 = 30;
    L49:
        com.yy.yylite.commonbase.hiido.a r20 = r13.p("gameid", kotlin.collections.r.r0(r15, ",", r16, r19, r110, r111, r112, r113, null));
        if (Intrinsics.c(r2, r14) == false) goto L53;
        r9 = "1";
    L54:
        com.yy.yylite.commonbase.hiido.i.O(r20.p("all", r9));
        goto L59
    L53:
        if ((r2 instanceof com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) == true) goto L54;
        throw new NoWhenBranchMatchedException();
    L47:
        if ((r2 instanceof com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) == false) goto L58;
        r15 = ((com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) r2).a();
        r16 = null;
        r19 = null;
        r110 = 0;
        r111 = null;
        r112 = null;
        r113 = 62;
        goto L49
    L58:
        throw new NoWhenBranchMatchedException();
    L41:
        r12 = "2";
        goto L42
    L30:
        if (r8 != 2) goto L32;
        r10 = "2";
        goto L38
    L32:
        if (r8 != 3) goto L35;
        r10 = "3";
        goto L38
    L35:
        throw new NoWhenBranchMatchedException();
    L22:
        if (r4 != R.id.genderMale) goto L25;
        r5 = SexOption.MALE;
        goto L27
    L25:
        if (r4 != R.id.genderFemale) goto L20;
        r5 = SexOption.FEMALE;
        goto L27
    L7:
        List<Pair<GameInfo, View>> r21 = r17.b;
        ArrayList r22 = new ArrayList();
        Iterator<T> r23 = r21.iterator();
    L9:
        if (r23.hasNext() == false) goto L13;
        Object r24 = r23.next();
        if (((View) ((Pair) r24).getSecond()).isSelected() == false) goto L9;
        r22.add(r24);
        goto L9
    L13:
        ArrayList r25 = new ArrayList(kotlin.collections.r.w(r22, 10));
        Iterator r26 = r22.iterator();
    L15:
        if (r26.hasNext() == false) goto L17;
        r25.add(((GameInfo) ((Pair) r26.next()).getFirst()).gid);
        goto L15
    L17:
        r2 = new com.yy.hiyo.gamelist.home.roogamematch.bean.a.b(r25);
        goto L18
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.databinding.a i(FilterDialog r0) {
        return r0.d;
    }

    public static final /* synthetic */ void j(FilterDialog r0, int r1, int r2) {
        r0.m(r1, r2);
    }

    private final void k() {
        Iterator<Pair<GameInfo, View>> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().getSecond().isSelected() == true) goto L4;
        boolean r1 = false;
    L9:
        this.d.f.setChecked(r1);
        return;
    L8:
        r1 = true;
        goto L9
    }

    private final com.yy.hiyo.game.service.i l() {
        return (com.yy.hiyo.game.service.i) this.a.a(this, f[0]);
    }

    private final void m(int r3, int r4) {
        if (r4 != 40) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append('-');
        r1.append(r4);
        r1.append('+');
    L6:
        String r5 = r1.toString();
        this.d.b.setText(r5);
        return;
    L5:
        r1 = new StringBuilder();
        r1.append(r3);
        r1.append('-');
        r1.append(r4);
        goto L6
    }

    public final void n(@Nullable Function1<? super com.yy.hiyo.gamelist.home.roogamematch.bean.b, Unit> r1) {
        this.c = r1;
    }

    public final void o(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        if (this.b.isEmpty() == false) goto L5;
        this.d.f.setChecked(true);
        this.d.f.setClickable(false);
    L27:
        SexOption r0 = r7.c();
        int r1 = c.a[r0.ordinal()];
        if (r1 != 1) goto L30;
        RadioGroup r2 = this.d.j;
        int r3 = R.id.genderAll;
    L37:
        r2.check(r3);
    L38:
        com.yy.appbase.util.p r4 = new com.yy.appbase.util.p(15, 40);
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L41
        Object r6 = Result.m826constructorimpl(r4.e(r7.a()));     // Catch: Throwable -> L41
    L43:
        Object r8 = r4;
        if (Result.m829exceptionOrNullimpl(r6) != null) goto L46;
        r8 = r6;
    L46:
        com.yy.appbase.util.p r9 = (com.yy.appbase.util.p) r8;
        this.d.c.u(((Number) r9.c()).intValue() - 15, ((Number) r9.d()).intValue() - 15);
        this.d.l.setChecked(r7.d());
        return;
    L41:
        th = move-exception;
        Result.a r10 = Result.Companion;
        r6 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L43
    L30:
        if (r1 != 2) goto L32;
        r2 = this.d.j;
        r3 = R.id.genderMale;
        goto L37
    L32:
        if (r1 != 3) goto L38;
        r2 = this.d.j;
        r3 = R.id.genderFemale;
        goto L37
    L5:
        this.d.f.setClickable(true);
        com.yy.hiyo.gamelist.home.roogamematch.bean.a r11 = r7.b();
        if (Intrinsics.c(r11, com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a) == false) goto L12;
        this.d.f.setChecked(true);
        Iterator<Pair<GameInfo, View>> r12 = this.b.iterator();
    L9:
        if (r12.hasNext() == false) goto L26;
        r12.next().component2().setSelected(true);
    L26:
        k();
        goto L27
    L12:
        if ((r11 instanceof com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) == false) goto L26;
        this.d.f.setChecked(false);
        Iterator<Pair<GameInfo, View>> r13 = this.b.iterator();
    L15:
        if (r13.hasNext() == false) goto L17;
        r13.next().component2().setSelected(false);
        goto L15
    L17:
        Iterator<String> r14 = ((com.yy.hiyo.gamelist.home.roogamematch.bean.a.b) r7.b()).a().iterator();
    L19:
        if (r14.hasNext() == false) goto L26;
        String r15 = r14.next();
        Iterator<Pair<GameInfo, View>> r16 = this.b.iterator();
    L22:
        if (r16.hasNext() == false) goto L19;
        Pair<GameInfo, View> r17 = r16.next();
        GameInfo r18 = r17.component1();
        View r19 = r17.component2();
        if (Intrinsics.c(r18.gid, r15) == false) goto L22;
        r19.setSelected(true);
        goto L19
    }
}
