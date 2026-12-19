package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class RecUserView extends YYConstraintLayout {

    @NotNull
    private final f d;

    @Nullable
    private Function2<? super String, ? super Map<String, String>, Unit> f;

    @Nullable
    private RecyclerView g;

    @NotNull
    private final j h;

    @Nullable
    private GameInfo i;
    private BottomSheetBehavior<View> j;
    private boolean k;

    @NotNull
    private final Runnable l;

    public static final class a implements View.OnTouchListener {
        final /* synthetic */ RecUserView a;

        a(RecUserView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r1, @Nullable MotionEvent r2) {
            if (r2 == null) goto L4;
            Integer r3 = Integer.valueOf(r2.getAction());
        L5:
            if (r3 != null) goto L8;
            return false;
        L8:
            if (r3.intValue() != 0) goto L12;
            RecUserView.u3(this.a, true);
            this.a.w3();
            return false;
        L12:
            return false;
        L4:
            r3 = null;
            goto L5
        }
    }

    public static final class b implements View.OnTouchListener {
        final /* synthetic */ RecUserView a;

        b(RecUserView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r1, @Nullable MotionEvent r2) {
            if (r2 == null) goto L4;
            Integer r3 = Integer.valueOf(r2.getAction());
        L5:
            if (r3 != null) goto L8;
            return false;
        L8:
            if (r3.intValue() != 0) goto L12;
            RecUserView.u3(this.a, true);
            this.a.w3();
            return false;
        L12:
            return false;
        L4:
            r3 = null;
            goto L5
        }
    }

    public static final class c extends RecyclerView.l {
        private final int a;
        final /* synthetic */ RecUserView b;

        c(RecUserView r1) {
            this.b = r1;
            this.a = w0.d(10.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L5;
        L4:
            int r7 = this.a;
            r2.set(r7, r7, r7, 0);
            return;
        L5:
            List<?> r8 = RecUserView.s3(this.b).s();
            Intrinsics.checkNotNullExpressionValue(r8, "mAdapter.items");
            if (r6 != r.o(r8)) goto L4;
            int r9 = this.a;
            r2.set(r9, r9, r9, r9);
        }
    }

    public static final class d extends BottomSheetBehavior.BottomSheetCallback {
        final /* synthetic */ RecUserView a;

        d(RecUserView r1) {
            this.a = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NotNull View r1, float r2) {
            Intrinsics.checkNotNullParameter(r1, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NotNull View r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "bottomSheet");
            if (r4 != 4) goto L12;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "pk_challenge_window_pk_put_away_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
            GameInfo r6 = RecUserView.r3(this.a);
            if (r6 == null) goto L7;
            String r7 = r6.gid;
        L8:
            if (r7 != null) goto L10;
            r7 = "";
        L10:
            i.O(r5.p("gid", r7));
            return;
        L7:
            r7 = null;
            goto L8
        }
    }

    public static final class e implements Runnable {
        final /* synthetic */ RecUserView a;

        e(RecUserView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.v3();
        }
    }

    @JvmOverloads
    public RecUserView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RecUserView(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        f r8 = new f();
        this.d = r8;
        this.h = k.b(RecUserView$pkIdList$2.INSTANCE);
        this.l = new e(this);
        View.inflate(r5, getLayoutId(), this);
        this.g = (RecyclerView) findViewById(R.id.rv_list);
        CoordinatorLayout r9 = (CoordinatorLayout) findViewById(R.id.coordLy);
        if (r9 == null) goto L5;
        r9.setOnTouchListener(new a(this));
    L5:
        RecyclerView r10 = this.g;
        if (r10 == null) goto L8;
        r10.setOnTouchListener(new b(this));
    L8:
        LinearLayoutManager r11 = new LinearLayoutManager(r5);
        r11.setOrientation(1);
        RecyclerView r12 = this.g;
        if (r12 == null) goto L12;
        r12.setLayoutManager(r11);
    L12:
        RecyclerView r13 = this.g;
        if (r13 == null) goto L15;
        r13.addItemDecoration(new c(this));
    L15:
        r8.w(com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a.class, com.yy.game.gamemodule.pkgame.gameresult.ui.rec.e.j.a(new AnonymousClass4(this), new AnonymousClass5(this), AnonymousClass6.INSTANCE, new AnonymousClass7(this)));
        RecyclerView r14 = this.g;
        if (r14 == null) goto L19;
        r14.setAdapter(r8);
    L19:
        BottomSheetBehavior<View> r15 = BottomSheetBehavior.from(findViewById(R.id.sheet_container));
        Intrinsics.checkNotNullExpressionValue(r15, "from(sheetView)");
        this.j = r15;
        BottomSheetBehavior<View> r16 = null;
        if (r15 != null) goto L22;
        Intrinsics.x("bottomSheetBehavior");
        r15 = null;
    L22:
        r15.setState(3);
        BottomSheetBehavior<View> r17 = this.j;
        if (r17 != null) goto L25;
        Intrinsics.x("bottomSheetBehavior");
    L26:
        r16.addBottomSheetCallback(new d(this));
        return;
    L25:
        r16 = r17;
        goto L26
    }

    public /* synthetic */ RecUserView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final List<String> getPkIdList() {
        return (List) this.h.getValue();
    }

    public static final /* synthetic */ GameInfo r3(RecUserView r0) {
        return r0.i;
    }

    public static final /* synthetic */ f s3(RecUserView r0) {
        return r0.d;
    }

    public static final /* synthetic */ List t3(RecUserView r0) {
        return r0.getPkIdList();
    }

    public static final /* synthetic */ void u3(RecUserView r0, boolean r1) {
        r0.k = r1;
    }

    @NotNull
    public final Runnable getCloseSheetRunnable() {
        return this.l;
    }

    public int getLayoutId() {
        return R.layout.layout_pk_game_rec_user_normal;
    }

    @Nullable
    public final Function2<String, Map<String, String>, Unit> getReportListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setReportListener(@Nullable Function2<? super String, ? super Map<String, String>, Unit> r1) {
        this.f = r1;
    }

    public final void v3() {
        BottomSheetBehavior<View> r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("bottomSheetBehavior");
        r0 = null;
    L5:
        r0.setState(4);
    }

    public final void w3() {
        u.Z(this.l);
    }
}
