package com.yy.hiyo.channel.component.invite.online.search.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.OnlineUserInviteStatus;
import com.yy.hiyo.channel.base.bean.z0;
import com.yy.hiyo.channel.component.invite.online.search.d;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class OnlineUserItemHolder extends BaseItemBinder.ViewHolder<z0> {

    @NotNull
    public static final a j = null;
    private final RecycleImageView b;
    private final YYTextView c;
    private final YYTextView d;
    private final YYTextView f;
    private final int g;
    private final int h;

    @Nullable
    private d i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.search.ui.OnlineUserItemHolder$a$a, reason: collision with other inner class name */
        public static final class C1314a extends BaseItemBinder<z0, OnlineUserItemHolder> {
            final /* synthetic */ d b;

            C1314a(d r1) {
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
            protected OnlineUserItemHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_online_user_search_result, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                OnlineUserItemHolder r6 = new OnlineUserItemHolder(r5);
                r6.u(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<z0, OnlineUserItemHolder> a(@Nullable d r2) {
            return new C1314a(r2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[OnlineUserInviteStatus.values().length];
            r0[OnlineUserInviteStatus.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[OnlineUserInviteStatus.INVITEABLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[OnlineUserInviteStatus.INVITED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[OnlineUserInviteStatus.SEATED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        j = new a(null);
    }

    public OnlineUserItemHolder(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9);
        this.b = (RecycleImageView) r9.findViewById(R.id.avatar_iv);
        this.c = (YYTextView) r9.findViewById(R.id.nick_tv);
        this.d = (YYTextView) r9.findViewById(R.id.vid_tv);
        YYTextView r1 = (YYTextView) r9.findViewById(R.id.invite_tv);
        this.f = r1;
        int r0 = x0.b(R.color.color_999999);
        this.g = r0;
        this.h = r0;
        k.k(r9, 0, new AnonymousClass1(this), 1, null);
        k.k(r1, 0, new AnonymousClass2(this), 1, null);
    }

    private final void v(OnlineUserInviteStatus r4) {
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        YYTextView r6 = this.f;
        Intrinsics.checkNotNullExpressionValue(r6, "inviteView");
        k.E(r6);
        return;
    L5:
        if (r5 != 2) goto L7;
        this.f.setEnabled(true);
        YYTextView r7 = this.f;
        Intrinsics.checkNotNullExpressionValue(r7, "inviteView");
        k.Y(r7);
        this.f.setTextColor(-1);
        this.f.setText(x0.k(R.string.btn_profile_card_sit));
        this.f.setBackgroundResource(R.drawable.shape_online_user_search_invite);
        return;
    L7:
        if (r5 != 3) goto L9;
        this.f.setEnabled(false);
        YYTextView r8 = this.f;
        Intrinsics.checkNotNullExpressionValue(r8, "inviteView");
        k.Y(r8);
        this.f.setTextColor(this.g);
        YYTextView r9 = this.f;
        int r0 = R.string.invited;
    L13:
        r9.setText(x0.k(r0));
        this.f.setBackgroundResource(0);
        return;
    L9:
        if (r5 != 4) goto L19;
        this.f.setEnabled(false);
        YYTextView r10 = this.f;
        Intrinsics.checkNotNullExpressionValue(r10, "inviteView");
        k.Y(r10);
        this.f.setTextColor(this.h);
        r9 = this.f;
        r0 = R.string.btn_room_user_sitted;
        goto L13
    }

    @Nullable
    public final d s() {
        return this.i;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(z0 r1) {
        t(r1);
    }

    public void t(@NotNull z0 r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.a(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.c.setText(r8.c());
        this.d.setText(x0.l(R.string.title_search_result_vid, new Object[]{Long.valueOf(r8.e())}));
        v(r8.b());
    }

    public final void u(@Nullable d r1) {
        this.i = r1;
    }
}
