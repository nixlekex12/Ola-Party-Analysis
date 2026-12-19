package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends e<PureTextMsg> {

    @NotNull
    public static final a v = null;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final RecycleImageView u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        v = new a(null);
    }

    public n0(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3);
        View r4 = this.itemView.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_title)");
        this.s = (YYTextView) r4;
        View r5 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_desc)");
        this.t = (YYTextView) r5;
        View r6 = this.itemView.findViewById(R.id.iv_cover);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.iv_cover)");
        this.u = (RecycleImageView) r6;
    }

    public static /* synthetic */ void i0(n0 r0, String r1, PureTextMsg r2, String r3, View r4) {
        k0(r0, r1, r2, r3, r4);
    }

    private static final void k0(n0 r0, String r1, PureTextMsg r2, String r3, View r4) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.d == null) goto L6;
        Message r5 = Message.obtain();
        r5.obj = r1;
        r5.what = com.yy.hiyo.channel.base.bean.a.I;
        com.yy.hiyo.component.publicscreen.callback.e r6 = r0.d;
        Intrinsics.e(r6);
        r6.b(r5);
        com.yy.hiyo.channel.cbase.channelhiido.a r7 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r8 = r2.getCid();
        Intrinsics.checkNotNullExpressionValue(r8, "newData.cid");
        Intrinsics.checkNotNullExpressionValue(r3, "activeId");
        r7.e4(r8, "base", "", r3);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        j0((PureTextMsg) r1, r2);
    }

    public void j0(@Nullable final PureTextMsg r7, int r8) {
        super.A(r7, r8);
        if (r7 != null) goto L5;
        return;
    L5:
        if (this.j != 1) goto L13;
        JSONObject r9 = com.yy.base.utils.json.a.f(r7.getExtend());     // Catch: JSONException -> L8
        String r1 = r9.optString("title");     // Catch: JSONException -> L8
        String r2 = r9.optString("desc");     // Catch: JSONException -> L8
        String r3 = r9.optString("coverUrl");     // Catch: JSONException -> L8
        final String r4 = r9.optString("jumpUrl");     // Catch: JSONException -> L8
        final String r10 = r9.optString("activeId");     // Catch: JSONException -> L8
        this.s.setText(r1);     // Catch: JSONException -> L8
        this.t.setText(r2);     // Catch: JSONException -> L8
        com.yy.base.imageloader.g.Q(this.u, r3);     // Catch: JSONException -> L8
        this.itemView.setOnClickListener(new m0(this, r4, r7, r10));     // Catch: JSONException -> L8
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;     // Catch: JSONException -> L8
        String r11 = r7.getCid();     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r11, "newData.cid");     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r10, "activeId");     // Catch: JSONException -> L8
        r5.f4(r11, "base", "", r10);     // Catch: JSONException -> L8
        return;
    L8:
        com.yy.base.logger.m.d("ConvertTextToCommonCardHolder", "parse json error", new Object[0]);
        return;
    }
}
