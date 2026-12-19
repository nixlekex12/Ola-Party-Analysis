package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends YYConstraintLayout {
    private c d;

    @Nullable
    private com.yy.hiyo.channel.module.main.enter.upgard.d f;

    @Nullable
    private YYTextView g;

    public static final class a implements c.b {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.ui.c.b
        public void g0(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "list");
            if (r2.size() != 0) goto L11;
            YYTextView r3 = n.u3(this.a);
            if (r3 == null) goto L8;
            r3.setEnabled(false);
        L8:
            YYTextView r4 = n.u3(this.a);
            if (r4 == null) goto L20;
            int r0 = R.drawable.shape_eeeeee_3dp;
        L18:
            r4.setBackgroundResource(r0);
            return;
        L20:
            return;
        L11:
            YYTextView r5 = n.u3(this.a);
            if (r5 == null) goto L15;
            r5.setEnabled(true);
        L15:
            r4 = n.u3(this.a);
            if (r4 == null) goto L21;
            r0 = R.drawable.shape_ffc102_24dp;
            goto L18
        }
    }

    public n(@Nullable Context r1) {
        super(r1);
        v3();
    }

    public static /* synthetic */ void r3(n r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        w3(r0);
    }

    public static /* synthetic */ void t3(n r0, View r1) {
        y3(r0, r1);
    }

    public static final /* synthetic */ YYTextView u3(n r0) {
        return r0.g;
    }

    private final void v3() {
        this.d = new c();
        View.inflate(getContext(), R.layout.layout_upgard_content, this);
        RecyclerView r0 = (RecyclerView) findViewById(R.id.rv_upgard);
        c r1 = this.d;
        c r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r0.setAdapter(r1);
        r0.setLayoutManager(new LinearLayoutManager(getContext()));
        ((YYTextView) findViewById(R.id.tv_upgard_content)).setText(p1.v(R.string.tips_channel_upgard_content, new Object[0]));
        setOnClickListener(new k());
        this.g = (YYTextView) findViewById(R.id.tv_upgard_ok);
        ((RecycleImageView) findViewById(R.id.rv_close)).setOnClickListener(new l(this));
        YYTextView r3 = this.g;
        if (r3 == null) goto L8;
        r3.setOnClickListener(new m(this));
    L8:
        c r4 = this.d;
        if (r4 != null) goto L11;
        Intrinsics.x("mAdapter");
    L12:
        r2.y(new a(this));
        return;
    L11:
        r2 = r4;
        goto L12
    }

    private static final void w3(View r0) {
    }

    private static final void y3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.module.main.enter.upgard.d r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void z3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.module.main.enter.upgard.d r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    public final void B3() {
        YYTextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setEnabled(true);
    L6:
        YYTextView r1 = this.g;
        if (r1 == null) goto L10;
        r1.setBackgroundResource(R.drawable.shape_ffc102_24dp);
        return;
    }

    public final void C3(@NotNull List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r4) {
        Intrinsics.checkNotNullParameter(r4, "mutableList");
        if (this.d != null) goto L5;
        Intrinsics.x("mAdapter");
    L5:
        c r0 = this.d;
        c r2 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("mAdapter");
        r0 = null;
    L8:
        r0.setData(r4);
        c r5 = this.d;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
    L12:
        r2.notifyDataSetChanged();
        return;
    L11:
        r2 = r5;
        goto L12
    }

    public final void D3(@NotNull ChannelDetailInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        ((YYTextView) findViewById(R.id.tv_channel_name)).setText(r5.baseInfo.name);
        ((YYTextView) findViewById(R.id.tv_channel_id)).setText(x0.l(R.string.title_channel_id_pre, new Object[]{r5.baseInfo.cvid}));
        RoundImageView r0 = (RoundImageView) findViewById(R.id.rv_channel_header);
        if (r.e(r5.baseInfo.avatar) == false) goto L5;
        com.yy.base.imageloader.g.P(r0, R.drawable.ico_default_channel_cover);
        return;
    L5:
        com.yy.base.imageloader.g.Q(r0, r5.baseInfo.avatar);
    }

    @NotNull
    public final List<String> getSelectData() {
        c r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("mAdapter");
        r0 = null;
    L6:
        return r0.getData();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@NotNull com.yy.hiyo.channel.module.main.enter.upgard.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }

    public final void setListener(@NotNull c.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        if (this.d != null) goto L5;
        Intrinsics.x("mAdapter");
    L5:
        c r0 = this.d;
        if (r0 != null) goto L8;
        Intrinsics.x("mAdapter");
        r0 = null;
    L8:
        r0.x(r3);
    }
}
