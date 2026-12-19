package com.yy.hiyo.channel.plugins.audiopk.invite.ui.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.k;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkUserItem extends com.yy.appbase.ui.adapter.b<com.yy.hiyo.channel.plugins.audiopk.databinding.e, k> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.invite.ui.c c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkUserItem$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements n<LayoutInflater, ViewGroup, Boolean, com.yy.hiyo.channel.plugins.audiopk.databinding.e> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(3, com.yy.hiyo.channel.plugins.audiopk.databinding.e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/channel/plugins/audiopk/databinding/LayoutAudioPkInviteListItemBinding;", 0);
        }

        @NotNull
        public final com.yy.hiyo.channel.plugins.audiopk.databinding.e invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return com.yy.hiyo.channel.plugins.audiopk.databinding.e.c(r2, r3, r4);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.e invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
            return invoke(r1, r2, r3.booleanValue());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkUserItem$a$a, reason: collision with other inner class name */
        public static final class C1541a extends BaseItemBinder<k, PkUserItem> {
            final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.ui.c b;

            C1541a(com.yy.hiyo.channel.plugins.audiopk.invite.ui.c r1) {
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
            protected PkUserItem q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new PkUserItem(r3, r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<k, PkUserItem> a(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.ui.c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1541a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public PkUserItem(@NotNull LayoutInflater r7, @NotNull ViewGroup r8, @NotNull com.yy.hiyo.channel.plugins.audiopk.invite.ui.c r9) {
        Intrinsics.checkNotNullParameter(r7, "inflater");
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r9, "listener");
        super(r7, r8, AnonymousClass1.INSTANCE);
        this.c = r9;
        s().b.setOnClickListener(new j(this));
        com.yy.weight.extensions.k.k(s().d, 0, new AnonymousClass3(this), 1, null);
    }

    public static /* synthetic */ void t(PkUserItem r0, View r1) {
        u(r0, r1);
    }

    private static final void u(PkUserItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k r2 = r0.getData();
        if (r2 == null) goto L6;
        r0.c.Ic(r2);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.ui.c v(PkUserItem r0) {
        return r0.c;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((k) r1);
    }

    public void w(@NotNull k r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        com.yy.base.imageloader.g.Q(s().b, r3.a());
        s().c.setText(r3.b());
    }
}
