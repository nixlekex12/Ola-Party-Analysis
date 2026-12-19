package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ContactPersonViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<com.yy.hiyo.relation.findfriend.v2.data.d> {

    @NotNull
    public static final a h = null;
    private final RecycleImageView b;
    private final YYTextView c;
    private final YYTextView d;
    private boolean f;

    @NotNull
    private final b g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ContactPersonViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2288a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.d, ContactPersonViewHolder> {
            C2288a() {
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
            protected ContactPersonViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_contact_person, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ct_person, parent, false)");
                return new ContactPersonViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.d, ContactPersonViewHolder> a() {
            return new C2288a();
        }
    }

    public static final class b implements com.yy.appbase.common.e<String> {
        final /* synthetic */ ContactPersonViewHolder a;
        final /* synthetic */ View b;

        b(ContactPersonViewHolder r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(@Nullable String r5) {
            if (ContactPersonViewHolder.v(this.a) == true) goto L5;
            return;
        L5:
            Uri r0 = Uri.parse("smsto:" + ((com.yy.hiyo.relation.findfriend.v2.data.d) this.a.getData()).c());
            Object[] r2 = new Object[1];
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            r2[0] = r5;
            String r6 = x0.l(R.string.tips_invite_contact_person, r2);
            Intent r1 = new Intent("android.intent.action.SENDTO", r0);
            r1.putExtra("sms_body", r6);
            this.b.getContext().startActivity(r1);
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(String r1) {
            a(r1);
        }
    }

    static {
        h = new a(null);
    }

    public ContactPersonViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        this.b = (RecycleImageView) r8.findViewById(R.id.iv_avatar);
        this.c = (YYTextView) r8.findViewById(R.id.tv_letter);
        this.d = (YYTextView) r8.findViewById(R.id.tv_nick);
        k.k(r8, 0, new AnonymousClass1(this), 1, null);
        this.g = new b(this, r8);
    }

    public static final /* synthetic */ void u(ContactPersonViewHolder r0) {
        r0.w();
    }

    public static final /* synthetic */ boolean v(ContactPersonViewHolder r0) {
        return r0.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w() {
        if (h.C(((com.yy.hiyo.relation.findfriend.v2.data.d) getData()).c()) == false) goto L6;
        ToastUtils.q(g.b, x0.k(R.string.tips_not_get_phone_number), 0);
        return;
    L6:
        v.r().d(com.yy.framework.core.d.MSG_SHARE_FIND_FRIEND, -1, 7, this.g);
        com.yy.hiyo.relation.findfriend.v2.a.a.i();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.f = true;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.f = false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.relation.findfriend.v2.data.d) r1);
    }

    public void x(@NotNull com.yy.hiyo.relation.findfriend.v2.data.d r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.setImageResource(r5.a());
        YYTextView r0 = this.c;
        String r1 = r5.b().substring(0, 1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Exception -> L5
    L6:
        r0.setText(r1);
        this.d.setText(r5.b());
        return;
    L5:
        r1 = "?";
        goto L6
    }
}
