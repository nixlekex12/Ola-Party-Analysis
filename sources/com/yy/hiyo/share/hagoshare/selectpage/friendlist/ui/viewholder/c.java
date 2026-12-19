package com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.share.databinding.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.a<com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final d b;

    @NotNull
    private final Function2<Integer, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, Unit> c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder.c$a$a, reason: collision with other inner class name */
        public static final class C2332a extends BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, c> {
            final /* synthetic */ Function2<Integer, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C2332a(Function2<? super Integer, ? super com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, Unit> r1) {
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
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                d r4 = d.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new c(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, c> a(@NotNull Function2<? super Integer, ? super com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "shareClickListener");
            return new C2332a(r2);
        }
    }

    static {
        d = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull d r2, @NotNull Function2<? super Integer, ? super com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "shareClickListener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.c.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void v(c r0, View r1) {
        w(r0, r1);
    }

    private static final void w(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Integer r3 = Integer.valueOf(r1.getAdapterPosition());
        if (r3.intValue() < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L9;
        r3 = null;
    L9:
        if (r3 == null) goto L15;
        int r4 = r3.intValue();
        com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a r5 = r1.getData();
        if (r5 != null) goto L13;
        return;
    L13:
        r1.c.invoke(Integer.valueOf(r4), r5);
        return;
    L15:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a) r1);
    }

    public void x(@NotNull com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.D(this.b.b, r5.a().avatar, 48, 48, R.drawable.icon_default_photo);
        this.b.d.setText(r5.a().nick);
        YYTextView r0 = this.b.c;
        r0.setEnabled(!r5.b());
        boolean r1 = r5.b();
        boolean r6 = r5.c();
        if (r1 == true) goto L5;
        if (r6 == false) goto L11;
        r0.setText(x0.k(R.string.btn_invite_friend_invitable_capitalize));
        r0.setTextColor(-1);
        int r7 = R.drawable.shape_invite_friend_status_invitable;
    L12:
        r0.setBackgroundResource(r7);
        return;
    L11:
        r0.setText(x0.k(R.string.btn_invite_friend_notifyable_capitalize));
        r0.setTextColor(i.e("#FFC102"));
        r7 = R.drawable.shape_fff9e5_24dp_round;
        goto L12
    L5:
        if (r6 == false) goto L7;
        int r8 = R.string.btn_invite_friend_invited_capitalize;
    L8:
        r0.setText(x0.k(r8));
        r0.setTextColor(-1);
        r0.setBackgroundResource(R.drawable.shape_invite_friend_status_disable);
        return;
    L7:
        r8 = R.string.btn_invite_friend_notified_capitalize;
        goto L8
    }
}
