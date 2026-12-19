package com.yy.hiyo.gamelist.home.adapter.item.single;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.adapter.item.e;
import com.yy.hiyo.gamelist.home.statistics.h;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class c extends BaseGameHolder<SingleItemData> implements View.OnClickListener {
    private static final String w = null;
    private YYImageView q;
    private e r;
    private SingleItemData s;
    private YYTextView t;
    private NewGameDownloadingLayout u;
    private Function1<GameDownloadInfo.DownloadState, Unit> v;

    class a implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public Unit a(GameDownloadInfo.DownloadState r4) {
            int r5 = b.a[r4.ordinal()];
            if (r5 != 1) goto L5;
        L11:
            c.X(this.a).setVisibility(0);
            c.Y(this.a).setVisibility(8);
            return null;
        L5:
            if (r5 == 2) goto L11;
            if (r5 == 3) goto L11;
            if (r5 == 4) goto L11;
            c.Y(this.a).setVisibility(0);
            c.X(this.a).setVisibility(8);
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            return a(r1);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            a = r0;
            r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[GameDownloadInfo.DownloadState.wait_in_line.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[GameDownloadInfo.DownloadState.download_start.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        w = x1.s(50);
    }

    public c(View r4, e r5) {
        super(r4, w0.d(48.0f));
        this.v = new a(this);
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        r0.width = k.d();
        this.r = r5;
        this.q = (YYImageView) r4.findViewById(R.id.btn_player);
        this.t = (YYTextView) r4.findViewById(R.id.playBtn);
        this.u = (NewGameDownloadingLayout) r4.findViewById(R.id.layoutGameDownloading);
        this.t.setOnClickListener(this);
        View r6 = r4.findViewById(R.id.icon_card_bg);
        ViewGroup.LayoutParams r1 = r6.getLayoutParams();
        if ((r1 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ((ConstraintLayout.LayoutParams) r1).setMarginStart(f.r);
        r6.setLayoutParams(r1);
    L5:
        d.c(r4);
    }

    static /* synthetic */ NewGameDownloadingLayout X(c r0) {
        return r0.u;
    }

    static /* synthetic */ YYTextView Y(c r0) {
        return r0.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean Z() {
        if (w() != 0) goto L5;
        return false;
    L5:
        if (((SingleItemData) w()).dataType == 1) goto L7;
        return false;
    L7:
        if (((SingleItemData) w()).type != 2) goto L9;
    L10:
        return true;
    L9:
        if (((SingleItemData) w()).type == 3) goto L10;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d0() {
        if (w() != 0) goto L5;
        return;
    L5:
        if (this.r != null) goto L7;
        return;
    L7:
        if (((SingleItemData) w()).dataType == 1) goto L9;
        return;
    L9:
        if (((SingleItemData) w()).reserved == true) goto L15;
        this.r.d(this.s);
        return;
    }

    private void e0() {
        SingleItemData r0 = this.s;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.dataType;
        if (r1 != 1) goto L13;
        if (r0.reserved == false) goto L10;
        this.t.setText(x0.k(R.string.short_tips_reserved));
        YYTextView r2 = this.t;
        int r3 = R.drawable.bg_clolor_cccccc_3dp;
    L11:
        r2.setBackgroundResource(r3);
    L16:
        if (Z() == false) goto L18;
        YYImageView r4 = this.q;
        int r5 = 0;
    L19:
        r4.setVisibility(r5);
        return;
    L18:
        r4 = this.q;
        r5 = 8;
        goto L19
    L10:
        this.t.setText(x0.k(R.string.short_tips_reservation));
        r2 = this.t;
        r3 = R.drawable.bg_clolor_ffb500_3dp;
        goto L11
    L13:
        if (r1 != 2) goto L16;
        this.t.setText(x0.k(R.string.short_tips_btn_play));
        goto L16
    }

    private void f0(int r1) {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        b0((SingleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        c0((SingleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    protected /* bridge */ /* synthetic */ void P(@NotNull RoundImageView r1, @NotNull AGameItemData r2) {
        a0(r1, (SingleItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        b0((SingleItemData) r1);
    }

    protected void a0(@NotNull RoundImageView r2, @NotNull SingleItemData r3) {
        g.Q(r2, r3.squareCover + w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b0(SingleItemData r2) {
        super.Q(r2);
        this.s = (SingleItemData) w();
        e0();
        f0(this.s.dataType);
        this.u.setData(r2);
        this.u.setMDownloadStateChangeListener(this.v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void c0(SingleItemData r1) {
        super.D(r1);
        this.s = (SingleItemData) w();
        e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.yy.hiyo.gamelist.base.bean.d, com.yy.hiyo.gamelist.home.adapter.item.AItemData] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (this.s != null) goto L5;
        return;
    L5:
        int r4 = r3.getId();
        if (r4 != R.id.playBtn) goto L12;
        SingleItemData r5 = this.s;
        if (r5.dataType != 1) goto L10;
        d0();
        h.f.x(w());
        return;
    L10:
        C(r5);
        return;
    L12:
        if (r4 != R.id.container) goto L23;
        r5 = this.s;
        if (r5.dataType != 1) goto L10;
        if (Z() == true) goto L18;
        return;
    L18:
        if (this.r == null) goto L25;
        h.f.G(((SingleItemData) w()).contentId);
        this.r.c(this.s);
        return;
    L25:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected boolean x() {
        SingleItemData r0 = this.s;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.dataType != 1) goto L7;
        return true;
    }
}
