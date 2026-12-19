package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends y1 {

    @NotNull
    public static final a B = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        B = new a(null);
    }

    public b5(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        r2.setBackgroundResource(R.drawable.bg_b3ffb717_4dp);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.P1();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.y1, android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        Intrinsics.e(r3);
        if (r3.getId() != R.id.ll_follow) goto L14;
        com.yy.base.logger.m.l("RadioFollowUserHolder", "follow user clicked", new Object[0]);
        if (this.d == null) goto L8;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.j;
        r4.obj = E();
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        Intrinsics.e(r0);
        r0.b(r4);
        i0();
    L8:
        if (E() != null) goto L10;
    L12:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.O1();
        return;
    L10:
        if (E().isGiftGuide() == false) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.H();
        return;
    L14:
        if (r3.getId() == R.id.iv_c_head) goto L16;
        return;
    L16:
        if (this.d == null) goto L22;
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        r5.obj = E().getFollowUid();
        com.yy.hiyo.component.publicscreen.callback.e r1 = this.d;
        Intrinsics.e(r1);
        r1.b(r5);
        return;
    }
}
